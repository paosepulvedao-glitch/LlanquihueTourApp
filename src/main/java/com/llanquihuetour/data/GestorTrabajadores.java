package com.llanquihuetour.data;

import com.llanquihuetour.model.Trabajadores;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * Clase encargada de leer los datos de los trabajadores desde un archivo Excel (.xlsx)
 * y convertirlos en objetos {@link Trabajadores}.
 * Columnas esperadas (fila 1 = encabezados): nombre, idioma, cargo, edad, sueldo
 */
public class GestorTrabajadores {

    public ArrayList<Trabajadores> cargarTrabajadores(Path rutaExcel) throws IOException {

        ArrayList<Trabajadores> listaDeTrabajadores = new ArrayList<>();
        DataFormatter formato = new DataFormatter();

        try (InputStream entrada = Files.newInputStream(rutaExcel);
             Workbook libro = WorkbookFactory.create(entrada)) {

            Sheet hoja = libro.getSheetAt(0);

            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila == null) {
                    continue;
                }

                try {
                    String nombre = formato.formatCellValue(fila.getCell(0)).trim();
                    String idioma = formato.formatCellValue(fila.getCell(1)).trim();
                    String cargo = formato.formatCellValue(fila.getCell(2)).trim();
                    int edad = Integer.parseInt(formato.formatCellValue(fila.getCell(3)).trim());
                    int sueldo = Integer.parseInt(formato.formatCellValue(fila.getCell(4)).trim());

                    listaDeTrabajadores.add(new Trabajadores(nombre, idioma, cargo, edad, sueldo));
                } catch (IllegalArgumentException e) {
                    System.err.println("Se omite la fila " + (i + 1) + ": " + e.getMessage());
                }
            }
        }

        return listaDeTrabajadores;}

    }