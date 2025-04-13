package com.messify.poll;

import com.messify.Controller.navigator;

import javafx.application.Application;
import javafx.event.ActionEvent;


import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class PollScreen{

    private navigator app;
    private HBox hBoxMain;
   
    public PollScreen(navigator app){
        this.app=app;
        initialize();
    }

    public void initialize(){

        Label userName = new Label("HELLO ADMIN");
        userName.setFont(Font.font("TimesNewRoman", FontWeight.BOLD, 30));
        userName.setTextFill(Color.WHITE);

        Line l1 = new Line();
        l1.setStroke(Color.WHITE);
        l1.setStrokeWidth(2);
        l1.setStartX(10);
        l1.setEndX(250);
        l1.setStartY(200);
        l1.setEndY(200);

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.BLACK);
        shadow.setOffsetX(4.0);
        shadow.setOffsetY(4.0);
        shadow.setBlurType(BlurType.GAUSSIAN);
        shadow.setRadius(10.0);

        String buttonStyle = "-fx-background-color: #3b5998; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-border-radius: 5; -fx-background-radius: 5;";
        String buttonHoverStyle = "-fx-background-color: #4c70ba; -fx-text-fill: white";

        Button profileButton = new Button("PROFILE");
        profileButton.setPrefHeight(50);
        profileButton.setPrefWidth(250);
        profileButton.setStyle(buttonStyle);
        profileButton.setOnMouseEntered(event -> {
            profileButton.setStyle(buttonHoverStyle);
            profileButton.setEffect(shadow);
        });
        profileButton.setOnMouseExited(event -> {
            profileButton.setStyle(buttonStyle);
            profileButton.setEffect(null);
        });
        profileButton.setOnAction(event -> {
            app.navigateToProfileScreen();
        });

        Button updatemenuButton = new Button("UPDATE MENU");
        updatemenuButton.setPrefHeight(50);
        updatemenuButton.setPrefWidth(250);
        updatemenuButton.setStyle(buttonStyle);
        updatemenuButton.setOnMouseEntered(event -> {
            updatemenuButton.setStyle(buttonHoverStyle);
            updatemenuButton.setEffect(shadow);
        });
        updatemenuButton.setOnMouseExited(event -> {
            updatemenuButton.setStyle(buttonStyle);
            updatemenuButton.setEffect(null);
        });
        updatemenuButton.setOnAction(event -> {
            app.navigatetomenuupdation();
        });

        Button offerButton = new Button("OFFERS & SUBSCRIPTION");
        offerButton.setPrefHeight(50);
        offerButton.setPrefWidth(250);
        offerButton.setStyle(buttonStyle);
        offerButton.setOnMouseEntered(event -> {
            offerButton.setStyle(buttonHoverStyle);
            offerButton.setEffect(shadow);
        });
        offerButton.setOnMouseExited(event -> {
            offerButton.setStyle(buttonStyle);
            offerButton.setEffect(null);
        });
        offerButton.setOnAction(event -> {
            app.naviagtetoffersubcription();
        });

        Button aboutusButton = new Button("ABOUT US");
        aboutusButton.setPrefHeight(50);
        aboutusButton.setPrefWidth(250);
        aboutusButton.setStyle(buttonStyle);
        aboutusButton.setOnMouseEntered(event -> {
            aboutusButton.setStyle(buttonHoverStyle);
            aboutusButton.setEffect(shadow);
        });
        aboutusButton.setOnMouseExited(event -> {
            aboutusButton.setStyle(buttonStyle);
            aboutusButton.setEffect(null);
        });
        aboutusButton.setOnAction(event -> {
        
        });

        Button feedbackButton = new Button("FEEDBACK");
        feedbackButton.setPrefHeight(50);
        feedbackButton.setPrefWidth(250);
        feedbackButton.setStyle(buttonStyle);
        feedbackButton.setOnMouseEntered(event -> {
            feedbackButton.setStyle(buttonHoverStyle);
            feedbackButton.setEffect(shadow);
        });
        feedbackButton.setOnMouseExited(event -> {
            feedbackButton.setStyle(buttonStyle);
            feedbackButton.setEffect(null);
        });
        feedbackButton.setOnAction(event -> {
            app.navigateToFeedbackScreen();
        });

        Button logoutButton = new Button("LOGOUT");
        logoutButton.setPrefHeight(50);
        logoutButton.setPrefWidth(250);
        logoutButton.setStyle(buttonStyle);
        logoutButton.setOnMouseEntered(event -> {
            logoutButton.setStyle(buttonHoverStyle);
            logoutButton.setEffect(shadow);
        });
        logoutButton.setOnMouseExited(event -> {
            logoutButton.setStyle(buttonStyle);
            logoutButton.setEffect(null);
        });
        logoutButton.setOnAction(event -> {
            app.navigatetologin();
        });

        Button HomeButton = new Button("HOME");
        HomeButton.setPrefSize(250, 50);

        HomeButton.setStyle(buttonStyle);

        HomeButton.setOnMouseEntered(e -> {
            HomeButton.setEffect(shadow);
            HomeButton.setStyle(buttonHoverStyle);
        });
        HomeButton.setOnMouseExited(e -> {
            HomeButton.setEffect(null);
            HomeButton.setStyle(buttonStyle);
        });
        
        HomeButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
                app.navigateToHomeScreen();
            }
            
        });

        Button pollButton = new Button("ADD POLL");
        pollButton.setPrefSize(250, 50);
        pollButton.setTextFill(Color.WHITE);
        pollButton.setStyle(buttonStyle);
        pollButton.setOnMouseEntered(e -> {
            pollButton.setEffect(shadow);
            pollButton.setStyle(buttonHoverStyle);
        });
        pollButton.setOnMouseExited(e -> {
            pollButton.setEffect(null);
            pollButton.setStyle(buttonStyle);
        });

        pollButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
                app.navigateToPollScreen();
            }
            
        });


        VBox allContentBox = new VBox(30, userName, l1, HomeButton,profileButton, updatemenuButton, offerButton,  feedbackButton,pollButton,aboutusButton, logoutButton);
        allContentBox.setPadding(new Insets(20));
        allContentBox.setAlignment(Pos.TOP_CENTER);
        allContentBox.setPrefWidth(300);
        allContentBox.setStyle("-fx-background-color:#2d3e50;");

        Label messName = new Label(" POLL ");
        messName.setFont(Font.font("TimesNewRoman", FontWeight.EXTRA_BOLD, 40));

        HBox navBarHBox = new HBox(messName);
        navBarHBox.setStyle("-fx-background-image:url('loginpage//Background.jpeg');"+"-fx-background-size:cover;"+"-fx-background-position:center");
        navBarHBox.setAlignment(Pos.CENTER);
        navBarHBox.setPrefWidth(1030);
        navBarHBox.setPrefHeight(150);

        Label pollQuestion = new Label("Add Today's Poll Question :  ");
        pollQuestion.setFont(Font.font("TimesNewRoman", FontWeight.BOLD, 20));

        TextField optionTextField = new TextField();
        optionTextField.setPromptText("Enter poll Question  ");
        optionTextField.setAlignment(Pos.CENTER);
        optionTextField.setPrefSize(520, 40);
        optionTextField.setMaxWidth(520);

        Button addButton = new Button("+");
        addButton.setStyle("-fx-background-color: #008000; -fx-text-fill: white;");
        addButton.setAlignment(Pos.TOP_LEFT);
        addButton.setFont(Font.font("TimesNewRoman", FontWeight.BOLD, 18));

        Label optionLabel = new Label("Options:");
        optionLabel.setFont(Font.font("TimesNewRoman", FontWeight.BOLD, 15));
        optionLabel.setAlignment(Pos.CENTER);


        VBox pollOptionsBox = new VBox();
        pollOptionsBox.setSpacing(10);
        pollOptionsBox.setAlignment(Pos.CENTER);
        
       // TextField newOptionTextField = new TextField();
        addButton.setOnAction(event -> {
            HBox OptionsTextField = new HBox();
            OptionsTextField.setAlignment(Pos.CENTER);
            OptionsTextField.setSpacing(10);
            TextField newOptionTextField = new TextField();
            newOptionTextField.setPromptText("Enter option");
            newOptionTextField.setAlignment(Pos.CENTER);
            newOptionTextField.setPrefSize(300, 40);
            newOptionTextField.setMaxWidth(400);

            Button removeButton = new Button("X");
            removeButton.setStyle("-fx-background-color: #FF0000; -fx-text-fill: white;");
            removeButton.setAlignment(Pos.TOP_RIGHT);;
            removeButton.setFont(Font.font("TimesNewRoman", FontWeight.BOLD, 18));
            OptionsTextField.getChildren().addAll(newOptionTextField,removeButton);
            removeButton.setOnAction(event1  -> {OptionsTextField.getChildren().removeAll(newOptionTextField,removeButton);});
            
          

            pollOptionsBox.getChildren().addAll(OptionsTextField);


            
        });
        
        VBox vb = new VBox(pollQuestion,optionTextField,addButton,optionLabel);
        vb.setAlignment(Pos.CENTER);
        vb.setSpacing(10);
       
        HBox questionHbox = new HBox(vb);
        questionHbox.setAlignment(Pos.CENTER);
        questionHbox.setSpacing(20);

        Button clearButton = new Button("Clear");
        clearButton.setOnAction(event -> pollOptionsBox.getChildren().clear());

       

        Button submitButton = new Button("Submit");
        submitButton.setOnAction(event -> {
            // Handle submit action
        });

        HBox actionButtonsBox = new HBox(10, clearButton, submitButton);
        actionButtonsBox.setAlignment(Pos.CENTER);

        VBox mainScreenVBox = new VBox(15, navBarHBox, questionHbox, pollOptionsBox, actionButtonsBox);
        mainScreenVBox.setStyle("-fx-border-width:2; -fx-background-color:LIGHTGOLDENRODYELLOW;");
        mainScreenVBox.setPrefWidth(1050);
        

        hBoxMain = new HBox( allContentBox, mainScreenVBox);

        
    }
    public HBox getView(){
        return hBoxMain;
    }
}
