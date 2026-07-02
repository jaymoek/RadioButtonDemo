import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener {

    JRadioButton bird, cat, dog, rabbit, pig;
    JLabel imageLabel;

    public RadioButtonDemo() {

        setTitle("RadioButtonDemo");
        setSize(650, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Create radio buttons
        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        // Add radio buttons to a group
        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        // Register action listeners
        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        // Panel for radio buttons
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(5, 1, 5, 5));

        leftPanel.add(bird);
        leftPanel.add(cat);
        leftPanel.add(dog);
        leftPanel.add(rabbit);
        leftPanel.add(pig);

        // Label to display images
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        add(leftPanel, BorderLayout.WEST);
        add(imageLabel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Display the selected image and message
    public void showImage(String fileName, String petName) {

        ImageIcon icon = new ImageIcon("images/" + fileName);
        Image img = icon.getImage().getScaledInstance(300, 250, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(img));

        JOptionPane.showMessageDialog(this, "You selected: " + petName);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == bird) {
            showImage("bird.jpg", "Bird");
        } else if (e.getSource() == cat) {
            showImage("cat.jpg", "Cat");
        } else if (e.getSource() == dog) {
            showImage("dog.jpg", "Dog");
        } else if (e.getSource() == rabbit) {
            showImage("rabbit.jpg", "Rabbit");
        } else if (e.getSource() == pig) {
            showImage("pig.jpg", "Pig");
        }
    }

    public static void main(String[] args) {

        new RadioButtonDemo();

    }
}