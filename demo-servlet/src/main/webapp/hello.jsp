<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<body>
    <h2>MVC in Action</h2>

    <c:forEach items="${messages}" var="msg">
    <p>
        Content: ${msg.getText()}
    </p>
</c:forEach>
</body>
</html>