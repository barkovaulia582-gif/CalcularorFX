package com.barkova.calculatorfx.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {
    @FXML
    public TextField textFieldDate1;
    @FXML
    public TextField textFieldDate2;
    @FXML
    public TextField textFieldResult;
    @FXML
    public Label labelSym;

    @FXML
    public void buttonPlus(ActionEvent actionEvent) {
        double a=Double.parseDouble(this.textFieldDate1.getText());
        double b=Double.parseDouble(this.textFieldDate2.getText());
        this.labelSym.setText("+");
        this.textFieldResult.setText(String.valueOf(a+b));
    }
    @FXML
    public void buttonMin(ActionEvent actionEvent) {
        double a=Double.parseDouble(this.textFieldDate1.getText());
        double b=Double.parseDouble(this.textFieldDate2.getText());
        this.labelSym.setText("-");
        this.textFieldResult.setText(String.valueOf(a-b));
    }
    @FXML
    public void buttonDiv(ActionEvent actionEvent) {
        double a=Double.parseDouble(this.textFieldDate1.getText());
        double b=Double.parseDouble(this.textFieldDate2.getText());
        this.labelSym.setText("/");
        this.textFieldResult.setText(String.valueOf(a/b));
    }
    @FXML
    public void buttonMulty(ActionEvent actionEvent) {
        double a=Double.parseDouble(this.textFieldDate1.getText());
        double b=Double.parseDouble(this.textFieldDate2.getText());
        this.labelSym.setText("*");
        this.textFieldResult.setText(String.valueOf(a*b));
    }
}
