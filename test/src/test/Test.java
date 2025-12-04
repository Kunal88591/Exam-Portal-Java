/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test;

/**
 *
 * @author Asus
 */


   import javax.swing.*; 
import java.awt.event.*; 
public class Test { 
    public static void main(String[] args) { 
        JFrame frame = new JFrame("NPTEL Java Course"); 
        JButton button = new JButton("Click Me"); 
        button.setBounds(50, 100, 100, 40); 
        button.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e) { 
            JOptionPane.showMessageDialog(null, "Welcome to the course"); 
            } 
        }); 
        frame.add(button); 
        frame.setSize(300, 200); 
        frame.setLayout(null); 
        frame.setVisible(true); 
    } 
}
    

