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


 
        // READ (BUSCAR POR ID)
        System.out.println("\n========== PEDIDO READ POR ID ==========");

        Optional<Pedido> pedido = pedidoService.buscarPorId(1);

        if (pedido.isPresent()) {
            System.out.println("Pedido encontrado: " + pedido.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        // READ BY NUMBER
        System.out.println("\n========== PEDIDO READ BY NUMBER ==========");

        Optional<Pedido> pedidoByNumber =
                pedidoService.buscarPorNumero("PED-001");

        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado por numero: "
                    + pedidoByNumber.get());
        } else {
            System.out.println("Pedido no encontrado por numero");
        }

        //CLIENTE
        // READ (BUSCAR POR ID)
        System.out.println("\n==========  CLIENTE READ BY ID ==========");

        Optional<Cliente> cliente = clienteService.buscarPorId(2);

        if (cliente.isPresent()) {
            System.out.println("Cliente encontrado: " + cliente.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        // READ BY NUMBER
        System.out.println("\n========== CLIENTE READ BY CEDULA ==========");

        Optional<Cliente> clienteByCedula = clienteService.buscarPorCedula("1722568942");

        if (clienteByCedula.isPresent()) {
            System.out.println("Cliente encontrado por cedula: "
                    + clienteByCedula.get());
        } else {
            System.out.println("Cliente no encontrado por cedula");
        }

        //DETALLE PEDIDO
        // READ (BUSCAR POR ID)
        System.out.println("\n========== DETALLE PEDIDO READ POR ID ==========");

        Optional<DetallePedido> detallePedido = detallePedidoService.buscarPorId(2);

        if (detallePedido.isPresent()) {
            System.out.println("Detalle Pedido encontrado: " + detallePedido.get());
        } else {
            System.out.println("Detalle Pedido no encontrado");
        }

        // READ BY NUMBER
        System.out.println("\n========== DETALLE PEDIDO READ BY PRODUCTO ==========");

        Optional<DetallePedido> dPedidoByProducto =
                detallePedidoService.buscarPorNombreProducto("Xbox");

        if (dPedidoByProducto.isPresent()) {
            System.out.println("Detalle Pedido encontrado por producto: "
                    + dPedidoByProducto.get());
        } else {
            System.out.println("Detalle Pedido no encontrado por producto");
        }

        // FACTURA
        // READ (BUSCAR POR ID)
        System.out.println("\n========== FACTURA READ POR ID ==========");

        Optional<Factura> factura = facturaService.buscarPorId(2);

        if (factura.isPresent()) {
            System.out.println("Factura encontrado: " + factura.get());
        } else {
            System.out.println("Factura no encontrado");
        }

        // READ BY NUMBER
        System.out.println("\n========== FACTURA READ BY NUMBER ==========");

        Optional<Factura> factura2 =
                facturaService.buscarPorNumero("FAC-001");

        if (factura2.isPresent()) {
            System.out.println("Factura encontrado por numero: "
                    + factura2.get());
        } else {
            System.out.println("Factura no encontrado por numero");
        }

        // PAGO
        // READ (BUSCAR POR ID)
        System.out.println("\n========== PAGO READ POR ID ==========");

        Optional<Pago> pago = pagoService.buscarPorId(1);

        if (pago.isPresent()) {
            System.out.println("Pago encontrado: " + pago.get());
        } else {
            System.out.println("Pago no encontrado");
        }

        // READ BY NUMBER
        System.out.println("\n========== PAGO READ BY METODO PAGO ==========");

        Optional<Pago> pagoByMetodo =
                pagoService.buscarPorMetodoPago("Paypal");

        if (pagoByMetodo.isPresent()) {
            System.out.println("Pago encontrado por metodo de pago: "
                    + pagoByMetodo.get());
        } else {
            System.out.println("Pago no encontrado por metodo de pago");
        }

        // PRODUCTO
        // READ (BUSCAR POR ID)
        System.out.println("\n========== PRODUCTO READ POR ID ==========");

        Optional<Producto> producto = productoService.buscarPorId(1);

        if (producto.isPresent()) {
            System.out.println("Producto encontrado: " + producto.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        // READ BY NUMBER
        System.out.println("\n========== PRODUCTO READ BY NAME ==========");

        Optional<Producto> productoByNombre =
                productoService.buscarPorNombre("Laptop HP");

        if (productoByNombre.isPresent()) {
            System.out.println("Producto encontrado por nombre: "
                    + productoByNombre.get());
        } else {
            System.out.println("Producto no encontrado por nombre");
        }

        



        return 0;
    }
}
