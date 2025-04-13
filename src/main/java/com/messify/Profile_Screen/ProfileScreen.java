package com.messify.Profile_Screen;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import com.google.cloud.firestore.DocumentSnapshot;
import com.messify.Controller.navigator;
import com.messify.firebaseConfig.DataServices;
import com.messify.login_page.login_page;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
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
import javafx.stage.FileChooser;

public class ProfileScreen {
    private navigator app;
    private VBox vbMain;
    private HBox mainHBox;
    private Button editButton,saveButton;
    private String messNameString, ownerNameString, mobileNoString, messTypeString, emailString, locationString,
            passwordString;
    private DataServices dataServices = new DataServices();
    public static String profileImageUrlString;


    public ProfileScreen(navigator app){
        this.app=app;
        initalize();
    }

    private void initalize(){

        Label helloAdminLabel = new Label("HELLO "+login_page.messUsernameString);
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

        Button offerButton = new Button("OFFERS & SUBSCRIPTION");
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

        try{
            
            DocumentSnapshot docSnap =  dataServices.getData("messowner_panel", login_page.messUsernameString);
            messNameString = docSnap.getString("Messname");
            emailString = docSnap.getString("Email");
             passwordString = docSnap.getString("Password");
             mobileNoString = docSnap.getString("Contact");
             locationString=docSnap.getString("Location");
             ownerNameString = docSnap.getString("Ownername");
             profileImageUrlString = docSnap.getString("Image");
             
        }catch(Exception e){
            e.printStackTrace();
        }
        

        String profileLogoImageUrl ="loginpage//logo.png";
        

        Image logoImage=new Image(profileLogoImageUrl);
        ImageView logoImageView = new ImageView(logoImage);
        logoImageView.setFitHeight(100);
        logoImageView.setFitWidth(100);

        Label profileLabel= new Label("PROFILE");
        profileLabel.setFont(Font.font("TimesNewRoman",FontWeight.EXTRA_BOLD,50));
        profileLabel.setTextFill(Color.WHITE);


        logoImageView.setOnMouseClicked(e -> {
            app.navigateToHomeScreen();
        });

        HBox profileImageHBox = new HBox(500,profileLabel,logoImageView);
        profileImageHBox.setPrefHeight(150);
        //profileImageHBox.setAlignment(Pos.CENTER_RIGHT);
        profileImageHBox.setAlignment(Pos.CENTER);
        profileImageHBox.setStyle("-fx-background-image:url('loginpage//Background.jpeg'); -fx-background-size:cover; -fx-background-position:center");

        //String profileImageString ="";
       
        if(profileImageUrlString==null){
            profileImageUrlString="loginpage//defaultProfileImage.png";
        }
        Image image = new Image(profileImageUrlString);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(400);
        imageView.setFitHeight(300);

        Button uploadButton = new Button("Choose and Upload Image");
        uploadButton.setVisible(false);
        uploadButton.setStyle(buttonStyle);
        uploadButton.setPrefSize(250, 30);

        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Image Files", ".png",".jpg","*.jpeg"));

        uploadButton.setOnMouseEntered(e ->{
            uploadButton.setStyle(buttonHoverStyle);
        });
        uploadButton.setOnMouseExited(e ->{
            uploadButton.setStyle(buttonStyle);
        });

        uploadButton.setOnAction(event -> {
            File selectedFile = fileChooser.showOpenDialog(app.primaryStage);
            if(selectedFile!=null){
                String imageUrl = DataServices.uploadImage(selectedFile.getPath(),selectedFile.getName());
                profileImageUrlString = imageUrl;

                if(imageUrl!=null){
                    System.out.println(imageUrl);
                    Image image1 = new Image(profileImageUrlString);
                    imageView.setImage(image1);
                }
            }
        });

        String dustbinImageString = "loginpage//dustbin_icon.png";

        Image dustbinImage = new Image(dustbinImageString);
        ImageView dustbinImageView = new ImageView(dustbinImage);
        dustbinImageView.setFitHeight(50);
        dustbinImageView.setFitWidth(50);
        dustbinImageView.setVisible(false);

        dustbinImageView.setOnMouseClicked(e ->{
            profileImageUrlString = "loginpage//defaultProfileImage.png";
            Image image3 = new Image(profileImageUrlString);
            imageView.setImage(image3);

        });

        HBox updateAndDustbinBox = new HBox(40,uploadButton,dustbinImageView);
        updateAndDustbinBox.setAlignment(Pos.CENTER);



        VBox profileImageVBox = new VBox(40,imageView,updateAndDustbinBox);
        profileImageVBox.setPrefWidth(500);
        profileImageVBox.setAlignment(Pos.CENTER);


        Label messNameLabel = new Label("Mess Name :");
        messNameLabel.setFont(Font.font("TimesNewRoman", FontWeight.BOLD, 20));
        messNameLabel.setTextFill(Color.valueOf("#3b5998"));

        messNameString =login_page.messUsernameString;

        TextField ansMessNameTextField = new TextField();
        ansMessNameTextField.setFont(Font.font("TimesNewRoman", FontWeight.NORMAL, 20));
        ansMessNameTextField.setText(messNameString);
        ansMessNameTextField.setEditable(false);

        HBox messNameHBox = new HBox(80,messNameLabel,ansMessNameTextField);
        messNameHBox.setPrefWidth(500);
        messNameHBox.setMaxWidth(500);
        messNameHBox.setMaxHeight(10);
        messNameHBox.setPadding(new Insets(15));
        messNameHBox.setAlignment(Pos.CENTER);
        messNameHBox.setStyle("-fx-border-width:2; -fx-border-color:#3b5998");

        Label ownerNameLabel = new Label("Owner Name :");
        ownerNameLabel.setFont(Font.font("TimesNewRoman", FontWeight.BOLD, 20));
        ownerNameLabel.setTextFill(Color.valueOf("#3b5998"));


        TextField ownerNameTextField = new TextField();
        ownerNameTextField.setFont(Font.font("TimesNewRoman", FontWeight.NORMAL, 20));
        ownerNameTextField.setText(ownerNameString);
        ownerNameTextField.setEditable(false);


        HBox ownerNameHBox = new HBox(80,ownerNameLabel,ownerNameTextField);
        ownerNameHBox.setPrefWidth(500);
        ownerNameHBox.setMaxWidth(500);
        ownerNameHBox.setPadding(new Insets(15));
        ownerNameHBox.setAlignment(Pos.CENTER);
        ownerNameHBox.setStyle("-fx-border-width:2; -fx-border-color:#3b5998");

        Label mobileNoLabel = new Label("Mobile No :");
        mobileNoLabel.setFont(Font.font("TimesNewRoman", FontWeight.BOLD, 20));
        mobileNoLabel.setTextFill(Color.valueOf("#3b5998"));

        TextField mobileNoTextField = new TextField();
        mobileNoTextField.setFont(Font.font("TimesNewRoman", FontWeight.NORMAL, 20));
        mobileNoTextField.setText(mobileNoString);
        mobileNoTextField.setEditable(false);

        HBox mobileNoHBox = new HBox(80,mobileNoLabel,mobileNoTextField);
        mobileNoHBox.setPrefWidth(500);
        mobileNoHBox.setMaxWidth(500);
        mobileNoHBox.setPadding(new Insets(15));
        mobileNoHBox.setAlignment(Pos.CENTER);
        mobileNoHBox.setStyle("-fx-border-width:2; -fx-border-color:#3b5998");

        Label messTypeLabel = new Label("Mess Type :");
        messTypeLabel.setFont(Font.font("TimesNewRoman", FontWeight.BOLD, 20));
        messTypeLabel.setTextFill(Color.valueOf("#3b5998"));

        messTypeString ="Veg";

        TextField messTypeTextField = new TextField();
        messTypeTextField.setFont(Font.font("TimesNewRoman", FontWeight.NORMAL, 20));
        messTypeTextField.setText(messTypeString);
        messTypeTextField.setEditable(false);

        HBox messTypeHBox = new HBox(80,messTypeLabel,messTypeTextField);
        messTypeHBox.setPrefWidth(500);
        messTypeHBox.setMaxWidth(500);
        messTypeHBox.setPadding(new Insets(15));
        messTypeHBox.setAlignment(Pos.CENTER);
        messTypeHBox.setStyle("-fx-border-width:2; -fx-border-color:#3b5998");

        Label locationLabel = new Label("Location :");
        locationLabel.setFont(Font.font("TimesNewRoman", FontWeight.BOLD, 20));
        locationLabel.setTextFill(Color.valueOf("#3b5998"));

    

        TextField locationTextField = new TextField();
        locationTextField.setFont(Font.font("TimesNewRoman", FontWeight.NORMAL, 20));
        locationTextField.setText(locationString);
        locationTextField.setEditable(false);

        HBox locationHBox = new HBox(80,locationLabel,locationTextField);
        locationHBox.setPrefWidth(500);
        locationHBox.setMaxWidth(500);
        locationHBox.setPadding(new Insets(15));
        locationHBox.setAlignment(Pos.CENTER);
        locationHBox.setStyle("-fx-border-width:2; -fx-border-color:#3b5998");

        Label emailLabel = new Label("Email :");
        emailLabel.setFont(Font.font("TimesNewRoman", FontWeight.BOLD, 20));
        emailLabel.setTextFill(Color.valueOf("#3b5998"));

        TextField emailTextField = new TextField();
        emailTextField.setFont(Font.font("TimesNewRoman", FontWeight.NORMAL, 20));
        emailTextField.setText(emailString);
        emailTextField.setEditable(false);

        HBox emailHBox = new HBox(80,emailLabel,emailTextField);
        emailHBox.setPrefWidth(500);
        emailHBox.setMaxWidth(500);
        emailHBox.setPadding(new Insets(15));
        emailHBox.setAlignment(Pos.CENTER);
        emailHBox.setStyle("-fx-border-width:2; -fx-border-color:#3b5998");

        Label passwordLabel = new Label("Password :");
        passwordLabel.setFont(Font.font("TimesNewRoman", FontWeight.BOLD, 20));
        passwordLabel.setTextFill(Color.valueOf("#3b5998"));

        TextField passwordTextField = new TextField();
        passwordTextField.setFont(Font.font("TimesNewRoman", FontWeight.NORMAL, 20));
        passwordTextField.setText(passwordString);
        passwordTextField.setEditable(false);

        HBox passwordHBox = new HBox(80,passwordLabel,passwordTextField);
        passwordHBox.setPrefWidth(500);
        passwordHBox.setMaxWidth(500);
        passwordHBox.setPadding(new Insets(15));
        passwordHBox.setAlignment(Pos.CENTER);
        passwordHBox.setStyle("-fx-border-width:2; -fx-border-color:#3b5998");

        editButton = new Button("Edit");
        editButton.setStyle(buttonStyle);
        editButton.setPrefSize(250, 30);

        editButton.setOnMouseEntered(e ->{
            editButton.setStyle(buttonHoverStyle);
        });
        editButton.setOnMouseExited(e ->{
            editButton.setStyle(buttonStyle);
        });

        editButton.setOnAction(e -> {
            saveButton.setVisible(true);
            editButton.setVisible(false);
           ansMessNameTextField.setEditable(true);
           ownerNameTextField.setEditable(true);
           mobileNoTextField.setEditable(true);
           messTypeTextField.setEditable(true);
           locationTextField.setEditable(true);
           emailTextField.setEditable(true);
           passwordTextField.setEditable(true);
           uploadButton.setVisible(true);
           dustbinImageView.setVisible(true);

        });

        saveButton = new Button("Save");
        saveButton.setStyle(buttonStyle);
        saveButton.setPrefSize(250,30);
        saveButton.setVisible(false);

        saveButton.setOnMouseEntered(e ->{
            saveButton.setStyle(buttonHoverStyle);
        });
        saveButton.setOnMouseExited(e ->{
            saveButton.setStyle(buttonStyle);
        });

        saveButton.setOnAction(e -> {
            editButton.setVisible(true);
            dustbinImageView.setVisible(false);
            saveButton.setVisible(false);
            uploadButton.setVisible(false);
            try{
            Map<String,Object> data = new HashMap<>();
            data.put("Messname", ansMessNameTextField.getText());
            data.put("Contact", mobileNoTextField.getText());
            data.put("Email", emailTextField.getText());
            data.put("Password", passwordTextField.getText());
            data.put("Ownername",ownerNameTextField.getText());
            data.put("Location", locationTextField.getText());
            data.put("Image", profileImageUrlString);


            dataServices.addData("messowner_panel",messNameString,data);
            }catch(Exception e1){
                e1.printStackTrace();
            }
            ansMessNameTextField.setEditable(false);
           ownerNameTextField.setEditable(false);
           mobileNoTextField.setEditable(false);
           messTypeTextField.setEditable(false);
           locationTextField.setEditable(false);
           emailTextField.setEditable(false);
           passwordTextField.setEditable(false);
        });

        HBox editSaveHBox = new HBox(300,editButton,saveButton);
        editSaveHBox.setPrefWidth(500);
        editSaveHBox.setMaxWidth(500);

        vbMain=new VBox(20,messNameHBox,ownerNameHBox,mobileNoHBox,messTypeHBox,locationHBox,emailHBox,passwordHBox,editSaveHBox);
        vbMain.setPrefWidth(1100);
        vbMain.setStyle("-fx-background-color:lightgoldenrodyellow");
        vbMain.setPadding(new Insets(0, 0, 0, 50));

        HBox mainHBox2 = new HBox(20,profileImageVBox,vbMain);

        VBox mainVBox = new VBox(20,profileImageHBox,mainHBox2);
        mainVBox.setPrefWidth(1100);
        mainVBox.setStyle("-fx-background-color:lightgoldenrodyellow");

        mainHBox = new HBox(allContentBox,mainVBox);
        

    }

    public HBox getVeiw(){
        return mainHBox;
    }
}