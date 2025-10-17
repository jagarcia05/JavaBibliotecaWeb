package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

import captcha.VerificarRecaptcha;
import dao.DaoSocio;
import entidades.Socio;

/**
 * Servlet implementation class Controller
 */
public class Controller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Controller() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String operacion = request.getParameter("operacion");
		switch (operacion) {
		case "registrarse":
			String nombre = request.getParameter("nombre");
			String direccion = request.getParameter("direccion");
			String telefono = request.getParameter("telefono");
			String email = request.getParameter("email");
			System.out.println("email: " + email);
			String password = request.getParameter("password");
			String greCaptchaResponse = request.getParameter("g-recaptcha-response");
			
			System.out.println("Parametro google recaptcha a validar: " + greCaptchaResponse);
				if (!VerificarRecaptcha.validate(greCaptchaResponse)) {
			String mensajeError = "Verifique que no es un robot";
			request.setAttribute("error", mensajeError);
			request.getRequestDispatcher("altasocio.jsp").forward(request, response);
			} else {
				//insertar una tupla en la tabla socio
				Socio socio = new Socio();
				socio.setNombre(nombre);
				socio.setDireccion(direccion);
				socio.setTelefono(telefono);
				socio.setEmail(email);
				System.out.println(socio.toString());
				DaoSocio daoSocio = new DaoSocio();
				try {
					daoSocio.insertarSocio(socio, password);
					
					socio = daoSocio.findSocioByEmail(email);
					request.setAttribute("socio", socio);
					request.getRequestDispatcher("socioregistrado.jsp").forward(request, response);
					
					
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					
				} catch (Exception e) {
					procesarErrorSQL(request, response, e, "error.jsp");
					
				}
				break; 
			}
			
			
		case "validacion": 
	           String email1 = request.getParameter("email");
	           String token = request.getParameter("token");
	           DaoSocio daoSocio1 = new DaoSocio();
				try {
					daoSocio1.activarCuenta(email1, token);
					System.out.println("cuenta activada");
				request.getRequestDispatcher("cuentaactivada.jsp").forward(request, response);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					System.out.println(e.getMessage());
				} catch (Exception e) {
					// TODO Auto-generated catch block
					System.out.println(e.getMessage());
					e.printStackTrace();
				}
	           
                        break;
		}
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doPost(request, response);
	}
	protected void procesarErrorSQL(HttpServletRequest request, HttpServletResponse response, Exception e, String url) throws ServletException, IOException {
		String mensaje = e.getMessage();
		request.setAttribute("error", mensaje);
		
		if (url == null) {
			url = "error.jsp";
		}
		request.getRequestDispatcher(url).forward(request, response);
		
	}
}
