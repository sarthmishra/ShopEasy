<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Order Successful</title>

    <!-- ✅ Bootstrap -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body>

<!-- ✅ NAVBAR -->
<nav class="navbar navbar-dark bg-dark px-3">
    <span class="navbar-brand">ShopEasy</span>

    <div>
        <a href="<c:url value='/products'/>" class="btn btn-light">Products</a>
        <a href="<c:url value='/orders'/>" class="btn btn-info">My Orders</a>
        <a href="<c:url value='/logout'/>" class="btn btn-outline-light">Logout</a>
    </div>
</nav>

<!-- ✅ SUCCESS MESSAGE -->
<div class="container text-center mt-5">

    <div class="card shadow p-5">

        <h1 class="text-success">✅ Order Placed Successfully!</h1>

        <p class="mt-3 fs-5">
            Thank you for shopping with us 🎉
        </p>

        <hr/>

        <p class="text-muted">
            Your order has been saved in our system.
        </p>

        <!-- ✅ ACTION BUTTONS -->
        <div class="mt-4">

            <a href="<c:url value='/products'/>" class="btn btn-primary m-2">
                Continue Shopping
            </a>

            <a href="<c:url value='/orders'/>" class="btn btn-success m-2">
                View Orders
            </a>

        </div>

    </div>

</div>

</body>
</html>
