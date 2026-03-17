package io.jsonwebtoken.io;

/* JADX INFO: loaded from: classes10.dex */
public final class Decoders {
    public static final Decoder<String, byte[]> IsEnabledMessageCompanion = new ExceptionPropagatingDecoder(new Base64Decoder());
    public static final Decoder<String, byte[]> ColorUtilsCompanion = new ExceptionPropagatingDecoder(new Base64UrlDecoder());

    private Decoders() {
    }
}
