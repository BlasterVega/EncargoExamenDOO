module cl.encargoexamendoo {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.encargoexamendoo to javafx.fxml;
    exports cl.encargoexamendoo;
}