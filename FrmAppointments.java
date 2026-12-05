import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class FrmAppointments extends javax.swing.JFrame {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.ENGLISH);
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

    private final List<Appointment> appointments = new ArrayList<>();
    private LocalDate currentDate = LocalDate.of(2026, 4, 12);

    public FrmAppointments() {
        initComponents();
        setLocationRelativeTo(null);
        loadSampleData();
        refreshRows();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        pnlSidebar = new GradientPanel();
        pnlLogo = new CirclePanel();
        lblBrand = new javax.swing.JLabel();
        itemDashboard = new NavItem("⌂", "Dashboard");
        itemPatients = new NavItem("☺", "Patients");
        itemAppointments = new NavItem("▦", "Appointments");
        itemInvoices = new NavItem("≣", "Invoices");
        itemNotifications = new NavItem("◉", "Notifications");
        itemSettings = new NavItem("⚙", "Settings");
        pnlDivider = new javax.swing.JPanel();
        itemLogout = new NavItem("⇥", "Logout");
        pnlContent = new javax.swing.JPanel();
        lblPageTitle = new javax.swing.JLabel();
        btnNewAppointment = new FlatButton();
        btnPrev = new FlatButton();
        pnlDateBox = new RoundBox();
        lblDate = new javax.swing.JLabel();
        btnNext = new FlatButton();
        btnToday = new FlatButton();
        pnlCard = new ShadowPanel(10, 42);
        lblHeadTime = new javax.swing.JLabel();
        lblHeadPatient = new javax.swing.JLabel();
        lblHeadDentist = new javax.swing.JLabel();
        lblHeadStatus = new javax.swing.JLabel();
        scrollRows = new javax.swing.JScrollPane();
        pnlRows = new javax.swing.JPanel();
        pnlDim = new TintPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Dental Clinic Management System");
        setResizable(false);
        getContentPane().setBackground(new java.awt.Color(238, 242, 248));
        getContentPane().setLayout(null);

        pnlSidebar.setStartColor(new java.awt.Color(31, 58, 112));
        pnlSidebar.setEndColor(new java.awt.Color(31, 58, 112));
        pnlSidebar.setLayout(null);

        pnlLogo.setBackground(new java.awt.Color(255, 255, 255));
        pnlLogo.setFont(new java.awt.Font("Segoe UI", 1, 14));
        pnlLogo.setForeground(new java.awt.Color(30, 58, 110));
        pnlLogo.setText("DC");
        pnlSidebar.add(pnlLogo);
        pnlLogo.setBounds(17, 18, 42, 42);

        lblBrand.setFont(new java.awt.Font("Segoe UI", 1, 11));
        lblBrand.setForeground(new java.awt.Color(255, 255, 255));
        lblBrand.setText("<html>DENTAL CLINIC<br>SYSTEM</html>");
        pnlSidebar.add(lblBrand);
        lblBrand.setBounds(68, 18, 140, 42);

        itemDashboard.setFont(new java.awt.Font("Segoe UI", 1, 12));
        itemDashboard.setForeground(new java.awt.Color(255, 255, 255));
        itemDashboard.setSelectedBackground(new java.awt.Color(255, 255, 255));
        itemDashboard.setSelectedForeground(new java.awt.Color(30, 58, 110));
        pnlSidebar.add(itemDashboard);
        itemDashboard.setBounds(11, 85, 199, 39);

        itemPatients.setFont(new java.awt.Font("Segoe UI", 1, 12));
        itemPatients.setForeground(new java.awt.Color(255, 255, 255));
        itemPatients.setSelectedBackground(new java.awt.Color(255, 255, 255));
        itemPatients.setSelectedForeground(new java.awt.Color(30, 58, 110));
        pnlSidebar.add(itemPatients);
        itemPatients.setBounds(11, 131, 199, 39);

        itemAppointments.setFont(new java.awt.Font("Segoe UI", 1, 12));
        itemAppointments.setForeground(new java.awt.Color(255, 255, 255));
        itemAppointments.setSelectedBackground(new java.awt.Color(255, 255, 255));
        itemAppointments.setSelectedForeground(new java.awt.Color(30, 58, 110));
        itemAppointments.setSelected(true);
        pnlSidebar.add(itemAppointments);
        itemAppointments.setBounds(11, 178, 199, 39);

        itemInvoices.setFont(new java.awt.Font("Segoe UI", 1, 12));
        itemInvoices.setForeground(new java.awt.Color(255, 255, 255));
        itemInvoices.setSelectedBackground(new java.awt.Color(255, 255, 255));
        itemInvoices.setSelectedForeground(new java.awt.Color(30, 58, 110));
        pnlSidebar.add(itemInvoices);
        itemInvoices.setBounds(11, 224, 199, 39);

        itemNotifications.setFont(new java.awt.Font("Segoe UI", 1, 12));
        itemNotifications.setForeground(new java.awt.Color(255, 255, 255));
        itemNotifications.setSelectedBackground(new java.awt.Color(255, 255, 255));
        itemNotifications.setSelectedForeground(new java.awt.Color(30, 58, 110));
        pnlSidebar.add(itemNotifications);
        itemNotifications.setBounds(11, 271, 199, 39);

        itemSettings.setFont(new java.awt.Font("Segoe UI", 1, 12));
        itemSettings.setForeground(new java.awt.Color(255, 255, 255));
        itemSettings.setSelectedBackground(new java.awt.Color(255, 255, 255));
        itemSettings.setSelectedForeground(new java.awt.Color(30, 58, 110));
        pnlSidebar.add(itemSettings);
        itemSettings.setBounds(11, 318, 199, 39);

        pnlDivider.setBackground(new java.awt.Color(125, 154, 214));
        pnlSidebar.add(pnlDivider);
        pnlDivider.setBounds(17, 469, 187, 2);

        itemLogout.setFont(new java.awt.Font("Segoe UI", 1, 12));
        itemLogout.setForeground(new java.awt.Color(255, 255, 255));
        itemLogout.setSelectedBackground(new java.awt.Color(255, 255, 255));
        itemLogout.setSelectedForeground(new java.awt.Color(30, 58, 110));
        itemLogout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                itemLogoutMouseClicked(evt);
            }
        });
        pnlSidebar.add(itemLogout);
        itemLogout.setBounds(11, 480, 199, 39);

        getContentPane().add(pnlSidebar);
        pnlSidebar.setBounds(0, 0, 222, 548);

        pnlContent.setBackground(new java.awt.Color(238, 242, 248));
        pnlContent.setLayout(null);

        lblPageTitle.setFont(new java.awt.Font("Segoe UI", 1, 22));
        lblPageTitle.setForeground(new java.awt.Color(30, 58, 110));
        lblPageTitle.setText("Appointments");
        pnlContent.add(lblPageTitle);
        lblPageTitle.setBounds(26, 16, 300, 40);

        btnNewAppointment.setBackground(new java.awt.Color(30, 58, 110));
        btnNewAppointment.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnNewAppointment.setForeground(new java.awt.Color(255, 255, 255));
        btnNewAppointment.setText("+ New Appointment");
        btnNewAppointment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNewAppointmentActionPerformed(evt);
            }
        });
        pnlContent.add(btnNewAppointment);
        btnNewAppointment.setBounds(678, 16, 190, 41);

        btnPrev.setBackground(new java.awt.Color(255, 255, 255));
        btnPrev.setBorderColor(new java.awt.Color(213, 223, 236));
        btnPrev.setForeground(new java.awt.Color(30, 58, 110));
        btnPrev.setIcon(new ChevronIcon(true, new java.awt.Color(30, 58, 110)));
        btnPrev.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrevActionPerformed(evt);
            }
        });
        pnlContent.add(btnPrev);
        btnPrev.setBounds(24, 77, 41, 39);

        pnlDateBox.setBackground(new java.awt.Color(255, 255, 255));
        pnlDateBox.setBorderColor(new java.awt.Color(213, 223, 236));
        pnlDateBox.setLayout(null);

        lblDate.setFont(new java.awt.Font("Segoe UI", 1, 13));
        lblDate.setForeground(new java.awt.Color(30, 58, 110));
        lblDate.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlDateBox.add(lblDate);
        lblDate.setBounds(0, 0, 203, 39);

        pnlContent.add(pnlDateBox);
        pnlDateBox.setBounds(71, 77, 203, 39);

        btnNext.setBackground(new java.awt.Color(255, 255, 255));
        btnNext.setBorderColor(new java.awt.Color(213, 223, 236));
        btnNext.setForeground(new java.awt.Color(30, 58, 110));
        btnNext.setIcon(new ChevronIcon(false, new java.awt.Color(30, 58, 110)));
        btnNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNextActionPerformed(evt);
            }
        });
        pnlContent.add(btnNext);
        btnNext.setBounds(279, 77, 41, 39);

        btnToday.setBackground(new java.awt.Color(255, 255, 255));
        btnToday.setBorderColor(new java.awt.Color(30, 58, 110));
        btnToday.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnToday.setForeground(new java.awt.Color(30, 58, 110));
        btnToday.setText("Today");
        btnToday.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTodayActionPerformed(evt);
            }
        });
        pnlContent.add(btnToday);
        btnToday.setBounds(344, 77, 82, 40);

        pnlCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlCard.setHeaderColor(new java.awt.Color(244, 247, 252));
        pnlCard.setLayout(null);

        lblHeadTime.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblHeadTime.setForeground(new java.awt.Color(90, 107, 140));
        lblHeadTime.setText("Time");
        pnlCard.add(lblHeadTime);
        lblHeadTime.setBounds(27, 6, 120, 42);

        lblHeadPatient.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblHeadPatient.setForeground(new java.awt.Color(90, 107, 140));
        lblHeadPatient.setText("Patient");
        pnlCard.add(lblHeadPatient);
        lblHeadPatient.setBounds(169, 6, 200, 42);

        lblHeadDentist.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblHeadDentist.setForeground(new java.awt.Color(90, 107, 140));
        lblHeadDentist.setText("Dentist");
        pnlCard.add(lblHeadDentist);
        lblHeadDentist.setBounds(432, 6, 200, 42);

        lblHeadStatus.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblHeadStatus.setForeground(new java.awt.Color(90, 107, 140));
        lblHeadStatus.setText("Status");
        pnlCard.add(lblHeadStatus);
        lblHeadStatus.setBounds(652, 6, 200, 42);

        pnlRows.setBackground(new java.awt.Color(255, 255, 255));
        pnlRows.setLayout(new javax.swing.BoxLayout(pnlRows, javax.swing.BoxLayout.Y_AXIS));

        scrollRows.setBorder(null);
        scrollRows.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollRows.getViewport().setBackground(new java.awt.Color(255, 255, 255));
        scrollRows.getVerticalScrollBar().setUnitIncrement(18);
        scrollRows.setViewportView(pnlRows);
        pnlCard.add(scrollRows);
        scrollRows.setBounds(6, 48, 843, 275);

        pnlContent.add(pnlCard);
        pnlCard.setBounds(19, 130, 855, 329);

        getContentPane().add(pnlContent);
        pnlContent.setBounds(222, 0, 888, 548);

        pnlDim.setBackground(new java.awt.Color(15, 30, 60, 120));
        pnlDim.setOpaque(false);
        pnlDim.addMouseListener(new java.awt.event.MouseAdapter() {
        });
        pnlDim.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
        });
        setGlassPane(pnlDim);
        pnlDim.setVisible(false);

        getContentPane().setPreferredSize(new java.awt.Dimension(1110, 548));
        pack();
    }

    private void itemLogoutMouseClicked(java.awt.event.MouseEvent evt) {
        dispose();
    }

    private void btnNewAppointmentActionPerformed(java.awt.event.ActionEvent evt) {
        openNewAppointment();
    }

    private void btnPrevActionPerformed(java.awt.event.ActionEvent evt) {
        currentDate = currentDate.minusDays(1);
        refreshRows();
    }

    private void btnNextActionPerformed(java.awt.event.ActionEvent evt) {
        currentDate = currentDate.plusDays(1);
        refreshRows();
    }

    private void btnTodayActionPerformed(java.awt.event.ActionEvent evt) {
        currentDate = LocalDate.now();
        refreshRows();
    }

    private void loadSampleData() {
        LocalDate d = LocalDate.of(2026, 4, 12);
        appointments.add(new Appointment(d, LocalTime.of(10, 0), "Ahmad Ali", "Dr. Sarah", "Booked"));
        appointments.add(new Appointment(d, LocalTime.of(11, 0), "Sara Ahmad", "Dr. Sarah", "Done"));
        appointments.add(new Appointment(d, LocalTime.of(13, 0), "Mohamad Noor", "Dr. Jalal", "Booked"));
        appointments.add(new Appointment(d, LocalTime.of(14, 30), "Lina Hasan", "Dr. Sarah", "Booked"));
        appointments.add(new Appointment(d, LocalTime.of(16, 0), "Omar Saleh", "Dr. Jalal", "Cancelled"));
    }

    private void refreshRows() {
        pnlRows.removeAll();
        List<Appointment> day = new ArrayList<>();
        for (Appointment a : appointments) {
            if (a.date.equals(currentDate)) {
                day.add(a);
            }
        }
        Collections.sort(day, (a, b) -> a.time.compareTo(b.time));
        for (Appointment a : day) {
            pnlRows.add(new AppointmentRow(a));
        }
        if (day.isEmpty()) {
            javax.swing.JLabel lblEmpty = new javax.swing.JLabel("No appointments for this day", javax.swing.SwingConstants.CENTER);
            lblEmpty.setFont(new java.awt.Font("Segoe UI", 0, 13));
            lblEmpty.setForeground(new java.awt.Color(154, 166, 189));
            lblEmpty.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
            lblEmpty.setPreferredSize(new java.awt.Dimension(843, 80));
            lblEmpty.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 80));
            pnlRows.add(lblEmpty);
        }
        lblDate.setText(currentDate.format(DATE_FMT));
        pnlRows.revalidate();
        pnlRows.repaint();
    }

    private void openNewAppointment() {
        pnlDim.setVisible(true);
        new NewAppointmentDialog().setVisible(true);
        pnlDim.setVisible(false);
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

    private class NewAppointmentDialog extends javax.swing.JDialog {

        NewAppointmentDialog() {
            super(FrmAppointments.this, true);
            initComponents();
            setLocationRelativeTo(FrmAppointments.this);
        }

        @SuppressWarnings("unchecked")
        private void initComponents() {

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

            setUndecorated(true);
            setBackground(new java.awt.Color(0, 0, 0, 0));
            setSize(438, 465);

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

            setContentPane(pnlDlgCard);

            getRootPane().registerKeyboardAction(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    dispose();
                }
            }, javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ESCAPE, 0),
                    javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW);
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
            LocalTime time = LocalTime.of(8, 0).plusMinutes(30L * cmbDlgTime.getSelectedIndex());
            appointments.add(new Appointment(date, time, (String) cmbDlgPatient.getSelectedItem(),
                    (String) cmbDlgDentist.getSelectedItem(), "Booked"));
            currentDate = date;
            refreshRows();
            dispose();
        }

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

    private static class Appointment {
        final LocalDate date;
        final LocalTime time;
        final String patient;
        final String dentist;
        final String status;

        Appointment(LocalDate date, LocalTime time, String patient, String dentist, String status) {
            this.date = date;
            this.time = time;
            this.patient = patient;
            this.dentist = dentist;
            this.status = status;
        }
    }

    private static class AppointmentRow extends javax.swing.JPanel {

        AppointmentRow(Appointment a) {
            setLayout(null);
            setOpaque(false);
            setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
            setPreferredSize(new java.awt.Dimension(843, 55));
            setMinimumSize(new java.awt.Dimension(100, 55));
            setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 55));

            javax.swing.JLabel lblTime = new javax.swing.JLabel();
            lblTime.setFont(new java.awt.Font("Segoe UI", 1, 12));
            lblTime.setForeground(new java.awt.Color(30, 58, 110));
            lblTime.setText(a.time.format(TIME_FMT));
            add(lblTime);
            lblTime.setBounds(21, 0, 130, 55);

            javax.swing.JLabel lblPatient = new javax.swing.JLabel();
            lblPatient.setFont(new java.awt.Font("Segoe UI", 0, 12));
            lblPatient.setForeground(new java.awt.Color(43, 58, 85));
            lblPatient.setText(a.patient);
            add(lblPatient);
            lblPatient.setBounds(163, 0, 250, 55);

            javax.swing.JLabel lblDentist = new javax.swing.JLabel();
            lblDentist.setFont(new java.awt.Font("Segoe UI", 0, 12));
            lblDentist.setForeground(new java.awt.Color(43, 58, 85));
            lblDentist.setText(a.dentist);
            add(lblDentist);
            lblDentist.setBounds(426, 0, 200, 55);

            StatusPill pill = new StatusPill();
            pill.setFont(new java.awt.Font("Segoe UI", 1, 11));
            pill.setText(a.status);
            if (a.status.equals("Done")) {
                pill.setBackground(new java.awt.Color(216, 243, 227));
                pill.setForeground(new java.awt.Color(30, 122, 69));
            } else if (a.status.equals("Cancelled")) {
                pill.setBackground(new java.awt.Color(250, 218, 221));
                pill.setForeground(new java.awt.Color(176, 58, 58));
            } else {
                pill.setBackground(new java.awt.Color(220, 228, 245));
                pill.setForeground(new java.awt.Color(30, 58, 110));
            }
            add(pill);
            pill.setBounds(643, 13, 102, 28);
        }

        @Override
        protected void paintComponent(Graphics g) {
            g.setColor(new java.awt.Color(237, 241, 248));
            g.fillRect(0, getHeight() - 2, getWidth(), 2);
        }
    }

    private static class StatusPill extends javax.swing.JLabel {

        StatusPill() {
            setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = aa(g);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static class HoverLabel extends javax.swing.JLabel {
        private Color hoverColor = new java.awt.Color(60, 78, 116);

        HoverLabel() {
            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    setOpaque(true);
                    setBackground(hoverColor);
                    repaint();
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    setOpaque(false);
                    repaint();
                }
            });
        }

        public void setHoverColor(Color c) {
            hoverColor = c;
        }
    }

    private static class GradientPanel extends javax.swing.JPanel {
        private Color startColor = new java.awt.Color(31, 58, 112);
        private Color endColor = new java.awt.Color(63, 101, 170);

        public void setStartColor(Color c) {
            startColor = c;
        }

        public void setEndColor(Color c) {
            endColor = c;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setPaint(new GradientPaint(0, 0, startColor, 0, getHeight(), endColor));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }

    private static class TintPanel extends javax.swing.JPanel {

        TintPanel() {
            setLayout(null);
        }

        @Override
        protected void paintComponent(Graphics g) {
            g.setColor(getBackground());
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    private static class CirclePanel extends javax.swing.JPanel {
        private String text = "";

        CirclePanel() {
            setOpaque(false);
        }

        public void setText(String text) {
            this.text = text;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = aa(g);
            g2.setColor(getBackground());
            g2.fillOval(0, 0, getWidth() - 1, getHeight() - 1);
            g2.setColor(getForeground());
            g2.setFont(getFont());
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(text, (getWidth() - fm.stringWidth(text)) / 2,
                    (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
            g2.dispose();
        }
    }

    private static class NavItem extends javax.swing.JPanel {
        private final String icon;
        private final String text;
        private boolean selected;
        private boolean hover;
        private Color selectedBackground = new java.awt.Color(255, 255, 255);
        private Color selectedForeground = new java.awt.Color(30, 58, 110);

        NavItem(String icon, String text) {
            this.icon = icon;
            this.text = text;
            setLayout(null);
            setOpaque(false);
            setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        public void setSelected(boolean selected) {
            this.selected = selected;
        }

        public void setSelectedBackground(Color c) {
            selectedBackground = c;
        }

        public void setSelectedForeground(Color c) {
            selectedForeground = c;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = aa(g);
            Color fg = getForeground();
            if (selected) {
                g2.setColor(selectedBackground);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
            } else if (hover) {
                g2.setColor(new Color(fg.getRed(), fg.getGreen(), fg.getBlue(), 35));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
            }
            g2.setColor(selected ? selectedForeground : fg);
            g2.setFont(new java.awt.Font("Segoe UI Symbol", 0, 13));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(icon, 22, (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
            g2.setFont(getFont());
            fm = g2.getFontMetrics();
            g2.drawString(text, 52, (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
            g2.dispose();
        }
    }

    private static class RoundBox extends javax.swing.JPanel {
        private Color borderColor = new java.awt.Color(213, 223, 236);

        RoundBox() {
            setOpaque(false);
        }

        public void setBorderColor(Color c) {
            borderColor = c;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = aa(g);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
            g2.setColor(borderColor);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
            g2.dispose();
        }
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

    private static class ChevronIcon implements javax.swing.Icon {
        private final boolean left;
        private final Color color;

        ChevronIcon(boolean left, Color color) {
            this.left = left;
            this.color = color;
        }

        @Override
        public int getIconWidth() {
            return 10;
        }

        @Override
        public int getIconHeight() {
            return 14;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = aa(g);
            g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            if (left) {
                g2.drawPolyline(new int[]{x + 7, x + 3, x + 7}, new int[]{y + 2, y + 7, y + 12}, 3);
            } else {
                g2.drawPolyline(new int[]{x + 3, x + 7, x + 3}, new int[]{y + 2, y + 7, y + 12}, 3);
            }
            g2.dispose();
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
            java.util.logging.Logger.getLogger(FrmAppointments.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmAppointments().setVisible(true);
            }
        });
    }

    private GradientPanel pnlSidebar;
    private CirclePanel pnlLogo;
    private javax.swing.JLabel lblBrand;
    private NavItem itemDashboard;
    private NavItem itemPatients;
    private NavItem itemAppointments;
    private NavItem itemInvoices;
    private NavItem itemNotifications;
    private NavItem itemSettings;
    private javax.swing.JPanel pnlDivider;
    private NavItem itemLogout;
    private javax.swing.JPanel pnlContent;
    private javax.swing.JLabel lblPageTitle;
    private FlatButton btnNewAppointment;
    private FlatButton btnPrev;
    private RoundBox pnlDateBox;
    private javax.swing.JLabel lblDate;
    private FlatButton btnNext;
    private FlatButton btnToday;
    private ShadowPanel pnlCard;
    private javax.swing.JLabel lblHeadTime;
    private javax.swing.JLabel lblHeadPatient;
    private javax.swing.JLabel lblHeadDentist;
    private javax.swing.JLabel lblHeadStatus;
    private javax.swing.JScrollPane scrollRows;
    private javax.swing.JPanel pnlRows;
    private TintPanel pnlDim;
}
