package androidx.media3.exoplayer.drm;

import androidx.media3.exoplayer.drm.ExoMediaDrm;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class LocalMediaDrmCallback implements MediaDrmCallback {
    private final byte[] ColorUtilsCompanion;

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    public final byte[] FlutterError(ExoMediaDrm.ProvisionRequest provisionRequest) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    public final byte[] ColorUtilsCompanion(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) {
        return this.ColorUtilsCompanion;
    }
}
