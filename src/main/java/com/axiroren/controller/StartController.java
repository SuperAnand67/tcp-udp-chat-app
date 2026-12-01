package com.axiroren.controller;

import java.io.IOException;
import com.axiroren.ScreenLoader;
import com.axiroren.model.ConnectionConfig;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;

public class StartController {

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
        System.exit(0);
    }

    @FXML
    private void handleHost() throws IOException {
        connect("HOST");
    }

    @FXML
    private void handleJoin() throws IOException {
        connect("CLIENT");
    }

    private void connect(String mode) throws IOException{
        Toggle selected = NetGroup.getSelectedToggle();

        if (selected == null) {
            System.out.println("Please Select TCP or UDP !");
            return;
        }

        String protocol = (String) selected.getUserData();

        ConnectionConfig config = new ConnectionConfig(mode, null, protocol);

        System.out.println(config.getMode());
        System.out.println(config.getProtocol());

        if (mode.equals("CLIENT")) {
            openJoinScreen(config);
        }
        else
            startConnection(config);
    }

    private void openJoinScreen(ConnectionConfig config) throws IOException{
        ScreenLoader.showPopup("ip-addr-popup.fxml", "Join a Host");
    }

    private void startConnection(ConnectionConfig config) throws IOException{
        ScreenLoader.load("chat-screen.fxml");
    }

}
