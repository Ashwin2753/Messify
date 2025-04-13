package com.messify.login_page;

import com.messify.Controller.navigator;
import com.messify.firebaseConfig.DataServices;

import java.awt.Color;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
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

public class login_page{
    private StackPane stackPane;
    private navigator app;
    private DataServices dataServices = new DataServices();
    public  static String messUsernameString;



    public login_page(navigator app){

        this.app=app;    
        initialize();
    }

    private void initialize(){


        Label messifyLabel=new Label("Messify");
        messifyLabel.setFont(Font.font("Comic Sans MS",150));
        messifyLabel.setTextFill(Paint.valueOf("White"));
        

        Label tagLineLabel=new Label("Simplifying Your Choices...!");
        tagLineLabel.setFont(Font.font("Comic Sans MS",25));
        tagLineLabel.setTextFill(Paint.valueOf("Blue"));

        Label lineLabel1=new Label("___");
        lineLabel1.setFont(Font.font("Comic Sans MS",40));
        lineLabel1.setTextFill(Paint.valueOf("White"));

        Label lineLabel2=new Label("___");
        lineLabel2.setFont(Font.font("Comic Sans MS",40));
        lineLabel2.setTextFill(Paint.valueOf("White"));

        ImageView logoImageView=new ImageView("loginpage\\logo.png");
        logoImageView.setFitWidth(300);
        logoImageView.setFitHeight(300);
        logoImageView.setPreserveRatio(true); 

        // HBox UpperHbox=new HBox();
        // UpperHbox.setStyle("-fx-border-color:Black");
        // UpperHbox.setPrefSize(1400, 50);
        // UpperHbox.setPadding(new Insets (20));

       
        VBox leftVBox=new VBox(25,logoImageView,messifyLabel,lineLabel1,tagLineLabel,lineLabel2);
        //leftVBox.setStyle("-fx-border-color:Black; ");
        leftVBox.setPrefSize(800, 850);
        leftVBox.setPadding(new Insets (20));

        leftVBox.setMargin(logoImageView,new Insets(0,0,-100,-530));
        
        leftVBox.setMargin(messifyLabel,new Insets(0,0,150,-100));

        leftVBox.setMargin(lineLabel1,new Insets(-200,0,-10,-300));
        
        leftVBox.setMargin(tagLineLabel,new Insets(0,0,-50,-300));

        leftVBox.setMargin(lineLabel2,new Insets(0,0,0,-300));
        leftVBox.setAlignment(Pos.TOP_CENTER);

        // Label loginPagLabel=new Label("Login Page");
        // loginPagLabel.setFont(Font.font("Arial",50));

        // TextField nameTextField=new TextField("Name");
        // nameTextField.setPrefSize(50, 50);
        
        // TextField phoneNoTextField=new TextField("Phone");
        // phoneNoTextField.setPrefSize(50, 50);

        // TextField emailTextField=new TextField("Email Address");
        // emailTextField.setPrefSize(50, 50);

        // TextArea messageTextArea=new TextArea("Message");
        // messageTextArea.setPrefSize(50, 100);

        // Button loginButton=new Button("Login");
        // loginButton.setPrefSize(400,50);

        

        // VBox rightVBox=new VBox(40,loginPagLabel,nameTextField,phoneNoTextField,emailTextField,messageTextArea,loginButton);
        // rightVBox.setStyle("-fx-border-color:Black;"+
        // "-fx-border-width-10px");
        // rightVBox.setPrefSize(400, 850);
        // rightVBox.setPadding(new Insets (40));
        // rightVBox.setStyle("-fx-background-Color:White");


        //Siddhesh Naik Code
        ImageView accountImageView = new ImageView("loginpage\\account.png");
        accountImageView.setFitHeight(100);
        accountImageView.setFitWidth(100);

        Label tiLabel = new Label("Login Account");
        tiLabel.setFont(Font.font("TimesNewRoman",FontWeight.BOLD, 30));

        HBox hBox = new HBox(tiLabel);
        hBox.setAlignment(Pos.CENTER);

        VBox accountVBox = new VBox(20,accountImageView,hBox);
        accountVBox.setAlignment(Pos.CENTER);

        TextField username = new TextField();
        username.setPromptText("USERNAME");
        username.setPrefWidth(300);
        username.setPrefHeight(35);

        Image userSymbol = new Image("loginpage\\account.png");
        ImageView ivuser = new ImageView(userSymbol);
        ivuser.setFitWidth(25);
        ivuser.setFitHeight(25);

        StackPane sp = new StackPane();
        sp.getChildren().addAll(username,ivuser);
        StackPane.setAlignment(ivuser,Pos.CENTER_RIGHT);
        //ivuser.setTranslateX(5);

        PasswordField pass = new PasswordField();
        pass.setPromptText("PASSWORD");
        pass.setPrefWidth(300);
        pass.setPrefHeight(35);

        Image userSymbol1 = new Image("loginpage\\account.png");
        ImageView ivuser1 = new ImageView(userSymbol1);
        ivuser1.setFitWidth(25);
        ivuser1.setFitHeight(25);

        StackPane sp1 = new StackPane();
        sp1.getChildren().addAll(pass,ivuser1);
        StackPane.setAlignment(ivuser1,Pos.CENTER_RIGHT);



        Hyperlink hl = new Hyperlink("Forgot Password?");  
        // hl.setOnAction(new javafx.event.EventHandler<ActionEvent>() {

        //     @Override
        //     public void handle(ActionEvent event) {
        //         app.navigateToForPass();
        //     }
            
       // });

        Button login = new Button("Login");
        login.setFont(Font.font("Calibry", FontWeight.BOLD, 20));
        login.setPrefSize(300, 30);
        login.setStyle("-fx-background-Color : Blue");



         login.setOnAction(new EventHandler<ActionEvent>() {

            @Override
             public void handle(ActionEvent event) {
                handleLogin(username.getText(),pass.getText());
                username.clear();
                pass.clear();
             }
            
         });

        Hyperlink createAccountHyperlink=new Hyperlink("Don't have Account?");
        createAccountHyperlink.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
              app.navigatetocreateacc();
            }
            
        });

        VBox vBox3=new VBox(1,login,createAccountHyperlink);


        VBox vBoxlog = new VBox(20,sp,sp1,hl,vBox3);
        vBoxlog.setAlignment(Pos.CENTER_LEFT); 
        vBoxlog.setPrefWidth(350);

        

        VBox vBox2 = new VBox(50,accountVBox,vBoxlog);
        vBox2.setPrefWidth(400);
        vBox2.setMaxHeight(600);
        vBox2.setPrefHeight(600);
        vBox2.setAlignment(Pos.CENTER);
        vBox2.setPadding(new Insets(40));
        vBox2.setStyle("-fx-border-Color:Black; -fx-background-radius :15; -fx-border-radius:15;-fx-padding:20");
        vBox2.setStyle("-fx-background-Color : white");
        //Siddhesh Naik Code


        /*VBox rightVBox=new VBox(40,vBox2);
        rightVBox.setStyle("-fx-border-color:Black;"+
        "-fx-border-width-10px");
        rightVBox.setPrefSize(600, 850);
        rightVBox.setPadding(new Insets (40));
        //rightVBox.setStyle("-fx-background-Color:White");
        rightVBox.setAlignment(Pos.CENTER);*/
        


        HBox BottomHbox=new HBox(20,leftVBox,vBox2);
        BottomHbox.setStyle("-fx-border-color:Black");
        BottomHbox.setPrefSize(1400, 850);
        BottomHbox.setPadding(new Insets (20));
        BottomHbox.setAlignment(Pos.CENTER);

        Image bgImage=new Image("loginpage\\backgroundfinal.jpg");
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


    public StackPane getView(){
        return stackPane;
    }

    protected void handleLogin(String Username,String Password){

        try{
             if(dataServices.authenticateUser(Username,Password)){
                messUsernameString = Username;
                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setTitle("Login Successful");
                alert.setHeaderText(null); 
                alert.setContentText("Login Succesfull");
                alert.showAndWait();
                app.navigateToHomeScreen();


            }

            else{
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Login Failed");
                alert.setHeaderText(null); // No header text, set by graphic instead
                alert.setContentText("Invalid Credentials");
                alert.showAndWait();
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
}