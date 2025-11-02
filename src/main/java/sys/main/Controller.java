package sys.main;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.ResourceBundle;

public class Controller implements Initializable {
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    @FXML private Button button_checkInput;
    @FXML private TextField textField_input;
    @FXML private Label label_acceptReject;

    @FXML
    protected void checkInput() {
        textField_input.setText(textField_input.getText().toLowerCase());
        if (!validateInput()) {
            label_acceptReject.setText("INVALID");
            label_acceptReject.setTextFill(Color.RED);
            return;
        }

        if (checkString(textField_input.getText())) {
            label_acceptReject.setText("ACCEPTED");
            label_acceptReject.setTextFill(Color.GREEN);
        } else {
            label_acceptReject.setText("REJECTED");
            label_acceptReject.setTextFill(Color.RED);
        }
    }

    enum State { S0, S1, S2 }

    public boolean validateInput() {
        boolean isValid = true;
        String s = textField_input.getText();
        for (char c : s.toCharArray()) {
            if (!(c == 'a' || c == 'b')) {
                isValid = false;
                break;
            }
        }
        return isValid;
    }

    public static boolean checkString(String s) {
        State state = State.S0;
        for (char c : s.toCharArray()) {
            switch (state) {
                case S0 -> state = (c == 'a') ? State.S1 : State.S0;
                case S1 -> state = (c == 'b') ? State.S2 : (c == 'a' ? State.S1 : State.S0);
                case S2 -> state = State.S2;
            }
        }
        return state == State.S2;
    }
}