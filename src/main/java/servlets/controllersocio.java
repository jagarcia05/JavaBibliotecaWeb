package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.DaoAutor;
import dao.DaoLibro;
import entidades.Autor;
import entidades.Libro;


public class controllersocio extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public controllersocio() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String operacion = request.getParameter("operacion");
          HttpSession sesion = request.getSession();
        
        switch (operacion) {
            case "listarAutores":
                try {
                    DaoAutor dautor = new DaoAutor();
                    ArrayList<Autor> listaautores = dautor.getAutor();
                    request.setAttribute("listaAutores", listaautores);
                    request.getRequestDispatcher("socios/listadoautores.jsp").forward(request, response);
                } catch (Exception e) {
                    request.setAttribute("error", "Ocurrió un error inesperado: " + e.getMessage());
                    e.printStackTrace();
                }
                break;

            case "listarAutoresPaginados":
                try {
                    DaoAutor daoAutor = new DaoAutor();
                    int totalRegistros = daoAutor.getTotalRegistros();
                    int pagina = (request.getParameter("pag") != null) ? Integer.parseInt(request.getParameter("pag")) : 0;
                    int numeropag = (request.getParameter("nrp") != null) ? Integer.parseInt(request.getParameter("nrp")) : 2;
                    int paginamasalta =  totalRegistros / numeropag;
                    List<Autor> listaAutor = daoAutor.listadoAutores(pagina, numeropag);

                    request.setAttribute("pagina", pagina);
                    request.setAttribute("numregpag", numeropag);
                    request.setAttribute("paginamasalta", paginamasalta);
                    request.setAttribute("totalregistros", totalRegistros);
                    request.setAttribute("listadoAutores", listaAutor);
                    request.setAttribute("listaAutores", listaAutor);
                    request.getRequestDispatcher("socios/listarAutoresPaginados.jsp").forward(request, response);
                } catch (Exception e) {
                    request.setAttribute("error", "Ocurrió un error inesperado: " + e.getMessage());
                    e.printStackTrace();
                }
                break;
                
                
            case "getlibro":
            		String valorbusqueda = request.getParameter("valorbusqueda");
            		String opcionString = request.getParameter("tipoBusqueda");
            		 if (valorbusqueda == null || valorbusqueda.trim().isEmpty()) {
            		        request.setAttribute("error", "Por favor, introduce un valor de búsqueda.");
            		       
            		       
            		    }
            		  ArrayList<Libro> listalibros = new ArrayList<>();
            		  try {
            		        switch (opcionString.toUpperCase()) {
            		            case "ISBN":
            		                listalibros = new DaoLibro().listadoLibrosISBN(valorbusqueda);
            		                break;
            		            case "AUTOR":
            		                listalibros = new DaoLibro().listadoLibrosAutor(valorbusqueda);
            		                break;
            		            case "TITULO":
            		                listalibros = new DaoLibro().listadoLibrosTitulo(valorbusqueda);
            		                break;
            		            default:
            		                request.setAttribute("error", "Tipo de búsqueda no válido.");
            		             
            		                return; // Salir del controlador
            		        }
            		        request.setAttribute("valorbusqueda", valorbusqueda);
            		        request.setAttribute("listalibros", listalibros);
            		        request.getRequestDispatcher("socios/getlibros.jsp").forward(request, response);
            		        
            		    } catch (SQLException e) {
            		        e.printStackTrace(); // Imprime la traza del error
            		        request.setAttribute("error", "Error al acceder a la base de datos. Intente más tarde.");
            		        request.getRequestDispatcher("error.jsp").forward(request, response);
            		    } catch (Exception e) {
            		        e.printStackTrace(); // Imprime la traza del error
            		        request.setAttribute("error", e.getMessage());
            		        request.getRequestDispatcher("error.jsp").forward(request, response);
            		    }
            		    
				
				
			
				
            	
            	
            
			case "logout":{
			    sesion.invalidate();
			    response.sendRedirect("index.jsp");
				break;
			}
            default:
               
                request.setAttribute("error", "Operación no válida.");
                request.getRequestDispatcher("socios/listadoautores.jsp").forward(request, response);
                request.getRequestDispatcher("socios/getlibros.jsp").forward(request, response);
                break;
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
           doPost(request, response);
    }
}

