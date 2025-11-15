import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI implements ActionListener {

    JFrame frame;
    JTextField textField;
    String currentInput = "";
    double num1 = 0, num2 = 0, result = 0;
    char operator = ' ';
    boolean isOperatorClicked = false;

    CalculatorGUI() {
        frame = new JFrame("CalculatorGUI");
        frame.setSize(420, 600);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(30, 30, 30));

        textField = new JTextField();
        textField.setBounds(30, 40, 350, 70);
        textField.setFont(new Font("Segoe UI", Font.BOLD, 28));
        textField.setEditable(false);
        textField.setBackground(new Color(50, 50, 50));
        textField.setForeground(Color.WHITE);
        textField.setBorder(BorderFactory.createLineBorder(new Color(70, 70, 70), 2));
        frame.add(textField);

        String[] buttons = {"7","8","9","/","4","5","6","*","1","2","3","-","0","C","=","+"};

        int x = 30, y = 140;

        for (int i = 0; i < buttons.length; i++) {
            JButton btn = new JButton(buttons[i]);
            btn.setBounds(x, y, 80, 60);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 22));
            btn.setForeground(Color.WHITE);
            btn.setBackground(new Color(60, 60, 60));
            btn.setFocusPainted(false);
            btn.addActionListener(this);
            frame.add(btn);

            x += 90;
            if ((i + 1) % 4 == 0) {
                x = 30;
                y += 80;
            }
        }

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.matches("[0-9]")) {
            if (isOperatorClicked) {
                currentInput = "";
                isOperatorClicked = false;
            }
            currentInput += cmd;
            textField.setText(currentInput);
        } else if (cmd.equals("C")) {
            currentInput = "";
            num1 = num2 = result = 0;
            operator = ' ';
            isOperatorClicked = false;
            textField.setText("");
        } else if (cmd.equals("=")) {
            if (!currentInput.isEmpty() && operator != ' ') {
                num2 = Double.parseDouble(currentInput);
                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/': result = (num2 != 0) ? num1 / num2 : 0; break;
                }
                textField.setText(num1 + " " + operator + " " + num2 + " = " + result);
                currentInput = String.valueOf(result);
                operator = ' ';
            }
        } else { // operator clicked
            if (!currentInput.isEmpty()) {
                if (num1 == 0 || operator == ' ') {
                    num1 = Double.parseDouble(currentInput);
                } else {
                    num2 = Double.parseDouble(currentInput);
                    switch (operator) {
                        case '+': result = num1 + num2; break;
                        case '-': result = num1 - num2; break;
                        case '*': result = num1 * num2; break;
                        case '/': result = (num2 != 0) ? num1 / num2 : 0; break;
                    }
                    num1 = result;
                }
                operator = cmd.charAt(0);
                isOperatorClicked = true;
                textField.setText(num1 + " " + operator + " ");
            }
        }
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}