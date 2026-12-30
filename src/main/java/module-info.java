module ec.edu.espoch.calculadorainterface {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens ec.edu.espoch.calculadorainterface to javafx.fxml;
    opens ec.edu.espoch.calculadorainterface.controller.interfaces to javafx.fxml;

    exports ec.edu.espoch.calculadorainterface;
    exports ec.edu.espoch.calculadorainterface.controller.interfaces;
    exports ec.edu.espoch.calculadorainterface.model.object;
    exports ec.edu.espoch.calculadorainterface.model.queue;
    exports ec.edu.espoch.calculadorainterface.model.stack;
}