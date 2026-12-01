package com.example;

import java.io.File;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {
	
	//Declaro las variables y los elementos del controlador
	private int totalProductos = 0;
	private Label lblCarrito;
	private Label lblUltimo;
	private Label lblPrecioTotal;
	private double precioTotalCarrito = 0;
	private ImageView imgCarrito;
	
	//Declaro el método que actualizará el carrito con el producto pasado por parámetro
	private void actualizarCarrito(TarjetaProducto tarjeta) {
		
		//Recogerá el total de productos añadidos, el último producto añadido, y el total de precio del carrito
		totalProductos++;
		lblCarrito.setText(String.format("Carrito: %d\n productos", totalProductos));
		lblUltimo.setText("Último añadido: " + tarjeta.getNombre());
		
		precioTotalCarrito += tarjeta.getPrecio();
		lblPrecioTotal.setText("Precio total del carrito: " + precioTotalCarrito + "€");

		
	}
	
	//Declaro el método que creará el HBOX que contendrá el apartado del carrito
	private HBox crearBarraCarrito() {
		
		//Creo el HBOX
		HBox carro = new HBox(20);
	    carro.setPadding(new Insets(20));
	    carro.setAlignment(Pos.CENTER);
	    
	    //Declaro la imagen para añadirla al contenedor del carrito y sus medidas y estilos
		ImageView imgCarrito = new ImageView(
			    new Image(getClass().getResourceAsStream("/imagenes/carrito.png"))
		);

		imgCarrito.setFitWidth(40);
		imgCarrito.setFitHeight(40);
		imgCarrito.setPreserveRatio(true);

	    carro.setStyle(
	        "-fx-background-color: #85BCCC;" +
	        "-fx-background-radius: 12px;"
	    );
	    
	    //Se añaden los estilos de los elementos del contenedor

	    lblCarrito.setStyle(
	        "-fx-text-fill: white;" +
	        "-fx-font-size: 14px;" +
	        "-fx-font-weight: bold;"
	    );

	    lblUltimo.setStyle(
	        "-fx-text-fill: #2D54A8;" +
	        "-fx-font-size: 14px;"+
	        "-fx-font-weight: bold;"
	    );

	    lblPrecioTotal.setStyle(
	        "-fx-text-fill: #46784D;" +
	        "-fx-font-size: 14px;" +
	        "-fx-font-weight: bold;"
	    );
		
	    //Se añaden los elementos al contenedor y devuelve el HBOX del contenedor creado
		carro.getChildren().addAll(imgCarrito, lblCarrito, lblUltimo, lblPrecioTotal);
		return carro;

		
	}
	
	@Override
	public void start(Stage stage) {   
		
		//Contenedor para las tarjetas
		HBox contenedor = new HBox();
		contenedor.setPadding(new Insets(20));
		contenedor.setAlignment(Pos.CENTER);
		
		//Creo varias tarjetas
		TarjetaProducto t1 = new TarjetaProducto("Portátil Pro", 799.00);
		t1.setImagen("/imagenes/portatil.jpg");
		t1.setOnProductoAñadido(tarjeta -> {
			actualizarCarrito(tarjeta);
		});
		
		TarjetaProducto t2 = new TarjetaProducto("Monitor 27\"\"", 289.00);
		t2.setImagen("/imagenes/monitor.jfif");
		t2.setOnProductoAñadido(tarjeta -> {
			actualizarCarrito(tarjeta);
		});
		TarjetaProducto t3 = new TarjetaProducto("Teclado Mecánico", 99.00);
		t3.setImagen("/imagenes/teclado.jpg");
		t3.setOnProductoAñadido(tarjeta -> {
			actualizarCarrito(tarjeta);
		});
		
		//Añado las tarjetas al contenedor
		contenedor.getChildren().addAll(t1, t2, t3);
		
		//Creo la VBOX para añadir el contenedor del carrito y el contenedor de las tarjetas
		VBox raiz = new VBox(15);
		raiz.setPadding(new Insets(20));
		lblCarrito = new Label("Carrito: 0 productos");
		lblUltimo = new Label("Último añadido: --");
		lblPrecioTotal = new Label("Precio total del carrito: --");
		
		//Creación de las tarjetas
		
		raiz.getChildren().addAll(crearBarraCarrito(), contenedor);
		
		//Declaro la escena y le asigno el título y lo muestro
		//Escena y ventana
		//Scene escena = new Scene(contenedor);
		Scene escena = new Scene(raiz);
		stage.setTitle("Catálogo de productos");
		stage.setScene(escena);
		stage.show();
	}
    
    
}
