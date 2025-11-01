import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class FrmPenghitungKata extends javax.swing.JFrame {

 public FrmPenghitungKata() {
        initComponents();
        setLocationRelativeTo(null); // tengah layar
        realTimeHitung(); // aktifkan fitur hitung otomatis
    } // <-- Pastikan constructor ditutup DI SINI

    // === FUNGSI UTAMA PENGHITUNG ===
    private void hitungSemua() {
        String teks = txtInput.getText().trim();

        // Hitung karakter (tanpa spasi)
        int jumlahKarakter = teks.replace(" ", "").length();

        // Hitung kata
        int jumlahKata = teks.isEmpty() ? 0 : teks.split("\\s+").length;

        // Hitung kalimat (berdasarkan tanda titik, tanda seru, tanda tanya)
        int jumlahKalimat = teks.isEmpty() ? 0 : teks.split("[.!?]+").length;

        // Hitung paragraf (baris kosong dianggap pemisah paragraf)
        String[] paragrafArray = teks.split("(\\r?\\n){2,}");
        int jumlahParagraf = 0;
        if (teks.isEmpty()) {
            jumlahParagraf = 0;
        } else {
            // Jika tidak ada enter ganda, cek jika ada newline tunggal -> hitung baris non-kosong
            boolean hasDoubleNewline = teks.matches("(?s).*\\r?\\n\\s*\\r?\\n.*");
            if (hasDoubleNewline) {
                jumlahParagraf = paragrafArray.length;
            } else {
                // hitung paragraf sebagai jumlah baris non-kosong
                String[] lines = teks.split("\\r?\\n");
                int nonEmpty = 0;
                for (String line : lines) if (!line.trim().isEmpty()) nonEmpty++;
                jumlahParagraf = nonEmpty == 0 ? 1 : nonEmpty;
            }
        }

        // Tampilkan ke label
        lblKata.setText("Kata: " + jumlahKata);
        lblKarakter.setText("Karakter: " + jumlahKarakter);
        lblKalimat.setText("Kalimat: " + jumlahKalimat);
        lblParagraf.setText("Paragraf: " + jumlahParagraf);
    }

    // === FUNGSI REAL-TIME HITUNG ===
    private void realTimeHitung() {
        txtInput.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { hitungSemua(); }
            public void removeUpdate(DocumentEvent e) { hitungSemua(); }
            public void changedUpdate(DocumentEvent e) { hitungSemua(); }
        });
    }

    // === EVENT: HITUNG MANUAL ===
    private void btnHitungActionPerformed(java.awt.event.ActionEvent evt) {
        hitungSemua();
    }

    // === EVENT: CARI KATA ===
    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
        String teks = txtInput.getText().toLowerCase();
        String cari = txtCari.getText().toLowerCase().trim();

        if (cari.isEmpty()) {
            lblHasilCari.setText("Masukkan kata yang ingin dicari.");
            return;
        }

        // menghitung kemunculan kata berdasar boundary sederhana (lebih akurat dengan regex)
        String[] kataArray = teks.split("\\s+");
        int hitung = 0;
        for (String kata : kataArray) {
            // hilangkan tanda baca di awal/akhir sehingga "kata," = "kata"
            String kataBersih = kata.replaceAll("^[^a-z0-9]+|[^a-z0-9]+$", "");
            if (kataBersih.equals(cari)) hitung++;
        }

        lblHasilCari.setText("Kata '" + cari + "' muncul " + hitung + " kali.");
    }

    // === EVENT: SIMPAN KE FILE ===
    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser chooser = new JFileChooser();
        int pilihan = chooser.showSaveDialog(this);
        if (pilihan == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write("=== Hasil Penghitungan ===\n");
                writer.write(lblKata.getText() + "\n");
                writer.write(lblKarakter.getText() + "\n");
                writer.write(lblKalimat.getText() + "\n");
                writer.write(lblParagraf.getText() + "\n");
                writer.write(lblHasilCari.getText() + "\n\n");
                writer.write("=== Isi Teks ===\n" + txtInput.getText());
                JOptionPane.showMessageDialog(this, "Hasil berhasil disimpan!");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage());
            }
        }
    }         
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelMain = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        scrollPane = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtInput = new javax.swing.JTextArea();
        btnHitung = new javax.swing.JButton();
        lblKata = new javax.swing.JLabel();
        lblKarakter = new javax.swing.JLabel();
        lblKalimat = new javax.swing.JLabel();
        lblParagraf = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        lblHasilCari = new javax.swing.JLabel();
        btnSimpan = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblJudul.setText("Aplikasi Penghitung Kata");

        txtInput.setColumns(20);
        txtInput.setRows(5);
        jScrollPane1.setViewportView(txtInput);

        scrollPane.setViewportView(jScrollPane1);

        btnHitung.setText("Hitung");

        lblKata.setText("Kata :");

        lblKarakter.setText("Karakter :");

        lblKalimat.setText("Kalimat :");

        lblParagraf.setText("Paragraf :");

        btnCari.setText("Cari Kata");

        lblHasilCari.setText("Cari Kata");

        btnSimpan.setText("Simpan");

        javax.swing.GroupLayout jPanelMainLayout = new javax.swing.GroupLayout(jPanelMain);
        jPanelMain.setLayout(jPanelMainLayout);
        jPanelMainLayout.setHorizontalGroup(
            jPanelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMainLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelMainLayout.createSequentialGroup()
                        .addGroup(jPanelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelMainLayout.createSequentialGroup()
                                .addComponent(lblKata, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblKarakter, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblKalimat, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblParagraf, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 423, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 56, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelMainLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(175, 175, 175))
                    .addGroup(jPanelMainLayout.createSequentialGroup()
                        .addGroup(jPanelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelMainLayout.createSequentialGroup()
                                .addComponent(lblHasilCari)
                                .addGap(18, 18, 18)
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnCari))
                            .addGroup(jPanelMainLayout.createSequentialGroup()
                                .addComponent(btnHitung, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(34, 34, 34)
                                .addComponent(btnSimpan)))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanelMainLayout.setVerticalGroup(
            jPanelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMainLayout.createSequentialGroup()
                .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKata)
                    .addComponent(lblKarakter, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblKalimat)
                    .addComponent(lblParagraf))
                .addGap(30, 30, 30)
                .addGroup(jPanelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHasilCari)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari))
                .addGap(18, 18, 18)
                .addGroup(jPanelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHitung)
                    .addComponent(btnSimpan))
                .addContainerGap(193, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

// === MAIN METHOD ===
    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            // gunakan default jika gagal
        }

        java.awt.EventQueue.invokeLater(() -> new FrmPenghitungKata().setVisible(true));
    }



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHitung;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JPanel jPanelMain;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblHasilCari;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKalimat;
    private javax.swing.JLabel lblKarakter;
    private javax.swing.JLabel lblKata;
    private javax.swing.JLabel lblParagraf;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextArea txtInput;
    // End of variables declaration//GEN-END:variables
}
