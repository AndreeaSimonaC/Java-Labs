package Homework;
import java.io.FileWriter;
import java.sql.*;

/**
 * Generates an HTML report containing all movies from the database.
 * The data is retrieved from the "movie_report" view.
 */
public class ReportGen {

    /**
     * Generates an HTML file (report.html) with movie data.
     *
     * @throws Exception if a database or file writing error occurs
     */
public void generate() throws Exception {
        try (Connection con = Database.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM movie_report");
             FileWriter writer = new FileWriter("report.html")) {

            StringBuilder html = new StringBuilder();

            html.append("<html><body>");
            html.append("<h1>Movies Report</h1>");
            html.append("<table border='1'>");

            // Table header
            html.append("<tr><th>Title</th><th>Duration</th><th>Score</th><th>Genre</th></tr>");

            boolean hasData = false;

            // Populate table rows
            while (rs.next()) {
                hasData = true;

                html.append("<tr>");
                html.append("<td>").append(rs.getString("title")).append("</td>");
                html.append("<td>").append(rs.getInt("duration")).append("</td>");
                html.append("<td>").append(rs.getDouble("score")).append("</td>");
                html.append("<td>").append(rs.getString("genre")).append("</td>");
                html.append("</tr>");
            }

            // Handle empty result
            if (!hasData) {
                html.append("<tr><td colspan='4'>NO DATA FOUND</td></tr>");
            }

            html.append("</table>");
            html.append("</body></html>");

            writer.write(html.toString());

            System.out.println("Report generated!");
        }
    }
}