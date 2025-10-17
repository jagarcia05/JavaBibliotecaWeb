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
				<form name="frmPrestamo" method="post" action="${pageContext.request.contextPath}/controllerAdmin">
    			<fieldset id="datosPrestamo">
       			 <legend><img src="${pageContext.request.contextPath}/resources/img/azarquiel.gif">&nbsp;Nuevo Préstamo</legend>
        
        <!-- Campo para idejemplar -->
        <div class="etiquetas">
            <label for="idejemplar">ID Ejemplar:</label>
        </div>
        <div class="campos">
            <input type="number" 
                   id="idejemplar" 
                   name="idejemplar"
                   value="${idejemplar}" 
                   required />
        </div>

        <!-- Campo para título -->
        

        <!-- Campo para idsocio -->
        <div class="etiquetas">
            <label for="idsocio">ID Socio:</label>
        </div>
        <div class="campos">
            <input type="number" 
                   id="idsocio" 
                   name="idsocio" 
                   value="${idsocio}"
                   required />
        </div>

      

        <input name="operacion" 
               type="hidden" 
               id="operacion" 
               value="insertaprestamo">
        <div class="botones">    
            <input type="submit" name="Submit" value="Guardar">
        </div>
    </fieldset>
</form>
				
			</div>
		</div>
	</body>
	</html>