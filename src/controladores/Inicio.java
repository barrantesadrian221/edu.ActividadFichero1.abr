package controladores;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import javax.imageio.ImageIO;

public class Inicio {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

					File archivo = new File("nombres.txt");

		
		try {
			Scanner lector = new Scanner(archivo);
			
			while (lector.hasNextLine()) {
			
			String linea = lector.nextLine();
			String[] datos = linea.split(",");
			

			String nombreAlumno = datos[0].trim();
			String grado1 = datos[1].trim();
			String grado2 = datos[2].trim();
			String fecha = datos[3].trim();

			System.out.println("He leído a: " + nombreAlumno + " "+grado1+" "+grado2);
		

			String iniciales = "";
			for(String parte : nombreAlumno.split(" ")) {
        	iniciales = iniciales + parte.charAt(0);
        }
    	
        
        BufferedImage imagen = ImageIO.read(new File("CertificadoDigital.jpg"));
        Graphics2D g2d = imagen.createGraphics();

        
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

       
        Font fuente1 = new Font("Times New Roman", Font.PLAIN, 40);
        g2d.setFont(fuente1);            
        g2d.setColor(Color.WHITE);

        
        FontMetrics fm = g2d.getFontMetrics();
        int textoWidth = fm.stringWidth(nombreAlumno);
        int centroX = (imagen.getWidth() - textoWidth) / 2;
        int centroY = imagen.getHeight() / 3 + 55;

        g2d.drawString(nombreAlumno, centroX, centroY);
        
        
   
        
        Font fuente2 = new Font("impact", Font.PLAIN, 28);
        g2d.setFont(fuente2);            
        g2d.setColor(Color.BLUE.darker().darker().darker().darker() );

        
        int cursoWidth = fm.stringWidth(grado1);
        int cursox =(imagen.getWidth()- cursoWidth) /4+160;
        int cursoY = imagen.getHeight() /2+47;
        g2d.drawString(grado1, cursox, cursoY);
        
        int grado2Width = fm.stringWidth(grado2);
        int gradoX =(imagen.getWidth() - grado2Width)/4+390 ;
        int gradoY= imagen.getHeight() /2+47;
        g2d.drawString(grado2, gradoX, gradoY);
        
        Font fuente3 = new Font("impact", Font.PLAIN, 21);
        g2d.setFont(fuente3);            
        g2d.setColor(Color.BLUE.darker().darker().darker().darker() );
        
        
        int fechaWidth = fm.stringWidth(fecha);
        int fechaX = (imagen.getWidth() - fechaWidth)/4+410;
        int fechaY= imagen.getHeight() /4 + 294 ;
        g2d.drawString(fecha, fechaX, fechaY);
        g2d.dispose();
       
        String escritorio = System.getProperty("user.home") + "\\Desktop";
        File archivoSalida = new File(escritorio + "\\CertificadoCompleto"+iniciales+".jpg");
        ImageIO.write(imagen, "jpg", archivoSalida);

       
        System.out.println("Imagen generada correctamente: CertificadoCompleto"+iniciales+".jpg");
			}
    } catch (IOException e) {
        System.err.println("Error al procesar la imagen: " + e.getMessage());
    }
		
		
		
		
		
	}
}