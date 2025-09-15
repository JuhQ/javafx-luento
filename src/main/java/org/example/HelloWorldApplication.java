package org.example;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class HelloWorldApplication extends Application {
    public void start(Stage window) {
        Label text = new Label("Terveppä vain muailma!");
        Button button = new Button("Klikkaappa tästä");
        Button button2 = new Button("Toinen nappi");
        FlowPane componentGroup = new FlowPane();
        componentGroup.getChildren().add(button);
        componentGroup.getChildren().add(button2);
        componentGroup.getChildren().add(text);
        componentGroup.getChildren().add(new Label("Juu"));

        final int[] luku = {0};
        button.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event) {
                luku[0] += 1;
                text.setText("Klikattu " + luku[0] + " kertaa");
            }
        });

        text.setOnMouseEntered(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                System.out.println("Hiiri meni tekstin sisään");
            }
        });

        button2.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                text.setText("Terveppä vain muailma!");
            }
        });

        // Scene luokka ottaa tässä kohtaa parametrikseen componentGroup container komponentin
        Scene view = new Scene(componentGroup);
        window.setTitle("My Greeting Application");
        window.setScene(view);
        window.show();
    }
}