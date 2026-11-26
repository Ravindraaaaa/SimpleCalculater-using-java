import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class SimpleCalculator extends JFrame implements ActionListener {

    JTextField display;
    double num1, num2, result;
    String operator = "";

    SimpleCalculator() {

        setTitle("Simple Calculator | Ravindra Chandrakant Mude | IT2354 | Div C");
        setSize(380, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(new Color(30, 30, 40));

        JLabel info = new JLabel(
            "<html><center><b>Ravindra Chandrakant Mude</b><br>"
            + "Roll No: IT2354 | Division: C<br>"
            + "CIE-2 Activity-6 | OOP GUI Application</center></html>",
            SwingConstants.CENTER
        );

        info.setForeground(Color.WHITE);
        info.setFont(new Font("Arial", Font.PLAIN, 14));
        info.setBorder(BorderFactory.createEmptyBorder(15, 5, 5, 5));
        add(info, BorderLayout.NORTH);

        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 30));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(new Color(50, 50, 65));
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        JPanel panel = new JPanel(new GridLayout(5, 4, 8, 8));
        panel.setBackground(new Color(30, 30, 40));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 12, 12, 12));

        String[] buttons = {
            "C", "DEL", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "+/-", "0", ".", "="
        };

        for (String text : buttons) {

            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.setFocusPainted(false);
            btn.addActionListener(this);

            if (text.equals("=")) {
                btn.setBackground(new Color(30, 160, 90));
                btn.setForeground(Color.WHITE);
            } else if ("C DEL % / * - +".contains(text)
                    && text.length() == 1 || text.equals("DEL")) {
                btn.setBackground(new Color(70, 80, 100));
                btn.setForeground(Color.WHITE);
            } else {
                btn.setBackground(Color.WHITE);
                btn.setForeground(Color.BLACK);
            }

            panel.add(btn);
        }

        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.setBackground(new Color(30, 30, 40));
        center.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        center.add(display, BorderLayout.NORTH);
        center.add(panel, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();

        try {

            if (command.matches("[0-9]")) {

                if (display.getText().equals("0")) {
                    display.setText(command);
                } else {
                    display.setText(display.getText() + command);
                }

            } else if (command.equals(".")) {

                if (!display.getText().contains(".")) {
                    display.setText(display.getText() + ".");
                }

            } else if (command.equals("C")) {

                display.setText("0");
                num1 = 0;
                num2 = 0;
                operator = "";

            } else if (command.equals("DEL")) {

                String value = display.getText();

                if (value.length() > 1) {
                    display.setText(value.substring(0, value.length() - 1));
                } else {
                    display.setText("0");
                }

            } else if (command.equals("+/-")) {

                double value = Double.parseDouble(display.getText());
                display.setText(String.valueOf(-value));

            } else if (command.equals("%")) {

                double value = Double.parseDouble(display.getText());
                display.setText(String.valueOf(value / 100));

            } else if ("+-*/".contains(command) && command.length() == 1) {

                num1 = Double.parseDouble(display.getText());
                operator = command;
                display.setText("0");

            } else if (command.equals("=")) {

                num2 = Double.parseDouble(display.getText());

                switch (operator) {

                    case "+":
                        result = num1 + num2;
                        break;

                    case "-":
                        result = num1 - num2;
                        break;

                    case "*":
                        result = num1 * num2;
                        break;

                    case "/":
                        if (num2 == 0) {
                            display.setText("Cannot divide by zero");
                            operator = "";
                            return;
                        }
                        result = num1 / num2;
                        break;

                    default:
                        return;
                }

                BigDecimal answer = BigDecimal.valueOf(result)
                    .setScale(8, RoundingMode.HALF_UP)
                    .stripTrailingZeros();

                display.setText(answer.toPlainString());
                operator = "";
            }

        } catch (Exception ex) {
            display.setText("Error");
            operator = "";
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new SimpleCalculator();
        });
    }
}
