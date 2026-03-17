package io.jsonwebtoken;

import io.jsonwebtoken.lang.Classes;

/* JADX INFO: loaded from: classes10.dex */
public final class CompressionCodecs {
    public static final CompressionCodec ColorUtilsCompanion = (CompressionCodec) Classes.IsEnabledMessageCompanion("io.jsonwebtoken.impl.compression.DeflateCompressionCodec");
    public static final CompressionCodec IsEnabledMessage = (CompressionCodec) Classes.IsEnabledMessageCompanion("io.jsonwebtoken.impl.compression.GzipCompressionCodec");

    private CompressionCodecs() {
    }
}
