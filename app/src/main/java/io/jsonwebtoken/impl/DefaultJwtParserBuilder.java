package io.jsonwebtoken.impl;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Clock;
import io.jsonwebtoken.CompressionCodecResolver;
import io.jsonwebtoken.JwtParserBuilder;
import io.jsonwebtoken.impl.compression.DefaultCompressionCodecResolver;
import io.jsonwebtoken.io.Decoder;
import io.jsonwebtoken.io.Decoders;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultJwtParserBuilder implements JwtParserBuilder {
    private CompressionCodecResolver ColorUtilsCompanion = new DefaultCompressionCodecResolver();
    private Decoder<String, byte[]> ColorUtils = Decoders.ColorUtilsCompanion;
    private Claims IsEnabledMessage = new DefaultClaims();
    private Clock IsEnabledMessageCompanion = DefaultClock.FlutterError;
    private long FlutterError = 0;
}
