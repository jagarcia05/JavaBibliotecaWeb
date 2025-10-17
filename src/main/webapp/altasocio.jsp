<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%><%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Nuevo Autor</title>
<jsp:directive.include file="includes/includefile.jspf" />
</head>
<body>
<script src="https://www.google.com/recaptcha/api.js?render=6Lee-
IgqAAAAANw5odbmy2QU1R3uFZmkeLhBo7AH"></script>

<script src="https://www.google.com/recaptcha/api.js?render=6LcBmIoqAAAAAAf6-XO_dIsRGUgARy4yM2wiFHtD"></script>
<script>
grecaptcha.ready(function() {
grecaptcha.execute('6LcBmIoqAAAAAAf6-XO_dIsRGUgARy4yM2wiFHtD', {action: 'altasocio'})
.then(function(token) {
var recaptchaResponse = document.getElementById('g-recaptcha-response');
recaptchaResponse.value = token;
});
});
</script>
	<div class="container">
		<div class="header"></div>
				<c:if test="${error != null}">
			<div class="diverror">
				<p>
					<strong><c:out value="Error" /></strong> <br>
					<c:out value="${error}" />
				</p>
			</div>
		</c:if>
		<c:if test="${confirmaroperacion != null}">
			<div class="divconfirmacion">
				<p>
					<strong><c:out value="Mensaje" /></strong> <br>
					<c:out value="${confirmaroperacion}" />
				</p>
			</div>
		</c:if>
		<div id="formSocio" class="formulariogeneral">
			<form name="frmSocio" method="post" action="${pageContext.request.contextPath}/Controller">
				<fieldset id="datosSocio">
					<legend><img src="${pageContext.request.contextPath}/resources/img/azarquiel.gif">&nbsp;Nuevo Socio</legend>
					<div class="etiquetas">
						<label for="nombre">Nombre:</label>
					</div>
					<div class="campos">
						<input type="text" 
						       id="nombre" 
						       name="nombre"
						       value="${nuevosocio.nombre}" />
					</div>
					<div class="etiquetas">
						<label for="email">email:</label>
					</div>
					<div class="campos">
						<input type="text" 
						       id="email" 
						    	 name="email" 
						       value="${nuevosocio.email}"
						       required/>
						
					</div>
					<div class="etiquetas">
						<label for="direccion">direccion:</label>
					</div>
					<div class="campos">
						<input type="text" 
						       id="direccion" 
						    	 name="direccion" 
						       value="${nuevosocio.direcion}"
						       required/>
						
					</div>
					<div class="etiquetas">
						<label for="telefono">telefono:</label>
					</div>
					<div class="campos">
						<input type="text" 
						       id="telefono" 
						    	 name="telefono" 
						       value="${nuevosocio.telefono}"
						       required/>
						
					</div>
					<div class="etiquetas">
						<label for="password">password:</label>
					</div>
					<div class="campos">
						<input type="password" 
						       id="password" 
						    	 name="password" 
						       value="${nuevosocio.password}"
						       required/>
						
					</div>
					<input name="operacion" 
						       type="hidden" 
						       id="operacion" 
						       value="registrarse">
					<div class="botones">
						<input type="submit" name="Submit" value="Alta">
					</div>
				</fieldset>
			<input type="hidden" id="g-recaptcha-response" name="g-recaptcha-response"> 
			</form>
		</div>
	</div>
</body>
</html>