package petselection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PetSelection extends JFrame implements ActionListener {

    JRadioButton bird, cat, dog, rabbit, pig;
    ButtonGroup group;
    JLabel imageLabel;

    public PetSelection() {

        setTitle("Pet Selection");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Radio buttons
        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        // Group them
        group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        // Left panel
        JPanel leftPanel = new JPanel(new GridLayout(5,1));

        leftPanel.add(bird);
        leftPanel.add(cat);
        leftPanel.add(dog);
        leftPanel.add(rabbit);
        leftPanel.add(pig);

        add(leftPanel, BorderLayout.WEST);

        // Image label
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        add(imageLabel, BorderLayout.CENTER);

        // Listeners
        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String pet = "";

        if (bird.isSelected())
            pet = "bird";
        else if (cat.isSelected())
            pet = "cat";
        else if (dog.isSelected())
            pet = "dog";
        else if (rabbit.isSelected())
            pet = "rabbit";
        else if (pig.isSelected())
            pet = "pig";

        try {

            ImageIcon icon = new ImageIcon(
                    getClass().getResource("/images/" + pet + ".png"));

            Image img = icon.getImage().getScaledInstance(
                    250, 200, Image.SCALE_SMOOTH);

            imageLabel.setIcon(new ImageIcon(img));
            imageLabel.setText("");

        } catch (Exception ex) {

            imageLabel.setIcon(null);
            imageLabel.setText("Image not found");

        }

        JOptionPane.showMessageDialog(this,
                "You selected " + Character.toUpperCase(pet.charAt(0))
                + pet.substring(1));
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new PetSelection());

    }
}