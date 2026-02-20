import java.awt.*;
import java.applet.*;
import java.awt.event.*;

/*
<applet code="SumApplet" width=400 height=200>
</applet>
*/

public class SumApplet extends Applet implements ActionListener {
    // Declare GUI components
    TextField num1Input, num2Input;
    Label label1, label2, outputLabel;
    Button sumButton;

    public void init() {
        // Initialize components
        label1 = new Label("Number 1:");
        num1Input = new TextField(10);
        label2 = new Label("Number 2:");
        num2Input = new TextField(10);
        sumButton = new Button("Calculate Sum");
        outputLabel = new Label("Result: ");

        // Add components to the applet
        add(label1);
        add(num1Input);
        add(label2);
        add(num2Input);
        add(sumButton);
        add(outputLabel);

        // Register the applet as an action listener for the button
        sumButton.addActionListener(this);
    }

    // Handle button action events
    public void actionPerformed(ActionEvent e) {
        try {
            // Get user input from text fields and convert to integers
            int num1 = Integer.parseInt(num1Input.getText());
            int num2 = Integer.parseInt(num2Input.getText());

            // Calculate the sum
            int sum = num1 + num2;

            // Display the result in the output label
            outputLabel.setText("Result: " + String.valueOf(sum));
        } catch (NumberFormatException ex) {
            // Handle invalid input
            outputLabel.setText("Result: Invalid input");
        }
    }
}
