package com.messify.menu_updation;

import java.awt.Color;
import java.awt.ScrollPane;
import java.awt.TextField;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.messify.Controller.navigator;
import com.messify.firebaseConfig.DataServices;
import com.messify.forgot_password.forgotpass;
import com.messify.login_page.login_page;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.control.*;


public class menuupdate {
    private navigator app;
    private ImageView iv;
    private HBox newHBox;
   
    private HBox newDinnerHBox;
    private HBox hb;
    private List<javafx.scene.control.TextField> lunchtextFields = new ArrayList<>();
    private List<javafx.scene.control.TextField> DinnertextFields = new ArrayList<>();
    private List<javafx.scene.control.TextField> SnackstextFields = new ArrayList<>();
    private List<javafx.scene.control.TextField> NonvegtextFields = new ArrayList<>();

    javafx.scene.control.TextField newpricefield ;
    javafx.scene.control.TextField newTextField;
    
    
    private BorderPane root;

    public menuupdate(navigator app){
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
        Button offerButton = new Button("OFFERS & SUBSCRIPTION");
        offerButton.setPrefSize(250, 50);

        offerButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
               app.naviagtetoffersubcription();
            }
            
        });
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

        updatemessButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {
                app.navigatetomenuupdation();
            }
            
        });

        offerButton.setOnMouseEntered(e -> {
            offerButton.setEffect(shadow);
            offerButton.setStyle(buttonHoverStyle);
        });
        offerButton.setOnMouseExited(e -> {
            offerButton.setEffect(null);
            offerButton.setStyle(buttonStyle);
        });

        feedbackButton.setOnMouseEntered(e -> {
            feedbackButton.setEffect(shadow);
                feedbackButton.setStyle(buttonHoverStyle);
        });
            feedbackButton.setOnMouseExited(e -> {
                feedbackButton.setEffect(null);
                feedbackButton.setStyle(buttonStyle);
        });
        
        aboutusButton.setOnMouseEntered(e -> {
            aboutusButton.setEffect(shadow);
                aboutusButton.setStyle(buttonHoverStyle);
        });
            aboutusButton.setOnMouseExited(e -> {
                aboutusButton.setEffect(null);
                aboutusButton.setStyle(buttonStyle);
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



        VBox sidebar = new VBox(30,hello_Label,l1,HomeButton,profileButton, updatemessButton, offerButton,feedbackButton,pollButton,aboutusButton,logoutButton);
        sidebar.setPrefWidth(300);
        sidebar.setPadding(new Insets(20));
        sidebar.setStyle("-fx-background-color: #2d3e50;");
        sidebar.setAlignment(Pos.TOP_CENTER);
    

        Label addmenulable = new Label("ADD MENU");
        addmenulable.setTextFill(javafx.scene.paint.Color.WHITE);
        addmenulable.setFont(Font.font("TimesNewRoman",FontWeight.EXTRA_BOLD,40));

        HBox hb1 = new HBox(addmenulable);
        hb1.setStyle("-fx-background-image:url('loginpage//Background.jpeg');"+"-fx-background-size:cover;"+"-fx-background-position:center");
        hb1.setPrefHeight(150);
        hb1.setAlignment(Pos.CENTER);

        Label LunchLable = new Label("Add Lunch");
        LunchLable.setFont(Font.font("TimesnewRoman",FontWeight.BOLD,20));
        //breakfastLable.setAlignment(Pos.CENTER);
        
        
        javafx.scene.control.TextField LunchTextField = new javafx.scene.control.TextField();
        LunchTextField.setMaxWidth(200);
        lunchtextFields.add(LunchTextField); 
        Button addLunchButton = new Button("+");
        addLunchButton.setTextFill(javafx.scene.paint.Color.WHITE);
        addLunchButton.setStyle("-fx-Background-color:Green");

        TextArea textAreaLunch = new TextArea();
        textAreaLunch.setEditable(false);

        javafx.scene.control.TextField LunchTextFieldPrice = new javafx.scene.control.TextField();
        LunchTextFieldPrice.setMaxWidth(65);
        LunchTextFieldPrice.setPromptText("price");
       
        Button UpdateLunch_Button = new Button("Update");
        UpdateLunch_Button.setStyle("-fx-background-color: #3b5998; -fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold; -fx-border-radius: 5; -fx-background-radius: 5;");
        Button PrintLunch_Button = new Button("Print");
        PrintLunch_Button.setStyle("-fx-background-color: #3b5998; -fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold; -fx-border-radius: 5; -fx-background-radius: 5;");
       
       
        VBox vb = new VBox(10,UpdateLunch_Button);
        vb.setAlignment(Pos.BOTTOM_CENTER);

        
    


        
        VBox Lunchbox = new VBox(20,LunchLable);
        Lunchbox.setPrefWidth(420);
        Lunchbox.setMaxWidth(550);
        Lunchbox.setMinHeight(400);
        Lunchbox.setAlignment(Pos.TOP_CENTER);
       
        Lunchbox.setStyle("-fx-border-width:2px;"+"-fx-border-color:black;"+"-fx-border-radius:15;"+"-fx-padding:10;"+"-fx-background-radius:15");
        Lunchbox.setPadding(new Insets(15, 15, 15, 15));

        DropShadow dropShadow = new DropShadow();
        dropShadow.setRadius(10.0);
        dropShadow.setOffsetX(5.0);
        dropShadow.setOffsetY(5.0);
        dropShadow.setColor(javafx.scene.paint.Color.rgb(102,128,128,0.8));
        Lunchbox.setEffect(dropShadow);

        
    
        HBox LunchHbox = new HBox(10,LunchTextField,LunchTextFieldPrice,addLunchButton,vb);

        Lunchbox.getChildren().addAll(LunchHbox);

        addLunchButton.setOnAction(e -> {
            javafx.scene.control.TextField newTextField = new javafx.scene.control.TextField();
            newTextField.setMaxWidth(200);
            lunchtextFields.add(newTextField);
            
           
            Button newsubtractButton = new Button("-");
            newsubtractButton.setStyle("-fx-Background-color:Red");
        

            newHBox = new HBox(10, newTextField,newsubtractButton);
            Lunchbox.getChildren().add(newHBox);

            newsubtractButton.setOnAction(event -> {
                Lunchbox.getChildren().remove(newHBox);
            });

        
            
        });

        UpdateLunch_Button.setOnAction(event -> {

            StringBuilder sb = new StringBuilder();
            for (javafx.scene.control.TextField textField : lunchtextFields) {
                sb.append(textField.getText()).append(",");
    
            }
            textAreaLunch.setText(sb.toString());

            messmenuupdate(textAreaLunch.getText(),LunchTextFieldPrice.getText());

            Lunchbox.getChildren().remove(newHBox);
            Lunchbox.getChildren().remove(newHBox);
           
            
            
            
            

        });


      

        Label DinnerLable = new Label("Add Dinner");
        DinnerLable.setFont(Font.font("TimesnewRoman",FontWeight.BOLD,20));
        //breakfastLable.setAlignment(Pos.CENTER);
        
        javafx.scene.control.TextField DinnerTextField = new javafx.scene.control.TextField();
        DinnerTextField.setMaxWidth(200);
        DinnertextFields.add(DinnerTextField);
       
        Button addDinnerButton = new Button("+");
        addDinnerButton.setTextFill(javafx.scene.paint.Color.WHITE);
        addDinnerButton.setStyle("-fx-Background-color:Green");
        

        Button UpdateDinner_Button = new Button("Update");
        VBox vb1 = new VBox(UpdateDinner_Button);
        vb1.setAlignment(Pos.BOTTOM_CENTER);
        UpdateDinner_Button.setStyle("-fx-background-color: #3b5998; -fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold; -fx-border-radius: 5; -fx-background-radius: 5;");

        javafx.scene.control.TextField DinnerTextFieldPrice = new javafx.scene.control.TextField();
        DinnerTextFieldPrice.setMaxWidth(65);
        DinnerTextFieldPrice.setPromptText("price");
       // DinnertextFields.add(LunchTextFieldPrice);
        
        
        VBox Dinnerbox = new VBox(20,DinnerLable);
        Dinnerbox.setPrefWidth(420);
        Dinnerbox.setMaxWidth(550);
        Dinnerbox.setMinHeight(400);
        Dinnerbox.setAlignment(Pos.TOP_CENTER);
       
        Dinnerbox.setStyle("-fx-border-width:2px;"+"-fx-border-color:black;"+"-fx-border-radius:15;"+"-fx-padding:10;"+"-fx-background-radius:15");
        Dinnerbox.setPadding(new Insets(15, 15, 15, 15));

        DropShadow dropShadow1 = new DropShadow();
        dropShadow1.setRadius(10.0);
        dropShadow1.setOffsetX(5.0);
        dropShadow1.setOffsetY(5.0);
        dropShadow1.setColor(javafx.scene.paint.Color.rgb(102,128,128,0.8));
        Dinnerbox.setEffect(dropShadow);

        TextArea textAreaDinner = new TextArea();
        textAreaDinner.setEditable(false);

        
    
        HBox DinnerHbox = new HBox(10,DinnerTextField,DinnerTextFieldPrice,addDinnerButton,UpdateDinner_Button);

        Dinnerbox.getChildren().addAll(DinnerHbox);
        addDinnerButton.setOnAction(e -> {
            javafx.scene.control.TextField newTextField = new javafx.scene.control.TextField();
            newTextField.setMaxWidth(200);
            DinnertextFields.add(newTextField);
           
            Button newsubtractButton = new Button("-");
            newsubtractButton.setStyle("-fx-Background-color:Red");
            
            

            HBox newDinnerHBox = new HBox(10, newTextField,newsubtractButton);
            Dinnerbox.getChildren().add(newDinnerHBox);

            newsubtractButton.setOnAction(event -> {
                Dinnerbox.getChildren().remove(newDinnerHBox);
            });
            
            
        });

        
        UpdateDinner_Button.setOnAction(event -> {
            StringBuilder sb = new StringBuilder();
            for (javafx.scene.control.TextField textField : DinnertextFields) {
                sb.append(textField.getText()).append(",");
            }
            textAreaDinner.setText(sb.toString());

            messDinnermenuupdate(textAreaDinner.getText(),DinnerTextFieldPrice.getText());
           
        });



        HBox mainHBox = new HBox(150,Lunchbox,Dinnerbox);
        mainHBox.setPadding(new Insets(0, 50, 0, 50));




        
        Label NonvvegLable = new Label("Add Non Veg Thali");
        NonvvegLable.setFont(Font.font("TimesnewRoman",FontWeight.BOLD,20));
        //breakfastLable.setAlignment(Pos.CENTER);
        
        javafx.scene.control.TextField NonvegField = new javafx.scene.control.TextField();
        NonvegField.setMaxWidth(200);
        NonvegtextFields.add(NonvegField);

        
        javafx.scene.control.TextField nonvegTextFieldPrice = new javafx.scene.control.TextField();
        nonvegTextFieldPrice.setMaxWidth(65);
        nonvegTextFieldPrice.setPromptText("price");
        NonvegtextFields.add(LunchTextFieldPrice);
        
        
       
        Button addNonvegButton = new Button("+");
        addNonvegButton.setTextFill(javafx.scene.paint.Color.WHITE);
        addNonvegButton.setTextFill(javafx.scene.paint.Color.WHITE);
        addNonvegButton.setStyle("-fx-Background-color:Green");

        Button PrintNonveg_Button = new Button("Print");
        PrintNonveg_Button.setStyle("-fx-background-color: #3b5998; -fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold; -fx-border-radius: 5; -fx-background-radius: 5;");

        Button UpdateNonveg_Button = new Button("Update");
        VBox vb2 = new VBox(UpdateNonveg_Button);
        vb2.setAlignment(Pos.BOTTOM_CENTER);

        UpdateNonveg_Button.setStyle("-fx-background-color: #3b5998; -fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold; -fx-border-radius: 5; -fx-background-radius: 5;");
        
        TextArea nonvegtextarea = new TextArea();
        nonvegtextarea.setEditable(false);
    

        
        VBox Nonvegbox = new VBox(20,NonvvegLable);
        Nonvegbox.setPrefWidth(420);
        Nonvegbox.setMaxWidth(550);
        Nonvegbox.setMinHeight(400);
        Nonvegbox.setAlignment(Pos.TOP_CENTER);
       
        Nonvegbox.setStyle("-fx-border-width:2px;"+"-fx-border-color:black;"+"-fx-border-radius:15;"+"-fx-padding:10;"+"-fx-background-radius:15");
        Nonvegbox.setPadding(new Insets(20, 20, 20, 20));

        DropShadow dropShadow2 = new DropShadow();
        dropShadow2.setRadius(10.0);
        dropShadow2.setOffsetX(5.0);
        dropShadow2.setOffsetY(5.0);
        dropShadow2.setColor(javafx.scene.paint.Color.rgb(102,128,128,0.8));
        Nonvegbox.setEffect(dropShadow);

        
    
        HBox NonvegHbox = new HBox(10,NonvegField,nonvegTextFieldPrice,addNonvegButton,UpdateNonveg_Button);

        Nonvegbox.getChildren().addAll(NonvegHbox);

        addNonvegButton.setOnAction(e -> {
            javafx.scene.control.TextField newTextField = new javafx.scene.control.TextField();
            newTextField.setMaxWidth(200);
            NonvegtextFields.add(newTextField);
           
            Button newsubtractButton = new Button("-");
            newsubtractButton.setStyle("-fx-Background-color:Red");
            
            

            HBox newHBox = new HBox(10, newTextField,newsubtractButton);
            Nonvegbox.getChildren().add(newHBox);

            newsubtractButton.setOnAction(event -> {
                Nonvegbox.getChildren().remove(newHBox);
            });

           
            
        });

        UpdateNonveg_Button.setOnAction(event -> {
            StringBuilder sb = new StringBuilder();
            for (javafx.scene.control.TextField textField : NonvegtextFields) {
                sb.append(textField.getText()).append(",");
            }
            nonvegtextarea.setText(sb.toString());
            messNonvegmenuupdate(nonvegtextarea.getText(),nonvegTextFieldPrice.getText());

            
        });






        Label SnacksLable = new Label("Add Snacks");
        SnacksLable.setFont(Font.font("TimesnewRoman",FontWeight.BOLD,20));
        //breakfastLable.setAlignment(Pos.CENTER);
        
        javafx.scene.control.TextField SnacksTextField = new javafx.scene.control.TextField();
        SnacksTextField.setMaxWidth(200);
        SnackstextFields.add(SnacksTextField);
        

        javafx.scene.control.TextField SnacksTextFieldPrice = new javafx.scene.control.TextField();
        SnacksTextFieldPrice.setMaxWidth(65);
        SnacksTextFieldPrice.setPromptText("price");
        SnackstextFields.add(SnacksTextFieldPrice);


       
        Button addSnacksButton = new Button("+");
        addSnacksButton.setTextFill(javafx.scene.paint.Color.WHITE);
        addSnacksButton.setStyle("-fx-Background-color:Green");

        Button UpdateSnacks_Button = new Button("Update");
        VBox vb3 = new VBox(UpdateSnacks_Button);
        vb3.setAlignment(Pos.BOTTOM_CENTER);

        UpdateSnacks_Button.setStyle("-fx-background-color: #3b5998; -fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold; -fx-border-radius: 5; -fx-background-radius: 5;");

        
    

        VBox Snacksbox = new VBox(20,SnacksLable);
        Snacksbox.setPrefWidth(420);
        Snacksbox.setMaxWidth(550);
        Snacksbox.setMinHeight(400);
        Snacksbox.setAlignment(Pos.TOP_CENTER);
       
        Snacksbox.setStyle("-fx-border-width:2px;"+"-fx-border-color:black;"+"-fx-border-radius:15;"+"-fx-padding:10;"+"-fx-background-radius:15");
        Snacksbox.setPadding(new Insets(15, 15, 15, 15));

        DropShadow dropShadow3 = new DropShadow();
        dropShadow3.setRadius(10.0);
        dropShadow3.setOffsetX(5.0);
        dropShadow3.setOffsetY(5.0);
        dropShadow3.setColor(javafx.scene.paint.Color.rgb(102,128,128,0.8));
        Snacksbox.setEffect(dropShadow);

        TextArea textAreaSnacks = new TextArea();
        textAreaSnacks.setEditable(false);

        
    
        HBox SnacksHbox = new HBox(10,SnacksTextField,SnacksTextFieldPrice,addSnacksButton,UpdateSnacks_Button);

        Snacksbox.getChildren().addAll(SnacksHbox);

        addSnacksButton.setOnAction(e -> {
            newTextField = new javafx.scene.control.TextField();
            newTextField.setMaxWidth(200);
            SnackstextFields.add(newTextField);

           newpricefield =  new javafx.scene.control.TextField();
           newpricefield.setMaxWidth(100);
           SnackstextFields.add(newpricefield);

           messSnackssupdate(SnacksTextField.getText(),SnacksTextFieldPrice.getText());
            
        
            Button newsubtractButton = new Button("-");
            newsubtractButton.setStyle("-fx-Background-color:Red");
            
            

            HBox newHBox = new HBox(10, newTextField,newpricefield,newsubtractButton);
            Snacksbox.getChildren().add(newHBox);

            newsubtractButton.setOnAction(event -> {
                Snacksbox.getChildren().remove(newHBox);
            });
            
            
        });

        UpdateSnacks_Button.setOnAction(event -> {
            StringBuilder sb = new StringBuilder();
            for (javafx.scene.control.TextField textField : SnackstextFields) {
                sb.append(textField.getText()).append("\n");
            }
            textAreaSnacks.setText(sb.toString());

            messSnackssupdate(newTextField.getText(),newpricefield.getText());
        });



        HBox mainHBox1 = new HBox(150,Nonvegbox,Snacksbox);
        mainHBox1.setPadding(new Insets(0, 50, 0, 50));
       



        VBox mainContent = new VBox(50,hb1,mainHBox,mainHBox1);
        mainContent.setAlignment(Pos.TOP_CENTER);
        //mainContent.setStyle("-fx-background-color: white; -fx-padding: 20px;");
        mainContent.setStyle("-fx-background-color:LIGHTGOLDENRODYELLOW");



        root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(mainContent);
        root.setPrefHeight(1200);
      

       javafx.scene.control.ScrollPane scrollPane = new javafx.scene.control.ScrollPane();
       scrollPane.setContent(root);
       scrollPane.setFitToWidth(true);

       hb = new HBox(scrollPane);
          
    }

    public HBox getView(){
        return hb;
    }

    
    private void messmenuupdate(String messmenu,String price){
        DataServices dataServices = new DataServices();

        try{
            Map<String,Object> lunchdata = new HashMap<>();

            lunchdata.put("Thali",messmenu);

            // dataServices.addMenuData("MenuUpdation",login_page.messUsernameString,"Lunchmenu","lunch",lunchdata);
            System.out.println("Lunch Menu Updated");

            lunchdata.put("Price", price);
            dataServices.addMenuData("MenuUpdation", login_page.messUsernameString, "Lunchmenu","lunch",lunchdata);


           
        }catch(Exception e){
            e.printStackTrace();
        
    }

  }    


    private void messDinnermenuupdate(String messmenu,String price){
        DataServices dataServices = new DataServices();

        try{
            Map<String,Object> dinnerdata = new HashMap<>();

            dinnerdata.put("Thali",messmenu);

           // dataServices.addMenuData("MenuUpdation",login_page.messUsernameString,"Dinnermenu","dinner",dinnerdata);
            System.out.println("Lunch Menu Updated");

            dinnerdata.put("Price", price);
            dataServices.addMenuData("MenuUpdation", login_page.messUsernameString, "Dinnermenu","dinner",dinnerdata);


           
        }catch(Exception e){
            e.printStackTrace();

        
    }

}

private void messSnackssupdate(String messmenu,String newprice){

   DataServices dataServices = new DataServices();


    try{
    Map<String,Object> Snacksdata = new HashMap<>();
    Snacksdata.put("Items",messmenu);

   // dataServices.addMenuData("MenuUpdation",login_page.messUsernameString,"NonVegMenu","nonveg",nonvegdata);

    System.out.println("Snacks Menu Updated");

     Snacksdata.put("Price", newprice);

     dataServices.addMenuData("MenuUpdation", login_page.messUsernameString, "SnacksMenu",messmenu,Snacksdata);

    }

    catch(Exception e){
    e.printStackTrace();    
   }

}


private void messNonvegmenuupdate(String messmenu,String price){

    DataServices dataServices = new DataServices();
 
 
     try{
     Map<String,Object> nonvegdata = new HashMap<>();
     nonvegdata.put("Thali",messmenu);
 
    // dataServices.addMenuData("MenuUpdation",login_page.messUsernameString,"NonVegMenu","nonveg",nonvegdata);
 
     System.out.println("Nonveg Thali Menu Updated");
 
      nonvegdata.put("Price", price);
      dataServices.addMenuData("MenuUpdation", login_page.messUsernameString, "NonVegmenu","nonveg",nonvegdata);
 
     }
 
     catch(Exception e){
     e.printStackTrace();    
    }
 
 }
    
    
}
