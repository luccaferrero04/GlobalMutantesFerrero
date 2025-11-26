package com.example.GlobalMutantesFerrero;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación Mutant Detector.
 *
 * Esta es una aplicación Spring Boot que detecta mutantes
 * analizando secuencias de ADN.
 *
 * ACCESOS:
 * - Aplicación: http://localhost:8080
 * - Swagger UI: http://localhost:8080/swagger-ui.html
 * - H2 Console: http://localhost:8080/h2-console
 * - API Docs: http://localhost:8080/api-docs
 *
 * ENDPOINTS:
 * - POST /mutant → Verificar si un ADN es mutante
 * - GET /stats → Obtener estadísticas
 */
@SpringBootApplication
public class GlobalMutantesFerreroApplication {

	public static void main(String[] args) {
		SpringApplication.run(GlobalMutantesFerreroApplication.class, args);
	}
}