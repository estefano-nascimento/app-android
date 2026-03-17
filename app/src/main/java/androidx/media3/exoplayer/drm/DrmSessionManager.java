package androidx.media3.exoplayer.drm;

import android.os.Looper;
import androidx.media3.common.Format;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;

/* JADX INFO: loaded from: classes6.dex */
public interface DrmSessionManager {
    public static final DrmSessionManager IsEnabledMessage = new DrmSessionManager() { // from class: androidx.media3.exoplayer.drm.DrmSessionManager.1
        @Override // androidx.media3.exoplayer.drm.DrmSessionManager
        public final void IsEnabledMessageCompanion(Looper looper, PlayerId playerId) {
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionManager
        public final DrmSession ColorUtilsCompanion(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
            if (format.ITrustedWebActivityService == null) {
                return null;
            }
            return new ErrorStateDrmSession(new DrmSession.DrmSessionException(new UnsupportedDrmException(), PlaybackException.ERROR_CODE_DRM_SCHEME_UNSUPPORTED));
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionManager
        public final int IsEnabledMessage(Format format) {
            return format.ITrustedWebActivityService != null ? 1 : 0;
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionManager
        public final /* synthetic */ void ColorUtilsCompanion() {
            CC.ColorUtilsCompanion();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionManager
        public final /* synthetic */ void ColorUtils() {
            CC.IsEnabledMessage();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionManager
        public final /* synthetic */ DrmSessionReference FlutterError(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
            return CC.ColorUtils();
        }
    };

    void ColorUtils();

    DrmSession ColorUtilsCompanion(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format);

    void ColorUtilsCompanion();

    DrmSessionReference FlutterError(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format);

    int IsEnabledMessage(Format format);

    void IsEnabledMessageCompanion(Looper looper, PlayerId playerId);

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.DrmSessionManager$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void ColorUtilsCompanion() {
        }

        public static void IsEnabledMessage() {
        }

        public static DrmSessionReference ColorUtils() {
            return DrmSessionReference.ColorUtilsCompanion;
        }
    }

    public interface DrmSessionReference {
        public static final DrmSessionReference ColorUtilsCompanion = new DrmSessionReference() { // from class: androidx.media3.exoplayer.drm.DrmSessionManager$DrmSessionReference$$ExternalSyntheticLambda0
            @Override // androidx.media3.exoplayer.drm.DrmSessionManager.DrmSessionReference
            public final void ColorUtilsCompanion() {
                DrmSessionManager.DrmSessionReference.CC.IsEnabledMessageCompanion();
            }
        };

        void ColorUtilsCompanion();

        /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.DrmSessionManager$DrmSessionReference$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static /* synthetic */ void IsEnabledMessageCompanion() {
            }

            static {
                DrmSessionReference drmSessionReference = DrmSessionReference.ColorUtilsCompanion;
            }
        }
    }
}
