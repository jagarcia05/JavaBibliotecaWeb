package servlets;

import jakarta.mail.Session;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import dao.DaoAutor;
import dao.DaoEjemplar;
import dao.DaoPrestamo;
import dao.DaoSocio;
import entidades.Autor;
import entidades.Ejemplar;
import entidades.Prestamo;
import entidades.Socio;
import excepciones.PrestamoException;

import java.sql.SQLException;
public class ControllerAdmin extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ControllerAdmin() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String operacion = request.getParameter("operacion");
        HttpSession session = request.getSession();
        switch (operacion) {
            case "insertaautor":
                try {
                    String nombre = request.getParameter("nombre");
                    String srtFechaNacimiento = request.getParameter("fechaNacimiento");
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    LocalDate localdate = LocalDate.parse(srtFechaNacimiento, formatter);
                    Date fechaensql = Date.valueOf(localdate);

                    Autor autor = new Autor();
                    autor.setNombre(nombre);
                    autor.setFechaNacimiento(fechaensql);

                    DaoAutor dao = new DaoAutor();
                    dao.insertarAutor(autor);

                    request.setAttribute("confirmaroperacion", "Autor insertado correctamente");
                    request.getRequestDispatcher("admin/altaautor.jsp").forward(request, response);

                } catch (Exception e) {
                    request.setAttribute("error", "Ocurrió un error inesperado: " + e.getMessage());
                    e.printStackTrace();
                    request.getRequestDispatcher("admin/altaautor.jsp").forward(request, response);
                }
                break;

           

            case "listadoSociosPaginado":
                try {
                    DaoSocio daoSocio = new DaoSocio();
                    int totalRegistros = daoSocio.getTotalRegistros(); // Obtiene el total de registros
                    int pagina = 0;
                    int numeropag = 5; // O el número que quieras
                    if (request.getParameter("pag") != null) {
                        pagina = Integer.parseInt(request.getParameter("pag"));
                    }
                    if (request.getParameter("nrp") != null) {
                        numeropag = Integer.parseInt(request.getParameter("nrp"));
                    }

                    // Paginación
                    ArrayList<Socio> listasocio = (ArrayList<Socio>) daoSocio.listadoSocios(pagina, numeropag);
                    System.out.println("Socios devuelt os para la página " + pagina + ": " + listasocio.size());

                    request.setAttribute("pagina", pagina);
                    request.setAttribute("numregpag", numeropag);
                    request.setAttribute("totalregistros", totalRegistros);
                    request.setAttribute("listadoSocios", listasocio);
                    request.setAttribute("listadoSocios", listasocio);
                    request.getRequestDispatcher("admin/listadosociospaginado.jsp").forward(request, response);
                } catch (Exception e) {
                    request.setAttribute("error", "Ocurrió un error inesperado: " + e.getMessage());
                    e.printStackTrace();
                    request.getRequestDispatcher("admin/listadosociospaginado.jsp").forward(request, response);
                }
                break;


            case "getsocio":
                try {
                    String nombre = request.getParameter("nombre");
                    DaoSocio ds = new DaoSocio();
                    ArrayList<Socio> listasocios = ds.listadoSociosByNombre(nombre);

                    request.setAttribute("getsocio", listasocios);
                    request.getRequestDispatcher("admin/getsocio.jsp").forward(request, response);

                } catch (Exception e) {
                    request.setAttribute("error", "No se ha encontrado a ese socio " + e.getMessage());
                    e.printStackTrace();
                    request.getRequestDispatcher("admin/getsocio.jsp").forward(request, response);
                }
                break;
            case "editarsocio":
                try {
                    // Capturando el parámetro idSocio de la URL
                    int Idsocio = Integer.parseInt(request.getParameter("idSocio"));
                    
                    DaoSocio daosocio = new DaoSocio();
                    Socio socio = daosocio.findSocioById(Idsocio);
                    
                    if (socio == null) {
                        throw new Exception("No se ha encontrado a ese socio");
                    }

                    request.setAttribute("editarsocio", socio);
                    request.getRequestDispatcher("admin/modificarsocio.jsp").forward(request, response);
                    
                } catch (Exception e) {
                    request.setAttribute("error", "No se ha encontrado a ese socio " + e.getMessage());
                    e.printStackTrace();
                    request.getRequestDispatcher("admin/modificarsocio.jsp").forward(request, response);
                }
                break;


            
            case "ModificarSocio":
                try {
                	  String idSocio = request.getParameter("idSocio");
                	  String email = request.getParameter("email");
                      String nombre = request.getParameter("nombre");
                      String direccion = request.getParameter("direccion");
                    int idsocio=  Integer.parseInt(idSocio);
                    	Socio socio = new Socio();
                    	socio.setDireccion(direccion);
                    	socio.setIdSocio(idsocio);
                    	socio.setEmail(email);
                    	socio.setNombre(nombre);
                    	
                    DaoSocio daosocio = new DaoSocio();
                    daosocio.updateSocio(socio);
                  
                  
                   
                   
                    request.getRequestDispatcher("admin/modificarsocio.jsp").forward(request, response);
                    request.setAttribute("confirmaroperacion", "Socio insertado correctamente con el id " + socio.getIdSocio());
                } catch (Exception e) {
                    request.setAttribute("error", "No se ha encontrado a ese socio " + e.getMessage());
                    e.printStackTrace();
                    request.getRequestDispatcher("admin/modificarsocio.jsp").forward(request, response);
                } 
                
                break;
          case "socioslibrosfueraplazo":
                	
                	DaoSocio ds= new DaoSocio();
			try {
				ArrayList<Socio>listasociomoroso= ds.listadoSociosMorosos();
			
				session.setAttribute("listasociomoroso", listasociomoroso);
				 request.getRequestDispatcher("admin/socioslibrosfueraplazo.jsp").forward(request, response);
               
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			break;
       case "listalibros":
                	String Idsocio=request.getParameter("idSocio");
                	DaoSocio ds1= new DaoSocio();
                	DaoPrestamo dp = new DaoPrestamo();
                	
                	
                	    try {
                	    	
            				
                	        Long idsocio = Long.parseLong(Idsocio);
                	        ArrayList<Prestamo> listaprestamos = dp.listadoPrestamosFueraPlazo(idsocio);
                	       
                	        request.setAttribute("listaprestamos", listaprestamos);
                	        request.getRequestDispatcher("admin/socioslibrosfueraplazo.jsp").forward(request, response);
                	    } catch (NumberFormatException e) {
                	        request.setAttribute("error", "El ID del socio no es válido.");
                	        request.getRequestDispatcher("error.jsp").forward(request, response);
                	    } catch (SQLException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
                	
                	
                
                break;
       case "insertaprestamo":{
    	   
    	   int idjemplar =Integer.parseInt(request.getParameter("idejemplar"));
    	   
    	   int idSocio =Integer.parseInt( request.getParameter("idsocio"));
    	 
			
				
				Prestamo prestamo = new Prestamo();
				prestamo.setIdejemplar(idjemplar);
				prestamo.setIdsocio(idSocio);
	
				
				DaoPrestamo dp1 = new DaoPrestamo();
			try {
				dp1.insertaPrestamo(prestamo);
			} catch (PrestamoException e) {
				// TODO Auto-generated catch block
				request.setAttribute("idejemplar", idjemplar);
				request.setAttribute("idsocio", idSocio);
				e.printStackTrace();
				request.setAttribute("error", e.getMessage());
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				request.setAttribute("error", e.getMessage());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				request.setAttribute("error", e.getMessage());
			}
		
		request.setAttribute("confirmaroperacion", "Prestamo insertado correctamente");
		request.getRequestDispatcher("admin/prestamo.jsp").forward(request, response);
		break;
       }
       case "borrarprestamo":{
    	  int idejemplar = Integer.parseInt(request.getParameter("idejemplar"));
    	   
    	   DaoPrestamo dp1 = new DaoPrestamo();
    	   try {
			dp1.borraPrestamo(idejemplar);
		} catch (PrestamoException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	   
    	   
       }
     
 
            default:
                request.setAttribute("error", "Operación no reconocida: " + operacion);
                request.getRequestDispatcher("admin/error.jsp").forward(request, response);
                break;
            
            
              
        }
    }

	protected void procesarErrorSQL(HttpServletRequest request, HttpServletResponse response, Exception e, String url) throws ServletException, IOException {
		String mensaje = e.getMessage();
		request.setAttribute("error", mensaje);
		
		if (url == null) {
			url = "error.jsp";
		}
		request.getRequestDispatcher(url).forward(request, response);
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}

