package org.example.examenaxityback.payload;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Mensaje {
    String mensaje;
    Object object;
}
