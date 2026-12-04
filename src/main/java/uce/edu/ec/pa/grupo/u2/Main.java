package uce.edu.ec.pa.grupo.u2;

import java.time.LocalDate;
import java.util.Optional;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import uce.edu.ec.pa.grupo.u2.pedidos.application.ClienteService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.DetallePedidoService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.FacturaService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.PagoService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.PedidoService;
import uce.edu.ec.pa.grupo.u2.pedidos.application.ProductoService;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Cliente;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Factura;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pago;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pedido;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Producto;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private ClienteService clienteService;

    @Inject
    private ProductoService productoService;

    @Inject
    private DetallePedidoService detallePedidoService;

    @Inject
    private PagoService pagoService;

    @Inject
    private FacturaService facturaService;

    @Inject
    private PedidoService pedidoService;

    public static void main(final String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Hello Quakus!");


 
        
        // PEDIDO
        // READ BY NUMBER
        System.out.println("\n========== PEDIDO READ BY NUMBER NAMED NATIVE ==========");

        Optional<Pedido> pedidoByNumber =
                pedidoService.buscarPorNumeroNamedNative("PED-001");

        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado por numero: "
                    + pedidoByNumber.get());
        } else {
            System.out.println("Pedido no encontrado por numero");
        }

        System.out.println("\n========== PEDIDO READ BY PRODUCTO NAMED NATIVE ==========");
        Optional<Pedido> pedidoByProducto =
                pedidoService.buscarPorProductoNamedNative("Xbox Series X");

        if (pedidoByProducto.isPresent()) {
            System.out.println("Pedido encontrado por producto: "
                    + pedidoByProducto.get());
        } else {
            System.out.println("Pedido no encontrado por producto");
        }


        //CLIENTE
        // READ BY NUMBER
        System.out.println("\n========== CLIENTE READ BY CEDULA NAMED NATIVE ==========");

        Optional<Cliente> clienteByCedula = clienteService.buscarPorCedulaNamedNative("0102030405");

        if (clienteByCedula.isPresent()) {
            System.out.println("Cliente encontrado por cedula: "
                    + clienteByCedula.get());
        } else {
            System.out.println("Cliente no encontrado por cedula");
        }

         System.out.println("\n========== CLIENTE READ BY NOMBRE NAMED NATIVE ==========");

        Optional<Cliente> clienteByNombre = clienteService.buscarPorNombreNamedNative("Camilla Corleone");

        if (clienteByNombre.isPresent()) {
            System.out.println("Cliente encontrado por nombre: "
                    + clienteByNombre.get());
        } else {
            System.out.println("Cliente no encontrado por nombre");
        }
       

        //DETALLE PEDIDO
        // READ BY NOMBRE PRODUCTO
        System.out.println("\n========== DETALLE PEDIDO READ BY PRODUCTO NAMED NATIVE ==========");

        Optional<DetallePedido> dPedidoByProducto =
                detallePedidoService.buscarPorNombreProductoNamedNative("Xbox Series X");

        if (dPedidoByProducto.isPresent()) {
            System.out.println("Detalle Pedido encontrado por producto: "
                    + dPedidoByProducto.get());
        } else {
            System.out.println("Detalle Pedido no encontrado por producto");
        }

         System.out.println("\n========== DETALLE PEDIDO READ BY CANTIDAD NAMED NATIVE==========");

        Optional<DetallePedido> dPedidoByCantidad =
                detallePedidoService.buscarPorCantidadNamedNative(2);

        if (dPedidoByCantidad.isPresent()) {
            System.out.println("Detalle Pedido encontrado por cantidad: "
                    + dPedidoByCantidad.get());
        } else {
            System.out.println("Detalle Pedido no encontrado por cantidad");
        }
        

        // FACTURA
        // READ BY NUMBER
        System.out.println("\n========== FACTURA READ BY NUMBER NAMED NATIVE ==========");

        Optional<Factura> factura2 =
                facturaService.buscarPorNumeroNamedNative("FAC-001");

        if (factura2.isPresent()) {
            System.out.println("Factura encontrado por numero: "
                    + factura2.get());
        } else {
            System.out.println("Factura no encontrado por numero");
        }
        
        System.out.println("\n========== FACTURA READ BY FECHA NAMED NATIVE ==========");

        LocalDate fecha = LocalDate.of(2023, 1, 1);
        Optional<Factura> facturaF =
                facturaService.buscarPorFechaNamedNative(fecha);

        if (facturaF.isPresent()) {
            System.out.println("Factura encontrado por fecha: "
                    + facturaF.get());
        } else {
            System.out.println("Factura no encontrado por fecha");
        }
        
        
        // PAGO
        // READ BY METODO PAGO
        System.out.println("\n========== PAGO READ BY METODO PAGO NAMED NATIVE==========");

        Optional<Pago> pagoByMetodo =
                pagoService.buscarPorMetodoPagoNamedNative("Paypal");

        if (pagoByMetodo.isPresent()) {
            System.out.println("Pago encontrado por metodo de pago: "
                    + pagoByMetodo.get());
        } else {
            System.out.println("Pago no encontrado por metodo de pago");
        }

        // READ BY REFERENCIA
        System.out.println("\n========== PAGO READ BY REFERENCIA NAMED NATIVE==========");

        Optional<Pago> pagoByReferencia =
                pagoService.buscarPorReferenciaNamedNative("REF-001");

        if (pagoByReferencia.isPresent()) {
            System.out.println("Pago encontrado por referencia: "
                    + pagoByReferencia.get());
        } else {
            System.out.println("Pago no encontrado por referencia");
        }


        // PRODUCTO
        // READ BY NAME
        System.out.println("\n========== PRODUCTO READ BY NAME NAMED NATIVE==========");

        Optional<Producto> productoByNombre =
                productoService.buscarPorNombreNamedNative("Laptop HP");

        if (productoByNombre.isPresent()) {
            System.out.println("Producto encontrado por nombre: "
                    + productoByNombre.get());
        } else {
            System.out.println("Producto no encontrado por nombre");
        }

        // READ BY STOCK
        System.out.println("\n========== PRODUCTO READ BY STOCK NAMED NATIVE==========");

        Optional<Producto> productoByStock =
                productoService.buscarPorStockNamedNative(10);

        if (productoByStock.isPresent()) {
            System.out.println("Producto encontrado por stock: "
                    + productoByStock.get());
        } else {
            System.out.println("Producto no encontrado por stock");
        }
       


        return 0;
    }
}
