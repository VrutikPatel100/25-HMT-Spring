<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<form action="saveuser" method="post">
		<label>First name :- </label>
		<input type="text" name="firstName"/><br><br>
		
		<label>Last Name :-</label>
		<input type="text" name="lastName"><br><br>
		
		<label>Email :-</label>
		<input type="text" nme="email"><br><br>
		
		<label>Password:-</label> 
		<input type="text" name="password"><br><br>
		
		<label>Conform Password:-</label> 
		<input type="text" name="conformPassword"><br><br>
		
		<input type="submit" value="submit"/>
	</form>
</body>
</html>