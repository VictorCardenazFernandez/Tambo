package com.tambo.tambo.util;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FechaUtil {
    public static long diasEntre(LocalDate desde, LocalDate hasta) {
        return ChronoUnit.DAYS.between(desde, hasta);
    }

    public static boolean esProximoAVencer(LocalDate fechaVencimiento, int diasAlerta) {
        LocalDate hoy = LocalDate.now();
        long dias = diasEntre(hoy, fechaVencimiento);
        return dias >= 0 && dias <= diasAlerta;
    }
} 