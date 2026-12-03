package com.axiroren.controller;

import java.io.IOException;

import com.axiroren.ScreenLoader;
import com.axiroren.model.ConnectionConfig;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PopupController {

    private ConnectionConfig config = new ConnectionConfig();
    
    public void setConfig(ConnectionConfig config){
        this.config = config;
    }

    @FXML
    private TextField ipAddrField;

    @FXML
    private Button cancelButton;

    @FXML
    private Button confimButton;

    @FXML
    private void handleIpConfirm(ActionEvent event) throws IOException {
        String ip = ipAddrField.getText();

        config.setIpAddr(ip);

        System.out.println("Connecting to : " + ip);

        FXMLLoader loader = ScreenLoader.load("chat-screen.fxml");

        Parent root = loader.load();

        ChatController controller = loader.getController();

        controller.initialize(config);

        Scene scene = new Scene(root);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.setTitle("Chat Screen");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.show();
    }

    @FXML
    void handleCancel(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.close();
    }


}
