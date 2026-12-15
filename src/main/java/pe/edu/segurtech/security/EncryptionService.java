package pe.edu.segurtech.security;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class EncryptionService {
  private final byte[] key;
  private final SecureRandom random = new SecureRandom();

  public EncryptionService(@Value("${app.crypto.key}") String encoded) {
    if (encoded == null || encoded.isBlank())
      throw new IllegalStateException("Configura SEGURTECH_CRYPTO_KEY con una clave AES-256.");
    key = Base64.getDecoder().decode(encoded);
    if (key.length != 32)
      throw new IllegalStateException("La clave criptográfica debe tener 32 bytes.");
  }

  public String encrypt(String value) {
    try {
      byte[] iv = new byte[12];
      random.nextBytes(iv);
      Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
      cipher.init(
          Cipher.ENCRYPT_MODE, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, iv));
      return "GCM1:"
          + Base64.getEncoder().encodeToString(iv)
          + ":"
          + Base64.getEncoder()
              .encodeToString(cipher.doFinal(value.getBytes(StandardCharsets.UTF_8)));
    } catch (Exception exception) {
      throw new IllegalStateException("No se pudo cifrar el dato.", exception);
    }
  }

  public String decrypt(String value) {
    try {
      String[] parts = value.split(":", 3);
      Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
      cipher.init(
          Cipher.DECRYPT_MODE,
          new SecretKeySpec(key, "AES"),
          new GCMParameterSpec(128, Base64.getDecoder().decode(parts[1])));
      return new String(
          cipher.doFinal(Base64.getDecoder().decode(parts[2])), StandardCharsets.UTF_8);
    } catch (Exception exception) {
      throw new IllegalStateException("No se pudo descifrar el dato.", exception);
    }
  }
}
