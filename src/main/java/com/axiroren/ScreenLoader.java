package com.axiroren;

import java.io.IOException;
import java.net.URL;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class ScreenLoader {
    
    public static FXMLLoader load(String fxml) throws IOException{

        URL location = ScreenLoader.class.getResource("/com/axiroren/fxml/" + fxml);

        if (location == null) {
            throw new IOException("FXML not found : " + fxml);
        }

        FXMLLoader loader = new FXMLLoader(location);

        //loader.load();

        return loader;
    }

    public static FXMLLoader showPopup(String fxml, String title) throws IOException {

        URL location = ScreenLoader.class.getResource("/com/axiroren/fxml/" + fxml);

        if (location == null) {
            throw new IOException("FXML not found : " + fxml);
        }

        FXMLLoader loader = new FXMLLoader(location);

        Parent root = loader.load();

        Stage popup = new Stage();

        popup.setScene(new Scene(root));
        popup.setTitle(title);

        popup.initModality(Modality.APPLICATION_MODAL);

        popup.show();

        return loader;
    }

}
