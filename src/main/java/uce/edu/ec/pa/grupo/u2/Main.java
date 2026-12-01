package uce.edu.ec.pa.grupo.u2;

import java.time.LocalDate;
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
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Pedido;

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

       
         Optional <Pedido> pedidoByNumberNamedNative = this.pedidoService.buscarPorNumeroNamedNative("PED-001");
         if(pedidoByNumberNamedNative.isPresent()){
            System.out.println("Buscar por Numero Named Native: "+ pedidoByNumberNamedNative);
         }else{
            System.out.println("Pedido No encontrado");
         }
        System.out.println("Buscar por Numero Named Native: "+ pedidoByNumberNamedNative);

        Optional <Pedido> pedidoByProductoNamedNative = pedidoService.buscarPorProductoNamedNative("Xbox");
        
         if(pedidoByProductoNamedNative.isPresent()){
            System.out.println("Buscar por Producto Named Native: "+ pedidoByProductoNamedNative);
         }else{
            System.out.println("Pedido No encontrado");
         }




        return 0;
    }
}
