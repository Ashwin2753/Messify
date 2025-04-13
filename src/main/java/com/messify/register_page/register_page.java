package com.messify.register_page;

import com.messify.Controller.navigator;
import com.messify.firebaseConfig.DataServices;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class register_page {

    private navigator app;

    private StackPane stackPane;

    private HBox mainBox;

    private Label statusLabel;
    private String messTypeString;

    public register_page(navigator form_navigator) {
        this.app = form_navigator;
        initialize();
    }

    private void initialize() {
        Label messifyLabel=new Label("Messify");
        messifyLabel.setFont(Font.font("Comic Sans MS",150));
        messifyLabel.setTextFill(Paint.valueOf("Orange"));
        

        Label tagLineLabel=new Label("Simplifying Your Choices...!");
        tagLineLabel.setFont(Font.font("Comic Sans MS",25));
        tagLineLabel.setTextFill(Paint.valueOf("Orange"));

        Label lineLabel1=new Label("____");
        lineLabel1.setFont(Font.font("Comic Sans MS",40));
        lineLabel1.setTextFill(Paint.valueOf("White"));

        Label lineLabel2=new Label("____");
        lineLabel2.setFont(Font.font("Comic Sans MS",40));
        lineLabel2.setTextFill(Paint.valueOf("White"));

        ImageView logoImageView=new ImageView("loginpage//logo.png");
        logoImageView.setFitWidth(300);
        logoImageView.setFitHeight(300);
        logoImageView.setPreserveRatio(true); 

        VBox leftVBox=new VBox(5,logoImageView,messifyLabel,lineLabel1,tagLineLabel,lineLabel2);
        leftVBox.setPrefSize(800, 850);
        leftVBox.setPadding(new Insets (20));

        leftVBox.setMargin(logoImageView,new Insets(0,0,-100,-530));
        leftVBox.setMargin(messifyLabel,new Insets(0,0,150,-100));
        leftVBox.setMargin(lineLabel1,new Insets(-200,0,-10,-300));
        leftVBox.setMargin(tagLineLabel,new Insets(0,0,-50,-300));
        leftVBox.setMargin(lineLabel2,new Insets(0,0,0,-300));
        leftVBox.setAlignment(Pos.TOP_CENTER);

        ImageView accountImageView = new ImageView("loginpage//account.png");
        accountImageView.setFitHeight(100);
        accountImageView.setFitWidth(100);

        Label tiLabel = new Label("SIGN UP");
        tiLabel.setFont(Font.font("TimesNewRoman",FontWeight.BOLD, 30));

        VBox vBox = new VBox(accountImageView,tiLabel);
        vBox.setAlignment(Pos.CENTER);

        TextField messname = new TextField();
        messname.setPromptText("Mess Name");
        messname.setPrefWidth(300);
        messname.setPrefHeight(35);

        Label messLabel = new Label("Select Mess Type :-");
        messLabel.setFont(Font.font("TimesNewRoman",FontWeight.EXTRA_BOLD, 15));
        CheckBox vegtype = new CheckBox("Veg");
        vegtype.setPrefHeight(35);
        vegtype.setPrefWidth(300);

        CheckBox nonvegtype = new CheckBox("Non-Veg");
        nonvegtype.setPrefHeight(35);
        nonvegtype.setPrefWidth(300);

        HBox messhb = new HBox(10,vegtype,nonvegtype);

        VBox messvb = new VBox(10,messLabel,messhb);

        TextField ownerName = new TextField();
        ownerName.setPromptText("OWNER NAME");
        ownerName.setPrefWidth(300);
        ownerName.setPrefHeight(35);

        Image userSymbol = new Image("loginpage//username.png");
        ImageView ivuser = new ImageView(userSymbol);
        ivuser.setFitWidth(25);
        ivuser.setFitHeight(25);

        StackPane sp = new StackPane();
        sp.getChildren().addAll(ownerName,ivuser);
        StackPane.setAlignment(ivuser,Pos.CENTER_RIGHT);
        //ivuser.setTranslateX(5);

        TextField num = new TextField();
        num.setPromptText("PHONE NUMBER");
        num.setPrefWidth(300);
        num.setPrefHeight(35);

        TextField email = new TextField();
        email.setPromptText("EMAIL");
        email.setPrefWidth(300);
        email.setPrefHeight(35);

        TextField location = new TextField();
        location.setPromptText("Location");
        location.setPrefWidth(300);
        location.setPrefHeight(35);


        PasswordField pass = new PasswordField();
        pass.setPromptText("PASSWORD");
        pass.setPrefWidth(300);
        pass.setPrefHeight(35);

        PasswordField cnfpass = new PasswordField();
        cnfpass.setPromptText("CONFIRM PASSWORD");
        cnfpass.setPrefWidth(300);
        cnfpass.setPrefHeight(35);


        Image userSymbol1 = new Image("loginpage//pass.png");
        ImageView ivuser1 = new ImageView(userSymbol1);
        ivuser1.setFitWidth(25);
        ivuser1.setFitHeight(25);

        StackPane sp1 = new StackPane();
        sp1.getChildren().addAll(pass,ivuser1);
        StackPane.setAlignment(ivuser1,Pos.CENTER_RIGHT);

        StackPane sp4 = new StackPane();
        sp4.getChildren().addAll(cnfpass,ivuser1);
        StackPane.setAlignment(ivuser1,Pos.CENTER_RIGHT);
        
        Label warningLabel =  new Label("Password does not match");
        warningLabel.setStyle("-fx-text-fill:red");
        warningLabel.setVisible(false);

        Button signUpButton = new Button("Create Account");
        signUpButton.setFont(Font.font("Calibry", FontWeight.BOLD, 20));
        signUpButton.setPrefSize(300, 30);
        signUpButton.setStyle("-fx-background-Color : ORANGE");

        Hyperlink logHyperlink = new Hyperlink("Already have Account!");
        logHyperlink.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
                
                app.navigatetologin();
            }
            
        });

        signUpButton.setOnAction(new EventHandler<ActionEvent>() {
        


            @Override
            public void handle(ActionEvent event) {
                app.navigatetologin();
    
                if (messname.getText().isEmpty()) {
                    warningLabel.setText("Please Enter Mess Name");
                    warningLabel.setVisible(true);
                } else if(!vegtype.isSelected() && !nonvegtype.isSelected()){
                    warningLabel.setText("Please set Mess Type");
                    warningLabel.setVisible(true);
                }else if(ownerName.getText().isEmpty()){
                    warningLabel.setText("Please Enter Mess Owner Name");
                    warningLabel.setVisible(true);
                }else if(num.getText().isEmpty()){
                    warningLabel.setText("Please Enter Mobile Number");
                    warningLabel.setVisible(true);
                }else if(email.getText().isEmpty()){
                    warningLabel.setText("Please Enter Email address");
                    warningLabel.setVisible(true);
                }else if(location.getText().isEmpty()){
                    warningLabel.setText("Please Enter location of Mess");
                    warningLabel.setVisible(true);
                }else if(pass.getText().isEmpty()){
                    warningLabel.setText("Please Enter Password");
                    warningLabel.setVisible(true);
                }else if(cnfpass.getText().isEmpty()){
                    warningLabel.setText("Please Enter Password again");
                    warningLabel.setVisible(true);
                }else if(!pass.getText().equals(cnfpass.getText())){
                    warningLabel.setText("Password does not match");
                    warningLabel.setVisible(true);
                }else {
                    if(vegtype.isSelected()){
                        messTypeString = "Veg";
                    }else{
                        messTypeString = "NonVeg";
                    }
                    handleSignup(messname.getText(), ownerName.getText(), num.getText(), email.getText(),
                            location.getText(), pass.getText(),messTypeString);

                    messname.clear();
                    ownerName.clear();
                    num.clear();
                    email.clear();
                    location.clear();
                    pass.clear();
                    cnfpass.clear();
                    warningLabel.setVisible(false);
                    app.navigatetologin();
                }
            }
            
        });

        statusLabel = new Label(" ");
        statusLabel.setStyle("-fx-text-fill : red");
        

        VBox vBoxlog = new VBox(20,messname,messvb,sp,num,email,location,sp1,sp4,warningLabel,signUpButton,logHyperlink,statusLabel);
        vBoxlog.setAlignment(Pos.CENTER); 
        vBoxlog.prefWidth(450);

        VBox vBox2 = new VBox(50,vBox,vBoxlog);
        vBox2.setPadding(new Insets(20));
        vBox2.setPrefWidth(400);
        vBox2.setMaxHeight(600);
        vBox2.setPrefHeight(600);
        vBox2.setAlignment(Pos.CENTER);
        vBox2.setStyle("-fx-background-Color : white; -fx-border-width : 2; -fx-border-color:black;  -fx-background-radius: 20; -fx-border-radius: 20;-fx-padding: 10;");

        HBox BottomHbox=new HBox(20,leftVBox,vBox2);
        //BottomHbox.setStyle("-fx-border-color:Black");
        BottomHbox.setPrefSize(1400, 850);
        BottomHbox.setPadding(new Insets (20));
        BottomHbox.setAlignment(Pos.CENTER);

        Image bgImage=new Image("loginpage//backgroundfinal.jpg");
        BackgroundSize backgroundSize=new BackgroundSize(1400, 900, false, false, false, false);
        BackgroundImage backgroundImage=new BackgroundImage(bgImage, null,null, BackgroundPosition.CENTER,backgroundSize);
        Background background=new Background(backgroundImage);

        VBox mainVBox=new VBox(BottomHbox);

        stackPane=new StackPane();
        stackPane.setBackground(background);
        stackPane.getChildren().addAll(mainVBox);

        mainVBox.setStyle("-fx-border-color:Black");
        mainVBox.setPrefSize(400, 400);
        mainVBox.setPadding(new Insets (20));
    }

    

    public StackPane getView() {
        return stackPane;
    }

    private void handleSignup(String messname,String ownername,String num,String email,String location,String pass,String messTypeString){

        DataServices dataServices;

        try{
            dataServices = new DataServices();
            Map<String,Object> data = new HashMap<>();
            data.put("Messname", messname);
            data.put("Ownername", ownername);
            data.put("Contact", num);
            data.put("Email", email);
            data.put("Password", pass);
            data.put("Location", location);
            data.put("Image", null);
            data.put("MessType", messTypeString);

            dataServices.addData("messowner_panel",messname,data);

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}