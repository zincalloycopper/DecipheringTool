
import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import org.knowm.xchart.*;
import org.knowm.xchart.internal.chartpart.Cursor;
import org.knowm.xchart.style.Styler;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //String[] tetras= new String[Math.powExact(26,4)]; //The number of tetragrams in english is 26^4, or 456976
        GUIHandler GUI = new GUIHandler();

        GUI.setDefaultCloseOperation(3);
        //GUI.setForeground(Color.WHITE);
        GUI.setBackground(Color.BLACK);
        GUI.pack();
        GUI.setVisible(true);
        GUI.setExtendedState(Frame.MAXIMIZED_BOTH);
        Scanner UIS = new Scanner(System.in);
        /*HashFunction Hash = new HashFunction();
        String Text = UIS.nextLine();
        Hash.SetTetra(Text);
        int index = Hash.getB26Val();
        System.out.println(index);
        tetras[index] = Text;
        System.out.println(tetras[index]);

        */
        //CorpusCreator CC = new CorpusCreator();
        //CC.CreateTetraCorpus();
        //CC.CreateMonoCorpus();


/*
        String CipherText = GUI.Ciphertext;
        LinguisticDataManager LDM = new LinguisticDataManager(GUI.DB);
        LDM.FetchData(CipherText);
        DecryptionParent DP = new DecryptionParent(CipherText,GUI.DB,LDM.IOCs);
        MonoAlphabeticDecryptor MD = new MonoAlphabeticDecryptor(CipherText, GUI.DB,LDM.IOCs);
*/


/*
        XYSeries Fitnesses = new XYSeries("Fitness");
        XYSeries Iterations = new XYSeries("Iterations");
     for(int i =0; i< MD.Indexes.size();i++){
         Fitnesses.add(MD.Indexes.get(i), MD.BestFitnesses.get(i));
         System.out.println(MD.Indexes.get(i)+" "+ MD.BestFitnesses.get(i));
         //Iterations.add(MD.BestFitnesses.get(i), MD.Indexes.get(i));

     }

XYSeriesCollection Dataset = new XYSeriesCollection();
Dataset.addSeries(Fitnesses);
Dataset.addSeries(Iterations);


JFreeChart Chart = ChartFactory.createXYLineChart("Iterations vs fitness","Iterations","Fitness",Dataset);
ChartFrame Frame = new ChartFrame("Trace of Hill climber",Chart);

Frame.pack();
Frame.setDefaultCloseOperation(Frame.EXIT_ON_CLOSE);
//Frame.setVisible(true);
    }*/
    }
}

