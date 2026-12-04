package uce.edu.ec.pa.grupo.u2;

import java.util.List;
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
        System.out.println("\n========== PEDIDO READ BY NUMBER NATIVE ==========");

        Optional<Pedido> pedidoByNumber =
                pedidoService.buscarPorNumeroNative("PED-001");

        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado por numero: "
                    + pedidoByNumber.get());
        } else {
            System.out.println("Pedido no encontrado por numero");
        }

        // BUSCAR TODO NATIVE
        System.out.println(" PEDIDO BUSCAR TODO NATIVE");
        List<Pedido> lista2 = this.pedidoService.buscarTodoNative();
        for (Pedido x1 : lista2) {
            System.out.println(x1.toString());
        }


        //CLIENTE
        // READ BY NUMBER
        System.out.println("\n========== CLIENTE READ BY CEDULA NATIVE ==========");

        Optional<Cliente> clienteByCedula = clienteService.buscarPorCedulaNative("0102030405");

        if (clienteByCedula.isPresent()) {
            System.out.println("Cliente encontrado por cedula: "
                    + clienteByCedula.get());
        } else {
            System.out.println("Cliente no encontrado por cedula");
        }
        // BUSCAR TODO NATIVE
        System.out.println("========== CLIENTE BUSCAR TODO NATIVE ==========");
        List<Cliente> listaC = this.clienteService.buscarTodoNative();
        for (Cliente x1 : listaC) {
            System.out.println(x1.toString());
        }

        //DETALLE PEDIDO
        // READ BY NOMBRE PRODUCTO
        System.out.println("\n========== DETALLE PEDIDO READ BY PRODUCTO ==========");

        Optional<DetallePedido> dPedidoByProducto =
                detallePedidoService.buscarPorNombreProductoNative("Xbox Series X");

        if (dPedidoByProducto.isPresent()) {
            System.out.println("Detalle Pedido encontrado por producto: "
                    + dPedidoByProducto.get());
        } else {
            System.out.println("Detalle Pedido no encontrado por producto");
        }
        // BUSCAR TODO NATIVE
        System.out.println("========== DETALLE PEDIDO BUSCAR TODO NATIVE ==========");
        List<DetallePedido> listaDP = this.detallePedidoService.buscarTodoNative();
        for (DetallePedido x1 : listaDP) {
            System.out.println(x1.toString());
        }

        // FACTURA
        // READ BY NUMBER
        System.out.println("\n========== FACTURA READ BY NUMBER ==========");

        Optional<Factura> factura2 =
                facturaService.buscarPorNumeroNative("FAC-001");

        if (factura2.isPresent()) {
            System.out.println("Factura encontrado por numero: "
                    + factura2.get());
        } else {
            System.out.println("Factura no encontrado por numero");
        }
        // BUSCAR TODO NATIVE
        System.out.println("========== FACTURA BUSCAR TODO NATIVE ==========");
         List<Factura> listaF = this.facturaService.buscarTodoNative();
        for (Factura x1 : listaF) {
            System.out.println(x1.toString());
        }
        
        
        // PAGO
        // READ BY METODO PAGO
        System.out.println("\n========== PAGO READ BY METODO PAGO ==========");

        Optional<Pago> pagoByMetodo =
                pagoService.buscarPorMetodoPagoNative("Paypal");

        if (pagoByMetodo.isPresent()) {
            System.out.println("Pago encontrado por metodo de pago: "
                    + pagoByMetodo.get());
        } else {
            System.out.println("Pago no encontrado por metodo de pago");
        }
        // BUSCAR TODO NATIVE
        System.out.println("========== PAGO BUSCAR TODO NATIVE ==========");
         List<Pago> listaPago = this.pagoService.buscarTodoNative();
        for (Pago x1 : listaPago) {
            System.out.println(x1.toString());
        }


        // PRODUCTO
        // READ BY NAME
        System.out.println("\n========== PRODUCTO READ BY NAME ==========");

        Optional<Producto> productoByNombre =
                productoService.buscarPorNombreNative("Laptop HP");

        if (productoByNombre.isPresent()) {
            System.out.println("Producto encontrado por nombre: "
                    + productoByNombre.get());
        } else {
            System.out.println("Producto no encontrado por nombre");
        }
        // BUSCAR TODO NATIVE
        System.out.println("========== PRODUCTO BUSCAR TODO NATIVE ==========");
         List<Producto> listaProd = this.productoService.buscarTodoNative();
        for (Producto x1 : listaProd) {
            System.out.println(x1.toString());
        }


        return 0;
    }
}
