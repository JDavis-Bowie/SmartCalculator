
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class SmartCalculator {

    // Calculator variables
    static double firstNumber = 0;
    static String operator = "";
    static boolean newNumber = true;

    static JTextField display;
    static ArrayList<String> history = new ArrayList<>();

    // Dark mode colors
    static Color background = new Color(25, 25, 30);
    static Color buttonColor = new Color(48, 48, 55);
    static Color orange = new Color(255, 145, 40);
    static Color white = Color.WHITE;

    // MAIN METHOD - starts the calculator
    public static void main(String[] args) {

        JFrame frame = new JFrame("Smart Calculator");
        frame.setSize(420, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 15));
        mainPanel.setBackground(background);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Display
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 38));
        display.setForeground(white);
        display.setBackground(background);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBorder(new EmptyBorder(20, 10, 20, 10));

        mainPanel.add(display, BorderLayout.NORTH);

        // Buttons
        JPanel panel = new JPanel(new GridLayout(6, 4, 10, 10));
        panel.setBackground(background);

        String[] buttons = {
            "7", "8", "9", "÷",
            "4", "5", "6", "×",
            "1", "2", "3", "−",
            "C", "0", ".", "+",
            "√", "x²", "%", "=",
            "History", "", "", ""
        };

        for (String text : buttons) {

            JButton button = new JButton(text);

            button.setFont(new Font("Arial", Font.BOLD, 21));
            button.setFocusPainted(false);
            button.setForeground(white);
            button.setBackground(buttonColor);
            button.setBorderPainted(false);
            button.setOpaque(true);

            if (text.equals("+") || text.equals("−")
                    || text.equals("×") || text.equals("÷")
                    || text.equals("=")) {

                button.setBackground(orange);
                button.setForeground(Color.BLACK);

            } else if (text.equals("C")) {

                button.setBackground(new Color(180, 55, 55));

            } else if (text.equals("History")) {

                button.setBackground(new Color(65, 85, 120));
            }

            if (text.isEmpty()) {
                button.setEnabled(false);
            } else {
                button.addActionListener(e -> handleButton(text));
            }

            panel.add(button);
        }

        mainPanel.add(panel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    // BUTTON METHOD - controls calculator functions
    public static void handleButton(String value) {

        try {

            if (value.matches("[0-9]")) {

                if (newNumber || display.getText().equals("0")) {
                    display.setText(value);
                    newNumber = false;
                } else {
                    display.setText(display.getText() + value);
                }

            } else if (value.equals(".")) {

                if (newNumber) {
                    display.setText("0.");
                    newNumber = false;
                } else if (!display.getText().contains(".")) {
                    display.setText(display.getText() + ".");
                }

            } else if (value.equals("C")) {

                display.setText("0");
                firstNumber = 0;
                operator = "";
                newNumber = true;

            } else if (value.equals("History")) {

                String pastCalculations = String.join("\n", history);

                if (pastCalculations.isEmpty()) {
                    pastCalculations = "No calculations yet.";
                }

                JTextArea area = new JTextArea(pastCalculations);
                area.setEditable(false);
                area.setBackground(background);
                area.setForeground(white);
                area.setFont(new Font("Monospaced", Font.PLAIN, 14));

                JScrollPane scroll = new JScrollPane(area);
                scroll.setPreferredSize(new Dimension(300, 250));

                JOptionPane.showMessageDialog(
                    null,
                    scroll,
                    "Calculation History",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } else if (value.equals("√")) {

                double number = Double.parseDouble(display.getText());

                if (number < 0) {
                    display.setText("Invalid input");
                } else {
                    double result = Math.sqrt(number);
                    display.setText(format(result));
                    history.add("√" + number + " = " + format(result));
                }

                newNumber = true;

            } else if (value.equals("x²")) {

                double number = Double.parseDouble(display.getText());
                double result = number * number;

                display.setText(format(result));
                history.add(number + "² = " + format(result));

                newNumber = true;

            } else if (value.equals("%")) {

                double number = Double.parseDouble(display.getText());
                double result = number / 100;

                display.setText(format(result));
                history.add(number + "% = " + format(result));

                newNumber = true;

            } else if (value.equals("+") ||
                       value.equals("−") ||
                       value.equals("×") ||
                       value.equals("÷")) {

                firstNumber = Double.parseDouble(display.getText());
                operator = value;
                newNumber = true;

            } else if (value.equals("=")) {

                if (operator.isEmpty()) {
                    return;
                }

                double secondNumber =
                    Double.parseDouble(display.getText());

                double result = 0;

                switch (operator) {

                    case "+":
                        result = firstNumber + secondNumber;
                        break;

                    case "−":
                        result = firstNumber - secondNumber;
                        break;

                    case "×":
                        result = firstNumber * secondNumber;
                        break;

                    case "÷":

                        if (secondNumber == 0) {
                            display.setText("Cannot divide by zero");
                            operator = "";
                            newNumber = true;
                            return;
                        }

                        result = firstNumber / secondNumber;
                        break;
                }

                String calculation =
                    format(firstNumber) + " " + operator + " " +
                    format(secondNumber) + " = " + format(result);

                history.add(calculation);

                display.setText(format(result));

                operator = "";
                newNumber = true;
            }

        } catch (Exception ex) {

            display.setText("Error");
            operator = "";
            newNumber = true;
        }
    }

    // FORMATTING METHOD
    public static String format(double number) {

        if (!Double.isFinite(number)) {
            return "Error";
        }

        return java.math.BigDecimal.valueOf(number)
            .stripTrailingZeros()
            .toPlainString();
    }
}
