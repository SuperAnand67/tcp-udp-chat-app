package com.axiroren.controller;

import com.axiroren.model.ConnectionConfig;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class PopupController {

    private ConnectionConfig config;

    public void setConfig(ConnectionConfig config){
        this.config = config;
    }

    @FXML
    private TextField ipAddrField;

    @FXML
    private void handleIpConfirm() {
        String ip = ipAddrField.getText();

        config.setIpAddr(ip);

        System.out.println("Connecting to : " + ip);

        Stage stage = (Stage) ipAddrField.getScene().getWindow();

        stage.close();
    }

}
