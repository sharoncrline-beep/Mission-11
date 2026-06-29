import javax.swing.*;
import java.awt.*;

public class LoginScreen {
    public static void main(String[] args) {

        // ── VIEW: Membuat Jendela Utama (JFrame) ──────────────────────
        JFrame jendela = new JFrame("Sistem Login Rahasia");
        jendela.setSize(350, 200);
        jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jendela.setLocationRelativeTo(null); // Muncul di tengah layar

        // ── VIEW: Membuat Panel dengan GridLayout 3 Baris x 2 Kolom ──
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ── VIEW: Membuat Komponen-Komponen Form ──────────────────────
        JLabel lblUsername  = new JLabel("Username:");
        JTextField txtUsername = new JTextField();

        JLabel lblPassword  = new JLabel("Password:");
        JTextField txtPassword = new JTextField();

        JLabel lblKosong    = new JLabel(""); // Label kosong sebagai spacer
        JButton btnLogin    = new JButton("Login");

        // ── VIEW: Menempelkan semua komponen ke dalam Panel ───────────
        panel.add(lblUsername);
        panel.add(txtUsername);
        panel.add(lblPassword);
        panel.add(txtPassword);
        panel.add(lblKosong);
        panel.add(btnLogin);

        // ── VIEW: Memasukkan Panel ke JFrame ──────────────────────────
        jendela.add(panel);

        // ── CONTROLLER: Menyuntikkan Listener ke Tombol Login ─────────
        // Menggunakan Lambda Expression (Java 8+) sebagai pengganti
        // class yang implements ActionListener secara panjang
        btnLogin.addActionListener(e -> {

            // Sedot teks yang diketik user dari masing-masing JTextField
            String username = txtUsername.getText();
            String password = txtPassword.getText();

            //! IF-ELSE: Memeriksa apakah username DAN password cocok
            //! dengan kredensial yang telah ditentukan ("admin" & "12345")
            if (username.equals("admin") && password.equals("12345")) {

                //! Kondisi BENAR: username dan password sesuai → Login sukses
                JOptionPane.showMessageDialog(jendela,
                    "Login Berhasil! Selamat Datang!",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE);

            } else {

                //! Kondisi SALAH: username atau password tidak cocok → Login gagal
                JOptionPane.showMessageDialog(jendela,
                    "Login Gagal! Periksa kembali data Anda!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        });

        // ── VIEW: Menampilkan Jendela (SELALU di baris paling akhir) ──
        jendela.setVisible(true);
    }
}