package io.jsonwebtoken.impl.compression;

import io.jsonwebtoken.CompressionCodec;
import io.jsonwebtoken.CompressionCodecResolver;
import io.jsonwebtoken.impl.lang.Services;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultCompressionCodecResolver implements CompressionCodecResolver {
    private final Map<String, CompressionCodec> IsEnabledMessageCompanion;

    public DefaultCompressionCodecResolver() {
        HashMap map = new HashMap();
        for (CompressionCodec compressionCodec : Services.ColorUtilsCompanion(CompressionCodec.class)) {
            map.put(compressionCodec.IsEnabledMessage().toUpperCase(), compressionCodec);
        }
        map.put(io.jsonwebtoken.CompressionCodecs.ColorUtilsCompanion.IsEnabledMessage().toUpperCase(), io.jsonwebtoken.CompressionCodecs.ColorUtilsCompanion);
        map.put(io.jsonwebtoken.CompressionCodecs.IsEnabledMessage.IsEnabledMessage().toUpperCase(), io.jsonwebtoken.CompressionCodecs.IsEnabledMessage);
        this.IsEnabledMessageCompanion = Collections.unmodifiableMap(map);
    }
}
