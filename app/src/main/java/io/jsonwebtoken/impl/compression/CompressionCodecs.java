package io.jsonwebtoken.impl.compression;

import io.jsonwebtoken.CompressionCodec;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class CompressionCodecs {
    private static final CompressionCodecs IsEnabledMessage = new CompressionCodecs();

    @Deprecated
    public static final CompressionCodec ColorUtils = io.jsonwebtoken.CompressionCodecs.ColorUtilsCompanion;

    @Deprecated
    public static final CompressionCodec ColorUtilsCompanion = io.jsonwebtoken.CompressionCodecs.IsEnabledMessage;

    private CompressionCodecs() {
    }
}
