package jobApp;

import java.io.*;
import java.net.URL;
import java.time.LocalDate;
import java.util.Random;
import java.util.ResourceBundle;
import java.util.Scanner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class RejestrationController implements Initializable {

    @FXML private AnchorPane rootNode;
    @FXML private TextField txtName, txtAddress, txtPhone;
    @FXML private RadioButton rbSingle, rbMarried, rbDivorced;
    @FXML private ToggleGroup maritalStatusGroup;
    @FXML private DatePicker dpBirthdate;
    @FXML private ImageView imgProfile;
    @FXML private ListView<String> listAvailableSkills, listSelectedSkills;
    @FXML private TextArea txtCoverLetter;
    @FXML private Slider sliderFontSize;
    @FXML private ColorPicker cpBackground;
    @FXML private MenuBar menubar;
    @FXML private CheckMenuItem styleBold, styleItalic;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listAvailableSkills.getItems().addAll("Java", "SQL", "PHP", "JavaFX", "Cybersecurity");

        dpBirthdate.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (date.isAfter(LocalDate.of(2010, 1, 1))) {
                    setDisable(true);
                    setStyle("-fx-background-color: #ffc0cb;"); // لون تمييز للأيام المعطلة
                }
            }
        });
    }

    @FXML
    private void sliderHandle(MouseEvent event) {
        txtCoverLetter.setStyle("-fx-font-size: " + (int) sliderFontSize.getValue() + "px;");
    }

    @FXML
    private void uploadLetterHandle(ActionEvent event) {
        FileChooser fc = new FileChooser();
        File f = fc.showOpenDialog(rootNode.getScene().getWindow());
        if (f != null) {
            txtCoverLetter.setText("");
            try (Scanner s = new Scanner(f)) {
                while (s.hasNextLine()) {
                    txtCoverLetter.appendText(s.nextLine() + "\n");
                }
            } catch (FileNotFoundException e) {
                showAlert("warning", "Error", "File Not Found", e.getMessage());
            }
        }
    }

    @FXML
    private void uploadImageHandle(ActionEvent event) {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
        File f = fc.showOpenDialog(rootNode.getScene().getWindow());
        if (f != null) {
            try {
                imgProfile.setImage(new Image(new FileInputStream(f)));
            } catch (FileNotFoundException e) {
                showAlert("warning", "Error", "Image Error", "Could not load image");
            }
        }
    }

    @FXML
    private void saveHandle(ActionEvent event) {
        if (validate()) {
            Random rand = new Random();
            String fileName = txtName.getText() + "_" + rand.nextInt(1000) + ".txt";
            
            try (PrintWriter pr = new PrintWriter(new FileWriter(fileName))) {
                pr.println("Name: " + txtName.getText());
                pr.println("Address: " + txtAddress.getText());
                pr.println("Phone: " + txtPhone.getText());
                pr.println("Birthdate: " + dpBirthdate.getValue());
                pr.println("Skills: " + listSelectedSkills.getItems());
                pr.println("Cover Letter: " + txtCoverLetter.getText());
                
                showAlert("information", "Success", "Saved", "Application saved as: " + fileName);
            } catch (IOException e) {
                showAlert("warning", "Error", "Save Failed", e.getMessage());
            }
        } else {
            showAlert("warning", "Validation Error", "Missing Data", "Please fill all required fields correctly.");
        }
    }

    @FXML
    private void exitHandle(ActionEvent event) {
        Stage stage = (Stage) rootNode.getScene().getWindow();
        stage.close();
    }
    
    @FXML
    private void handleMoveRight(ActionEvent event) {
        String selected = listAvailableSkills.getSelectionModel().getSelectedItem();
        if (selected != null) {
            listSelectedSkills.getItems().add(selected);
            listAvailableSkills.getItems().remove(selected);
        }
    }

    @FXML
    private void handleMoveLeft(ActionEvent event) {
        String selected = listSelectedSkills.getSelectionModel().getSelectedItem();
        if (selected != null) {
            listAvailableSkills.getItems().add(selected);
            listSelectedSkills.getItems().remove(selected);
        }
    }
    
    @FXML
    private void changeColorHandle(ActionEvent event) {
        String color = "#" + cpBackground.getValue().toString().substring(2, 8);
        rootNode.setStyle("-fx-background-color: " + color + ";");
    }

    private void clearFontFamily() {
        rootNode.getStyleClass().removeAll("font-arial", "font-times", "font-courier");
    }

    private void clearFontSize() {
        rootNode.getStyleClass().removeAll("size-small", "size-medium", "size-large");
    }

    @FXML
    private void handleFontArial(ActionEvent event) {
        clearFontFamily();
        rootNode.getStyleClass().add("font-arial");
    }

    @FXML
    private void handleFontTimes(ActionEvent event) {
        clearFontFamily();
        rootNode.getStyleClass().add("font-times");
    }

    @FXML
    private void handleFontCourier(ActionEvent event) {
        clearFontFamily();
        rootNode.getStyleClass().add("font-courier");
    }

    @FXML
    private void handleSizeSmall(ActionEvent event) {
        clearFontSize();
        rootNode.getStyleClass().add("size-small");
    }

    @FXML
    private void handleSizeMedium(ActionEvent event) {
        clearFontSize();
        rootNode.getStyleClass().add("size-medium");
    }

    @FXML
    private void handleSizeLarge(ActionEvent event) {
        clearFontSize();
        rootNode.getStyleClass().add("size-large");
    }

    @FXML
    private void handleStyleUpdate(ActionEvent event) {
        rootNode.getStyleClass().removeAll("style-bold", "style-italic");
        if (styleBold.isSelected()) rootNode.getStyleClass().add("style-bold");
        if (styleItalic.isSelected()) rootNode.getStyleClass().add("style-italic");
    }

    @FXML
    private void handleStyleNormal(ActionEvent event) {
        styleBold.setSelected(false);
        styleItalic.setSelected(false);
        rootNode.getStyleClass().removeAll("style-bold", "style-italic");
    }

    @FXML
    private void handleAbout(ActionEvent event) {
        showAlert("information", "About", "Job Application System", 
                  "Purpose: Managing Applications\nDeveloper: Ayat Abumusameh");
    }
    
    public boolean validate(){
        if(txtName.getText().trim().isEmpty() ||
                txtAddress.getText().trim().isEmpty() || 
                txtPhone.getText().trim().isEmpty() ||
                dpBirthdate.getValue() == null ||
                listSelectedSkills.getItems().isEmpty() || 
                txtCoverLetter.getText().trim().isEmpty()){
            
            return false;
        }
            String phoneRegex = "^05[96][0-9]{7}$";
            if (!txtPhone.getText().matches(phoneRegex)) {
                showAlert("warning", "Validation Error", "Invalid Phone", "Please enter a valid phone number (e.g., 059xxxxxxx).");
                return false;
            }
        return true;
    }

    public void showAlert(String type, String title, String header, String content) {
        Alert alert = new Alert(type.equals("information") ? Alert.AlertType.INFORMATION : Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
