package levi.calcolatrice.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import levi.calcolatrice.model.Espressione;
import levi.calcolatrice.model.Frazione;

public class MainController {
    @FXML
    private Label messaggio;
    @FXML private Button ugualeButton;
    @FXML private Button virgolaButton;
    @FXML private Button zeroButton;
    @FXML private Button parentesiAperta;
    @FXML private Button addizioneButton;
    @FXML private Button treButton;
    @FXML private Button dueButton;
    @FXML private Button unoButton;
    @FXML private Button sottrazioneButton;
    @FXML private Button seiButton;
    @FXML private Button cinqueButton;
    @FXML private Button quattroButton;
    @FXML private Button moltiplicazioneButton;
    @FXML private Button noveButton;
    @FXML private Button ottoButton;
    @FXML private Button setteButton;
    @FXML private Button divisioneButton;
    @FXML private Button radiceButton;
    @FXML private Button potenzaButton;
    @FXML private Button potenzaNumeroButton;
    @FXML private Button cancellaUltimoButton;
    @FXML private Button cancellaTuttoButtonC;
    @FXML private Button cancellaTuttoButton;
    @FXML private Button parentesiChiusa;

    @FXML private TextField displayField;
    @FXML private VBox vBoxGeneral;

    @FXML
    public void initialize() {
        displayField.setEditable(false);
        // CLICK DEI BOTTONI
        unoButton.setOnAction(actionEvent -> append("1"));
        dueButton.setOnAction(actionEvent -> append("2"));
        treButton.setOnAction(actionEvent -> append("3"));
        quattroButton.setOnAction(actionEvent -> append("4"));
        cinqueButton.setOnAction(actionEvent -> append("5"));
        seiButton.setOnAction(actionEvent -> append("6"));
        setteButton.setOnAction(actionEvent -> append("7"));
        ottoButton.setOnAction(actionEvent -> append("8"));
        noveButton.setOnAction(actionEvent -> append("9"));
        zeroButton.setOnAction(actionEvent -> append("0"));

        addizioneButton.setOnAction(actionEvent -> append("+"));
        sottrazioneButton.setOnAction(actionEvent -> append("-"));
        moltiplicazioneButton.setOnAction(e -> append("*"));
        divisioneButton.setOnAction(actionEvent -> append("/"));
        parentesiChiusa.setOnAction(actionEvent -> append(")"));
        parentesiAperta.setOnAction(actionEvent -> append("("));
        virgolaButton.setOnAction(actionEvent -> append("."));
        potenzaButton.setOnAction(actionEvent -> append("²"));
        radiceButton.setOnAction(actionEvent -> append("√"));
        potenzaNumeroButton.setOnAction(actionEvent ->  append("^"));
        cancellaTuttoButton.setOnAction(actionEvent -> cancellaTutto());
        cancellaTuttoButtonC.setOnAction(actionEvent -> cancellaTutto());
        cancellaUltimoButton.setOnAction(actionEvent -> cancellaUltimo());
        ugualeButton.setOnAction(actionEvent -> calcola());

        // TASTIERA
        vBoxGeneral.setOnKeyPressed(this::handleKeyPress);
        // Il VBox deve avere il focus per ricevere i tasti
        vBoxGeneral.setFocusTraversable(true);

        vBoxGeneral.sceneProperty().addListener((observable, oldScene, newScene) -> {
            if (newScene != null) {
                vBoxGeneral.requestFocus();
            }
        });
    }

    public void calcola(){
        Espressione espr = new Espressione(displayField.getText());
        System.out.println(displayField.getText());
        espr.scanner();
        try {
            espr.shuntingYard();
            Frazione risulato = espr.valutaShauntigYard();
            displayField.clear();
            displayField.setText(risulato.toString());
        } catch (Exception ex) {
            messaggio.setText(ex.getMessage());
        }
    }

    private void handleKeyPress(KeyEvent event) {
        String key = event.getText();
        KeyCode code = event.getCode();

        // NUMERI
        if (key.equals("0")) append("0");
        if (key.equals("1")) append("1");
        if (key.equals("2")) append("2");
        if (key.equals("3")) append("3");
        if (key.equals("4")) append("4");
        if (key.equals("5")) append("5");
        if (key.equals("6")) append("6");
        if (key.equals("7")) append("7");
        if (key.equals("8")) append("8");
        if (key.equals("9")) append("9");

        // OPERATORI
        if (key.equals("+")) append("+");
        if (key.equals("-")) append("-");
        if (key.equals("*")) append("*");
        if (key.equals("/")) append("/");
        if (key.equals("%")) append("%");
        if (key.equals(",")) append(".");
        if (code == KeyCode.BACK_SPACE){
            setCancellaUltimoButton(event);
        }
        if (code == KeyCode.ENTER){
            calcolaBottne(event);
        }
    }

    private void append(String value) {
        displayField.setText(displayField.getText() + value);
    }

    //metodo per cancellare tutto
    private void cancellaTutto(){
        displayField.clear();
    }

    //metodo per cancellare l'ultimo numero
    private void cancellaUltimo(){
        String caratteri = displayField.getText();//prendo il testo
        if (!caratteri.isEmpty()){
            displayField.setText(caratteri.substring(0, caratteri.length() - 1));//crea un altra stringa senza l'ultimo carattere inserito
        }
    }
    private void setCancellaUltimoButton(KeyEvent event){
        KeyCode code = event.getCode();
        String caratteri = displayField.getText();//prendo il testo
        if (code == KeyCode.BACK_SPACE){
            if (!caratteri.isEmpty()){
                displayField.setText(caratteri.substring(0, caratteri.length() - 1));//crea un altra stringa senza l'ultimo carattere inserito
            }
        }
    }

    private void calcolaBottne(KeyEvent event){
        KeyCode code = event.getCode();
        if (code == KeyCode.ENTER){
            calcola();
        }
    }
}