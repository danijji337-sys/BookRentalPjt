<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<jsp:include page="../../include/title.jsp" />

<link href="<c:url value='/resources/css/user/create_account_form.css' />" rel="stylesheet" type="text/css">

<jsp:include page="../include/create_account_form_js.jsp" />

</head>
<body>

	<jsp:include page="../../include/header.jsp" />
	
	<jsp:include page="../include/nav.jsp" />
	
	<section>
		<div id="section_wrap">
		
			<div class="word">
			
				<h3>CREATE ACCOUNT FORM</h3>
				
			</div>
			
			<div class="create_account_form">
				<form 
					action="<c:url value='/user/member/createAccountConFirm'/>" 
					name="create_account_form" 
					method="POST">
					
					<input type="text" name="u_m_id" placeholder="INPUT NEW MEMBER ID"> <br>
					<input type="password" name="u_m_pw" placeholder="INPUT NEW MEMBER PW"> <br>
					<input type="password" name="u_m_pw_again" placeholder="INPUT NEW MEMBER PW AGAIN"> <br>
					<input type="text" name="u_m_name" placeholder="INPUT NEW MEMBER NAME"> <br>
					<select name="u_m_gender">
						<option value="">-- SELECT USER GENDER --</option>
						<option value="M">Man</option>
						<option value="W">Woman</option>
					</select>
					<br>
					<input type="email" name="u_m_mail" placeholder="INPUT NEW MEMBER MAIL"> <br>
					<input type="text" name="u_m_phone" placeholder="INPUT NEW MEMBER PHONE"> <br>
					<input type="button" value="create account" onclick="createAccountForm();">
					<input type="reset" value="reset">
					
				</form>
			</div>
			
			<div class="login">
				<a href="<c:url value='/user/member/loginForm'/>">login</a>
			</div>
			
		</div>
	</section>
	
	<jsp:include page="../../include/footer.jsp" />

</body>
</html>