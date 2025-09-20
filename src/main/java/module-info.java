module org.sunburn.simulacioncostco {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens org.sunburn.simulacioncostco to javafx.fxml;
    exports org.sunburn.simulacioncostco;
}