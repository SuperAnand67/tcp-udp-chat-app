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
import javafx.scene.control.Label;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class StartController {

    private ConnectionConfig config;

    @FXML
    private Button JoinButton;

    @FXML
    private ToggleGroup NetGroup;

    @FXML
    private Button exitButton;

    @FXML
    private Button hostButton;

    @FXML
    private void handleExit() {
        System.out.println("Exiting....");
        System.exit(0);
    }

    @FXML
    private void handleHost(ActionEvent event) throws IOException {
        connect("HOST", event);
    }

    @FXML
    private void handleJoin(ActionEvent event) throws IOException {
        connect("CLIENT", event);
    }

    private void connect(String mode, ActionEvent event) throws IOException {
        Toggle selected = NetGroup.getSelectedToggle();

        if (selected == null) {
            System.out.println("Please Select TCP or UDP !");
            showError("Error", "Please Select TCP or UDP !");
            return;
        }

        String protocol = (String) selected.getUserData();

        config = new ConnectionConfig(mode, null, protocol);

        System.out.println(config.getMode());
        System.out.println(config.getProtocol());

        if (mode.equals("CLIENT")) {
            openJoinScreen(config);
        } else
            startConnection(config, event);
    }

    private void openJoinScreen(ConnectionConfig config) throws IOException {
        FXMLLoader popupLoader = ScreenLoader.load("ip-addr-popup.fxml");

        Parent root = popupLoader.load();

        PopupController controller = popupLoader.getController();

        controller.setConfig(config);

        Scene scene = new Scene(root);
        Stage stage = new Stage();

        stage.setScene(scene);
        stage.setTitle("Join a Host");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    private void startConnection(ConnectionConfig config, ActionEvent event) throws IOException {
        FXMLLoader loader = ScreenLoader.load("chat-screen.fxml");

        Parent root = loader.load();

        ChatController controller = loader.getController();

        controller.initialize(config);

        Scene scene = new Scene(root);
        Stage stage = new Stage();

        stage.setScene(scene);
        stage.setTitle("Chat Screen");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.show();
    }

    public void showError(String msgType, String msg) throws IOException{
        FXMLLoader popupLoader = ScreenLoader.load("msg-popup.fxml");

        Parent root = popupLoader.load();

        InfoController controller = popupLoader.getController();

        controller.setMsgType(new Label(msgType));
        controller.setMsgContent(new Label(msg));

        Scene scene = new Scene(root);
        Stage stage = new Stage();

        stage.setScene(scene);
        stage.setTitle("Info Dialog");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

}
