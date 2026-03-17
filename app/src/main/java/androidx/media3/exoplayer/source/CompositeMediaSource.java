package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CompositeMediaSource<T> extends BaseMediaSource {
    private Handler ColorUtils;
    private TransferListener ColorUtilsCompanion;
    private final HashMap<T, MediaSourceAndListener<T>> IsEnabledMessageCompanion = new HashMap<>();

    protected long ColorUtils(T t, long j, MediaSource.MediaPeriodId mediaPeriodId) {
        return j;
    }

    protected MediaSource.MediaPeriodId ColorUtils(T t, MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId;
    }

    /* JADX INFO: renamed from: ColorUtils */
    public abstract void IsEnabledMessage(T t, MediaSource mediaSource, Timeline timeline);

    protected int IsEnabledMessageCompanion(T t, int i) {
        return i;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public void ColorUtilsCompanion(TransferListener transferListener) {
        this.ColorUtilsCompanion = transferListener;
        this.ColorUtils = Util.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public void FlutterError() throws IOException {
        Iterator<MediaSourceAndListener<T>> it = this.IsEnabledMessageCompanion.values().iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessageCompanion.FlutterError();
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    protected void ToggleMessageCompanion() {
        for (MediaSourceAndListener<T> mediaSourceAndListener : this.IsEnabledMessageCompanion.values()) {
            mediaSourceAndListener.IsEnabledMessageCompanion.IsEnabledMessageCompanion(mediaSourceAndListener.ColorUtilsCompanion);
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    protected void WakelockPlusApi() {
        for (MediaSourceAndListener<T> mediaSourceAndListener : this.IsEnabledMessageCompanion.values()) {
            mediaSourceAndListener.IsEnabledMessageCompanion.IsEnabledMessage(mediaSourceAndListener.ColorUtilsCompanion);
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public void ColorUtils() {
        for (MediaSourceAndListener<T> mediaSourceAndListener : this.IsEnabledMessageCompanion.values()) {
            mediaSourceAndListener.IsEnabledMessageCompanion.ColorUtils(mediaSourceAndListener.ColorUtilsCompanion);
            mediaSourceAndListener.IsEnabledMessageCompanion.IsEnabledMessageCompanion(mediaSourceAndListener.ColorUtils);
            mediaSourceAndListener.IsEnabledMessageCompanion.ColorUtilsCompanion(mediaSourceAndListener.ColorUtils);
        }
        this.IsEnabledMessageCompanion.clear();
    }

    public final void FlutterError(final T t, MediaSource mediaSource) {
        Assertions.ColorUtilsCompanion(!this.IsEnabledMessageCompanion.containsKey(t));
        MediaSource.MediaSourceCaller mediaSourceCaller = new MediaSource.MediaSourceCaller() { // from class: androidx.media3.exoplayer.source.CompositeMediaSource$$ExternalSyntheticLambda0
            @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
            public final void ColorUtils(MediaSource mediaSource2, Timeline timeline) {
                this.ColorUtils.IsEnabledMessage(t, mediaSource2, timeline);
            }
        };
        ForwardingEventListener forwardingEventListener = new ForwardingEventListener(t);
        this.IsEnabledMessageCompanion.put(t, new MediaSourceAndListener<>(mediaSource, mediaSourceCaller, forwardingEventListener));
        mediaSource.IsEnabledMessage((Handler) Assertions.FlutterError(this.ColorUtils), (MediaSourceEventListener) forwardingEventListener);
        mediaSource.IsEnabledMessage((Handler) Assertions.FlutterError(this.ColorUtils), (DrmSessionEventListener) forwardingEventListener);
        mediaSource.IsEnabledMessage(mediaSourceCaller, this.ColorUtilsCompanion, Messages_gKt());
        if (ToggleMessage()) {
            return;
        }
        mediaSource.IsEnabledMessage(mediaSourceCaller);
    }

    protected final void ColorUtilsCompanion(T t) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.FlutterError(this.IsEnabledMessageCompanion.get(t));
        mediaSourceAndListener.IsEnabledMessageCompanion.IsEnabledMessageCompanion(mediaSourceAndListener.ColorUtilsCompanion);
    }

    protected final void IsEnabledMessageCompanion(T t) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.FlutterError(this.IsEnabledMessageCompanion.get(t));
        mediaSourceAndListener.IsEnabledMessageCompanion.IsEnabledMessage(mediaSourceAndListener.ColorUtilsCompanion);
    }

    public final void ColorUtils(T t) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.FlutterError(this.IsEnabledMessageCompanion.remove(t));
        mediaSourceAndListener.IsEnabledMessageCompanion.ColorUtils(mediaSourceAndListener.ColorUtilsCompanion);
        mediaSourceAndListener.IsEnabledMessageCompanion.IsEnabledMessageCompanion(mediaSourceAndListener.ColorUtils);
        mediaSourceAndListener.IsEnabledMessageCompanion.ColorUtilsCompanion(mediaSourceAndListener.ColorUtils);
    }

    static final class MediaSourceAndListener<T> {
        public final CompositeMediaSource<T>.ForwardingEventListener ColorUtils;
        public final MediaSource.MediaSourceCaller ColorUtilsCompanion;
        public final MediaSource IsEnabledMessageCompanion;

        public MediaSourceAndListener(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller, CompositeMediaSource<T>.ForwardingEventListener forwardingEventListener) {
            this.IsEnabledMessageCompanion = mediaSource;
            this.ColorUtilsCompanion = mediaSourceCaller;
            this.ColorUtils = forwardingEventListener;
        }
    }

    final class ForwardingEventListener implements MediaSourceEventListener, DrmSessionEventListener {
        private MediaSourceEventListener.EventDispatcher ColorUtils;
        private final T FlutterError;
        private DrmSessionEventListener.EventDispatcher IsEnabledMessageCompanion;

        public ForwardingEventListener(T t) {
            this.ColorUtils = new MediaSourceEventListener.EventDispatcher(CompositeMediaSource.this.WakelockPlusApi.ColorUtils, 0, null);
            this.IsEnabledMessageCompanion = new DrmSessionEventListener.EventDispatcher(CompositeMediaSource.this.Messages_gKt.ColorUtilsCompanion, 0, null);
            this.FlutterError = t;
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        public final void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (FlutterError(i, mediaPeriodId)) {
                this.ColorUtils.IsEnabledMessage(loadEventInfo, IsEnabledMessage(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        public final void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (FlutterError(i, mediaPeriodId)) {
                this.ColorUtils.ColorUtils(loadEventInfo, IsEnabledMessage(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        public final void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (FlutterError(i, mediaPeriodId)) {
                this.ColorUtils.ColorUtilsCompanion(loadEventInfo, IsEnabledMessage(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        public final void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
            if (FlutterError(i, mediaPeriodId)) {
                this.ColorUtils.ColorUtilsCompanion(loadEventInfo, IsEnabledMessage(mediaLoadData, mediaPeriodId), iOException, z);
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        public final void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (FlutterError(i, mediaPeriodId)) {
                this.ColorUtils.FlutterError(IsEnabledMessage(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        public final void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (FlutterError(i, mediaPeriodId)) {
                this.ColorUtils.ColorUtils(IsEnabledMessage(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId, int i2) {
            if (FlutterError(i, mediaPeriodId)) {
                this.IsEnabledMessageCompanion.ColorUtils(i2);
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (FlutterError(i, mediaPeriodId)) {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void ColorUtilsCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
            if (FlutterError(i, mediaPeriodId)) {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion(exc);
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (FlutterError(i, mediaPeriodId)) {
                this.IsEnabledMessageCompanion.IsEnabledMessage();
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void ColorUtilsCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (FlutterError(i, mediaPeriodId)) {
                this.IsEnabledMessageCompanion.ColorUtils();
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void IsEnabledMessageCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (FlutterError(i, mediaPeriodId)) {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            }
        }

        private boolean FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            MediaSource.MediaPeriodId mediaPeriodIdColorUtils;
            if (mediaPeriodId != null) {
                mediaPeriodIdColorUtils = CompositeMediaSource.this.ColorUtils(this.FlutterError, mediaPeriodId);
                if (mediaPeriodIdColorUtils == null) {
                    return false;
                }
            } else {
                mediaPeriodIdColorUtils = null;
            }
            int iIsEnabledMessageCompanion = CompositeMediaSource.this.IsEnabledMessageCompanion(this.FlutterError, i);
            if (this.ColorUtils.IsEnabledMessage != iIsEnabledMessageCompanion || !Util.IsEnabledMessageCompanion(this.ColorUtils.FlutterError, mediaPeriodIdColorUtils)) {
                this.ColorUtils = new MediaSourceEventListener.EventDispatcher(CompositeMediaSource.this.WakelockPlusApi.ColorUtils, iIsEnabledMessageCompanion, mediaPeriodIdColorUtils);
            }
            if (this.IsEnabledMessageCompanion.ColorUtils == iIsEnabledMessageCompanion && Util.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.FlutterError, mediaPeriodIdColorUtils)) {
                return true;
            }
            this.IsEnabledMessageCompanion = new DrmSessionEventListener.EventDispatcher(CompositeMediaSource.this.Messages_gKt.ColorUtilsCompanion, iIsEnabledMessageCompanion, mediaPeriodIdColorUtils);
            return true;
        }

        private MediaLoadData IsEnabledMessage(MediaLoadData mediaLoadData, MediaSource.MediaPeriodId mediaPeriodId) {
            long jColorUtils = CompositeMediaSource.this.ColorUtils(this.FlutterError, mediaLoadData.ColorUtils, mediaPeriodId);
            long jColorUtils2 = CompositeMediaSource.this.ColorUtils(this.FlutterError, mediaLoadData.IsEnabledMessage, mediaPeriodId);
            return (jColorUtils == mediaLoadData.ColorUtils && jColorUtils2 == mediaLoadData.IsEnabledMessage) ? mediaLoadData : new MediaLoadData(mediaLoadData.IsEnabledMessageCompanion, mediaLoadData.WakelockPlusApi, mediaLoadData.ColorUtilsCompanion, mediaLoadData.ToggleMessageCompanion, mediaLoadData.FlutterError, jColorUtils, jColorUtils2);
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final /* synthetic */ void ColorUtilsCompanion() {
            DrmSessionEventListener.CC.FlutterError();
        }
    }
}
