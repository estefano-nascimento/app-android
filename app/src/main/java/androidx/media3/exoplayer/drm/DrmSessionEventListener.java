package androidx.media3.exoplayer.drm;

import android.os.Handler;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.MediaSource;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public interface DrmSessionEventListener {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.DrmSessionEventListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @Deprecated
        public static void FlutterError() {
        }

        public static void IsEnabledMessage() {
        }

        public static void IsEnabledMessageCompanion() {
        }
    }

    void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId);

    void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId, int i2);

    @Deprecated
    void ColorUtilsCompanion();

    void ColorUtilsCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId);

    void ColorUtilsCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId, Exception exc);

    void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId);

    void IsEnabledMessageCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId);

    public static class EventDispatcher {
        public final int ColorUtils;
        public final CopyOnWriteArrayList<ListenerAndHandler> ColorUtilsCompanion;
        public final MediaSource.MediaPeriodId FlutterError;

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public EventDispatcher(CopyOnWriteArrayList<ListenerAndHandler> copyOnWriteArrayList, int i, MediaSource.MediaPeriodId mediaPeriodId) {
            this.ColorUtilsCompanion = copyOnWriteArrayList;
            this.ColorUtils = i;
            this.FlutterError = mediaPeriodId;
        }

        public final void ColorUtils(final int i) {
            for (ListenerAndHandler listenerAndHandler : this.ColorUtilsCompanion) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.ColorUtils;
                Util.FlutterError(listenerAndHandler.IsEnabledMessageCompanion, new Runnable() { // from class: androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.ColorUtilsCompanion;
                        DrmSessionEventListener drmSessionEventListener2 = drmSessionEventListener;
                        int i2 = i;
                        int i3 = eventDispatcher.ColorUtils;
                        MediaSource.MediaPeriodId mediaPeriodId = eventDispatcher.FlutterError;
                        drmSessionEventListener2.ColorUtilsCompanion();
                        drmSessionEventListener2.ColorUtils(eventDispatcher.ColorUtils, eventDispatcher.FlutterError, i2);
                    }
                });
            }
        }

        public final void ColorUtilsCompanion() {
            for (ListenerAndHandler listenerAndHandler : this.ColorUtilsCompanion) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.ColorUtils;
                Util.FlutterError(listenerAndHandler.IsEnabledMessageCompanion, new Runnable() { // from class: androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.IsEnabledMessageCompanion;
                        drmSessionEventListener.ColorUtils(eventDispatcher.ColorUtils, eventDispatcher.FlutterError);
                    }
                });
            }
        }

        public final void ColorUtilsCompanion(final Exception exc) {
            for (ListenerAndHandler listenerAndHandler : this.ColorUtilsCompanion) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.ColorUtils;
                Util.FlutterError(listenerAndHandler.IsEnabledMessageCompanion, new Runnable() { // from class: androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.IsEnabledMessage;
                        drmSessionEventListener.ColorUtilsCompanion(eventDispatcher.ColorUtils, eventDispatcher.FlutterError, exc);
                    }
                });
            }
        }

        public final void IsEnabledMessage() {
            for (ListenerAndHandler listenerAndHandler : this.ColorUtilsCompanion) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.ColorUtils;
                Util.FlutterError(listenerAndHandler.IsEnabledMessageCompanion, new Runnable() { // from class: androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.IsEnabledMessage;
                        drmSessionEventListener.IsEnabledMessage(eventDispatcher.ColorUtils, eventDispatcher.FlutterError);
                    }
                });
            }
        }

        public final void ColorUtils() {
            for (ListenerAndHandler listenerAndHandler : this.ColorUtilsCompanion) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.ColorUtils;
                Util.FlutterError(listenerAndHandler.IsEnabledMessageCompanion, new Runnable() { // from class: androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.IsEnabledMessage;
                        drmSessionEventListener.ColorUtilsCompanion(eventDispatcher.ColorUtils, eventDispatcher.FlutterError);
                    }
                });
            }
        }

        public final void IsEnabledMessageCompanion() {
            for (ListenerAndHandler listenerAndHandler : this.ColorUtilsCompanion) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.ColorUtils;
                Util.FlutterError(listenerAndHandler.IsEnabledMessageCompanion, new Runnable() { // from class: androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.IsEnabledMessage;
                        drmSessionEventListener.IsEnabledMessageCompanion(eventDispatcher.ColorUtils, eventDispatcher.FlutterError);
                    }
                });
            }
        }

        public static final class ListenerAndHandler {
            public DrmSessionEventListener ColorUtils;
            public Handler IsEnabledMessageCompanion;

            public ListenerAndHandler(Handler handler, DrmSessionEventListener drmSessionEventListener) {
                this.IsEnabledMessageCompanion = handler;
                this.ColorUtils = drmSessionEventListener;
            }
        }
    }
}
