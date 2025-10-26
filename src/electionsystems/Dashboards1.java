package electionsystems;


import electionsystems.Dashboards;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import static java.io.FileDescriptor.in;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import static java.lang.System.out;
import java.net.Socket;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import static javax.management.Query.in;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.MaskFormatter;
import java.sql.Statement;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

 
public class Dashboards1 extends javax.swing.JFrame {
     private DefaultTableModel NA;
    
    String cnicUserNAis = "";
    String cnicUserPPis = "";
private Socket socket;
 private PrintWriter out;
 private BufferedReader in;
    Map<String, String> candidateToParty = new HashMap<>();


    public Dashboards1() {
       
    initComponents();
 

      
    connectToServer(); // Connect and initialize socket, in, out
   loadCandidatesAndParties();
   
    try {
        out.println("getallcandidates;");
        String response = in.readLine();

        comboPartyCandidate.removeAllItems();  // ComboBox for candidate names
        comboPartyName.removeAllItems();       // ComboBox for party names

        HashSet<String> uniqueParties = new HashSet<>(); // To avoid duplicates

        if (response != null && !response.trim().isEmpty()) {
            String[] rows = response.split(";");
            for (String row : rows) {
                String[] data = row.split(",");
                if (data.length >= 4) {
                    comboPartyCandidate.addItem(data[1]); // data[1] = candidate name

                    String partyName = data[3]; // data[3] = party
                    if (!partyName.isEmpty() && uniqueParties.add(partyName)) {
                        comboPartyName.addItem(partyName);
                    }
                }
            }
        }

    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "Error loading candidates and parties: " + ex.getMessage());
    }


    jLabel6 = new javax.swing.JLabel();
    jLabel6.setText("Candidate");
    jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            jLabel6MouseClicked(evt);
        }
    });
          jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        jLabel6MouseClicked(evt);
    }
});
     set();
        setImage();
        setLabel();
      
    }
  private void loadCandidatesAndParties() {
    try {
        out.println("getallcandidates;");
        String response = in.readLine();

        comboPartyCandidate.removeAllItems();
        comboPartyName.removeAllItems();
        candidateToParty.clear();

        if (response != null && !response.trim().isEmpty()) {
            String[] rows = response.split(";");

            for (String row : rows) {
                String[] data = row.split(",");

                if (data.length >= 4) {
                    String candidateName = data[1];
                    String partyName = data[3];

                    // Add to combo and map
                    comboPartyCandidate.addItem(candidateName);
                    candidateToParty.put(candidateName, partyName);
                }
            }
        }

    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "Error loading candidates and parties: " + ex.getMessage());
    }

    // Add listener after data is loaded
    comboPartyCandidate.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            String selectedCandidate = (String) comboPartyCandidate.getSelectedItem();
            if (selectedCandidate != null && candidateToParty.containsKey(selectedCandidate)) {
                String party = candidateToParty.get(selectedCandidate);

                comboPartyName.removeAllItems();      // Clear existing
                comboPartyName.addItem(party);        // Show only this party
            }
        }
    });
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
private JFormattedTextField cnicField;

     
    public void setImage() {
     ImageIcon icon = new ImageIcon("C:\\Users\\User\\Downloads\\projct\\elec.png");
      Image image =icon.getImage();
     ImageIcon scale= new ImageIcon (image.getScaledInstance(580, 390,Image.SCALE_SMOOTH));
     sic.setIcon(scale);
     ss.setIcon(scale);
     ss1.setIcon(scale);
     ss2.setIcon(scale);
     ss3.setIcon(scale);
     adminDisplayArea.setBackground(new Color(129,163,111)); // Fill with color
adminDisplayArea.setOpaque(true);
     
    }
     private void setLabel() {
    

     }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        voterpanel = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        CandidateName = new javax.swing.JTextField();
        CandidateCNIC = new javax.swing.JFormattedTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        CandidateID = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        CandidateParty = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        CandidatePhone = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        candidateTable = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        ss3 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        txtPartySymbol = new javax.swing.JTextField();
        comboPartyName = new javax.swing.JComboBox<>();
        comboPartyCandidate = new javax.swing.JComboBox<>();
        jLabel16 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        partyTable = new javax.swing.JTable();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();
        jLabel21 = new javax.swing.JLabel();
        ss1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        btnPartyWiseResult = new javax.swing.JButton();
        btnCandidateWiseResult1 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        ss = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        VoterCnic = new javax.swing.JFormattedTextField();
        jLabel20 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        VoterCity = new javax.swing.JTextField();
        Votername = new javax.swing.JTextField();
        addVoter = new javax.swing.JButton();
        updateVoter = new javax.swing.JButton();
        jButton23 = new javax.swing.JButton();
        jButton24 = new javax.swing.JButton();
        jScrollPane6 = new javax.swing.JScrollPane();
        voterTable = new javax.swing.JTable();
        jLabel24 = new javax.swing.JLabel();
        ss2 = new javax.swing.JLabel();
        sic = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        adminDisplayArea = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        voterpanel.setBackground(new java.awt.Color(0, 0, 0));
        voterpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(102, 102, 102,80));
        jPanel1.setBorder(new javax.swing.border.MatteBorder(null));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("CNIC:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, 70, 30));

        CandidateName.setBackground(new java.awt.Color(128, 162, 110));
        jPanel1.add(CandidateName, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 240, 140, 30));

        CandidateCNIC.setBackground(new java.awt.Color(128, 162, 110));
        try {
            CandidateCNIC.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("#####-#######-# ")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        jPanel1.add(CandidateCNIC, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 190, 140, 30));

        jLabel7.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Name:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, 70, 30));

        jLabel10.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Constituency:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 190, 130, 30));

        CandidateID.setBackground(new java.awt.Color(128, 162, 110));
        jPanel1.add(CandidateID, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 190, 140, 30));

        jLabel11.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Party:");
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 240, 70, 30));

        CandidateParty.setBackground(new java.awt.Color(128, 162, 110));
        jPanel1.add(CandidateParty, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 240, 140, 30));

        jLabel12.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Ph#:");
        jPanel1.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 290, 70, 30));

        CandidatePhone.setBackground(new java.awt.Color(128, 162, 110));
        CandidatePhone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CandidatePhoneActionPerformed(evt);
            }
        });
        jPanel1.add(CandidatePhone, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 290, 140, 30));

        candidateTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CNIC", "Name", "Constituency", "Party", "Phone"
            }
        ));
        candidateTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                candidateTableMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(candidateTable);

        jPanel1.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 400, 580, 100));

        jButton3.setBackground(new java.awt.Color(0, 102, 51));
        jButton3.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Show");
        jButton3.setPreferredSize(new java.awt.Dimension(75, 31));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 350, 120, 30));

        jButton4.setBackground(new java.awt.Color(0, 102, 51));
        jButton4.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("ADD");
        jButton4.setPreferredSize(new java.awt.Dimension(75, 31));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, 120, 30));

        jButton5.setBackground(new java.awt.Color(0, 102, 51));
        jButton5.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Update");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 350, 120, 30));

        jButton9.setBackground(new java.awt.Color(0, 102, 51));
        jButton9.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton9.setForeground(new java.awt.Color(255, 255, 255));
        jButton9.setText("Delete");
        jButton9.setPreferredSize(new java.awt.Dimension(75, 31));
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 350, 120, 30));

        jLabel19.setFont(new java.awt.Font("sansserif", 1, 24)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Candidate Management");
        jPanel1.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 120, 280, 40));

        ss3.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\elec.png")); // NOI18N
        jPanel1.add(ss3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 106, 580, 400));

        jTabbedPane1.addTab("tab1", jPanel1);

        jPanel2.setBackground(new java.awt.Color(102, 102, 102,80));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel13.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Name:");
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 70, 30));

        jLabel14.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Symbol:");
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, 70, 30));

        txtPartySymbol.setBackground(new java.awt.Color(128, 162, 110));
        txtPartySymbol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPartySymbolActionPerformed(evt);
            }
        });
        jPanel2.add(txtPartySymbol, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 240, 140, 30));

        comboPartyName.setBackground(new java.awt.Color(128, 162, 110));
        comboPartyName.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel2.add(comboPartyName, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 196, 140, 30));

        comboPartyCandidate.setBackground(new java.awt.Color(128, 162, 110));
        comboPartyCandidate.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboPartyCandidate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboPartyCandidateActionPerformed(evt);
            }
        });
        jPanel2.add(comboPartyCandidate, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 200, 130, 30));

        jLabel16.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("Candidate:");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 200, 90, 30));

        partyTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name", "Symbol", "Candidate"
            }
        ));
        partyTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                partyTableMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(partyTable);

        jPanel2.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 370, 580, 130));

        jButton10.setBackground(new java.awt.Color(0, 102, 51));
        jButton10.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton10.setForeground(new java.awt.Color(255, 255, 255));
        jButton10.setText("Show");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 310, 120, 30));

        jButton11.setBackground(new java.awt.Color(0, 102, 51));
        jButton11.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton11.setForeground(new java.awt.Color(255, 255, 255));
        jButton11.setText("ADD");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, 120, 30));

        jButton12.setBackground(new java.awt.Color(0, 102, 51));
        jButton12.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton12.setForeground(new java.awt.Color(255, 255, 255));
        jButton12.setText("Update");
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton12, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 310, 120, 30));

        jButton14.setBackground(new java.awt.Color(0, 102, 51));
        jButton14.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton14.setForeground(new java.awt.Color(255, 255, 255));
        jButton14.setText("Delete");
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton14, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 310, 120, 30));

        jLabel21.setFont(new java.awt.Font("sansserif", 1, 24)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("Party Management");
        jPanel2.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 130, 280, 40));

        ss1.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\elec.png")); // NOI18N
        jPanel2.add(ss1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 106, 580, 400));

        jTabbedPane1.addTab("tab2", jPanel2);

        jPanel4.setBackground(new java.awt.Color(102, 102, 102,80));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnPartyWiseResult.setBackground(new java.awt.Color(0, 102, 51));
        btnPartyWiseResult.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        btnPartyWiseResult.setForeground(new java.awt.Color(255, 255, 255));
        btnPartyWiseResult.setText("PARTYWISE RESULT");
        btnPartyWiseResult.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPartyWiseResultActionPerformed(evt);
            }
        });
        jPanel4.add(btnPartyWiseResult, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 150, 220, 50));

        btnCandidateWiseResult1.setBackground(new java.awt.Color(0, 102, 51));
        btnCandidateWiseResult1.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        btnCandidateWiseResult1.setForeground(new java.awt.Color(255, 255, 255));
        btnCandidateWiseResult1.setText("CANDIDATE WISE RESULT");
        btnCandidateWiseResult1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCandidateWiseResult1ActionPerformed(evt);
            }
        });
        jPanel4.add(btnCandidateWiseResult1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 150, 220, 50));

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Party", "NA Votes", "PP Votes", "Total Votes", "Status"
            }
        ));
        jScrollPane2.setViewportView(table);

        jPanel4.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, 580, 140));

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
        jScrollPane1.setViewportView(jTable1);

        jPanel4.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 200, 580, 160));

        ss.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\elec.png")); // NOI18N
        jPanel4.add(ss, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 106, 580, 400));

        jTabbedPane1.addTab("tab3", jPanel4);

        jPanel3.setMaximumSize(new java.awt.Dimension(70, 31));
        jPanel3.setMinimumSize(new java.awt.Dimension(70, 31));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        VoterCnic.setBackground(new java.awt.Color(128, 162, 110));
        try {
            VoterCnic.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("#####-#######-# ")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        jPanel3.add(VoterCnic, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 180, 140, 30));

        jLabel20.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("Name:");
        jPanel3.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, 70, 30));

        jLabel23.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("City:");
        jPanel3.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 240, 70, 30));

        jLabel25.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setText("Cnic:");
        jPanel3.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 180, 70, 30));

        VoterCity.setBackground(new java.awt.Color(128, 162, 110));
        jPanel3.add(VoterCity, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 240, 120, 30));

        Votername.setBackground(new java.awt.Color(128, 162, 110));
        jPanel3.add(Votername, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, 120, 30));

        addVoter.setBackground(new java.awt.Color(0, 102, 51));
        addVoter.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        addVoter.setForeground(new java.awt.Color(255, 255, 255));
        addVoter.setText("ADD");
        addVoter.setMaximumSize(new java.awt.Dimension(70, 31));
        addVoter.setMinimumSize(new java.awt.Dimension(70, 31));
        addVoter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addVoterActionPerformed(evt);
            }
        });
        jPanel3.add(addVoter, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 330, 120, 30));

        updateVoter.setBackground(new java.awt.Color(0, 102, 51));
        updateVoter.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        updateVoter.setForeground(new java.awt.Color(255, 255, 255));
        updateVoter.setText("Update");
        updateVoter.setMaximumSize(new java.awt.Dimension(70, 31));
        updateVoter.setMinimumSize(new java.awt.Dimension(70, 31));
        updateVoter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateVoterActionPerformed(evt);
            }
        });
        jPanel3.add(updateVoter, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 330, 120, 30));

        jButton23.setBackground(new java.awt.Color(0, 102, 51));
        jButton23.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton23.setForeground(new java.awt.Color(255, 255, 255));
        jButton23.setText("Delete");
        jButton23.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton23ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton23, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 330, 120, 30));

        jButton24.setBackground(new java.awt.Color(0, 102, 51));
        jButton24.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton24.setForeground(new java.awt.Color(255, 255, 255));
        jButton24.setText("Show");
        jButton24.setMaximumSize(new java.awt.Dimension(70, 31));
        jButton24.setMinimumSize(new java.awt.Dimension(70, 31));
        jButton24.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton24ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton24, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 330, 120, 30));

        voterTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Cnic", "Name", "City"
            }
        ));
        voterTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                voterTableMouseClicked(evt);
            }
        });
        jScrollPane6.setViewportView(voterTable);

        jPanel3.add(jScrollPane6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 380, 580, 120));

        jLabel24.setFont(new java.awt.Font("sansserif", 1, 24)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Voter Management");
        jPanel3.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 120, 240, 40));

        ss2.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\elec.png")); // NOI18N
        jPanel3.add(ss2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 106, 580, 400));

        jTabbedPane1.addTab("tab4", jPanel3);

        voterpanel.add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -140, 580, 530));

        sic.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\elec.png")); // NOI18N
        sic.setToolTipText("");
        sic.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 255, 255)));
        voterpanel.add(sic, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 2, 580, 390));

        getContentPane().add(voterpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 110, 580, 390));

        jLabel6.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\verify (2).png")); // NOI18N
        jLabel6.setText("Voter");
        jLabel6.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, 190, 40));

        jLabel8.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\people.png")); // NOI18N
        jLabel8.setText("Party");
        jLabel8.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 340, 190, 40));

        jLabel9.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\team.png")); // NOI18N
        jLabel9.setText("Result");
        jLabel9.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        jLabel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel9MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 430, 190, 40));

        jLabel26.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setIcon(new javax.swing.ImageIcon("C:\\Users\\User\\Downloads\\projct\\verify (2).png")); // NOI18N
        jLabel26.setText("Candidate");
        jLabel26.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        jLabel26.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel26MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, 190, 40));

        adminDisplayArea.setBackground(new java.awt.Color(166, 94, 98));
        adminDisplayArea.setForeground(new java.awt.Color(166, 94, 98));
        getContentPane().add(adminDisplayArea, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 840, 550));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        jTabbedPane1.setSelectedIndex(3); // Switch to the first tab (Tab 1)

    }//GEN-LAST:event_jLabel6MouseClicked

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
jTabbedPane1.setSelectedIndex(1);     }//GEN-LAST:event_jLabel8MouseClicked

    private void jLabel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel9MouseClicked
        jTabbedPane1.setSelectedIndex(2); 
    }//GEN-LAST:event_jLabel9MouseClicked

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
     String name = comboPartyName.getSelectedItem().toString().trim();

if (!name.isEmpty()) {
    int confirm = JOptionPane.showConfirmDialog(this,
        "Are you sure you want to delete the party named: " + name + "?",
        "Confirm Deletion", JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        try {
            out.println("deleteparty;" + name);
            String response = in.readLine();
            JOptionPane.showMessageDialog(this, response);

            if (response.contains("Successfully")) {
                // ✅ Remove the row from the JTable
                DefaultTableModel model = (DefaultTableModel) partyTable.getModel();
                for (int i = 0; i < model.getRowCount(); i++) {
                    if (model.getValueAt(i, 0).toString().equals(name)) {
                        model.removeRow(i);
                        break;
                    }
                }

                clearPartyFields(); // Clear fields after deletion
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
} else {
    JOptionPane.showMessageDialog(this, "Party name is required for deletion.",
        "Validation Error", JOptionPane.WARNING_MESSAGE);
}


    }//GEN-LAST:event_jButton14ActionPerformed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
      String name = comboPartyName.getSelectedItem().toString().trim();
String symbol = txtPartySymbol.getText().trim();
String candidate = comboPartyCandidate.getSelectedItem().toString().trim();


if (!name.isEmpty() && !symbol.isEmpty() && !candidate.isEmpty()) {
    try {
        // Send data to server in order: name, symbol, candidate
        out.println("updateparty;" + String.join(",", name, symbol, candidate));
        String response = in.readLine();
        JOptionPane.showMessageDialog(this, response);

        if (response.contains("Successfully")) {
            // ✅ Update the matching row in JTable (by party name)
            DefaultTableModel model = (DefaultTableModel) partyTable.getModel();
            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 0).toString().equals(name)) {
                    model.setValueAt(symbol, i, 1);
                    model.setValueAt(candidate, i, 2);
                    break;
                }
            }
        }

    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
    }
} else {
    JOptionPane.showMessageDialog(this, "Please fill all fields.");
}

        
    }//GEN-LAST:event_jButton12ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed


// Get input values from the form
String name = comboPartyName.getSelectedItem().toString().trim();
String symbol = txtPartySymbol.getText().trim();
String candidate = comboPartyCandidate.getSelectedItem() != null
                   ? comboPartyCandidate.getSelectedItem().toString().trim()
                   : "";

if (!name.isEmpty() && !symbol.isEmpty() && !candidate.isEmpty()) {
    try {
        // Send data to server in correct order
        out.println("insertparty;" + String.join(",", name, symbol, candidate));
        String response = in.readLine();
        JOptionPane.showMessageDialog(this, response);

        if (response != null && response.toLowerCase().contains("success")) {
            // Add new row to the JTable
            DefaultTableModel model = (DefaultTableModel) partyTable.getModel();
            model.insertRow(0, new Object[]{name, symbol, candidate});

            // Clear input fields after adding
            clearPartyFields();
        }

    } catch (IOException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error communicating with server: " + ex.getMessage());
    }
} else {
    JOptionPane.showMessageDialog(this, "Please fill in all fields.");
}

      
    }//GEN-LAST:event_jButton11ActionPerformed
private void clearPartyFields() {
  
   
    comboPartyName.setSelectedIndex(-1);
    txtPartySymbol.setText("");
    comboPartyCandidate.setSelectedIndex(-1);
}



    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
     try {
    out.println("getallparties;");
    String response = in.readLine();

    if (response == null || response.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "No party data found.");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) partyTable.getModel();
    model.setRowCount(0); // Clear existing rows

    String[] rows = response.split(";");
    for (String row : rows) {
        String[] data = row.split(",");
        if (data.length == 3) {
            model.addRow(new Object[]{data[0], data[1], data[2]}); // Name, Symbol, Candidate
        }
    }
} catch (IOException ex) {
    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
}

    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
int selectedRow = candidateTable.getSelectedRow();

if (selectedRow == -1) {
    JOptionPane.showMessageDialog(this, "Please select a candidate to delete.");
    return;
}

String cnic = candidateTable.getValueAt(selectedRow, 0).toString(); // Assuming CNIC is in column 0

int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this candidate?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
if (confirm != JOptionPane.YES_OPTION) {
    return;
}

Connection con = null;
PreparedStatement pst = null;

try {
    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/voter_db", "root", "faiqa");
    String deleteQuery = "DELETE FROM candidate WHERE cnic = ?";
    pst = con.prepareStatement(deleteQuery);
    pst.setString(1, cnic);

    int affectedRows = pst.executeUpdate();

    if (affectedRows > 0) {
        // ✅ Remove from JTable model
        DefaultTableModel model = (DefaultTableModel) candidateTable.getModel();
        model.removeRow(selectedRow);

        JOptionPane.showMessageDialog(this, "Candidate deleted successfully.");
         clearCandidateFields();
        
    } else {
        JOptionPane.showMessageDialog(this, "Candidate not found or already deleted.");
    }

} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Error deleting candidate: " + e.getMessage());
} finally {
    try { if (pst != null) pst.close(); } catch (Exception ex) {}
    try { if (con != null) con.close(); } catch (Exception ex) {}
}

    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
 String name = CandidateName.getText().trim();
String constituency = CandidateID.getText().trim(); // ID is Constituency
String cnic = CandidateCNIC.getText().trim();
String party = CandidateParty.getText().trim();
String phone = CandidatePhone.getText().trim();

if (validateInput(name, constituency, cnic, party, phone)) {
    try {
        // ✅ Correct order: cnic, name, constituency, party, phone
        String data = String.join(",", cnic, name, constituency, party, phone);
        out.println("UpdateCandidate;" + data);

        String response = in.readLine();
        JOptionPane.showMessageDialog(this, "Update Candidate Response: " + response);

        if (response.contains("Successfully")) {
            int selectedRow = candidateTable.getSelectedRow();
            if (selectedRow != -1) {
                DefaultTableModel model = (DefaultTableModel) candidateTable.getModel();
                model.setValueAt(cnic, selectedRow, 0);
                model.setValueAt(name, selectedRow, 1);
                model.setValueAt(constituency, selectedRow, 2);
                model.setValueAt(party, selectedRow, 3);
                model.setValueAt(phone, selectedRow, 4);
            }
            clearCandidateFields();
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error communicating with server: " + e.getMessage());
    }
}

    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
String name = CandidateName.getText().trim();
String constituency = CandidateID.getText().trim();
String cnic = CandidateCNIC.getText().trim();
String party = CandidateParty.getText().trim();
String phone = CandidatePhone.getText().trim();

if (validateInput(name, constituency, cnic, party, phone)) {
    Connection con = null;
    PreparedStatement checkStmt = null;
    ResultSet rs = null;

    try {
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/voter_db", "root", "faiqa");

        // ✅ Normalize both constituency and party for case-insensitive comparison
        String checkQuery = "SELECT * FROM candidate WHERE LOWER(TRIM(constituency)) = ? AND LOWER(TRIM(party)) = ?";
        checkStmt = con.prepareStatement(checkQuery);
        checkStmt.setString(1, constituency.trim().toLowerCase());
        checkStmt.setString(2, party.trim().toLowerCase());

        rs = checkStmt.executeQuery();

        if (rs.next()) {
            JOptionPane.showMessageDialog(null, "A candidate from this party is already added in this constituency.");
            return;
        }

        // ✅ Send to server if validation passed
        String data = String.join(",", cnic, name, constituency, party, phone);
        out.println("InsertCandidate;" + data);

        String response = in.readLine();
        JOptionPane.showMessageDialog(this, "Add Candidate Response: " + response);

        if (response.contains("Successfully")) {
            DefaultTableModel model = (DefaultTableModel) candidateTable.getModel();
            model.addRow(new Object[]{cnic, name, constituency, party, phone});
            clearCandidateFields();
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
    } finally {
        try { if (rs != null) rs.close(); } catch (Exception ex) {}
        try { if (checkStmt != null) checkStmt.close(); } catch (Exception ex) {}
        try { if (con != null) con.close(); } catch (Exception ex) {}
    }
}

          
    }//GEN-LAST:event_jButton4ActionPerformed
private boolean validateInput(String... fields) {
    for (String field : fields) {
        if (field == null || field.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled out.");
            return false;
        }
    }
    return true;
}

private void clearCandidateFields() {
    CandidateName.setText("");
    CandidateID.setText("");
    CandidateCNIC.setText("");
    CandidateParty.setText("");
    CandidatePhone.setText("");
}

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
try {
    out.println("getallcandidates;"); // Send command to server
    String response = in.readLine();  // Read server response

    if (response == null || response.isEmpty()) {
        JOptionPane.showMessageDialog(this, "No candidates found.");
        return;
    }

    // Each candidate record is separated by semicolon
    String[] candidates = response.split(";");
    DefaultTableModel model = (DefaultTableModel) candidateTable.getModel();
    model.setRowCount(0);  // Clear existing rows in the table

    for (String candidate : candidates) {
        // Fields: cnic, name, constituency, party, phone
        String[] fields = candidate.split(",");
        if (fields.length == 5) {
            model.addRow(new Object[] {
                fields[0], // CNIC
                fields[1], // Name
                fields[2], // Constituency
                fields[3], // Party
                fields[4]  // Phone
            });
        }
    }

} catch (IOException e) {
    JOptionPane.showMessageDialog(this, "Error communicating with server: " + e.getMessage());
}



    }//GEN-LAST:event_jButton3ActionPerformed

    private void CandidatePhoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CandidatePhoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CandidatePhoneActionPerformed

    private void jLabel26MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel26MouseClicked
    jTabbedPane1.setSelectedIndex(0); // Switch to the first tab (Tab 1)        
    }//GEN-LAST:event_jLabel26MouseClicked

    private void addVoterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addVoterActionPerformed
String cnic = VoterCnic.getText().trim();
String name = Votername.getText().trim();
String city = VoterCity.getText().trim();

// Check if CNIC format and range is valid
if (!cnic.matches("\\d{5}-\\d{7}-\\d")) {
    JOptionPane.showMessageDialog(this, "Invalid CNIC format! Use XXXXX-XXXXXXX-X");
    return;
}

String[] cnicParts = cnic.split("-");
try {
    int code = Integer.parseInt(cnicParts[0]);
    if (code < 35200 || code > 36200) {
        JOptionPane.showMessageDialog(this, "Only voters with CNICs between 35200 and 36200 are allowed.");
        return;
    }
} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "Invalid CNIC start part. It must be numeric.");
    return;
}

// ✅ Only if valid, proceed
if (validateInput(cnic, name, city)) {
    try {
        String data = String.join(",", cnic, name, city);
        out.println("insertvoter;" + data);

        String response = in.readLine();
        JOptionPane.showMessageDialog(this, "Add Voter response: " + response);

        if (response.contains("Successfully")) {
            DefaultTableModel model = (DefaultTableModel) voterTable.getModel();
            model.insertRow(0, new Object[]{cnic, name, city});
            clearFields();
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error communicating with server: " + e.getMessage());
    }
}


    }//GEN-LAST:event_addVoterActionPerformed
private boolean validateInput(String cnic, String name) 
{
 List<String> errors = new ArrayList<>();
 if (cnic.isEmpty()) errors.add("CNIC is required");
 if (name.isEmpty()) errors.add("Name is required");
 if (!errors.isEmpty()) {
 JOptionPane.showMessageDialog(this, String.join("\n", errors), 
 "Validation Error", JOptionPane.WARNING_MESSAGE);
 return false;
 }
 return true;
 }
 private void clearFields() {
 VoterCity.setText("");
 Votername.setText("");
 VoterCnic.setText("");
 }
    private void updateVoterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateVoterActionPerformed
String cnic = VoterCnic.getText().trim(); // Correct CNIC input field
String name = Votername.getText().trim();
String city = VoterCity.getText().trim(); // New city field

if (validateInput(cnic, name, city)) {
    try {
        String data = String.join(",", cnic, name, city);
        out.println("updatevoter;" + data);  // Send cnic, name, city
        String response = in.readLine();

        JOptionPane.showMessageDialog(this, "Update Voter Response: " + response);

        if (response.contains("Successfully")) {
            // ✅ Update in JTable
            DefaultTableModel model = (DefaultTableModel) voterTable.getModel();
            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 0).toString().equals(cnic)) {
                    model.setValueAt(name, i, 1);  // Update name
                    model.setValueAt(city, i, 2);  // Update city
                    break;
                }
            }
            clearFields(); // Reset input fields
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error communicating with server: " + e.getMessage());
    }
}


 
    }//GEN-LAST:event_updateVoterActionPerformed
private boolean validateInput(String cnic, String name, String city) {
    String cnicPattern = "^\\d{5}-\\d{7}-\\d{1}$";

    if (!cnic.matches(cnicPattern)) {
        JOptionPane.showMessageDialog(this, "Invalid CNIC format! Use XXXXX-XXXXXXX-X");
        return false;
    }

    if (name.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Name cannot be empty!");
        return false;
    }

    if (city.isEmpty()) {
        JOptionPane.showMessageDialog(this, "City cannot be empty!");
        return false;
    }

    return true;
}

    private void jButton23ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton23ActionPerformed
        
String cnic = VoterCnic.getText().trim();  

if (cnic.isEmpty()) {
    JOptionPane.showMessageDialog(this, "CNIC is required for deletion", 
        "Validation Error", JOptionPane.WARNING_MESSAGE);
    return;
}

int confirm = JOptionPane.showConfirmDialog(this,
        "Are you sure you want to delete voter with CNIC: " + cnic + "?",
        "Confirm Deletion", JOptionPane.YES_NO_OPTION);

if (confirm == JOptionPane.YES_OPTION) {
    try {
        out.println("deletevoter;" + cnic);
        String response = in.readLine();
        JOptionPane.showMessageDialog(this, "Delete Voter Response: " + response);

        if (response.contains("Successfully")) {
            clearFields();

            // ✅ Remove from JTable
            DefaultTableModel model = (DefaultTableModel) voterTable.getModel();
            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 0).toString().equals(cnic)) {
                    model.removeRow(i);
                    break;
                }
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error communicating with server: " + e.getMessage());
    }
}


 
    }//GEN-LAST:event_jButton23ActionPerformed

    private void jButton24ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton24ActionPerformed
try {
    out.println("getallvoters;");
    String response = in.readLine();

    if (response == null || response.trim().isEmpty() || response.startsWith("Error")) {
        JOptionPane.showMessageDialog(this, response != null ? response : "No data received from server.");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) voterTable.getModel();
    model.setRowCount(0); // Clear previous data

    String[] voters = response.split(";");
    for (String voter : voters) {
        String[] fields = voter.split(",");
        if (fields.length == 3) {  // CNIC, Name, City
            model.addRow(new Object[]{fields[0], fields[1], fields[2]});
        }
    }

} catch (IOException e) {
    JOptionPane.showMessageDialog(this, "Error communicating with server: " + e.getMessage());
}



    }//GEN-LAST:event_jButton24ActionPerformed

    private void voterTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_voterTableMouseClicked
int selectedRow = voterTable.getSelectedRow();
if (selectedRow != -1) {
    String cnic = voterTable.getValueAt(selectedRow, 0).toString();
    String name = voterTable.getValueAt(selectedRow, 1).toString();
    String city = voterTable.getValueAt(selectedRow, 2).toString();

    VoterCnic.setText(cnic);
    Votername.setText(name);
    VoterCity.setText(city);
}

    }//GEN-LAST:event_voterTableMouseClicked

    private void candidateTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_candidateTableMouseClicked
        candidateTable.addMouseListener(new MouseAdapter() {
    public void mouseClicked(MouseEvent e) {
        int row = candidateTable.getSelectedRow();
        if (row != -1) {
           CandidateCNIC.setText(candidateTable.getValueAt(row, 0).toString());         // CNIC
CandidateName.setText(candidateTable.getValueAt(row, 1).toString());         // Name
CandidateID.setText(candidateTable.getValueAt(row, 2).toString());           // Constituency
CandidateParty.setText(candidateTable.getValueAt(row, 3).toString());        // Party
CandidatePhone.setText(candidateTable.getValueAt(row, 4).toString());        // Phone

        }
    }
});

    }//GEN-LAST:event_candidateTableMouseClicked

    private void partyTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_partyTableMouseClicked
        partyTable.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        int selectedRow = partyTable.getSelectedRow();
        if (selectedRow >= 0) {
            DefaultTableModel model = (DefaultTableModel) partyTable.getModel();
            comboPartyName.setSelectedItem(model.getValueAt(selectedRow, 3).toString());     // name
            txtPartySymbol.setText(model.getValueAt(selectedRow, 1).toString());   // symbol
comboPartyCandidate.setSelectedItem(model.getValueAt(selectedRow, 3).toString());
        }
    }
});


    }//GEN-LAST:event_partyTableMouseClicked

    private void comboPartyCandidateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboPartyCandidateActionPerformed
     
    }//GEN-LAST:event_comboPartyCandidateActionPerformed

    private void txtPartySymbolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPartySymbolActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPartySymbolActionPerformed

    private void btnPartyWiseResultActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPartyWiseResultActionPerformed
 btnPartyWiseResult.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            // server کو message بھیجو
            out.println("getpartywiseresult");
            out.flush();

            // response read کرو
            String response = in.readLine();

            if (response.startsWith("Error:")) {
                JOptionPane.showMessageDialog(null, response);
            } else {
                // response: party,na_votes,pp_votes,total_votes,status|...
                String[] rows = response.split("\\|");

                DefaultTableModel model = (DefaultTableModel) table.getModel();
                model.setRowCount(0); // clear previous rows

                for (String row : rows) {
                    String[] cols = row.split(",");
                    model.addRow(cols);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }
});




    }//GEN-LAST:event_btnPartyWiseResultActionPerformed

    private void btnCandidateWiseResult1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCandidateWiseResult1ActionPerformed
         btnCandidateWiseResult1.addActionListener(e -> {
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


    }//GEN-LAST:event_btnCandidateWiseResult1ActionPerformed
private Timer countdownTimer;
private int timeRemaining = 10 * 60; // 10 minutes
private void fillTableWithResults(String response, DefaultTableModel model) {
    model.setRowCount(0); // Clear previous
    if (response != null && !response.trim().isEmpty()) {
        String[] rows = response.split(";");
        for (String row : rows) {
            String[] data = row.split(",");
            if (data.length == 6) {
                model.addRow(data);
            }
        }
    }
}

    private String sendCommandToServer(String command) {
    String response = "";
    try (
        Socket socket = new Socket("192.168.100.80 ", 4444);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
    ) {
        out.println(command);       
        response = in.readLine();  
    } catch (IOException e) {
        e.printStackTrace();
    }
    return response;
}




    private void updateFileAfterEdit(int rowIndex, String[] updatedData) {
    try {
        // Read the entire file into a list
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("candidates.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        }

        // Update the specific line in the file (based on the row index in JTable)
        lines.set(rowIndex, String.join(",", updatedData)); // Replace the line at rowIndex with updated data

        // Rewrite the file with updated content
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("candidates.txt"))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        }

    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error updating candidates file.");
    }


    } private void updateFileAfterEdit1(int rowIndex, String[] updatedData) {
    try {
        // Read the entire file into a list
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("party.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        }

        // Update the specific line in the file (based on the row index in JTable)
        lines.set(rowIndex, String.join(",", updatedData)); // Replace the line at rowIndex with updated data

        // Rewrite the file with updated content
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("party.txt"))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        }

    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error updating party file.");
    }


    } private void updateFileAfterEdit2(int rowIndex, String[] updatedData) {
    try {
        // Read the entire file into a list
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("result.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        }

        // Update the specific line in the file (based on the row index in JTable)
        lines.set(rowIndex, String.join(",", updatedData)); // Replace the line at rowIndex with updated data

        // Rewrite the file with updated content
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("result.txt"))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        }

    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error updating result file.");
    }


    } 

private void updateFileAfterDelete(String nameToDelete) {
    try {
        // Read the entire file into a list
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("candidates.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        }

        // Remove the line with the user to be deleted (based on Name)
        lines.removeIf(line -> line.split(",")[0].equals(nameToDelete));

        // Rewrite the file with the updated list (without the deleted user)
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("candidates.txt"))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        }

    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error updating candidates file.");
    }


    }
private void updateFileAfterDelete1(String nameToDelete) {
    try {
        // Read the entire file into a list
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("party.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        }

        // Remove the line with the user to be deleted (based on Name)
        lines.removeIf(line -> line.split(",")[0].equals(nameToDelete));

        // Rewrite the file with the updated list (without the deleted user)
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("party.txt"))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        }

    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error updating party file.");
    }


    }


private void updateFileAfterDelete2(String nameToDelete) {
    try {
        // Read the entire file into a list
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("result.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        }

        // Remove the line with the user to be deleted (based on Name)
        lines.removeIf(line -> line.split(",")[0].equals(nameToDelete));

        // Rewrite the file with the updated list (without the deleted user)
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("result.txt"))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        }

    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error updating result file.");
    }


    } 
    private void set() {
    

}
    public static void main(String args[]) {
        
   
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Dashboards1().setVisible(true); 
            }
        });
       
 }
 @Override
 protected void finalize() throws Throwable {
 try {
 if (out != null) out.close();
 if (in != null) in.close();
 if (socket != null) socket.close();
 } finally {
 super.finalize();
 }
 
    }
public Connection ConnectToServer() {
    Connection con = null;
    try {
        Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL JDBC Driver
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/voter_db", "root", "faiqa");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Database connection error: " + e.getMessage());
    }
    return con;
}
private void loadAllResults() {
    try {
        // Send command to server
        out.println("getallresults");
        out.flush();

        // Read reply from server
        String response = in.readLine();
        if (response != null && !response.isEmpty()) {
            // Parse rows
            String[] rows = response.split(";");
            // Create table data
            Object[][] tableData = new Object[rows.length][6];
            for (int i = 0; i < rows.length; i++) {
                String[] cols = rows[i].split(",");
                tableData[i] = cols;
            }
            // Update JTable
            table.setModel(new javax.swing.table.DefaultTableModel(
                tableData,
                new String[] {"Candidate CNIC", "Total Votes", "Status", "Year", "NA", "PP"}
            ));
        } else {
            JOptionPane.showMessageDialog(this, "No result data received from server.");
        }
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error loading results: " + ex.getMessage());
    }
}

public void loadResults() {
    try {
        // Send command to server
        out.println("getresult");

        // Get response from server
        String data = in.readLine();  
        // e.g. data: "1234567890123,50,winner,2025;9876543210987,40,loser,2025"

        // Split data into rows
        String[] rows = data.split(";");

        // Get table model and clear old data
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);  // clear table

        // Add new rows
        for (String row : rows) {
            String[] cols = row.split(",");
            model.addRow(cols);
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Failed to load results: " + e.getMessage());
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JFormattedTextField CandidateCNIC;
    private javax.swing.JTextField CandidateID;
    private javax.swing.JTextField CandidateName;
    private javax.swing.JTextField CandidateParty;
    private javax.swing.JTextField CandidatePhone;
    private javax.swing.JTextField VoterCity;
    private javax.swing.JFormattedTextField VoterCnic;
    private javax.swing.JTextField Votername;
    private javax.swing.JButton addVoter;
    private javax.swing.JLabel adminDisplayArea;
    private javax.swing.JButton btnCandidateWiseResult1;
    private javax.swing.JButton btnPartyWiseResult;
    private javax.swing.JTable candidateTable;
    private javax.swing.JComboBox<String> comboPartyCandidate;
    private javax.swing.JComboBox<String> comboPartyName;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton23;
    private javax.swing.JButton jButton24;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable partyTable;
    private javax.swing.JLabel sic;
    private javax.swing.JLabel ss;
    private javax.swing.JLabel ss1;
    private javax.swing.JLabel ss2;
    private javax.swing.JLabel ss3;
    private javax.swing.JTable table;
    private javax.swing.JTextField txtPartySymbol;
    private javax.swing.JButton updateVoter;
    private javax.swing.JTable voterTable;
    private javax.swing.JPanel voterpanel;
    // End of variables declaration//GEN-END:variables

}