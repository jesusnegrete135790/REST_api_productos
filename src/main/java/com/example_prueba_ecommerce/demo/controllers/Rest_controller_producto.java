package com.example_prueba_ecommerce.demo.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example_prueba_ecommerce.demo.Model.Producto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;





@RestController
public class Rest_controller_producto {


    // simulando informacion de una base de datos 
    private List<Producto> productos = new ArrayList<>(Arrays.asList(
        new Producto(1, 10, 5000.50, "PC", "PC basica de escritorio"),
        new Producto(2, 20, 500.00, "Mouse", "Mouse basica de escritorio")

    ));

    @GetMapping("/getproductos")    
    public ResponseEntity<List<Producto>> mostrarProductos() {
        // El if para evitar duplicar productos cada vez que se hace una petición
        if (productos.isEmpty()) {
            productos.add(new Producto(1, 10, 5000.50, "PC", "PC basica de escritorio"));
            productos.add(new Producto(2, 20, 500.00, "Mouse", "Mouse basica de escritorio"));
        }
    
        return ResponseEntity.ok(productos); // Devuelve 200 OK con la lista
    }
    

    
    @PostMapping("/postproducto")
    public ResponseEntity<String> Agregar_producto(@RequestBody Producto producto) {
        
        productos.add(producto);
        return ResponseEntity.ok("El producto " + producto + " se agrego con exito");

    }
    
    @PutMapping("/putproducto/{id}")
    public ResponseEntity<Producto> modificarProductos(@PathVariable int id, @RequestBody Producto producto) {
        
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            if (p.getId() == id) {
                // Actualizamos el producto
                p.setNombre(producto.getNombre());
                p.setDescripcion(producto.getDescripcion());
                p.setPrecio(producto.getPrecio());
                p.setCantidad(producto.getCantidad());
                
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }
    


    @DeleteMapping("/deleteproducto/{id}")
    public ResponseEntity<Producto> borrarProducto(@PathVariable int id){
        
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            if (p.getId() == id) {
                
                productos.remove(i);
                return ResponseEntity.ok(p);
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }
}
