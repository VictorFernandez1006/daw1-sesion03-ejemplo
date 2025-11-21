package com.coudevi;

import com.coudevi.application.dto.CategoriaRequestDto;
import com.coudevi.application.dto.CategoriaResponseDto;
import com.coudevi.application.dto.ProductoRequestDto;
import com.coudevi.application.dto.ProductoResponseDto;
import com.coudevi.application.mapper.ICategoriaMapper;
import com.coudevi.application.mapper.IProductoMapper;
import com.coudevi.application.mapper.impl.CategoriaMapperImpl;
import com.coudevi.application.mapper.impl.ProductoMapperImpl;
import com.coudevi.application.service.ICategoriaService;
import com.coudevi.application.service.IProductoService;
import com.coudevi.application.service.impl.CategoriaServiceImpl;
import com.coudevi.application.service.impl.ProductoServiceImpl;
import com.coudevi.domain.repository.ICategoriaRepository;
import com.coudevi.domain.repository.IProductoRepository;
import com.coudevi.domain.repository.impl.CategoriaRepositoryImpl;
import com.coudevi.domain.repository.impl.ProductoRepositoryImpl;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private final EntityManagerFactory entityManagerFactory;
    private final EntityManager entityManager;
    private final ICategoriaService categoriaService;
    private final IProductoService productoService;
    private final Scanner scanner;

    public Main() {
        this.entityManagerFactory = Persistence.createEntityManagerFactory("miUnidadDePersistencia");
        this.entityManager = entityManagerFactory.createEntityManager();

        // Repositorios
        ICategoriaRepository categoriaRepository = new CategoriaRepositoryImpl(entityManager);
        IProductoRepository productoRepository = new ProductoRepositoryImpl(entityManager);

        // Mappers
        ICategoriaMapper categoriaMapper = new CategoriaMapperImpl();
        IProductoMapper productoMapper = new ProductoMapperImpl();

        // Servicios
        this.categoriaService = new CategoriaServiceImpl(categoriaRepository, categoriaMapper, entityManager);
        this.productoService = new ProductoServiceImpl(productoRepository, productoMapper, categoriaRepository, entityManager);

        // Entrada por la consola
        this.scanner = new Scanner(System.in);

    }

    public static void main(String[] args) {
        Main app = new Main();
        app.run();

    }

    private void run() {
        boolean continuar = true;
        System.out.println("*************************************");
        System.out.println("  Sistema de Almacén COUDEVI");
        System.out.println("*************************************");

        while (continuar){
            mostrarMenu();
            int opcion = leerEntero("Selecciona una opción: ");

            try {
                switch (opcion) {
                    case 1 -> registrarCategoria();
                    case 2 -> listarCategorias();
                    case 3 -> registrarProducto();
                    case 4 -> listarProductos();
                    case 5 -> listarProductosPorCategoria();
                    case 6 -> actualizarCategoria();
                    case 7 -> eliminarCategoria();
                    case 8 -> actualizarProducto();
                    case 9 -> eliminarProducto();
                    case 0 -> {
                        System.out.println("Saliendo del sistema...");
                        continuar = false;
                    }
                    default -> System.out.println("Opción no válida, intente nuevamente");
                }
            }catch (IllegalArgumentException e){
                System.out.println("Error de validación " + e.getMessage());
            } catch (Exception ex) {
                System.out.println("Se produjo un error inesperado. Detalle en el log:");
                ex.printStackTrace();
            }
            System.out.println();
        }
        cerrarRecursos();
    }

    private void cerrarRecursos() {
        scanner.close();
        entityManager.close();
        entityManagerFactory.close();
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar un número entero. Intenta nuevamente.");
            }
        }
    }
    private long leerLong(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String input = scanner.nextLine();
            try {
                return Long.parseLong(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar un número entero largo (id). Intenta nuevamente.");
            }
        }
    }
    private double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar un número decimal válido. Intenta nuevamente.");
            }
        }
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        String input = scanner.nextLine();
        return input.trim();
    }
    private void mostrarMenu() {
        System.out.println("------------------------------------");
        System.out.println("1. Registrar categorías");
        System.out.println("2. Listar categorías");
        System.out.println("3. Registrar productos");
        System.out.println("4. Listar productos");
        System.out.println("5. Listar productos por categoría");
        System.out.println("6. Actualizar categoría");
        System.out.println("7. Eliminar categoría");
        System.out.println("8. Actualizar producto");
        System.out.println("9. Eliminar producto");
        System.out.println("0. Salir");
        System.out.println("------------------------------------");
    }

    // Casos de uso para la ctegoría:
    private void registrarCategoria() {
        boolean continuar = true;

        while (continuar) {
            System.out.println("== Registro de categoría ==");

            String nombre = leerTexto("Nombre de la categoría: ");

            CategoriaRequestDto request = new CategoriaRequestDto(nombre);
            CategoriaResponseDto response = categoriaService.crear(request);

            System.out.println("Categoría registrada:");
            System.out.println("  Id    : " + response.id());
            System.out.println("  Nombre: " + response.nombre());

            System.out.println();
            System.out.println("¿Deseas registrar otra categoría?");
            System.out.println("1. Sí");
            System.out.println("2. No");
            int opcion = leerEntero("Selecciona una opción: ");

            if (opcion != 1) {
                continuar = false;
            }
        }

    }

    private void listarCategorias() {
        System.out.println("== Listado de categorías ==");

        List<CategoriaResponseDto> categorias = categoriaService.listar();

        if (categorias.isEmpty()) {
            System.out.println("No hay categorías registradas.");
            return;
        }

        categorias.forEach(categoria -> {
            System.out.println("-------------------------------");
            System.out.println(" Id    : " + categoria.id());
            System.out.println(" Nombre: " + categoria.nombre());
        });

        System.out.println("-------------------------------");
    }

    // Casos de uso para producros:
    private void registrarProducto() {
        boolean continuar = true;

        while (continuar) {
            System.out.println("== Registro de producto ==");

            String nombre = leerTexto("Nombre del producto: ");
            double precio = leerDouble("Precio: ");
            long idCategoria = leerLong("Id de la categoría: ");

            ProductoRequestDto request = new ProductoRequestDto(nombre, precio, idCategoria);
            ProductoResponseDto response = productoService.crear(request);

            System.out.println("Producto registrado:");
            System.out.println("  Id              : " + response.id());
            System.out.println("  Nombre          : " + response.nombre());
            System.out.println("  Precio          : " + response.precio());
            System.out.println("  Id Categoría    : " + response.idCategoria());
            System.out.println("  Nombre Categoría: " + response.nombreCategoria());

            System.out.println();
            System.out.println("¿Deseas registrar otro producto?");
            System.out.println("1. Sí");
            System.out.println("2. No");
            int opcion = leerEntero("Selecciona una opción: ");

            if (opcion != 1) {
                continuar = false;
            }
        }
    }
    private void listarProductos() {
        System.out.println("== Listado de productos ==");

        List<ProductoResponseDto> productos = productoService.listar();

        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        productos.forEach(producto -> {
            System.out.println("-------------------------------");
            System.out.println(" Id              : " + producto.id());
            System.out.println(" Nombre          : " + producto.nombre());
            System.out.println(" Precio          : " + producto.precio());
            System.out.println(" Id Categoría    : " + producto.idCategoria());
            System.out.println(" Nombre Categoría: " + producto.nombreCategoria());
        });

        System.out.println("-------------------------------");
    }
    private void listarProductosPorCategoria() {
        System.out.println("== Listado de productos por categoría ==");

        long idCategoria = leerLong("Ingresa el id de la categoría: ");

        List<ProductoResponseDto> productos = productoService.listarPorCategoria(idCategoria);

        if (productos.isEmpty()) {
            System.out.println("No se encontraron productos para la categoría con id " + idCategoria);
            return;
        }

        productos.forEach(producto -> {
            System.out.println("-------------------------------");
            System.out.println(" Id              : " + producto.id());
            System.out.println(" Nombre          : " + producto.nombre());
            System.out.println(" Precio          : " + producto.precio());
            System.out.println(" Id Categoría    : " + producto.idCategoria());
            System.out.println(" Nombre Categoría: " + producto.nombreCategoria());
        });

        System.out.println("-------------------------------");
    }
    private void actualizarCategoria() {
        System.out.println("== Actualizar categoría ==");

        long id = leerLong("Ingresa el id de la categoría a actualizar: ");

        String nuevoNombre = leerTexto("Nuevo nombre de la categoría: ");

        CategoriaRequestDto request = new CategoriaRequestDto(nuevoNombre);

        CategoriaResponseDto response = categoriaService.actualizar(id, request);

        System.out.println("Categoría actualizada:");
        System.out.println("  Id    : " + response.id());
        System.out.println("  Nombre: " + response.nombre());
    }
    private void eliminarCategoria() {
        System.out.println("== Eliminar categoría ==");
        long id = leerLong("Ingresa el id de la categoría a eliminar: ");
        categoriaService.eliminar(id);
        System.out.println("La categoría con id " + id + " ha sido eliminada correctamente.");
    }
    private void actualizarProducto() {
        System.out.println("== Actualizar producto ==");

        long id = leerLong("Ingresa el id del producto a actualizar: ");

        String nuevoNombre = leerTexto("Nuevo nombre del producto: ");
        double nuevoPrecio = leerDouble("Nuevo precio del producto: ");
        long nuevaCategoriaId = leerLong("Nuevo id de la categoría: ");

        ProductoRequestDto request = new ProductoRequestDto(
                nuevoNombre,
                nuevoPrecio,
                nuevaCategoriaId
        );

        ProductoResponseDto response = productoService.actualizar(id, request);

        System.out.println("Producto actualizado:");
        System.out.println("  Id              : " + response.id());
        System.out.println("  Nombre          : " + response.nombre());
        System.out.println("  Precio          : " + response.precio());
        System.out.println("  Id Categoría    : " + response.idCategoria());
        System.out.println("  Nombre Categoría: " + response.nombreCategoria());
    }
    private void eliminarProducto() {
        System.out.println("== Eliminar producto ==");
        long id = leerLong("Ingresa el id del producto a eliminar: ");
        productoService.eliminar(id);
        System.out.println("El producto con id " + id + " ha sido eliminado correctamente.");
    }

}