import java.util.Arrays;
import java.util.Random;

public class PolyalphabeticDecryptor extends DecryptionParent {
    Database DB;
    double[] IoCs;
    StringHandler Shandler = new StringHandler();
    Random Rnd = new Random();
    private MonoAlphabeticDecryptor MD;
    PolyalphabeticDecryptor(String Ciphertext, Database DB, double[] IoCs, int period) {//loads all the start data into the program
     super(Ciphertext,DB,IoCs);
     Shandler.setCipherText(Ciphertext);
     this.DB= DB;
     this.IoCs = IoCs;
     this.period = period;
        FitnessManager Fmanager = new FitnessManager(DB);
        Plaintext = DecryptCipher(Shandler.GetCiphertext());
         MD = new MonoAlphabeticDecryptor(Ciphertext,DB,IoCs);
//fetches the start data from the parent class.

    }

    private int period = super.period;
    public String Plaintext;

    private String DecryptCipher(String Ciphertext) {
        System.out.println("Commencing PolyAlphabetic substitution cipher, please hold");
         FManager.SetTetraFitness(Ciphertext,Shandler.getLocalTetragramFrequencies());
         double bestFitness = FManager.GetTetraFitness();;
        String[] slices = new String[period];
        StringBuilder Slicer = new StringBuilder();
     char[][] StartingKey = new char[period][super.StartKey.length];
     //creates a starting key
     for(int i = 0; i< period;i++){
         StartingKey[i] =Arrays.copyOf( super.StartKey,super.StartKey.length);
     }
        for (int S = 0; S < slices.length; S++) {
            for (int L = 0; L < Ciphertext.length(); L++) {
                if (L % period == S) {
                    Slicer.append(Ciphertext.charAt(L));
                }
            }
            String Plaintext;

        }
        //initalise pre-loop variables
        char[][] BestKey = Arrays.copyOf(StartingKey, StartingKey.length);
double ParentFitness = 0;
        double ChildFitness = 0;
        String TempCipher = Ciphertext;
//master loop to decrypt the whole ciphertext
        for (int n = 0; n < ((1000000/Ciphertext.length()) * ((period) * (period))); n++) {
            for (int i = 0; i < period; i++) {
            StartingKey[i] = RandomiseAlphabet(StartingKey[i]);
            TempCipher= DecryptWithKey(StartingKey,Ciphertext);
            ParentFitness = getTetraFitness(TempCipher);
            //sub loop to "decrypt" each key
            for(int N = 0;N<1000;N++){
                char[][] Key = Arrays.stream(StartingKey).map(char[]::clone).toArray(char[][]::new);
                Key[i] = SwapChars(Key[i]);
                String ChildCipher = DecryptWithKey(Key,Ciphertext);
                ChildFitness = getTetraFitness(ChildCipher);

                if(ChildFitness>ParentFitness){
                    StartingKey = Key;
                    ParentFitness = ChildFitness;
                    TempCipher = ChildCipher;
                    N=0;
                }
                if(ChildFitness>bestFitness){
                    bestFitness = ChildFitness;
                    BestKey = Key;
                    System.out.println(Arrays.deepToString(BestKey));
                    System.out.println(bestFitness);
                    if(bestFitness>-9.84){
                        System.out.println(BestKey.toString());
                        Plaintext = DecryptWithKey(BestKey,Ciphertext);
                        System.out.println(Arrays.deepToString(BestKey));
                        return Plaintext;
                    }


                    n= 0;
                }

            }


            }
            //System.out.print(n);
        }
        Plaintext = DecryptWithKey(BestKey,Ciphertext);
        return Plaintext;
    }
    private char[] RandomiseAlphabet(char[] Alpha){
        //randomise the key
        for(int i = Alpha.length-1; i >0;i--){
            char Temp1 = Alpha[i];

            int J = Rnd.nextInt(i+1);
            Alpha[i] = Alpha[J];
            Alpha[J] = Temp1;
        }
        return Alpha;
    }
    private char[] SwapChars(char[] Key){
        //swap two characters in a key
        int index = Rnd.nextInt(Key.length);
        int Swapped = Rnd.nextInt(Key.length);
        char A = Key[index];
        char B = Key[Swapped];
        Key[index] = B;
        Key[Swapped] = A;
        return Key;
    }
    private String DecryptWithKey(char[][] Key, String CipherText){//decrypt the ciphertext with a given key
      char[] Temp = CipherText.toCharArray();

        for(int i = 0;i< Temp.length;i++){
 int alphabet = i%period;
 Temp[i] = Key[alphabet][Temp[i]-'A'];
        }
       // System.out.println(String.valueOf(Temp));
return String.valueOf(Temp);
    }
}