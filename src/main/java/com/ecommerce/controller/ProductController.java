package com.ecommerce.controller;

import com.ecommerce.dao.ProductDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ProductController {

    @Autowired
    private ProductDao productDao;


    @RequestMapping("/products")
    public String showProducts(Model model) {
        model.addAttribute("products", productDao.getAllProducts());
        model.addAttribute("keyword", ""); // for search box
        return "products";
    }


    @RequestMapping("/search")
    public String search(String keyword, Model model) {

        if (keyword == null || keyword.trim().isEmpty()) {
            model.addAttribute("products", productDao.getAllProducts());
            model.addAttribute("keyword", "");
        } else {
            model.addAttribute("products", productDao.search(keyword));
            model.addAttribute("keyword", keyword);
        }

        return "products";
    }
}