package co.edu.unbosque.shopease_app.service;

import co.edu.unbosque.shopease_app.model.ProveedorModel;
import co.edu.unbosque.shopease_app.repository.ProveedorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProveedorService {

    private final Logger logger = LoggerFactory.getLogger(ProveedorModel.class);
    @Autowired
    private ProveedorRepository ProveedorRepository;


    public ProveedorModel saveProveedor(ProveedorModel Proveedors) {

        ProveedorModel ProveedorModel = ProveedorRepository.save(Proveedors);
        return ProveedorModel;
    }

    public ProveedorModel updateProveedor(int id, ProveedorModel Proveedor) {
        if (ProveedorRepository.existsById(id)) {
            Proveedor.setId_Proveedor(id);
            return ProveedorRepository.save(Proveedor);
        } else {
            return null;
        }

    }

    public Boolean deleteProveedor(int id) {
        if (ProveedorRepository.existsById(id)) { // Verifica si la categoría existe
            ProveedorRepository.deleteById(id); // Elimina directamente por id
            return true;
        } else {
            throw new EntityNotFoundException("La categoría con ID " + id + " no existe.");
        }
    }

    public List<ProveedorModel> findAll(){
        return ProveedorRepository.findAll();
    }

}
