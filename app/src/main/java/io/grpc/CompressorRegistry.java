package io.grpc;

import io.grpc.Codec;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes5.dex */
public final class CompressorRegistry {
    private static final CompressorRegistry IsEnabledMessageCompanion = new CompressorRegistry(new Codec.Gzip(), Codec.Identity.IsEnabledMessage);
    public final ConcurrentMap<String, Compressor> FlutterError = new ConcurrentHashMap();

    private CompressorRegistry(Compressor... compressorArr) {
        int length = compressorArr.length;
        for (int i = 0; i < 2; i++) {
            Compressor compressor = compressorArr[i];
            this.FlutterError.put(compressor.IsEnabledMessageCompanion(), compressor);
        }
    }

    public static CompressorRegistry IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }
}
