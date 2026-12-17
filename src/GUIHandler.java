import org.knowm.xchart.CategoryChart;
import org.knowm.xchart.CategoryChartBuilder;
import org.knowm.xchart.XChartPanel;
import org.knowm.xchart.style.Styler;

import javax.swing.*;
import javax.swing.text.DefaultCaret;
import  java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import java.util.Timer;
import java.util.concurrent.ExecutionException;

public class GUIHandler extends JFrame {
    private String plaintext = "";
    public String Decrypt( Database DB, String Ciphertext, LinguisticDataManager LDM){
        PolyalphabeticDecryptor PD = new PolyalphabeticDecryptor(Ciphertext,DB,LDM.IOCs,LDM.Period);
        return PD.Plaintext;
    };
double[] RealFrequencies;
double[] CiphertextFrequencies;
    public String Ciphertext;
double[] YAxisInts = {1.0,2.0,3.0,4.0,5.0,6.0,7.0,8.0,9.0,10.0,11.0,12.0,13.0,14.0,15.0,16.0,17.0,18.0,19.0,20.0,21.0,22.0,23.0,24.0,25.0,26.0};
CategoryChart MonoChart = new CategoryChartBuilder().width(600).height(300).xAxisTitle("Letter").yAxisTitle("Frequency").build();

    JPanel Frame2,Frame3,Frame4,Frame6;
    XChartPanel Frame1,Frame5;
    JTextArea DataLabel, InfoLabel,CipherTextLabel,PlainTextLabel,CipherTypeLabel;
    JTextField CipherTextField;
    JButton Submit;
    Database DB = new Database();
    public GUIHandler(){

setLayout(new java.awt.GridLayout(2,3));

    Frame2 = new  JPanel(new BorderLayout());

    Frame3 = new JPanel(new BorderLayout());
    Frame4 = new JPanel(new BorderLayout());
    Frame5 = new XChartPanel<>(MonoChart);
    Frame6 = new JPanel(new BorderLayout());
        Frame2.setBackground(Color.BLACK);
        Frame3.setBackground(Color.BLACK);
        Frame4.setBackground(Color.BLACK);
        Frame5.setBackground(Color.BLACK);
        Frame6.setBackground(Color.BLACK);

        Submit = new JButton("Submit Ciphertext");
        event InputEvent = new event();
        Submit.addActionListener(InputEvent);
        Frame2.add(Submit, BorderLayout.NORTH);

        CipherTextField = new JTextField();
        CipherTextField.setPreferredSize(new Dimension(200,20));
        Frame2.add(CipherTextField,BorderLayout.AFTER_LAST_LINE);
        CipherTextLabel = new JTextArea("");
        Frame2.add(new JScrollPane(CipherTextLabel),BorderLayout.CENTER);
        CipherTypeLabel = new JTextArea("");
        DataLabel = new JTextArea("");
        InfoLabel = new JTextArea("");
        PlainTextLabel = new JTextArea("");
        Frame3.add(CipherTypeLabel, BorderLayout.NORTH);
        Frame4.add(new JScrollPane(DataLabel),BorderLayout.CENTER);
        Frame3.add(new JScrollPane(InfoLabel),BorderLayout.CENTER);
        Frame6.add(new JScrollPane(PlainTextLabel),BorderLayout.CENTER);

     add(Frame2);
     add(Frame3);
     add(Frame4);
     add(Frame5);
     add(Frame6);
     //Formatting
DataLabel.setForeground(Color.GREEN);
DataLabel.setBackground(Color.BLACK);
DataLabel.setLineWrap(true);
DataLabel.setWrapStyleWord(true);
        CipherTextLabel.setForeground(Color.GREEN);
        CipherTextLabel.setWrapStyleWord(true);
        CipherTextLabel.setLineWrap(true);
        CipherTextLabel.setBackground(Color.BLACK);
        CipherTypeLabel.setForeground(Color.GREEN);
        CipherTypeLabel.setBackground(Color.BLACK);
        CipherTypeLabel.setLineWrap(true);
        CipherTypeLabel.setWrapStyleWord(true);
        InfoLabel.setForeground(Color.GREEN);
        InfoLabel.setBackground(Color.BLACK);
        InfoLabel.setLineWrap(true);
        InfoLabel.setWrapStyleWord(true);
        PlainTextLabel.setForeground(Color.GREEN);
        PlainTextLabel.setWrapStyleWord(true);
        PlainTextLabel.setLineWrap(true);
        PlainTextLabel.setBackground(Color.BLACK);
        DefaultCaret caret = (DefaultCaret) PlainTextLabel.getCaret();
        caret.setUpdatePolicy(DefaultCaret.NEVER_UPDATE);
MonoChart.getStyler().setChartBackgroundColor(Color.BLACK);
MonoChart.getStyler().setPlotBackgroundColor(Color.BLACK);
       MonoChart.getStyler().setPlotGridLinesColor(Color.GREEN);
        MonoChart.getStyler().setChartBackgroundColor(Color.black);
        MonoChart.getStyler().setChartFontColor(Color.GREEN);
        MonoChart.getStyler().setAxisTickLabelsColor(Color.GREEN);
        MonoChart.getStyler().setLegendBackgroundColor(Color.black);
        MonoChart.getStyler().setToolTipBackgroundColor(Color.black);
        Frame5.setToolTipsEnabled(true);

    }

    public class event implements ActionListener{
        @Override

        public void actionPerformed(ActionEvent InputEvent) {

            RealFrequencies = DB.FetchMonos();
            StringHandler SHandler = new StringHandler();
            Ciphertext = CipherTextField.getText();
            String Censor = "#";
            PlainTextLabel.setText(Censor.repeat(Ciphertext.length()));
            GUIHandler Instance = GUIHandler.this;
            LinguisticDataManager LDM = new LinguisticDataManager(Instance.DB);
            LDM.FetchData(Ciphertext);
            DecryptionParent DP = new DecryptionParent(Ciphertext,Instance.DB,LDM.IOCs);
            MonoAlphabeticDecryptor MD = new MonoAlphabeticDecryptor(Ciphertext, Instance.DB,LDM.IOCs);
            SHandler.setCipherText(Ciphertext);
            CipherTextLabel.setText(Ciphertext);


            CiphertextFrequencies = SHandler.getLocalMonogramFrequencies();
            for(int i = 0; i < CiphertextFrequencies.length;i++){
                CiphertextFrequencies[i] /=Ciphertext.length();
            }
            System.out.println(Arrays.toString(RealFrequencies));
            System.out.println(Arrays.toString(CiphertextFrequencies));
try {
    MonoChart.updateCategorySeries("Real Values",YAxisInts,RealFrequencies,null);
    MonoChart.updateCategorySeries("Ciphertext Frequencies",YAxisInts,CiphertextFrequencies,null);

}catch(Exception e){
    System.out.println(e);
    MonoChart.addSeries("Real Values", YAxisInts, RealFrequencies);
    MonoChart.addSeries("Ciphertext Frequencies", YAxisInts, CiphertextFrequencies);
}

            long starTime = System.currentTimeMillis();
            if (LDM.IOC>=(1.5/26)&& LDM.TetraFitness<-50) {
                CipherTypeLabel.setText("Monoalphabetic substitution");
                InfoLabel.setText("This cipher is a monoalphabetic substitution cipher, this means that each letter is changed in the same way, called a 'shift' we know this from our data because the index of coincidence is close to english, which has an index of coincidence of 1.75/26(0.0673076923) you can see this to the right, the IOC is "+LDM.IOC+" which is close to the value of ~0.067. We can use our graph on the bottom left to perform frequency analysis on the text, the blue bars are the value that letter should be and the yellow bars are the value the letter is to perform a basic frequency analysis we simply match the bars to each other to get our shift-try this yourself! \n The program handles this slightly differently, using a heuristic known as tetragram fitness which shows mathematically how close to english text, our ciphertext is, English text has a fitness of around -9.8 and gibberish has a tetragram fitness of about -80->-100 but varies significantly, this is then used to perform a generalised hill climbing attack where the program 'decrypts' the ciphertext with a random key, takes the fitness of this 'decrypted' text and should it be better it saves the key as the best key before swapping random letters. and discarding any keys which are worse but keeping any which are better.");
                DataLabel.setText(" Monogram fitness of "+LDM.MonoFitness+"\n"+"Tetragram fitness of "+LDM.TetraFitness+"\n Index of coincidence: "+LDM.IOC);
                CategoryChart IndexChart = new CategoryChartBuilder().width(600).height(400).title("Index of coincidence curve").xAxisTitle("period").yAxisTitle("Index of coincidence").build();
                IndexChart.getStyler().setYAxisMin(1.0/26.0);
                IndexChart.getStyler().setPlotBackgroundColor(Color.black);
                IndexChart.getStyler().setPlotGridLinesColor(Color.GREEN);
                IndexChart.getStyler().setChartBackgroundColor(Color.black);
                IndexChart.getStyler().setChartFontColor(Color.GREEN);
                IndexChart.getStyler().setAxisTickLabelsColor(Color.GREEN);
                IndexChart.getStyler().setLegendBackgroundColor(Color.black);
                Frame1 = new XChartPanel<>(IndexChart);
                add(Frame1);
                SwingWorker<String,Void> MDWorker = new SwingWorker<String, Void>() {
                    @Override
                    protected String doInBackground() throws Exception {
                        return MD.DecryptCipher();
                    }

                    @Override
                    protected void done() {
                        try{
                            plaintext = get();
                            System.out.println(plaintext);
                            //Animations stuff
                            final int i[] ={0};
                            javax.swing.Timer timer = new javax.swing.Timer(5, e->{

                                PlainTextLabel.setText(plaintext.substring(0,i[0])+Censor.repeat(plaintext.length()-i[0]));
                                i[0]++;

                                if(i[0]>=plaintext.length()+1){
                                    ((javax.swing.Timer)e.getSource()).stop();
                                }
                            });
                            timer.start();
                        } catch (Exception e) {
                            System.out.println("ERROR!!");
                        }
                    }
                };
                MDWorker.execute();
                System.out.println(plaintext);
            }
            else if (LDM.IOC<=(1.5/26)&&LDM.TetraFitness<-50) {
                double[] nums = new double[50];
                for(int i =1; i <51; i++){
                    nums[i-1]=i;
                }
                double[] tempIoCs = new double[50];
                for(int i  = 0; i < LDM.IOCs.length;i++){
                    tempIoCs[i] = LDM.IOCs[i];
                }

                DataLabel.setText("indexes of coincidence "+Arrays.toString(LDM.IOCs)+"\n"+" Monogram fitness of "+LDM.MonoFitness+"\n"+"Tetragram fitness of "+LDM.TetraFitness+"\n Index of coincidence: "+LDM.IOC);
                //Graph creation and customisation
                CategoryChart IndexChart = new CategoryChartBuilder().width(600).height(400).title("Index of coincidence curve").xAxisTitle("period").yAxisTitle("Index of coincidence").build();
                IndexChart.getStyler().setLegendPosition(Styler.LegendPosition.OutsideE);
                IndexChart.addSeries("Index of coincidence", nums, tempIoCs);
                IndexChart.getStyler().setYAxisMin(1.0/26.0);
                IndexChart.getStyler().setPlotBackgroundColor(Color.BLACK);
                IndexChart.getStyler().setPlotGridLinesColor(Color.GREEN);
                IndexChart.getStyler().setChartBackgroundColor(Color.black);
                IndexChart.getStyler().setChartFontColor(Color.GREEN);
                IndexChart.getStyler().setAxisTickLabelsColor(Color.GREEN);
                IndexChart.getStyler().setLegendBackgroundColor(Color.black);
              IndexChart.getStyler().setToolTipBackgroundColor(Color.black);

                Frame1 = new XChartPanel<>(IndexChart);
                Frame1.setToolTipsEnabled(true);

                add(Frame1);
               CipherTypeLabel.setText("POLYALPHABETIC SUBSTITUTION");
               InfoLabel.setText("EXPLANATION OF POLYALPHABETIC CIPHERS HERE");
               Instance.setForeground(Color.GREEN);
               Instance.setBackground(Color.BLACK);


                //PlainTextLabel.setText("Decrypting, please hold. . .");
                //Thread stuff:
SwingWorker<String,Void> DecryptWorker = new SwingWorker<String, Void>() {
    @Override
    protected String doInBackground() throws Exception {
        return Decrypt(Instance.DB,Instance.Ciphertext,LDM);
    }

    @Override
    protected void done() {
        try{

            plaintext = get();
            System.out.println(plaintext);
            final int i[] ={0};
            javax.swing.Timer timer = new javax.swing.Timer(5, e->{

                PlainTextLabel.setText(plaintext.substring(0,i[0])+Censor.repeat(plaintext.length()-i[0]));
            i[0]++;

            if(i[0]>=plaintext.length()+1){
                ((javax.swing.Timer)e.getSource()).stop();
            }
            });
            timer.start();
        } catch (Exception e) {
           System.out.println(e);
        }
    }
};
DecryptWorker.execute();


                //for(int i =1; i< LDM.IOCs.length+1;i++){
                //IoCs.add(i,LDM.IOCs[i-1]);
                //}

            } else{
                CipherTypeLabel.setText(" ///NOT A SUBSTITUTION CIPHER");
                InfoLabel.setText("This is not a substitution cipher that this program can solve. it is likely either not a cipher or a transposition cipher, if you are seeing this message and know that it IS in fact, a substitution based cipher then please ensure any padding characters are removed from the text and try again");
            }
            long endTime = System.currentTimeMillis();

            System.out.println(endTime-starTime);
            System.out.println(plaintext);
            Instance.pack();
            Instance.setExtendedState(MAXIMIZED_BOTH);
        }

    }
}
