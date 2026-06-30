
package bookb;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Book {
    
    private JTextField titleF, isbnF, aNameF, fNameF;
    private JComboBox<String> com;
    private JButton b1, b2;
    String URL = "jdbc:ucanaccess://C://Users//Tarhy//Projects.X//bookB//Book.accdb";
   
    public Book() {
        
        JFrame f = new JFrame("Book Management");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(400, 300);
        f.setLayout(new GridLayout(6, 2));

        f.add(new JLabel("Title:"));
        titleF= new JTextField();
        f.add(titleF);

        f.add(new JLabel("Category:"));
        com = new JComboBox<>(new String[]{"Programming", "Fiction", "Science"});
        f.add(com);

        f.add(new JLabel("ISBN:"));
        isbnF = new JTextField();
        f.add(isbnF);

        f.add(new JLabel("Author Name:"));
        aNameF = new JTextField();
        f.add(aNameF);

        f.add(new JLabel("Author's First Name:"));
        fNameF = new JTextField();
        f.add(fNameF);

        b1 = new JButton("Save");
        b2 = new JButton("Erase");

        f.add(b1);
        f.add(b2);

        b1.addActionListener(e -> saveBookToDatabase());

        b2.addActionListener(e -> deleteBookFromDatabase());

        f.setVisible(true);
    }

    private void saveBookToDatabase() {
        String title = titleF.getText();
        String category = (String) com.getSelectedItem();
        String isbn = isbnF.getText();
        String authorName = aNameF.getText();
        String firstName = fNameF.getText();
        String code = generateCode(authorName, firstName, category, isbn);

        try (Connection con = DriverManager.getConnection(URL)) {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            String sql = "INSERT INTO Book (code, authorName, firstName, title, category, isbn) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, code);
            pstmt.setString(2, authorName);
            pstmt.setString(3, firstName);
            pstmt.setString(4, title);
            pstmt.setString(5, category);
            pstmt.setString(6, isbn);
            
            int rowIn = pstmt.executeUpdate();
            
            if (rowIn == 1) {  JOptionPane.showMessageDialog(null, "Book saved successfully!");   } 
            else { JOptionPane.showMessageDialog(null, "Failed to save the book."); }
        } 
        catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage()); } catch (ClassNotFoundException ex) {
            Logger.getLogger(Book.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void deleteBookFromDatabase() {
        try {
            String isbn = isbnF.getText();
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try (Connection con = DriverManager.getConnection(URL)) {
                String sql = "DELETE FROM Book WHERE isbn = ?";
                PreparedStatement pstmt = con.prepareStatement(sql);
                
                pstmt.setString(1, isbn);
                
                int rowsDeleted = pstmt.executeUpdate();
                if (rowsDeleted == 1) {
                    JOptionPane.showMessageDialog(null, "Book deleted successfully!");
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to delete the book. ISBN not found.");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Book.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private String generateCode(String authorName, String firstName, String category, String isbn) {
        if (authorName.length() < 2 || firstName.length() < 2 || category.length() < 2 || isbn.length() < 2) {
            return "Invalid Code";
        }
        return authorName.substring(0, 2).toUpperCase() +
               firstName.substring(0, 2).toUpperCase() +
               category.substring(0, 2).toUpperCase() +
               isbn.substring(isbn.length() - 2);
    }

    public static void main(String[] args) {
       
      Book O=  new Book();
    }
}
