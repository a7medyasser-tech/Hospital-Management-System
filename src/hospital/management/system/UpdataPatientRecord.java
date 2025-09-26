
package hospital.management.system;
import javax.swing.JOptionPane;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class UpdataPatientRecord extends javax.swing.JFrame {
    String url = "jdbc:sqlserver://DESKTOP-02PJEMP;Database=HospitalManagementSyastem;encrypt=true;trustServerCertificate=true;";
    String username = "sa";
    String password = "a7med2003";
   
   
    public UpdataPatientRecord() {
        initComponents();
        try{
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");  
            }
        catch(ClassNotFoundException ex){
            JOptionPane.showMessageDialog(this,"Cannot Load JDBC Driver !!!");
            }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        id_text = new javax.swing.JTextField();
        name_text = new javax.swing.JTextField();
        number_text = new javax.swing.JTextField();
        age_text = new javax.swing.JTextField();
        bloodgroup_text = new javax.swing.JTextField();
        address_text = new javax.swing.JTextField();
        anymajor_text = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        gender_text = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(280, 150));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setText("Patient ID");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, 244, -1));

        id_text.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(id_text, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 60, 250, -1));

        name_text.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(name_text, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 100, 250, -1));

        number_text.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(number_text, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 140, 250, -1));

        age_text.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(age_text, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 180, 250, -1));

        bloodgroup_text.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(bloodgroup_text, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 280, 250, -1));

        address_text.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(address_text, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 330, 250, -1));

        anymajor_text.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(anymajor_text, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 380, 250, -1));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Any Major Disease Suffered Earlier");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 380, -1, -1));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Address");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 330, 244, -1));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel6.setText("Blood Group");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, 244, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Gender");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 240, 244, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Age");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 190, 244, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Number");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 140, 244, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("Name");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, 244, -1));

        jButton1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/hospital/management/system/search.png"))); // NOI18N
        jButton1.setText("Search");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 60, -1, -1));

        jButton2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/hospital/management/system/save-icon--1_1.png"))); // NOI18N
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(43, 428, 132, -1));

        jButton3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/hospital/management/system/Close.png"))); // NOI18N
        jButton3.setText("Close");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(632, 428, -1, -1));

        gender_text.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        gender_text.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gender_textActionPerformed(evt);
            }
        });
        getContentPane().add(gender_text, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 230, 250, -1));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/hospital/management/system/add new patient background.jpg"))); // NOI18N
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        setVisible(false);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String id = id_text.getText().trim();
        Connection con   = null;//عشان اعمل كونيكشن مع الداتا بيز
        Statement  stmt  = null;//للطلب من الداتا بيز
        ResultSet result = null;//تخزين الرد من الداتا بيز

        try
        {
            con =DriverManager.getConnection(url ,username,password );
            stmt = con.createStatement();
            String query ="SELECT * FROM patient where "
            + "ID = '"+id+"'";
            result = stmt.executeQuery(query);
            if(result.next())
            {
          name_text.setText(result.getString(2));
          number_text.setText(result.getString(3));
          age_text.setText(result.getString(4));
          gender_text.setText(result.getString(5));
         bloodgroup_text.setText(result.getString(6));
        address_text.setText(result.getString(7));
        anymajor_text.setText(result.getString(8));   
            }
            else{
                JOptionPane.showMessageDialog(null, "Invalid ID");
            }
        }

        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
        finally
        {
            if (con != null){
                try{
                    con.close();
                }
                catch(Exception ex){

                }
            }
            if (stmt != null){
                try{
                    stmt.close();
                }
                catch(Exception ex){

                }
            }
            if (result != null){
                try{
                    result.close();
                }
                catch(Exception ex){

                }
            }
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void gender_textActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gender_textActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_gender_textActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        String id = id_text.getText().trim();
        String name = name_text.getText().trim();
        String number = number_text.getText().trim();
        String age = age_text.getText().trim();
        String gender =(String) gender_text.getText().trim();
        String blood_group = bloodgroup_text.getText().trim();
        String address = address_text.getText().trim();
        String any_major = anymajor_text.getText().trim();
       
        Connection con   = null;//عشان اعمل كونيكشن مع الداتا بيز
        Statement  stmt  = null;//للطلب من الداتا بيز
             try 
            {
                con =DriverManager.getConnection(url, username, password);
                stmt = con.createStatement();
                String query ="update patient set name='"+name+"',contact_NO="+number+",age="+age+",gender='"+gender+"',blood_group='"+blood_group+"',address='"+address+"',any_major='"+any_major+"' where ID="+id+"";
              
                int affectRows = stmt.executeUpdate(query);
                    //فانشكن بتستخدم مع الابديت والاضافة والحذف
                 if(affectRows == 1)
                 {
                        JOptionPane.showMessageDialog(this, "Update Done !");

                 }
                 else
                 {
                         JOptionPane.showMessageDialog(this, "Erorrrr");
   
                 }                
            }
            
            catch(Exception ex)
            {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
            finally
            {
                if (con != null){
                    try{
                        con.close();
                    }
                    catch(Exception ex){
                        
                    }
                }
                 if (stmt != null){
                    try{
                        stmt.close();
                    }
                    catch(Exception ex){
                        
                    }
                }
                  
            }


    }//GEN-LAST:event_jButton2ActionPerformed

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
            java.util.logging.Logger.getLogger(UpdataPatientRecord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(UpdataPatientRecord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(UpdataPatientRecord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(UpdataPatientRecord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new UpdataPatientRecord().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField address_text;
    private javax.swing.JTextField age_text;
    private javax.swing.JTextField anymajor_text;
    private javax.swing.JTextField bloodgroup_text;
    private javax.swing.JTextField gender_text;
    private javax.swing.JTextField id_text;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JTextField name_text;
    private javax.swing.JTextField number_text;
    // End of variables declaration//GEN-END:variables
}
