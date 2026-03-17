package io.jsonwebtoken.impl;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public interface TextCodec {

    @Deprecated
    public static final TextCodec FlutterError = new Base64Codec();

    @Deprecated
    public static final TextCodec ColorUtilsCompanion = new Base64UrlCodec();
}
