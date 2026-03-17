package androidx.media3.exoplayer.drm;

import androidx.media3.common.C;
import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class ErrorStateDrmSession implements DrmSession {
    private final DrmSession.DrmSessionException IsEnabledMessage;

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final byte[] ColorUtilsCompanion() {
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final void FlutterError(DrmSessionEventListener.EventDispatcher eventDispatcher) {
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final boolean FlutterError(String str) {
        return false;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final CryptoConfig IsEnabledMessageCompanion() {
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final void IsEnabledMessageCompanion(DrmSessionEventListener.EventDispatcher eventDispatcher) {
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final int ToggleMessage() {
        return 1;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final Map<String, String> ToggleMessageCompanion() {
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final boolean WakelockPlusApiCompanion() {
        return false;
    }

    public ErrorStateDrmSession(DrmSession.DrmSessionException drmSessionException) {
        this.IsEnabledMessage = (DrmSession.DrmSessionException) Assertions.FlutterError(drmSessionException);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final UUID WakelockPlusApi() {
        return C.ColorUtils;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final DrmSession.DrmSessionException ColorUtils() {
        return this.IsEnabledMessage;
    }
}
