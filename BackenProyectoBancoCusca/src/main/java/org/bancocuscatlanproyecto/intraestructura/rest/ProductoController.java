package org.bancocuscatlanproyecto.intraestructura.rest;

import lombok.extern.slf4j.Slf4j;
import org.bancocuscatlanproyecto.aplication.ProductoServicio;
import org.bancocuscatlanproyecto.domain.model.Producto;
import org.bancocuscatlanproyecto.intraestructura.mapper.ProductoMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
//http://localhost:8085
@RequestMapping("/api/v1/admin/productos")
@Slf4j
@CrossOrigin(origins = "http://localhost:4200")
public class ProductoController {

        private final ProductoServicio productoService;

        public ProductoController(ProductoServicio productoServicio, ProductoMapper productoMapper) {
            this.productoService = productoServicio;

        }

        @PostMapping
        public ResponseEntity<Producto> save(@RequestBody Producto producto) {   //Convertir de json a user
//        public ResponseEntity<Producto> save(//@RequestParam("id") Integer id,
//                                             @RequestParam("nombre") String nombre,
//                                             @RequestParam("codigo") String codigo,
//                                             @RequestParam("descripcion") String descripcion,
//                                             @RequestParam("precio") BigDecimal precio,
//                                             @RequestParam("imagenurl") String imagenurl,
//                                             @RequestParam("userId") Integer userId,
//                                             @RequestParam("idCategoria") Integer idCategoria,
//                                             @RequestParam("idEstadoRepuesto") Integer idEstadoRepuesto
//
//                                             ){   //Convertir a obj tipo producto
//
//            Producto producto = new Producto();
////            producto.setId(id);
//            producto.setCodigo(codigo);
//            producto.setNombre(nombre);
//            producto.setDescripcion(descripcion);
//            producto.setPrecio(precio);
//            producto.setUserId(userId);
//            producto.setIdCategoria(idCategoria);
//            producto.setIdEstadoRepuesto(idEstadoRepuesto);
//            producto.setImagenurl(imagenurl);

            log.info("Nombre producto: {}", producto.getNombre());
            return new ResponseEntity<>(productoService.save(producto), HttpStatus.CREATED);
        }

        @GetMapping("/{id}")
        public ResponseEntity<Producto> findById(@PathVariable Integer id) {  //Convertir la variable
            return ResponseEntity.ok(productoService.findById(id));
        }

        @GetMapping
        public ResponseEntity<Iterable<Producto>> findAll() {
            return ResponseEntity.ok(productoService.findAll());
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<HttpStatus> deleteById(@PathVariable Integer id) {
            productoService.deleteByid(id);
            return ResponseEntity.ok().build();
        }


    }

