package org.sunburn.simulacioncostco;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class ControllerSim {

    @FXML
    TextField simTime;
    @FXML
    TextField simSpeed;

    // esta clase lanza las simulacion segun lo especificado en la pantalla de inicio


    public void launchSimUnic()
    {
        double t = Long.parseLong(simTime.getText());
        long tick = Long.parseLong(simSpeed.getText());


        t = (t*60)/0.5; // transformarlo a milisegundos

        t *= tick;


        FilaUStarter fl =  new FilaUStarter(t,tick);
        try
        {
            fl.start(new Stage());
        }  catch(IOException e){
            e.printStackTrace();
        }
    }

    public void launchSimMult()
    {
        long t = Long.parseLong(simTime.getText());
        long tick = Long.parseLong(simSpeed.getText());


        FilaMStarter fl =  new FilaMStarter(t,tick);
        try
        {
            fl.start(new Stage());
        }  catch(IOException e){
            e.printStackTrace();
        }

    }
}
