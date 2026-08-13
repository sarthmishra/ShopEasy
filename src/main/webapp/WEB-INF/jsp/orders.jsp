<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2>Your Orders</h2>

<c:forEach var="o" items="${orders}">
    <p>${o}</p>
    <hr/>
</c:forEach>

<a href="<c:url value='/products'/>">Back to Products</a>
<a href="<c:url value='/logout'/>">Logout</a>
