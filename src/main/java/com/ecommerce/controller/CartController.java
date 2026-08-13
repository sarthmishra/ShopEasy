package com.ecommerce.controller;

import com.ecommerce.dao.ProductDao;
import com.ecommerce.dao.OrderDao;
import com.ecommerce.model.Product;
import com.ecommerce.model.CartItem;
import com.ecommerce.model.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {

    @Autowired
    private ProductDao productDao;

    @Autowired
    private OrderDao orderDao;

    // ✅ ADD TO CART WITH QUANTITY
    @RequestMapping("/addToCart")
    public String addToCart(int productId, HttpSession session) {

        List<CartItem> cart = getCart(session);

        if (cart == null) {
            cart = new ArrayList<>();
        }

        Product product = productDao.getAllProducts()
                .stream()
                .filter(p -> p.getId() == productId)
                .findFirst()
                .orElse(null);

        boolean found = false;

        for (CartItem item : cart) {
            if (item.getProduct().getId() == productId) {
                item.setQuantity(item.getQuantity() + 1);
                found = true;
                break;
            }
        }

        if (!found && product != null) {
            CartItem item = new CartItem();
            item.setProduct(product);
            item.setQuantity(1);
            cart.add(item);
        }

        session.setAttribute("cart", cart);

        return "redirect:/products";
    }

    // ✅ VIEW CART
    @RequestMapping("/cart")
    public String viewCart(HttpSession session, Model model) {

        List<CartItem> cart = getCart(session);

        if (cart == null) {
            cart = new ArrayList<>();
        }

        double total = cart.stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();

        model.addAttribute("cart", cart);
        model.addAttribute("total", total);

        return "cart";
    }

    // ✅ REMOVE ITEM
    @RequestMapping("/removeFromCart")
    public String removeFromCart(int productId, HttpSession session) {

        List<CartItem> cart = getCart(session);

        if (cart != null) {
            cart.removeIf(item -> item.getProduct().getId() == productId);
        }

        session.setAttribute("cart", cart);

        return "redirect:/cart";
    }

    // ✅ CHECKOUT
    @RequestMapping("/checkout")
    @Transactional
    public String checkout(HttpSession session) {

        List<CartItem> cart = getCart(session);
        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart";
        }

        double total = cart.stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();

        // ✅ Save order
        int orderId = orderDao.saveOrder(user.getId(), total);

        // ✅ Save items
        orderDao.saveOrderItems(orderId, cart);

        // ✅ Clear cart
        session.removeAttribute("cart");

        return "checkout";
    }

    // ✅ VIEW ORDERS (NEW FEATURE 🔥)
    @RequestMapping("/orders")
    public String viewOrders(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("orders", orderDao.getOrdersByUser(user.getId()));

        return "orders";
    }

    private List<CartItem> getCart(HttpSession session) {
        Object cartAttribute = session.getAttribute("cart");
        if (!(cartAttribute instanceof List<?>)) {
            return new ArrayList<>();
        }

        List<CartItem> cart = new ArrayList<>();
        for (Object item : (List<?>) cartAttribute) {
            if (item instanceof CartItem) {
                cart.add((CartItem) item);
            }
        }
        return cart;
    }
}
