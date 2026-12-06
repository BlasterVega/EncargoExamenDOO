module cl.encargoexamendoo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;

    opens cl.encargoexamendoo.Controller to javafx.fxml;
    opens cl.encargoexamendoo.model to javafx.base;
    opens cl.encargoexamendoo to javafx.fxml;
    exports cl.encargoexamendoo;
}
