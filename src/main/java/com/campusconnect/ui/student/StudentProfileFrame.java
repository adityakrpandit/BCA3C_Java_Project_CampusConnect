package com.campusconnect.ui.student;

import com.campusconnect.api.ApiClient;
import com.fasterxml.jackson.databind.JsonNode;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URI;
import java.text.SimpleDateFormat;

/**
 * CampusConnect
 * Student Profile Frame
 *
 * IMPORTANT:
 * Constructor remains:
 *
 *      StudentProfileFrame(String email)
 *
 * Dashboard connection will NOT break.
 */
public class StudentProfileFrame extends JFrame {

    // =====================================================
    // COLORS
    // =====================================================

    private static final Color BACKGROUND =
            new Color(228, 243, 250);

    private static final Color WHITE =
            Color.WHITE;

    private static final Color DARK_BLUE =
            new Color(18, 58, 95);

    private static final Color TEAL =
            new Color(12, 169, 181);

    private static final Color TEAL_DARK =
            new Color(8, 137, 150);

    private static final Color LIGHT_TEAL =
            new Color(222, 247, 250);

    private static final Color TEXT_DARK =
            new Color(30, 50, 70);

    private static final Color TEXT_GRAY =
            new Color(95, 115, 135);

    private static final Color BORDER =
            new Color(220, 230, 237);

    private static final Color SOFT_BLUE =
            new Color(235, 245, 252);

    private static final Color SOFT_GREEN =
            new Color(228, 249, 243);

    private static final Color SOFT_PURPLE =
            new Color(241, 236, 255);

    private static final Color SOFT_ORANGE =
            new Color(255, 245, 228);

    // =====================================================
    // STUDENT EMAIL
    // =====================================================

    private final String studentEmail;

    // =====================================================
    // COMPONENTS
    // =====================================================

    private JButton refreshButton;

    private JLabel idBadgeLabel;
    private JLabel nameLabel;
    private JLabel courseLabel;

    private JLabel enrollmentValue;
    private JLabel fullNameValue;
    private JLabel courseValue;
    private JLabel semesterValue;

    // Direct labels for Personal Information
    private JLabel phoneInfoValue;
    private JLabel emailInfoValue;

    // Dynamic values for the left profile summary
    private JLabel summarySemesterValue;
    private JLabel summaryCourseValue;
    private JLabel summaryEnrollmentValue;

    private JLabel profileImageLabel;

    private JTextArea bioArea;
    private JLabel skillsValue;

    private JLabel githubValue;
    private JLabel linkedinValue;

    // Contact row value labels (Email | Phone | Joined)
    private JLabel contactEmailVal;
    private JLabel contactPhoneVal;
    private JLabel contactJoinedVal;

    // =====================================================
    // STUDENT DATA
    // =====================================================

    private String loadedName = "";
    private String loadedEmail = "";
    private String loadedCourse = "";
    private String loadedSemester = "";
    private String loadedPhone = "";
    private String loadedEnrollment = "";
    private String loadedPhoto = "";
    private String loadedBio = "";
    private String loadedSkills = "";
    private String loadedGithub = "";
    private String loadedLinkedin = "";
    private String loadedCreatedAt = "";

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public StudentProfileFrame(String email) {

        this.studentEmail =
                email == null
                        ? ""
                        : email.trim();

        // =================================================
        // FRAME SETTINGS
        // =================================================

        setTitle(
                "CampusConnect - My Profile"
        );

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setMinimumSize(
                new Dimension(1000, 700)
        );

        setLayout(
                new BorderLayout()
        );

        // =================================================
        // MAIN PANEL
        // =================================================

        JPanel mainPanel =
                new CampusBackgroundPanel();

        mainPanel.setLayout(
                new BorderLayout()
        );

        // =================================================
        // HEADER
        // =================================================

        JPanel headerPanel =
                createHeader();

        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );

        // =================================================
        // CONTENT
        // =================================================

        JPanel contentPanel =
                new JPanel(
                        new GridBagLayout()
                );

        contentPanel.setOpaque(false);

        contentPanel.setBorder(
                new EmptyBorder(
                        10,
                        18,
                        18,
                        18
                )
        );

        // =================================================
        // LEFT PROFILE CARD
        // =================================================

        JPanel profileCard =
                createProfileCard();

        // =================================================
        // RIGHT SIDE
        // =================================================

        JPanel rightPanel =
                new JPanel();

        rightPanel.setLayout(
                new BoxLayout(
                        rightPanel,
                        BoxLayout.Y_AXIS
                )
        );

        rightPanel.setOpaque(false);

        // Personal information
        JPanel personalCard =
                createPersonalInformationCard();

        // Additional information
        JPanel additionalCard =
                createAdditionalInformationCard();

        rightPanel.add(
                personalCard
        );

        rightPanel.add(
                Box.createVerticalStrut(12)
        );

        rightPanel.add(
                additionalCard
        );

        // =================================================
        // GRID BAG
        // =================================================

        GridBagConstraints leftGbc =
                new GridBagConstraints();

        leftGbc.gridx = 0;
        leftGbc.gridy = 0;

        leftGbc.weightx = 0.35;
        leftGbc.weighty = 1.0;

        leftGbc.fill =
                GridBagConstraints.BOTH;

        leftGbc.anchor =
                GridBagConstraints.NORTHWEST;

        leftGbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        8
                );

        contentPanel.add(
                profileCard,
                leftGbc
        );

        GridBagConstraints rightGbc =
                new GridBagConstraints();

        rightGbc.gridx = 1;
        rightGbc.gridy = 0;

        rightGbc.weightx = 0.65;
        rightGbc.weighty = 1.0;

        rightGbc.fill =
                GridBagConstraints.BOTH;

        rightGbc.anchor =
                GridBagConstraints.NORTHWEST;

        rightGbc.insets =
                new Insets(
                        0,
                        8,
                        0,
                        0
                );

        contentPanel.add(
                rightPanel,
                rightGbc
        );

        mainPanel.add(
                contentPanel,
                BorderLayout.CENTER
        );

        // =================================================
        // ADD MAIN PANEL
        // =================================================

        add(
                mainPanel
        );

        // =================================================
        // LOAD STUDENT DATA
        // =================================================

        refreshProfileData(false);

        // =================================================
        // WINDOW
        // =================================================

        setSize(
                1200,
                780
        );

        setLocationRelativeTo(
                null
        );

        setExtendedState(
                JFrame.MAXIMIZED_BOTH
        );

        setVisible(
                true
        );
    }

    // =====================================================
    // HEADER
    // =====================================================

    private JPanel createHeader() {

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                new Color(255, 255, 255, 232)
        );
        header.setOpaque(false);

        header.setBorder(
                BorderFactory.createMatteBorder(
                        0,
                        0,
                        1,
                        0,
                        BORDER
                )
        );

        // -------------------------------------------------
        // LEFT
        // -------------------------------------------------

        JPanel titlePanel =
                new JPanel();

        titlePanel.setLayout(
                new BoxLayout(
                        titlePanel,
                        BoxLayout.Y_AXIS
                )
        );

        titlePanel.setOpaque(false);

        titlePanel.setBorder(
                new EmptyBorder(
                        18,
                        24,
                        16,
                        10
                )
        );

        JLabel brand =
                new JLabel(
                        "CAMPUSCONNECT  •  STUDENT PORTAL"
                );

        brand.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        11
                )
        );

        brand.setForeground(
                TEAL_DARK
        );

        titlePanel.add(
                brand
        );

        titlePanel.add(
                Box.createVerticalStrut(4)
        );

        JLabel title =
                new JLabel(
                        "My Profile"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        29
                )
        );

        title.setForeground(
                DARK_BLUE
        );

        JLabel subtitle =
                new JLabel(
                        "View and manage your personal and academic information."
                );

        subtitle.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        subtitle.setForeground(
                TEXT_GRAY
        );

        titlePanel.add(
                title
        );

        titlePanel.add(
                Box.createVerticalStrut(3)
        );

        titlePanel.add(
                subtitle
        );

        header.add(
                titlePanel,
                BorderLayout.WEST
        );

        // -------------------------------------------------
        // RIGHT
        // -------------------------------------------------

        JPanel rightHeader =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                15,
                                18
                        )
                );

        rightHeader.setOpaque(false);

        JLabel welcome =
                new JLabel(
                        "Welcome, Student"
                );

        welcome.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        welcome.setForeground(
                DARK_BLUE
        );

        refreshButton =
                createHeaderButton(
                        "Refresh"
                );

        refreshButton.addActionListener(
                e -> refreshProfileData(true)
        );

        rightHeader.add(
                welcome
        );

        rightHeader.add(
                refreshButton
        );

        header.add(
                rightHeader,
                BorderLayout.EAST
        );

        return header;
    }

    // =====================================================
    // LEFT PROFILE CARD (ID CARD STYLE)
    // =====================================================

    private JPanel createProfileCard() {

        JPanel card =
                createCard();

        card.setLayout(
                new BorderLayout()
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER
                        ),
                        new EmptyBorder(
                                14,
                                18,
                                14,
                                18
                        )
                )
        );

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(WHITE);
        body.setOpaque(false);

        // Top pill badge: STUDENT ID CARD • SEM ...
        idBadgeLabel = new JLabel("STUDENT ID CARD  •  SEM -");
        idBadgeLabel.setFont(new Font("Arial", Font.BOLD, 10));
        idBadgeLabel.setForeground(WHITE);
        idBadgeLabel.setBackground(DARK_BLUE);
        idBadgeLabel.setOpaque(true);
        idBadgeLabel.setBorder(new EmptyBorder(6, 14, 6, 14));
        idBadgeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        body.add(idBadgeLabel);
        body.add(Box.createVerticalStrut(14));

        // Circular profile photo
        profileImageLabel = new JLabel();
        profileImageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        profileImageLabel.setVerticalAlignment(SwingConstants.CENTER);
        profileImageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        profileImageLabel.setIcon(createCircularAvatar(null, "S", 118));

        body.add(profileImageLabel);
        body.add(Box.createVerticalStrut(12));

        // Name
        nameLabel = new JLabel("Student Name", SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 22));
        nameLabel.setForeground(DARK_BLUE);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(nameLabel);

        // Course
        courseLabel = new JLabel("Student", SwingConstants.CENTER);
        courseLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        courseLabel.setForeground(TEXT_GRAY);
        courseLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(Box.createVerticalStrut(2));
        body.add(courseLabel);

        // Active badge
        JLabel activeBadge = new JLabel("• Active Student");
        activeBadge.setFont(new Font("Arial", Font.BOLD, 10));
        activeBadge.setForeground(new Color(16, 145, 92));
        activeBadge.setBackground(new Color(225, 250, 238));
        activeBadge.setOpaque(true);
        activeBadge.setBorder(new EmptyBorder(5, 12, 5, 12));
        activeBadge.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(Box.createVerticalStrut(8));
        body.add(activeBadge);

        // Summary cards (Semester | Course | Enrollment)
        JPanel summaryPanel = new JPanel(new GridLayout(1, 3, 8, 0));
        summaryPanel.setOpaque(false);
        summaryPanel.setBorder(new EmptyBorder(14, 0, 12, 0));
        summaryPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        summaryPanel.add(createSmallStatCard("-", "Semester", SOFT_BLUE));
        summaryPanel.add(createSmallStatCard("-", "Course", SOFT_ORANGE));
        summaryPanel.add(createSmallStatCard("-", "Enrollment", SOFT_PURPLE));

        body.add(summaryPanel);

        JSeparator separator = new JSeparator();
        separator.setForeground(BORDER);
        separator.setAlignmentX(Component.CENTER_ALIGNMENT);
        body.add(separator);
        body.add(Box.createVerticalStrut(10));

        // Clean 2-column contact rows (Email | Phone | Joined)
        JPanel contactRowsPanel = new JPanel();
        contactRowsPanel.setLayout(new BoxLayout(contactRowsPanel, BoxLayout.Y_AXIS));
        contactRowsPanel.setOpaque(false);
        contactRowsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        contactEmailVal = new JLabel("Loading...");
        contactPhoneVal = new JLabel("Loading...");
        contactJoinedVal = new JLabel("Loading...");

        contactRowsPanel.add(createContactRow("✉", "Email", contactEmailVal));
        contactRowsPanel.add(Box.createVerticalStrut(10));
        contactRowsPanel.add(createContactRow("☎", "Phone", contactPhoneVal));
        contactRowsPanel.add(Box.createVerticalStrut(10));
        contactRowsPanel.add(createContactRow("▣", "Joined", contactJoinedVal));

        body.add(contactRowsPanel);

        card.add(body, BorderLayout.CENTER);
        return card;
    }

    private JPanel createContactRow(String icon, String labelText, JLabel valueLabel) {
        JPanel row = new JPanel(new BorderLayout(10, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 26));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        left.setOpaque(false);

        JLabel iconLbl = new JLabel(icon);
        iconLbl.setFont(new Font("Arial", Font.BOLD, 12));
        iconLbl.setForeground(DARK_BLUE);

        JLabel titleLbl = new JLabel(labelText);
        titleLbl.setFont(new Font("Arial", Font.BOLD, 12));
        titleLbl.setForeground(DARK_BLUE);

        left.add(iconLbl);
        left.add(titleLbl);

        valueLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        valueLabel.setForeground(TEXT_DARK);
        valueLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        row.add(left, BorderLayout.WEST);
        row.add(valueLabel, BorderLayout.EAST);

        return row;
    }

    // =====================================================
    // PERSONAL INFORMATION CARD
    // =====================================================

    private JPanel createPersonalInformationCard() {

        JPanel card =
                createCard();

        card.setLayout(
                new BorderLayout()
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER
                        ),
                        new EmptyBorder(
                                12,
                                12,
                                15,
                                12
                        )
                )
        );

        JPanel header =
                createSectionHeader(
                        "●",
                        "Personal Information",
                        "Edit Profile"
                );

        card.add(
                header,
                BorderLayout.NORTH
        );

        JPanel details =
                new JPanel(
                        new GridLayout(
                                3,
                                2,
                                12,
                                10
                        )
                );

        details.setBackground(
                WHITE
        );

        details.setBorder(
                new EmptyBorder(
                        12,
                        5,
                        0,
                        5
                )
        );

        enrollmentValue = createInformationValue("Loading...");
        details.add(createInformationItem("▣", "Enrollment No.", enrollmentValue));

        courseValue = createInformationValue("Loading...");
        details.add(createInformationItem("◆", "Course", courseValue));

        fullNameValue = createInformationValue("Loading...");
        details.add(createInformationItem("●", "Full Name", fullNameValue));

        semesterValue = createInformationValue("Loading...");
        details.add(createInformationItem("▥", "Semester", semesterValue));

        phoneInfoValue = createInformationValue("Loading...");
        details.add(createInformationItem("☎", "Phone Number", phoneInfoValue));

        emailInfoValue = createInformationValue("Loading...");
        details.add(createInformationItem("✉", "Email", emailInfoValue));

        card.add(
                details,
                BorderLayout.CENTER
        );

        return card;
    }

    // =====================================================
    // ADDITIONAL INFORMATION CARD
    // =====================================================

    private JPanel createAdditionalInformationCard() {

        JPanel card =
                createCard();

        card.setLayout(
                new BorderLayout()
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER
                        ),
                        new EmptyBorder(
                                12,
                                12,
                                12,
                                12
                        )
                )
        );

        JPanel header =
                createSimpleSectionHeader(
                        "★",
                        "About & Skills"
                );

        card.add(
                header,
                BorderLayout.NORTH
        );

        JPanel content =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                15,
                                0
                        )
                );

        content.setBackground(
                WHITE
        );

        content.setBorder(
                new EmptyBorder(
                        10,
                        5,
                        5,
                        5
                )
        );

        // =================================================
        // BIO
        // =================================================

        JPanel bioPanel =
                new JPanel(
                        new BorderLayout()
                );

        bioPanel.setBackground(
                new Color(
                        248,
                        251,
                        253
                )
        );

        bioPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER
                        ),
                        new EmptyBorder(
                                10,
                                12,
                                10,
                                12
                        )
                )
        );

        JLabel bioTitle =
                new JLabel(
                        "About Me"
                );

        bioTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        bioTitle.setForeground(
                DARK_BLUE
        );

        bioArea =
                new JTextArea(
                        "Loading..."
                );

        bioArea.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        bioArea.setForeground(
                TEXT_GRAY
        );

        bioArea.setBackground(
                new Color(
                        248,
                        251,
                        253
                )
        );

        bioArea.setLineWrap(
                true
        );

        bioArea.setWrapStyleWord(
                true
        );

        bioArea.setEditable(
                false
        );

        bioArea.setBorder(
                new EmptyBorder(
                        8,
                        0,
                        0,
                        0
                )
        );

        bioPanel.add(
                bioTitle,
                BorderLayout.NORTH
        );

        bioPanel.add(
                bioArea,
                BorderLayout.CENTER
        );

        content.add(
                bioPanel
        );

        // =================================================
        // SKILLS
        // =================================================

        JPanel skillsPanel =
                new JPanel(
                        new BorderLayout()
                );

        skillsPanel.setBackground(
                new Color(
                        248,
                        251,
                        253
                )
        );

        skillsPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER
                        ),
                        new EmptyBorder(
                                10,
                                12,
                                10,
                                12
                        )
                )
        );

        JLabel skillsTitle =
                new JLabel(
                        "Skills"
                );

        skillsTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        skillsTitle.setForeground(
                DARK_BLUE
        );

        skillsValue =
                new JLabel(
                        "Loading..."
                );

        skillsValue.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        skillsValue.setForeground(
                TEXT_GRAY
        );

        skillsValue.setVerticalAlignment(
                SwingConstants.TOP
        );

        skillsValue.setBorder(
                new EmptyBorder(
                        8,
                        0,
                        0,
                        0
                )
        );

        skillsPanel.add(
                skillsTitle,
                BorderLayout.NORTH
        );

        skillsPanel.add(
                skillsValue,
                BorderLayout.CENTER
        );

        JPanel links =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                5,
                                5
                        )
                );

        links.setBackground(
                new Color(
                        248,
                        251,
                        253
                )
        );

        githubValue =
                createLinkLabel(
                        "GitHub"
                );

        linkedinValue =
                createLinkLabel(
                        "LinkedIn"
                );

        links.add(
                githubValue
        );

        links.add(
                linkedinValue
        );

        skillsPanel.add(
                links,
                BorderLayout.SOUTH
        );

        content.add(
                skillsPanel
        );

        card.add(
                content,
                BorderLayout.CENTER
        );

        return card;
    }

    // =====================================================
    // CREATE CARD
    // =====================================================

    private JPanel createCard() {

        JPanel panel =
                new RoundedPanel(
                        24,
                        WHITE
                );

        panel.setOpaque(false);

        return panel;
    }

    // =====================================================
    // SECTION HEADER
    // =====================================================

    private JPanel createSectionHeader(
            String icon,
            String title,
            String buttonText
    ) {

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                LIGHT_TEAL
        );

        header.setBorder(
                new EmptyBorder(
                        7,
                        10,
                        7,
                        8
                )
        );

        JLabel titleLabel =
                new JLabel(
                        icon + "  " + title
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        titleLabel.setForeground(
                DARK_BLUE
        );

        header.add(
                titleLabel,
                BorderLayout.WEST
        );

        JButton editButton =
                new JButton(
                        buttonText
                );

        editButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        11
                )
        );

        editButton.setForeground(
                WHITE
        );

        editButton.setBackground(
                TEAL
        );

        editButton.setFocusPainted(
                false
        );

        editButton.setBorder(
                BorderFactory.createEmptyBorder(
                        7,
                        12,
                        7,
                        12
                )
        );

        editButton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        editButton.addActionListener(
                e -> {

                    try {

                        new EditStudentProfileFrame(
                                studentEmail
                        );

                    } catch (Exception ex) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Edit Profile module is not available yet.",
                                "Information",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
        );

        header.add(
                editButton,
                BorderLayout.EAST
        );

        return header;
    }

    // =====================================================
    // SIMPLE SECTION HEADER
    // =====================================================

    private JPanel createSimpleSectionHeader(
            String icon,
            String title
    ) {

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                LIGHT_TEAL
        );

        header.setBorder(
                new EmptyBorder(
                        7,
                        10,
                        7,
                        10
                )
        );

        JLabel label =
                new JLabel(
                        icon + "  " + title
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        label.setForeground(
                DARK_BLUE
        );

        header.add(
                label,
                BorderLayout.WEST
        );

        return header;
    }

    // =====================================================
    // INFORMATION ITEM
    // =====================================================

    private JPanel createInformationItem(
            String icon,
            String title,
            JLabel value
    ) {

        JPanel item =
                new JPanel(
                        new BorderLayout(
                                8,
                                0
                        )
                );

        item.setBackground(
                WHITE
        );

        JPanel iconBox =
                new JPanel(
                        new GridBagLayout()
                );

        iconBox.setBackground(
                SOFT_BLUE
        );

        iconBox.setPreferredSize(
                new Dimension(
                        38,
                        42
                )
        );

        JLabel iconLabel =
                new JLabel(
                        icon
                );

        iconLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        iconLabel.setForeground(
                TEAL_DARK
        );

        iconBox.add(
                iconLabel
        );

        item.add(
                iconBox,
                BorderLayout.WEST
        );

        JPanel text =
                new JPanel();

        text.setLayout(
                new BoxLayout(
                        text,
                        BoxLayout.Y_AXIS
                )
        );

        text.setBackground(
                WHITE
        );

        JLabel titleLabel =
                new JLabel(
                        title
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        10
                )
        );

        titleLabel.setForeground(
                DARK_BLUE
        );

        value.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        value.setForeground(
                TEXT_GRAY
        );

        value.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        230,
                                        236,
                                        241
                                )
                        ),
                        BorderFactory.createEmptyBorder(
                                5,
                                8,
                                5,
                                8
                        )
                )
        );

        text.add(
                titleLabel
        );

        text.add(
                Box.createVerticalStrut(4)
        );

        text.add(
                value
        );

        item.add(
                text,
                BorderLayout.CENTER
        );

        return item;
    }

    // =====================================================
    // INFORMATION VALUE
    // =====================================================

    private JLabel createInformationValue(
            String text
    ) {

        JLabel label =
                new JLabel(
                        text
                );

        label.setOpaque(
                true
        );

        label.setBackground(
                new Color(
                        241,
                        246,
                        249
                )
        );

        return label;
    }

    // =====================================================
    // SMALL STAT CARD
    // =====================================================

    private JPanel createSmallStatCard(
            String mainText,
            String title,
            Color background
    ) {

        JPanel panel =
                new JPanel();

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );

        panel.setBackground(
                background
        );

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        225,
                                        235,
                                        240
                                )
                        ),
                        new EmptyBorder(
                                8,
                                5,
                                8,
                                5
                        )
                )
        );

        JLabel main =
                new JLabel(
                        mainText,
                        SwingConstants.CENTER
                );

        if ("Semester".equals(title)) {
            summarySemesterValue = main;
        } else if ("Course".equals(title)) {
            summaryCourseValue = main;
        } else if ("Enrollment".equals(title)) {
            summaryEnrollmentValue = main;
        }

        main.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        main.setToolTipText(
                mainText
        );

        main.setForeground(
                DARK_BLUE
        );

        main.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );
        main.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        24
                )
        );

        JLabel small =
                new JLabel(
                        title,
                        SwingConstants.CENTER
                );

        small.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        9
                )
        );

        small.setForeground(
                TEXT_GRAY
        );

        small.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        panel.add(
                main
        );

        panel.add(
                Box.createVerticalStrut(3)
        );

        panel.add(
                small
        );

        return panel;
    }

    // =====================================================
    // LINK LABEL
    // =====================================================

    private JLabel createLinkLabel(
            String text
    ) {

        JLabel label =
                new JLabel(
                        text
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        11
                )
        );

        label.setForeground(
                TEAL_DARK
        );

        label.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        label.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        195,
                                        225,
                                        230
                                )
                        ),
                        BorderFactory.createEmptyBorder(
                                5,
                                9,
                                5,
                                9
                        )
                )
        );

        label.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            MouseEvent e
                    ) {

                        String url = null;

                        if (
                                text.equals("GitHub")
                                        && loadedGithub != null
                        ) {

                            url =
                                    loadedGithub;

                        } else if (
                                text.equals("LinkedIn")
                                        && loadedLinkedin != null
                        ) {

                            url =
                                    loadedLinkedin;
                        }

                        openUrl(url);
                    }
                }
        );

        return label;
    }

    // =====================================================
    // HEADER BUTTON
    // =====================================================

    private JButton createHeaderButton(
            String text
    ) {

        JButton button =
                new JButton(
                        text
                );

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        11
                )
        );

        button.setForeground(
                WHITE
        );

        button.setBackground(
                TEAL
        );

        button.setFocusPainted(
                false
        );

        button.setBorder(
                BorderFactory.createEmptyBorder(
                        7,
                        15,
                        7,
                        15
                )
        );

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        return button;
    }

    // =====================================================
    // CIRCULAR AVATAR IMAGE
    // =====================================================

    private ImageIcon createCircularAvatar(BufferedImage source, String fallbackText, int size) {
        BufferedImage output = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = output.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        Ellipse2D.Double clip = new Ellipse2D.Double(2, 2, size - 4, size - 4);
        g2.setClip(clip);

        if (source != null) {
            double srcRatio = (double) source.getWidth() / source.getHeight();
            int drawW;
            int drawH;
            int drawX;
            int drawY;

            if (srcRatio > 1.0) {
                drawH = size;
                drawW = (int) Math.round(size * srcRatio);
                drawX = (size - drawW) / 2;
                drawY = 0;
            } else {
                drawW = size;
                drawH = (int) Math.round(size / srcRatio);
                drawX = 0;
                drawY = (size - drawH) / 2;
            }
            g2.drawImage(source, drawX, drawY, drawW, drawH, null);
        } else {
            g2.setColor(TEAL);
            g2.fill(clip);

            g2.setClip(null);
            g2.setColor(WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, size / 3));
            FontMetrics fm = g2.getFontMetrics();
            String text = getInitials(fallbackText);
            int x = (size - fm.stringWidth(text)) / 2;
            int y = (size - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(text, x, y);
        }

        // Clean outer ring
        g2.setClip(null);
        g2.setColor(new Color(195, 225, 232));
        g2.setStroke(new BasicStroke(2.5f));
        g2.draw(new Ellipse2D.Double(2, 2, size - 4, size - 4));

        g2.dispose();
        return new ImageIcon(output);
    }

    private void loadProfileImage(String photoPath, String studentName) {
        BufferedImage loaded = null;
        if (photoPath != null && !photoPath.trim().isEmpty()) {
            try {
                File file = new File(photoPath.trim());
                if (file.exists()) {
                    loaded = ImageIO.read(file);
                }
            } catch (Exception ignored) {
                loaded = null;
            }
        }
        profileImageLabel.setIcon(createCircularAvatar(loaded, studentName, 118));
    }

    // =====================================================
    // INITIALS
    // =====================================================

    private String getInitials(
            String name
    ) {

        if (
                name == null
                        || name.trim().isEmpty()
        ) {

            return "S";
        }

        String[] parts =
                name.trim().split(
                        "\\s+"
                );

        if (parts.length == 1) {

            return parts[0]
                    .substring(
                            0,
                            1
                    )
                    .toUpperCase();
        }

        return (
                parts[0].substring(0, 1)
                        + parts[parts.length - 1]
                        .substring(0, 1)
        ).toUpperCase();
    }

    // =====================================================
    // REFRESH PROFILE DATA
    // =====================================================

    private void refreshProfileData(boolean showFeedbackPopup) {
        if (studentEmail == null || studentEmail.isBlank()) {
            showStudentNotFound();
            return;
        }

        if (refreshButton != null) {
            refreshButton.setEnabled(false);
            refreshButton.setText("Refreshing...");
        }

        new SwingWorker<JsonNode, Void>() {
            @Override
            protected JsonNode doInBackground() throws Exception {
                return ApiClient.get("/students/profile?email=" +
                        java.net.URLEncoder.encode(studentEmail.trim(), java.nio.charset.StandardCharsets.UTF_8));
            }

            @Override
            protected void done() {
                try {
                    JsonNode data = get();
                    applyProfileJson(data);
                    updateUIWithStudentData();
                    if (showFeedbackPopup) {
                        JOptionPane.showMessageDialog(
                                StudentProfileFrame.this,
                                "Profile refreshed successfully.",
                                "Refreshed",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                } catch (Exception ex) {
                    Throwable cause = ex.getCause() != null ? ex.getCause() : ex;
                    if (cause instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    JOptionPane.showMessageDialog(
                            StudentProfileFrame.this,
                            "Unable to load profile from CampusConnect server.\n" + cause.getMessage(),
                            "Server Connection Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    showStudentNotFound();
                } finally {
                    if (refreshButton != null) {
                        refreshButton.setEnabled(true);
                        refreshButton.setText("Refresh");
                    }
                }
            }
        }.execute();
    }

    private void applyProfileJson(JsonNode data) {
        loadedName = safeString(ApiClient.text(data, "name"));
        loadedEmail = safeString(ApiClient.text(data, "email"));
        loadedCourse = safeString(ApiClient.text(data, "course"));
        loadedPhone = safeString(ApiClient.text(data, "phone"));
        loadedEnrollment = safeString(ApiClient.text(data, "enrollment_no", "enrollmentNo"));
        loadedPhoto = safeString(ApiClient.text(data, "profile_photo", "profilePhoto"));
        loadedBio = safeString(ApiClient.text(data, "bio"));
        loadedSkills = safeString(ApiClient.text(data, "skills_summary", "skillsSummary"));
        loadedGithub = safeString(ApiClient.text(data, "github_url", "githubUrl"));
        loadedLinkedin = safeString(ApiClient.text(data, "linkedin_url", "linkedinUrl"));
        String semester = ApiClient.text(data, "semester");
        loadedSemester = semester == null || semester.isBlank() ? "Not available" : semester;
        JsonNode created = data.get("created_at");
        if (created == null) created = data.get("createdAt");
        loadedCreatedAt = "Not available";
        if (created != null && !created.isNull()) {
            try {
                if (created.isNumber()) {
                    loadedCreatedAt = new SimpleDateFormat("dd MMM yyyy").format(new java.util.Date(created.asLong()));
                } else {
                    String raw = created.asText();
                    loadedCreatedAt = raw.length() >= 10 ? raw.substring(0, 10) : raw;
                }
            } catch (Exception ignored) { }
        }
    }

    // =====================================================
    // UPDATE UI
    // =====================================================

    private void updateUIWithStudentData() {

        String semBadgeText = "Not available".equals(loadedSemester) ? "-" : loadedSemester;
        idBadgeLabel.setText("STUDENT ID CARD  •  SEM " + semBadgeText);

        nameLabel.setText(
                loadedName.isEmpty()
                        ? "Student"
                        : loadedName
        );

        courseLabel.setText(
                loadedCourse.isEmpty()
                        ? "Student"
                        : loadedCourse + " Student"
        );

        contactEmailVal.setText(safeDisplay(loadedEmail));
        contactPhoneVal.setText(safeDisplay(loadedPhone));
        contactJoinedVal.setText(safeDisplay(loadedCreatedAt));

        enrollmentValue.setText(safeDisplay(loadedEnrollment));
        fullNameValue.setText(safeDisplay(loadedName));
        courseValue.setText(safeDisplay(loadedCourse));
        semesterValue.setText(safeDisplay(loadedSemester));
        phoneInfoValue.setText(safeDisplay(loadedPhone));
        emailInfoValue.setText(safeDisplay(loadedEmail));

        summarySemesterValue.setText(safeDisplay(loadedSemester));
        summaryCourseValue.setText(safeDisplay(loadedCourse));
        summaryEnrollmentValue.setText(safeDisplay(loadedEnrollment));

        bioArea.setText(
                loadedBio.isEmpty()
                        ? "No bio added yet."
                        : loadedBio
        );

        skillsValue.setText(
                "<html>"
                        + formatSkills(
                        loadedSkills
                )
                        + "</html>"
        );

        if (loadedGithub.isEmpty()) {
            githubValue.setText("GitHub");
            githubValue.setForeground(TEXT_GRAY);
        } else {
            githubValue.setText("GitHub ↗");
            githubValue.setForeground(TEAL_DARK);
        }

        if (loadedLinkedin.isEmpty()) {
            linkedinValue.setText("LinkedIn");
            linkedinValue.setForeground(TEXT_GRAY);
        } else {
            linkedinValue.setText("LinkedIn ↗");
            linkedinValue.setForeground(TEAL_DARK);
        }

        loadProfileImage(loadedPhoto, loadedName);
        repaint();
    }

    // =====================================================
    // FORMAT SKILLS
    // =====================================================

    private String formatSkills(
            String skills
    ) {

        if (
                skills == null
                        || skills.trim().isEmpty()
        ) {

            return "No skills added yet.";
        }

        String[] skillArray =
                skills.split(
                        ","
                );

        StringBuilder builder =
                new StringBuilder();

        for (
                String skill :
                skillArray
        ) {

            String trimmed =
                    skill.trim();

            if (
                    !trimmed.isEmpty()
            ) {

                builder.append(
                        "<span style='background:#E8F8FA;"
                                + "padding:5px;'>"
                                + trimmed
                                + "</span> "
                );
            }
        }

        return builder.toString();
    }

    // =====================================================
    // SAFE STRING
    // =====================================================

    private String safeString(
            String value
    ) {

        return value == null
                ? ""
                : value.trim();
    }

    // =====================================================
    // SAFE DISPLAY
    // =====================================================

    private String safeDisplay(
            String value
    ) {

        if (
                value == null
                        || value.trim().isEmpty()
        ) {

            return "Not available";
        }

        return value;
    }

    // =====================================================
    // OPEN URL
    // =====================================================

    private void openUrl(
            String url
    ) {

        if (
                url == null
                        || url.trim().isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "This profile link is not available.",
                    "Link Not Available",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        try {

            if (
                    Desktop.isDesktopSupported()
            ) {

                Desktop.getDesktop().browse(
                        new URI(
                                url
                        )
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        url,
                        "Profile Link",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to open link:\n"
                            + url,
                    "Link Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // STUDENT NOT FOUND
    // =====================================================

    private void showStudentNotFound() {

        nameLabel.setText("Student Not Found");
        courseLabel.setText("CampusConnect Student");
        contactEmailVal.setText(safeDisplay(studentEmail));

        JOptionPane.showMessageDialog(
                this,
                "Student details not found for:\n"
                        + studentEmail,
                "Student Not Found",
                JOptionPane.WARNING_MESSAGE
        );
    }

    // =====================================================
    // ROUNDED PANEL
    // =====================================================

    private static class RoundedPanel extends JPanel {

        private final int radius;
        private final Color backgroundColor;

        RoundedPanel(int radius, Color backgroundColor) {
            this.radius = radius;
            this.backgroundColor = backgroundColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );
            g2.setColor(backgroundColor);
            g2.fillRoundRect(
                    0, 0, getWidth() - 1, getHeight() - 1,
                    radius, radius
            );
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // =====================================================
    // CAMPUSCONNECT BACKGROUND
    // =====================================================

    private static class CampusBackgroundPanel extends JPanel {

        CampusBackgroundPanel() {
            setOpaque(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(239, 249, 253),
                    w, h, new Color(216, 239, 248)
            );
            g2.setPaint(gradient);
            g2.fillRect(0, 0, w, h);

            g2.setColor(new Color(20, 166, 180, 28));
            g2.fillOval(-180, h / 2 - 220, 560, 560);
            g2.fillOval(w - 360, -170, 500, 500);

            g2.setColor(new Color(20, 55, 95, 18));
            g2.fillOval(w - 260, h - 230, 420, 420);

            g2.setColor(new Color(255, 255, 255, 100));
            g2.fillOval(w / 2 - 150, -230, 500, 500);

            g2.setColor(new Color(20, 166, 180, 45));
            for (int x = 28; x < 180; x += 22) {
                for (int y = 150; y < 260; y += 22) {
                    g2.fillOval(x, y, 5, 5);
                }
            }

            g2.dispose();
        }
    }

    // =====================================================
    // MAIN
    // =====================================================

    public static void main(
            String[] args
    ) {

        SwingUtilities.invokeLater(
                () ->
                        new StudentProfileFrame(
                                "aditya@gmail.com"
                        )
        );
    }
}