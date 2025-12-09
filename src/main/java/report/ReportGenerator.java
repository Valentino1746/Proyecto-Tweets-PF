/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package report;

import model.Tweet;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ReportGenerator {

    public void guardarTweetsLimpios(List<Tweet> tweets, String rutaSalida) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaSalida))) {

            for (Tweet t : tweets) {
                bw.write(t.toString());
                bw.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void guardarResumenEstadisticas(String resumen, String rutaSalida) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaSalida))) {

            bw.write(resumen);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


