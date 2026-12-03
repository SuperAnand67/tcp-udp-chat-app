package com.axiroren.controller;

import com.axiroren.model.ConnectionConfig;
import com.axiroren.service.ConnectionService;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class ChatController {

    private ConnectionConfig config = new ConnectionConfig();

    @FXML
    private Text ipAddr;

    @FXML
    private VBox messageContainer;

    @FXML
    private TextField msgField;

    @FXML
    private Text netMode;

    @FXML
    private Text portNo;

    @FXML
    private Label userName;

    public void initialize(ConnectionConfig config){
        this.config = config;
    }

    @FXML
    void handleSend(ActionEvent event) {

        ConnectionService service = new ConnectionService(config);

        String msg = msgField.getText();

        Label sendLabel = new Label(msg);

        messageContainer.getChildren().add(sendLabel);

        msgField.clear();

        String recieveMsg = "recieved";

        Label recieveLabel = new Label(recieveMsg);
        recieveLabel.setAlignment(Pos.CENTER_RIGHT);
        recieveLabel.setPrefWidth(600);

        messageContainer.getChildren().add(recieveLabel);
    }

}
