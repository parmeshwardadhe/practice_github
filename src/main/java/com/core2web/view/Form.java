package com.core2web.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class Form {
    private Scene formScene;
    Scene getformScene(Runnable callback){
        Text t1=new Text("Form Page.....");
        t1.setStyle("-fx-font-size:40px; -fx-font-weight:bold; -fx-fill:black;");

        Button backButton=new Button("Back to home");
        backButton.setOnAction(event-> callback.run());


        VBox vb=new VBox(t1,backButton);
        formScene=new Scene(vb,1500,700);

        return formScene;
    }
    
}
