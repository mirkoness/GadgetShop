import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GadgetShop extends JFrame implements ActionListener
{
    private ArrayList<Gadget> gadgets;

    private JTextField modelField, priceField, weightField, sizeField;
    private JTextField creditField, memoryField;
    private JTextField phoneField, durationField, downloadField, displayField;

    private JButton addMobileBtn, addMP3Btn, clearBtn, displayBtn, callBtn, downloadBtn;

    public GadgetShop()
    {
        gadgets = new ArrayList<Gadget>();

        setTitle("Gadget Shop");
        setSize(550,450);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(10,2,5,5));

        modelField = new JTextField();
        priceField = new JTextField();
        weightField = new JTextField();
        sizeField = new JTextField();
        creditField = new JTextField();
        memoryField = new JTextField();
        phoneField = new JTextField();
        durationField = new JTextField();
        downloadField = new JTextField();
        displayField = new JTextField();

        inputPanel.add(new JLabel("Model"));
        inputPanel.add(modelField);

        inputPanel.add(new JLabel("Price"));
        inputPanel.add(priceField);

        inputPanel.add(new JLabel("Weight"));
        inputPanel.add(weightField);

        inputPanel.add(new JLabel("Size"));
        inputPanel.add(sizeField);

        inputPanel.add(new JLabel("Initial Credit (Mobile)"));
        inputPanel.add(creditField);

        inputPanel.add(new JLabel("Memory (MP3)"));
        inputPanel.add(memoryField);

        inputPanel.add(new JLabel("Phone Number"));
        inputPanel.add(phoneField);

        inputPanel.add(new JLabel("Duration"));
        inputPanel.add(durationField);

        inputPanel.add(new JLabel("Download Size"));
        inputPanel.add(downloadField);

        inputPanel.add(new JLabel("Display Number"));
        inputPanel.add(displayField);

        add(inputPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(2,3,10,10));

        addMobileBtn = new JButton("Add Mobile");
        addMP3Btn = new JButton("Add MP3");
        clearBtn = new JButton("Clear");
        displayBtn = new JButton("Display All");
        callBtn = new JButton("Make Call");
        downloadBtn = new JButton("Download Music");

        buttonPanel.add(addMobileBtn);
        buttonPanel.add(addMP3Btn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(displayBtn);
        buttonPanel.add(callBtn);
        buttonPanel.add(downloadBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        addMobileBtn.addActionListener(this);
        addMP3Btn.addActionListener(this);
        clearBtn.addActionListener(this);
        displayBtn.addActionListener(this);
        callBtn.addActionListener(this);
        downloadBtn.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        try
        {
            // ADD MOBILE
            if(e.getSource()==addMobileBtn)
            {
                String model = modelField.getText();
                double price = Double.parseDouble(priceField.getText());
                int weight = Integer.parseInt(weightField.getText());
                String size = sizeField.getText();
                int credit = Integer.parseInt(creditField.getText());

                Mobile m = new Mobile(model,price,weight,size,credit);
                gadgets.add(m);

                clearBtn.doClick();
                JOptionPane.showMessageDialog(this,"Mobile added successfully.");
            }

            // ADD MP3
            if(e.getSource()==addMP3Btn)
            {
                String model = modelField.getText();
                double price = Double.parseDouble(priceField.getText());
                int weight = Integer.parseInt(weightField.getText());
                String size = sizeField.getText();
                int memory = Integer.parseInt(memoryField.getText());

                MP3 p = new MP3(model,price,weight,size,memory);
                gadgets.add(p);

                clearBtn.doClick();
                JOptionPane.showMessageDialog(this,"MP3 added successfully.");
            }

            // CLEAR FIELDS
            if(e.getSource()==clearBtn)
            {
                modelField.setText("");
                priceField.setText("");
                weightField.setText("");
                sizeField.setText("");
                creditField.setText("");
                memoryField.setText("");
                phoneField.setText("");
                durationField.setText("");
                downloadField.setText("");
                displayField.setText("");
            }

            // DISPLAY ALL GADGET DETAILS
            if(e.getSource()==displayBtn)
            {
                if(gadgets.size()==0)
                {
                    JOptionPane.showMessageDialog(this,"No gadgets stored.");
                    return;
                }

                String output = "";

                for(int i=0;i<gadgets.size();i++)
                {
                    Gadget g = gadgets.get(i);

                    output += "Gadget number: " + i + "\n";
                    output += "Model: " + g.getModel() + "\n";
                    output += "Price: " + g.getPrice() + "\n";
                    output += "Weight: " + g.getWeight() + "\n";
                    output += "Size: " + g.getSize() + "\n";

                    if(g instanceof Mobile)
                    {
                        Mobile m = (Mobile) g;
                        output += "Initial Credit: " + m.getCredit() + "\n";
                    }

                    if(g instanceof MP3)
                    {
                        MP3 p = (MP3) g;
                        output += "Memory: " + p.getMemory() + "\n";
                    }

                    output += "\n----------------------\n\n";
                }

                JOptionPane.showMessageDialog(this,output);
            }

            // MAKE CALL
            if(e.getSource()==callBtn)
            {
                int index;

                try
                {
                    index = Integer.parseInt(displayField.getText());

                    if(index < 0 || index >= gadgets.size())
                    {
                        JOptionPane.showMessageDialog(this,"Invalid display number.");
                        return;
                    }
                }
                catch(Exception ex)
                {
                    JOptionPane.showMessageDialog(this,"Display number must be an integer.");
                    return;
                }

                if(!(gadgets.get(index) instanceof Mobile))
                {
                    JOptionPane.showMessageDialog(this,"Selected gadget is not a mobile.");
                    return;
                }

                String phone = phoneField.getText();
                int duration = Integer.parseInt(durationField.getText());

                Mobile m = (Mobile) gadgets.get(index);
                m.makeCall(phone,duration);
            }

            // DOWNLOAD MUSIC
            if(e.getSource()==downloadBtn)
            {
                int index;

                try
                {
                    index = Integer.parseInt(displayField.getText());

                    if(index < 0 || index >= gadgets.size())
                    {
                        JOptionPane.showMessageDialog(this,"Invalid display number.");
                        return;
                    }
                }
                catch(Exception ex)
                {
                    JOptionPane.showMessageDialog(this,"Display number must be an integer.");
                    return;
                }

                if(!(gadgets.get(index) instanceof MP3))
                {
                    JOptionPane.showMessageDialog(this,"Selected gadget is not an MP3 player.");
                    return;
                }

                int size = Integer.parseInt(downloadField.getText());

                MP3 p = (MP3) gadgets.get(index);
                p.downloadMusic(size);
            }
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(this,"Input Error: Check numeric fields.");
        }
    }

    public static void main(String[] args)
    {
        new GadgetShop();
    }
}