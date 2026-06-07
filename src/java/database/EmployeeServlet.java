/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package database;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jose
 */
public class EmployeeServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        database db = new database();
        
        try {
            PreparedStatement pstmt = db.getConnection().prepareStatement("SELECT * FROM empleados;");
            ResultSet rs = pstmt.executeQuery();
        
            response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet EmployeeServlet</title>");
            out.println("</head>");
            out.println("<body>");
               while (rs.next()) {
                   out.println("<h1 style='margin-bottom:5px;'>"+ rs.getString("Nombre") + "</h1>");
                   out.println("<p style='font-size:14px; margin-top:0;'>"+ "Departamento: "+ rs.getString("Departamento")+ "</p>");
}
            out.println("</body>");
            out.println("</html>");
        }
                } catch (SQLException ex) {
            Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String Nombre = request.getParameter("Nombre");
            String Departamento = request.getParameter("Departamento");
            
            database db = new database();
            PreparedStatement pstmt = db.getConnection().prepareStatement("INSERT INTO empleados(Nombre, Departamento) VALUES (?, ?);");
            
            pstmt.setString(1, Nombre);
            pstmt.setString(2, Departamento);
           
            pstmt.execute();
            
            response.sendRedirect("EmployeeServlet");
            
            } catch (SQLException ex) {
            Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
