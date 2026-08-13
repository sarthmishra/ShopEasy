<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Register</title>

    <!-- ✅ Bootstrap -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body>

<!-- ✅ NAVBAR -->
<nav class="navbar navbar-dark bg-dark px-3">
    <span class="navbar-brand">ShopEasy</span>
    <a href="<c:url value='/login'/>" class="btn btn-light">Login</a>
</nav>

<div class="container d-flex justify-content-center align-items-center" style="height: 80vh;">

    <!-- ✅ REGISTER CARD -->
    <div class="card shadow p-4" style="width: 350px;">

        <h3 class="text-center mb-3">Register</h3>

        <form action="<c:url value='/doRegister'/>" method="post">

            <div class="mb-3">
                <label>Username</label>
                <input type="text" name="username" class="form-control" required/>
            </div>

            <div class="mb-3">
                <label>Password</label>
                <input type="password" name="password" class="form-control" required/>
            </div>

            <button type="submit" class="btn btn-success w-100">
                Register
            </button>

        </form>

        <c:if test="${not empty error}">
            <div class="alert alert-danger mt-3 text-center">${error}</div>
        </c:if>

        <div class="text-center mt-3">
            <p>Already have an account?</p>
            <a href="<c:url value='/login'/>" class="btn btn-outline-primary w-100">Login</a>
        </div>

    </div>
</div>

</body>
</html>
