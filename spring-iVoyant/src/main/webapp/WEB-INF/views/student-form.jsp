<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<html>
<head>
    <title>Student Form</title>
</head>
<body>

<h2>Student Registration</h2>

<form:form action="submitStudent" modelAttribute="student">

    Name:
    <form:input path="name"/>
    <form:errors path="name" cssStyle="color:red"/>
    <br><br>

    Course:
    <form:input path="course"/>
    <form:errors path="course" cssStyle="color:red"/>
    <br><br>

    <input type="submit" value="Submit"/>

</form:form>

</body>
</html>
