	<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%><%@ page language="java" contentType="text/html; charset=UTF-8"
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
						<table class="table tablaconborde tablacebra tabla-hover">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>email</th>
                         <th>Direccion</th>
                    </tr>
                </thead>
                <tbody>
                    
                        <tr>
                             <td><c:out value="${editarsocio.idSocio}" /></td>
    						<td><c:out value="${editarsocio.nombre}" /></td>
    						<td><c:out value="${editarsocio.email}" /></td>
    						<td><c:out value="${editarsocio.direccion}" /></td>
                        </tr>
                   
                </tbody>
            </table>
            		<div class="etiquetas">
							<label for="nombre">Id:</label>
						</div>
						<div class="campos">
							<input type="text" 
							       id="idSocio" 
							       name="idSocio"
							       value="${editarsocio.idSocio}" />
						</div>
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
							<label for="nombre">email:</label>
						</div>
						<div class="campos">
							<input type="text" 
							       id="email" 
							       name="email"
							       value="${nuevosocio.email}" />
						</div>
						<div class="etiquetas">
							<label for="nombre">direccion:</label>
						</div>
						<div class="campos">
							<input type="text" 
							       id="direccion" 
							       name="direccion"
							       value="${nuevosocio.Direccion}" />
						</div>
						
						
						<input name="operacion" 
							       type="hidden" 
							       id="operacion" 
							       value="ModificarSocio">
						<div class="botones">	
								<input type="submit" name="Submit" value="Editar">	
						</div>
					</fieldset>
				</form>
			</div>
		
    


			
			
		</div>
		
	</body>
	</html>