import org.knowm.xchart.CategoryChart;
import org.knowm.xchart.CategoryChartBuilder;
import org.knowm.xchart.XChartPanel;
import org.knowm.xchart.style.Styler;

import javax.swing.*;
import  java.awt.*;
import java.awt.event.*;
public class GUIHandler extends JFrame {
    public String Decrypt( Database DB, String Ciphertext, LinguisticDataManager LDM){
        PolyalphabeticDecryptor PD = new PolyalphabeticDecryptor(Ciphertext,DB,LDM.IOCs,LDM.Period);
        return PD.Plaintext;
    };
    void Decryptor(final Database DB, final  String Ciphertext, final LinguisticDataManager LDM){
        Thread t  = new Thread(()->Decrypt(DB,Ciphertext,LDM));
        t.start();
    }
    public String Ciphertext;

    JPanel Frame2,Frame3,Frame4,Frame5,Frame6;
    XChartPanel Frame1;
    JLabel DataLabel, InfoLabel,CipherTextLabel,PlainTextLabel,CipherTypeLabel;
    JTextField CipherTextField;
    JButton Submit;
    Database DB = new Database();
    public GUIHandler(){

setLayout(new java.awt.GridLayout(2,3));

    Frame2 = new  JPanel();

    Frame3 = new JPanel();
    Frame4 = new JPanel();
    Frame5 = new JPanel();
    Frame6 = new JPanel();
        Frame2.setBackground(Color.BLACK);
        Frame3.setBackground(Color.BLACK);
        Frame4.setBackground(Color.BLACK);
        Frame5.setBackground(Color.BLACK);
        Frame6.setBackground(Color.BLACK);

        Submit = new JButton("Submit Ciphertext");
        event InputEvent = new event();
        Submit.addActionListener(InputEvent);
        Frame2.add(Submit);

        CipherTextField = new JTextField();
        CipherTextField.setPreferredSize(new Dimension(200,20));
        Frame2.add(CipherTextField);
        CipherTextLabel = new JLabel("");
        Frame2.add(CipherTextLabel);
        CipherTypeLabel = new JLabel("");
        DataLabel = new JLabel("");
        InfoLabel = new JLabel("");
        PlainTextLabel = new JLabel("");
        Frame3.add(CipherTypeLabel);
        Frame4.add(DataLabel);
        Frame3.add(InfoLabel);
        Frame6.add(PlainTextLabel);
     add(Frame2);
     add(Frame3);
     add(Frame4);
     add(Frame5);
     add(Frame6);
DataLabel.setForeground(Color.WHITE);
        CipherTextLabel.setForeground(Color.WHITE);
        CipherTypeLabel.setForeground(Color.WHITE);
        InfoLabel.setForeground(Color.WHITE);
        PlainTextLabel.setForeground(Color.WHITE);



    }

    public class event implements ActionListener{
        @Override

        public void actionPerformed(ActionEvent InputEvent) {
            StringHandler SHandler = new StringHandler();
            Ciphertext = CipherTextField.getText();
            String Censor = "#";
            PlainTextLabel.setText(Censor.repeat(Ciphertext.length()));
            GUIHandler Instance = GUIHandler.this;
            LinguisticDataManager LDM = new LinguisticDataManager(Instance.DB);
            LDM.FetchData(Ciphertext);
            DecryptionParent DP = new DecryptionParent(Ciphertext,Instance.DB,LDM.IOCs);
            MonoAlphabeticDecryptor MD = new MonoAlphabeticDecryptor(Ciphertext, Instance.DB,LDM.IOCs);
            CipherTextLabel.setText(Ciphertext);


            String plaintext = "";
            long starTime = System.currentTimeMillis();
            if (LDM.IOC>=(1.5/26)&& LDM.TetraFitness<-50) {
                plaintext = MD.DecryptCipher();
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
                //Graph creation and customisation
                CategoryChart IndexChart = new CategoryChartBuilder().width(600).height(600).title("Index of coincidence curve").xAxisTitle("period").yAxisTitle("Index of coincidence").build();
                IndexChart.getStyler().setLegendPosition(Styler.LegendPosition.OutsideE);
                IndexChart.addSeries("Index of coincidence", nums, tempIoCs);
                IndexChart.getStyler().setYAxisMin(1.0/26.0);
                IndexChart.getStyler().setPlotBackgroundColor(Color.BLACK);
                IndexChart.getStyler().setPlotGridLinesColor(Color.white);
                IndexChart.getStyler().setChartBackgroundColor(Color.black);
                IndexChart.getStyler().setChartFontColor(Color.white);
                IndexChart.getStyler().setAxisTickLabelsColor(Color.white);
                IndexChart.getStyler().setLegendBackgroundColor(Color.black);
                Frame1 = new XChartPanel<>(IndexChart);
                add(Frame1);
               CipherTypeLabel.setText("POLYALPHABETIC SUBSTITUTION CIPHER");
               Instance.setForeground(Color.WHITE);
               Instance.setBackground(Color.BLACK);
       Instance.pack();

                PlainTextLabel.setText(Decrypt(DB,Instance.Ciphertext,LDM));

                //for(int i =1; i< LDM.IOCs.length+1;i++){
                //IoCs.add(i,LDM.IOCs[i-1]);
                //}

            } else{
                CipherTypeLabel.setText(" ///NOT A SUBSTITUTION CIPHER");
            }
            long endTime = System.currentTimeMillis();

            System.out.println(endTime-starTime);
            System.out.println(plaintext);
        }

    }
}
