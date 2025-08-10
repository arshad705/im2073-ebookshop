import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

   @Override
   protected void doPost(HttpServletRequest request, HttpServletResponse response)
               throws ServletException, IOException {
      response.setContentType("text/html");
      PrintWriter out = response.getWriter();
      out.println("<html>");
      out.println("<head><title>Login Response</title></head>");
      out.println("<body>");

      String username = request.getParameter("uname");
      String password = request.getParameter("psw");

      try (
         Connection conn = DriverManager.getConnection(
               "jdbc:mysql://localhost:3306/ebookshop?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC",
               "myuser", "xxxx");
         PreparedStatement stmt = conn.prepareStatement("SELECT * FROM users WHERE username = ? AND password = ?");
      ) {
         stmt.setString(1, username);
         stmt.setString(2, password);

         ResultSet rset = stmt.executeQuery();

         if (rset.next()) {
            HttpSession session = request.getSession(true);
            session.setAttribute("username", username);
            response.sendRedirect("home"); // Redirect to dashboard after successful login
         } else {
            out.println("<script type=\"text/javascript\">");
            out.println("alert('Invalid username or password. Please try again.');");
            out.println("location='login.html';");
            out.println("</script>");
         }
      } catch(Exception ex) {
         out.println("<p>Error: " + ex.getMessage() + "</p>");
         out.println("<p>Check Tomcat console for details.</p>");
         ex.printStackTrace();
      }

      out.println("</body></html>");
      out.close();
   }
}
