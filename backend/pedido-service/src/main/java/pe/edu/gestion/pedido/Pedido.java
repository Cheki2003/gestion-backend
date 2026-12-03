package pe.edu.gestion.pedido;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;import java.util.UUID;
@Entity @Table(name="pedidos") public class Pedido {@Id private UUID id; @Column(nullable=false) private String cliente; @Column(nullable=false) private String producto; private int cantidad; private BigDecimal total; private String estado; private Instant creadoEn;
 protected Pedido(){} public Pedido(String c,String p,int n,BigDecimal t){id=UUID.randomUUID();cliente=c;producto=p;cantidad=n;total=t;estado="CREADO";creadoEn=Instant.now();}
 public UUID getId(){return id;} public String getCliente(){return cliente;} public String getProducto(){return producto;} public int getCantidad(){return cantidad;} public BigDecimal getTotal(){return total;} public String getEstado(){return estado;} public Instant getCreadoEn(){return creadoEn;} public void setEstado(String e){estado=e;}}
