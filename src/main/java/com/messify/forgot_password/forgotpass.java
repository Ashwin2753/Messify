package com.messify.forgot_password;

import com.messify.Controller.navigator;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class forgotpass{
    private navigator app;
    private HBox hbox;
    private ImageView iv;

    public forgotpass(navigator app) {
       this.app = app;
       initialize();
    }
    
     public void initialize(){
        Image logo = new Image("loginpage//logo.png");
        iv = new ImageView(logo);
        iv.setFitWidth(180);
        iv.setFitHeight(180);

        Label l1 = new Label("MESSIFY");
        l1.setFont(Font.font("TimesNewRoman",FontWeight.EXTRA_BOLD, 50));
        l1.setTextFill(Color.WHITE);


        VBox vb = new VBox(20,iv,l1);
        vb.setStyle("-fx-background-Color : #2d3e50");
        vb.setPrefWidth(400);
        vb.setAlignment(Pos.CENTER);

        Image ig = new Image("loginpage//forgeotpass.png");
        ImageView iv = new ImageView(ig);

        Label tiLabel = new Label("Forgot Password");
        tiLabel.setUnderline(true);
        tiLabel.setStyle("-fx-text-fill : Black");
        tiLabel.setFont(Font.font("TimesNewRoman",FontWeight.BOLD, 30));

        HBox hBox = new HBox(tiLabel);

        TextField email = new TextField();
        email.setPromptText("Please Enter your Mail...");
        email.setPrefWidth(300);
        email.setPrefHeight(35);

        Image userSymbol = new Image("loginpage\\mail.png");
        ImageView ivuser = new ImageView(userSymbol);
        ivuser.setFitWidth(25);
        ivuser.setFitHeight(25);

        StackPane sp = new StackPane();
        sp.setPrefWidth(300);
        sp.setPrefHeight(35);
        sp.getChildren().addAll(email,ivuser);
        StackPane.setAlignment(ivuser,Pos.CENTER_RIGHT);
        ivuser.setTranslateX(5);
        StackPane.setMargin(ivuser, new Insets(0,0,0,10));

        Button send = new Button("Send");
        send.setFont(Font.font("Calibry", FontWeight.BOLD, 20));
        send.setPrefSize(300, 30);
        send.setStyle("-fx-background-Color :Orange ; -fx-text-fill : white");

        Hyperlink loginHyperlink= new Hyperlink("Back to login page");
        loginHyperlink.setOnAction(e ->{
            app.navigatetologin();
        });

        send.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
               app.navigatetomenuupdation();
            }
            
        });

        VBox vBoxlog = new VBox(20,iv,sp,send,loginHyperlink);
        vBoxlog.setAlignment(Pos.CENTER_LEFT); 

        VBox vBox2 = new VBox(50,hBox,vBoxlog);
        vBox2.setAlignment(Pos.CENTER);
        vBox2.setPadding(new Insets(30));

        hbox = new HBox(vb,vBox2);
        hbox.setAlignment(Pos.TOP_LEFT);

        
    }

    public HBox getView(){
        return hbox;

    }
    
}