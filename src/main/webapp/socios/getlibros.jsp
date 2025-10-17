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
				<form name="frmsocio" method="post" action="${pageContext.request.contextPath}/controllersocio">
					<fieldset id="datossocio">
						<legend><img src="${pageContext.request.contextPath}/resources/img/azarquiel.gif">&nbsp;buscarsocio</legend>
						
						 <table>
                <tr>
                    <td>
                        <input type="search" 
                               id="valorbusqueda" 
                               name="valorbusqueda" 
                               placeholder="Buscar..." /> 
                    </td>
                    <td>
                        <select name="tipoBusqueda">
                           <option value="ISBN" <c:if test="${valorbusqueda == 'ISBN'}">selected</c:if>>ISBN</option>
							<option value="autor" <c:if test="${valorbusqueda == 'autor'}">selected</c:if>>Autor</option>
							<option value="titulo" <c:if test="${valorbusqueda == 'titulo'}">selected</c:if>>Titulo</option>
                        </select>
                    </td>
                    <td>
                        <input name="operacion" type="hidden" id="operacion" value="getlibro">
                    </td>
                    <td>
                        <input type="submit" name="Submit" value="Buscar">
                    </td>
                </tr>
            </table>
				</fieldset>
				</form>
			</div>
			
	


			
			
			    
        <c:if test="${not empty listalibros}">
            <table class="table tablaconborde tablacebra tabla-hover">
                <thead>
                    <tr>
                        <th>isbn</th>
                        <th>titulo</th>
                      <th>nombreAutor</th>
                        <th>ejemplaresTotales</th>
                        <th>ejemplaresEnPrestamo</th>
                        <th>ejemplaresDisponibles</th>
                    
	
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="libro" items="${listalibros}">
                        <tr>
                            <td><c:out value="${libro.isbn}" /></td>
                            <td><c:out value="${libro.titulo}" /></td>
                            
                             <td><c:out value="${libro.nombreAutor}" /></td>
                              <td><c:out value="${libro.ejemplaresTotales}" /></td>
                               <td><c:out value="${libro.ejemplaresEnPrestamo}" /></td>
                               <td><c:out value="${libro.ejemplaresDisponibles}" /></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
        
			
			
			
			
			
		</div>
		
	</body>
	</html>