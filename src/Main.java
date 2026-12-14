
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Main extends JFrame {

    // Car obyektini yaratish
    private Car car = new Car();

    // Ekrandagi ma'lumotlar
    private final JLabel carTitleLbl =
            new JLabel("", SwingConstants.CENTER);

    private final JLabel speedLbl =
            new JLabel("0", SwingConstants.CENTER);

    private final JLabel statusLbl =
            new JLabel("", SwingConstants.CENTER);

    private final JProgressBar speedBar = new JProgressBar();

    // Avtomobil ma'lumotlarini kiritish maydonlari
    private final JTextField brandF = new JTextField("BMW");
    private final JTextField modelF = new JTextField("M5 Competition");
    private final JTextField yearF = new JTextField("2025");
    private final JTextField maxF = new JTextField("300");

    // Asosiy konstruktor
    public Main() {

        setTitle("Avtomobil Boshqaruv Modeli - Digital Cockpit");
        setSize(820, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(15, 23, 42));
        setLayout(new BorderLayout(15, 15));

        // 1. Yuqori sarlavha
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(new Color(30, 41, 59));
        top.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel hdr = new JLabel(
                "DIGITAL COCKPIT - AVTOMOBIL BOSHQARUVI"
        );

        hdr.setFont(new Font("Segoe UI", Font.BOLD, 17));
        hdr.setForeground(new Color(56, 189, 248));

        top.add(hdr, BorderLayout.WEST);
        add(top, BorderLayout.NORTH);

        // 2. Markaziy spidometr paneli
        JPanel center = new JPanel(new GridLayout(4, 1, 5, 5));
        center.setBackground(new Color(30, 41, 59));
        center.setBorder(new EmptyBorder(20, 25, 20, 25));

        carTitleLbl.setFont(
                new Font("Segoe UI", Font.BOLD, 20)
        );
        carTitleLbl.setForeground(Color.WHITE);

        speedLbl.setFont(
                new Font("Consolas", Font.BOLD, 68)
        );
        speedLbl.setForeground(new Color(52, 211, 153));

        speedBar.setStringPainted(true);
        speedBar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        speedBar.setBackground(new Color(15, 23, 42));

        statusLbl.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );
        statusLbl.setForeground(new Color(148, 163, 184));

        center.add(carTitleLbl);
        center.add(speedLbl);
        center.add(speedBar);
        center.add(statusLbl);

        // 3. Gaz va tormoz tugmalari
        JPanel pedals = new JPanel(
                new GridLayout(1, 5, 8, 0)
        );

        pedals.setBackground(new Color(15, 23, 42));
        pedals.setBorder(new EmptyBorder(0, 15, 15, 15));

        JButton bMinus20 = btn("-20 Tormoz",
                new Color(239, 68, 68));

        JButton bMinus5 = btn("-5 Sekinlash",
                new Color(249, 115, 22));

        JButton bStop = btn("STOP (0)",
                new Color(100, 116, 139));

        JButton bPlus5 = btn("+5 Gaz",
                new Color(16, 185, 129));

        JButton bPlus20 = btn("+20 Turbo",
                new Color(14, 165, 233));

        // Tugmalarga hodisalar biriktirish
        bMinus20.addActionListener(e -> {
            car.brake(20);
            updateUI();
        });

        bMinus5.addActionListener(e -> {
            car.brake(5);
            updateUI();
        });

        bStop.addActionListener(e -> {
            car.stop();
            updateUI();
        });

        bPlus5.addActionListener(e -> {
            car.accelerate(5);
            updateUI();
        });

        bPlus20.addActionListener(e -> {
            car.accelerate(20);
            updateUI();
        });

        pedals.add(bMinus20);
        pedals.add(bMinus5);
        pedals.add(bStop);
        pedals.add(bPlus5);
        pedals.add(bPlus20);

        JPanel leftWrap = new JPanel(new BorderLayout(10, 10));
        leftWrap.setBackground(new Color(15, 23, 42));
        leftWrap.setBorder(new EmptyBorder(0, 15, 0, 0));

        leftWrap.add(center, BorderLayout.CENTER);
        leftWrap.add(pedals, BorderLayout.SOUTH);

        add(leftWrap, BorderLayout.CENTER);

        // 4. O'ng tomondagi sozlamalar paneli
        JPanel right = new JPanel(
                new GridLayout(6, 2, 6, 10)
        );

        right.setPreferredSize(new Dimension(280, 0));
        right.setBackground(new Color(30, 41, 59));
        right.setBorder(new EmptyBorder(15, 15, 15, 15));

        JButton setBtn = btn(
                "Avtomobilni O'rnatish",
                new Color(56, 189, 248)
        );

        setBtn.setForeground(new Color(15, 23, 42));

        setBtn.addActionListener(e -> applyCar());

        right.add(lbl("Marka:"));
        right.add(brandF);

        right.add(lbl("Model:"));
        right.add(modelF);

        right.add(lbl("Ishlab chiqarilgan yil:"));
        right.add(yearF);

        right.add(lbl("Max tezlik chegarasi:"));
        right.add(maxF);

        right.add(new JLabel());
        right.add(new JLabel());

        right.add(new JLabel());
        right.add(setBtn);

        JPanel rightWrap = new JPanel(new BorderLayout());
        rightWrap.setBackground(new Color(15, 23, 42));
        rightWrap.setBorder(new EmptyBorder(0, 0, 15, 15));

        rightWrap.add(right, BorderLayout.CENTER);

        add(rightWrap, BorderLayout.EAST);

        // Boshlang'ich ekranni yangilash
        updateUI();
    }

    // Yorliq yaratish metodi
    private JLabel lbl(String t) {
        JLabel l = new JLabel(t);
        l.setForeground(new Color(203, 213, 225));
        return l;
    }

    // Tugma yaratish metodi
    private JButton btn(String t, Color bg) {

        JButton b = new JButton(t);

        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setFocusPainted(false);

        return b;
    }

    // Yangi avtomobil ma'lumotlarini o'rnatish
    private void applyCar() {

        try {
            String b = brandF.getText().trim();
            String m = modelF.getText().trim();

            int y = Integer.parseInt(yearF.getText().trim());
            int mx = Integer.parseInt(maxF.getText().trim());

            if (b.isEmpty() || m.isEmpty()
                    || y < 1900 || y > 2100 || mx < 60) {

                throw new IllegalArgumentException();
            }

            car = new Car(b, m, y, mx);

            updateUI();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ma'lumotlarni to'g'ri kiriting!\n" +
                            "Marka va model bo'sh bo'lmasin.\n" +
                            "Yil 1900-2100 oralig'ida bo'lsin.\n" +
                            "Maksimal tezlik kamida 60 bo'lsin."
            );
        }
    }

    // Ekrandagi ma'lumotlarni yangilash
    private void updateUI() {

        int s = car.getSpeed();
        int mx = car.getMaxSpeed();

        carTitleLbl.setText(
                car.getBrand() + " " +
                        car.getModel() + " (" +
                        car.getYear() + ")"
        );

        speedLbl.setText(s + " km/h");

        speedBar.setMaximum(mx);
        speedBar.setValue(s);

        speedBar.setString(s + " / " + mx + " km/soat");

        if (s == 0) {

            speedLbl.setForeground(new Color(148, 163, 184));
            speedBar.setForeground(new Color(100, 116, 139));

            statusLbl.setText("HOLAT: TO'XTAB TURIBDI");

        } else if (s >= mx) {

            speedLbl.setForeground(new Color(239, 68, 68));
            speedBar.setForeground(new Color(239, 68, 68));

            statusLbl.setText(
                    "DIQQAT: MAKSIMAL TEZLIK CHEGARASIGA YETDI!"
            );

        } else if (s > mx * 0.7) {

            speedLbl.setForeground(new Color(245, 158, 11));
            speedBar.setForeground(new Color(245, 158, 11));

            statusLbl.setText(
                    "HOLAT: YUQORI TEZLIKDA HARAKATLANMOQDA"
            );

        } else {

            speedLbl.setForeground(new Color(52, 211, 153));
            speedBar.setForeground(new Color(16, 185, 129));

            statusLbl.setText(
                    "HOLAT: NORMAL HARAKATLANMOQDA"
            );
        }
    }

    // Dasturni ishga tushirish
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}
