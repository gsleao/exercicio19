package Exercicio19;


import javax.swing.JOptionPane;

public class Exercicio19 {

    public static void main(String[] args) {
        int n = Integer.parseInt(JOptionPane.showInputDialog( "insira o numero de vezes: "));
            String frase=JOptionPane.showInputDialog("Digite a frase:");
            
    int i=0;
     while (i < n){
     JOptionPane.showMessageDialog(null, "frase :" + frase);
     i++;
        }
    }
}
