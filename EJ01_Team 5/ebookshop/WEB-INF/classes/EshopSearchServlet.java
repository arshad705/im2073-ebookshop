import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/search_result")
public class EshopSearchServlet extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Search Results</title>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");
        out.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css'>");
        out.println("<style>");
        out.println("body {font-family: Arial, Helvetica, sans-serif; margin: 0; padding: 0;}");
        out.println(".navbar {width: 100%; background-color: #555; overflow: auto; display: flex; justify-content: space-around;}");
        out.println(".navbar a {padding: 14px 20px; color: white; text-decoration: none; font-size: 17px; text-align: center; transition: background 0.3s ease-in-out;}");
        out.println(".navbar a:hover {background-color: #333;}");
        out.println(".active {background-color: #04AA6D;}");
        out.println("@media screen and (max-width: 500px) {.navbar {flex-direction: column; text-align: center;}.navbar a {padding: 12px; border-bottom: 1px solid #777;}}");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class='navbar'>");
        out.println("<a class='active' href='/ebookshop/home'><i class='fa fa-fw fa-home'></i> Home</a>");
        out.println("<a href='search.html'><i class='fa fa-fw fa-search'></i> Search</a>");
        out.println("<a href='/ebookshop/eshopcart'><i class='fa fa-fw fa-shopping-cart'></i> Cart</a>");
        out.println("<a href='login.html'><i class='fa fa-fw fa-sign-out'></i> Logout</a>");
        out.println("</div>");

        // Retrieve query parameters
        String bookName = request.getParameter("bookName");
        String minPrice = request.getParameter("minPrice");
        String maxPrice = request.getParameter("maxPrice");
        String category = request.getParameter("category");

        // Check if all parameters are empty
        if ((bookName == null || bookName.trim().isEmpty()) &&
            (minPrice == null || minPrice.trim().isEmpty()) &&
            (maxPrice == null || maxPrice.trim().isEmpty()) &&
            (category == null || category.trim().isEmpty())) {
            out.println("<h3 style='color:red;'>Error: Please enter at least one search parameter.</h3>");
            return;
        }

        try (
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ebookshop?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC",
                    "myuser", "xxxx");
            Statement stmt = conn.createStatement();
        ) {
            StringBuilder sqlStr = new StringBuilder("SELECT * FROM books WHERE 1=1");

            if (bookName != null && !bookName.trim().isEmpty()) {
                sqlStr.append(" AND title LIKE '%" + bookName + "%'");
            }
            if (minPrice != null && !minPrice.trim().isEmpty()) {
                sqlStr.append(" AND price >= " + minPrice);
            }
            if (maxPrice != null && !maxPrice.trim().isEmpty()) {
                sqlStr.append(" AND price <= " + maxPrice);
            }
            if (category != null && !category.trim().isEmpty()) {
                sqlStr.append(" AND category = '" + category + "'");
            }

            sqlStr.append(" ORDER BY title;");
            ResultSet rset = stmt.executeQuery(sqlStr.toString());

            out.println("<h2>Search Results</h2>");
            out.println("<div style='display: flex; flex-wrap: wrap;'>");

            while (rset.next()) {
                String id = rset.getString("id");
                String title = rset.getString("title");
                String price = rset.getString("price");
                String imageUrl = rset.getString("image_url");

                if (imageUrl == null || imageUrl.isEmpty()) {
                    imageUrl = "ebookshop/bookcovers/default.jpg";
                }

                out.println("<div style='width: 30%; text-align: center; margin-bottom: 20px;'>");
                out.println("<img src='" + imageUrl + "' alt='" + title + "' style='width: 150px; height: 200px; object-fit: cover;'>");
                out.println("<h4>" + title + "</h4>");
                out.println("<p>$" + price + "</p>");
                out.println("<form method='post' action='/ebookshop/search_result'>");
                out.println("<button type='submit' name='bookId' value='" + id + "'>Add to Cart</button>");
                out.println("</form>");
                out.println("</div>");
            }

            out.println("</div>");
        } catch (SQLException ex) {
            ex.printStackTrace();
            out.println("<h3>Service not available. Please try again later.</h3>");
        }
        out.close();
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {

        HttpSession session = request.getSession();
        String bookId = request.getParameter("bookId");

        if (bookId != null) {
            @SuppressWarnings("unchecked")
            Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
            if (cart == null) {
                cart = new HashMap<>();
                session.setAttribute("cart", cart);
            }
            cart.put(bookId, cart.getOrDefault(bookId, 0) + 1);
        }
        // Redirect back to the search results page
        response.sendRedirect(request.getHeader("Referer"));
    }
}