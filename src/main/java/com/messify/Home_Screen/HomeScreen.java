package com.messify.Home_Screen;

import java.util.List;
import java.util.Map;

import com.messify.Controller.navigator;
import com.messify.Feedback.FeedbackScreen;
import com.messify.firebaseConfig.DataServices;
import com.messify.login_page.login_page;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class HomeScreen{
    private HBox hBoxMain;
    private navigator app;
    private HBox feedBackHBox;
    private VBox feed1Box;
    private login_page login_Page = new login_page(app);
    private List<Map<String,Object>> userList;
    private FeedbackScreen feedbackScreen = new FeedbackScreen(app);
    private String usernameFeedbackString;
    private String feedbackString;
    private long rating;

    public HomeScreen(navigator app){
        this.app=app;
        initalize();
    }

    public void initalize(){
        Label helloAdminLabel = new Label("HELLO "+login_Page.messUsernameString);
        helloAdminLabel.setFont(Font.font("TimesNewRoman",FontWeight.BOLD,30));
        helloAdminLabel.setTextFill(Color.WHITE);
        helloAdminLabel.wrapTextProperty();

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
        profileButton.setOnMouseEntered(new EventHandler<Event>() {

            @Override
            public void handle(Event event) {
                profileButton.setStyle(buttonHoverStyle);
                profileButton.setEffect(shadow);
            }
        });
        profileButton.setOnMouseExited(new EventHandler<Event>() {

            @Override
            public void handle(Event event) {
                profileButton.setStyle(buttonStyle);
                profileButton.setEffect(null);
            }
            
        });
        profileButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
                app.navigateToProfileScreen();
            }
            
        });

        Button updateMenuButton = new Button("UPDATE MENU");
        updateMenuButton.setPrefHeight(50);
        updateMenuButton.setPrefWidth(250);
        updateMenuButton.setStyle(buttonStyle);
        updateMenuButton.setOnMouseEntered(new EventHandler<Event>() {

            @Override
            public void handle(Event event) {
                updateMenuButton.setEffect(shadow);
                updateMenuButton.setStyle(buttonHoverStyle);
            }
        });
        updateMenuButton.setOnMouseExited(new EventHandler<Event>() {

            @Override
            public void handle(Event event) {
                updateMenuButton.setEffect(null);
                updateMenuButton.setStyle(buttonStyle);
            }
            
        });

        updateMenuButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
              app.navigatetomenuupdation();
            }
            
        });

        Button offerButton = new Button("OFFER & SUBSCRIPTION");
        offerButton.setPrefHeight(50);
        offerButton.setPrefWidth(250);
        offerButton.setStyle(buttonStyle);
        offerButton.setOnMouseEntered(new EventHandler<Event>() {

            @Override
            public void handle(Event event) {
                offerButton.setEffect(shadow);
                offerButton.setStyle(buttonHoverStyle);
            }
        });
        offerButton.setOnMouseExited(new EventHandler<Event>() {

            @Override
            public void handle(Event event) {
                offerButton.setEffect(null);
                offerButton.setStyle(buttonStyle);
            }
            
        });

        offerButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
               app.naviagtetoffersubcription();
            }
            
        });

        Button feedbackButton = new Button("FEEDBACK");
        feedbackButton.setPrefHeight(50);
        feedbackButton.setPrefWidth(250);
        feedbackButton.setStyle(buttonStyle);
        feedbackButton.setOnMouseEntered(new EventHandler<Event>() {

            @Override
            public void handle(Event event) {
                feedbackButton.setStyle(buttonHoverStyle);
                feedbackButton.setEffect(shadow);
            }
        });
        feedbackButton.setOnMouseExited(new EventHandler<Event>() {

            @Override
            public void handle(Event event) {
                feedbackButton.setStyle(buttonStyle);
                feedbackButton.setEffect(null);
            }
            
        });

        feedbackButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
                app.navigateToFeedbackScreen();
            }
            
        });

        Button aboutUsButton = new Button("ABOUT US");
        aboutUsButton.setPrefHeight(50);
        aboutUsButton.setPrefWidth(250);
        aboutUsButton.setStyle(buttonStyle);
        aboutUsButton.setOnMouseEntered(new EventHandler<Event>() {

            @Override
            public void handle(Event event) {
                aboutUsButton.setEffect(shadow);
                aboutUsButton.setStyle(buttonHoverStyle);
            }
        });
        aboutUsButton.setOnMouseExited(new EventHandler<Event>() {

            @Override
            public void handle(Event event) {
                aboutUsButton.setStyle(buttonStyle);
                aboutUsButton.setEffect(null);
            }
            
        });

        Button logoutButton = new Button("LOGOUT");
        logoutButton.setPrefHeight(50);
        logoutButton.setPrefWidth(250);
        logoutButton.setStyle(buttonStyle);
        logoutButton.setOnMouseEntered(new EventHandler<Event>() {

            @Override
            public void handle(Event event) {
                logoutButton.setEffect(shadow);
                logoutButton.setStyle(buttonHoverStyle);
            }
        });
        logoutButton.setOnMouseExited(new EventHandler<Event>() {

            @Override
            public void handle(Event event) {
                logoutButton.setStyle(buttonStyle);
                logoutButton.setEffect(null);
            }
            
        });
        logoutButton.setOnAction(e ->{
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


        


        VBox allContentBox = new VBox(30,helloAdminLabel,l1,HomeButton,profileButton,updateMenuButton,offerButton,feedbackButton,pollButton,aboutUsButton,logoutButton);
        allContentBox.setPadding(new Insets(20));
        allContentBox.setAlignment(Pos.TOP_CENTER);
        allContentBox.setPrefWidth(300);
        allContentBox.setStyle("-fx-background-color: #2d3e50;");

        Label messName = new Label(login_page.messUsernameString);
        messName.setFont(Font.font("TimesNewRoman",FontWeight.EXTRA_BOLD,50));
        messName.setTextFill(Color.WHITE);

        Image logoImage=new Image("loginpage//logo.png");
        ImageView logoImageView = new ImageView(logoImage);
        logoImageView.setFitHeight(100);
        logoImageView.setFitWidth(100);

        logoImageView.setOnMouseClicked(new EventHandler<Event>() {

            @Override
            public void handle(Event event) {
                app.navigateToProfileScreen();
            }
        });

        HBox navBarHBox = new HBox(500,messName,logoImageView);
        navBarHBox.setAlignment(Pos.CENTER);
        navBarHBox.setPrefWidth(1030);
        navBarHBox.setStyle("-fx-background-image:url('loginpage//Background.jpeg'); -fx-background-size:cover; -fx-background-position:center");
        navBarHBox.setPrefHeight(150);

        Label chartLabel = new Label("CHART STATS");
        chartLabel.setFont(Font.font("TimesNewRoman",FontWeight.BOLD,20));
        chartLabel.setOnMouseEntered(e ->{
            chartLabel.setTextFill(Color.ORANGE);
        });
        chartLabel.setOnMouseExited(e ->{
            chartLabel.setTextFill(Color.BLACK);
        });

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();

        // Create a BarChart
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Rating Chart");
        barChart.setLegendVisible(false); // Hide legend for simplicity

        // Define data
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>("Day 1", 2.5));
        series.getData().add(new XYChart.Data<>("Day 2", 4.0));
        series.getData().add(new XYChart.Data<>("Day 3", 3.7));
        series.getData().add(new XYChart.Data<>("Day 4", 4.8));
        series.getData().add(new XYChart.Data<>("Day 5", 4.5));

        // Add series to BarChart
        barChart.getData().add(series);

        HBox chartHBox = new HBox(barChart);
        chartHBox.setMaxWidth(1030);
        chartHBox.setPrefHeight(250);
        chartHBox.setStyle("-fx-border-width:2; -fx-border-color: black; -fx-background-color:white");

        Label feedBackLabel = new Label("FEEDBACKS");
        feedBackLabel.setFont(Font.font("TimesNewRoman",FontWeight.BOLD,20));
        feedBackLabel.setOnMouseEntered(e ->{
            feedBackLabel.setTextFill(Color.ORANGE);
        });
        feedBackLabel.setOnMouseExited(e ->{
            feedBackLabel.setTextFill(Color.BLACK);
        });
        feedBackLabel.setOnMouseClicked(e ->{
            app.navigateToFeedbackScreen();
        });

        Hyperlink seeAllHyperlink = new Hyperlink("see all");
        seeAllHyperlink.setFont(Font.font("TimesNewRoman", FontWeight.BLACK, 17));
        seeAllHyperlink.setOnAction(e ->{
            app.navigateToFeedbackScreen();
        });

        HBox feedSeeALLHbox= new HBox(780,feedBackLabel,seeAllHyperlink);
        feedSeeALLHbox.setPadding(new Insets(15)); 
        

        feedBackHBox = new HBox(30);
        feedBackHBox.setMaxWidth(1030);
        feedBackHBox.setPrefHeight(250);
        //feedBackHBox.setStyle("-fx-border-width:2; -fx-border-color: black");
        userList = DataServices.getFeedbackList("FeedBack");
    
            int iterator = 0;
            for(int j=0;j<userList.size();j++){

                if(iterator>2){
                    break;
                }
                Map<String, Object> userData = userList.get(iterator);
                usernameFeedbackString = (String) userData.get("name");
                feedbackString = (String) userData.get("feedback");
                String ratingString = (String) userData.get("rating");
                rating = Long.parseLong(ratingString);
               
                feedBackHBox.getChildren().add( feedbackMethod(usernameFeedbackString,feedbackString,rating));
                iterator++;
            }
           
        

        VBox chartFeedVBox = new VBox(20,chartLabel,chartHBox,feedSeeALLHbox,feedBackHBox);
        chartFeedVBox.setPadding(new Insets(15));
        chartFeedVBox.setPrefWidth(1030);

        VBox mainScreenVBox = new VBox(15,navBarHBox,chartFeedVBox);
        mainScreenVBox.setPrefWidth(1100);
        mainScreenVBox.setStyle("-fx-background-color:lightgoldenrodyellow");

        hBoxMain = new HBox(allContentBox,mainScreenVBox);

        
    }
    public HBox getView(){
        return hBoxMain;
    }
    public VBox feedbackMethod(String usernameFeedbackString,String feedbackString, long rating){

           

             Label usernameLabel = new Label(usernameFeedbackString);
                    usernameLabel.setStyle("-fx-border-width: 1; -fx-border-color: black;");

                    TextArea feedbackTextarea = new TextArea();
                    feedbackTextarea.setStyle("-fx-border-width: 1; -fx-border-color: black");
                    feedbackTextarea.setText(feedbackString);

                    // Star HBox with hardcoded rating value
                    //int hardcodedRating = (i + j) % STAR_COUNT + 1; // Example hardcoded rating value

                    HBox StarHBox = feedbackScreen.createStarRatingHBox(rating);
                    StarHBox.setAlignment(Pos.CENTER);
                    StarHBox.setStyle("-fx-border-width: 1; -fx-border-color: black");

                    VBox vBox = new VBox(5, usernameLabel, feedbackTextarea, StarHBox);
                    vBox.setAlignment(Pos.TOP_CENTER);
                    vBox.setStyle("-fx-border-width: 1; -fx-border-color: black;");
                    vBox.setPrefHeight(400);
                    vBox.setPrefWidth(300);
                    return vBox;
    }
}