package pe.edu.gestion.pedido;
import jakarta.validation.Valid;import jakarta.validation.constraints.*;import org.springframework.web.bind.annotation.*;import java.math.BigDecimal;import java.util.*;
@RestController @RequestMapping("/api/pedidos") public class PedidoController {private final PedidoService s;public PedidoController(PedidoService s){this.s=s;}
 public record CrearPedido(@NotBlank String cliente,@NotBlank String producto,@Min(1) int cantidad,@DecimalMin("0.01") BigDecimal precioUnitario){}
 @PostMapping public Pedido crear(@Valid @RequestBody CrearPedido r){return s.crear(r.cliente(),r.producto(),r.cantidad(),r.precioUnitario());}
 @GetMapping public List<Pedido> listar(){return s.listar();} @GetMapping("/{id}") public Pedido buscar(@PathVariable UUID id){return s.buscar(id);}}
