<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Cart</title>

    <!-- ✅ Bootstrap -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body>

<!-- ✅ NAVBAR -->
<nav class="navbar navbar-dark bg-dark px-3">
    <span class="navbar-brand">ShopEasy</span>
    <div>
        <a href="<c:url value='/products'/>" class="btn btn-light">Products</a>
        <a href="<c:url value='/logout'/>" class="btn btn-outline-light">Logout</a>
    </div>
</nav>

<div class="container mt-4">

    <h2 class="text-center mb-4">Your Cart</h2>

    <!-- ✅ EMPTY CART MESSAGE -->
    <c:if test="${empty cart}">
        <h4 class="text-danger text-center">Your cart is empty</h4>
    </c:if>

    <!-- ✅ CART ITEMS -->
    <div class="row">
        <c:forEach var="item" items="${cart}">
            <div class="col-md-4 mb-4">
                <div class="card shadow p-3">

                    <h4>${item.product.name}</h4>
                    <p class="text-success fw-bold">₹ ${item.product.price}</p>

                    <p>Quantity: <strong>${item.quantity}</strong></p>

                    <p>
                        Total: 
                        <span class="fw-bold text-primary">
                            ₹ ${item.product.price * item.quantity}
                        </span>
                    </p>

                    <a href="<c:url value='/removeFromCart'><c:param name='productId' value='${item.product.id}'/></c:url>" 
                       class="btn btn-danger">
                       Remove
                    </a>

                </div>
            </div>
        </c:forEach>
    </div>

    <!-- ✅ TOTAL + ACTIONS -->
    <c:if test="${not empty cart}">
        <div class="text-center mt-4">
            <h3>Grand Total: 
                <span class="text-success">₹ ${total}</span>
            </h3>

            <a href="<c:url value='/checkout'/>" class="btn btn-success m-2">Checkout</a>
            <a href="<c:url value='/products'/>" class="btn btn-secondary m-2">Continue Shopping</a>
        </div>
    </c:if>

</div>

</body>
</html>
