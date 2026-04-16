package de.hup.home.ui;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public class ImageCreator {

    final int SIZE = 100;
    public ImageIcon createImage(File inputFile) {
        try {
            BufferedImage originalImage = ImageIO.read(inputFile);
            if (originalImage != null) {
                Image scaledImage = originalImage.getScaledInstance(SIZE, SIZE, Image.SCALE_SMOOTH);
                return new ImageIcon(scaledImage);
            } else {
                System.err.println("Failed to load image: " + inputFile.getPath());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
