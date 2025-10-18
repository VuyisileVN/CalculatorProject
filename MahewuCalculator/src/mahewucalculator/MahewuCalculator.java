
package mahewucalculator;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;


public class MahewuCalculator {
    
    
    public static void main(String[] args) {
        JFrame frame = new JFrame("Mahewu calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300,400);
        frame.setLocationRelativeTo(null);
        
        JTextField text = new JTextField();
        text.setFont(new Font("Arial",Font.BOLD,18));
        text.setHorizontalAlignment(JTextField.RIGHT);
        text.setEditable(false);
        
        String[] buttons = {"7","8","9","/",
                            "4","5","6","*",
                            "1","2","3","-",
                            "0",".","=","+",
                            "C"};
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5,4,5,5));
        
        for(String txt : buttons){
            JButton button = new JButton(txt);
            button.setFont(new Font("Arial",Font.BOLD,18));
            panel.add(button);
            
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String st = e.getActionCommand();
                    
                    if(st.equals("=")){
                        try {
                            String mahewu = text.getText();
                            String s = text.getText();
                            double results = evaluate(mahewu);
                            text.setText(String.valueOf(results));
                        } catch (Exception ex) {
                            text.setText("error");
                        }
                        
                    }else if(st.equals("C")){
                        text.setText("");
                    }else{
                        text.setText(text.getText() + st);
                    }
                }
            });
        }
        frame.setLayout(new BorderLayout());
        frame.add(text,BorderLayout.NORTH);
        frame.add(panel,BorderLayout.CENTER);
        
        frame.setVisible(true);
        
    }
    
    public static double evaluate(String ex){
        ex = ex.replaceAll("","" );
        
        if(ex.contains("+")){
            String[] parts = ex.split("\\+");
            return Double.parseDouble(parts[0]) + Double.parseDouble(parts[1]);
        }else if(ex.contains("-")){
            String[] parts = ex.split("-");
            return Double.parseDouble(parts[0]) - Double.parseDouble(parts[1]);
        }else if(ex.contains("*")){
            String[] parts = ex.split("\\*");
            return Double.parseDouble(parts[0]) * Double.parseDouble(parts[1]);
        }else if(ex.contains("/")){
            String[] parts = ex.split("/");
            double div = Double.parseDouble(parts[1]);
            if(div == 0){
                System.out.println("you cannot devide by zero");
            }
            return Double.parseDouble(parts[0]) / div;
        }
        return Double.parseDouble(ex);
    }
}
