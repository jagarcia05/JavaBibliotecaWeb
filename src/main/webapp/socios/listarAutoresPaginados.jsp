<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Listado de Autores</title>
    <jsp:directive.include file="../includes/includefile.jspf" />
</head>
<body>
   <div class="container">
		<div class="header"></div>
		<div class="menu">
			<jsp:directive.include file="../WEB-INF/menu.jspf" />
		</div>
        <h1>Listado de autores</h1>

       <section>
    <!-- Use JSTL to check if listaAutores is not empty -->
    <c:choose>
        <c:when test="${not empty listaAutores}">
            <table class="table tablaconborde tablacebra tabla-hover">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Fecha de Nacimiento</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="autor" items="${listaAutores}">
                        <tr>
                            <td><c:out value="${autor.idAutor}" /></td>
                            <td><c:out value="${autor.nombre}" /></td>
                            <td><c:out value="${autor.fechaNacimiento}" /></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:when>
        <c:otherwise>
            <p>No hay autores en la lista.</p>
        </c:otherwise>
    </c:choose>
</section>
       

        <!-- Error message display -->
        <c:if test="${not empty error}">
            <p style="color:red;">${error}</p>
        </c:if>
     <div class="w-75 ma py-2">
				<c:set var="totalregistros" value="${totalregistros}"></c:set>
				<c:set var="paginaactual" value="${pagina}"></c:set>
				<c:set var="registrosporpagina" value="${numregpag}"></c:set>
				<c:set var="paginamasalta" value="${paginamasalta}"></c:set>
				<c:out value="Total Registros: ${totalregistros}"></c:out>
				<c:out
					value="Mostrando desde ${(registrosporpagina*paginaactual)+1} a ${(registrosporpagina*paginaactual)+registrosporpagina < totalregistros?(registrosporpagina*paginaactual)+registrosporpagina:totalregistros}"></c:out>
				<!-- Enlace para la siguiente página -->
<c:if test="${paginaactual < paginamasalta}">
    <a href="${pageContext.request.contextPath}/controllersocio?operacion=listarAutoresPaginados&pag=${paginaactual + 1}&nrp=${registrosporpagina}">
        Sig
    </a>
</c:if>

<!-- Enlace para la página anterior -->
<c:if test="${paginaactual > 1}">
    <a href="${pageContext.request.contextPath}/controllersocio?operacion=listarAutoresPaginados&pag=${paginaactual - 1}&nrp=${registrosporpagina}">
        Ant
    </a>
</c:if>
				
			</div>
    </div>
</body>
</html>
