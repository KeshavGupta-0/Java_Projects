        });

        // Save
        save.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int option = fileChooser.showSaveDialog(frame);

            if (option == JFileChooser.APPROVE_OPTION) {
                File files = fileChooser.getSelectedFile();

                try {
                    FileWriter writer = new FileWriter(files);
                    writer.write(ta.getText());
                    writer.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        // Cut
        cut.addActionListener(e -> {
            ta.cut();
        });
        // Copy
        copy.addActionListener(e -> {
            ta.copy();
        });
        // Paste
        paste.addActionListener(e -> {
            ta.paste();
        });

        // Font Color
        textColor.addActionListener(e -> {
            Color color = JColorChooser.showDialog(frame, "Choose Text Color", Color.BLACK);
            if (color != null) {
                ta.setForeground(color);
            }
        });

        // Font Size
        fontSize.addActionListener(e -> {
            String size = JOptionPane.showInputDialog(frame, "Enter Font Size:");
            try {
                int fontSizeValue = Integer.parseInt(size);
                Font currentFont = ta.getFont();
                Font newFont = new Font(currentFont.getName(), currentFont.getStyle(), fontSizeValue);
                ta.setFont(newFont);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Input!");
            }
        });
    }
}
