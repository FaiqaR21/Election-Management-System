package electionsystems;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.text.ParseException;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.MaskFormatter;

public class Dashboards extends javax.swing.JFrame {
    private JTextField timerField;
private Timer timer;
private int timeLeft;

    String cnic = "";

    private Socket socket;
 private PrintWriter out;
 private BufferedReader in;
String detectedNA = "";
String detectedPP = "";

    /**
     * Creates new form Dashboards
     */
   public Dashboards(boolean startTimer) {
    initComponents();
    connectToServer();
    jLabel6 = new javax.swing.JLabel();
    jLabel6.setText("Voter Verification");
    jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            jLabel6MouseClicked(evt);
        }
    });
    set();
    setImage();
    setLabel();

    if (startTimer) {
        startCountdownTimer();
    }
}


private void startCountdownTimer() {
    countdownTimer = new Timer(1000, new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            if (timeRemaining > 0) {
                int minutes = timeRemaining / 60;
                int seconds = timeRemaining % 60;
                timertime.setText(String.format("%02d:%02d", minutes, seconds));
                timeRemaining--;
            } else {
                countdownTimer.stop();
                dispose();
            }
        }
    });
    countdownTimer.start();
}


    
     private void connectToServer() {
 try {
 socket = new Socket("192.168.100.80", 4444);
 out = new PrintWriter(socket.getOutputStream(), true);
 in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
 JOptionPane.showMessageDialog(this,"Connected to server successfully.\n");
 } catch (IOException e) {
 JOptionPane.showMessageDialog(this, "Error connecting to server: " + e.getMessage(),
 "Connection Error", JOptionPane.ERROR_MESSAGE);
 System.exit(1);
 }
 }
//     public Connection ConnectToDatabase() {
//    try {
//        Class.forName("com.mysql.cj.jdbc.Driver");
//        Connection con = DriverManager.getConnection(
//            "jdbc:mysql://localhost:3306/voter_db", "root", "faiqa"
//        );
//        return con;
//    } catch (Exception e) {
//        e.printStackTrace();
//        return null;
//    }
//}

private JFormattedTextField cnicField;

   public void loadNACandidates(String selectedNA) {
    String[] columns = {"Candidate Name", "Party", "Symbol"};
    String[][] data;

    switch (selectedNA) {
        case "NA 120":
            data = new String[][] {
                {"Imran Khan", "PTI", "Bat"}, {"Imran Riaz", "PPP", "Arrow"},
                {"Nawaz Sharif", "PMLN", "Lion"}, {"Jamal Khan", "TLP", "Crane"},
                {"Aun Chaudhary", "BNP", "Cycle"}, {"Ishtiaq Ahmad", "PMLQ", "Tractor"},
                {"Mian Arif", "BAP", "Eagle"}, {"Malik Zaman", "PNP", "Engine"},
                {"Sana Qamar", "JI", "Scale"}, {"Umer Raza", "MQM", "Kite"}
            };
            break;

        case "NA 125":
            data = new String[][] {
                {"Azeen ul din", "PTI", "Bat"}, {"Asad Farooq", "PPP", "Arrow"},
                {"Shbaz Sharif", "PMLN", "Lion"}, {"Faheem", "TLP", "Crane"},
                {"Chaudhary Arham", "BNP", "Cycle"}, {"Ahmad Mohsin", "PMLQ", "Tractor"},
                {"Arfa Shabeer", "BAP", "Eagle"}, {"Zubair Shafique", "PNP", "Engine"},
                {"Sobia Shahid", "JI", "Scale"}, {"Ahmed Faheem", "MQM", "Kite"}
            };
            break;

        // Add other NA cases similarly...

        default:
            data = new String[0][0];
    }

    DefaultTableModel model = new DefaultTableModel(data, columns);
    jTableNA.setModel(model);
}
public void loadPPCandidates(String selectedPP) {
    String[] columns = {"Candidate Name", "Party", "Symbol"};
    String[][] data;

    switch (selectedPP) {
        case "PP 210":
            data = new String[][] {
                {"Ali Raza", "PTI", "Bat"}, {"Nabeel Shah", "PPP", "Arrow"},
                {"Ahsan Iqbal", "PMLN", "Lion"}, {"Bilal Khan", "TLP", "Crane"},
                {"Danish Ahmed", "BNP", "Cycle"}, {"Farhan Zia", "PMLQ", "Tractor"},
                {"Waleed Aslam", "BAP", "Eagle"}, {"Rashid Mehmood", "PNP", "Engine"},
                {"Sania Tariq", "JI", "Scale"}, {"Hashim Raza", "MQM", "Kite"}
            };
            break;

   

        default:
            data = new String[0][0];
    }

    DefaultTableModel model = new DefaultTableModel(data, columns);
    jTablePP.setModel(model);
}

    public void setImage() {
      ImageIcon icon = new ImageIcon("C:\\Users\\User\\Downloads\\projct\\elec.png");
      Image image =icon.getImage();
     ImageIcon scale= new ImageIcon (image.getScaledInstance(580, 390,Image.SCALE_SMOOTH));
     sic.setIcon(scale);
     ss3.setIcon(scale);
     pic.setBackground(new Color(129,163,111)); // Fill with color
pic.setOpaque(true);
     
    }
     private void setLabel() {
    

     }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        voterpanel = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jComboBoxNA = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableNA = new javax.swing.JTable();
        jButton6 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jComboBoxPP = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTablePP = new javax.swing.JTable();
        jButton7 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jButton4 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        ss4 = new javax.swing.JLabel();
        ss3 = new javax.swing.JLabel();
        sic = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        timertime = new javax.swing.JTextField();
        pic = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        voterpanel.setBackground(new java.awt.Color(0, 0, 0));
        voterpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(102, 102, 102,80));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Enter Your CNIC:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 160, 40));

        jTextField2.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });
        jPanel1.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 260, 310, 40));

        jButton5.setBackground(new java.awt.Color(129, 163, 111));
        jButton5.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Verify");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 350, 210, 40));

        jTabbedPane1.addTab("tab1", jPanel1);

        jPanel2.setBackground(new java.awt.Color(102, 102, 102,80));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Select Your NA:");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 220, 130, 40));

        jComboBoxNA.setBackground(new java.awt.Color(255, 255, 255));
        jComboBoxNA.setForeground(new java.awt.Color(255, 255, 255));
        jComboBoxNA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "NA 120", "NA 125", "NA 130", "NA 135", "NA 140", "NA 145", "NA 150", "NA 155", "NA 160", "NA 165", " " }));
        jComboBoxNA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxNAActionPerformed(evt);
            }
        });
        jPanel2.add(jComboBoxNA, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 220, 150, 40));

        jLabel3.setFont(new java.awt.Font("sansserif", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Members Of National Assembly");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 160, 370, 40));

        jTableNA.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"", null, null},
                {"", null, null},
                {" ", null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Candidate", "Party", "Symbol"
            }
        ));
        jScrollPane1.setViewportView(jTableNA);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 370, 590, 130));

        jButton6.setBackground(new java.awt.Color(129, 163, 111));
        jButton6.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Select");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, 180, 40));

        jButton1.setBackground(new java.awt.Color(129, 163, 111));
        jButton1.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Vote");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 280, 170, 40));

        jTabbedPane1.addTab("tab2", jPanel2);

        jPanel4.setBackground(new java.awt.Color(102, 102, 102,80));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Select Your PP:");
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 220, 130, 40));

        jComboBoxPP.setBackground(new java.awt.Color(255, 255, 255));
        jComboBoxPP.setForeground(new java.awt.Color(255, 255, 255));
        jComboBoxPP.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PP 210", "PP 215", "PP 220", "PP 225", "PP 230", "PP 235", "PP 240", "PP 245", "PP 250", "PP 255" }));
        jComboBoxPP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxPPActionPerformed(evt);
            }
        });
        jPanel4.add(jComboBoxPP, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 220, 150, 40));

        jLabel5.setFont(new java.awt.Font("sansserif", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Members Of Provincial Assembly");
        jPanel4.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 160, 390, 40));

        jTablePP.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"", null, null},
                {"", null, null},
                {" ", null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Candidate", "Party", "Symbol"
            }
        ));
        jScrollPane2.setViewportView(jTablePP);

        jPanel4.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 370, 590, 130));

        jButton7.setBackground(new java.awt.Color(129, 163, 111));
        jButton7.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("Select");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 290, 180, 40));

        jButton2.setBackground(new java.awt.Color(129, 163, 111));
        jButton2.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Vote");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 290, 170, 40));

        jTabbedPane1.addTab("tab3", jPanel4);

        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton4.setBackground(new java.awt.Color(129, 163, 111));
        jButton4.setText("Candidate based result");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 170, 210, 80));

        jButton3.setBackground(new java.awt.Color(129, 163, 111));
        jButton3.setText("Constituency based result");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 200, 80));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(jTable1);

        jPanel5.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 300, 550, 180));

        ss4.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\elec.png")); // NOI18N
        jPanel5.add(ss4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 580, 400));

        jPanel3.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        ss3.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\elec.png")); // NOI18N
        jPanel3.add(ss3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 106, 580, 400));

        jTabbedPane1.addTab("tab4", jPanel3);

        voterpanel.add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -140, 580, 530));

        sic.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\OIP.jpeg")); // NOI18N
        sic.setToolTipText("");
        sic.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 255, 255)));
        voterpanel.add(sic, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 2, 580, 390));

        getContentPane().add(voterpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 110, 580, 390));

        jLabel6.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\verify (2).png")); // NOI18N
        jLabel6.setText("Voter Verification");
        jLabel6.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 190, 40));

        jLabel8.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\people.png")); // NOI18N
        jLabel8.setText("Members of NA");
        jLabel8.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, 190, 40));

        jLabel9.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\team.png")); // NOI18N
        jLabel9.setText("Members of PP");
        jLabel9.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        jLabel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel9MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, 190, 40));

        jLabel10.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\team.png")); // NOI18N
        jLabel10.setText("Result");
        jLabel10.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        jLabel10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel10MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 420, 190, 40));

        timertime.setFont(new java.awt.Font("sansserif", 1, 24)); // NOI18N
        timertime.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                timertimeActionPerformed(evt);
            }
        });
        getContentPane().add(timertime, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 100, 50));

        pic.setBackground(new java.awt.Color(166, 94, 98));
        pic.setForeground(new java.awt.Color(166, 94, 98));
        getContentPane().add(pic, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 840, 550));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
    cnic = cnicField.getText().trim().replace("_", "");


if (!cnic.contains("-") || cnic.length() != 15) {
    JOptionPane.showMessageDialog(null, "Invalid CNIC format!");
    return;
}

try {
    Client.connectToServer();
    Client.out.println("verify;"+cnic);
    String response = Client.in.readLine();
    // If CNIC exists, now detect NA & PP
    if(response.equalsIgnoreCase("not verified"))
        return;
    String firstPart = cnic.split("-")[0];
    int code = Integer.parseInt(firstPart);
    if (code >= 35200 && code < 35300) {
        detectedNA = "NA 120"; detectedPP = "PP 210";
    } else if (code >= 35300 && code < 35400) {
        detectedNA = "NA 125"; detectedPP = "PP 215";
    } else if (code >= 35400 && code < 35500) {
        detectedNA = "NA 130"; detectedPP = "PP 220";
    } else if (code >= 35500 && code < 35600) {
        detectedNA = "NA 135"; detectedPP = "PP 225";
    } else if (code >= 35600 && code < 35700) {
        detectedNA = "NA 140"; detectedPP = "PP 230";
    } else if (code >= 35700 && code < 35800) {
        detectedNA = "NA 145"; detectedPP = "PP 235";
    } else if (code >= 35800 && code < 35900) {
        detectedNA = "NA 150"; detectedPP = "PP 240";
    } else if (code >= 35900 && code < 36000) {
        detectedNA = "NA 155"; detectedPP = "PP 245";
    } else if (code >= 36000 && code < 36100) {
        detectedNA = "NA 160"; detectedPP = "PP 250";
    } else if (code >= 36100 && code < 36200) {
        detectedNA = "NA 165"; detectedPP = "PP 255";
    } else {
        JOptionPane.showMessageDialog(null,"CNIC not in recognized range.");
        return;
    }

    JOptionPane.showMessageDialog(null, response + detectedNA + " & " + detectedPP);

    // Set ComboBoxes and load candidates
    jComboBoxNA.setSelectedItem(detectedNA);
    jComboBoxNA.setEnabled(false);
    loadNACandidates(detectedNA);

    jComboBoxPP.setSelectedItem(detectedPP);
    jComboBoxPP.setEnabled(false);
    loadPPCandidates(detectedPP);

    jTabbedPane1.setSelectedIndex(1); // go to NA voting tab
    Client.closeConnection();
   // con.close(); // Always close connection
} catch (Exception e) {
    JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
}

    }//GEN-LAST:event_jButton5ActionPerformed

    
    
    
    private void jComboBoxNAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxNAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxNAActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
// Inside the NA tab - Select button action
String[] columns = {"Candidate Name", "Party", "Symbol"};
DefaultTableModel model = new DefaultTableModel(columns, 0);

try {
    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/voter_db", "root", "faiqa");

    String query = """
        SELECT c.name AS candidate_name, c.party AS party_name, p.symbol
        FROM candidate c
        LEFT JOIN party p ON c.party = p.name
        WHERE c.constituency = ?
    """;
    PreparedStatement pst = con.prepareStatement(query);
    pst.setString(1, detectedNA); // Use detectedNA from CNIC screen

    ResultSet rs = pst.executeQuery();

    while (rs.next()) {
        String name = rs.getString("candidate_name");
        String party = rs.getString("party_name");
        String symbol = rs.getString("symbol");

        model.addRow(new String[]{name, party, symbol});
    }

    rs.close();
    pst.close();
    con.close();
} catch (Exception e) {
    e.printStackTrace();
    JOptionPane.showMessageDialog(null, "Error loading candidates: " + e.getMessage());
}

jTableNA.setModel(model); // Set data to NA candidates table

    }//GEN-LAST:event_jButton6ActionPerformed

    private void jComboBoxPPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxPPActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxPPActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        String[] columns = {"Candidate Name", "Party", "Symbol"};
DefaultTableModel model = new DefaultTableModel(columns, 0);

try {
    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/voter_db", "root", "faiqa");

    String query = """
        SELECT c.name AS candidate_name, c.party AS party_name, p.symbol
        FROM candidate c
        LEFT JOIN party p ON c.party = p.name
        WHERE c.constituency = ?
    """;

    PreparedStatement pst = con.prepareStatement(query);

    // Use the detectedPP constituency from CNIC verification
    if (detectedPP == null || detectedPP.isEmpty()) {
        JOptionPane.showMessageDialog(null, "PP constituency not detected. Please verify CNIC first.");
        return;
    }

    jComboBoxPP.setSelectedItem(detectedPP);
    jComboBoxPP.setEnabled(false);

    pst.setString(1, detectedPP); // e.g., "PP 220"

    ResultSet rs = pst.executeQuery();

    while (rs.next()) {
        String name = rs.getString("candidate_name");
        String party = rs.getString("party_name");
        String symbol = rs.getString("symbol");

        model.addRow(new String[]{name, party, symbol});
    }

    rs.close();
    pst.close();
    con.close();

} catch (Exception e) {
    e.printStackTrace();
    JOptionPane.showMessageDialog(null, "Error loading PP candidates: " + e.getMessage());
}

jTablePP.setModel(model); // Set model to the PP JTable

    }//GEN-LAST:event_jButton7ActionPerformed

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        jTabbedPane1.setSelectedIndex(0); // Switch to the first tab (Tab 1)

    }//GEN-LAST:event_jLabel6MouseClicked

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
jTabbedPane1.setSelectedIndex(1);     }//GEN-LAST:event_jLabel8MouseClicked

    private void jLabel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel9MouseClicked
        jTabbedPane1.setSelectedIndex(2); 
    }//GEN-LAST:event_jLabel9MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
  
        int selectedRow = jTableNA.getSelectedRow();

if (selectedRow != -1) {
    try {
        
        String selectedCandidateName = (String) jTableNA.getValueAt(selectedRow, 0);

        
        Connection con = ConnectToDatabase();
        String getCNICQuery = "SELECT cnic FROM candidate WHERE name = ?";
        PreparedStatement pst1 = con.prepareStatement(getCNICQuery);
        pst1.setString(1, selectedCandidateName);
        ResultSet rs1 = pst1.executeQuery();

        if (rs1.next()) {
            String selectedCandidateCNIC = rs1.getString("cnic");

            // 3. Insert vote into votes_na table
            String insertVoteQuery = "INSERT INTO votes_na (voter_cnic, candidate_cnic, constituency, voted_at) VALUES (?, ?, ?, NOW())";
            PreparedStatement pst2 = con.prepareStatement(insertVoteQuery);
            pst2.setString(1, cnic); // This should be the global variable containing voter's CNIC
            pst2.setString(2, selectedCandidateCNIC);
            pst2.setString(3, detectedNA); // Also global from CNIC verification
            pst2.executeUpdate();

            JOptionPane.showMessageDialog(this, "Vote cast successfully!");
            jTabbedPane1.setSelectedIndex(2); // Go to PP tab or thank-you tab
        } else {
            JOptionPane.showMessageDialog(this, "Candidate CNIC not found.");
        }

        // 4. Close all
        rs1.close();
        pst1.close();
        con.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error casting vote: " + e.getMessage());
    }

} else {
    JOptionPane.showMessageDialog(this, "No row selected. Please select a candidate.");
}

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
               int selectedRow = jTablePP.getSelectedRow();

if (selectedRow != -1) {
    try {
       
        String selectedCandidateName = (String) jTablePP.getValueAt(selectedRow, 0);

       
        Connection con = ConnectToDatabase();
        String getCNICQuery = "SELECT cnic FROM candidate WHERE name = ?";
        PreparedStatement pst1 = con.prepareStatement(getCNICQuery);
        pst1.setString(1, selectedCandidateName);
        ResultSet rs1 = pst1.executeQuery();

        if (rs1.next()) {
            String selectedCandidateCNIC = rs1.getString("cnic");

            // 3. Insert vote into votes_pp table
            String insertVoteQuery = "INSERT INTO votes_pp (voter_cnic, candidate_cnic, constituency, voted_at) VALUES (?, ?, ?, NOW())";
            PreparedStatement pst2 = con.prepareStatement(insertVoteQuery);
            pst2.setString(1, cnic); // voter's CNIC (global)
            pst2.setString(2, selectedCandidateCNIC);
            pst2.setString(3, detectedPP); // constituency from earlier step (global)
            pst2.executeUpdate();

            JOptionPane.showMessageDialog(this, "Vote cast successfully for PP!");
            jTabbedPane1.setSelectedIndex(0); // Go back to CNIC tab or end

        } else {
            JOptionPane.showMessageDialog(this, "Candidate CNIC not found.");
        }

        // 4. Close all
        rs1.close();
        pst1.close();
        con.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error casting vote: " + e.getMessage());
    }

} else {
    JOptionPane.showMessageDialog(this, "No row selected. Please select a candidate.");
}

    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jLabel10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel10MouseClicked
              jTabbedPane1.setSelectedIndex(3); 

    }//GEN-LAST:event_jLabel10MouseClicked

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
       try {
    Connection con = ConnectToDatabase();

    // Get NA vote count
    String queryNA = "SELECT COUNT(*) AS totalNA FROM votes_na WHERE constituency = ?";
    PreparedStatement pstNA = con.prepareStatement(queryNA);
    pstNA.setString(1, detectedNA);
    ResultSet rsNA = pstNA.executeQuery();

    int totalNAVotes = 0;
    if (rsNA.next()) {
        totalNAVotes = rsNA.getInt("totalNA");
    }

    // Get PP vote count
    String queryPP = "SELECT COUNT(*) AS totalPP FROM votes_pp WHERE constituency = ?";
    PreparedStatement pstPP = con.prepareStatement(queryPP);
    pstPP.setString(1, detectedPP);
    ResultSet rsPP = pstPP.executeQuery();

    int totalPPVotes = 0;
    if (rsPP.next()) {
        totalPPVotes = rsPP.getInt("totalPP");
    }

    // Show result in a message box or set on labels
    JOptionPane.showMessageDialog(this,
        detectedNA + " - Total Votes of NA: " + totalNAVotes + "\n" +
        detectedPP + " - Total Votes of PA: " + totalPPVotes);

    // Close everything
    rsNA.close(); rsPP.close();
    pstNA.close(); pstPP.close();
    con.close();

} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Error fetching vote results: " + e.getMessage());
}

    }//GEN-LAST:event_jButton3ActionPerformed
private Timer countdownTimer;

private int timeRemaining = 10 * 60;
    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
    countdownTimer = new Timer(1000, new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            if (timeRemaining > 0) {
                int minutes = timeRemaining / 60;
                int seconds = timeRemaining % 60;
                timertime.setText(String.format("%02d:%02d", minutes, seconds));
                timeRemaining--;
            } else {
                countdownTimer.stop();
                dispose();
            }
        }
    });
    countdownTimer.start();


    }//GEN-LAST:event_formWindowOpened

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
     jButton4.addActionListener(e -> {
    try {
        out.println("candidatewiseresult"); // send request

        java.util.List<String> lines = new ArrayList<>();
        String line;
        while (!(line = in.readLine()).equals("END")) {
            lines.add(line);
        }

        // Prepare data
        String[][] data = new String[lines.size()][4];
        for (int i = 0; i < lines.size(); i++) {
            String[] parts = lines.get(i).split("\\|");
            if (parts.length == 4) {
                data[i][0] = parts[0];
                data[i][1] = parts[1];
                data[i][2] = parts[2];
                data[i][3] = parts[3];
            }
        }

        String[] columnNames = {"CNIC", "Total Votes", "Party", "Name"};
        DefaultTableModel model = new DefaultTableModel(data, columnNames);
        jTable1.setModel(model);

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
    }
});


    }//GEN-LAST:event_jButton4ActionPerformed

    private void timertimeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_timertimeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_timertimeActionPerformed
private void set() {
    try {
        MaskFormatter formatter = new MaskFormatter("#####-#######-#");
        formatter.setPlaceholderCharacter('_');

        cnicField = new JFormattedTextField(formatter);
        cnicField.setBounds(jTextField2.getBounds());
        cnicField.setFont(jTextField2.getFont());
        cnicField.setForeground(jTextField2.getForeground());
        cnicField.setBackground(jTextField2.getBackground());

        // Add to parent container of jTextField2
        jTextField2.getParent().add(cnicField, new org.netbeans.lib.awtextra.AbsoluteConstraints(
            jTextField2.getX(), jTextField2.getY(),
            jTextField2.getWidth(), jTextField2.getHeight()));

        jTextField2.setVisible(false);  // hide old field

    } catch (ParseException e) {
        e.printStackTrace();
    }
}


    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Dashboards.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Dashboards.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Dashboards.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Dashboards.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
new Dashboards(false).setVisible(true);
            }
        });
    }
public Connection ConnectToDatabase() {
    
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/voter_db", "root", "faiqa"
        );
        return con;
    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}






    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JComboBox<String> jComboBoxNA;
    private javax.swing.JComboBox<String> jComboBoxPP;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTableNA;
    private javax.swing.JTable jTablePP;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JLabel pic;
    private javax.swing.JLabel sic;
    private javax.swing.JLabel ss3;
    private javax.swing.JLabel ss4;
    private javax.swing.JTextField timertime;
    private javax.swing.JPanel voterpanel;
    // End of variables declaration//GEN-END:variables
}
