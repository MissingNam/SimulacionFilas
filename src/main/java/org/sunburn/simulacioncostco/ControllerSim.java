package org.sunburn.simulacioncostco;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class ControllerSim {

    public void launchSimUnic()
    {
        FilaUStarter fl =  new FilaUStarter(60000,1000);
        try
        {
            fl.start(new Stage());
        }  catch(IOException e){
            e.printStackTrace();
        }
    }


    public void launchSimMult()
    {


    }
}
