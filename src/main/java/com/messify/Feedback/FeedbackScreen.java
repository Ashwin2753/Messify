package com.messify.Feedback;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.firestore.v1.Document;
import com.messify.Controller.navigator;
import com.messify.firebaseConfig.DataServices;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.stage.Stage;
import javafx.util.Duration;

public class FeedbackScreen {

    private navigator app;
    private HBox hBoxMain;
    private static final int STAR_COUNT = 5;
    private static final double STAR_SIZE = 15.0; // Adjust size as needed
    private static final Color FILLED_COLOR = Color.GOLD;
    private static final Color EMPTY_COLOR = Color.GRAY;
    private DataServices dataServices;
    private String usernameFeedbackString;
    private String feedbackString;
    private long rating;
    private VBox vBoxContainer;
    private int iterator;
    private  List<Map<String, Object>> userList;

    public FeedbackScreen(navigator app){
        this.app = app;
        initialize();
    }

    public void initialize() {

        Label userName = new Label("HELLO ADMIN");
        userName.setFont(javafx.scene.text.Font.font("TimesNewRoman", javafx.scene.text.FontWeight.BOLD, 30));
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

        VBox allContentBox = new VBox(30, userName, l1, HomeButton, profileButton, updatemenuButton, offerButton, feedbackButton, pollButton, aboutusButton, logoutButton);
        allContentBox.setPadding(new Insets(20));
        allContentBox.setAlignment(Pos.TOP_CENTER);
        allContentBox.setPrefWidth(300);
        allContentBox.setStyle("-fx-background-color:#2d3e50;");

        Label messName = new Label("  FEEDBACK'S  ");
        messName.setTextFill(Color.WHITE);

        messName.setFont(javafx.scene.text.Font.font("TimesNewRoman", javafx.scene.text.FontWeight.EXTRA_BOLD, 40));

        HBox navBarHBox = new HBox(messName);
        navBarHBox.setStyle("-fx-background-image:url('loginpage//Background.jpeg');" + "-fx-background-size:cover;" + "-fx-background-position:center");
        navBarHBox.setAlignment(Pos.CENTER);
        navBarHBox.setPrefWidth(1030);
        navBarHBox.setPrefHeight(150);

        VBox mainScreenVBox = new VBox(15, navBarHBox);

        mainScreenVBox.setStyle("-fx-border-width:2; -fx-background-color:LIGHTGOLDENRODYELLOW");
        mainScreenVBox.setPrefWidth(1050);

        // Add ScrollPane with multiple VBoxes
       try{
        ScrollPane scrollPane = getView1();
        mainScreenVBox.getChildren().add(scrollPane);
       }catch(Exception e){
        e.printStackTrace();
       }
        

        hBoxMain = new HBox(allContentBox, mainScreenVBox);

        hBoxMain.setStyle("-fx-border-width:2; -fx-background-color:LIGHTGOLDENRODYELLOW");

    }


    private ScrollPane getView1() throws ExecutionException, InterruptedException {

        
        vBoxContainer = new VBox(10);
        vBoxContainer.setAlignment(Pos.TOP_LEFT);
        vBoxContainer.setPadding(new Insets(10));
        vBoxContainer.setStyle("-fx-border-width: 1; ");  //-fx-border-color: black;

        DataServices.getFeedbackList("FeedBack");
        int hboxCount = DataServices.totalEnteries/3;
        if(DataServices.totalEnteries%3!=0){
            hboxCount++;
        }
        System.out.println(hboxCount);
        userList = DataServices.getFeedbackList("FeedBack");
            for(int i =1; i<=hboxCount;i++){
                hBoxFeedbackMethod();
            }
    

        ScrollPane scrollPane = new ScrollPane(vBoxContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(700); // Adjust height as needed

        return scrollPane;
    }

    public HBox createStarRatingHBox(long rating) {
        HBox hBox = new HBox(5);
        for (int i = 0; i < STAR_COUNT; i++) {
            Polygon star = createStar(STAR_SIZE);
            if (i < rating) {
                star.setFill(FILLED_COLOR);
            } else {
                star.setFill(EMPTY_COLOR);
            }
            hBox.getChildren().add(star);
        }
        return hBox;
    }

    private Polygon createStar(double size) {
        Polygon star = new Polygon();
        double centerX = size / 2;
        double centerY = size / 2;
        double radius = size / 2;
        double innerRadius = radius / 2.5;

        for (int i = 0; i < 10; i++) {
            double angle = Math.toRadians((i * 36) - 90);
            double radiusToUse = (i % 2 == 0) ? radius : innerRadius;
            double x = centerX + Math.cos(angle) * radiusToUse;
            double y = centerY + Math.sin(angle) * radiusToUse;
            star.getPoints().addAll(x, y);
        }

        return star;
    }

    public HBox getView() {
        return hBoxMain;
    }

    private void hBoxFeedbackMethod(){
        HBox hBoxRow = new HBox(10);
        hBoxRow.setStyle("-fx-border-width: 1; -fx-border-color: black;");
        hBoxRow.setPrefHeight(400);
        hBoxRow.setAlignment(Pos.CENTER_LEFT);

    
        for (int i = 0; i < userList.size(); i++) {
            if (iterator > 2 && i > 2) {
                break;
            }
            if (iterator >= userList.size()) {
                break;
            }
            Map<String, Object> userData = userList.get(iterator);
            System.out.println(userData.get("name"));
            usernameFeedbackString = (String) userData.get("name");
            feedbackString = (String) userData.get("feedback");
            String ratingString = (String) userData.get("rating");
            rating = Long.parseLong(ratingString);

            hBoxRow.getChildren().add(vBoxFeedbackMethod(usernameFeedbackString, feedbackString, rating));
            iterator++;
        }
            

        vBoxContainer.getChildren().add(hBoxRow);
    }

    private VBox vBoxFeedbackMethod(String usernameFeedbackString , String feedbackString  , long rating)
    {
        Label usernameLabel = new Label(usernameFeedbackString);

                    

                    usernameLabel.setStyle("-fx-border-width: 1; -fx-border-color: black;");
                    /*usernameLabel.setStyle("-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.75), 10, 0.5, 0, 0);\n" + //
                                                "    -fx-font-size: 22px;\n" + //
                                                "    -fx-font-weight: bold;\n" + //
                                                "    -fx-text-fill: #ffffff;\n" + //
                                                "    -fx-background-color: #000000;\n" + //
                                                "    -fx-padding: 10;");*/
                                                usernameLabel.setStyle("-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.75), 5, 0.5, 2, 2);"
                                                + "-fx-text-fill: linear-gradient(#F44336, #FF9800);"
                                                + "-fx-font-size: 24px;"
                                                + "-fx-font-weight: bold;");
                   // usernameLabel.setStyle("black -fx-background-radius: 20; -fx-border-radius: 15;");
                    //usernameLabel.setOnMouseEntered(e -> usernameLabel.setStyle("-fx-background-color: #2980B9; -fx-text-fill: white; -fx-font-size: 16px;"));
                    //usernameLabel.setOnMouseExited(e -> usernameLabel.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white; -fx-font-size: 16px;"));
                          
                    FadeTransition fadeIn = new FadeTransition(Duration.seconds(5), usernameLabel);
                    fadeIn.setFromValue(0.0);
                    fadeIn.setToValue(1.0);
                    fadeIn.setCycleCount(1);
                    fadeIn.play();

                    

                    TextArea feedbackTextarea = new TextArea();
                    feedbackTextarea.setPadding(new Insets(10));
                    feedbackTextarea.setStyle("-fx-border-width: 1; -fx-border-color: black -fx-background-radius: 20; -fx-border-radius: 15;");
                    feedbackTextarea.setText(feedbackString);

                      FadeTransition fadeIn1 = new FadeTransition(Duration.seconds(2), feedbackTextarea);
                        fadeIn1.setFromValue(0.0);
                        fadeIn1.setToValue(1.0);
                        
                        RotateTransition rotateTransition = new RotateTransition(Duration.seconds(2), feedbackTextarea);
                        rotateTransition.setByAngle(360);
                        
                        ParallelTransition parallelTransition = new ParallelTransition(fadeIn1, rotateTransition);
                        parallelTransition.play();
                        

                     

                    // Star HBox with hardcoded rating value
                    //int hardcodedRating = (i + j) % STAR_COUNT + 1; // Example hardcoded rating value

                    HBox StarHBox = createStarRatingHBox(rating);
                    StarHBox.setAlignment(Pos.CENTER);
                    StarHBox.setStyle("-fx-border-width: 1; ");

                    VBox vBox = new VBox(10, usernameLabel, feedbackTextarea, StarHBox);
                    vBox.setAlignment(Pos.TOP_CENTER);
                            
                    
                    vBox.setStyle("-fx-border-width: 1;  -fx-background-radius: 25; -fx-border-radius: 25;");  // /-fx-border-color: black;/
                    vBox.setPadding(new Insets(10));;

                    vBox.setPrefHeight(400);
                    vBox.setPrefWidth(300);
                    return vBox;
                   // hBoxRow.getChildren().add(vBox);
    }

    
}