@WebServlet("/getCategories")
public class CategoryServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Set response type to JSON
        response.setContentType("application/json");

        // Retrieve categories from database
        List<String> categories = getCategoriesFromDatabase(); // You should implement this method

        // Convert categories list to JSON and send as response
        Gson gson = new Gson();
        String categoriesJson = gson.toJson(categories);
        response.getWriter().write(categoriesJson);
    }

    private List<String> getCategoriesFromDatabase() {
        List<String> categories = new ArrayList<>();
        
        // JDBC code to connect to the database and retrieve categories
        // Example SQL query: SELECT DISTINCT category FROM books
        String sql = "SELECT DISTINCT category FROM books";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                categories.add(rs.getString("category"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return categories;
    }
}
