package utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import models.Robot;

public class ServicioJSON <T>{
    public void guardar(String archivo, List<T> objetos) {
        try (Writer writer = new FileWriter(archivo)) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(objetos, writer);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    // Cargar lista de objetos desde JSON
    public List<T> cargar(String archivo, Class<T> clase) {
        List<T> lista = new ArrayList<>();
        try (Reader reader = new FileReader(archivo)) {
            Gson gson = new Gson();
            Type tipoLista = TypeToken.getParameterized(List.class, clase).getType();
            lista = gson.fromJson(reader, tipoLista);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return lista;
    }
}
