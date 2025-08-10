import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet; // Import added for ResultSet
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Map;
import java.util.UUID;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/eshoporder")
public class EshopOrderServlet extends HttpServlet {

   @Override
   public void doGet(HttpServletRequest request, HttpServletResponse response)
               throws ServletException, IOException {
      response.setContentType("text/html");
      PrintWriter out = response.getWriter();
      out.println("<!DOCTYPE html>");
      out.println("<html lang='en'>");
      out.println("<head>");
      out.println("<meta charset='UTF-8'>");
      out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
      out.println("<title>Order Confirmation</title>");
      out.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css'>");
      out.println("<style>");
      out.println("body {font-family: Arial, Helvetica, sans-serif; margin: 0; padding: 0; background-color: #f4f4f4; overflow: hidden; display: flex; flex-direction: column; height: 100vh;}");
      out.println(".navbar {position: fixed; top: 0; width: 100%; background-color: #555; overflow: auto; display: flex; justify-content: space-around; z-index: 1000;}");
      out.println(".navbar a {padding: 14px 20px; color: white; text-decoration: none; font-size: 17px; text-align: center; transition: background 0.3s ease-in-out;}");
      out.println(".navbar a:hover {background-color: #333;}");
      out.println(".active {background-color: #04AA6D;}");
      out.println("@media screen and (max-width: 500px) {.navbar {flex-direction: column; text-align: center;}.navbar a {padding: 12px; border-bottom: 1px solid #777;}}");
      out.println(".container {padding: 20px; margin-top: 60px;}"); // Add margin to avoid overlap with navbar
      out.println(".order-confirmation {text-align: center; margin-top: 50px;}");
      out.println(".order-confirmation h3 {color: #04AA6D;}");
      out.println(".sky {position: relative; width: 100%; height: 150px; overflow: hidden;}");
      out.println(".airplane {position: absolute; font-size: 30px; color: gray; transform: translateX(-100px); animation: flyAcross 4s linear infinite;}");
      out.println(".airplane:nth-child(1) { animation-delay: 0s; }");
      out.println(".airplane:nth-child(2) { animation-delay: 2s; }");
      out.println("@keyframes flyAcross {");
      out.println("  0% { transform: translateX(-100px); }");
      out.println("  100% { transform: translateX(100vw); }");
      out.println("}");
      out.println("</style>");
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

      String custName = request.getParameter("cust_name");
      String custEmail = request.getParameter("cust_email");
      String custPhone = request.getParameter("cust_phone");

      try (
         Connection conn = DriverManager.getConnection(
               "jdbc:mysql://localhost:3306/ebookshop?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC",
               "myuser", "xxxx");
         Statement stmt = conn.createStatement();
      ) {
         if (cart != null && !cart.isEmpty()) {
            for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            String bookId = entry.getKey();
            int quantity = entry.getValue();

            // Check the current stock for the book
            String checkStockSql = "SELECT qty, title FROM books WHERE id = " + bookId;
            ResultSet rset = stmt.executeQuery(checkStockSql);

            if (rset.next()) {
                  int currentStock = rset.getInt("qty");
                  String bookTitle = rset.getString("title");

                  if (currentStock < quantity) {
                     // If stock is insufficient, show an error message for this book
                     out.println("<div style='text-align: center; margin: 20px 0;'>");
                     out.println("<p style='color: red; font-size: 18px; font-weight: bold;'>Your order for \"" + bookTitle + "\" is cancelled due to out of stock.</p>");
                     out.println("</div>");
                  } else {
                     // If stock is sufficient, update the books table
                     String updateBooksSql = "UPDATE books SET qty = qty - " + quantity + " WHERE id = " + bookId;
                     stmt.executeUpdate(updateBooksSql);

                     // Insert into the order_records table
                     String orderId = UUID.randomUUID().toString();
                     String insertOrderSql = "INSERT INTO order_records (order_id, id, qty_ordered, cust_name, cust_email, cust_phone) " +
                                             "VALUES ('" + orderId + "', " + bookId + ", " + quantity + ", '" + custName + "', '" + custEmail + "', '" + custPhone + "')";
                     stmt.executeUpdate(insertOrderSql);
                  }
            }
         }

         // Clear the cart after processing the order
         cart.clear();

         out.println("<div class='order-confirmation'>");
         out.println("<h3>Your order has been confirmed.</h3>");
         out.println("<p>Thank you for your order.</p>");
         out.println("</div>");

         // Add the airplane animation
         out.println("<div class='sky'>");
         out.println("<div class='airplane'>✈️</div>");
         out.println("<div class='airplane'>✈️</div>");
         out.println("</div>");
      } else {
         out.println("<h3>No items in the cart. Please add items to your cart before placing an order.</h3>");
      }
      } catch (SQLException ex) {
         out.println("<p>Error: " + ex.getMessage() + "</p>");
         ex.printStackTrace();
      }

      out.println("</div>");
      out.println("</body></html>");
      out.close();
   }

   @Override
   public void doPost(HttpServletRequest request, HttpServletResponse response)
               throws ServletException, IOException {
      doGet(request, response);
   }
}