package calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class Calculator extends JFrame implements ActionListener {

    // EXPRESSION DISPLAY
    JTextField expressionField;

    // RESULT DISPLAY
    JTextField resultField;
    JButton[] numberButtons = new JButton[10];
    JButton addButton, subButton, mulButton, divButton;
    JButton decButton, equButton, delButton, clrButton;
    JButton openBracket, closeBracket;
    JPanel panel;
    Font myFont = new Font("Arial", Font.BOLD, 18);
    String expression = "";

    Calculator() {

        setTitle("Calculator");
        setSize(350, 550);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // EXPRESSION FIELD

        expressionField = new JTextField();
        expressionField.setBounds(20, 20, 290, 50);
        expressionField.setFont(new Font("Arial", Font.BOLD, 22));
        expressionField.setEditable(false);
        expressionField.setHorizontalAlignment(JTextField.RIGHT);
        add(expressionField);

        // RESULT FIELD

        resultField = new JTextField();
        resultField.setBounds(20, 75, 290, 45);
        resultField.setFont(new Font("Arial", Font.BOLD, 20));
        resultField.setEditable(false);
        resultField.setHorizontalAlignment(JTextField.RIGHT);
        resultField.setForeground(Color.GRAY);

        add(resultField);

        // BUTTONS

        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");

        decButton = new JButton(".");
        equButton = new JButton("=");

        delButton = new JButton("Del");
        clrButton = new JButton("C");

        openBracket = new JButton("(");
        closeBracket = new JButton(")");

        JButton[] functionButtons = {

                addButton, subButton, mulButton,
                divButton, decButton, equButton,
                delButton, clrButton,

                openBracket, closeBracket
        };

        for (JButton button : functionButtons) {

            button.addActionListener(this);
            button.setFont(myFont);
            button.setFocusable(false);
        }

        // NUMBER BUTTONS

        for (int i = 0; i < 10; i++) {

            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFont(myFont);
            numberButtons[i].setFocusable(false);
        }

        // PANEL

        panel = new JPanel();
        panel.setBounds(20, 140, 290, 340);
        panel.setLayout(new GridLayout(5, 4, 8, 8));

        // ROW 1

        panel.add(openBracket);
        panel.add(closeBracket);
        panel.add(delButton);
        panel.add(clrButton);

        // ROW 2

        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(divButton);

        // ROW 3

        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(mulButton);

        // ROW 4

        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(subButton);

        // ROW 5

        panel.add(decButton);
        panel.add(numberButtons[0]);
        panel.add(equButton);
        panel.add(addButton);

        add(panel);

        setVisible(true);
    }

    public static void main(String[] args) {

        new Calculator();
    }

    // UPDATE EXPRESSION

    public void updateExpression(String value) {

        expression += value;
        expressionField.setText(expression);
        calculateLiveResult();
    }

    // LIVE RESULT

    public void calculateLiveResult() {

        try {
            Expression exp =
                    new ExpressionBuilder(expression)
                            .build();
            double result = exp.evaluate();
            resultField.setText(String.valueOf(result));
        } catch (Exception ex) {
            resultField.setText("");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // NUMBERS

        for (int i = 0; i < 10; i++) {

            if (e.getSource() == numberButtons[i]) {
                updateExpression(String.valueOf(i));
            }
        }

        // OPERATORS

        if (e.getSource() == addButton) {
            updateExpression("+");
        }
        if (e.getSource() == subButton) {
            updateExpression("-");
        }
        if (e.getSource() == mulButton) {
            updateExpression("*");
        }
        if (e.getSource() == divButton) {
            updateExpression("/");
        }

        // DECIMAL

        if (e.getSource() == decButton) {
            updateExpression(".");
        }

        // BRACKETS

        if (e.getSource() == openBracket) {
            updateExpression("(");
        }
        if (e.getSource() == closeBracket) {
            updateExpression(")");
        }

        // CLEAR

        if (e.getSource() == clrButton) {

            expression = "";
            expressionField.setText("");
            resultField.setText("");
        }

        // DELETE

        if (e.getSource() == delButton) {

            if (expression.length() > 0) {
                expression = expression.substring(0,
                        expression.length() - 1);
                expressionField.setText(expression);
                calculateLiveResult();
            }
        }

        // EQUAL

        if (e.getSource() == equButton) {

            try {
                Expression exp =
                        new ExpressionBuilder(expression)
                                .build();

                double result = exp.evaluate();
                resultField.setText(String.valueOf(result));
                expression = String.valueOf(result);
                expressionField.setText(expression);

            } catch (Exception ex) {
                resultField.setText("Error");
            }
        }
    }
}