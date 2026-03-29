/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author Marco
 */
public class GenerarPDF {

    public static void crearCotizacion(List<Cotizacion> lista, boolean aplicarIVA) {
        double subtotal = 0;
        try {

            Document doc = new Document();
            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("cotizacion.pdf"));

            doc.open();

            Image fondo = Image.getInstance(
                    GenerarPDF.class.getResource("/img/Cot.jpeg")
            );
            fondo.setAbsolutePosition(0, 0);
            fondo.scaleToFit(595, 842);
            doc.add(fondo);

            PdfContentByte cb = writer.getDirectContent();
            int valY = 510;

            BaseFont bf = BaseFont.createFont(BaseFont.HELVETICA, BaseFont.CP1252, false);

            LocalDate fecha = LocalDate.now();

            int dia = fecha.getDayOfMonth();
            int mes = fecha.getMonthValue();
            int anio = fecha.getYear();
//Cliente
            if (!lista.isEmpty()) {
                String cliente = lista.get(0).getN_cliente();

                cb.beginText();
                cb.setFontAndSize(bf, 12);
                cb.setTextMatrix(130, 590);
                cb.showText(cliente);

                // Día
                cb.setTextMatrix(470, 660); // ajusta coordenadas
                cb.showText("" + dia);

// Mes
                cb.setTextMatrix(500, 660);
                cb.showText("" + mes);

// Año
                cb.setTextMatrix(530, 660);
                cb.showText("" + anio);

                cb.endText();
            }
            for (Cotizacion item : lista) {

                cb.beginText();

                cb.setFontAndSize(bf, 12);

                // Cantidad
                cb.setTextMatrix(59, valY);
                cb.showText(String.valueOf(item.getCantidad()));

                // Precio
                cb.setTextMatrix(415, valY);
                cb.showText("$" + item.getPrecio_unitario());

                // Importe
                double importe = item.getCantidad() * item.getPrecio_unitario();
                cb.setTextMatrix(480, valY);
                cb.showText("$" + importe);

                subtotal += importe;

                // Descripción
                cb.setFontAndSize(bf, 12);
                cb.setTextMatrix(100, valY);
                cb.showText(item.getDescripcion());

                cb.endText();

                valY -= 20;
            }

            double iva = aplicarIVA ? subtotal * 0.16 : 0;
            double total = subtotal + iva;

        

            cb.beginText();
            cb.setFontAndSize(bf, 12);
            //Sub total texto
            cb.setTextMatrix(405, 125);
            cb.showText("SUB TOTAL: ");

            //Sub total precio                
            cb.setTextMatrix(480, 125);
            cb.showText("$" + String.format("%.2f", subtotal));

            // IVA TEXTO
            cb.setTextMatrix(405, 105);
            cb.showText(aplicarIVA ? "IVA (16%): " : "IVA (0%): ");

// IVA VALOR
            cb.setTextMatrix(480, 105);
            cb.showText("$" + String.format("%.2f", iva));

            //separador
            cb.setTextMatrix(480, 100);
            cb.showText("____________");

            //Total texto
            cb.setTextMatrix(405, 80);
            cb.showText("Total: ");

            //Total monto
            cb.setTextMatrix(480, 80);
            cb.showText("$" + String.format("%.2f", total));

            cb.endText();

            doc.close();
            //

            Desktop.getDesktop().open(new File("cotizacion.pdf"));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
