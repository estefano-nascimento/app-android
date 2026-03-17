package androidx.media3.exoplayer.drm;

import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public interface DrmSession {

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    DrmSessionException ColorUtils();

    byte[] ColorUtilsCompanion();

    void FlutterError(DrmSessionEventListener.EventDispatcher eventDispatcher);

    boolean FlutterError(String str);

    CryptoConfig IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(DrmSessionEventListener.EventDispatcher eventDispatcher);

    int ToggleMessage();

    Map<String, String> ToggleMessageCompanion();

    UUID WakelockPlusApi();

    boolean WakelockPlusApiCompanion();

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.DrmSession$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void IsEnabledMessageCompanion(DrmSession drmSession, DrmSession drmSession2) {
            if (drmSession == drmSession2) {
                return;
            }
            if (drmSession2 != null) {
                drmSession2.FlutterError((DrmSessionEventListener.EventDispatcher) null);
            }
            if (drmSession != null) {
                drmSession.IsEnabledMessageCompanion(null);
            }
        }
    }

    public static class DrmSessionException extends IOException {
        public final int IsEnabledMessage;

        public DrmSessionException(Throwable th, int i) {
            super(th);
            this.IsEnabledMessage = i;
        }
    }
}
