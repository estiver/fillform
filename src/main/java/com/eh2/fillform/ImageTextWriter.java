package com.eh2.fillform;


import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class ImageTextWriter {
    // Caminho da imagem original
    static String inputImagePath = "/mnt/c/Users/estiver.hipolito/work/projects/RPA/preenchimento_documento/teste1/modelo_corrigido_java2d.png";
    // Caminho da imagem de saída
    static String outputImagePath = "/mnt/c/Users/estiver.hipolito/work/projects/RPA/preenchimento_documento/teste1/modelo_com_texto.png";

    public static void main(String[] args) {
  
        //nombre: "x": 178, "y": 189
        
        // Texto e configurações
        String text = "Estíver H. Hipólito";
        int x = 210; // Coordenada X
        int y = 200; // Coordenada Y
        Font font = new Font("Arial", Font.PLAIN, 18);
        Color color = Color.BLACK;

        try {
        	
            // Abrir a imagem
            BufferedImage image = ImageIO.read(new File(inputImagePath));
            if (image == null) {
                throw new IOException("Erro ao carregar a imagem: " + inputImagePath);
            }

            // Escrever o texto na imagem
            BufferedImage updatedImage = writeText(image, text, x, y, font, color);

            // Escrever o texto na imagem
            updatedImage = writeText(updatedImage, "X", x - 87, y + 295, font, color);
            
            // Processar a imagem
            ImageTextWriter.processImage(updatedImage);
        } catch (IOException e) {
            System.err.println("Erro ao processar a imagem: " + e.getMessage());
        }
    }

    public static void processImage(BufferedImage updatedImage) throws IOException {


        // Salvar a imagem no destino especificado
        boolean result = ImageIO.write(updatedImage, "png", new File(outputImagePath));
        if (!result) {
            throw new IOException("Erro ao salvar a imagem: " + outputImagePath);
        }

        System.out.println("Imagem processada com sucesso: " + outputImagePath);
    }

    private static BufferedImage writeText(BufferedImage image, String text, int x, int y, Font font, Color color) {
        Graphics2D g2d = image.createGraphics();

        // Configurar fonte e cor do texto
        g2d.setFont(font);
        g2d.setColor(color);

        // Desenhar texto na imagem
        g2d.drawString(text, x, y);

        // Liberar recursos
        g2d.dispose();
        return image;
    }
}
