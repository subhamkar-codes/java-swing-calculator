import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;


public class SimpleCalculatorGUI extends JFrame {

    private static final Color BG_MAIN = new Color(24, 25, 28);       // Matte charcoal
    private static final Color BG_DISPLAY = new Color(32, 34, 38);    // Soft dark slate
    private static final Color BTN_NUM = new Color(43, 46, 52);       // Neutral dark gray
    private static final Color BTN_OP = new Color(58, 63, 72);        // Muted slate
    private static final Color BTN_ACCENT = new Color(82, 113, 102);  // Muted sage green
    private static final Color TEXT_PRIMARY = new Color(235, 237, 240);
    private static final Color TEXT_MUTED = new Color(150, 155, 165);

    private final CustomCalculator calc = new CustomCalculator();
    private final JLabel expressionLabel = new JLabel(" ");
    private final JTextField displayField = new JTextField("0");

    private double firstOperand = 0;
    private String pendingOperator = "";
    private boolean startNewNumber = true;

    public SimpleCalculatorGUI() {
        setTitle("Calculator");
        setSize(340, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(BG_MAIN);
        setLayout(new BorderLayout(10, 10));

        JPanel displayPanel = new JPanel(new BorderLayout(5, 5));
        displayPanel.setBackground(BG_DISPLAY);
        displayPanel.setBorder(new EmptyBorder(18, 18, 18, 18));

        expressionLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        expressionLabel.setForeground(TEXT_MUTED);
        expressionLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        displayField.setFont(new Font("SansSerif", Font.BOLD, 30));
        displayField.setForeground(TEXT_PRIMARY);
        displayField.setBackground(BG_DISPLAY);
        displayField.setBorder(null);
        displayField.setHorizontalAlignment(SwingConstants.RIGHT);
        displayField.setEditable(false);

        displayPanel.add(expressionLabel, BorderLayout.NORTH);
        displayPanel.add(displayField, BorderLayout.CENTER);
        add(displayPanel, BorderLayout.NORTH);


        JPanel buttonPanel = new JPanel(new GridLayout(6, 4, 8, 8));
        buttonPanel.setBackground(BG_MAIN);
        buttonPanel.setBorder(new EmptyBorder(5, 14, 14, 14));

        String[] buttons = {
                "C", "⌫", "Hist", "√",
                "Ans", "^", "%", "÷",
                "7", "8", "9", "×",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "±", "0", ".", "="
        };

        for (String text : buttons) {
            JButton btn = createStyledButton(text);
            btn.addActionListener(e -> handleButtonClick(text));
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.CENTER);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 16));
        btn.setForeground(TEXT_PRIMARY);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        if (text.equals("=")) {
            btn.setBackground(BTN_ACCENT);
            btn.setFont(new Font("SansSerif", Font.BOLD, 18));
        } else if ("÷×-+^%√C⌫HistAns".contains(text)) {
            btn.setBackground(BTN_OP);
        } else {
            btn.setBackground(BTN_NUM);
        }
        return btn;
    }

    private void handleButtonClick(String cmd) {
        try {
            
            if ("0123456789".contains(cmd)) {
                if (startNewNumber) {
                    displayField.setText(cmd);
                    startNewNumber = false;
                } else {
                    displayField.setText(displayField.getText().equals("0") ? cmd : displayField.getText() + cmd);
                }
            } else if (cmd.equals(".")) {
                if (startNewNumber) {
                    displayField.setText("0.");
                    startNewNumber = false;
                } else if (!displayField.getText().contains(".")) {
                    displayField.setText(displayField.getText() + ".");
                }
            } else if (cmd.equals("±")) {
                double val = Double.parseDouble(displayField.getText());
                displayField.setText(CustomCalculator.formatNum(-val));
            }
            // Clear & Backspace
            else if (cmd.equals("C")) {
                displayField.setText("0");
                expressionLabel.setText(" ");
                firstOperand = 0;
                pendingOperator = "";
                startNewNumber = true;
            } else if (cmd.equals("⌫")) {
                String current = displayField.getText();
                if (!startNewNumber && current.length() > 1) {
                    displayField.setText(current.substring(0, current.length() - 1));
                } else {
                    displayField.setText("0");
                    startNewNumber = true;
                }
            }
            // Memory & History
            else if (cmd.equals("Ans")) {
                displayField.setText(CustomCalculator.formatNum(calc.getLastResult()));
                startNewNumber = false;
            } else if (cmd.equals("Hist")) {
                showHistoryDialog();
            }
            // Single-Operand Square Root
            else if (cmd.equals("√")) {
                double val = Double.parseDouble(displayField.getText());
                double res = calc.sqrt(val);
                expressionLabel.setText("√(" + CustomCalculator.formatNum(val) + ")");
                displayField.setText(CustomCalculator.formatNum(res));
                startNewNumber = true;
            }

            else if ("+-×÷%^".contains(cmd)) {
                firstOperand = Double.parseDouble(displayField.getText());
                pendingOperator = cmd;
                expressionLabel.setText(CustomCalculator.formatNum(firstOperand) + " " + cmd);
                startNewNumber = true;
            }

            else if (cmd.equals("=")) {
                if (pendingOperator.isEmpty()) return;

                double secondOperand = Double.parseDouble(displayField.getText());
                double result = switch (pendingOperator) {
                    case "+" -> calc.add(firstOperand, secondOperand);
                    case "-" -> calc.sub(firstOperand, secondOperand);
                    case "×" -> calc.multi(firstOperand, secondOperand);
                    case "÷" -> calc.div(firstOperand, secondOperand);
                    case "%" -> calc.mod(firstOperand, secondOperand);
                    case "^" -> calc.power(firstOperand, secondOperand);
                    default -> 0;
                };

                expressionLabel.setText(CustomCalculator.formatNum(firstOperand) + " " + pendingOperator + " " + CustomCalculator.formatNum(secondOperand) + " =");
                displayField.setText(CustomCalculator.formatNum(result));
                pendingOperator = "";
                startNewNumber = true;
            }
        } catch (CannotDivideByZeroException | MaxInputException | MaxMultiplierReachedException | NegativeNumberException ex) {
            showError(ex.toString());
        } catch (NumberFormatException ex) {
            showError("Invalid number format.");
        }
    }

    private void showError(String message) {
        expressionLabel.setText("Error");
        displayField.setText("0");
        pendingOperator = "";
        startNewNumber = true;
        JOptionPane.showMessageDialog(this, message, "Calculation Error", JOptionPane.WARNING_MESSAGE);
    }

    private void showHistoryDialog() {
        List<String> history = calc.getHistory();
        String content = history.isEmpty() ? "No calculations recorded yet." : String.join("\n", history);

        JTextArea area = new JTextArea(content, 10, 22);
        area.setEditable(false);
        area.setBackground(BG_DISPLAY);
        area.setForeground(TEXT_PRIMARY);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        area.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(area);
        scrollPane.setBorder(null);
        JOptionPane.showMessageDialog(this, scrollPane, "Calculation History", JOptionPane.PLAIN_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SimpleCalculatorGUI().setVisible(true);
        });
    }
}
