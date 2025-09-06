package com.richiekho.edu.ageCalculator;

import com.richiekho.edu.ageProcess.Processor;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label label = new Label("Please select your birth date.");
        DatePicker picker = new DatePicker();
        Button button = new Button("Calculate");
        VBox box = new VBox(
            10, label, picker, button
        );
        box.setAlignment(Pos.CENTER);

        button.setOnAction(event -> {
            label.setText("Your age is " + Processor.calculateAge(picker.getValue().getYear()));
        });

        // Create a StackPane layout and add the label to it
        StackPane root = new StackPane();
        root.getChildren().add(box);

        // Create a Scene with the root layout and set its dimensions
        Scene scene = new Scene(root, 300, 200);

        // Set the title of the primary stage (window)
        primaryStage.setTitle("Age Calculator");

        // Set the scene on the primary stage
        primaryStage.setScene(scene);

        // Display the stage
        primaryStage.show();
    }
    
}
