
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ScientificCalculator extends JFrame implements ActionListener {

    JTextField display;
    double num1, num2, result;
    String operator;

    public ScientificCalculator() {
        setTitle("Scientific Calculator");
        setSize(400, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        display = new JTextField();
        display.setFont(new Font("Arial", Font.PLAIN, 20));
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 4, 5, 5));

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "sin", "cos", "tan", "sqrt",
            "log", "ln", "x^2", "C"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.addActionListener(this);
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String input = e.getActionCommand();

        try {
            switch (input) {
                case "C":
                    display.setText("");
                    num1 = num2 = result = 0;
                    operator = "";
                    break;
                case "+":
                case "-":
                case "*":
                case "/":
                    num1 = Double.parseDouble(display.getText());
                    operator = input;
                    display.setText("");
                    break;
                case "=":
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
                            result = num1 / num2;
                            break;
                    }
                    display.setText(String.valueOf(result));
                    break;
                case "sin":
                    result = Math.sin(Math.toRadians(Double.parseDouble(display.getText())));
                    display.setText(String.valueOf(result));
                    break;
                case "cos":
                    result = Math.cos(Math.toRadians(Double.parseDouble(display.getText())));
                    display.setText(String.valueOf(result));
                    break;
                case "tan":
                    result = Math.tan(Math.toRadians(Double.parseDouble(display.getText())));
                    display.setText(String.valueOf(result));
                    break;
                case "sqrt":
                    result = Math.sqrt(Double.parseDouble(display.getText()));
                    display.setText(String.valueOf(result));
                    break;
                case "log":
                    result = Math.log10(Double.parseDouble(display.getText()));
                    display.setText(String.valueOf(result));
                    break;
                case "ln":
                    result = Math.log(Double.parseDouble(display.getText()));
                    display.setText(String.valueOf(result));
                    break;
                case "x^2":
                    result = Math.pow(Double.parseDouble(display.getText()), 2);
                    display.setText(String.valueOf(result));
                    break;
                default:
                    display.setText(display.getText() + input);
                    break;
            }
        } catch (Exception ex) {
            display.setText("Error");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ScientificCalculator::new);
    }
}
