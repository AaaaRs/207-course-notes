import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Run {@code main} to see the two stacked name fields and the centred button row.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  /**
   * Builds the form panel with aligned labels and text fields above the buttons.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JPanel fields = new JPanel(new GridBagLayout());
    addNameField(fields, "First name:", 0);
    addNameField(fields, "Last name:", 1);

    JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
    buttons.add(new JButton("Submit"));
    buttons.add(new JButton("Cancel"));

    JPanel panel = new JPanel(new BorderLayout(0, 6));
    panel.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
    panel.add(fields, BorderLayout.CENTER);
    panel.add(buttons, BorderLayout.SOUTH);
    return panel;
  }

  private static void addNameField(JPanel panel, String labelText, int row) {
    JLabel label = new JLabel(labelText);
    JTextField field = new JTextField(12);
    label.setLabelFor(field);

    GridBagConstraints constraints = new GridBagConstraints();
    constraints.gridx = 0;
    constraints.gridy = row;
    constraints.anchor = GridBagConstraints.LINE_START;
    constraints.insets = new Insets(3, 4, 3, 4);
    panel.add(label, constraints);

    constraints.gridx = 1;
    panel.add(field, constraints);
  }

  /** Shows the form in a window so you can compare it with the target picture. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Registration");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(buildForm());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
