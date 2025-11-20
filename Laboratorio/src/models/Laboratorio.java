package models;

import Exceptions.RobotDuplicadoException;
import java.util.ArrayList;
import java.util.List;

public class Laboratorio {
       private List<Robot> robots = new ArrayList<>();

    public void agregarRobot(Robot r) throws RobotDuplicadoException {
        if (robots.contains(r)) {
            throw new RobotDuplicadoException("El robot ya está registrado");
        }
        robots.add(r);
    }

    public void eliminarRobot(Robot r) {
        robots.remove(r);
    }

    public List<Robot> getRobots() {
        return robots;
    }
}
