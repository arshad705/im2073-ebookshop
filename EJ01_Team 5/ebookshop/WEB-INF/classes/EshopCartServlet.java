import java.io.*;
import java.sql.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/eshopcart")
public class EshopCartServlet extends HttpServlet {

   @Override
   public void doGet(HttpServletRequest request, HttpServletResponse response)
               throws ServletException, IOException {
      response.setContentType("text/html");
      PrintWriter out = response.getWriter();

      out.println("<!DOCTYPE html>");
      out.println("<html>");
      out.println("<head>");
      out.println("<title>Shopping Cart</title>");
      out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");
      out.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css'>");
      out.println("<style>");
      out.println("body {font-family: Arial, Helvetica, sans-serif; margin: 0; padding: 0;}");
      out.println(".navbar {width: 100%; background-color: #555; overflow: auto; display: flex; justify-content: space-around;}");
      out.println(".navbar a {padding: 14px 20px; color: white; text-decoration: none; font-size: 17px; text-align: center; transition: background 0.3s ease-in-out;}");
      out.println(".navbar a:hover {background-color: #333;}");
      out.println(".active {background-color: #04AA6D;}");
      out.println("@media screen and (max-width: 500px) {.navbar {flex-direction: column; text-align: center;}.navbar a {padding: 12px; border-bottom: 1px solid #777;}}");
      out.println(".container {padding: 20px;}");
      out.println(".cart-item {display: flex; align-items: center; padding: 10px; border-bottom: 1px solid #ddd;}");
      out.println(".cart-item img {width: 100px; height: 150px; object-fit: cover; margin-left: 10px;}");
      out.println(".cart-item-details {flex: 1; margin-left: 20px;}");
      out.println(".cart-item-actions {display: flex; align-items: center;}");
      out.println(".cart-item-actions input[type='number'] {width: 60px; margin-right: 10px;}");
      out.println(".cart-item-actions button {background-color: #f44336; color: white; border: none; padding: 5px 10px; cursor: pointer;}");
      out.println(".cart-item-actions button:hover {background-color: #d32f2f;}");
      out.println(".cart-actions {text-align: right; margin-top: 20px;}");
      out.println(".cart-actions input[type='submit'] {background-color: #04AA6D; color: white; border: none; padding: 10px 20px; cursor: pointer;}");
      out.println(".cart-actions input[type='submit']:hover {background-color: #039e5a;}");
      out.println(".customer-details {margin-top: 20px;}");
      out.println(".customer-details p {margin: 10px 0;}");
      out.println(".customer-details input[type='text'] {width: 100%; padding: 10px; margin-top: 5px;}");
      out.println("</style>");
      out.println("<script>");
      out.println("function validateForm() {");
      out.println("  var action = document.forms['cartForm']['action'].value;");
      out.println("  if (action === 'order') {");
      out.println("    var email = document.forms['cartForm']['cust_email'].value;");
      out.println("    var name = document.forms['cartForm']['cust_name'].value;");
      out.println("    var phone = document.forms['cartForm']['cust_phone'].value;");
      out.println("    if (name.trim() === '') {");
      out.println("      alert('Please enter your name.');");
      out.println("      return false;");
      out.println("    }");
      out.println("    if (email.indexOf('@') == -1) {");
      out.println("      alert('Please enter a valid email address.');");
      out.println("      return false;");
      out.println("    }");
      out.println("    if (phone.length != 8 || isNaN(phone)) {");
      out.println("      alert('Please enter an 8-digit phone number.');");
      out.println("      return false;");
      out.println("    }");
      out.println("  }");
      out.println("  return true;");
      out.println("}");
      out.println("function setAction(action) {");
      out.println("  document.forms['cartForm']['action'].value = action;");
      out.println("}");
      out.println("</script>");
      out.println("</head>");
      out.println("<body>");

      out.println("<div class='navbar'>");
      out.println("<a class='active' href='/ebookshop/home'><i class='fa fa-fw fa-home'></i> Home</a>");
      out.println("<a href='search.html'><i class='fa fa-fw fa-search'></i> Search</a>");
      out.println("<a href='/ebookshop/eshopcart'><i class='fa fa-fw fa-shopping-cart'></i> Cart</a>");
      out.println("<a href='login.html'><i class='fa fa-fw fa-sign-out'></i> Logout</a>");
      out.println("</div>");

      out.println("<div class='container'>");

      HttpSession session = request.getSession();
      @SuppressWarnings("unchecked")
      Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");

      if (cart == null || cart.isEmpty()) {
         out.println("<h3>Your cart is empty.</h3>");
      } else {
         out.println("<h3>Your Shopping Cart</h3>");
         out.println("<form name='cartForm' method='post' action='eshopcart' onsubmit='return validateForm()'>");
         out.println("<input type='hidden' name='action' value='' />");

         try (
            Connection conn = DriverManager.getConnection(
                  "jdbc:mysql://localhost:3306/ebookshop?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC",
                  "myuser", "xxxx");
            Statement stmt = conn.createStatement();
         ) {
            for (Map.Entry<String, Integer> entry : cart.entrySet()) {
               String bookId = entry.getKey();
               int quantity = entry.getValue();
               String sqlStr = "SELECT * FROM books WHERE id = " + bookId;
               ResultSet rset = stmt.executeQuery(sqlStr);

               if (rset.next()) {
                  out.println("<div class='cart-item'>");
                  out.println("<input type='checkbox' name='bookId' value='" + bookId + "' checked />");
                  out.println("<img src='" + rset.getString("image_url") + "' alt='" + rset.getString("title") + "'>");
                  out.println("<div class='cart-item-details'>");
                  out.println("<strong>" + rset.getString("author") + "</strong>, ");
                  out.println("<em>" + rset.getString("title") + "</em>, $");
                  out.println(rset.getString("price"));
                  out.println("</div>");
                  out.println("<div class='cart-item-actions'>");
                  out.println("Quantity: <input type='number' name='quantity_" + bookId + "' value='" + quantity + "' min='1' max+'999' />");
                  out.println("<button type='submit' name='remove' value='" + bookId + "'>Remove</button>");
                  out.println("</div>");
                  out.println("</div>");
               }
            }
         } catch (SQLException ex) {
            out.println("<p>Error: " + ex.getMessage() + "</p>");
            out.println("<p>Check Tomcat console for details.</p>");
            ex.printStackTrace();
         }

         out.println("<div class='customer-details'>");
         out.println("<h3>Customer Details</h3>");
         out.println("<p>Enter your Name: <input type='text' name='cust_name' /></p>");
         out.println("<p>Enter your Email: <input type='text' name='cust_email' /></p>");
         out.println("<p>Enter your Phone Number: <input type='text' name='cust_phone' /></p>");
         out.println("</div>");

         out.println("<div class='cart-actions'>");
         out.println("<input type='submit' value='Update Cart' onclick='setAction(\"update\")' />");
         out.println("<input type='submit' formaction='eshoporder' value='ORDER' onclick='setAction(\"order\")' />");
         out.println("</div>");
         out.println("</form>");
      }

      out.println("</div>");
      out.println("</body></html>");
      out.close();
   }

   @Override
   public void doPost(HttpServletRequest request, HttpServletResponse response)
               throws ServletException, IOException {
      HttpSession session = request.getSession();
      @SuppressWarnings("unchecked")
      Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");

      if (cart != null) {
         // Handle quantity updates
         for (String bookId : cart.keySet()) {
            String quantityStr = request.getParameter("quantity_" + bookId);
            if (quantityStr != null) {
               int quantity = Integer.parseInt(quantityStr);
               if (quantity > 0) {
                  cart.put(bookId, quantity);
               }
            }
         }

         // Handle item removal
         String removeBookId = request.getParameter("remove");
         if (removeBookId != null) {
            cart.remove(removeBookId);
         }
      }

      doGet(request, response);
   }
}