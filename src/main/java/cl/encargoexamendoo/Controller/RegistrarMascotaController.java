package cl.encargoexamendoo.Controller;

import cl.encargoexamendoo.dao.MascotasDAO;
import cl.encargoexamendoo.dao.PersistenciaException;
import cl.encargoexamendoo.model.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class RegistrarMascotaController {
    private int serie = 1000;
    MascotasDAO mascotasDAO = new MascotasDAO();
    private Mascota mascotaEnEdicion = null;

    @FXML private ComboBox<String> tipoMascotas;
    @FXML private TextField nombreMascota;
    @FXML private TextField edadMascotas;
    @FXML private TextField pesoMascotas;
    @FXML private ComboBox<Tutor> cbSelectTutor;
    @FXML private ComboBox<String> cbSelectEstado;
    @FXML private Label lblMsg;

    @FXML private GridPane gpPerro;
    @FXML private GridPane gpGato;
    @FXML private GridPane gpExotico;

    @FXML private TextField razaPerro;
    @FXML private ComboBox<String> tamanioPerro;

    @FXML private ComboBox<String> pelajeGato;
    @FXML private CheckBox ckTieneChip;

    @FXML private ComboBox<String> tipoExotico;
    @FXML private CheckBox tieneHabitatTermico;

    @FXML private Button btnRegistrar;

    @FXML private Button irRegistrarTutor;
    @FXML private Button irDatosMascotas;

    @FXML
    public void initialize() {
        tipoMascotas.getItems().addAll("Perro", "Gato", "Exótico");
        tamanioPerro.getItems().addAll("Pequeño", "Mediano", "Grande");
        pelajeGato.getItems().addAll("Corto", "Largo", "Sin pelo");
        tipoExotico.getItems().addAll("Ave", "Reptil", "Roedor");
        cbSelectEstado.getItems().addAll("Ingresado", "En tratamiento", "De alta", "Entregado");

        try {
            cbSelectTutor.getItems().addAll(mascotasDAO.ListarTutores());
            serie = mascotasDAO.obtenerCodigo();
        } catch (Exception e) {
            lblMsg.setText("Error al cargar Tutores: " + e.getMessage());
        }

        tipoMascotas.valueProperty().addListener((obs, anterior, seleccionado) -> {
            limpiarCamposEspecificos();
            mostrarPanelSegunTipo(seleccionado);
        });
    }

    private void mostrarPanelSegunTipo(String tipo) {
        configurarGrid(gpPerro, "Perro".equalsIgnoreCase(tipo));
        configurarGrid(gpGato, "Gato".equalsIgnoreCase(tipo));
        configurarGrid(gpExotico, "Exótico".equalsIgnoreCase(tipo));
    }

    private void configurarGrid(GridPane gridPane, boolean activo) {
        gridPane.setVisible(activo);
        gridPane.setManaged(activo);
        gridPane.setDisable(!activo);
    }

    @FXML
    private void onMascotaRegistro(ActionEvent event) {
        Tutor tutorSeleccionado = cbSelectTutor.getValue();
        String tipo = tipoMascotas.getValue();
        String nombre = nombreMascota.getText().trim();
        if (tipo == null || nombre.isBlank()
                || edadMascotas.getText().isBlank()
                || pesoMascotas.getText().isBlank()
                || (mascotaEnEdicion == null && tutorSeleccionado == null)) {
            lblMsg.setText("Ingresar los datos de la mascota.");
            return;
        }

        try {
            int edad = Integer.parseInt(edadMascotas.getText().trim());
            double peso = Double.parseDouble(pesoMascotas.getText().trim());

            if (edad < 0) {
                lblMsg.setText("La edad no puede ser negativa.");
                return;
            }

            if (peso <= 0) {
                lblMsg.setText("El peso debe ser mayor a 0.");
                return;
            }

            if ("Perro".equalsIgnoreCase(tipo)) {
                if (razaPerro.getText() == null || razaPerro.getText().trim().isBlank()) {
                    lblMsg.setText("Escriba la raza del perro.");
                    return;
                }
                if (tamanioPerro.getValue() == null) {
                    lblMsg.setText("Debe seleccionar el tamaño del perro.");
                    return;
                }
            } else if ("Gato".equalsIgnoreCase(tipo)) {
                if (pelajeGato.getValue() == null) {
                    lblMsg.setText("Debe seleccionar el pelaje del gato.");
                    return;
                }
            } else if ("Exótico".equalsIgnoreCase(tipo)) {
                if (tipoExotico.getValue() == null) {
                    lblMsg.setText("Seleccione la especie de animal exótico.");
                    return;
                }
            }

            if (mascotaEnEdicion != null) {
                mascotaEnEdicion.setNombre(nombre);
                mascotaEnEdicion.setEdad(edad);
                mascotaEnEdicion.setPeso(peso);
                if (cbSelectEstado.getValue() != null) {
                    mascotaEnEdicion.setEstado(cbSelectEstado.getValue());
                }

                if (mascotaEnEdicion instanceof Perro perro) {
                    perro.setRaza(razaPerro.getText().trim());
                    perro.setTamanio(tamanioPerro.getValue());
                } else if (mascotaEnEdicion instanceof Gato gato) {
                    gato.setTipoPelaje(pelajeGato.getValue());
                    gato.setTieneChip(ckTieneChip.isSelected());
                } else if (mascotaEnEdicion instanceof Exotico exotico) {
                    exotico.setEspecie(tipoExotico.getValue());
                    exotico.setHabitatTermico(tieneHabitatTermico.isSelected());
                }

                mascotasDAO.ActualizarMascota(mascotaEnEdicion);
                mascotaEnEdicion = null;
                abrirStage("/cl/encargoexamendoo/DatosMascota-view.fxml", "Listado de Mascotas", event);
                return;
            }

            String nuevaFicha = "VET" + serie;
            Mascota nuevaMascota = switch (tipo) {
                case "Perro" -> new Perro(nuevaFicha, 1, nombre, edad, peso,
                        cbSelectEstado.getValue(), razaPerro.getText().trim(), tamanioPerro.getValue());
                case "Gato" -> new Gato(nuevaFicha, 2, nombre, edad, peso,
                        cbSelectEstado.getValue(), pelajeGato.getValue(), ckTieneChip.isSelected());
                case "Exótico" -> new Exotico(nuevaFicha, 3, nombre, edad, peso,
                        cbSelectEstado.getValue(), tipoExotico.getValue());
                default -> null;
            };

            if (nuevaMascota != null) {
                if (!AsociarMascotaConTutor(nuevaMascota, tutorSeleccionado)) {
                    return;
                }
                mascotasDAO.AgregarMascotas(nuevaMascota);
                tutorSeleccionado.setCantMascota(tutorSeleccionado.getCantMascota() + 1);
                serie++;
                lblMsg.setText("Mascota registrada correctamente (" + nuevaFicha + ").");
            }
        } catch (NumberFormatException e) {
            lblMsg.setText("Edad y peso deben ser números válidos.");
        } catch (PersistenciaException e) {
            lblMsg.setText("Error de base de datos: " + e.getMessage());
        }
    }

    public boolean AsociarMascotaConTutor(Mascota mascota, Tutor tutor) {
        if (tutor.getCantMascota() >= 3) {
            lblMsg.setText("Excede la capacidad máxima de mascotas del tutor (máximo 3).");
            return false;
        }
        mascota.setRut(tutor.getRut());
        return true;
    }

    @FXML
    private void onIrRegistrarTutor(ActionEvent event) {
        abrirStage("/cl/encargoexamendoo/RegistrarTutor-view.fxml", "Registrar Tutor", event);
    }

    @FXML
    private void onIrDatosMascotas(ActionEvent event) {
        abrirStage("/cl/encargoexamendoo/DatosMascota-view.fxml", "Listado de Mascotas", event);
    }

    private void limpiarCamposEspecificos() {
        razaPerro.clear();
        tamanioPerro.getSelectionModel().clearSelection();

        pelajeGato.getSelectionModel().clearSelection();
        ckTieneChip.setSelected(false);

        tipoExotico.getSelectionModel().clearSelection();
        tieneHabitatTermico.setSelected(false);
    }

    private void abrirStage(String ruta, String titulo, ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent root = loader.load();

            Stage ventana = new Stage();
            ventana.setTitle(titulo);
            ventana.setScene(new Scene(root));
            Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
            ventanaActual.close();
            ventana.initModality(Modality.WINDOW_MODAL);
            ventana.setResizable(false);

            ventana.show();

        } catch (IOException e) {
            lblMsg.setText("Error al cargar vista: " + ruta);
            e.printStackTrace();
        }
    }

    public void cargarMascotaParaEditar(Mascota mascota) {
        this.mascotaEnEdicion = mascota;

        if (mascota instanceof Perro) {
            tipoMascotas.setValue("Perro");
        } else if (mascota instanceof Gato) {
            tipoMascotas.setValue("Gato");
        } else if (mascota instanceof Exotico) {
            tipoMascotas.setValue("Exótico");
        }

        nombreMascota.setText(mascota.getNombre());
        edadMascotas.setText(String.valueOf(mascota.getEdad()));
        pesoMascotas.setText(String.valueOf(mascota.getPeso()));
        cbSelectEstado.setValue(mascota.getEstado());

        if (mascota instanceof Perro perro) {
            razaPerro.setText(perro.getRaza());
            tamanioPerro.setValue(perro.getTamanio());
        } else if (mascota instanceof Gato gato) {
            pelajeGato.setValue(gato.getTipoPelaje());
            ckTieneChip.setSelected(gato.isTieneChip());
        } else if (mascota instanceof Exotico exotico) {
            tipoExotico.setValue(exotico.getEspecie());
            tieneHabitatTermico.setSelected(exotico.isHabitatTermico());
        }

        tipoMascotas.setDisable(true);
        cbSelectTutor.setDisable(true);
        btnRegistrar.setText("Guardar Cambios");
    }
}