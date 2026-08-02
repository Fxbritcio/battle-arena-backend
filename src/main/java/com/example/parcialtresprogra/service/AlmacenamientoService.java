package com.example.parcialtresprogra.service;

import com.example.parcialtresprogra.exception.DatosInvalidosException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

/**
 * Encargado de guardar y eliminar archivos en disco (fotos de perfil de los
 * jugadores). Valida tipo y tamano antes de aceptar una imagen.
 */
@Service
@Slf4j
public class AlmacenamientoService {

    @Value("${app.upload.dir}")
    private String uploadDir;

    private static final List<String> TIPOS_PERMITIDOS = List.of("image/jpeg", "image/png", "image/webp");
    private static final long TAMANO_MAXIMO_BYTES = 5L * 1024 * 1024; // 5 MB

    /** Guarda la imagen recibida y devuelve la URL relativa para consultarla (ej. /uploads/avatars/xxx.jpg). */
    public String guardarFotoPerfil(MultipartFile archivo, Long jugadorId) {
        if (archivo == null || archivo.isEmpty()) {
            throw new DatosInvalidosException("Debes seleccionar una imagen para tu foto de perfil.");
        }
        if (!TIPOS_PERMITIDOS.contains(archivo.getContentType())) {
            throw new DatosInvalidosException("Formato de imagen no valido. Usa JPG, PNG o WEBP.");
        }
        if (archivo.getSize() > TAMANO_MAXIMO_BYTES) {
            throw new DatosInvalidosException("La imagen no debe superar los 5 MB.");
        }

        try {
            Path carpetaAvatares = Paths.get(uploadDir, "avatars");
            Files.createDirectories(carpetaAvatares);

            String extension = extraerExtension(archivo.getOriginalFilename(), archivo.getContentType());
            String nombreArchivo = "jugador-" + jugadorId + "-" + UUID.randomUUID() + extension;
            Path destino = carpetaAvatares.resolve(nombreArchivo);

            Files.copy(archivo.getInputStream(), destino, StandardCopyOption.REPLACE_EXISTING);

            return "/uploads/avatars/" + nombreArchivo;
        } catch (IOException e) {
            log.error("Error al guardar la foto de perfil del jugador {}", jugadorId, e);
            throw new DatosInvalidosException("No fue posible guardar la imagen. Intenta nuevamente.");
        }
    }

    /** Elimina la foto anterior del jugador (si existia) para no acumular archivos huerfanos. */
    public void eliminarFotoAnterior(String fotoUrlActual) {
        if (fotoUrlActual == null || fotoUrlActual.isBlank()) {
            return;
        }
        try {
            String nombreArchivo = fotoUrlActual.substring(fotoUrlActual.lastIndexOf('/') + 1);
            Path archivo = Paths.get(uploadDir, "avatars", nombreArchivo);
            Files.deleteIfExists(archivo);
        } catch (IOException e) {
            log.warn("No fue posible eliminar la foto anterior ({}): {}", fotoUrlActual, e.getMessage());
        }
    }

    private String extraerExtension(String nombreOriginal, String contentType) {
        if (StringUtils.hasText(nombreOriginal) && nombreOriginal.contains(".")) {
            return nombreOriginal.substring(nombreOriginal.lastIndexOf('.'));
        }
        return switch (contentType) {
            case "image/png" -> ".png";
            case "image/webp" -> ".webp";
            default -> ".jpg";
        };
    }
}
