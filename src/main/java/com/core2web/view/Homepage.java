package com.core2web.view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Homepage extends Application{

    public static Stage homepageStage;
    private Scene HomepageScene;
    @Override
    public void start(Stage stage) throws Exception {
       Text t1=new Text("Welcome to Home Page");
       t1.setStyle("-fx-font-size:40px; -fx-font-weight:bold; -fx-fill:black;");
        
       Button next=new Button("Form page");
       next.setOnAction(event->{
        System.out.println("Button Clicked");
        Form form=new Form();

        Runnable callback=new Runnable() {

            @Override
            public void run() {
               backhome();
            }
            
        };
        homepageStage.setScene(form.getformScene(callback));

       });
       next.setStyle("-fx-font: 18 arial;-fx-weight: bold;-fx-background-color:aqua");

       VBox vb=new VBox(t1,next);

       homepageStage=stage;
       Scene sc=new Scene(vb,1500,700);
       HomepageScene= sc;

       homepageStage.setScene(HomepageScene);
       homepageStage.show();




    }
    public void backhome(){
        homepageStage.setScene(HomepageScene);
    }
    
    
}
