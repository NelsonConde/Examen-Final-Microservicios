package co.edu.ufps.medicos;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    private final MedicoRepository repositorio;

    public MedicoController(MedicoRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Medico> listar(@RequestParam(name = "nombre", required = false) String nombre) {
        if (nombre != null) {
            return repositorio.findByNombreContainingIgnoreCase(nombre);
        }
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Medico obtener(@PathVariable("id") Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Medico " + id + " no encontrado"));
    }

    // POST /medicos
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Medico crear(@Valid @RequestBody Medico medico) {
        try {
            Medico savedItem = repositorio.save(medico);
            return new ResponseEntity<>(savedItem, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.status(400).build();
        }
    }

}