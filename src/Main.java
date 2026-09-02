import vista.VentanaCine;

import javax.swing.*;

public class Main {

public static void main(String[] args) {

    try{
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

        } catch (Exception ignore) {}

        SwingUtilities.invokeLater(()->{

            VentanaCine ventana=new VentanaCine();
            ventana.setVisible(true);


        });

    

    }


}
