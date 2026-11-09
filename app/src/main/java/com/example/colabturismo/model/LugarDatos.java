package com.example.colabturismo.model;

import java.util.ArrayList;
import java.util.List;

public class LugarDatos {
    public static List<LugarTuristico> obtenerLugares() {

        List<LugarTuristico> lugares = new ArrayList<>();

        lugares.add(new LugarTuristico(
                "Plaza de Armas de Huánuco",
                "Plaza principal de la ciudad de Huánuco, "
                        + "rodeada de edificios históricos.",
                "Centro de Huánuco",
                "Cultural",
                "Espacio público"
        ));

        lugares.add(new LugarTuristico(
                "Kotosh",
                "Sitio arqueológico conocido por el "
                        + "Templo de las Manos Cruzadas.",
                "Huánuco",
                "Cultural",
                "Consultar horario de visitas"
        ));

        lugares.add(new LugarTuristico(
                "Puente Calicanto",
                "Puente histórico construido sobre "
                        + "el río Huallaga.",
                "Huánuco",
                "Cultural",
                "Espacio público"
        ));

        lugares.add(new LugarTuristico(
                "Cueva de las Lechuzas",
                "Atractivo natural ubicado en el "
                        + "Parque Nacional Tingo María.",
                "Tingo María",
                "Natural",
                "Consultar horario de visitas"
        ));

        lugares.add(new LugarTuristico(
                "Laguna de los Milagros",
                "Laguna natural rodeada de vegetación "
                        + "en la provincia de Leoncio Prado.",
                "Leoncio Prado, Huánuco",
                "Natural",
                "Consultar horario de visitas"
        ));

        return lugares;
    }
}
