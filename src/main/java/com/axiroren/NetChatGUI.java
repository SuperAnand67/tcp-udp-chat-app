package com.axiroren;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class NetChatGUI extends Application {

    @Override 
    public void start(Stage stage) throws Exception{

        FXMLLoader loader = ScreenLoader.load("Start-Screen.fxml");
        
        Parent root = loader.load();

        Scene scene = new Scene(root);

        stage.setTitle("Main Menu");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}