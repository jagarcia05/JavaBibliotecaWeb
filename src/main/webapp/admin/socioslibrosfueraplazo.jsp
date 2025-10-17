<%@taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Listado de Socios</title>
<jsp:directive.include file="../includes/includefile.jspf" />
</head>
<body>
	<div class="container">
		<div class="header"></div>
		<div class="menu">
			<jsp:directive.include file="../WEB-INF/menu.jspf" />
		</div>
		
		<!-- Mensaje de confirmación de operación -->
		<c:if test="${requestScope.confirmaroperacion != null}">
			<div id="divconfirmacion">
				<p>
					<strong>Mensaje</strong> <br>
					<c:out value="${requestScope.confirmaroperacion}" />
				</p>
			</div>
		</c:if>
		
		<!-- Verificar si existen socios morosos -->
		<c:if test="${not empty listasociomoroso}">
			<div class="w-75 ma">
				<table class="table tablaconborde tablacebra tabla-hover">
					<caption>Listado de Socios morosos</caption>
					<thead>
						<tr>
							<th scope="col">IDSOCIO</th>
							<th scope="col">NOMBRE</th>
							<th scope="col">Libros</th>
						</tr>
					</thead>
					<tbody>
						<!-- Listado de Socios -->
						<c:forEach items="${listasociomoroso}" var="socio">
							<tr>
								<td class="txtderecha">${socio.idSocio}</td>
								<td>${socio.nombre}</td>
								<td><a href="${pageContext.request.contextPath}/controllerAdmin?operacion=listalibros&idSocio=${socio.idSocio}">Ver libros</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</c:if>

		<!-- Verificar si existen préstamos -->
		<c:if test="${not empty listaprestamos}" >
			<h1>Listado de Préstamos</h1>
			<table class="table tablaconborde tablacebra tabla-hover">
				<thead>
					<tr>
						<th>IDEJEMPLAR</th>
						<th>IDSOCIO</th>
						<th>NOMBRE</th>
						<th>TITULO</th>
						<th>DIAS_DEMORA</th>
						<th>FECHA PRESTAMO</th>
					</tr>
				</thead>
				<tbody>
					<!-- Listado de Préstamos -->
					<c:forEach var="prestamos" items="${listaprestamos}">
						<tr>
							<td><c:out value="${prestamos.idejemplar}" /></td>
							<td><c:out value="${prestamos.idsocio}" /></td>
							<td><c:out value="${prestamos.nombreSocio}" /></td>
							<td><c:out value="${prestamos.titulo}" /></td>
							<td><c:out value="${prestamos.diasDemora}" /></td>
							<td><fmt:formatDate value="${prestamos.fechaprestamo}" pattern="yyyy-MM-dd"/>
							</td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</c:if>
		
		<!-- Mostrar mensaje de error si no hay préstamos -->
		<c:if test="${empty listaprestamos}">
			<div class="diverror">
				<p><strong>Error:</strong> No hay préstamos disponibles.</p>
			</div>
		</c:if>
	</div>
</body>
</html>

