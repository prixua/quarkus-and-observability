package com.example.config;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection(targets = {
    io.jsonwebtoken.impl.DefaultJwtBuilder.class,
    io.jsonwebtoken.impl.DefaultJwtParser.class,
    io.jsonwebtoken.impl.DefaultJwtParserBuilder.class,
    io.jsonwebtoken.impl.DefaultClaims.class,
    io.jsonwebtoken.impl.DefaultHeader.class,
    io.jsonwebtoken.impl.compression.DefaultCompressionCodecResolver.class,
    io.jsonwebtoken.impl.compression.GzipCompressionCodec.class,
    io.jsonwebtoken.impl.compression.DeflateCompressionCodec.class,
    io.jsonwebtoken.jackson.io.JacksonDeserializer.class,
    io.jsonwebtoken.jackson.io.JacksonSerializer.class
})
public class JwtReflectionConfig {
}
