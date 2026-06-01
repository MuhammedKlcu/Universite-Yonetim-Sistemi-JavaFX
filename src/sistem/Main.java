package sistem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.sql.*;

public class Main extends Application {
    @Override
    public void start(Stage anaSahne) throws Exception {
        FXMLLoader yukleyici = new FXMLLoader(getClass().getResource("arayuz.fxml"));
        Scene sahne = new Scene(yukleyici.load(), 750, 600);
        anaSahne.setTitle("Üniversite Yönetim Sistemi (3 Rol)");
        anaSahne.setScene(sahne);
        anaSahne.show();
    }

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:universite.db");
             Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS kullanicilar (username TEXT PRIMARY KEY, password TEXT, rol TEXT)");
            st.execute("CREATE TABLE IF NOT EXISTS dersler (course_id TEXT PRIMARY KEY, course_name TEXT)");
            st.execute("CREATE TABLE IF NOT EXISTS notlar (student_id TEXT, course_id TEXT, grade INTEGER)");

            ResultSet rs = st.executeQuery("SELECT * FROM kullanicilar WHERE username = 'admin'");
            if (!rs.next()) {
                st.execute("INSERT INTO kullanicilar VALUES ('admin', '1234', 'ADMIN')");
                st.execute("INSERT INTO kullanicilar VALUES ('hoca', '1234', 'HOCA')");
                st.execute("INSERT INTO kullanicilar VALUES ('ogrenci', '1234', 'OGRENCI')");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        launch(args);
    }
}