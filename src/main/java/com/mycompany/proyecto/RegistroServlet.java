package com.mycompany.proyecto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    // Método común para GET y POST
    private void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obteniendo parámetros del formulario
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        // Mostrando en consola (para pruebas)
        System.out.println("Correo ingresado: " + correo);
        System.out.println("Contraseña ingresada: " + contrasena);

        // Respuesta simple al navegador
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<h3>Datos recibidos en el servidor. Revisa la consola.</h3>");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Servlet de registro de prueba con correo y contraseña";
    }
}
