package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoConfig;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class FrameworkCryptoConfig implements CryptoConfig {
    public static final boolean ColorUtils;
    public final UUID ColorUtilsCompanion;
    public final byte[] IsEnabledMessage;

    @Deprecated
    public final boolean IsEnabledMessageCompanion;

    static {
        ColorUtils = "Amazon".equals(Util.FlutterError) && ("AFTM".equals(Util.Messages_gKt) || "AFTB".equals(Util.Messages_gKt));
    }

    public FrameworkCryptoConfig(UUID uuid, byte[] bArr, boolean z) {
        this.ColorUtilsCompanion = uuid;
        this.IsEnabledMessage = bArr;
        this.IsEnabledMessageCompanion = z;
    }
}
