
package bookb;

import java.sql.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

 






/*
public class In{
    
    public static void main(String[] args) {
        
        try {
            
            Book book = new Book("OOP in Java", "Programming", "34423", "Ali", "BEN SALAH");
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            Connection con = DriverManager.getConnection("jdbc:ucanaccess://C://Users//Tarhy//OneDrive//سطح المكتب//bookB//Book.accdb");
            String r = "INSERT INTO Book VALUES ('" + book.getCode() + "', '" + book.getAuthorName() + "', '" + book.getFirstName() + "', '" +  book.getTitle() + "', '" + book.getCategory() + "', '" + book.getIsbn() + "')";
            Statement stmt = con.createStatement();
            int nb = stmt.executeUpdate(r);

            if (nb == 1) { System.out.println("Insertion completed successfully.");  } 
            else {  System.out.println("No insertion."); }

            stmt.close();
            con.close();
        } 
        catch (ClassNotFoundException cnfe) {
            System.out.println("Exception: " + cnfe.getMessage());} 
        catch (SQLException sqle) {
            System.out.println("Exception: " + sqle.getMessage());  }
    }
}*/
