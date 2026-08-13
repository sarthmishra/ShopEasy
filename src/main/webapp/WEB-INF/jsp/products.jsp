<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Products</title>

    <!-- ✅ Bootstrap -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body>

<!-- ✅ NAVBAR -->
<nav class="navbar navbar-dark bg-dark px-3">
    <span class="navbar-brand">ShopEasy</span>
    <div>
        <a href="<c:url value='/orders'/>" class="btn btn-info">My Orders</a>
        <a href="<c:url value='/cart'/>" class="btn btn-warning">View Cart</a>
        <a href="<c:url value='/logout'/>" class="btn btn-light">Logout</a>
    </div>
</nav>

<div class="container mt-4">

    <!-- ✅ SEARCH BAR -->
    <form action="<c:url value='/search'/>" method="get" class="d-flex mb-4">
        <input type="text" name="keyword" value="<c:out value='${keyword}'/>" 
               class="form-control me-2" placeholder="Search product"/>
        <button type="submit" class="btn btn-primary">Search</button>
    </form>

    <h2 class="text-center mb-4">Products</h2>

    <!-- ✅ PRODUCT GRID -->
    <div class="row">

        <c:if test="${empty products}">
            <h4 class="text-danger text-center">No products found</h4>
        </c:if>

        <c:forEach var="p" items="${products}">
            <div class="col-md-4 mb-4">
                <div class="card shadow p-3">

                    <h4>${p.name}</h4>
                    <p class="text-success fw-bold">₹ ${p.price}</p>
                    <p>${p.description}</p>

                    <a href="<c:url value='/addToCart'><c:param name='productId' value='${p.id}'/></c:url>" 
                       class="btn btn-success">
                       Add to Cart
                    </a>

                </div>
            </div>
        </c:forEach>

    </div>
</div>

</body>
</html>
