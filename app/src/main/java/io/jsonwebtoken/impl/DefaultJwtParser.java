package io.jsonwebtoken.impl;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Clock;
import io.jsonwebtoken.CompressionCodecResolver;
import io.jsonwebtoken.Header;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.JwtHandlerAdapter;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.impl.compression.DefaultCompressionCodecResolver;
import io.jsonwebtoken.io.Decoder;
import io.jsonwebtoken.io.Decoders;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultJwtParser implements JwtParser {
    private CompressionCodecResolver ColorUtilsCompanion = new DefaultCompressionCodecResolver();
    private Decoder<String, byte[]> ColorUtils = Decoders.ColorUtilsCompanion;
    private Claims IsEnabledMessage = new DefaultClaims();
    private Clock IsEnabledMessageCompanion = DefaultClock.FlutterError;
    private long FlutterError = 0;

    /* JADX INFO: renamed from: io.jsonwebtoken.impl.DefaultJwtParser$1, reason: invalid class name */
    class AnonymousClass1 extends JwtHandlerAdapter<Jwt<Header, String>> {
    }

    /* JADX INFO: renamed from: io.jsonwebtoken.impl.DefaultJwtParser$2, reason: invalid class name */
    class AnonymousClass2 extends JwtHandlerAdapter<Jwt<Header, Claims>> {
    }

    /* JADX INFO: renamed from: io.jsonwebtoken.impl.DefaultJwtParser$3, reason: invalid class name */
    class AnonymousClass3 extends JwtHandlerAdapter<Jws<String>> {
    }

    /* JADX INFO: renamed from: io.jsonwebtoken.impl.DefaultJwtParser$4, reason: invalid class name */
    class AnonymousClass4 extends JwtHandlerAdapter<Jws<Claims>> {
    }

    @Deprecated
    public DefaultJwtParser() {
    }
}
