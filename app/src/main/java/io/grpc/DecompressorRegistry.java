package io.grpc;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import io.grpc.Codec;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class DecompressorRegistry {
    static final Joiner ColorUtils = Joiner.on(',');
    private static final DecompressorRegistry ColorUtilsCompanion = new DecompressorRegistry(Codec.Identity.IsEnabledMessage, false, new DecompressorRegistry(new Codec.Gzip(), true, new DecompressorRegistry()));
    public final Map<String, DecompressorInfo> FlutterError;
    final byte[] IsEnabledMessage;

    private DecompressorRegistry(Decompressor decompressor, boolean z, DecompressorRegistry decompressorRegistry) {
        String strIsEnabledMessageCompanion = decompressor.IsEnabledMessageCompanion();
        Preconditions.checkArgument(!strIsEnabledMessageCompanion.contains(","), "Comma is currently not allowed in message encoding");
        int size = decompressorRegistry.FlutterError.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(decompressorRegistry.FlutterError.containsKey(decompressor.IsEnabledMessageCompanion()) ? size : size + 1);
        for (DecompressorInfo decompressorInfo : decompressorRegistry.FlutterError.values()) {
            String strIsEnabledMessageCompanion2 = decompressorInfo.FlutterError.IsEnabledMessageCompanion();
            if (!strIsEnabledMessageCompanion2.equals(strIsEnabledMessageCompanion)) {
                linkedHashMap.put(strIsEnabledMessageCompanion2, new DecompressorInfo(decompressorInfo.FlutterError, decompressorInfo.IsEnabledMessage));
            }
        }
        linkedHashMap.put(strIsEnabledMessageCompanion, new DecompressorInfo(decompressor, z));
        Map<String, DecompressorInfo> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.FlutterError = mapUnmodifiableMap;
        Joiner joiner = ColorUtils;
        HashSet hashSet = new HashSet(mapUnmodifiableMap.size());
        for (Map.Entry<String, DecompressorInfo> entry : mapUnmodifiableMap.entrySet()) {
            if (entry.getValue().IsEnabledMessage) {
                hashSet.add(entry.getKey());
            }
        }
        this.IsEnabledMessage = joiner.join(Collections.unmodifiableSet(hashSet)).getBytes(Charset.forName(C.ASCII_NAME));
    }

    private DecompressorRegistry() {
        this.FlutterError = new LinkedHashMap(0);
        this.IsEnabledMessage = new byte[0];
    }

    public static final class DecompressorInfo {
        public final Decompressor FlutterError;
        final boolean IsEnabledMessage;

        DecompressorInfo(Decompressor decompressor, boolean z) {
            this.FlutterError = (Decompressor) Preconditions.checkNotNull(decompressor, "decompressor");
            this.IsEnabledMessage = z;
        }
    }

    public static DecompressorRegistry FlutterError() {
        return ColorUtilsCompanion;
    }
}
