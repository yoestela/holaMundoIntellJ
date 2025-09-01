package servicio.archivos;

import domain.Producto;
import java.util.List;

public interface ArchivosServicio {
    void exportarProductosACsv(List<Producto> productos, String nombreArchivo);
}
