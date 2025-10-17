<%@taglib uri="jakarta.tags.core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
	<!DOCTYPE html>
	<html>
	<head>
	<meta charset="UTF-8">
	<title>Nuevo Autor</title>
	<jsp:directive.include file="../includes/includefile.jspf" />
	</head>
	<body>
		<div class="container">
			<div class="header"></div>
			<div class="menu">
				<jsp:directive.include file="../WEB-INF/menu.jspf" />
			</div>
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
			<div id="formAutor" class="formulariogeneral">
				<form name="frmsocio" method="post" action="${pageContext.request.contextPath}/controllerAdmin">
					<fieldset id="datossocio">
						<legend><img src="${pageContext.request.contextPath}/resources/img/azarquiel.gif">&nbsp;buscarsocio</legend>
						<div class="etiquetas">
							<label for="nombre">Nombre:</label>
						</div>
						<div class="campos">
							<input type="text" 
							       id="nombre" 
							       name="nombre"
							       value="${nuevosocio.nombre}" />
						</div>
						
						<input name="operacion" 
							       type="hidden" 
							       id="operacion" 
							       value="getsocio">
						<div class="botones">	
								<input type="submit" name="Submit" value="Guardar">
						</div>
					</fieldset>
				</form>
			</div>
			<c:if test="${getsocio != null}">
	
    <h1>Tabla Socio</h1>
    <c:if test="${not empty getsocio}">
        <table class="table tablaconborde tablacebra tabla-hover">
            <thead>
                <tr>
                    <th>IdSocio</th>
                    <th>Email</th>
                    <th>Nombre</th>
                    <th>Dirección</th>
                   	<th>editar</th>
                </tr>
            </thead>
            <tbody>
               <c:forEach var="socios" items="${getsocio}">
   			 <tr>
        		<td><c:out value="${socios.idSocio}" /></td>
        		<td><c:out value="${socios.email}" /></td>
       			 <td><c:out value="${socios.nombre}" /></td>
        		<td><c:out value="${socios.direccion}" /></td>
        		<td>
            <a href="${pageContext.request.contextPath}/controllerAdmin?operacion=editarsocio&idSocio=${socios.idSocio}">editar</a>
        		</td>
    	</tr>
			</c:forEach>
               
            </tbody>
        </table>
    </c:if>

    
    <c:if test="${empty getsocio}">
        <div class="diverror">
            <p><strong>Error:</strong> No hay socios disponibles.</p>
        </div>
    </c:if>
</c:if>

<!-- Otras condiciones, como si getsocio es null -->

			
			
		</div>
		
	</body>
	</html>