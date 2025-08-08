package com.eh2.fillform;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ImageRotationCorrection {
    public static void main(String[] args) throws IOException {
        // Caminho da imagem original
        String inputImagePath = "/mnt/c/Users/estiver.hipolito/work/projects/RPA/preenchimento_documento/teste1/modelo_inclinado.png";
        String outputImagePath = "/mnt/c/Users/estiver.hipolito/work/projects/RPA/preenchimento_documento/teste1/modelo_corrigido_java2d.png";

        // Carregar a imagem
        BufferedImage originalImage = ImageIO.read(new File(inputImagePath));

        if (originalImage == null) {
            System.out.println("Erro ao carregar a imagem.");
            return;
        }

        // Coordenadas geradas pelo Google Vision (exemplo)
        Point topLeft = new Point(482, 109);
        Point topRight = new Point(559, 106);
        Point bottomRight = new Point(560, 121);
        Point bottomLeft = new Point(483, 124);

        // Calcular o ângulo de inclinação
        double angle = calculateAngle(topLeft, topRight);
        System.out.println("Ângulo de inclinação detectado: " + angle);

        // Corrigir a rotação da imagem
        BufferedImage correctedImage = rotateImage(originalImage, -angle);

        // Salvar a imagem corrigida
        boolean result = ImageIO.write(correctedImage, "png", new File(outputImagePath));
        System.out.println("resultado escrevendo imagem: "+ result);
        System.out.println("Imagem corrigida salva em: " + outputImagePath);
        
        BufferedImage outImage = ImageIO.read(new File(outputImagePath));
    }

    /**
     * Calcula o ângulo de inclinação com base nos dois pontos superiores (esquerda e direita).
     */
    public static double calculateAngle(Point topLeft, Point topRight) {
        double deltaY = topRight.y - topLeft.y;
        double deltaX = topRight.x - topLeft.x;

        // Retorna o ângulo em graus
        return Math.toDegrees(Math.atan2(deltaY, deltaX));
    }

    /**
     * Rotaciona a imagem para corrigir a inclinação.
     */
    public static BufferedImage rotateImage(BufferedImage image, double angle) {
        int width = image.getWidth();
        int height = image.getHeight();

        // Criar nova imagem que suportará a rotação
        BufferedImage rotatedImage = new BufferedImage(width, height, image.getType());
        Graphics2D g2d = rotatedImage.createGraphics();
        
        //g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        // g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Calcular a transformação de rotação
        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(angle), width / 2.0, height / 2.0);

        // Aplicar a transformação de rotação
        g2d.setTransform(transform);
        g2d.drawImage(image, 0, 0, null);
        g2d.dispose();

        return rotatedImage;
    }
}
