package com.messify.Controller;

import java.util.concurrent.ExecutionException;

import com.messify.Feedback.FeedbackScreen;
import com.messify.Home_Screen.HomeScreen;
import com.messify.Profile_Screen.ProfileScreen;
import com.messify.forgot_password.forgotpass;
import com.messify.login_page.login_page;
import com.messify.menu_updation.menuupdate;
import com.messify.offer_subscription.offer_subscription;
import com.messify.poll.PollScreen;
import com.messify.register_page.register_page;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class navigator extends Application{

    public Stage primaryStage;
    private Scene loginscene;
    private Scene registrationscene;
    private Scene forgotScene;
    private Scene menuScene;
    private Scene offersubcripscene,homeScene,profileScene,feedbackScene,pollScene;

    private login_page login_page_screen;
    private register_page register_page_screen;
    private forgotpass forgotpass_page_screen;
    private menuupdate menuupdate_screen;
    private offer_subscription offer_subscription_screen;
    private HomeScreen homeScreen;
    private ProfileScreen profileScreen;
    private FeedbackScreen feedbackScreen;
    private PollScreen pollScreen;

    @Override
    public void start(Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;

        login_page_screen = new login_page(this);
        register_page_screen = new register_page(this);
       forgotpass_page_screen = new forgotpass(this);
       
       
       
       
       
       

        loginscene = new Scene(login_page_screen.getView(),1400,900);
        registrationscene = new Scene(register_page_screen.getView(),1400,900);
        forgotScene = new Scene(forgotpass_page_screen.getView(),800,600);
        
        
       
        
        
       

        
        primaryStage.setTitle("Login Page");
        primaryStage.setScene(loginscene);
        primaryStage.show();
      
    }

    public void navigatetocreateacc(){
        primaryStage.setScene(registrationscene);
        
    }
    
    public void navigatetologin(){
        primaryStage.setScene(loginscene);
    }


    public void navigatetoforgot(){
        primaryStage.setScene(forgotScene);
    }

    public void navigatetomenuupdation(){
        menuupdate_screen = new menuupdate(this);
        menuScene = new Scene(menuupdate_screen.getView(),1400,900);
        primaryStage.setScene(menuScene);
    }

    public void naviagtetoffersubcription(){
        offer_subscription_screen = new offer_subscription(this);
        offersubcripscene = new Scene(offer_subscription_screen.getView(),1400,900);
        primaryStage.setScene(offersubcripscene);
    }
    public void navigateToHomeScreen(){
        homeScreen = new HomeScreen(this);
        homeScene = new Scene(homeScreen.getView(),1400,900);
        primaryStage.setScene(homeScene);
    }
    public void navigateToProfileScreen(){
        profileScreen = new ProfileScreen(this);
        profileScene = new Scene(profileScreen.getVeiw(),1400,900);
        primaryStage.setScene(profileScene);
    }

    public void navigateToFeedbackScreen() {
        feedbackScreen = new FeedbackScreen(this);
        feedbackScene = new Scene(feedbackScreen.getView(),1400,900);
        primaryStage.setScene(feedbackScene);
    }

    public void navigateToPollScreen(){
        pollScreen = new PollScreen(this);
        pollScene = new Scene(pollScreen.getView(),1400,900);
        primaryStage.setScene(pollScene);
    }
}