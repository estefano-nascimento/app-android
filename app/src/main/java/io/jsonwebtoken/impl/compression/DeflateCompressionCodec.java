package io.jsonwebtoken.impl.compression;

import io.jsonwebtoken.impl.compression.AbstractCompressionCodec;

/* JADX INFO: loaded from: classes10.dex */
public class DeflateCompressionCodec extends AbstractCompressionCodec {
    private static final AbstractCompressionCodec.StreamWrapper ColorUtils = new AbstractCompressionCodec.StreamWrapper() { // from class: io.jsonwebtoken.impl.compression.DeflateCompressionCodec.1
    };

    @Override // io.jsonwebtoken.CompressionCodec
    public final String IsEnabledMessage() {
        return "DEF";
    }
}
