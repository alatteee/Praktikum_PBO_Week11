import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class POSApp extends JFrame {

    public POSApp() {
        setTitle("POIN Off-Sales - Java Swing");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        initUI();

        setVisible(true);
    }

    private void initUI() {
        // Panel utama untuk kiri dan kanan
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 10, 0)); // kiri-kanan
        add(mainPanel, BorderLayout.CENTER);

        // =============== PANEL KIRI ===============
        JPanel panelKiri = new JPanel(new BorderLayout(5, 5));
        panelKiri.setBorder(BorderFactory.createTitledBorder("Produk"));

        // tabel produk
        String[] kolomProduk = { "ID", "Nama Produk", "Harga (Rp)" };
        Object[][] dataProduk = {
                { "P001", "Air Mineral 600ml", 3000 },
                { "P002", "Kopi Sachet", 5000 },
                { "P003", "Roti isi", 8000 },
                { "P004", "Snack Keripik", 6000 },
                { "P005", "Minuman Botol", 12000 }
        };
        JTable tabelProduk = new JTable(new DefaultTableModel(dataProduk, kolomProduk));
        JScrollPane scrollProduk = new JScrollPane(tabelProduk);

        // bawah kiri: qty dan tombol Add to Cart
        JPanel bawahKiri = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bawahKiri.add(new JLabel("Qty:"));
        JTextField qtyField = new JTextField("1", 5);
        bawahKiri.add(qtyField);
        JButton addButton = new JButton("Add to Cart");
        bawahKiri.add(addButton);

        panelKiri.add(scrollProduk, BorderLayout.CENTER);
        panelKiri.add(bawahKiri, BorderLayout.SOUTH);

        // =============== PANEL KANAN ===============
        JPanel panelKanan = new JPanel(new BorderLayout(5, 5));
        panelKanan.setBorder(BorderFactory.createTitledBorder("Keranjang"));

        // tabel keranjang
        String[] kolomKeranjang = { "ID", "Nama Produk", "Qty", "Harga", "Subtotal" };
        DefaultTableModel modelKeranjang = new DefaultTableModel(kolomKeranjang, 0);
        JTable tabelKeranjang = new JTable(modelKeranjang);
        JScrollPane scrollKeranjang = new JScrollPane(tabelKeranjang);
        panelKanan.add(scrollKeranjang, BorderLayout.CENTER);

        // panel bawah kanan (total, tombol, dan struk)
        JPanel panelBawah = new JPanel(new BorderLayout(5, 5));

        JPanel totalPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST; // rata kiri
        gbc.insets = new Insets(4, 10, 4, 10); // jarak antar komponen

        JLabel totalLabel = new JLabel("Total: Rp0,00");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JLabel pointsLabel = new JLabel("Points: 0");
        JButton checkoutBtn = new JButton("Checkout");
        JButton cetakBtn = new JButton("Cetak");
        JLabel strukLabel = new JLabel("Struk:");

        // urutan komponen ke bawah
        gbc.gridx = 0;
        gbc.gridy = 0;
        totalPanel.add(totalLabel, gbc);
        gbc.gridy++;
        totalPanel.add(pointsLabel, gbc);
        gbc.gridy++;
        totalPanel.add(checkoutBtn, gbc);
        gbc.gridy++;
        totalPanel.add(cetakBtn, gbc);
        gbc.gridy++;
        totalPanel.add(strukLabel, gbc);

        // area struk
        JTextArea strukArea = new JTextArea(6, 25);
        JScrollPane scrollStruk = new JScrollPane(strukArea);

        panelBawah.add(totalPanel, BorderLayout.NORTH);
        panelBawah.add(scrollStruk, BorderLayout.CENTER);

        panelKanan.add(panelBawah, BorderLayout.SOUTH);

        // tambahkan panel ke mainPanel
        mainPanel.add(panelKiri);
        mainPanel.add(panelKanan);
    }

    public static void main(String[] args) {
        new POSApp();
    }
}
