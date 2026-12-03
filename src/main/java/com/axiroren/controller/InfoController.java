package com.axiroren.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class InfoController {

    @FXML
    private Label msgContent;

    public void setMsgContent(Label msgContent) {
        this.msgContent.setText(msgContent.getText());
    }

    @FXML
    private Label msgType;

    public void setMsgType(Label msgType) {
        this.msgType.setText(msgType.getText());
    }

    @FXML
    private Button okButton;

    @FXML
    void handleOkButton(ActionEvent event) {
        //return;
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.close();
    }

}
