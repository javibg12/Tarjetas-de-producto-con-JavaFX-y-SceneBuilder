package com.example;

import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;

import java.util.function.Consumer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class TarjetaProducto extends VBox {
	
	//Declaro el atributo para guardar la acción que ejecutará el controlador cuando
	//se pulse el botón
	private Consumer <TarjetaProducto> onProductoAñadido;
	
	//Propiedades del producto
	private String nombre;
	private double precio;
	
	//Controles del componente
	private Label lblNombre;
	private Label lblPrecio;
	
	//Declaro los getters y los setters de las propiedades
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}
	

	//Declaro los atributos de los dos botones y del separador
	private Button btnVer;
	private Button btnAñadir;
	private Separator separador;
	
	//Atributo para la imagen
	private ImageView imgProducto;

//Declaro el constructor de la clase
public TarjetaProducto(String nombre, double precio) {
	
	super();
	
	//Inicializo las propiedades
	this.nombre = nombre;
	this.precio = precio;
	
	this.setSpacing(10);
	this.setPadding(new Insets(10));
	this.setAlignment(Pos.CENTER);
	
	//Declaro los elementos y los estilos
	this.lblNombre = new Label("Nombre");
	this.lblNombre.setStyle("-fx-font-size: 16px;" + "-fx-font-weight: bold;");
	
	this.lblPrecio = new Label("0,00 €");
	this.lblPrecio.setStyle("-fx-text-fill: green;" + "-fx-font-size: 14px;");
	
	this.separador = new Separator();
	
	this.btnVer = new Button("Ver producto");
	this.btnVer.setMaxWidth(Double.MAX_VALUE);
	
	this.btnAñadir = new Button("Añadir producto al carrito");
	this.btnAñadir.setMaxWidth(Double.MAX_VALUE);
	
	ImageView iconoCarrito = new ImageView(
		    new Image(getClass().getResourceAsStream("/imagenes/carrito_compra.png"))
	);

	iconoCarrito.setFitWidth(20);
	iconoCarrito.setFitHeight(20);
	iconoCarrito.setPreserveRatio(true);
	
	this.btnAñadir.setGraphic(iconoCarrito);
	this.btnAñadir.setGraphicTextGap(10);
	
	ImageView iconoVerProducto = new ImageView(
		    new Image(getClass().getResourceAsStream("/imagenes/ver_producto.png"))
	);

	iconoVerProducto.setFitWidth(20);
	iconoVerProducto.setFitHeight(20);
	iconoVerProducto.setPreserveRatio(true);
	
	this.btnVer.setGraphic(iconoVerProducto);
	this.btnVer.setGraphicTextGap(10);

	//En el constructor, después de los demás controles
	this.imgProducto = new ImageView();
	this.imgProducto.setFitWidth(150);
	this.imgProducto.setFitHeight(100);
	this.imgProducto.setPreserveRatio(true);
	
	//Asignar el evento de click
	this.btnVer.setOnAction(e -> {
		
		this.mostrarDetalle(imgProducto);
		this.btnVer.setText("Visto");
		this.btnVer.setDisable(true);
		
	});
	
	this.btnAñadir.setOnAction(e -> {
		
		if(this.onProductoAñadido != null) {
			
			onProductoAñadido.accept(this);
			
		}
		
	});
	
	this.getChildren().addAll(this.imgProducto,
							  this.lblNombre, 
							  this.lblPrecio,
							  this.separador,
							  this.btnVer,
							  this.btnAñadir);
	
	// 1. Formato de precio personalizado
	this.lblPrecio.setText(String.format(
	    "%.2f €", this.precio));

	// 2. Cambiar estilo del botón al pasar
	// el ratón por encima
	this.btnVer.setOnMouseEntered(e -> {
	    this.btnVer.setStyle(
	        "-fx-background-color: #2196F3;" 
	        + "-fx-text-fill: white;"
	        + "-fx-cursor: hand;"
	        + "-fx-font-weight: bold;"
	    );
	});

	this.btnVer.setOnMouseExited(e -> {
	    this.btnVer.setStyle(
	        "-fx-background-color: #1976D2;"
	        + "-fx-text-fill: white;"
	        + "-fx-font-weight: bold;"
	    );
	});
	
	this.btnAñadir.setOnMouseEntered(e -> {
	    this.btnAñadir.setStyle(
	        "-fx-background-color: #2196F3;" 
	        + "-fx-text-fill: white;"
	        + "-fx-cursor: hand;"
	        + "-fx-font-weight: bold;"
	    );
	});

	this.btnAñadir.setOnMouseExited(e -> {
	    this.btnAñadir.setStyle(
	        "-fx-background-color: #1976D2;"
	        + "-fx-text-fill: white;"
	        + "-fx-font-weight: bold;"
	    );
	});
	

	//Llamo a los métodos creados
	this.actualizarDatos();
	


	
	
}

//Declaro el método que recogerá la acción
public void setOnProductoAñadido(Consumer <TarjetaProducto> accion) {
	
	this.onProductoAñadido = accion;
	
}


//Declaro el método que declarará los datos
private void actualizarDatos() {
	
	this.lblNombre.setText(this.nombre);
	this.lblNombre.setStyle("-fx-font-size: 16px;" +
							"-fx-font-weight: bold;");
	
	this.lblPrecio.setText(String.format("%.2f €", this.precio));
	this.lblPrecio.setStyle("-fx-text-fill: green;" + "fx-font-size: 14px;");
	
}

//Declaro el método que incluirá las imágenes de los productos del contenedor
public void setImagen(String ruta) {
	
	try {
		
		Image imagen = new Image(getClass().getResourceAsStream(ruta));
		
		this.imgProducto.setImage(imagen);
		
	} catch (Exception e) {
		
		System.out.println("No se pudo cargar la imagen: " + ruta);
		
	}
	
	this.setSpacing(10);
	this.setPadding(new Insets(15));
	this.setAlignment(Pos.CENTER);
	
	//Estilo del contenedor (tarjeta)
	this.setStyle(
			"-fx-background-color: white;" + 
			"-fx-border-color: #d0d0d0;" +
			"-fx-border-radius: 10px;" +
			"-fx-padding: 15px;" +
			"-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2;");
	
	// Estilo de los textos y botón
	this.lblNombre.setStyle("-fx-font-size: 18px;" + "-fx-font-weight: bold;");
	this.lblPrecio.setStyle("-fx-font-size: 16px;" + "-fx-text-fill: #2e7d32;" + "-fx-font-weight: bold;");
	this.btnVer.setStyle("-fx-background-color: #1976d2;" + "-fx-text-fill: white;" + "-fx-font-weight: bold;" + "-fx-background-radius: 5px;");
	this.btnAñadir.setStyle("-fx-background-color: #1976d2;" + "-fx-text-fill: white;" + "-fx-font-weight: bold;" + "-fx-background-radius: 5px;");
	
	
}

	//Método que se ejecutará al pulsar el botón ver producto
	private void mostrarDetalle(ImageView imagen) {
		
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Detalle del producto");
		alert.setHeaderText(null);
	    String mensaje = "Nombre: " + this.nombre +
                "\nPrecio: " + String.format("%.2f €", this.precio);
		
		alert.setContentText(mensaje);
		alert.showAndWait();
		
	}

}
