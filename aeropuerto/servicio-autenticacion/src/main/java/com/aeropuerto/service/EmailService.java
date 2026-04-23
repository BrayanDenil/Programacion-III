package com.aeropuerto.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.frontend.url}")
    private String frontendUrl;

    @Value("${app.mail.from}")
    private String fromName;

    public void enviarTokenVerificacion(String destino, String nombreUsuario, String token) {
        String link = frontendUrl + "/verificar?token=" + token;
        String html = construirCorreoVerificacion(nombreUsuario, link, token);
        enviarHtml(destino, "Verifica tu cuenta - Aerolínea", html);
    }

    public void enviarRecuperacionPassword(String destino, String nombreUsuario, String token) {
        String link = frontendUrl + "/recuperar-password?token=" + token;
        String html = construirCorreoRecuperacion(nombreUsuario, link, token);
        enviarHtml(destino, "Recuperación de contraseña - Aerolínea", html);
    }

    private void enviarHtml(String destino, String asunto, String html) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setTo(destino);
            helper.setSubject(asunto);
            helper.setText(html, true);
            mailSender.send(message);
        } catch (MessagingException e) {
            throw new RuntimeException("No se pudo enviar el correo");
        }
    }
    private String construirCorreoVerificacion(String nombreUsuario, String link, String token) {
        String contenido = """
            <h2 style=\"margin:0 0 16px; font-size:24px; color:#111827;\">Bienvenido a bordo, %s</h2>
            <p style=\"font-size:15px; line-height:1.7; margin:0 0 16px;\">Gracias por registrarte en nuestra plataforma. Para activar tu cuenta necesitas verificar tu correo.</p>
            <table cellpadding=\"0\" cellspacing=\"0\" style=\"margin:0 auto 28px auto;\">
                <tr><td align=\"center\" bgcolor=\"#2563eb\" style=\"border-radius:10px;\">
                    <a href=\"%s\" style=\"display:inline-block; padding:14px 28px; font-size:16px; font-weight:bold; color:#ffffff; text-decoration:none; border-radius:10px;\">Verificar mi cuenta</a>
                </td></tr>
            </table>
            <div style=\"background:#f9fafb; border:1px solid #e5e7eb; border-radius:12px; padding:20px; margin-bottom:24px;\">
                <p style=\"margin:0 0 8px; font-size:14px; color:#6b7280;\">Si prefieres, usa este token manualmente:</p>
                <p style=\"margin:0; font-size:20px; font-weight:bold; letter-spacing:1px; color:#111827;\">%s</p>
            </div>
            <p style=\"font-size:14px; line-height:1.6; color:#6b7280; margin:0;\">Este enlace y token expiran en <strong>24 horas</strong>.</p>
            """.formatted(escape(nombreUsuario), link, escape(token));
        return plantillaBase("Verificación de cuenta", contenido);
    }
    private String construirCorreoRecuperacion(String nombreUsuario, String link, String token) {
        String contenido = """
            <h2 style=\"margin:0 0 16px; font-size:24px; color:#111827;\">Hola, %s</h2>
            <p style=\"font-size:15px; line-height:1.7; margin:0 0 16px;\">Recibimos una solicitud para restablecer tu contraseña.</p>
            <table cellpadding=\"0\" cellspacing=\"0\" style=\"margin:0 auto 28px auto;\">
                <tr><td align=\"center\" bgcolor=\"#dc2626\" style=\"border-radius:10px;\">
                    <a href=\"%s\" style=\"display:inline-block; padding:14px 28px; font-size:16px; font-weight:bold; color:#ffffff; text-decoration:none; border-radius:10px;\">Restablecer contraseña</a>
                </td></tr>
            </table>
            <div style=\"background:#f9fafb; border:1px solid #e5e7eb; border-radius:12px; padding:20px; margin-bottom:24px;\">
                <p style=\"margin:0 0 8px; font-size:14px; color:#6b7280;\">También puedes usar este token manualmente:</p>
                <p style=\"margin:0; font-size:20px; font-weight:bold; letter-spacing:1px; color:#111827;\">%s</p>
            </div>
            <p style=\"font-size:14px; line-height:1.6; color:#6b7280; margin:0;\">Este enlace y token expiran en <strong>24 horas</strong>.</p>
            """.formatted(escape(nombreUsuario), link, escape(token));
        return plantillaBase("Recuperación de contraseña", contenido);
    }
    private String plantillaBase(String subtitulo, String contenido) {
        String logoUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7b/Airplane_silhouette.svg/512px-Airplane_silhouette.svg.png";
        return """
            <!DOCTYPE html>
            <html lang=\"es\"><head><meta charset=\"UTF-8\"><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"><title>%s</title></head>
            <body style=\"margin:0; padding:0; background-color:#f4f7fb; font-family:Arial, Helvetica, sans-serif; color:#1f2937;\">
                <table width=\"100%%\" cellpadding=\"0\" cellspacing=\"0\" style=\"background-color:#f4f7fb; padding:30px 0;\"><tr><td align=\"center\">
                    <table width=\"600\" cellpadding=\"0\" cellspacing=\"0\" style=\"background:#ffffff; border-radius:16px; overflow:hidden; box-shadow:0 6px 20px rgba(0,0,0,0.08);\">
                        <tr><td style=\"background:linear-gradient(135deg,#0f172a,#1d4ed8); padding:28px 40px; text-align:center;\">
                            <img src=\"%s\" alt=\"Logo Aerolínea\" style=\"width:64px; height:64px; object-fit:contain; margin-bottom:12px;\">
                            <h1 style=\"margin:0; color:#ffffff; font-size:28px;\">%s</h1>
                            <p style=\"margin:8px 0 0; color:#dbeafe; font-size:14px;\">%s</p>
                        </td></tr>
                        <tr><td style=\"padding:40px;\">%s</td></tr>
                        <tr><td style=\"background:#f9fafb; padding:20px 40px; text-align:center; border-top:1px solid #e5e7eb;\">
                            <p style=\"margin:0 0 6px; font-size:12px; color:#9ca3af;\">%s · Sistema de gestión de vuelos y reservas</p>
                            <p style=\"margin:0; font-size:12px; color:#9ca3af;\">Este es un correo automático, por favor no respondas a este mensaje.</p>
                        </td></tr>
                    </table>
                </td></tr></table>
            </body></html>
            """.formatted(subtitulo, logoUrl, escape(fromName), escape(subtitulo), contenido, escape(fromName));
    }

    private String escape(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

}