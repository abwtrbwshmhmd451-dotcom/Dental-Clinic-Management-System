import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.RoundRectangle2D;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.plaf.basic.BasicComboBoxUI;

public class FrmNewAppointment extends javax.swing.JFrame {

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH);

    private static final String[] PATIENTS = {"Ahmad Ali", "Sara Ahmad", "Mohamad Noor", "Lina Hasan", "Omar Saleh"};
    private static final String[] DENTISTS = {"Dr. Sarah", "Dr. Jalal"};
    private static final String[] TIMES = new String[21];

    static {
        for (int i = 0; i < TIMES.length; i++) {
            TIMES[i] = LocalTime.of(8, 0).plusMinutes(30L * i).format(TIME_FMT);
        }
    }

    private static final int SHADOW = 6;

    public FrmNewAppointment() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        pnlRoot = new javax.swing.JPanel();
        pnlDlgCard = new ShadowPanel(18, 0);
        lblDlgTitle = new javax.swing.JLabel();
        lblDlgClose = new javax.swing.JLabel();
        lblDlgPatient = new javax.swing.JLabel();
        cmbDlgPatient = new ComboField();
        lblDlgDentist = new javax.swing.JLabel();
        cmbDlgDentist = new ComboField();
        lblDlgDate = new javax.swing.JLabel();
        txtDlgDate = new HintField();
        lblDlgTime = new javax.swing.JLabel();
        cmbDlgTime = new ComboField();
        btnDlgCancel = new FlatButton();
        btnDlgSave = new FlatButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dental Clinic Management System");
        setResizable(false);

        pnlDlgCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlDlgCard.setLayout(null);

        lblDlgTitle.setFont(new java.awt.Font("Segoe UI", 1, 15));
        lblDlgTitle.setForeground(new java.awt.Color(30, 58, 110));
        lblDlgTitle.setText("New Appointment");
        pnlDlgCard.add(lblDlgTitle);
        lblDlgTitle.setBounds(33, 26, 250, 28);

        lblDlgClose.setFont(new java.awt.Font("Segoe UI Symbol", 0, 14));
        lblDlgClose.setForeground(new java.awt.Color(107, 122, 153));
        lblDlgClose.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDlgClose.setText("✕");
        lblDlgClose.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDlgClose.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDlgCloseMouseClicked(evt);
            }
        });
        pnlDlgCard.add(lblDlgClose);
        lblDlgClose.setBounds(383, 26, 30, 28);

        lblDlgPatient.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblDlgPatient.setForeground(new java.awt.Color(30, 58, 110));
        lblDlgPatient.setText("Patient");
        pnlDlgCard.add(lblDlgPatient);
        lblDlgPatient.setBounds(33, 72, 200, 20);

        cmbDlgPatient.setBackground(new java.awt.Color(255, 255, 255));
        cmbDlgPatient.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 236)));
        cmbDlgPatient.setFont(new java.awt.Font("Segoe UI", 0, 12));
        cmbDlgPatient.setForeground(new java.awt.Color(43, 58, 85));
        cmbDlgPatient.setHintColor(new java.awt.Color(154, 166, 189));
        cmbDlgPatient.setSelectionColor(new java.awt.Color(220, 228, 245));
        cmbDlgPatient.setPlaceholder("Select patient");
        cmbDlgPatient.setModel(new javax.swing.DefaultComboBoxModel<>(PATIENTS));
        cmbDlgPatient.setSelectedIndex(-1);
        pnlDlgCard.add(cmbDlgPatient);
        cmbDlgPatient.setBounds(31, 94, 376, 41);

        lblDlgDentist.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblDlgDentist.setForeground(new java.awt.Color(30, 58, 110));
        lblDlgDentist.setText("Dentist");
        pnlDlgCard.add(lblDlgDentist);
        lblDlgDentist.setBounds(33, 150, 200, 20);

        cmbDlgDentist.setBackground(new java.awt.Color(255, 255, 255));
        cmbDlgDentist.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 236)));
        cmbDlgDentist.setFont(new java.awt.Font("Segoe UI", 0, 12));
        cmbDlgDentist.setForeground(new java.awt.Color(43, 58, 85));
        cmbDlgDentist.setHintColor(new java.awt.Color(154, 166, 189));
        cmbDlgDentist.setSelectionColor(new java.awt.Color(220, 228, 245));
        cmbDlgDentist.setPlaceholder("Select dentist");
        cmbDlgDentist.setModel(new javax.swing.DefaultComboBoxModel<>(DENTISTS));
        cmbDlgDentist.setSelectedIndex(-1);
        pnlDlgCard.add(cmbDlgDentist);
        cmbDlgDentist.setBounds(31, 172, 376, 41);

        lblDlgDate.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblDlgDate.setForeground(new java.awt.Color(30, 58, 110));
        lblDlgDate.setText("Date");
        pnlDlgCard.add(lblDlgDate);
        lblDlgDate.setBounds(33, 228, 200, 20);

        txtDlgDate.setBackground(new java.awt.Color(255, 255, 255));
        txtDlgDate.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 236)),
                javax.swing.BorderFactory.createEmptyBorder(0, 14, 0, 14)));
        txtDlgDate.setFont(new java.awt.Font("Segoe UI", 0, 12));
        txtDlgDate.setForeground(new java.awt.Color(43, 58, 85));
        txtDlgDate.setHintColor(new java.awt.Color(154, 166, 189));
        txtDlgDate.setHint("Select date");
        pnlDlgCard.add(txtDlgDate);
        txtDlgDate.setBounds(31, 250, 376, 41);

        lblDlgTime.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblDlgTime.setForeground(new java.awt.Color(30, 58, 110));
        lblDlgTime.setText("Time");
        pnlDlgCard.add(lblDlgTime);
        lblDlgTime.setBounds(33, 305, 200, 20);

        cmbDlgTime.setBackground(new java.awt.Color(255, 255, 255));
        cmbDlgTime.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 236)));
        cmbDlgTime.setFont(new java.awt.Font("Segoe UI", 0, 12));
        cmbDlgTime.setForeground(new java.awt.Color(43, 58, 85));
        cmbDlgTime.setHintColor(new java.awt.Color(154, 166, 189));
        cmbDlgTime.setSelectionColor(new java.awt.Color(220, 228, 245));
        cmbDlgTime.setPlaceholder("Select time");
        cmbDlgTime.setModel(new javax.swing.DefaultComboBoxModel<>(TIMES));
        cmbDlgTime.setSelectedIndex(-1);
        pnlDlgCard.add(cmbDlgTime);
        cmbDlgTime.setBounds(31, 328, 376, 41);

        btnDlgCancel.setBackground(new java.awt.Color(255, 255, 255));
        btnDlgCancel.setBorderColor(new java.awt.Color(30, 58, 110));
        btnDlgCancel.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnDlgCancel.setForeground(new java.awt.Color(30, 58, 110));
        btnDlgCancel.setText("Cancel");
        btnDlgCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDlgCancelActionPerformed(evt);
            }
        });
        pnlDlgCard.add(btnDlgCancel);
        btnDlgCancel.setBounds(31, 388, 181, 44);

        btnDlgSave.setBackground(new java.awt.Color(30, 58, 110));
        btnDlgSave.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnDlgSave.setForeground(new java.awt.Color(255, 255, 255));
        btnDlgSave.setText("Save");
        btnDlgSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDlgSaveActionPerformed(evt);
            }
        });
        pnlDlgCard.add(btnDlgSave);
        btnDlgSave.setBounds(225, 388, 181, 44);

        pnlRoot.setBackground(new java.awt.Color(238, 242, 248));
        pnlRoot.setPreferredSize(new java.awt.Dimension(438, 465));
        pnlRoot.setLayout(null);
        pnlRoot.add(pnlDlgCard);
        pnlDlgCard.setBounds(0, 0, 438, 465);
        getContentPane().add(pnlRoot, java.awt.BorderLayout.CENTER);

        getRootPane().registerKeyboardAction(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dispose();
            }
        }, javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ESCAPE, 0),
                javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW);

        pack();
        setLocationRelativeTo(null);
    }

    private void lblDlgCloseMouseClicked(java.awt.event.MouseEvent evt) {
        dispose();
    }

    private void btnDlgCancelActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    private void btnDlgSaveActionPerformed(java.awt.event.ActionEvent evt) {
        if (cmbDlgPatient.getSelectedIndex() < 0 || cmbDlgDentist.getSelectedIndex() < 0
                || cmbDlgTime.getSelectedIndex() < 0 || txtDlgDate.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }
        LocalDate date;
        try {
            date = LocalDate.parse(txtDlgDate.getText().trim());
        } catch (DateTimeParseException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Date format must be yyyy-MM-dd", "Error",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        javax.swing.JOptionPane.showMessageDialog(this, "Appointment saved successfully");
        dispose();
    }

    private static Graphics2D aa(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        return g2;
    }

    private static Color shade(Color c) {
        int d = (c.getRed() + c.getGreen() + c.getBlue()) > 600 ? -12 : 14;
        return new Color(Math.max(0, Math.min(255, c.getRed() + d)),
                Math.max(0, Math.min(255, c.getGreen() + d)),
                Math.max(0, Math.min(255, c.getBlue() + d)));
    }

    private static class ShadowPanel extends javax.swing.JPanel {
        private final int arc;
        private final int header;
        private Color headerColor = new java.awt.Color(244, 247, 252);

        ShadowPanel(int arc, int header) {
            this.arc = arc;
            this.header = header;
            setOpaque(false);
        }

        public void setHeaderColor(Color c) {
            headerColor = c;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = aa(g);
            for (int i = 1; i <= SHADOW; i++) {
                g2.setColor(new Color(20, 40, 90, 9));
                int o = SHADOW - i;
                g2.fillRoundRect(o, o + 2, getWidth() - 2 * o, getHeight() - 2 * o, arc + i, arc + i);
            }
            g2.setColor(getBackground());
            g2.fillRoundRect(SHADOW, SHADOW, getWidth() - 2 * SHADOW, getHeight() - 2 * SHADOW, arc, arc);
            if (header > 0) {
                Shape old = g2.getClip();
                g2.clip(new RoundRectangle2D.Float(SHADOW, SHADOW, getWidth() - 2 * SHADOW, getHeight() - 2 * SHADOW, arc, arc));
                g2.setColor(headerColor);
                g2.fillRect(SHADOW, SHADOW, getWidth() - 2 * SHADOW, header);
                g2.setColor(shade(headerColor));
                g2.fillRect(SHADOW, SHADOW + header - 1, getWidth() - 2 * SHADOW, 1);
                g2.setClip(old);
            }
            g2.dispose();
        }
    }

    private static class FlatButton extends javax.swing.JButton {
        private Color borderColor;

        FlatButton() {
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setRolloverEnabled(true);
            setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }

        public void setBorderColor(Color c) {
            borderColor = c;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = aa(g);
            g2.setColor(getModel().isRollover() ? shade(getBackground()) : getBackground());
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
            if (borderColor != null) {
                g2.setColor(borderColor);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static class HintField extends javax.swing.JTextField {
        private String hint = "";
        private Color hintColor = new java.awt.Color(154, 166, 189);

        public void setHint(String hint) {
            this.hint = hint;
        }

        public void setHintColor(Color c) {
            hintColor = c;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getDocument().getLength() == 0) {
                Graphics2D g2 = aa(g);
                g2.setColor(hintColor);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(hint, getInsets().left, (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
                g2.dispose();
            }
        }
    }

    private static class ComboField extends javax.swing.JComboBox<String> {
        private String placeholder = "";
        private Color hintColor = new java.awt.Color(154, 166, 189);
        private Color selectionColor = new java.awt.Color(220, 228, 245);

        ComboField() {
            setUI(new BasicComboBoxUI() {
                @Override
                protected JButton createArrowButton() {
                    JButton b = new JButton("▾") {
                        @Override
                        public Color getForeground() {
                            return comboBox == null ? super.getForeground() : comboBox.getForeground();
                        }
                    };
                    b.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 14));
                    b.setContentAreaFilled(false);
                    b.setFocusPainted(false);
                    b.setFont(new java.awt.Font("Segoe UI Symbol", 0, 11));
                    return b;
                }

                @Override
                public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
                    g.setColor(comboBox.getBackground());
                    g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
                }

                @Override
                public void paintCurrentValue(Graphics g, Rectangle bounds, boolean hasFocus) {
                    super.paintCurrentValue(g, bounds, false);
                }
            });
            setMaximumRowCount(6);
            setRenderer(new DefaultListCellRenderer() {
                @Override
                public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                        boolean isSelected, boolean cellHasFocus) {
                    JLabel l = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                    l.setBorder(BorderFactory.createEmptyBorder(index >= 0 ? 8 : 0, 14, index >= 0 ? 8 : 0, 0));
                    l.setFont(ComboField.this.getFont());
                    if (value == null) {
                        l.setText(placeholder);
                        l.setForeground(hintColor);
                    } else {
                        l.setForeground(ComboField.this.getForeground());
                    }
                    l.setBackground(isSelected ? selectionColor : ComboField.this.getBackground());
                    return l;
                }
            });
        }

        public void setPlaceholder(String placeholder) {
            this.placeholder = placeholder;
        }

        public void setHintColor(Color c) {
            hintColor = c;
        }

        public void setSelectionColor(Color c) {
            selectionColor = c;
        }
    }

    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException
                | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmNewAppointment.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmNewAppointment().setVisible(true);
            }
        });
    }

    private javax.swing.JPanel pnlRoot;
    private ShadowPanel pnlDlgCard;
    private javax.swing.JLabel lblDlgTitle;
    private javax.swing.JLabel lblDlgClose;
    private javax.swing.JLabel lblDlgPatient;
    private ComboField cmbDlgPatient;
    private javax.swing.JLabel lblDlgDentist;
    private ComboField cmbDlgDentist;
    private javax.swing.JLabel lblDlgDate;
    private HintField txtDlgDate;
    private javax.swing.JLabel lblDlgTime;
    private ComboField cmbDlgTime;
    private FlatButton btnDlgCancel;
    private FlatButton btnDlgSave;
}
