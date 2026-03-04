import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Melvina
 */
public class ReportExample {
    
    public static Connection connection;
    public static Statement statement;
    
    public static void main(String[] args) {
        String csvFilePath = "C:\\Users\\Melvina\\Documents\\NetBeansProjects\\ReportExample\\src\\documents\\Data_Mahasiswa.csv";
        
        try {
            String url = "jdbc:mysql://localhost/db_report";
            String user = "root";
            String pass = "";
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, pass);
            statement = connection.createStatement();
            
            String sql = "SELECT * FROM tbl_report_mahasiswa";
            ResultSet resultSet = statement.executeQuery(sql);
            
            try (BufferedWriter fileWriter = new BufferedWriter(new FileWriter(csvFilePath))) {
                fileWriter.write("mahasiswa_name, mahasiswa_phone, mahasiswa_address, mahasiswa_email");
                fileWriter.newLine();
                
                while (resultSet.next()) {
                    String mahasiswaName = resultSet.getString("mahasiswa_name");
                    String mahasiswaPhone = resultSet.getString("mahasiswa_phone");
                    String mahasiswaAddress = resultSet.getString("mahasiswa_address");
                    String mahasiswaEmail = resultSet.getString("mahasiswa_email");
                    
                    String line = String.format("%s, %s, %s, %s",
                            mahasiswaName, mahasiswaPhone, mahasiswaAddress, mahasiswaEmail);
                    fileWriter.write(line);
                    fileWriter.newLine();
                }
            }            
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
