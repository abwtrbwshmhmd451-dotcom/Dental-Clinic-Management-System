import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class FrmLogin2 extends javax.swing.JFrame {

    private javax.swing.JPanel jPanelLeft;
    private javax.swing.JPanel jPanelBox;
    private javax.swing.JLabel jLabelTooth;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JPanel jPanelLine;
    private javax.swing.JLabel jLabelSlogan;

    private javax.swing.JPanel jPanelRight;
    private javax.swing.JPanel jPanelForm;
    private javax.swing.JLabel jLabelHeading;
    private javax.swing.JLabel jLabelUserTitle;
    private javax.swing.JPanel jPanelUserRow;
    private javax.swing.JLabel jLabelUserIcon;
    private javax.swing.JTextField txtUsername;

    private javax.swing.JLabel jLabelPassTitle;
    private javax.swing.JPanel jPanelPassRow;
    private javax.swing.JLabel jLabelLockIcon;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JLabel jLabelEyeIcon;

    private javax.swing.JLabel jLabelRoleTitle;
    private javax.swing.JComboBox<String> cmbRole;
    private javax.swing.JButton btnLogin;

    public FrmLogin2() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanelLeft = new javax.swing.JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(
                        0, 0, new java.awt.Color(47, 75, 124),
                        0, getHeight(), new java.awt.Color(79, 106, 158)
                ));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        jPanelBox = new javax.swing.JPanel();
        jLabelTooth = new javax.swing.JLabel();
        jLabelTitle = new javax.swing.JLabel();
        jPanelLine = new javax.swing.JPanel();
        jLabelSlogan = new javax.swing.JLabel();

        jPanelRight = new javax.swing.JPanel();
        jPanelForm = new javax.swing.JPanel();
        jLabelHeading = new javax.swing.JLabel();

        jLabelUserTitle = new javax.swing.JLabel();
        jPanelUserRow = new javax.swing.JPanel();
        jLabelUserIcon = new javax.swing.JLabel();
        txtUsername = new HintTextField("Enter your username");

        jLabelPassTitle = new javax.swing.JLabel();
        jPanelPassRow = new javax.swing.JPanel();
        jLabelLockIcon = new javax.swing.JLabel();
        txtPassword = new HintPasswordField("Enter your password");
        jLabelEyeIcon = new javax.swing.JLabel();

        jLabelRoleTitle = new javax.swing.JLabel();
        cmbRole = new javax.swing.JComboBox<>();

        btnLogin = new javax.swing.JButton("LOGIN") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isRollover()) {
                    g2.setColor(new java.awt.Color(47, 75, 124));
                } else {
                    g2.setColor(new java.awt.Color(63, 90, 138));
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dental Clinic Management System");
        setResizable(false);
        setSize(new java.awt.Dimension(900, 560));
        setLocationRelativeTo(null);
        getContentPane().setLayout(new java.awt.GridLayout(1, 2));

        // --- Left Panel ---
        jPanelBox.setOpaque(false);
        jPanelBox.setLayout(new javax.swing.BoxLayout(jPanelBox, javax.swing.BoxLayout.Y_AXIS));

        jLabelTooth.setIcon(new ToothIcon(90, 100));
        jLabelTooth.setAlignmentX(CENTER_ALIGNMENT);

        jLabelTitle.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 24));
        jLabelTitle.setForeground(new java.awt.Color(255, 255, 255));
        jLabelTitle.setText("<html><div style='text-align:center'>Dental Clinic<br>Management System</div></html>");
        jLabelTitle.setAlignmentX(CENTER_ALIGNMENT);

        jPanelLine.setBackground(new java.awt.Color(255, 255, 255));
        jPanelLine.setMaximumSize(new java.awt.Dimension(100, 3));
        jPanelLine.setPreferredSize(new java.awt.Dimension(100, 3));
        jPanelLine.setAlignmentX(CENTER_ALIGNMENT);

        jLabelSlogan.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 17));
        jLabelSlogan.setForeground(new java.awt.Color(255, 255, 255));
        jLabelSlogan.setText("Your Smile, our Care");
        jLabelSlogan.setAlignmentX(CENTER_ALIGNMENT);

        jPanelBox.add(jLabelTooth);
        jPanelBox.add(Box.createVerticalStrut(15));
        jPanelBox.add(jLabelTitle);
        jPanelBox.add(Box.createVerticalStrut(25));
        jPanelBox.add(jPanelLine);
        jPanelBox.add(Box.createVerticalStrut(30));
        jPanelBox.add(jLabelSlogan);

        jPanelLeft.add(jPanelBox);
        getContentPane().add(jPanelLeft);

        // --- Right Panel ---
        jPanelRight.setBackground(new java.awt.Color(245, 245, 240));
        jPanelRight.setLayout(new java.awt.GridBagLayout());

        jPanelForm.setOpaque(false);
        jPanelForm.setPreferredSize(new java.awt.Dimension(340, 380));
        jPanelForm.setLayout(new javax.swing.BoxLayout(jPanelForm, javax.swing.BoxLayout.Y_AXIS));

        jLabelHeading.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));
        jLabelHeading.setText("Sign in to your account");
        jLabelHeading.setAlignmentX(LEFT_ALIGNMENT);

        // Username Section
        jLabelUserTitle.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 11));
        jLabelUserTitle.setForeground(new java.awt.Color(51, 51, 51));
        jLabelUserTitle.setText("USERNAME");
        jLabelUserTitle.setAlignmentX(LEFT_ALIGNMENT);

        jPanelUserRow.setBackground(new java.awt.Color(228, 232, 240));
        jPanelUserRow.setAlignmentX(LEFT_ALIGNMENT);
        jPanelUserRow.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 42));
        jPanelUserRow.setPreferredSize(new java.awt.Dimension(340, 42));
        jPanelUserRow.setLayout(new java.awt.BorderLayout());

        jLabelUserIcon.setBackground(new java.awt.Color(211, 217, 230));
        jLabelUserIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelUserIcon.setIcon(new UserIcon());
        jLabelUserIcon.setOpaque(true);
        jLabelUserIcon.setPreferredSize(new java.awt.Dimension(44, 42));

        txtUsername.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 14));
        txtUsername.setBorder(new EmptyBorder(0, 12, 0, 8));
        txtUsername.setOpaque(false);

        jPanelUserRow.add(jLabelUserIcon, java.awt.BorderLayout.WEST);
        jPanelUserRow.add(txtUsername, java.awt.BorderLayout.CENTER);

        // Password Section
        jLabelPassTitle.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 11));
        jLabelPassTitle.setForeground(new java.awt.Color(51, 51, 51));
        jLabelPassTitle.setText("PASSWORD");
        jLabelPassTitle.setAlignmentX(LEFT_ALIGNMENT);

        jPanelPassRow.setBackground(new java.awt.Color(228, 232, 240));
        jPanelPassRow.setAlignmentX(LEFT_ALIGNMENT);
        jPanelPassRow.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 42));
        jPanelPassRow.setPreferredSize(new java.awt.Dimension(340, 42));
        jPanelPassRow.setLayout(new java.awt.BorderLayout());

        jLabelLockIcon.setBackground(new java.awt.Color(211, 217, 230));
        jLabelLockIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelLockIcon.setIcon(new LockIcon());
        jLabelLockIcon.setOpaque(true);
        jLabelLockIcon.setPreferredSize(new java.awt.Dimension(44, 42));

        txtPassword.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 14));
        txtPassword.setBorder(new EmptyBorder(0, 12, 0, 8));
        txtPassword.setOpaque(false);

        jLabelEyeIcon.setIcon(new EyeIcon());
        jLabelEyeIcon.setBorder(new EmptyBorder(0, 0, 0, 10));
        jLabelEyeIcon.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        final char defaultEcho = txtPassword.getEchoChar();
        jLabelEyeIcon.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtPassword.setEchoChar(txtPassword.getEchoChar() == 0 ? defaultEcho : (char) 0);
            }
        });

        jPanelPassRow.add(jLabelLockIcon, java.awt.BorderLayout.WEST);
        jPanelPassRow.add(txtPassword, java.awt.BorderLayout.CENTER);
        jPanelPassRow.add(jLabelEyeIcon, java.awt.BorderLayout.EAST);

        // Role Section
        jLabelRoleTitle.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 11));
        jLabelRoleTitle.setForeground(new java.awt.Color(51, 51, 51));
        jLabelRoleTitle.setText("SELECT ROLE");
        jLabelRoleTitle.setAlignmentX(LEFT_ALIGNMENT);

        cmbRole.setBackground(new java.awt.Color(255, 255, 255));
        cmbRole.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 14));
        cmbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Receptionist", "Dentist", "Admin"}));
        cmbRole.setAlignmentX(LEFT_ALIGNMENT);
        cmbRole.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 42));
        cmbRole.setPreferredSize(new java.awt.Dimension(340, 42));

        // Login Button
        btnLogin.setBackground(new java.awt.Color(63, 90, 138));
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));
        btnLogin.setContentAreaFilled(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLogin.setAlignmentX(LEFT_ALIGNMENT);
        btnLogin.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 46));
        btnLogin.setPreferredSize(new java.awt.Dimension(340, 46));
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        getRootPane().setDefaultButton(btnLogin);

        // Assemble Form
        jPanelForm.add(jLabelHeading);
        jPanelForm.add(Box.createVerticalStrut(28));
        jPanelForm.add(jLabelUserTitle);
        jPanelForm.add(Box.createVerticalStrut(6));
        jPanelForm.add(jPanelUserRow);
        jPanelForm.add(Box.createVerticalStrut(18));
        jPanelForm.add(jLabelPassTitle);
        jPanelForm.add(Box.createVerticalStrut(6));
        jPanelForm.add(jPanelPassRow);
        jPanelForm.add(Box.createVerticalStrut(18));
        jPanelForm.add(jLabelRoleTitle);
        jPanelForm.add(Box.createVerticalStrut(6));
        jPanelForm.add(cmbRole);
        jPanelForm.add(Box.createVerticalStrut(24));
        jPanelForm.add(btnLogin);

        jPanelRight.add(jPanelForm);
        getContentPane().add(jPanelRight);
    }

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());
        String role = (String) cmbRole.getSelectedItem();
        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username and password.",
                    "Login", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this, "Welcome, " + role + "!");
    }

    static class HintTextField extends JTextField {
        private final String hint;
        HintTextField(String hint) { this.hint = hint; }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getText().isEmpty()) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                g2.setColor(new java.awt.Color(138, 143, 156));
                g2.setFont(getFont());
                Insets in = getInsets();
                g2.drawString(hint, in.left, (getHeight() + g2.getFontMetrics().getAscent() - g2.getFontMetrics().getDescent()) / 2);
                g2.dispose();
            }
        }
    }

    static class HintPasswordField extends JPasswordField {
        private final String hint;
        HintPasswordField(String hint) { this.hint = hint; }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getPassword().length == 0) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                g2.setColor(new java.awt.Color(138, 143, 156));
                g2.setFont(getFont());
                Insets in = getInsets();
                g2.drawString(hint, in.left, (getHeight() + g2.getFontMetrics().getAscent() - g2.getFontMetrics().getDescent()) / 2);
                g2.dispose();
            }
        }
    }

    static abstract class DrawnIcon implements Icon {
        final int w, h;
        DrawnIcon(int w, int h) { this.w = w; this.h = h; }
        public int getIconWidth()  { return w; }
        public int getIconHeight() { return h; }
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.translate(x, y);
            draw(g2);
            g2.dispose();
        }
        abstract void draw(Graphics2D g2);
    }

    static class ToothIcon extends DrawnIcon {
        ToothIcon(int w, int h) { super(w, h); }
        void draw(Graphics2D g2) {
            Path2D p = new Path2D.Double();
            p.moveTo(0.5*w, 0.18*h);
            p.curveTo(0.40*w, 0.04*h, 0.08*w, 0.00*h, 0.05*w, 0.30*h);
            p.curveTo(0.02*w, 0.55*h, 0.20*w, 0.60*h, 0.25*w, 0.80*h);
            p.curveTo(0.28*w, 0.98*h, 0.40*w, 1.00*h, 0.43*w, 0.80*h);
            p.curveTo(0.46*w, 0.66*h, 0.54*w, 0.66*h, 0.57*w, 0.80*h);
            p.curveTo(0.60*w, 1.00*h, 0.72*w, 0.98*h, 0.75*w, 0.80*h);
            p.curveTo(0.80*w, 0.60*h, 0.98*w, 0.55*h, 0.95*w, 0.30*h);
            p.curveTo(0.92*w, 0.00*h, 0.60*w, 0.04*h, 0.5*w, 0.18*h);
            p.closePath();
            g2.setColor(new java.awt.Color(255, 255, 255));
            g2.fill(p);
        }
    }

    static class UserIcon extends DrawnIcon {
        UserIcon() { super(22, 22); }
        void draw(Graphics2D g2) {
            g2.setColor(new java.awt.Color(34, 34, 34));
            g2.fill(new Ellipse2D.Double(6, 1, 10, 10));
            g2.fill(new Arc2D.Double(2, 12, 18, 18, 0, 180, Arc2D.PIE));
        }
    }

    static class LockIcon extends DrawnIcon {
        LockIcon() { super(22, 22); }
        void draw(Graphics2D g2) {
            g2.setColor(new java.awt.Color(34, 34, 34));
            g2.setStroke(new BasicStroke(2.2f));
            g2.draw(new Arc2D.Double(5, 1, 12, 14, 0, 180, Arc2D.OPEN));
            g2.fill(new RoundRectangle2D.Double(3, 9, 16, 12, 3, 3));
        }
    }

    static class EyeIcon extends DrawnIcon {
        EyeIcon() { super(26, 18); }
        void draw(Graphics2D g2) {
            g2.setColor(new java.awt.Color(34, 34, 34));
            g2.setStroke(new BasicStroke(2f));
            g2.draw(new Ellipse2D.Double(1.5, 2.5, 23, 13));
            g2.fill(new Ellipse2D.Double(8, 4.5, 10, 10));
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
            java.util.logging.Logger.getLogger(FrmLogin2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmLogin2().setVisible(true);
            }
        });
    }
}
