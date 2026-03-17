package androidx.media3.exoplayer.drm;

import android.os.ConditionVariable;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes6.dex */
public final class OfflineLicenseHelper {
    private static final Format IsEnabledMessage;
    final DefaultDrmSessionManager ColorUtils;
    private final ConditionVariable ColorUtilsCompanion;
    final DrmSessionEventListener.EventDispatcher FlutterError;

    static {
        Format.Builder builder = new Format.Builder();
        builder.Messages_gKt = new DrmInitData(new DrmInitData.SchemeData[0]);
        IsEnabledMessage = new Format(builder, (byte) 0);
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.OfflineLicenseHelper$1, reason: invalid class name */
    class AnonymousClass1 implements DrmSessionEventListener {
        final /* synthetic */ OfflineLicenseHelper ColorUtilsCompanion;

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            this.ColorUtilsCompanion.ColorUtilsCompanion.open();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void ColorUtilsCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
            this.ColorUtilsCompanion.ColorUtilsCompanion.open();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            this.ColorUtilsCompanion.ColorUtilsCompanion.open();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void ColorUtilsCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            this.ColorUtilsCompanion.ColorUtilsCompanion.open();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final /* synthetic */ void IsEnabledMessageCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            DrmSessionEventListener.CC.IsEnabledMessage();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final /* synthetic */ void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId, int i2) {
            DrmSessionEventListener.CC.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final /* synthetic */ void ColorUtilsCompanion() {
            DrmSessionEventListener.CC.FlutterError();
        }
    }
}
