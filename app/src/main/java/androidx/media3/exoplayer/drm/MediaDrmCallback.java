package androidx.media3.exoplayer.drm;

import androidx.media3.exoplayer.drm.ExoMediaDrm;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public interface MediaDrmCallback {
    byte[] ColorUtilsCompanion(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) throws MediaDrmCallbackException;

    byte[] FlutterError(ExoMediaDrm.ProvisionRequest provisionRequest) throws MediaDrmCallbackException;
}
