<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Login</title>

    <!-- ✅ Bootstrap -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body>

<!-- ✅ NAVBAR -->
<nav class="navbar navbar-dark bg-dark px-3">
    <span class="navbar-brand">ShopEasy</span>
    <a href="<c:url value='/register'/>" class="btn btn-light">Register</a>
</nav>

<div class="container d-flex justify-content-center align-items-center" style="height: 80vh;">

    <!-- ✅ LOGIN CARD -->
    <div class="card shadow p-4" style="width: 350px;">

        <h3 class="text-center mb-3">Login</h3>

        <form action="<c:url value='/doLogin'/>" method="post">

            <div class="mb-3">
                <label class="form-label">Username</label>
                <input type="text" name="username" class="form-control" placeholder="Enter username" required/>
            </div>

            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" name="password" class="form-control" placeholder="Enter password" required/>
            </div>

            <button type="submit" class="btn btn-primary w-100">
                Login
            </button>

        </form>

        <!-- ✅ ERROR MESSAGE -->
        <c:if test="${not empty error}">
            <div class="alert alert-danger mt-3 text-center">
                ${error}
            </div>
        </c:if>

        <!-- ✅ REGISTER LINK -->
        <div class="text-center mt-3">
            <p>Don't have an account?</p>
            <a href="<c:url value='/register'/>" class="btn btn-outline-success w-100">
                Register
            </a>
        </div>

    </div>
</div>

</body>
</html>
