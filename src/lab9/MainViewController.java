/**
 * Sample Skeleton for 'FXML.fxml' Controller Class
 */
package lab9;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.BorderPane;

public class MainViewController {

    @FXML // fx:id="mainPane"
    private BorderPane mainPane; // Value injected by FXMLLoader

    @FXML // fx:id="closeItem"
    private MenuItem closeItem; // Value injected by FXMLLoader

    @FXML // fx:id="copyItem"
    private MenuItem copyItem; // Value injected by FXMLLoader

    @FXML // fx:id="findItem"
    private MenuItem findItem; // Value injected by FXMLLoader

    @FXML // fx:id="gridItem"
    private CheckMenuItem gridItem; // Value injected by FXMLLoader

    @FXML // fx:id="largeItem"
    private RadioMenuItem largeItem; // Value injected by FXMLLoader

    @FXML // fx:id="mediumItem"
    private RadioMenuItem mediumItem; // Value injected by FXMLLoader

    @FXML // fx:id="newItem"
    private MenuItem newItem; // Value injected by FXMLLoader

    @FXML // fx:id="openItem"
    private MenuItem openItem; // Value injected by FXMLLoader

    @FXML // fx:id="replaceItem"
    private MenuItem replaceItem; // Value injected by FXMLLoader

    @FXML // fx:id="saveItem"
    private MenuItem saveItem; // Value injected by FXMLLoader

    @FXML // fx:id="searchMenu"
    private Menu searchMenu; // Value injected by FXMLLoader

    @FXML // fx:id="smallItem"
    private RadioMenuItem smallItem; // Value injected by FXMLLoader

    @FXML
    void handleClose(ActionEvent event) {
        System.out.println("CLOSE has been pressed");
        newItem.setDisable(false);
        openItem.setDisable(false);
        closeItem.setDisable(true);
    }

    @FXML
    void handleCopy(ActionEvent event) {
        System.out.println("COPY pressed");
    }

    @FXML
    void handleFind(ActionEvent event) {
        System.out.println("FIND pressed");
    }

    @FXML
    void handleGrid(ActionEvent event) {
        if (gridItem.isSelected()) {
            System.out.println("USE GRIDLINES selected");
        } else {
            System.out.println("USE GRIDLINES unselected");
        }
    }

    @FXML
    void handleNew(ActionEvent event) {
        System.out.println("NEW has been pressed");
        newItem.setDisable(true);
        openItem.setDisable(true);
        closeItem.setDisable(false);
    }

    @FXML
    void handleOpen(ActionEvent event) {
        System.out.println("OPEN has been pressed");
        newItem.setDisable(false);
        openItem.setDisable(false);
        closeItem.setDisable(false);
    }

    @FXML
    void handleReplace(ActionEvent event) {
        System.out.println("REPLACE pressed");
    }

    @FXML
    void handleSizeLarge(ActionEvent event) {
        System.out.println("LARGE selected");
    }

    @FXML
    void handleSizeMedium(ActionEvent event) {
        System.out.println("MEDIUM selected");
    }

    @FXML
    void handleSizeSmall(ActionEvent event) {
        System.out.println("SMALL selected");
    }

    @FXML // This method is called by the FXMLLoader when initialization is complete
    void initialize() {
        ToggleGroup tg = new ToggleGroup();
        smallItem.setToggleGroup(tg);
        mediumItem.setToggleGroup(tg);
        largeItem.setToggleGroup(tg);
        closeItem.setDisable(true);
        
        newItem.setAccelerator(KeyCombination.keyCombination("Ctrl+N"));
        openItem.setAccelerator(KeyCombination.keyCombination("Ctrl+O"));
        saveItem.setAccelerator(KeyCombination.keyCombination("Ctrl+S"));
        copyItem.setAccelerator(KeyCombination.keyCombination("Ctrl+C"));
        findItem.setAccelerator(KeyCombination.keyCombination("Ctrl+F"));
        replaceItem.setAccelerator(KeyCombination.keyCombination("Ctrl+R"));
        closeItem.setAccelerator(new KeyCodeCombination(KeyCode.F4, KeyCombination.CONTROL_DOWN));
        
        ContextMenu popup = new ContextMenu();
        MenuItem help = new MenuItem("Help");
        MenuItem inspect = new MenuItem("Inspect");
        popup.getItems().addAll(help, inspect);
        mainPane.setOnMouseClicked(e -> {
            if (e.getButton() == MouseButton.SECONDARY) {
                popup.show(mainPane, e.getScreenX() - 50, e.getScreenY() -25);
            } else {
                popup.hide();
            }
        });
        
        assert closeItem != null : "fx:id=\"closeItem\" was not injected: check your FXML file 'FXML.fxml'.";
        assert copyItem != null : "fx:id=\"copyItem\" was not injected: check your FXML file 'FXML.fxml'.";
        assert findItem != null : "fx:id=\"findItem\" was not injected: check your FXML file 'FXML.fxml'.";
        assert gridItem != null : "fx:id=\"gridItem\" was not injected: check your FXML file 'FXML.fxml'.";
        assert largeItem != null : "fx:id=\"largeItem\" was not injected: check your FXML file 'FXML.fxml'.";
        assert mediumItem != null : "fx:id=\"mediumItem\" was not injected: check your FXML file 'FXML.fxml'.";
        assert newItem != null : "fx:id=\"newItem\" was not injected: check your FXML file 'FXML.fxml'.";
        assert openItem != null : "fx:id=\"openItem\" was not injected: check your FXML file 'FXML.fxml'.";
        assert replaceItem != null : "fx:id=\"replaceItem\" was not injected: check your FXML file 'FXML.fxml'.";
        assert saveItem != null : "fx:id=\"saveItem\" was not injected: check your FXML file 'FXML.fxml'.";
        assert searchMenu != null : "fx:id=\"searchMenu\" was not injected: check your FXML file 'FXML.fxml'.";
        assert smallItem != null : "fx:id=\"smallItem\" was not injected: check your FXML file 'FXML.fxml'.";
    }
}
