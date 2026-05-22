/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proje1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Proje extends JFrame {

    public Proje() {
        initComponentler();
    }

    private void initComponentler() {
        setTitle("Görsel Akımlar");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color softGri = new Color(224, 229, 238); // Yumuşak neomorfik arka plan rengi

        // Ana Panel
        JPanel anaPanel = new JPanel();
        anaPanel.setBackground(softGri);
        anaPanel.setLayout(null);

        // Neomorfik Kabarık Buton Özelleştirmesi
        JButton neoButon = new JButton("Kabarık Buton") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // 1. Sağ-Alt Koyu Gölge
                g2d.setColor(new Color(163, 177, 198, 180));
                g2d.fillRoundRect(5, 5, getWidth() - 5, getHeight() - 5, 20, 20);

                // 2. Sol-Üst Beyaz Işık
                g2d.setColor(new Color(255, 255, 255, 255));
                g2d.fillRoundRect(0, 0, getWidth() - 5, getHeight() - 5, 20, 20);

                // 3. Butonun Ana Gövdesi
                g2d.setColor(softGri);
                g2d.fillRoundRect(3, 3, getWidth() - 6, getHeight() - 6, 20, 20);

                // Metni yazdırma
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                g2d.setColor(new Color(74, 85, 104));
                g2d.drawString(getText(), x, y);
            }
        };

        neoButon.setBounds(125, 80, 200, 50);
        neoButon.setBorderPainted(false);
        neoButon.setContentAreaFilled(false);
        neoButon.setFocusPainted(false);
        anaPanel.add(neoButon);

        // Bilgi Etiketi
        JLabel bilgiEtiketi = new JLabel("<html><center>Hacim sadece gölgelerle verilir.</center></html>", SwingConstants.CENTER);
        bilgiEtiketi.setBounds(50, 150, 350, 50);
        bilgiEtiketi.setForeground(new Color(113, 128, 150));
        bilgiEtiketi.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        anaPanel.add(bilgiEtiketi);

        // Geri Dönüş Butonu
        JButton butonGeri = new JButton("<- Cam Efekti Ekranına Dön");
        butonGeri.setBounds(125, 230, 200, 35);
        butonGeri.addActionListener((ActionEvent e) -> {
            new Proje1().setVisible(true); // İlk ekrana döner
            this.dispose();
        });
        anaPanel.add(butonGeri);

        add(anaPanel);
    }
}

