import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CalculatorGUI extends JFrame implements ActionListener {
    private final JTextField display;
    private String operator = "";
    private double firstNumber = 0;
    private boolean startNewNumber = true;
    private double secondNumber = 0;
    private boolean justCalculated = false;
    private String lastOperator = "";

    public CalculatorGUI() {
        setTitle("Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 5, 5));

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "C"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        if (cmd.matches("[0-9]")) {
            if (startNewNumber || justCalculated) {
                display.setText(cmd);
                startNewNumber = false;
                justCalculated = false;
            } else {
                display.setText(display.getText().equals("0") ? cmd : display.getText() + cmd);
            }
        } else if (cmd.equals(".")) {
            if (startNewNumber || justCalculated) {
                display.setText("0.");
                startNewNumber = false;
                justCalculated = false;
            } else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        } else if (cmd.equals("C")) {
            display.setText("0");
            operator = "";
            firstNumber = 0;
            secondNumber = 0;
            startNewNumber = true;
            justCalculated = false;
            lastOperator = "";
        } else if (cmd.equals("=")) {
            if (!operator.isEmpty()) {
                secondNumber = Double.parseDouble(display.getText());
                calculate(secondNumber);
                lastOperator = operator;
                operator = "";
                justCalculated = true;
            } else if (!lastOperator.isEmpty() && justCalculated) {
                calculate(secondNumber);
            }
            startNewNumber = true;
        } else { // Operator pressed
            if (!operator.isEmpty() && !startNewNumber) {
                secondNumber = Double.parseDouble(display.getText());
                calculate(secondNumber);
            } else if (!justCalculated) {
                firstNumber = Double.parseDouble(display.getText());
            }
            operator = cmd;
            startNewNumber = true;
            justCalculated = false;
        }
    }

    @SuppressWarnings("SwitchStatementWithNoDefaultBranch")
    private void calculate(double secondNumber) {
        switch (operator.isEmpty() ? lastOperator : operator) {
            case "+":
                firstNumber += secondNumber;
                break;
            case "-":
                firstNumber -= secondNumber;
                break;
            case "*":
                firstNumber *= secondNumber;
                break;
            case "/":
                if (secondNumber != 0) {
                    firstNumber /= secondNumber;
                } else {
                    display.setText("Error");
                    operator = "";
                    lastOperator = "";
                    justCalculated = true;
                    return;
                }
                break;
        }
        display.setText((firstNumber % 1 == 0) ? String.valueOf((int)firstNumber) : String.valueOf(firstNumber));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CalculatorGUI().setVisible(true);
        });
    }
}
