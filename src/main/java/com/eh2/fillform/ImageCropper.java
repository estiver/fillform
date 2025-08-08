package com.eh2.fillform;


import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class ImageCropper {

	public static void main(String[] args) {
        // Caminho da imagem original
        String inputImagePath = "/mnt/c/Users/estiver.hipolito/work/projects/RPA/preenchimento_documento/teste1/modelo_com_texto.png";
        // Caminho da imagem cortada
        String outputImagePath = "/mnt/c/Users/estiver.hipolito/work/projects/RPA/preenchimento_documento/teste1/modelo_cortado.png";

        // Coordenadas e dimensões do corte
        int x = 30; // Coordenada X do canto superior esquerdo
        int y = 30; // Coordenada Y do canto superior esquerdo
        int width = 710; // Largura da área de corte
        int height = 770; // Altura da área de corte

        try {
            // Realizar o corte da imagem
            ImageCropper.cropImage(inputImagePath, outputImagePath, x, y, width, height);
        } catch (IOException e) {
            System.err.println("Erro ao processar a imagem: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Parâmetros inválidos: " + e.getMessage());
        }
    }
    /**
     * Realiza o corte de uma imagem com base nas dimensões especificadas e salva o resultado.
     *
     * @param inputImagePath  O caminho da imagem original.
     * @param outputImagePath O caminho onde a imagem cortada será salva.
     * @param x               Coordenada X do canto superior esquerdo da área de corte.
     * @param y               Coordenada Y do canto superior esquerdo da área de corte.
     * @param width           Largura da área de corte.
     * @param height          Altura da área de corte.
     * @throws IOException Se ocorrer erro ao abrir ou salvar a imagem.
     */
    public static void cropImage(String inputImagePath, String outputImagePath, int x, int y, int width, int height) throws IOException {
        // Carregar a imagem original
        BufferedImage originalImage = ImageIO.read(new File(inputImagePath));
        
        // Logar as dimensões da imagem original
        int originalWidth = originalImage.getWidth();
        int originalHeight = originalImage.getHeight();
        System.out.printf("Dimensões da imagem original: Largura=%d, Altura=%d%n", originalWidth, originalHeight);
        
        if (originalImage == null) {
            throw new IOException("Erro ao carregar a imagem: " + inputImagePath);
        }

        // Verificar se as dimensões de corte são válidas
        if (x < 0 || y < 0 || x + width > originalImage.getWidth() || y + height > originalImage.getHeight()) {
            throw new IllegalArgumentException("As dimensões de corte são inválidas ou excedem os limites da imagem.");
        }

        // Realizar o corte
        BufferedImage croppedImage = originalImage.getSubimage(x, y, width, height);

        // Salvar a imagem cortada
        boolean result = ImageIO.write(croppedImage, "png", new File(outputImagePath));
        if (!result) {
            throw new IOException("Erro ao salvar a imagem cortada: " + outputImagePath);
        }

        System.out.println("Imagem cortada salva com sucesso: " + outputImagePath);
    }
}
