/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proje1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Proje1 extends JFrame {
    
    public Proje1() {
        initComponentler();
    }

    private void initComponentler() {
        setTitle("Görsel Akımlar: Cam Efekti");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Arka plan paneli (Cam Efekti)
        JPanel camPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Yarı şeffaf beyaz cam katmanı
                g2d.setColor(new Color(255, 255, 255, 45)); 
                g2d.fillRect(20, 20, getWidth() - 40, getHeight() - 40);
                
                // İnce parlak cam kenarlığı
                g2d.setColor(new Color(255, 255, 255, 120));
                g2d.drawRect(20, 20, getWidth() - 40, getHeight() - 40);
            }
        };
        
        camPanel.setBackground(new Color(45, 52, 71)); // Koyu modern arka plan
        camPanel.setLayout(null);

        // Başlık
        JLabel baslik = new JLabel("ARAYUZTASARIMI", SwingConstants.CENTER);
        baslik.setForeground(Color.WHITE);
        baslik.setFont(new Font("Segoe UI", Font.BOLD, 22));
        baslik.setBounds(50, 50, 350, 40);
        camPanel.add(baslik);

        // Açıklama Metni
        JLabel aciklama = new JLabel("<html><center>Modern bir derinlik hissi.</center></html>", SwingConstants.CENTER);
        aciklama.setForeground(new Color(200, 200, 220));
        aciklama.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        aciklama.setBounds(50, 110, 350, 50);
        camPanel.add(aciklama);

        // Diğer ekrana geçiş butonu
        JButton butonGecis = new JButton("Neomorfizm Ekranına Geç ->");
        butonGecis.setBounds(100, 200, 250, 40);
        butonGecis.setFocusPainted(false);
        
        // İkinci JFrame'i açan olay
        butonGecis.addActionListener((ActionEvent e) -> {
            new Proje().setVisible(true); // İkinci ekranı aç
            this.dispose(); // Mevcut ekranı kapat
        });

        camPanel.add(butonGecis);
        add(camPanel);
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> {
            new Proje1().setVisible(true);
        });
    }
}

