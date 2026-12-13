package com.medibook.security;

import java.time.Instant;
import java.nio.charset.StandardCharsets;
import javax.crypto.spec.SecretKeySpec;
import com.nimbusds.jose.jwk.source.ImmutableSecret;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
    private final JwtEncoder encoder;
    private final JwtDecoder decoder;

    public JwtService(@Value("${jwt.secret}") String secret) {
        byte[] bytes = secret.getBytes(StandardCharsets.UTF_8);
        if (bytes.length < 32) throw new IllegalArgumentException("JWT_SECRET trop court");
        var key = new SecretKeySpec(bytes,"HmacSHA256");
        encoder = new NimbusJwtEncoder(new ImmutableSecret<>(key));
        var verifier = NimbusJwtDecoder.withSecretKey(key).build();
        verifier.setJwtValidator(JwtValidators.createDefaultWithIssuer("medibook"));
        decoder = verifier;
    }

    public String issue(String email) {
        var now = Instant.now();
        var claims = JwtClaimsSet.builder().issuer("medibook").subject(email)
                .issuedAt(now).expiresAt(now.plusSeconds(1800)).build();
        return encoder.encode(JwtEncoderParameters.from(JwsHeader.with(MacAlgorithm.HS256).build(),claims)).getTokenValue();
    }

    public String subject(String token) {
        var jwt = decoder.decode(token);
        if (jwt.getExpiresAt() == null || !jwt.getExpiresAt().isAfter(Instant.now())) throw new JwtException("Expiration");
        return jwt.getSubject();
    }
}
