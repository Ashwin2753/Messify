package com.messify.offer_subscription;

import java.util.HashMap;
import java.util.Map;

import com.google.type.Color;
import com.messify.Controller.navigator;
import com.messify.Profile_Screen.ProfileScreen;
import com.messify.firebaseConfig.DataServices;
import com.messify.login_page.login_page;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class offer_subscription {

    private navigator app;
    private VBox sidebar;
    private BorderPane root;
    TextArea offerTextArea;
    DataServices dataServices = new DataServices();
    String messname = login_page.messUsernameString;

    Label offerLabel = new Label();


     public offer_subscription(navigator app){
        this.app=app;
        initialize();
    }

    
    public void initialize() {
       
        Label hello_Label = new Label("HELLO ADMIN");
        hello_Label.setFont(Font.font("TimesNewRoman",25));
        hello_Label.setStyle("-fx-text-fill:white");

        Button profileButton = new Button("PROFILE");
        profileButton.setPrefSize(250, 50);
        Button updatemessButton = new Button("UPDATE MENU");
        updatemessButton.setPrefSize(250, 50);
        updatemessButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
                app.navigatetomenuupdation();
            }
            
        });
        Button offerButton = new Button("OFFERS & SUBSCRIPTION");
        offerButton.setPrefSize(250, 50);
        Button aboutusButton = new Button("ABOUT US");
        aboutusButton.setPrefSize(250, 50);
        Button logoutButton = new Button("LOGOUT");
        logoutButton.setPrefSize(250, 50);
        Button feedbackButton = new Button("FEEDBACK");
        feedbackButton.setPrefSize(250, 50);
        Button HomeButton = new Button("HOME");
        HomeButton.setPrefSize(250, 50);

        Line l1 = new Line();
        l1.setStyle("-fx-stroke:white");
        l1.setStrokeWidth(2);
        l1.setStartX(10);
        l1.setEndX(250);
        l1.setStartY(200);
        l1.setEndY(200);

        
        



        String buttonStyle = "-fx-background-color: #3b5998; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-border-radius: 5; -fx-background-radius: 5;";
        String buttonHoverStyle = "-fx-background-color: #4c70ba;"+"-fx-Text-fill:White";
        profileButton.setStyle(buttonStyle);
        updatemessButton.setStyle(buttonStyle);
        offerButton.setStyle(buttonStyle);
        logoutButton.setStyle(buttonStyle);
        aboutusButton.setStyle(buttonStyle);
        feedbackButton.setStyle(buttonStyle);
        HomeButton.setStyle(buttonStyle);

        DropShadow shadow = new DropShadow();
        shadow.setColor(javafx.scene.paint.Color.BLACK);
        shadow.setOffsetX(4.0);
        shadow.setOffsetY(4.0);
        shadow.setBlurType(BlurType.GAUSSIAN);
        shadow.setRadius(10.0);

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


        
        profileButton.setOnMouseEntered(e -> {
            profileButton.setEffect(shadow);
            profileButton.setStyle(buttonHoverStyle);
        });
        profileButton.setOnMouseExited(e -> {
            profileButton.setEffect(null);
            profileButton.setStyle(buttonStyle);
        });

        profileButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
                app.navigateToProfileScreen();
            }
            
        });

        updatemessButton.setOnMouseEntered(e -> {
            updatemessButton.setEffect(shadow);
            updatemessButton.setStyle(buttonHoverStyle);
        });
        updatemessButton.setOnMouseExited(e -> {
            updatemessButton.setEffect(null);
            updatemessButton.setStyle(buttonStyle);
        });

        offerButton.setOnMouseEntered(e -> {
            offerButton.setEffect(shadow);
            offerButton.setStyle(buttonHoverStyle);
        });
        offerButton.setOnMouseExited(e -> {
            offerButton.setEffect(null);
            offerButton.setStyle(buttonStyle);
        });

        offerButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
               app.naviagtetoffersubcription();
            }
            
        });

       
        logoutButton.setOnMouseEntered(e -> {
        logoutButton.setEffect(shadow);
            logoutButton.setStyle(buttonHoverStyle);
        });
        logoutButton.setOnMouseExited(e -> {
            logoutButton.setEffect(null);
            logoutButton.setStyle(buttonStyle);
        });


        logoutButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
              app.navigatetologin();
            }
            
        });    

        
        aboutusButton.setOnMouseEntered(e -> {
            aboutusButton.setEffect(shadow);
                aboutusButton.setStyle(buttonHoverStyle);
        });
            aboutusButton.setOnMouseExited(e -> {
                aboutusButton.setEffect(null);
                aboutusButton.setStyle(buttonStyle);
        });


        feedbackButton.setOnMouseEntered(e -> {
            feedbackButton.setEffect(shadow);
                feedbackButton.setStyle(buttonHoverStyle);
        });
            feedbackButton.setOnMouseExited(e -> {
                feedbackButton.setEffect(null);
                feedbackButton.setStyle(buttonStyle);
        });

        
        sidebar = new VBox(30,hello_Label,l1,HomeButton,profileButton, updatemessButton, offerButton,feedbackButton,pollButton, aboutusButton,logoutButton);
        sidebar.setPrefWidth(300);
        sidebar.setPadding(new Insets(20));
        sidebar.setStyle("-fx-background-color: #2d3e50;");

        Label addmenulable = new Label("OFFERS AND SUBSCRIPTIONS");
        addmenulable.setTextFill(javafx.scene.paint.Color.WHITE);
        addmenulable.setFont(Font.font("TimesNewRoman",FontWeight.EXTRA_BOLD,40));
        HBox hb1 = new HBox(addmenulable);
        hb1.setStyle("-fx-background-image:url('loginpage//Background.jpeg');"+"-fx-background-size:cover;"+"-fx-background-position:center");
        hb1.setPrefHeight(150);
        hb1.setAlignment(Pos.CENTER);

        
        ImageView imageView = new ImageView(new Image("loginpage/specialoffer.jpeg"));
        imageView.setFitHeight(400); 
        imageView.setFitWidth(400);
        imageView.setPreserveRatio(true); 


    
        ComboBox<String> choiceBox = new ComboBox<>();
        choiceBox.getItems().addAll("Offer", "Subscription");
        choiceBox.setPromptText("Select Option");

        SimpleBooleanProperty offerselected = new SimpleBooleanProperty(false);
        SimpleBooleanProperty subscriptionselected = new SimpleBooleanProperty(false);

        Label plandetails = new Label();
        plandetails.setFont(Font.font("Timesnewroman", FontWeight.BOLD, 20)); 

        offerTextArea= new TextArea();
        offerTextArea.setMaxWidth(450);
        offerTextArea.setPrefHeight(100);

        TextField price = new TextField();
        price.setPromptText("Enter Price:");
        price.setMaxHeight(50);
        price.setPrefWidth(150);
        price.setMaxWidth(150);

        
        TextArea subscriptionTextArea = new TextArea();
        subscriptionTextArea.setMaxWidth(450);
        subscriptionTextArea.setPrefHeight(100);

        Button submitSubcriptionButton = new Button("Submit Subcription Details");
        submitSubcriptionButton.setStyle("-fx-background-color: #3b5998; -fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold; -fx-border-radius: 5; -fx-background-radius: 5;");

        submitSubcriptionButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
                handleSubcription(subscriptionTextArea.getText());
            }
            
        });

        Button submit_offerButton = new Button("Submit Offer");
        submit_offerButton.setStyle("-fx-background-color: #3b5998; -fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold; -fx-border-radius: 5; -fx-background-radius: 5;");
        
        subscriptionselected.bind(choiceBox.valueProperty().isEqualTo("Subscription"));
        offerselected.bind(choiceBox.valueProperty().isEqualTo("Offer"));

        offerTextArea.visibleProperty().bind(offerselected);
        String offer=offerButton.getText();
        subscriptionTextArea.visibleProperty().bind(subscriptionselected);
        submitSubcriptionButton.visibleProperty().bind(subscriptionselected);

        
        


        submit_offerButton.visibleProperty().bind(offerselected);
        price.visibleProperty().bind(subscriptionselected);

        submit_offerButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
               handleOffer(offerTextArea.getText(),messname);
            }
            
        });
      
        

        StringBinding plandetailsBinding = Bindings.createStringBinding(() -> {
            if (offerselected.get() && !subscriptionselected.get()) {
                return "Enter Offer Details";

            } else {
                return "Enter Subscription Details";
            }
        }, offerselected, subscriptionselected);

        plandetails.textProperty().bind(plandetailsBinding);

        StackPane textAreaPane = new StackPane(offerTextArea, subscriptionTextArea);
        VBox vb1 = new VBox(20,textAreaPane,price,submit_offerButton,offerLabel);
        vb1.setAlignment(Pos.CENTER);
        VBox vb = new VBox(20, imageView, choiceBox, plandetails, vb1,submitSubcriptionButton);
        vb.setAlignment(Pos.CENTER);
        VBox mainContent = new VBox(50,hb1,vb);
        mainContent.setAlignment(Pos.TOP_CENTER);
        mainContent.setStyle("-fx-background-color:LIGHTGOLDENRODYELLOW");
        root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(mainContent);
        root.setPrefHeight(1200);
    }

    public BorderPane getView(){
        return root;
    }

    private void handleOffer(String offer,String messString){
       
        
       

        try{
          
            Map <String,Object> offer_data = new HashMap<>();
            offer_data.put("Offers",offer);

            offer_data.put("Messname", messString);

            dataServices.addOfferData("Offers",login_page.messUsernameString,offer_data);
            System.out.println("Data added");
        }catch(Exception e){
            e.printStackTrace();
        }

        offerTextArea.clear();
        offerLabel.setText("Offer Submitted");
        offerLabel.setTextFill(javafx.scene.paint.Color.RED);
        offerLabel.setFont(Font.font("TimesnewRoman",FontWeight.BOLD,15));
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(3),e->offerLabel.setText("")));
        timeline.setCycleCount(1);
        timeline.play();



        
    }

    private void handleSubcription(String Subcription){
        try{
          
            Map <String,Object> Subcription_data = new HashMap<>();
            Subcription_data.put("Offers",Subcription);

            dataServices.addSubcriptionData("Subscription",login_page.messUsernameString,Subcription_data);
            System.out.println("Data added");
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    
}
