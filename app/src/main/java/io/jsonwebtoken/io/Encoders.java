package io.jsonwebtoken.io;

/* JADX INFO: loaded from: classes10.dex */
public final class Encoders {
    public static final Encoder<byte[], String> ColorUtilsCompanion = new ExceptionPropagatingEncoder(new Base64Encoder());
    public static final Encoder<byte[], String> FlutterError = new ExceptionPropagatingEncoder(new Base64UrlEncoder());

    private Encoders() {
    }
}
