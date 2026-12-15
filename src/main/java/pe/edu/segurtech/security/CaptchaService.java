package pe.edu.segurtech.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class CaptchaService {
  private final RestTemplate restTemplate = new RestTemplate();
  private final boolean enabled;
  private final String secret;

  public CaptchaService(@Value("${app.captcha.enabled:false}") boolean enabled,
                        @Value("${app.captcha.secret-key:}") String secret) {
    this.enabled = enabled;
    this.secret = secret;
  }

  public boolean isValid(String token, String remoteIp) {
    if (!enabled) return true;
    if (token == null || token.isBlank() || secret.isBlank()) return false;
    try {
      ResponseEntity<Map> response = restTemplate.postForEntity(
          "https://www.google.com/recaptcha/api/siteverify?secret=" + secret
              + "&response=" + token + "&remoteip=" + remoteIp, null, Map.class);
      return response.getBody() != null && Boolean.TRUE.equals(response.getBody().get("success"));
    } catch (RuntimeException exception) {
      return false;
    }
  }
}
