package gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** A minimal Swing example that opens an empty JFrame window. */
public class MainFrame {

  /**
   * Builds and displays the window.
   *
   * @param args command-line arguments (unused)
   */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {

            JPanel firstNamePanel = new JPanel();
            JTextField firstNameField = new JTextField(10);
            firstNamePanel.add(new JLabel("First Name:"));
            firstNamePanel.add(firstNameField);

            JPanel lastNamePanel = new JPanel();
            JTextField lastNameField = new JTextField(10);
            lastNamePanel.add(new JLabel("Last Name:"));
            lastNamePanel.add(lastNameField);

            JPanel buttonPanel = new JPanel();
            JButton submit = new JButton("Submit");
            buttonPanel.add(submit);
            JButton cancel = new JButton("Cancel");
            buttonPanel.add(cancel);

            submit.addActionListener( //displays hello text when submit is clicked
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        String firstName = firstNameField.getText();
                        String lastName = lastNameField.getText();
                        JOptionPane.showMessageDialog(null, "Hello " + firstName + " " + lastName);
                    }
             });

            cancel.addActionListener( //removes entered text when cancel button is clicked
                    new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            firstNameField.setText("");
                            lastNameField.setText("");
                        }
                    }
            );

            JPanel mainPanel = new JPanel();
            mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
            mainPanel.add(firstNamePanel);
            mainPanel.add(lastNamePanel);
            mainPanel.add(buttonPanel);

            JFrame frame = new JFrame("Intro JFrame Example");
            frame.setMinimumSize(new java.awt.Dimension(300, 200));
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setVisible(true);
            frame.setContentPane(mainPanel);

        });
  }
}
