

import java.awt.*;
import javax.swing.*;

public class FrmDashboard extends javax.swing.JFrame {

    public FrmDashboard() {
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
        pnlTop = new javax.swing.JPanel();
        lblMenu = new javax.swing.JLabel();
        lblWelcome = new javax.swing.JLabel();
        lblAvatar = new CircleLabel();
        pnlTotalCard = new javax.swing.JPanel();
        lblTotalIcon = new CircleLabel();
        lblTotalValue = new javax.swing.JLabel();
        lblTotalTitle = new javax.swing.JLabel();
        pnlApptsCard = new javax.swing.JPanel();
        lblApptsIcon = new CircleLabel();
        lblApptsValue = new javax.swing.JLabel();
        lblApptsTitle = new javax.swing.JLabel();
        pnlRevenueCard = new javax.swing.JPanel();
        lblRevenueIcon = new CircleLabel();
        lblRevenueValue = new javax.swing.JLabel();
        lblRevenueTitle = new javax.swing.JLabel();
        lblSection = new javax.swing.JLabel();
        btnViewAll = new javax.swing.JButton();
        pnlTable = new javax.swing.JPanel();
        pnlHeader = new javax.swing.JPanel();
        lblHeadTime = new javax.swing.JLabel();
        lblHeadPatient = new javax.swing.JLabel();
        lblHeadDentist = new javax.swing.JLabel();
        lblHeadStatus = new javax.swing.JLabel();
        pnlRow1 = new javax.swing.JPanel();
        lblTime1 = new javax.swing.JLabel();
        lblPatient1 = new javax.swing.JLabel();
        lblDentist1 = new javax.swing.JLabel();
        lblStatus1 = new RoundLabel();
        pnlRow2 = new javax.swing.JPanel();
        lblTime2 = new javax.swing.JLabel();
        lblPatient2 = new javax.swing.JLabel();
        lblDentist2 = new javax.swing.JLabel();
        lblStatus2 = new RoundLabel();
        pnlRow3 = new javax.swing.JPanel();
        lblTime3 = new javax.swing.JLabel();
        lblPatient3 = new javax.swing.JLabel();
        lblDentist3 = new javax.swing.JLabel();
        lblStatus3 = new RoundLabel();
        pnlRow4 = new javax.swing.JPanel();
        lblTime4 = new javax.swing.JLabel();
        lblPatient4 = new javax.swing.JLabel();
        lblDentist4 = new javax.swing.JLabel();
        lblStatus4 = new RoundLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dental Clinic Management System");
        setResizable(false);

        pnlRoot.setBackground(new java.awt.Color(238, 242, 248));
        pnlRoot.setPreferredSize(new java.awt.Dimension(1100, 584));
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

        pnlDashboard.setOpaque(true);
        pnlDashboard.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlDashboard.setBackground(new java.awt.Color(255, 255, 255));
        pnlDashboard.setLayout(null);

        lblDashboardIcon.setFont(new java.awt.Font("SansSerif", 0, 16));
        lblDashboardIcon.setForeground(new java.awt.Color(30, 58, 110));
        lblDashboardIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDashboardIcon.setText("\u2302");
        pnlDashboard.add(lblDashboardIcon);
        lblDashboardIcon.setBounds(14, 5, 28, 28);

        lblDashboard.setFont(new java.awt.Font("SansSerif", 1, 13));
        lblDashboard.setForeground(new java.awt.Color(30, 58, 110));
        lblDashboard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblDashboard.setText("Dashboard");
        pnlDashboard.add(lblDashboard);
        lblDashboard.setBounds(50, 4, 140, 30);

        pnlSide.add(pnlDashboard);
        pnlDashboard.setBounds(12, 84, 196, 38);

        pnlPatients.setOpaque(false);
        pnlPatients.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlPatients.setLayout(null);

        lblPatientsIcon.setFont(new java.awt.Font("SansSerif", 0, 16));
        lblPatientsIcon.setForeground(new java.awt.Color(255, 255, 255));
        lblPatientsIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPatientsIcon.setText("\u263a");
        pnlPatients.add(lblPatientsIcon);
        lblPatientsIcon.setBounds(14, 5, 28, 28);

        lblPatients.setFont(new java.awt.Font("SansSerif", 0, 13));
        lblPatients.setForeground(new java.awt.Color(255, 255, 255));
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
        pnlSeparator.setBounds(18, 504, 184, 1);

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
        pnlLogout.setBounds(12, 514, 196, 38);

        pnlRoot.add(pnlSide);
        pnlSide.setBounds(0, 0, 220, 584);

        pnlTop.setBackground(new java.awt.Color(255, 255, 255));
        pnlTop.setLayout(null);

        lblMenu.setFont(new java.awt.Font("SansSerif", 0, 22));
        lblMenu.setForeground(new java.awt.Color(30, 58, 110));
        lblMenu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMenu.setText("\u2630");
        pnlTop.add(lblMenu);
        lblMenu.setBounds(18, 12, 40, 40);

        lblWelcome.setFont(new java.awt.Font("SansSerif", 1, 13));
        lblWelcome.setForeground(new java.awt.Color(30, 58, 110));
        lblWelcome.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblWelcome.setText("Welcome, Receptionist");
        pnlTop.add(lblWelcome);
        lblWelcome.setBounds(560, 12, 250, 40);

        lblAvatar.setFont(new java.awt.Font("SansSerif", 0, 16));
        lblAvatar.setBackground(new java.awt.Color(220, 229, 245));
        lblAvatar.setForeground(new java.awt.Color(30, 58, 110));
        lblAvatar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAvatar.setText("\u263a");
        pnlTop.add(lblAvatar);
        lblAvatar.setBounds(824, 16, 32, 32);

        pnlRoot.add(pnlTop);
        pnlTop.setBounds(220, 0, 880, 64);

        pnlTotalCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlTotalCard.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(227, 232, 242)));
        pnlTotalCard.setLayout(null);

        lblTotalIcon.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTotalIcon.setBackground(new java.awt.Color(220, 229, 245));
        lblTotalIcon.setForeground(new java.awt.Color(30, 58, 110));
        lblTotalIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotalIcon.setText("\u263a");
        pnlTotalCard.add(lblTotalIcon);
        lblTotalIcon.setBounds(18, 16, 48, 48);

        lblTotalValue.setFont(new java.awt.Font("SansSerif", 1, 30));
        lblTotalValue.setForeground(new java.awt.Color(30, 58, 110));
        lblTotalValue.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblTotalValue.setText("120");
        pnlTotalCard.add(lblTotalValue);
        lblTotalValue.setBounds(14, 73, 230, 40);

        lblTotalTitle.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblTotalTitle.setForeground(new java.awt.Color(122, 136, 165));
        lblTotalTitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblTotalTitle.setText("Total Patients");
        pnlTotalCard.add(lblTotalTitle);
        lblTotalTitle.setBounds(14, 113, 230, 22);

        pnlRoot.add(pnlTotalCard);
        pnlTotalCard.setBounds(244, 89, 262, 140);

        pnlApptsCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlApptsCard.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(227, 232, 242)));
        pnlApptsCard.setLayout(null);

        lblApptsIcon.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblApptsIcon.setBackground(new java.awt.Color(220, 229, 245));
        lblApptsIcon.setForeground(new java.awt.Color(30, 58, 110));
        lblApptsIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblApptsIcon.setText("\u25a6");
        pnlApptsCard.add(lblApptsIcon);
        lblApptsIcon.setBounds(18, 16, 48, 48);

        lblApptsValue.setFont(new java.awt.Font("SansSerif", 1, 30));
        lblApptsValue.setForeground(new java.awt.Color(30, 58, 110));
        lblApptsValue.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblApptsValue.setText("8");
        pnlApptsCard.add(lblApptsValue);
        lblApptsValue.setBounds(14, 73, 230, 40);

        lblApptsTitle.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblApptsTitle.setForeground(new java.awt.Color(122, 136, 165));
        lblApptsTitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblApptsTitle.setText("Today's Appointments");
        pnlApptsCard.add(lblApptsTitle);
        lblApptsTitle.setBounds(14, 113, 230, 22);

        pnlRoot.add(pnlApptsCard);
        pnlApptsCard.setBounds(530, 89, 262, 140);

        pnlRevenueCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlRevenueCard.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(227, 232, 242)));
        pnlRevenueCard.setLayout(null);

        lblRevenueIcon.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblRevenueIcon.setBackground(new java.awt.Color(220, 229, 245));
        lblRevenueIcon.setForeground(new java.awt.Color(30, 58, 110));
        lblRevenueIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRevenueIcon.setText("$");
        pnlRevenueCard.add(lblRevenueIcon);
        lblRevenueIcon.setBounds(18, 16, 48, 48);

        lblRevenueValue.setFont(new java.awt.Font("SansSerif", 1, 30));
        lblRevenueValue.setForeground(new java.awt.Color(30, 58, 110));
        lblRevenueValue.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblRevenueValue.setText("300 JD");
        pnlRevenueCard.add(lblRevenueValue);
        lblRevenueValue.setBounds(14, 73, 230, 40);

        lblRevenueTitle.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblRevenueTitle.setForeground(new java.awt.Color(122, 136, 165));
        lblRevenueTitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblRevenueTitle.setText("Today's Revenue");
        pnlRevenueCard.add(lblRevenueTitle);
        lblRevenueTitle.setBounds(14, 113, 230, 22);

        pnlRoot.add(pnlRevenueCard);
        pnlRevenueCard.setBounds(816, 89, 262, 140);

        lblSection.setFont(new java.awt.Font("SansSerif", 1, 16));
        lblSection.setForeground(new java.awt.Color(30, 58, 110));
        lblSection.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblSection.setText("Today's Appointments");
        pnlRoot.add(lblSection);
        lblSection.setBounds(244, 247, 400, 32);

        btnViewAll.setFont(new java.awt.Font("SansSerif", 1, 12));
        btnViewAll.setBackground(new java.awt.Color(255, 255, 255));
        btnViewAll.setForeground(new java.awt.Color(30, 58, 110));
        btnViewAll.setText("View All");
        btnViewAll.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(207, 217, 234)));
        btnViewAll.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnViewAll.setFocusPainted(false);
        pnlRoot.add(btnViewAll);
        btnViewAll.setBounds(978, 248, 100, 32);

        pnlTable.setBackground(new java.awt.Color(255, 255, 255));
        pnlTable.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(227, 232, 242)));
        pnlTable.setLayout(null);

        pnlHeader.setBackground(new java.awt.Color(244, 247, 251));
        pnlHeader.setLayout(null);

        lblHeadTime.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblHeadTime.setForeground(new java.awt.Color(91, 107, 140));
        lblHeadTime.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblHeadTime.setText("Time");
        pnlHeader.add(lblHeadTime);
        lblHeadTime.setBounds(19, 10, 150, 24);

        lblHeadPatient.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblHeadPatient.setForeground(new java.awt.Color(91, 107, 140));
        lblHeadPatient.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblHeadPatient.setText("Patient");
        pnlHeader.add(lblHeadPatient);
        lblHeadPatient.setBounds(159, 10, 150, 24);

        lblHeadDentist.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblHeadDentist.setForeground(new java.awt.Color(91, 107, 140));
        lblHeadDentist.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblHeadDentist.setText("Dentist");
        pnlHeader.add(lblHeadDentist);
        lblHeadDentist.setBounds(419, 10, 150, 24);

        lblHeadStatus.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblHeadStatus.setForeground(new java.awt.Color(91, 107, 140));
        lblHeadStatus.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblHeadStatus.setText("Status");
        pnlHeader.add(lblHeadStatus);
        lblHeadStatus.setBounds(639, 10, 150, 24);

        pnlTable.add(pnlHeader);
        pnlHeader.setBounds(1, 1, 832, 43);

        pnlRow1.setBackground(new java.awt.Color(230, 236, 245));
        pnlRow1.setLayout(null);

        pnlTable.add(pnlRow1);
        pnlRow1.setBounds(1, 44, 832, 1);

        lblTime1.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblTime1.setForeground(new java.awt.Color(30, 58, 110));
        lblTime1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblTime1.setText("10:00 AM");
        pnlTable.add(lblTime1);
        lblTime1.setBounds(20, 56, 130, 30);

        lblPatient1.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblPatient1.setForeground(new java.awt.Color(51, 51, 51));
        lblPatient1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblPatient1.setText("Ahmad Ali");
        pnlTable.add(lblPatient1);
        lblPatient1.setBounds(160, 56, 240, 30);

        lblDentist1.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblDentist1.setForeground(new java.awt.Color(51, 51, 51));
        lblDentist1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblDentist1.setText("Dr. Sarah");
        pnlTable.add(lblDentist1);
        lblDentist1.setBounds(420, 56, 200, 30);

        lblStatus1.setFont(new java.awt.Font("SansSerif", 1, 11));
        lblStatus1.setBackground(new java.awt.Color(217, 242, 227));
        lblStatus1.setForeground(new java.awt.Color(30, 122, 75));
        lblStatus1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStatus1.setText("Confirmed");
        pnlTable.add(lblStatus1);
        lblStatus1.setBounds(640, 57, 100, 28);

        pnlRow2.setBackground(new java.awt.Color(230, 236, 245));
        pnlRow2.setLayout(null);

        pnlTable.add(pnlRow2);
        pnlRow2.setBounds(1, 98, 832, 1);

        lblTime2.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblTime2.setForeground(new java.awt.Color(30, 58, 110));
        lblTime2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblTime2.setText("11:30 AM");
        pnlTable.add(lblTime2);
        lblTime2.setBounds(20, 110, 130, 30);

        lblPatient2.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblPatient2.setForeground(new java.awt.Color(51, 51, 51));
        lblPatient2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblPatient2.setText("Sara Ahmad");
        pnlTable.add(lblPatient2);
        lblPatient2.setBounds(160, 110, 240, 30);

        lblDentist2.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblDentist2.setForeground(new java.awt.Color(51, 51, 51));
        lblDentist2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblDentist2.setText("Dr. Sarah");
        pnlTable.add(lblDentist2);
        lblDentist2.setBounds(420, 110, 200, 30);

        lblStatus2.setFont(new java.awt.Font("SansSerif", 1, 11));
        lblStatus2.setBackground(new java.awt.Color(217, 242, 227));
        lblStatus2.setForeground(new java.awt.Color(30, 122, 75));
        lblStatus2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStatus2.setText("Confirmed");
        pnlTable.add(lblStatus2);
        lblStatus2.setBounds(640, 111, 100, 28);

        pnlRow3.setBackground(new java.awt.Color(230, 236, 245));
        pnlRow3.setLayout(null);

        pnlTable.add(pnlRow3);
        pnlRow3.setBounds(1, 152, 832, 1);

        lblTime3.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblTime3.setForeground(new java.awt.Color(30, 58, 110));
        lblTime3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblTime3.setText("01:00 PM");
        pnlTable.add(lblTime3);
        lblTime3.setBounds(20, 164, 130, 30);

        lblPatient3.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblPatient3.setForeground(new java.awt.Color(51, 51, 51));
        lblPatient3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblPatient3.setText("Mohamad Noor");
        pnlTable.add(lblPatient3);
        lblPatient3.setBounds(160, 164, 240, 30);

        lblDentist3.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblDentist3.setForeground(new java.awt.Color(51, 51, 51));
        lblDentist3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblDentist3.setText("Dr. Jalal");
        pnlTable.add(lblDentist3);
        lblDentist3.setBounds(420, 164, 200, 30);

        lblStatus3.setFont(new java.awt.Font("SansSerif", 1, 11));
        lblStatus3.setBackground(new java.awt.Color(255, 241, 214));
        lblStatus3.setForeground(new java.awt.Color(166, 106, 0));
        lblStatus3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStatus3.setText("Pending");
        pnlTable.add(lblStatus3);
        lblStatus3.setBounds(640, 165, 100, 28);

        pnlRow4.setBackground(new java.awt.Color(230, 236, 245));
        pnlRow4.setLayout(null);

        pnlTable.add(pnlRow4);
        pnlRow4.setBounds(1, 206, 832, 1);

        lblTime4.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblTime4.setForeground(new java.awt.Color(30, 58, 110));
        lblTime4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblTime4.setText("02:30 PM");
        pnlTable.add(lblTime4);
        lblTime4.setBounds(20, 218, 130, 30);

        lblPatient4.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblPatient4.setForeground(new java.awt.Color(51, 51, 51));
        lblPatient4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblPatient4.setText("Lina Hasan");
        pnlTable.add(lblPatient4);
        lblPatient4.setBounds(160, 218, 240, 30);

        lblDentist4.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblDentist4.setForeground(new java.awt.Color(51, 51, 51));
        lblDentist4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblDentist4.setText("Dr. Sarah");
        pnlTable.add(lblDentist4);
        lblDentist4.setBounds(420, 218, 200, 30);

        lblStatus4.setFont(new java.awt.Font("SansSerif", 1, 11));
        lblStatus4.setBackground(new java.awt.Color(255, 241, 214));
        lblStatus4.setForeground(new java.awt.Color(166, 106, 0));
        lblStatus4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStatus4.setText("Pending");
        pnlTable.add(lblStatus4);
        lblStatus4.setBounds(640, 219, 100, 28);

        pnlRoot.add(pnlTable);
        pnlTable.setBounds(244, 289, 834, 265);

        getContentPane().add(pnlRoot, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void pnlLogoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlLogoutMouseClicked
        dispose();
    }//GEN-LAST:event_pnlLogoutMouseClicked

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmDashboard.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new FrmDashboard().setVisible(true));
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

    static class RoundLabel extends JLabel {
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnViewAll;
    private javax.swing.JLabel lblAppointments;
    private javax.swing.JLabel lblAppointmentsIcon;
    private javax.swing.JLabel lblApptsIcon;
    private javax.swing.JLabel lblApptsTitle;
    private javax.swing.JLabel lblApptsValue;
    private javax.swing.JLabel lblAvatar;
    private javax.swing.JLabel lblDashboard;
    private javax.swing.JLabel lblDashboardIcon;
    private javax.swing.JLabel lblDentist1;
    private javax.swing.JLabel lblDentist2;
    private javax.swing.JLabel lblDentist3;
    private javax.swing.JLabel lblDentist4;
    private javax.swing.JLabel lblHeadDentist;
    private javax.swing.JLabel lblHeadPatient;
    private javax.swing.JLabel lblHeadStatus;
    private javax.swing.JLabel lblHeadTime;
    private javax.swing.JLabel lblInvoices;
    private javax.swing.JLabel lblInvoicesIcon;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblLogout;
    private javax.swing.JLabel lblLogoutIcon;
    private javax.swing.JLabel lblMenu;
    private javax.swing.JLabel lblNotifications;
    private javax.swing.JLabel lblNotificationsIcon;
    private javax.swing.JLabel lblPatient1;
    private javax.swing.JLabel lblPatient2;
    private javax.swing.JLabel lblPatient3;
    private javax.swing.JLabel lblPatient4;
    private javax.swing.JLabel lblPatients;
    private javax.swing.JLabel lblPatientsIcon;
    private javax.swing.JLabel lblRevenueIcon;
    private javax.swing.JLabel lblRevenueTitle;
    private javax.swing.JLabel lblRevenueValue;
    private javax.swing.JLabel lblSection;
    private javax.swing.JLabel lblSettings;
    private javax.swing.JLabel lblSettingsIcon;
    private javax.swing.JLabel lblStatus1;
    private javax.swing.JLabel lblStatus2;
    private javax.swing.JLabel lblStatus3;
    private javax.swing.JLabel lblStatus4;
    private javax.swing.JLabel lblSystem;
    private javax.swing.JLabel lblTime1;
    private javax.swing.JLabel lblTime2;
    private javax.swing.JLabel lblTime3;
    private javax.swing.JLabel lblTime4;
    private javax.swing.JLabel lblTotalIcon;
    private javax.swing.JLabel lblTotalTitle;
    private javax.swing.JLabel lblTotalValue;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel pnlAppointments;
    private javax.swing.JPanel pnlApptsCard;
    private javax.swing.JPanel pnlDashboard;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlInvoices;
    private javax.swing.JPanel pnlLogout;
    private javax.swing.JPanel pnlNotifications;
    private javax.swing.JPanel pnlPatients;
    private javax.swing.JPanel pnlRevenueCard;
    private javax.swing.JPanel pnlRoot;
    private javax.swing.JPanel pnlRow1;
    private javax.swing.JPanel pnlRow2;
    private javax.swing.JPanel pnlRow3;
    private javax.swing.JPanel pnlRow4;
    private javax.swing.JPanel pnlSeparator;
    private javax.swing.JPanel pnlSettings;
    private javax.swing.JPanel pnlSide;
    private javax.swing.JPanel pnlTable;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JPanel pnlTotalCard;
    // End of variables declaration//GEN-END:variables
}
