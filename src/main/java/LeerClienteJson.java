import com.google.gson.*;
import java.io.FileReader;

public class LeerClienteJson {

    public static void main(String[] args) {
        try {
            // 1. Inicializar Gson y leer el archivo
            Gson gson = new Gson();
            JsonObject cliente = gson.fromJson(
                    new FileReader("cliente.json"), JsonObject.class
            );

            // 2. Extraer valores simples
            int id = cliente.get("id").getAsInt();
            String nombre = cliente.get("nombre").getAsString();
            boolean activo = cliente.get("activo").getAsBoolean();
            double saldo = cliente.get("saldo").getAsDouble();

            System.out.println("Cliente: " + nombre + " (ID: " + id + ")");
            System.out.println("Estado activo: " + activo + " | Saldo: " + saldo);

            // 3. Extraer y recorrer el Array
            System.out.println("Teléfonos:");
            JsonArray telefonos = cliente.getAsJsonArray("telefonos");
            for (JsonElement t : telefonos) {
                System.out.println("  - " + t.getAsString());
            }

            // 4. Acceder al objeto anidado
            JsonObject direccion = cliente.getAsJsonObject("direccion");
            String ciudad = direccion.get("ciudad").getAsString();
            System.out.println("Ciudad: " + ciudad);

        } catch (Exception e) {
            System.err.println("Error al leer el JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
