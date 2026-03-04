import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 *
 * @author Melvina
 */
public class ReportExcel {

    public static Connection connection;
    public static Statement statement;

    public static void main(String[] args) {
        String excelFilePath = "C:\\Users\\Melvina\\Documents\\NetBeansProjects\\ReportExample\\src\\documents\\Data_Mahasiswa.xlsx";

        try {
            String url = "jdbc:mysql://localhost/db_report";
            String user = "root";
            String pass = "";
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, pass);
            statement = connection.createStatement();

            String sql = "SELECT * FROM tbl_report_mahasiswa";
            ResultSet resultSet = statement.executeQuery(sql);

            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Data Mahasiswa");

            // Create header row
            Row headerRow = sheet.createRow(0);
            String[] headers = {"mahasiswa_name", "mahasiswa_phone", "mahasiswa_address", "mahasiswa_email"};
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            // Write data rows
            int rowCount = 1;
            while (resultSet.next()) {
                Row row = sheet.createRow(rowCount++);
                row.createCell(0).setCellValue(resultSet.getString("mahasiswa_name"));
                row.createCell(1).setCellValue(resultSet.getString("mahasiswa_phone"));
                row.createCell(2).setCellValue(resultSet.getString("mahasiswa_address"));
                row.createCell(3).setCellValue(resultSet.getString("mahasiswa_email"));
            }

            // Write the output to a file
            try (FileOutputStream fileOut = new FileOutputStream(excelFilePath)) {
                workbook.write(fileOut);
            }

            // Closing the workbook
            workbook.close();

        } catch (ClassNotFoundException | SQLException | IOException ex) {
            System.err.println("Koneksi Gagal! " + ex.getMessage());
        } finally {
            try {
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException ex) {
                System.err.println("Error closing resources: " + ex.getMessage());
            }
        }
    }
}
