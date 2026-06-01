package sistem;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import java.sql.*;

public class SistemKontrol {

    @FXML private TextField txtKullaniciAdi;
    @FXML private PasswordField txtSifre;
    @FXML private Label lblGirisDurumu;
    @FXML private VBox paneliGiris;
    @FXML private VBox paneliAna;

    @FXML private VBox kutuAdminIslemleri;
    @FXML private HBox kutuHocaIslemleri;
    @FXML private Button btnButunNotlar;

    @FXML private TextField txtYeniHesapAdi;
    @FXML private TextField txtYeniHesapSifre;
    @FXML private ComboBox<String> comboRol;

    @FXML private TextField txtDersKodu;
    @FXML private TextField txtDersAdi;
    @FXML private TextField txtOgrenciNo;
    @FXML private TextField txtHedefDersKodu;
    @FXML private TextField txtSinavNotu;

    @FXML private TextArea txtAlanLog;

    private String aktifKullanici = "";
    private String aktifRol = "";

    @FXML
    public void initialize() {
        if (comboRol != null && comboRol.getItems().isEmpty()) {
            comboRol.getItems().addAll("HOCA", "OGRENCI");
            comboRol.getSelectionModel().selectFirst();
        }
    }

    private Connection baglan() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:universite.db");
    }

    @FXML
    private void girisYap() {
        String sorgu = "SELECT * FROM kullanicilar WHERE username = ? AND password = ?";
        try (Connection conn = baglan();
             PreparedStatement ifade = conn.prepareStatement(sorgu)) {
            ifade.setString(1, txtKullaniciAdi.getText());
            ifade.setString(2, txtSifre.getText());
            ResultSet sonuc = ifade.executeQuery();

            if (sonuc.next()) {
                aktifKullanici = sonuc.getString("username");
                aktifRol = sonuc.getString("rol");

                paneliGiris.setVisible(false);
                paneliAna.setVisible(true);

                if (aktifRol.equals("ADMIN")) {
                    kutuAdminIslemleri.setVisible(true);
                    kutuAdminIslemleri.setManaged(true);
                    kutuHocaIslemleri.setVisible(false);
                    kutuHocaIslemleri.setManaged(false);
                    btnButunNotlar.setVisible(true);
                    btnButunNotlar.setManaged(true);
                    txtAlanLog.setText("Giriş Başarılı! Rol: ADMIN\nYeni kullanıcı ekleme ve sistem izleme yetkileri aktif.");
                } else if (aktifRol.equals("HOCA")) {
                    kutuAdminIslemleri.setVisible(false);
                    kutuAdminIslemleri.setManaged(false);
                    kutuHocaIslemleri.setVisible(true);
                    kutuHocaIslemleri.setManaged(true);
                    btnButunNotlar.setVisible(true);
                    btnButunNotlar.setManaged(true);
                    txtAlanLog.setText("Giriş Başarılı! Rol: HOCA\nDers açma ve not verme yetkileri aktif.");
                } else {
                    kutuAdminIslemleri.setVisible(false);
                    kutuAdminIslemleri.setManaged(false);
                    kutuHocaIslemleri.setVisible(false);
                    kutuHocaIslemleri.setManaged(false);
                    btnButunNotlar.setVisible(false);
                    btnButunNotlar.setManaged(false);
                    txtAlanLog.setText("Giriş Başarılı! Rol: ÖĞRENCİ\nSadece ders listeleme ve kendi notlarınızı görme yetkiniz var.");
                }
            } else {
                lblGirisDurumu.setText("Hatalı kullanıcı adı veya şifre!");
            }
        } catch (SQLException e) {
            lblGirisDurumu.setText("Hata: " + e.getMessage());
        }
    }

    @FXML
    private void kullaniciEkle() {
        String sorgu = "INSERT INTO kullanicilar(username, password, rol) VALUES(?, ?, ?)";
        try (Connection conn = baglan();
             PreparedStatement ifade = conn.prepareStatement(sorgu)) {
            ifade.setString(1, txtYeniHesapAdi.getText());
            ifade.setString(2, txtYeniHesapSifre.getText());
            ifade.setString(3, comboRol.getValue());
            ifade.executeUpdate();

            txtAlanLog.setText("Başarılı: Yeni " + comboRol.getValue() + " hesabı oluşturuldu -> " + txtYeniHesapAdi.getText());
            txtYeniHesapAdi.clear();
            txtYeniHesapSifre.clear();
        } catch (SQLException e) {
            txtAlanLog.setText("Hata: Bu kullanıcı adı sistemde zaten kayıtlı!");
        }
    }

    @FXML
    private void dersOlustur() {
        String sorgu = "INSERT INTO dersler(course_id, course_name) VALUES(?, ?)";
        try (Connection conn = baglan();
             PreparedStatement ifade = conn.prepareStatement(sorgu)) {
            ifade.setString(1, txtDersKodu.getText());
            ifade.setString(2, txtDersAdi.getText());
            ifade.executeUpdate();
            txtAlanLog.setText("Ders başarıyla eklendi: " + txtDersAdi.getText());
            txtDersKodu.clear();
            txtDersAdi.clear();
        } catch (SQLException e) {
            txtAlanLog.setText("Hata: Bu ders zaten ekli olabilir!");
        }
    }

    @FXML
    private void notuKaydet() {
        String sorgu = "INSERT OR REPLACE INTO notlar(student_id, course_id, grade) VALUES(?, ?, ?)";
        try (Connection conn = baglan();
             PreparedStatement ifade = conn.prepareStatement(sorgu)) {
            ifade.setString(1, txtOgrenciNo.getText());
            ifade.setString(2, txtHedefDersKodu.getText());
            ifade.setInt(3, Integer.parseInt(txtSinavNotu.getText()));
            ifade.executeUpdate();
            txtAlanLog.setText("Not başarıyla kaydedildi.");
            txtOgrenciNo.clear();
            txtHedefDersKodu.clear();
            txtSinavNotu.clear();
        } catch (Exception e) {
            txtAlanLog.setText("Hata: Verileri kontrol edin!");
        }
    }

    @FXML
    private void dersleriListele() {
        String sorgu = "SELECT * FROM dersler";
        StringBuilder sb = new StringBuilder("=== SİSTEMDEKİ DERSLER ===\n");
        try (Connection conn = baglan();
             Statement ifade = conn.createStatement();
             ResultSet rs = ifade.executeQuery(sorgu)) {
            while (rs.next()) {
                sb.append("Kod: ").append(rs.getString("course_id")).append(" | Adı: ").append(rs.getString("course_name")).append("\n");
            }
            txtAlanLog.setText(sb.toString());
        } catch (SQLException e) {
            txtAlanLog.setText("Hata: " + e.getMessage());
        }
    }

    @FXML
    private void notlariListele() {
        if (aktifRol.equals("HOCA") || aktifRol.equals("ADMIN")) {
            String sorgu = "SELECT * FROM notlar";
            StringBuilder sb = new StringBuilder("=== TÜM ÖĞRENCİLERİN NOT LİSTESİ ===\n");
            try (Connection conn = baglan();
                 Statement ifade = conn.createStatement();
                 ResultSet rs = ifade.executeQuery(sorgu)) {
                while (rs.next()) {
                    sb.append("Öğrenci No: ").append(rs.getString("student_id")).append(" | Ders: ").append(rs.getString("course_id")).append(" | Not: ").append(rs.getInt("grade")).append("\n");
                }
                txtAlanLog.setText(sb.toString());
            } catch (SQLException e) {
                txtAlanLog.setText("Hata: " + e.getMessage());
            }
        } else {
            String sorgu = "SELECT * FROM notlar WHERE student_id = ?";
            StringBuilder sb = new StringBuilder("=== KENDİ NOTLARINIZ ===\n");
            try (Connection conn = baglan();
                 PreparedStatement ifade = conn.prepareStatement(sorgu)) {
                ifade.setString(1, aktifKullanici);
                ResultSet rs = ifade.executeQuery();
                boolean notVarMi = false;
                while (rs.next()) {
                    notVarMi = true;
                    sb.append("Ders Kodu: ").append(rs.getString("course_id")).append(" | Not: ").append(rs.getInt("grade")).append("\n");
                }
                if (!notVarMi) {
                    sb.append("Henüz adınıza girilmiş bir not bulunamadı.");
                }
                txtAlanLog.setText(sb.toString());
            } catch (SQLException e) {
                txtAlanLog.setText("Hata: " + e.getMessage());
            }
        }
    }
}