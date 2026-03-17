package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public interface MediaSourceEventListener {
    void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z);

    void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData);

    void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData);

    public static class EventDispatcher {
        public final CopyOnWriteArrayList<ListenerAndHandler> ColorUtils;
        public final MediaSource.MediaPeriodId FlutterError;
        public final int IsEnabledMessage;

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public EventDispatcher(CopyOnWriteArrayList<ListenerAndHandler> copyOnWriteArrayList, int i, MediaSource.MediaPeriodId mediaPeriodId) {
            this.ColorUtils = copyOnWriteArrayList;
            this.IsEnabledMessage = i;
            this.FlutterError = mediaPeriodId;
        }

        public final void IsEnabledMessageCompanion(LoadEventInfo loadEventInfo, int i, int i2, Format format, int i3, Object obj, long j, long j2) {
            IsEnabledMessage(loadEventInfo, new MediaLoadData(i, i2, format, i3, obj, Util.ColorUtils(j), Util.ColorUtils(j2)));
        }

        public final void IsEnabledMessage(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.ColorUtils) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.ColorUtils;
                Util.FlutterError(listenerAndHandler.IsEnabledMessage, new Runnable() { // from class: androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher eventDispatcher = this.ColorUtilsCompanion;
                        mediaSourceEventListener.ColorUtils(eventDispatcher.IsEnabledMessage, eventDispatcher.FlutterError, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        public final void ColorUtilsCompanion(LoadEventInfo loadEventInfo, int i, int i2, Format format, int i3, Object obj, long j, long j2) {
            ColorUtils(loadEventInfo, new MediaLoadData(i, i2, format, i3, obj, Util.ColorUtils(j), Util.ColorUtils(j2)));
        }

        public final void ColorUtils(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.ColorUtils) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.ColorUtils;
                Util.FlutterError(listenerAndHandler.IsEnabledMessage, new Runnable() { // from class: androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher eventDispatcher = this.FlutterError;
                        mediaSourceEventListener.FlutterError(eventDispatcher.IsEnabledMessage, eventDispatcher.FlutterError, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        public final void ColorUtils(LoadEventInfo loadEventInfo, int i, int i2, Format format, int i3, Object obj, long j, long j2) {
            ColorUtilsCompanion(loadEventInfo, new MediaLoadData(i, i2, format, i3, obj, Util.ColorUtils(j), Util.ColorUtils(j2)));
        }

        public final void ColorUtilsCompanion(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.ColorUtils) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.ColorUtils;
                Util.FlutterError(listenerAndHandler.IsEnabledMessage, new Runnable() { // from class: androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher eventDispatcher = this.ColorUtilsCompanion;
                        mediaSourceEventListener.IsEnabledMessage(eventDispatcher.IsEnabledMessage, eventDispatcher.FlutterError, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        public final void IsEnabledMessage(LoadEventInfo loadEventInfo, int i, int i2, Format format, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
            ColorUtilsCompanion(loadEventInfo, new MediaLoadData(i, i2, format, i3, obj, Util.ColorUtils(j), Util.ColorUtils(j2)), iOException, z);
        }

        public final void ColorUtilsCompanion(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z) {
            for (ListenerAndHandler listenerAndHandler : this.ColorUtils) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.ColorUtils;
                Util.FlutterError(listenerAndHandler.IsEnabledMessage, new Runnable() { // from class: androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher eventDispatcher = this.IsEnabledMessageCompanion;
                        mediaSourceEventListener.FlutterError(eventDispatcher.IsEnabledMessage, eventDispatcher.FlutterError, loadEventInfo, mediaLoadData, iOException, z);
                    }
                });
            }
        }

        public final void FlutterError(final MediaLoadData mediaLoadData) {
            final MediaSource.MediaPeriodId mediaPeriodId = (MediaSource.MediaPeriodId) Assertions.FlutterError(this.FlutterError);
            for (ListenerAndHandler listenerAndHandler : this.ColorUtils) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.ColorUtils;
                Util.FlutterError(listenerAndHandler.IsEnabledMessage, new Runnable() { // from class: androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher eventDispatcher = this.FlutterError;
                        mediaSourceEventListener.IsEnabledMessage(eventDispatcher.IsEnabledMessage, mediaPeriodId, mediaLoadData);
                    }
                });
            }
        }

        public final void ColorUtils(final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.ColorUtils) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.ColorUtils;
                Util.FlutterError(listenerAndHandler.IsEnabledMessage, new Runnable() { // from class: androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher eventDispatcher = this.ColorUtils;
                        mediaSourceEventListener.FlutterError(eventDispatcher.IsEnabledMessage, eventDispatcher.FlutterError, mediaLoadData);
                    }
                });
            }
        }

        public static final class ListenerAndHandler {
            public MediaSourceEventListener ColorUtils;
            public Handler IsEnabledMessage;

            public ListenerAndHandler(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
                this.IsEnabledMessage = handler;
                this.ColorUtils = mediaSourceEventListener;
            }
        }
    }
}
