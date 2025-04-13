package com.messify.firebaseConfig;

import java.io.FileInputStream;
import java.io.IOError;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.storage.Acl;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.BlobInfo.Builder;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteResult;
import com.google.cloud.firestore.v1.FirestoreClient;
import com.google.cloud.firestore.v1.FirestoreSettings;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.StorageOptions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firestore.v1.WriteRequest;
import com.messify.login_page.login_page;

//import oracle.net.aso.f;


public class DataServices {
    public static int totalEnteries;
    private static Firestore db;
    private static final String BUCKET_NAME = "java-fx-messify-project.appspot.com";
    DocumentReference docRef;
    ApiFuture<WriteResult> result ;


    static{
        try{
            initializeFirebase();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    private static void initializeFirebase() throws IOException{

        FileInputStream serviceAccount = new FileInputStream("login\\src\\main\\resources\\java-fx-messify-project-firebase.json");

        @SuppressWarnings("deprecation")
        FirebaseOptions options = new FirebaseOptions.Builder()
        .setCredentials(GoogleCredentials.fromStream(serviceAccount))
        .build();

        FirebaseApp.initializeApp(options);

        db = com.google.firebase.cloud.FirestoreClient.getFirestore();
        
    }

    public void addData(String Collection,String Document,Map<String,Object>data)throws InterruptedException,ExecutionException{
        DocumentReference docRef =  db.collection(Collection).document(Document);
        ApiFuture<WriteResult> result = docRef.set(data);
        result.get();
    }

    public DocumentSnapshot getData(String collection,String document)throws ExecutionException,InterruptedException{

        try{
            DocumentReference docRef = db.collection(collection).document(document);
            ApiFuture<DocumentSnapshot> future = docRef.get();
            return future.get();
        }catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }
    
    public boolean authenticateUser(String username,String password)throws InterruptedException,ExecutionException{

        DocumentSnapshot docSnap = db.collection("messowner_panel").document(username).get().get();

        if(docSnap.exists()){
            String storedPassword = docSnap.getString("Password");
            return password.equals(storedPassword);
        }
        return false;

        
    }


     public static String uploadImage(String localFieldPath, String uploadFileName){
        try{
            FileInputStream serviceAccount = new FileInputStream("login\\src\\main\\resources\\java-fx-messify-project-firebase.json");
            Storage storage = StorageOptions.newBuilder().setCredentials(GoogleCredentials.fromStream(serviceAccount)).build().getService();

            Path path = Paths.get(localFieldPath);
            byte[] bytes = Files.readAllBytes(path);

            BlobId blobId = BlobId.of(BUCKET_NAME,uploadFileName);
            BlobInfo blobInfo = BlobInfo.newBuilder(blobId).setContentType("image/jpeg").setAcl(Arrays.asList(Acl.of(Acl.User.ofAllUsers(),Acl.Role.READER))).build();

            storage.create(blobInfo, bytes);

            return "https://storage.googleapis.com/"+BUCKET_NAME+"/"+uploadFileName;
        }catch(IOException e){
            e.printStackTrace();
            return null;
        }
    }

    public static List<Map<String, Object>> getFeedbackList(String collectionName) {

        CollectionReference collection = db.collection(collectionName).document(login_page.messUsernameString).collection("UserName");
        ApiFuture<QuerySnapshot> future = collection.get();
        List<Map<String, Object>> userData = new ArrayList<>();
        try{
            totalEnteries = db.collection(collectionName).document(login_page.messUsernameString).collection("UserName").get().get().size();
        }catch(Exception e){
            System.out.println("Total Enteries exception in DataServices.java getFeedbackList method");
        }
        try {
            QuerySnapshot documents = future.get();
            for (DocumentSnapshot document : documents.getDocuments()) {
                userData.add(document.getData());
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        return userData;
    }

    public void addOfferData(String collection,String Document,Map<String,Object>data)throws InterruptedException,ExecutionException{
        DocumentReference docRef = db.collection(collection).document(Document);

        ApiFuture<WriteResult> result = docRef.set(data);

        result.get();
    }


    public void addSubcriptionData(String collection,String Document,Map<String,Object>data)throws InterruptedException,ExecutionException{
        DocumentReference docRef = db.collection(collection).document(Document);

        ApiFuture<WriteResult> result = docRef.set(data);

        result.get();
    }


    public void addMenuData(String collection,String Document,String col,String doc,Map<String,Object>data)throws InterruptedException,ExecutionException{
       
        docRef  = db.collection(collection).document(Document).collection(col).document(doc);

        ApiFuture<WriteResult> result = docRef.set(data);
        result.get();
    }
    
}