package util;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.UnitValue;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime; // Se cambió para obtener la fecha actual
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import tienda.DetallePedido; // CORREGIDO: Usa DetallePedido
import tienda.Pedido; // CORREGIDO: Usa Pedido

public class GeneradorPDF {

    /**
     * Versión 1: Genera el nombre del archivo automáticamente y llama a la versión sobrecargada.
     */
    public static void generarBoleta(Pedido pedido) {
        // Genera un nombre de archivo automático basado en la fecha y hora
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        
        // CORRECCIÓN: Tu clase 'Pedido' no tiene fecha, así que usamos la fecha actual.
        // También usamos el ID del pedido para un nombre único.
        String timestamp = LocalDateTime.now().format(formatter); 
        String nombreArchivoAutomatico = "boleta_" + pedido.getIdPedido() + "_" + timestamp + ".pdf";
        
        // Llama a la versión sobrecargada del método
        generarBoleta(pedido, nombreArchivoAutomatico);
    }

    /**
     * Versión 2 (Sobrecarga): Genera la boleta con un nombre de archivo específico.
     */
    public static void generarBoleta(Pedido pedido, String nombreArchivo) {
        // Crea una carpeta 'boletas_pdf' en la raíz del proyecto si no existe
        File dir = new File("boletas_pdf");
        if (!dir.exists()) {
            dir.mkdirs();
        }

        File archivoPDF = new File(dir, nombreArchivo);

        try {
            // Inicializar el escritor y el documento PDF
            PdfWriter writer = new PdfWriter(archivoPDF.getAbsolutePath());
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            // Añadir el Encabezado
            document.add(new Paragraph("MOYI MARKET").setTextAlignment(TextAlignment.CENTER).setBold().setFontSize(20));
            document.add(new Paragraph("Boleta de Venta").setTextAlignment(TextAlignment.CENTER).setFontSize(16));
            document.add(new Paragraph("Fecha: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"))).setTextAlignment(TextAlignment.CENTER));
            // CORRECCIÓN: Tu clase 'Pedido' no guarda quién es el Vendedor, así que se omite esa línea.
            document.add(new Paragraph("Pedido N°: " + pedido.getIdPedido()).setTextAlignment(TextAlignment.CENTER));
            document.add(new Paragraph("\n")); // Espacio

            // Crear y llenar la tabla de productos
            Table tabla = new Table(UnitValue.createPercentArray(new float[]{4, 1, 2, 2}));
            tabla.setWidth(UnitValue.createPercentValue(100));
            
            // Encabezados de la tabla
            tabla.addHeaderCell(new Cell().add(new Paragraph("Producto").setBold()));
            tabla.addHeaderCell(new Cell().add(new Paragraph("Cant.").setBold()).setTextAlignment(TextAlignment.CENTER));
            tabla.addHeaderCell(new Cell().add(new Paragraph("P. Unit.").setBold()).setTextAlignment(TextAlignment.RIGHT));
            tabla.addHeaderCell(new Cell().add(new Paragraph("Subtotal").setBold()).setTextAlignment(TextAlignment.RIGHT));
            
            // CORRECCIÓN: Se usa 'DetallePedido' en lugar de 'LineaVenta'
            for (DetallePedido linea : pedido.getDetalles()) {
                tabla.addCell(new Cell().add(new Paragraph(linea.getProducto().getNombre())));
                tabla.addCell(new Cell().add(new Paragraph(String.valueOf(linea.getCantidad()))).setTextAlignment(TextAlignment.CENTER));
                // CORRECCIÓN: Se usa 'getPrecioUnitario()' del detalle
                tabla.addCell(new Cell().add(new Paragraph(String.format("S/ %.2f", linea.getPrecioUnitario()))).setTextAlignment(TextAlignment.RIGHT));
                tabla.addCell(new Cell().add(new Paragraph(String.format("S/ %.2f", linea.getSubtotal()))).setTextAlignment(TextAlignment.RIGHT));
            }
            document.add(tabla);
            
            // Añadir el Total y pie de página
            document.add(new Paragraph("\n"));
            document.add(new Paragraph(String.format("Total a Pagar: S/ %.2f", pedido.getTotal())).setTextAlignment(TextAlignment.RIGHT).setBold().setFontSize(18));
            document.add(new Paragraph("\n\nGracias por su compra").setTextAlignment(TextAlignment.CENTER));
            
            // Cerrar el documento
            document.close();
            
            // Abrir el archivo generado
            int opcion = JOptionPane.showConfirmDialog(null, "Boleta PDF generada exitosamente: " + nombreArchivo + "\n¿Desea abrirla ahora?", "Venta Finalizada", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE);
            if (opcion == JOptionPane.YES_OPTION && Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(archivoPDF);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al generar la boleta PDF: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}