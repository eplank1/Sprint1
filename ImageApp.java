package com.example.testsprint2;

import javafx.application.Application;
import javafx.scene.image.*;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import java.awt.image.BufferedImage;
import java.io.File;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javax.imageio.ImageIO;
import java.io.IOException;

public class ImageApp extends Application {
    private ImageView imageView = new ImageView();
    private File currentFile = null;
    @Override
    public void start(Stage stage){
        BorderPane root = new BorderPane();
        //Creating MenuBarItem and MenuItems to fill said bar
        MenuBar menuBar =  new MenuBar();
        Menu fileMenu = new Menu("File");
        MenuItem openItem = new MenuItem("Open");
        MenuItem saveItem = new MenuItem("Save");
        MenuItem saveAsItem = new MenuItem("Save As");
        MenuItem closeItem = new MenuItem("Close Image");
        MenuItem exitItem = new MenuItem("Exit");
        //Adding File options to the file menu
        fileMenu.getItems().addAll(openItem, saveItem, saveAsItem, closeItem, exitItem);
        menuBar.getMenus().addAll(fileMenu);
        //Giving MenuItems Button Functionality
        openItem.setOnAction(e -> {openIMG(stage);}); //Binds openIMG function to the open Menu item
        closeItem.setOnAction(e ->{imageView.setImage(null);}); //Closes Image
        exitItem.setOnAction(e ->{stage.close();}); //Closes Window
        saveItem.setOnAction(e ->{saveIMG(false);});//Saves image to preselected location
        saveAsItem.setOnAction(e ->{saveIMG(true);});//Saves image to user selected location

        //setting the scene up with the Menubar at the top and placing the image at the center of the stage
        root.setTop(menuBar);
        root.setCenter(imageView);
        Scene scene = new Scene(root, 800, 600);
        stage.setTitle("My Paint");
        stage.setScene(scene);
        stage.show();
    }
    //Open Image Function used to prompt a user with a file chooser dialogue (limited to JPG and PNG files) and add image to imageview
    private void openIMG(Stage stage){
        FileChooser fileChooser = new FileChooser();
        //limit file selection to .jpg and .png files using a new ExtensionFilter
        fileChooser.getExtensionFilters().add(new  FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg"));
        File file = fileChooser.showOpenDialog(stage);
        if(file != null){
            //Image object is created with file location in storage being passed in a string form
            //ImageView grabs and sets that image from its location in storage
            imageView.setImage(new Image(file.toURI().toString()));
            //Fits image to smaller window but prevents resizing with large window
            imageView.setFitWidth(800);
            imageView.setFitHeight(600);
            currentFile = file;
        }
    }
    //function used for Saveas and save (pass true if user wanted to saveas)
    private void saveIMG(boolean saveAsFlag){
        File file = currentFile;
        //if saveas is true or no image file has been previously selected, requests file location
        if(saveAsFlag || file == null){
            FileChooser fileChooser = new FileChooser();
            //add filters for save options
            fileChooser.getExtensionFilters().add(new  FileChooser.ExtensionFilter("PNG Files", "*.png"));
            fileChooser.getExtensionFilters().add(new  FileChooser.ExtensionFilter("JPG Files", "*.jpg"));
            file = fileChooser.showSaveDialog(null);
            if(file == null) return; //returns if user doesn't select a file
            currentFile = file;//sets current file location as the selected file from save dialogue
        }
        //Try and Catch statement for IOException handling that can occur when reading/writing to files (usually writing)
        try {
            //SwingFXUtils fromFXImage() function is used to convert imageview to buffered image format
            BufferedImage bufferedImage = javafx.embed.swing.SwingFXUtils.fromFXImage(imageView.getImage(), null);
            //ImageIO uses the bufferedImage format to write the image to a file
            ImageIO.write(bufferedImage, "png", file);
        }catch (IOException e){
            e.printStackTrace();//Used for diagnosing exceptions (where & when)
            //print error message so user knows the Image wasn't successfully saved
            Alert alert = new Alert(Alert.AlertType.ERROR, "Image did not save");
            alert.showAndWait();//Display error on screen if exception gets caught

        }

    }
}

