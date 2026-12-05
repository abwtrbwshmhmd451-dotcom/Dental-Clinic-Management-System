import java.awt.*;
import javax.swing.*;

public class FrmPatientsList extends javax.swing.JFrame {

    public FrmPatientsList() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        pnlRoot = new javax.swing.JPanel();
        pnlSide = new javax.swing.JPanel();
        lblLogo = new CircleLabel();
        lblSystem = new javax.swing.JLabel();
        pnlDashboard = new javax.swing.JPanel();
        lblDashboardIcon = new javax.swing.JLabel();
        lblDashboard = new javax.swing.JLabel();
        pnlPatients = new javax.swing.JPanel();
        lblPatientsIcon = new javax.swing.JLabel();
        lblPatients = new javax.swing.JLabel();
        pnlAppointments = new javax.swing.JPanel();
        lblAppointmentsIcon = new javax.swing.JLabel();
        lblAppointments = new javax.swing.JLabel();
        pnlInvoices = new javax.swing.JPanel();
        lblInvoicesIcon = new javax.swing.JLabel();
        lblInvoices = new javax.swing.JLabel();
        pnlNotifications = new javax.swing.JPanel();
        lblNotificationsIcon = new javax.swing.JLabel();
        lblNotifications = new javax.swing.JLabel();
        pnlSettings = new javax.swing.JPanel();
        lblSettingsIcon = new javax.swing.JLabel();
        lblSettings = new javax.swing.JLabel();
        pnlSeparator = new javax.swing.JPanel();
        pnlLogout = new javax.swing.JPanel();
        lblLogoutIcon = new javax.swing.JLabel();
        lblLogout = new javax.swing.JLabel();
        lblSearchIcon = new javax.swing.JLabel();
        txtSearch = new SearchField();
        btnAdd = new javax.swing.JButton();
        pnlTable = new javax.swing.JPanel();
        pnlHeader = new javax.swing.JPanel();
        lblHeadName = new javax.swing.JLabel();
        lblHeadPhone = new javax.swing.JLabel();
        lblHeadAge = new javax.swing.JLabel();
        lblHeadActions = new javax.swing.JLabel();
        pnlRow1 = new javax.swing.JPanel();
        lblName1 = new javax.swing.JLabel();
        lblPhone1 = new javax.swing.JLabel();
        lblAge1 = new javax.swing.JLabel();
        lblView1 = new EyeLabel();
        lblEdit1 = new javax.swing.JLabel();
        lblDelete1 = new TrashLabel();
        pnlRow2 = new javax.swing.JPanel();
        lblName2 = new javax.swing.JLabel();
        lblPhone2 = new javax.swing.JLabel();
        lblAge2 = new javax.swing.JLabel();
        lblView2 = new EyeLabel();
        lblEdit2 = new javax.swing.JLabel();
        lblDelete2 = new TrashLabel();
        pnlRow3 = new javax.swing.JPanel();
        lblName3 = new javax.swing.JLabel();
        lblPhone3 = new javax.swing.JLabel();
        lblAge3 = new javax.swing.JLabel();
        lblView3 = new EyeLabel();
        lblEdit3 = new javax.swing.JLabel();
        lblDelete3 = new TrashLabel();
        pnlRow4 = new javax.swing.JPanel();
        lblName4 = new javax.swing.JLabel();
        lblPhone4 = new javax.swing.JLabel();
        lblAge4 = new javax.swing.JLabel();
        lblView4 = new EyeLabel();
        lblEdit4 = new javax.swing.JLabel();
        lblDelete4 = new TrashLabel();
        pnlRow5 = new javax.swing.JPanel();
        lblName5 = new javax.swing.JLabel();
        lblPhone5 = new javax.swing.JLabel();
        lblAge5 = new javax.swing.JLabel();
        lblView5 = new EyeLabel();
        lblEdit5 = new javax.swing.JLabel();
        lblDelete5 = new TrashLabel();
        lblPrev = new javax.swing.JLabel();
        lblPage1 = new javax.swing.JLabel();
        lblPage2 = new javax.swing.JLabel();
        lblPage3 = new javax.swing.JLabel();
        lblNext = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dental Clinic Management System");
        setResizable(false);

        pnlRoot.setBackground(new java.awt.Color(238, 242, 248));
        pnlRoot.setPreferredSize(new java.awt.Dimension(1100, 544));
        pnlRoot.setLayout(null);

        pnlSide.setBackground(new java.awt.Color(30, 58, 110));
        pnlSide.setLayout(null);

        lblLogo.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblLogo.setBackground(new java.awt.Color(255, 255, 255));
        lblLogo.setForeground(new java.awt.Color(30, 58, 110));
        lblLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogo.setText("DC");
        pnlSide.add(lblLogo);
        lblLogo.setBounds(18, 16, 40, 40);

        lblSystem.setFont(new java.awt.Font("SansSerif", 1, 11));
        lblSystem.setForeground(new java.awt.Color(255, 255, 255));
        lblSystem.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblSystem.setText("<html>DENTAL CLINIC<br>SYSTEM</html>");
        pnlSide.add(lblSystem);
        lblSystem.setBounds(66, 16, 140, 40);

        pnlDashboard.setOpaque(false);
        pnlDashboard.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlDashboard.setLayout(null);

        lblDashboardIcon.setFont(new java.awt.Font("SansSerif", 0, 16));
        lblDashboardIcon.setForeground(new java.awt.Color(255, 255, 255));
        lblDashboardIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDashboardIcon.setText("\u2302");
        pnlDashboard.add(lblDashboardIcon);
        lblDashboardIcon.setBounds(14, 5, 28, 28);

        lblDashboard.setFont(new java.awt.Font("SansSerif", 0, 13));
        lblDashboard.setForeground(new java.awt.Color(255, 255, 255));
        lblDashboard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblDashboard.setText("Dashboard");
        pnlDashboard.add(lblDashboard);
        lblDashboard.setBounds(50, 4, 140, 30);

        pnlSide.add(pnlDashboard);
        pnlDashboard.setBounds(12, 84, 196, 38);

        pnlPatients.setOpaque(true);
        pnlPatients.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlPatients.setBackground(new java.awt.Color(255, 255, 255));
        pnlPatients.setLayout(null);

        lblPatientsIcon.setFont(new java.awt.Font("SansSerif", 0, 16));
        lblPatientsIcon.setForeground(new java.awt.Color(30, 58, 110));
        lblPatientsIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPatientsIcon.setText("\u263a");
        pnlPatients.add(lblPatientsIcon);
        lblPatientsIcon.setBounds(14, 5, 28, 28);

        lblPatients.setFont(new java.awt.Font("SansSerif", 1, 13));
        lblPatients.setForeground(new java.awt.Color(30, 58, 110));
        lblPatients.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblPatients.setText("Patients");
        pnlPatients.add(lblPatients);
        lblPatients.setBounds(50, 4, 140, 30);

        pnlSide.add(pnlPatients);
        pnlPatients.setBounds(12, 130, 196, 38);

        pnlAppointments.setOpaque(false);
        pnlAppointments.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlAppointments.setLayout(null);

        lblAppointmentsIcon.setFont(new java.awt.Font("SansSerif", 0, 16));
        lblAppointmentsIcon.setForeground(new java.awt.Color(255, 255, 255));
        lblAppointmentsIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAppointmentsIcon.setText("\u25a6");
        pnlAppointments.add(lblAppointmentsIcon);
        lblAppointmentsIcon.setBounds(14, 5, 28, 28);

        lblAppointments.setFont(new java.awt.Font("SansSerif", 0, 13));
        lblAppointments.setForeground(new java.awt.Color(255, 255, 255));
        lblAppointments.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblAppointments.setText("Appointments");
        pnlAppointments.add(lblAppointments);
        lblAppointments.setBounds(50, 4, 140, 30);

        pnlSide.add(pnlAppointments);
        pnlAppointments.setBounds(12, 176, 196, 38);

        pnlInvoices.setOpaque(false);
        pnlInvoices.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlInvoices.setLayout(null);

        lblInvoicesIcon.setFont(new java.awt.Font("SansSerif", 0, 16));
        lblInvoicesIcon.setForeground(new java.awt.Color(255, 255, 255));
        lblInvoicesIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblInvoicesIcon.setText("\u2263");
        pnlInvoices.add(lblInvoicesIcon);
        lblInvoicesIcon.setBounds(14, 5, 28, 28);

        lblInvoices.setFont(new java.awt.Font("SansSerif", 0, 13));
        lblInvoices.setForeground(new java.awt.Color(255, 255, 255));
        lblInvoices.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblInvoices.setText("Invoices");
        pnlInvoices.add(lblInvoices);
        lblInvoices.setBounds(50, 4, 140, 30);

        pnlSide.add(pnlInvoices);
        pnlInvoices.setBounds(12, 222, 196, 38);

        pnlNotifications.setOpaque(false);
        pnlNotifications.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlNotifications.setLayout(null);

        lblNotificationsIcon.setFont(new java.awt.Font("SansSerif", 0, 16));
        lblNotificationsIcon.setForeground(new java.awt.Color(255, 255, 255));
        lblNotificationsIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNotificationsIcon.setText("\u25c9");
        pnlNotifications.add(lblNotificationsIcon);
        lblNotificationsIcon.setBounds(14, 5, 28, 28);

        lblNotifications.setFont(new java.awt.Font("SansSerif", 0, 13));
        lblNotifications.setForeground(new java.awt.Color(255, 255, 255));
        lblNotifications.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblNotifications.setText("Notifications");
        pnlNotifications.add(lblNotifications);
        lblNotifications.setBounds(50, 4, 140, 30);

        pnlSide.add(pnlNotifications);
        pnlNotifications.setBounds(12, 268, 196, 38);

        pnlSettings.setOpaque(false);
        pnlSettings.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlSettings.setLayout(null);

        lblSettingsIcon.setFont(new java.awt.Font("SansSerif", 0, 16));
        lblSettingsIcon.setForeground(new java.awt.Color(255, 255, 255));
        lblSettingsIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSettingsIcon.setText("\u2699");
        pnlSettings.add(lblSettingsIcon);
        lblSettingsIcon.setBounds(14, 5, 28, 28);

        lblSettings.setFont(new java.awt.Font("SansSerif", 0, 13));
        lblSettings.setForeground(new java.awt.Color(255, 255, 255));
        lblSettings.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblSettings.setText("Settings");
        pnlSettings.add(lblSettings);
        lblSettings.setBounds(50, 4, 140, 30);

        pnlSide.add(pnlSettings);
        pnlSettings.setBounds(12, 314, 196, 38);

        pnlSeparator.setBackground(new java.awt.Color(111, 143, 207));
        pnlSeparator.setLayout(null);

        pnlSide.add(pnlSeparator);
        pnlSeparator.setBounds(18, 464, 184, 1);

        pnlLogout.setOpaque(false);
        pnlLogout.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlLogout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlLogoutMouseClicked(evt);
            }
        });
        pnlLogout.setLayout(null);

        lblLogoutIcon.setFont(new java.awt.Font("SansSerif", 0, 16));
        lblLogoutIcon.setForeground(new java.awt.Color(255, 255, 255));
        lblLogoutIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogoutIcon.setText("\u21e5");
        pnlLogout.add(lblLogoutIcon);
        lblLogoutIcon.setBounds(14, 5, 28, 28);

        lblLogout.setFont(new java.awt.Font("SansSerif", 0, 13));
        lblLogout.setForeground(new java.awt.Color(255, 255, 255));
        lblLogout.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblLogout.setText("Logout");
        pnlLogout.add(lblLogout);
        lblLogout.setBounds(50, 4, 140, 30);

        pnlSide.add(pnlLogout);
        pnlLogout.setBounds(12, 475, 196, 38);

        pnlRoot.add(pnlSide);
        pnlSide.setBounds(0, 0, 220, 544);

        lblSearchIcon.setFont(new java.awt.Font("SansSerif", 0, 20));
        lblSearchIcon.setForeground(new java.awt.Color(122, 136, 165));
        lblSearchIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSearchIcon.setText("\u2315");
        pnlRoot.add(lblSearchIcon);
        lblSearchIcon.setBounds(844, 34, 32, 32);

        txtSearch.setFont(new java.awt.Font("SansSerif", 0, 13));
        txtSearch.setBackground(new java.awt.Color(255, 255, 255));
        txtSearch.setForeground(new java.awt.Color(51, 51, 51));
        txtSearch.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(221, 228, 240)), javax.swing.BorderFactory.createEmptyBorder(0, 20, 0, 50)));
        pnlRoot.add(txtSearch);
        txtSearch.setBounds(244, 28, 640, 44);

        btnAdd.setFont(new java.awt.Font("SansSerif", 1, 13));
        btnAdd.setBackground(new java.awt.Color(30, 58, 110));
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("+  Add Patient");
        btnAdd.setContentAreaFilled(false);
        btnAdd.setOpaque(true);
        btnAdd.setFocusPainted(false);
        btnAdd.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(30, 58, 110)));
        btnAdd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        pnlRoot.add(btnAdd);
        btnAdd.setBounds(908, 28, 170, 44);

        pnlTable.setBackground(new java.awt.Color(255, 255, 255));
        pnlTable.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(221, 228, 240)));
        pnlTable.setLayout(null);

        pnlHeader.setBackground(new java.awt.Color(244, 247, 251));
        pnlHeader.setLayout(null);

        lblHeadName.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblHeadName.setForeground(new java.awt.Color(91, 107, 140));
        lblHeadName.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblHeadName.setText("Name");
        pnlHeader.add(lblHeadName);
        lblHeadName.setBounds(19, 10, 150, 24);

        lblHeadPhone.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblHeadPhone.setForeground(new java.awt.Color(91, 107, 140));
        lblHeadPhone.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblHeadPhone.setText("Phone");
        pnlHeader.add(lblHeadPhone);
        lblHeadPhone.setBounds(209, 10, 150, 24);

        lblHeadAge.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblHeadAge.setForeground(new java.awt.Color(91, 107, 140));
        lblHeadAge.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblHeadAge.setText("Age");
        pnlHeader.add(lblHeadAge);
        lblHeadAge.setBounds(449, 10, 60, 24);

        lblHeadActions.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblHeadActions.setForeground(new java.awt.Color(91, 107, 140));
        lblHeadActions.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblHeadActions.setText("Actions");
        pnlHeader.add(lblHeadActions);
        lblHeadActions.setBounds(615, 10, 100, 24);

        pnlTable.add(pnlHeader);
        pnlHeader.setBounds(1, 1, 832, 43);

        pnlRow1.setBackground(new java.awt.Color(230, 236, 245));
        pnlRow1.setLayout(null);

        pnlTable.add(pnlRow1);
        pnlRow1.setBounds(1, 44, 832, 1);

        lblName1.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblName1.setForeground(new java.awt.Color(30, 58, 110));
        lblName1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblName1.setText("Ahmad Ali");
        pnlTable.add(lblName1);
        lblName1.setBounds(20, 59, 170, 28);

        lblPhone1.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblPhone1.setForeground(new java.awt.Color(51, 51, 51));
        lblPhone1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblPhone1.setText("0791234567");
        pnlTable.add(lblPhone1);
        lblPhone1.setBounds(210, 59, 160, 28);

        lblAge1.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblAge1.setForeground(new java.awt.Color(51, 51, 51));
        lblAge1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblAge1.setText("25");
        pnlTable.add(lblAge1);
        lblAge1.setBounds(450, 59, 60, 28);

        lblView1.setForeground(new java.awt.Color(30, 58, 110));
        lblView1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblView1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblView1MouseClicked(evt);
            }
        });
        pnlTable.add(lblView1);
        lblView1.setBounds(612, 59, 30, 28);

        lblEdit1.setFont(new java.awt.Font("SansSerif", 0, 18));
        lblEdit1.setForeground(new java.awt.Color(30, 58, 110));
        lblEdit1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblEdit1.setText("\u270e");
        lblEdit1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblEdit1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblEdit1MouseClicked(evt);
            }
        });
        pnlTable.add(lblEdit1);
        lblEdit1.setBounds(658, 59, 28, 28);

        lblDelete1.setForeground(new java.awt.Color(192, 80, 77));
        lblDelete1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDelete1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDelete1MouseClicked(evt);
            }
        });
        pnlTable.add(lblDelete1);
        lblDelete1.setBounds(700, 59, 24, 28);

        pnlRow2.setBackground(new java.awt.Color(230, 236, 245));
        pnlRow2.setLayout(null);

        pnlTable.add(pnlRow2);
        pnlRow2.setBounds(1, 102, 832, 1);

        lblName2.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblName2.setForeground(new java.awt.Color(30, 58, 110));
        lblName2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblName2.setText("Sara Ahmad");
        pnlTable.add(lblName2);
        lblName2.setBounds(20, 117, 170, 28);

        lblPhone2.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblPhone2.setForeground(new java.awt.Color(51, 51, 51));
        lblPhone2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblPhone2.setText("0789876543");
        pnlTable.add(lblPhone2);
        lblPhone2.setBounds(210, 117, 160, 28);

        lblAge2.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblAge2.setForeground(new java.awt.Color(51, 51, 51));
        lblAge2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblAge2.setText("30");
        pnlTable.add(lblAge2);
        lblAge2.setBounds(450, 117, 60, 28);

        lblView2.setForeground(new java.awt.Color(30, 58, 110));
        lblView2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblView2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblView2MouseClicked(evt);
            }
        });
        pnlTable.add(lblView2);
        lblView2.setBounds(612, 117, 30, 28);

        lblEdit2.setFont(new java.awt.Font("SansSerif", 0, 18));
        lblEdit2.setForeground(new java.awt.Color(30, 58, 110));
        lblEdit2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblEdit2.setText("\u270e");
        lblEdit2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblEdit2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblEdit2MouseClicked(evt);
            }
        });
        pnlTable.add(lblEdit2);
        lblEdit2.setBounds(658, 117, 28, 28);

        lblDelete2.setForeground(new java.awt.Color(192, 80, 77));
        lblDelete2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDelete2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDelete2MouseClicked(evt);
            }
        });
        pnlTable.add(lblDelete2);
        lblDelete2.setBounds(700, 117, 24, 28);

        pnlRow3.setBackground(new java.awt.Color(230, 236, 245));
        pnlRow3.setLayout(null);

        pnlTable.add(pnlRow3);
        pnlRow3.setBounds(1, 160, 832, 1);

        lblName3.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblName3.setForeground(new java.awt.Color(30, 58, 110));
        lblName3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblName3.setText("Mohamad Noor");
        pnlTable.add(lblName3);
        lblName3.setBounds(20, 175, 170, 28);

        lblPhone3.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblPhone3.setForeground(new java.awt.Color(51, 51, 51));
        lblPhone3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblPhone3.setText("0795554433");
        pnlTable.add(lblPhone3);
        lblPhone3.setBounds(210, 175, 160, 28);

        lblAge3.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblAge3.setForeground(new java.awt.Color(51, 51, 51));
        lblAge3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblAge3.setText("28");
        pnlTable.add(lblAge3);
        lblAge3.setBounds(450, 175, 60, 28);

        lblView3.setForeground(new java.awt.Color(30, 58, 110));
        lblView3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblView3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblView3MouseClicked(evt);
            }
        });
        pnlTable.add(lblView3);
        lblView3.setBounds(612, 175, 30, 28);

        lblEdit3.setFont(new java.awt.Font("SansSerif", 0, 18));
        lblEdit3.setForeground(new java.awt.Color(30, 58, 110));
        lblEdit3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblEdit3.setText("\u270e");
        lblEdit3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblEdit3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblEdit3MouseClicked(evt);
            }
        });
        pnlTable.add(lblEdit3);
        lblEdit3.setBounds(658, 175, 28, 28);

        lblDelete3.setForeground(new java.awt.Color(192, 80, 77));
        lblDelete3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDelete3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDelete3MouseClicked(evt);
            }
        });
        pnlTable.add(lblDelete3);
        lblDelete3.setBounds(700, 175, 24, 28);

        pnlRow4.setBackground(new java.awt.Color(230, 236, 245));
        pnlRow4.setLayout(null);

        pnlTable.add(pnlRow4);
        pnlRow4.setBounds(1, 218, 832, 1);

        lblName4.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblName4.setForeground(new java.awt.Color(30, 58, 110));
        lblName4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblName4.setText("Lina Hasan");
        pnlTable.add(lblName4);
        lblName4.setBounds(20, 233, 170, 28);

        lblPhone4.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblPhone4.setForeground(new java.awt.Color(51, 51, 51));
        lblPhone4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblPhone4.setText("0777654321");
        pnlTable.add(lblPhone4);
        lblPhone4.setBounds(210, 233, 160, 28);

        lblAge4.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblAge4.setForeground(new java.awt.Color(51, 51, 51));
        lblAge4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblAge4.setText("26");
        pnlTable.add(lblAge4);
        lblAge4.setBounds(450, 233, 60, 28);

        lblView4.setForeground(new java.awt.Color(30, 58, 110));
        lblView4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblView4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblView4MouseClicked(evt);
            }
        });
        pnlTable.add(lblView4);
        lblView4.setBounds(612, 233, 30, 28);

        lblEdit4.setFont(new java.awt.Font("SansSerif", 0, 18));
        lblEdit4.setForeground(new java.awt.Color(30, 58, 110));
        lblEdit4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblEdit4.setText("\u270e");
        lblEdit4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblEdit4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblEdit4MouseClicked(evt);
            }
        });
        pnlTable.add(lblEdit4);
        lblEdit4.setBounds(658, 233, 28, 28);

        lblDelete4.setForeground(new java.awt.Color(192, 80, 77));
        lblDelete4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDelete4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDelete4MouseClicked(evt);
            }
        });
        pnlTable.add(lblDelete4);
        lblDelete4.setBounds(700, 233, 24, 28);

        pnlRow5.setBackground(new java.awt.Color(230, 236, 245));
        pnlRow5.setLayout(null);

        pnlTable.add(pnlRow5);
        pnlRow5.setBounds(1, 276, 832, 1);

        lblName5.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblName5.setForeground(new java.awt.Color(30, 58, 110));
        lblName5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblName5.setText("Omar Saleh");
        pnlTable.add(lblName5);
        lblName5.setBounds(20, 291, 170, 28);

        lblPhone5.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblPhone5.setForeground(new java.awt.Color(51, 51, 51));
        lblPhone5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblPhone5.setText("0781122334");
        pnlTable.add(lblPhone5);
        lblPhone5.setBounds(210, 291, 160, 28);

        lblAge5.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblAge5.setForeground(new java.awt.Color(51, 51, 51));
        lblAge5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblAge5.setText("32");
        pnlTable.add(lblAge5);
        lblAge5.setBounds(450, 291, 60, 28);

        lblView5.setForeground(new java.awt.Color(30, 58, 110));
        lblView5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblView5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblView5MouseClicked(evt);
            }
        });
        pnlTable.add(lblView5);
        lblView5.setBounds(612, 291, 30, 28);

        lblEdit5.setFont(new java.awt.Font("SansSerif", 0, 18));
        lblEdit5.setForeground(new java.awt.Color(30, 58, 110));
        lblEdit5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblEdit5.setText("\u270e");
        lblEdit5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblEdit5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblEdit5MouseClicked(evt);
            }
        });
        pnlTable.add(lblEdit5);
        lblEdit5.setBounds(658, 291, 28, 28);

        lblDelete5.setForeground(new java.awt.Color(192, 80, 77));
        lblDelete5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDelete5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDelete5MouseClicked(evt);
            }
        });
        pnlTable.add(lblDelete5);
        lblDelete5.setBounds(700, 291, 24, 28);

        pnlRoot.add(pnlTable);
        pnlTable.setBounds(244, 100, 834, 334);

        lblPrev.setFont(new java.awt.Font("SansSerif", 0, 18));
        lblPrev.setForeground(new java.awt.Color(122, 136, 165));
        lblPrev.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPrev.setText("\u2039");
        lblPrev.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlRoot.add(lblPrev);
        lblPrev.setBounds(570, 454, 30, 34);

        lblPage1.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblPage1.setForeground(new java.awt.Color(255, 255, 255));
        lblPage1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPage1.setText("1");
        lblPage1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblPage1.setOpaque(true);
        lblPage1.setBackground(new java.awt.Color(30, 58, 110));
        lblPage1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(30, 58, 110)));
        pnlRoot.add(lblPage1);
        lblPage1.setBounds(610, 454, 34, 34);

        lblPage2.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblPage2.setForeground(new java.awt.Color(30, 58, 110));
        lblPage2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPage2.setText("2");
        lblPage2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblPage2.setOpaque(true);
        lblPage2.setBackground(new java.awt.Color(255, 255, 255));
        lblPage2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(221, 228, 240)));
        pnlRoot.add(lblPage2);
        lblPage2.setBounds(654, 454, 34, 34);

        lblPage3.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblPage3.setForeground(new java.awt.Color(30, 58, 110));
        lblPage3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPage3.setText("3");
        lblPage3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblPage3.setOpaque(true);
        lblPage3.setBackground(new java.awt.Color(255, 255, 255));
        lblPage3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(221, 228, 240)));
        pnlRoot.add(lblPage3);
        lblPage3.setBounds(698, 454, 34, 34);

        lblNext.setFont(new java.awt.Font("SansSerif", 0, 18));
        lblNext.setForeground(new java.awt.Color(122, 136, 165));
        lblNext.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNext.setText("\u203a");
        lblNext.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlRoot.add(lblNext);
        lblNext.setBounds(742, 454, 30, 34);

        getContentPane().add(pnlRoot, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void pnlLogoutMouseClicked(java.awt.event.MouseEvent evt) {
        dispose();
    }

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {
        JOptionPane.showMessageDialog(this, "Add Patient");
    }

    private void lblView1MouseClicked(java.awt.event.MouseEvent evt) {
        JOptionPane.showMessageDialog(this, "View: " + lblName1.getText());
    }

    private void lblEdit1MouseClicked(java.awt.event.MouseEvent evt) {
        JOptionPane.showMessageDialog(this, "Edit: " + lblName1.getText());
    }

    private void lblDelete1MouseClicked(java.awt.event.MouseEvent evt) {
        confirmDelete(lblName1.getText());
    }

    private void lblView2MouseClicked(java.awt.event.MouseEvent evt) {
        JOptionPane.showMessageDialog(this, "View: " + lblName2.getText());
    }

    private void lblEdit2MouseClicked(java.awt.event.MouseEvent evt) {
        JOptionPane.showMessageDialog(this, "Edit: " + lblName2.getText());
    }

    private void lblDelete2MouseClicked(java.awt.event.MouseEvent evt) {
        confirmDelete(lblName2.getText());
    }

    private void lblView3MouseClicked(java.awt.event.MouseEvent evt) {
        JOptionPane.showMessageDialog(this, "View: " + lblName3.getText());
    }

    private void lblEdit3MouseClicked(java.awt.event.MouseEvent evt) {
        JOptionPane.showMessageDialog(this, "Edit: " + lblName3.getText());
    }

    private void lblDelete3MouseClicked(java.awt.event.MouseEvent evt) {
        confirmDelete(lblName3.getText());
    }

    private void lblView4MouseClicked(java.awt.event.MouseEvent evt) {
        JOptionPane.showMessageDialog(this, "View: " + lblName4.getText());
    }

    private void lblEdit4MouseClicked(java.awt.event.MouseEvent evt) {
        JOptionPane.showMessageDialog(this, "Edit: " + lblName4.getText());
    }

    private void lblDelete4MouseClicked(java.awt.event.MouseEvent evt) {
        confirmDelete(lblName4.getText());
    }

    private void lblView5MouseClicked(java.awt.event.MouseEvent evt) {
        JOptionPane.showMessageDialog(this, "View: " + lblName5.getText());
    }

    private void lblEdit5MouseClicked(java.awt.event.MouseEvent evt) {
        JOptionPane.showMessageDialog(this, "Edit: " + lblName5.getText());
    }

    private void lblDelete5MouseClicked(java.awt.event.MouseEvent evt) {
        confirmDelete(lblName5.getText());
    }

    private void confirmDelete(String name) {
        JOptionPane.showConfirmDialog(this, "Delete " + name + "?", "Confirm", JOptionPane.YES_NO_OPTION);
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmPatientsList.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new FrmPatientsList().setVisible(true));
    }

    static class CircleLabel extends JLabel {
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillOval(0, 0, getWidth() - 1, getHeight() - 1);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    static class EyeLabel extends JLabel {
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getForeground());
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawOval(4, 7, 22, 14);
            g2.fillOval(11, 10, 8, 8);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    static class TrashLabel extends JLabel {
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getForeground());
            g2.setStroke(new BasicStroke(1.5f));
            g2.fillRect(3, 6, 17, 2);
            g2.drawRect(6, 10, 11, 13);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    static class SearchField extends JTextField {
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getText().isEmpty() && !isFocusOwner()) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                g2.setColor(new Color(154, 166, 189));
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString("Search patient...", 20, (getHeight() - fm.getHeight()) / 2 + fm.getAscent());
                g2.dispose();
            }
        }
    }

    private javax.swing.JButton btnAdd;
    private javax.swing.JLabel lblAge1;
    private javax.swing.JLabel lblAge2;
    private javax.swing.JLabel lblAge3;
    private javax.swing.JLabel lblAge4;
    private javax.swing.JLabel lblAge5;
    private javax.swing.JLabel lblAppointments;
    private javax.swing.JLabel lblAppointmentsIcon;
    private javax.swing.JLabel lblDashboard;
    private javax.swing.JLabel lblDashboardIcon;
    private javax.swing.JLabel lblDelete1;
    private javax.swing.JLabel lblDelete2;
    private javax.swing.JLabel lblDelete3;
    private javax.swing.JLabel lblDelete4;
    private javax.swing.JLabel lblDelete5;
    private javax.swing.JLabel lblEdit1;
    private javax.swing.JLabel lblEdit2;
    private javax.swing.JLabel lblEdit3;
    private javax.swing.JLabel lblEdit4;
    private javax.swing.JLabel lblEdit5;
    private javax.swing.JLabel lblHeadActions;
    private javax.swing.JLabel lblHeadAge;
    private javax.swing.JLabel lblHeadName;
    private javax.swing.JLabel lblHeadPhone;
    private javax.swing.JLabel lblInvoices;
    private javax.swing.JLabel lblInvoicesIcon;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblLogout;
    private javax.swing.JLabel lblLogoutIcon;
    private javax.swing.JLabel lblName1;
    private javax.swing.JLabel lblName2;
    private javax.swing.JLabel lblName3;
    private javax.swing.JLabel lblName4;
    private javax.swing.JLabel lblName5;
    private javax.swing.JLabel lblNext;
    private javax.swing.JLabel lblNotifications;
    private javax.swing.JLabel lblNotificationsIcon;
    private javax.swing.JLabel lblPage1;
    private javax.swing.JLabel lblPage2;
    private javax.swing.JLabel lblPage3;
    private javax.swing.JLabel lblPatients;
    private javax.swing.JLabel lblPatientsIcon;
    private javax.swing.JLabel lblPhone1;
    private javax.swing.JLabel lblPhone2;
    private javax.swing.JLabel lblPhone3;
    private javax.swing.JLabel lblPhone4;
    private javax.swing.JLabel lblPhone5;
    private javax.swing.JLabel lblPrev;
    private javax.swing.JLabel lblSearchIcon;
    private javax.swing.JLabel lblSettings;
    private javax.swing.JLabel lblSettingsIcon;
    private javax.swing.JLabel lblSystem;
    private javax.swing.JLabel lblView1;
    private javax.swing.JLabel lblView2;
    private javax.swing.JLabel lblView3;
    private javax.swing.JLabel lblView4;
    private javax.swing.JLabel lblView5;
    private javax.swing.JPanel pnlAppointments;
    private javax.swing.JPanel pnlDashboard;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlInvoices;
    private javax.swing.JPanel pnlLogout;
    private javax.swing.JPanel pnlNotifications;
    private javax.swing.JPanel pnlPatients;
    private javax.swing.JPanel pnlRoot;
    private javax.swing.JPanel pnlRow1;
    private javax.swing.JPanel pnlRow2;
    private javax.swing.JPanel pnlRow3;
    private javax.swing.JPanel pnlRow4;
    private javax.swing.JPanel pnlRow5;
    private javax.swing.JPanel pnlSeparator;
    private javax.swing.JPanel pnlSettings;
    private javax.swing.JPanel pnlSide;
    private javax.swing.JPanel pnlTable;
    private javax.swing.JTextField txtSearch;
}
