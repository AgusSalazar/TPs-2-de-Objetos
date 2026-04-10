package punto5.repo;

import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;

public class Productos {
    public static final String SIN_PERMISOS = "No tiene los permisos necesarios";
    private List<Producto> productos;
    private SecuritySubSystem security;

    public Productos(List<Producto> productos, SecuritySubSystem security) {
        this.security = security;
        this.productos = productos;
    }

    private <T> T procesarProductos(String userId, Supplier<T> criterio){
        if (!this.security.checkPermission(userId)) {
            throw new RuntimeException(SIN_PERMISOS);
        }
        return criterio.get();
    }

    public void addProducto(String userId, Producto producto) {
        this.procesarProductos(userId, () ->this.productos.add(producto));
//        if (!this.security.checkPermission(userId)) {
//            throw new RuntimeException(SIN_PERMISOS);
//        }
//        this.productos.add(producto);
    }

    public void removeProducto(String userId, Producto producto) {
        this.procesarProductos(userId, () ->this.productos.remove(producto));
//        if (!this.security.checkPermission(userId)) {
//            throw new RuntimeException(SIN_PERMISOS);
//        }
//        this.productos.remove(producto);
    }

    public List<Producto> listAll(String userId) {
        return this.procesarProductos(userId, () ->Collections.unmodifiableList(this.productos));
//        if (!this.security.checkPermission(userId)) {
//            throw new RuntimeException(SIN_PERMISOS);
//        }
//        return Collections.unmodifiableList(this.productos);
    }

    int cantidad() {
        return this.productos.size();
    }

    boolean contiene(Producto unProducto) {
        return this.productos.contains(unProducto);
    }
}
