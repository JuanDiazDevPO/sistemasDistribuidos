package co.edu.unbosque.shopease_app.controller;

import co.edu.unbosque.shopease_app.model.ProveedorModel;
import co.edu.unbosque.shopease_app.service.ProveedorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Transactional
@CrossOrigin(origins = { "http://localhost:8090", "http://localhost:8080", "*" })
@RestController
@RequestMapping("/Proveedor")
public class ProveedorController {

    @Autowired
    ProveedorService ProveedorService;

    @PostMapping("/crear")
    @Operation(summary = "Crear Proveedor", description = "Crea una categoría de acuerdo a un cuerpo JSON.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa", content = @Content(schema = @Schema(implementation = ProveedorModel.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<String> crearProveedor(@RequestBody ProveedorModel Proveedor) {
        try {

            ProveedorModel nuevaProveedor = ProveedorService.saveProveedor(Proveedor);
            return ResponseEntity.ok("Se insertó la categoría");
        } catch (Exception e) {
            e.printStackTrace(); // Considera usar un logger en lugar de imprimir la traza
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al guardar la categoría: " + e.getMessage());
        }
    }
    @GetMapping("/listar")
    @Operation(summary = "Obtener lista de Proveedors ", description = "Obtener lista de Proveedors")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Proveedors encontradas"),
            @ApiResponse(responseCode = "404", description = "Proveedors no encontradas")
    })
    public ResponseEntity<List<ProveedorModel>> listarTodasProveedors() {
        List <ProveedorModel> Proveedor = ProveedorService.findAll();
        if (Proveedor != null) {
            return ResponseEntity.ok(Proveedor);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @PutMapping("/actualizar/{id}")
    @Operation(summary = "Actualizar una Proveedor", description = "Actualiza un Proveedor existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Proveedor actualizado exitosamente", content = @Content(schema = @Schema(implementation = ProveedorModel.class))),
            @ApiResponse(responseCode = "404", description = "Proveedor no encontrado", content = @Content(schema = @Schema(implementation = String.class)))
    })
    public ResponseEntity<ProveedorModel> actualizarProveedor(@PathVariable int id, @RequestBody ProveedorModel ProveedorModel) {

        ProveedorModel actualizarProveedor= ProveedorService.updateProveedor(id,ProveedorModel);
        if (actualizarProveedor != null) {
            return ResponseEntity.ok(actualizarProveedor);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @DeleteMapping("/eliminar/{id}")
    @Operation(summary = "Eliminar Categoría", description = "Elimina una categoría por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Categoría eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Categoría no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<String> eliminarProveedor(@PathVariable int id) {
        try {
            boolean isRemoved = ProveedorService.deleteProveedor(id);
            if (isRemoved) {
                return ResponseEntity.ok("Categoría eliminada exitosamente.");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Categoría no encontrada.");
            }
        } catch (Exception e) {
            e.printStackTrace(); // Considera usar un logger
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al eliminar la categoría: " + e.getMessage());
        }
    }
}
