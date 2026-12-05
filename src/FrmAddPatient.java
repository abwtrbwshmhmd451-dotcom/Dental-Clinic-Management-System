import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

public class FrmAddPatient extends javax.swing.JFrame {

    private JTextField txtSearch, txtName, txtPhone, txtAge;
    private JComboBox<String> cmbGender;
    private JTable tblPatients;
    private DefaultTableModel model;
    private JPanel glass;
    private Point dragOffset;

    public FrmAddPatient() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dental Clinic Management System");
        setUndecorated(true);
        setSize(new java.awt.Dimension(1100, 650));
        setResizable(false);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new java.awt.BorderLayout());

        getContentPane().add(buildTitleBar(), java.awt.BorderLayout.NORTH);
        getContentPane().add(buildSidebar(), java.awt.BorderLayout.WEST);
        getContentPane().add(buildContent(), java.awt.BorderLayout.CENTER);
        buildGlass();
    }

    private JPanel buildTitleBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(new java.awt.Color(24, 44, 84));
        bar.setPreferredSize(new Dimension(0, 36));
        bar.setBorder(new EmptyBorder(0, 16, 0, 8));

        JLabel title = new JLabel("Dental Clinic Management System");
        title.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        title.setForeground(new java.awt.Color(255, 255, 255));
        bar.add(title, BorderLayout.WEST);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 4));
        controls.setOpaque(false);

        JButton btnMin = windowIconButton(0);
        btnMin.addActionListener(e -> setState(Frame.ICONIFIED));

        JButton btnMax = windowIconButton(1);
        btnMax.setEnabled(false);

        JButton btnClose = windowIconButton(2);
        btnClose.addActionListener(e -> System.exit(0));

        controls.add(btnMin);
        controls.add(btnMax);
        controls.add(btnClose);
        bar.add(controls, BorderLayout.EAST);

        bar.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                dragOffset = e.getPoint();
            }
        });
        bar.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                Point curr = e.getLocationOnScreen();
                setLocation(curr.x - dragOffset.x, curr.y - dragOffset.y);
            }
        });

        return bar;
    }

    private JButton windowIconButton(int type) {
        JButton b = new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isRollover() && isEnabled()) {
                    g2.setColor(type == 2 ? new java.awt.Color(217, 56, 58) : new java.awt.Color(255, 255, 255, 30));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                }
                g2.setColor(isEnabled() ? new java.awt.Color(255, 255, 255) : new java.awt.Color(255, 255, 255, 110));
                g2.setStroke(new BasicStroke(1.3f));
                int cx = getWidth() / 2;
                int cy = getHeight() / 2;
                if (type == 0) {
                    g2.drawLine(cx - 5, cy, cx + 5, cy);
                } else if (type == 1) {
                    g2.drawRect(cx - 5, cy - 4, 10, 8);
                } else {
                    g2.drawLine(cx - 4, cy - 4, cx + 4, cy + 4);
                    g2.drawLine(cx + 4, cy - 4, cx - 4, cy + 4);
                }
                g2.dispose();
            }
        };
        b.setPreferredSize(new Dimension(30, 26));
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JPanel buildSidebar() {
        JPanel p = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, new java.awt.Color(30, 58, 110), 0, getHeight(), new java.awt.Color(59, 94, 158)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        p.setPreferredSize(new Dimension(215, 0));

        JLabel logo = new JLabel("DC", SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new java.awt.Color(255, 255, 255));
                g2.fillOval(0, 0, getWidth() - 1, getHeight() - 1);
                super.paintComponent(g);
            }
        };
        logo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        logo.setForeground(new java.awt.Color(30, 58, 110));
        logo.setBounds(18, 20, 42, 42);
        p.add(logo);

        JLabel title = new JLabel("<html>DENTAL CLINIC<br>SYSTEM</html>");
        title.setFont(new Font("Segoe UI", Font.BOLD, 11));
        title.setForeground(new java.awt.Color(255, 255, 255));
        title.setBounds(70, 20, 135, 42);
        p.add(title);

        String[] icons = {"\u2302", "\u263a", "\u25a6", "\u2263", "\u25c9", "\u2699"};
        String[] names = {"Dashboard", "Patients", "Appointments", "Invoices", "Notifications", "Settings"};
        int y = 94;
        for (int i = 0; i < names.length; i++) {
            p.add(menuItem(icons[i], names[i], y, i == 1));
            y += 48;
        }

        JSeparator sep = new JSeparator();
        sep.setForeground(new java.awt.Color(94, 127, 190));
        sep.setBounds(16, 515, 183, 1);
        p.add(sep);
        p.add(menuItem("\u21e5", "Logout", 530, false));
        return p;
    }

    private JPanel menuItem(String icon, String text, int y, boolean active) {
        JPanel item = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                if (active) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(new java.awt.Color(255, 255, 255));
                    g2.fillRoundRect(10, 0, getWidth() - 16, getHeight(), 14, 14);
                    g2.dispose();
                }
            }
        };
        item.setBounds(0, y, 215, 40);
        item.setOpaque(false);

        Color fg = active ? new java.awt.Color(30, 58, 110) : new java.awt.Color(255, 255, 255);
        JLabel ic = new JLabel(icon, SwingConstants.CENTER);
        ic.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 15));
        ic.setForeground(fg);
        ic.setBounds(22, 6, 26, 28);

        JLabel tx = new JLabel(text);
        tx.setFont(new Font("Segoe UI", active ? Font.BOLD : Font.PLAIN, 13));
        tx.setForeground(fg);
        tx.setBounds(58, 5, 140, 30);

        item.add(ic);
        item.add(tx);
        item.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return item;
    }

    private JPanel buildContent() {
        JPanel p = new JPanel(null);
        p.setBackground(new java.awt.Color(238, 242, 248));

        txtSearch = new JTextField("Search patient...") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new java.awt.Color(255, 255, 255));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        txtSearch.setOpaque(false);
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtSearch.setForeground(new java.awt.Color(154, 166, 189));
        txtSearch.setBorder(new CompoundBorder(new RoundedBorder(new java.awt.Color(221, 228, 240), 12), new EmptyBorder(0, 16, 0, 36)));
        txtSearch.setBounds(28, 28, 650, 44);
        txtSearch.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (txtSearch.getText().equals("Search patient...")) {
                    txtSearch.setText("");
                    txtSearch.setForeground(new java.awt.Color(64, 64, 64));
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (txtSearch.getText().isEmpty()) {
                    txtSearch.setText("Search patient...");
                    txtSearch.setForeground(new java.awt.Color(154, 166, 189));
                }
            }
        });
        p.add(txtSearch);

        JButton btnAdd = createRoundedButton("+  Add Patient", true, 12);
        btnAdd.setBounds(700, 28, 158, 44);
        btnAdd.addActionListener(e -> showForm());
        p.add(btnAdd);

        model = new DefaultTableModel(new Object[]{"Name", "Phone", "Age", "Actions"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        model.addRow(new Object[]{"Ahmad Ali", "0791234567", "25", "\ud83d\udc41      \u270e      \ud83d\uddd1"});
        model.addRow(new Object[]{"Sara Ahmad", "0789876543", "30", "\ud83d\udc41      \u270e      \ud83d\uddd1"});
        model.addRow(new Object[]{"Mohamad Noor", "0795554433", "28", "\ud83d\udc41      \u270e      \ud83d\uddd1"});
        model.addRow(new Object[]{"Lina Hasan", "0777654321", "26", "\ud83d\udc41      \u270e      \ud83d\uddd1"});
        model.addRow(new Object[]{"Omar Saleh", "0781122334", "32", "\ud83d\udc41      \u270e      \ud83d\uddd1"});

        tblPatients = new JTable(model);
        tblPatients.setRowHeight(62);
        tblPatients.setShowVerticalLines(false);
        tblPatients.setGridColor(new java.awt.Color(230, 236, 245));
        tblPatients.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 13));
        tblPatients.setForeground(new java.awt.Color(51, 51, 51));
        tblPatients.setIntercellSpacing(new Dimension(0, 1));
        tblPatients.getColumnModel().getColumn(0).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean s, boolean f, int r, int c) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(t, v, s, f, r, c);
                l.setFont(new Font("Segoe UI", Font.BOLD, 12));
                l.setForeground(new java.awt.Color(30, 58, 110));
                l.setBorder(new EmptyBorder(0, 20, 0, 0));
                return l;
            }
        });
        tblPatients.getColumnModel().getColumn(1).setPreferredWidth(230);
        tblPatients.getColumnModel().getColumn(2).setPreferredWidth(110);
        tblPatients.getColumnModel().getColumn(3).setPreferredWidth(180);
        styleHeader();

        JScrollPane sp = new JScrollPane(tblPatients);
        sp.setBorder(new LineBorder(new java.awt.Color(221, 228, 240)));
        sp.getViewport().setBackground(new java.awt.Color(255, 255, 255));
        sp.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        sp.setBounds(28, 98, 830, 356);
        p.add(sp);

        JPanel pager = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        pager.setOpaque(false);
        pager.setBounds(28, 478, 830, 34);
        String[] pg = {"\u2039", "1", "2", "3", "\u203a"};
        for (String s : pg) {
            boolean sel = s.equals("1");
            boolean arrow = s.equals("\u2039") || s.equals("\u203a");
            JButton b = createRoundedButton(s, sel, 8);
            b.setPreferredSize(new Dimension(arrow ? 28 : 32, 32));
            if (arrow) {
                b.setContentAreaFilled(false);
                b.setOpaque(false);
                b.setBorder(null);
                b.setForeground(new java.awt.Color(122, 136, 165));
            }
            pager.add(b);
        }
        p.add(pager);
        return p;
    }

    private void styleHeader() {
        JTableHeader h = tblPatients.getTableHeader();
        h.setPreferredSize(new Dimension(0, 44));
        h.setReorderingAllowed(false);
        h.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean s, boolean f, int r, int c) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(t, v, s, f, r, c);
                l.setBackground(new java.awt.Color(246, 248, 252));
                l.setForeground(new java.awt.Color(91, 107, 140));
                l.setFont(new Font("Segoe UI", Font.BOLD, 12));
                l.setBorder(new EmptyBorder(0, 20, 0, 0));
                l.setHorizontalAlignment(SwingConstants.LEFT);
                l.setOpaque(true);
                return l;
            }
        });
    }

    private void buildGlass() {
        glass = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(new java.awt.Color(22, 38, 69, 130));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        glass.setOpaque(false);
        glass.addMouseListener(new MouseAdapter() {});
        glass.addMouseMotionListener(new MouseMotionAdapter() {});

        JPanel card = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new java.awt.Color(255, 255, 255));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 22, 22);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBounds(0, 0, 430, 480);

        JLabel title = new JLabel("Add New Patient");
        title.setFont(new Font("Segoe UI", Font.BOLD, 15));
        title.setForeground(new java.awt.Color(30, 58, 110));
        title.setBounds(28, 24, 300, 28);
        card.add(title);

        JButton close = new JButton("\u2715");
        close.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 13));
        close.setForeground(new java.awt.Color(85, 85, 85));
        close.setBorderPainted(false);
        close.setContentAreaFilled(false);
        close.setFocusPainted(false);
        close.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        close.setBounds(376, 24, 30, 28);
        close.addActionListener(e -> hideForm());
        card.add(close);

        txtName = field("Enter full name");
        txtPhone = field("Enter phone number");
        txtAge = field("Enter age");

        cmbGender = createStyledComboBox(new String[]{"Select gender", "Male", "Female"});

        addRow(card, "Full Name", txtName, 74);
        addRow(card, "Phone Number", txtPhone, 156);
        addRow(card, "Age", txtAge, 238);
        card.add(label("Gender", 320));
        cmbGender.setBounds(28, 343, 374, 42);
        card.add(cmbGender);

        JButton cancel = createRoundedButton("Cancel", false, 10);
        cancel.setBounds(28, 408, 179, 44);
        cancel.addActionListener(e -> hideForm());
        card.add(cancel);

        JButton save = createRoundedButton("Save", true, 10);
        save.setBounds(223, 408, 179, 44);
        save.addActionListener(e -> savePatient());
        card.add(save);

        glass.add(card);
        glass.putClientProperty("card", card);
        glass.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                card.setLocation((glass.getWidth() - card.getWidth()) / 2, (glass.getHeight() - card.getHeight()) / 2);
            }
        });
        setGlassPane(glass);
        glass.setVisible(true);
    }

    private JComboBox<String> createStyledComboBox(String[] items) {
        JComboBox<String> cb = new JComboBox<String>(items) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new java.awt.Color(255, 255, 255));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        cb.setOpaque(false);
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cb.setForeground(new java.awt.Color(154, 166, 189));
        cb.setBackground(new java.awt.Color(255, 255, 255));
        cb.setBorder(new CompoundBorder(new RoundedBorder(new java.awt.Color(213, 223, 236), 10), new EmptyBorder(0, 10, 0, 8)));
        cb.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton arrow = new JButton() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(new java.awt.Color(154, 166, 189));
                        int cx = getWidth() / 2;
                        int cy = getHeight() / 2;
                        Polygon p = new Polygon(
                                new int[]{cx - 4, cx + 4, cx},
                                new int[]{cy - 2, cy - 2, cy + 3},
                                3
                        );
                        g2.fill(p);
                        g2.dispose();
                    }
                };
                arrow.setBorderPainted(false);
                arrow.setContentAreaFilled(false);
                arrow.setFocusPainted(false);
                arrow.setOpaque(false);
                return arrow;
            }
        });
        cb.addActionListener(e -> cb.setForeground(cb.getSelectedIndex() == 0 ? new java.awt.Color(154, 166, 189) : new java.awt.Color(64, 64, 64)));
        return cb;
    }

    private JLabel label(String text, int y) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(new java.awt.Color(30, 58, 110));
        l.setBounds(28, y, 300, 20);
        return l;
    }

    private void addRow(JPanel card, String text, JTextField f, int y) {
        card.add(label(text, y));
        f.setBounds(28, y + 23, 374, 42);
        card.add(f);
    }

    private JTextField field(final String hint) {
        final JTextField f = new JTextField(hint) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new java.awt.Color(255, 255, 255));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        f.setOpaque(false);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.setForeground(new java.awt.Color(154, 166, 189));
        f.setBorder(new CompoundBorder(new RoundedBorder(new java.awt.Color(213, 223, 236), 10), new EmptyBorder(0, 14, 0, 14)));
        f.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (f.getText().equals(hint)) {
                    f.setText("");
                    f.setForeground(new java.awt.Color(64, 64, 64));
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (f.getText().trim().isEmpty()) {
                    f.setText(hint);
                    f.setForeground(new java.awt.Color(154, 166, 189));
                }
            }
        });
        f.putClientProperty("hint", hint);
        return f;
    }

    private String value(JTextField f) {
        String hint = (String) f.getClientProperty("hint");
        String t = f.getText().trim();
        return t.equals(hint) ? "" : t;
    }

    private void reset(JTextField f) {
        f.setText((String) f.getClientProperty("hint"));
        f.setForeground(new java.awt.Color(154, 166, 189));
    }

    private JButton createRoundedButton(String text, boolean primary, int radius) {
        JButton b = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(primary ? new java.awt.Color(30, 58, 110) : new java.awt.Color(255, 255, 255));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
                g2.setColor(primary ? new java.awt.Color(30, 58, 110) : new java.awt.Color(213, 223, 236));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setForeground(primary ? new java.awt.Color(255, 255, 255) : new java.awt.Color(30, 58, 110));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void showForm() {
        glass.setVisible(true);
        Component card = (Component) glass.getClientProperty("card");
        card.setLocation((glass.getWidth() - card.getWidth()) / 2, (glass.getHeight() - card.getHeight()) / 2);
    }

    private void hideForm() {
        glass.setVisible(false);
        reset(txtName);
        reset(txtPhone);
        reset(txtAge);
        cmbGender.setSelectedIndex(0);
    }

    private void savePatient() {
        String name = value(txtName), phone = value(txtPhone), age = value(txtAge);
        if (name.isEmpty() || phone.isEmpty() || age.isEmpty() || cmbGender.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Integer.parseInt(age);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a number.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        model.addRow(new Object[]{name, phone, age, "\ud83d\udc41      \u270e      \ud83d\uddd1"});
        hideForm();
    }

    private static class RoundedBorder extends AbstractBorder {
        private final Color color;
        private final int radius;

        RoundedBorder(Color color, int radius) {
            this.color = color;
            this.radius = radius;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2.dispose();
        }
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmAddPatient.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmAddPatient().setVisible(true);
            }
        });
    }
}
