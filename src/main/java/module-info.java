module cl.encargoexamendoo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.encargoexamendoo.Controller to javafx.fxml;
    opens cl.encargoexamendoo to javafx.fxml;
    exports cl.encargoexamendoo;
}