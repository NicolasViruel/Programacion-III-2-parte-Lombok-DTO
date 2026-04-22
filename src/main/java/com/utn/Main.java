package com.utn;

import com.utn.dtos.UsuarioDTO;
import com.utn.entities.Categoria;
import com.utn.entities.DetallePedido;
import com.utn.entities.Pedido;
import com.utn.entities.Producto;
import com.utn.entities.Usuario;
import com.utn.enums.Estado;
import com.utn.enums.FormaPago;
import com.utn.enums.Rol;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        Categoria catElectro = Categoria.builder()
                .id(1L)
                .nombre("Electrónica")
                .descripcion("Dispositivos y accesorios")
                .build();

        Categoria catHogar = Categoria.builder()
                .id(2L)
                .nombre("Hogar")
                .descripcion("Artículos para el hogar")
                .build();

        Categoria catLibreria = Categoria.builder()
                .id(3L)
                .nombre("Librería")
                .descripcion("Útiles escolares y oficina")
                .build();

        Usuario ana = Usuario.builder()
                .id(1L)
                .nombre("Ana")
                .apellido("García")
                .email("ana.garcia@mail.com")
                .nombreUsuario("ana.garcia")
                .contrasena("secretoAna")
                .rol(Rol.CLIENTE)
                .build();

        Usuario luis = Usuario.builder()
                .id(2L)
                .nombre("Luis")
                .apellido("Pérez")
                .email("luis.perez@mail.com")
                .nombreUsuario("luis.perez")
                .contrasena("secretoLuis")
                .rol(Rol.CLIENTE)
                .build();

        List<Producto> productos = new ArrayList<>();
        productos.add(Producto.builder()
                .id(1L)
                .codigo("SKU-001")
                .nombre("Auriculares Bluetooth")
                .descripcion("Cancelación de ruido")
                .precio(45_000.0)
                .stock(12)
                .categoria(catElectro)
                .build());
        productos.add(Producto.builder()
                .id(2L)
                .codigo("SKU-002")
                .nombre("Mouse inalámbrico")
                .descripcion("Ergonómico")
                .precio(8_500.0)
                .stock(30)
                .categoria(catElectro)
                .build());
        productos.add(Producto.builder()
                .id(3L)
                .codigo("SKU-003")
                .nombre("Teclado mecánico")
                .descripcion("Switches blue")
                .precio(62_000.0)
                .stock(7)
                .categoria(catElectro)
                .build());
        productos.add(Producto.builder()
                .id(4L)
                .codigo("SKU-004")
                .nombre("Lámpara LED")
                .descripcion("Luz cálida")
                .precio(15_200.0)
                .stock(20)
                .categoria(catHogar)
                .build());
        productos.add(Producto.builder()
                .id(5L)
                .codigo("SKU-005")
                .nombre("Juego de sábanas")
                .descripcion("Queen size")
                .precio(28_900.0)
                .stock(15)
                .categoria(catHogar)
                .build());
        productos.add(Producto.builder()
                .id(6L)
                .codigo("SKU-006")
                .nombre("Organizador de escritorio")
                .descripcion("Madera")
                .precio(9_750.0)
                .stock(25)
                .categoria(catHogar)
                .build());
        productos.add(Producto.builder()
                .id(7L)
                .codigo("SKU-007")
                .nombre("Cuaderno tapa dura")
                .descripcion("48 hojas rayadas")
                .precio(1_200.0)
                .stock(100)
                .categoria(catLibreria)
                .build());
        productos.add(Producto.builder()
                .id(8L)
                .codigo("SKU-008")
                .nombre("Resaltadores x6")
                .descripcion("Colores neón")
                .precio(2_400.0)
                .stock(40)
                .categoria(catLibreria)
                .build());
        productos.add(Producto.builder()
                .id(9L)
                .codigo("SKU-009")
                .nombre("Bolígrafo gel")
                .descripcion("Tinta negra 0.7")
                .precio(450.0)
                .stock(200)
                .categoria(catLibreria)
                .build());
        productos.add(Producto.builder()
                .id(10L)
                .codigo("SKU-010")
                .nombre("Monitor 24\"")
                .descripcion("Full HD IPS")
                .precio(185_000.0)
                .stock(5)
                .categoria(catElectro)
                .build());

        Producto pAuriculares = productos.get(0);
        Producto pMouse = productos.get(1);
        Producto pTeclado = productos.get(2);
        Producto pLampara = productos.get(3);
        Producto pSabanas = productos.get(4);
        Producto pOrganizador = productos.get(5);
        Producto pCuaderno = productos.get(6);
        Producto pMonitor = productos.get(9);

        List<Pedido> pedidos = new ArrayList<>();

        Pedido pedido1 = Pedido.builder()
                .id(1L)
                .usuario(ana)
                .fecha(LocalDate.of(2026, 3, 10))
                .estado(Estado.CONFIRMADO)
                .formaPago(FormaPago.TARJETA_CREDITO)
                .detalles(new ArrayList<>())
                .build();

        DetallePedido d1a = DetallePedido.builder()
                .id(1L)
                .pedido(pedido1)
                .producto(pAuriculares)
                .cantidad(1)
                .precioUnitario(pAuriculares.getPrecio())
                .build();
        DetallePedido d1b = DetallePedido.builder()
                .id(2L)
                .pedido(pedido1)
                .producto(pMouse)
                .cantidad(2)
                .precioUnitario(pMouse.getPrecio())
                .build();
        pedido1.getDetalles().add(d1a);
        pedido1.getDetalles().add(d1b);
        pedidos.add(pedido1);

        Pedido pedido2 = Pedido.builder()
                .id(2L)
                .usuario(ana)
                .fecha(LocalDate.of(2026, 3, 18))
                .estado(Estado.PENDIENTE)
                .formaPago(FormaPago.TRANSFERENCIA)
                .detalles(new ArrayList<>())
                .build();

        DetallePedido d2a = DetallePedido.builder()
                .id(3L)
                .pedido(pedido2)
                .producto(pTeclado)
                .cantidad(1)
                .precioUnitario(pTeclado.getPrecio())
                .build();
        DetallePedido d2b = DetallePedido.builder()
                .id(4L)
                .pedido(pedido2)
                .producto(pLampara)
                .cantidad(3)
                .precioUnitario(pLampara.getPrecio())
                .build();
        pedido2.getDetalles().add(d2a);
        pedido2.getDetalles().add(d2b);
        pedidos.add(pedido2);

        Pedido pedido3 = Pedido.builder()
                .id(3L)
                .usuario(luis)
                .fecha(LocalDate.of(2026, 4, 1))
                .estado(Estado.EN_PREPARACION)
                .formaPago(FormaPago.EFECTIVO)
                .detalles(new ArrayList<>())
                .build();

        DetallePedido d3a = DetallePedido.builder()
                .id(5L)
                .pedido(pedido3)
                .producto(pSabanas)
                .cantidad(1)
                .precioUnitario(pSabanas.getPrecio())
                .build();
        DetallePedido d3b = DetallePedido.builder()
                .id(6L)
                .pedido(pedido3)
                .producto(pOrganizador)
                .cantidad(2)
                .precioUnitario(pOrganizador.getPrecio())
                .build();
        DetallePedido d3c = DetallePedido.builder()
                .id(7L)
                .pedido(pedido3)
                .producto(pCuaderno)
                .cantidad(5)
                .precioUnitario(pCuaderno.getPrecio())
                .build();
        pedido3.getDetalles().add(d3a);
        pedido3.getDetalles().add(d3b);
        pedido3.getDetalles().add(d3c);
        pedidos.add(pedido3);

        System.out.println("--- Un producto (toString) ---");
        System.out.println(pMonitor);

        System.out.println("\n--- Listado de productos cargados ---");
        for (Producto p : productos) {
            System.out.println(p);
        }

        Usuario usuarioConMasPedidos = usuarioConMasPedidos(pedidos);
        System.out.println("\n--- Pedidos del usuario con mayor cantidad de pedidos ---");
        System.out.println("Usuario: " + usuarioConMasPedidos.getNombreUsuario());
        for (Pedido p : pedidos) {
            if (p.getUsuario().equals(usuarioConMasPedidos)) {
                System.out.println(p);
            }
        }

        Producto candidatoDuplicado = Producto.builder()
                .id(999L)
                .codigo(pAuriculares.getCodigo())
                .nombre("Otro nombre para probar equals")
                .descripcion("Distinta descripción")
                .precio(1.0)
                .stock(0)
                .categoria(catHogar)
                .build();

        System.out.println("\n--- Comparación equals contra la colección de productos ---");
        System.out.println("Producto candidato (mismo codigo que " + pAuriculares.getCodigo() + "): " + candidatoDuplicado);
        for (Producto p : productos) {
            System.out.println("equals con " + p.getCodigo() + " -> " + candidatoDuplicado.equals(p));
        }

        System.out.println("\n--- Ejemplo UsuarioDTO (sin rol ni contraseña) ---");
        System.out.println("Entidad: " + ana);
        System.out.println("DTO: " + UsuarioDTO.desdeEntidad(ana));
    }

    private static Usuario usuarioConMasPedidos(List<Pedido> pedidos) {
        Map<Usuario, Integer> conteo = new HashMap<>();
        for (Pedido pedido : pedidos) {
            conteo.merge(pedido.getUsuario(), 1, Integer::sum);
        }
        return conteo.entrySet().stream()
                .max(Comparator.comparingInt(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .orElseThrow();
    }
}
