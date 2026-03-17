package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.MediaSourceList;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MaskingMediaPeriod;
import androidx.media3.exoplayer.source.MaskingMediaSource;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.ShuffleOrder;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
final class MediaSourceList {
    private final AnalyticsCollector ArtificialStackFrames;
    boolean IsEnabledMessageCompanion;
    TransferListener ToggleMessage;
    private final HandlerWrapper WakelockPlusApi;
    private final PlayerId WakelockPlusApiCodec;
    final MediaSourceListInfoRefreshListener WakelockPlusApiCompanion;
    ShuffleOrder ToggleMessageCompanion = new ShuffleOrder.DefaultShuffleOrder();
    final IdentityHashMap<MediaPeriod, MediaSourceHolder> ColorUtilsCompanion = new IdentityHashMap<>();
    final Map<Object, MediaSourceHolder> IsEnabledMessage = new HashMap();
    final List<MediaSourceHolder> Messages_gKt = new ArrayList();
    final HashMap<MediaSourceHolder, MediaSourceAndListener> FlutterError = new HashMap<>();
    final Set<MediaSourceHolder> ColorUtils = new HashSet();

    public interface MediaSourceListInfoRefreshListener {
        void ColorUtilsCompanion();
    }

    public MediaSourceList(MediaSourceListInfoRefreshListener mediaSourceListInfoRefreshListener, AnalyticsCollector analyticsCollector, HandlerWrapper handlerWrapper, PlayerId playerId) {
        this.WakelockPlusApiCodec = playerId;
        this.WakelockPlusApiCompanion = mediaSourceListInfoRefreshListener;
        this.ArtificialStackFrames = analyticsCollector;
        this.WakelockPlusApi = handlerWrapper;
    }

    public final Timeline ColorUtilsCompanion(int i, List<MediaSourceHolder> list, ShuffleOrder shuffleOrder) {
        if (!list.isEmpty()) {
            this.ToggleMessageCompanion = shuffleOrder;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                MediaSourceHolder mediaSourceHolder = list.get(i2 - i);
                if (i2 > 0) {
                    MediaSourceHolder mediaSourceHolder2 = this.Messages_gKt.get(i2 - 1);
                    mediaSourceHolder.IsEnabledMessageCompanion = mediaSourceHolder2.IsEnabledMessageCompanion + mediaSourceHolder2.FlutterError.IsEnabledMessageCompanion.IsEnabledMessage();
                    mediaSourceHolder.ColorUtilsCompanion = false;
                    mediaSourceHolder.ColorUtils.clear();
                } else {
                    mediaSourceHolder.IsEnabledMessageCompanion = 0;
                    mediaSourceHolder.ColorUtilsCompanion = false;
                    mediaSourceHolder.ColorUtils.clear();
                }
                IsEnabledMessage(i2, mediaSourceHolder.FlutterError.IsEnabledMessageCompanion.IsEnabledMessage());
                this.Messages_gKt.add(i2, mediaSourceHolder);
                this.IsEnabledMessage.put(mediaSourceHolder.IsEnabledMessage, mediaSourceHolder);
                if (this.IsEnabledMessageCompanion) {
                    ColorUtilsCompanion(mediaSourceHolder);
                    if (this.ColorUtilsCompanion.isEmpty()) {
                        this.ColorUtils.add(mediaSourceHolder);
                    } else {
                        MediaSourceAndListener mediaSourceAndListener = this.FlutterError.get(mediaSourceHolder);
                        if (mediaSourceAndListener != null) {
                            mediaSourceAndListener.IsEnabledMessageCompanion.IsEnabledMessage(mediaSourceAndListener.FlutterError);
                        }
                    }
                }
            }
        }
        return ColorUtils();
    }

    public final void FlutterError(MediaPeriod mediaPeriod) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.FlutterError(this.ColorUtilsCompanion.remove(mediaPeriod));
        mediaSourceHolder.FlutterError.IsEnabledMessageCompanion(mediaPeriod);
        mediaSourceHolder.ColorUtils.remove(((MaskingMediaPeriod) mediaPeriod).FlutterError);
        if (!this.ColorUtilsCompanion.isEmpty()) {
            FlutterError();
        }
        IsEnabledMessageCompanion(mediaSourceHolder);
    }

    public final void IsEnabledMessage() {
        for (MediaSourceAndListener mediaSourceAndListener : this.FlutterError.values()) {
            try {
                mediaSourceAndListener.IsEnabledMessageCompanion.ColorUtils(mediaSourceAndListener.FlutterError);
            } catch (RuntimeException e) {
                Log.ColorUtilsCompanion("MediaSourceList", "Failed to release child source.", e);
            }
            mediaSourceAndListener.IsEnabledMessageCompanion.IsEnabledMessageCompanion(mediaSourceAndListener.ColorUtilsCompanion);
            mediaSourceAndListener.IsEnabledMessageCompanion.ColorUtilsCompanion(mediaSourceAndListener.ColorUtilsCompanion);
        }
        this.FlutterError.clear();
        this.ColorUtils.clear();
        this.IsEnabledMessageCompanion = false;
    }

    public final Timeline ColorUtils() {
        if (this.Messages_gKt.isEmpty()) {
            return Timeline.ColorUtilsCompanion;
        }
        int iIsEnabledMessage = 0;
        for (int i = 0; i < this.Messages_gKt.size(); i++) {
            MediaSourceHolder mediaSourceHolder = this.Messages_gKt.get(i);
            mediaSourceHolder.IsEnabledMessageCompanion = iIsEnabledMessage;
            iIsEnabledMessage += mediaSourceHolder.FlutterError.IsEnabledMessageCompanion.IsEnabledMessage();
        }
        return new PlaylistTimeline(this.Messages_gKt, this.ToggleMessageCompanion);
    }

    final void FlutterError() {
        Iterator<MediaSourceHolder> it = this.ColorUtils.iterator();
        while (it.hasNext()) {
            MediaSourceHolder next = it.next();
            if (next.ColorUtils.isEmpty()) {
                MediaSourceAndListener mediaSourceAndListener = this.FlutterError.get(next);
                if (mediaSourceAndListener != null) {
                    mediaSourceAndListener.IsEnabledMessageCompanion.IsEnabledMessage(mediaSourceAndListener.FlutterError);
                }
                it.remove();
            }
        }
    }

    final void IsEnabledMessageCompanion(int i, int i2) {
        while (true) {
            i2--;
            if (i2 < i) {
                return;
            }
            MediaSourceHolder mediaSourceHolderRemove = this.Messages_gKt.remove(i2);
            this.IsEnabledMessage.remove(mediaSourceHolderRemove.IsEnabledMessage);
            IsEnabledMessage(i2, -mediaSourceHolderRemove.FlutterError.IsEnabledMessageCompanion.IsEnabledMessage());
            mediaSourceHolderRemove.ColorUtilsCompanion = true;
            if (this.IsEnabledMessageCompanion) {
                IsEnabledMessageCompanion(mediaSourceHolderRemove);
            }
        }
    }

    private void IsEnabledMessage(int i, int i2) {
        while (i < this.Messages_gKt.size()) {
            this.Messages_gKt.get(i).IsEnabledMessageCompanion += i2;
            i++;
        }
    }

    final void ColorUtilsCompanion(MediaSourceHolder mediaSourceHolder) {
        MaskingMediaSource maskingMediaSource = mediaSourceHolder.FlutterError;
        MediaSource.MediaSourceCaller mediaSourceCaller = new MediaSource.MediaSourceCaller() { // from class: androidx.media3.exoplayer.MediaSourceList$$ExternalSyntheticLambda0
            @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
            public final void ColorUtils(MediaSource mediaSource, Timeline timeline) {
                this.FlutterError.WakelockPlusApiCompanion.ColorUtilsCompanion();
            }
        };
        ForwardingEventListener forwardingEventListener = new ForwardingEventListener(mediaSourceHolder);
        this.FlutterError.put(mediaSourceHolder, new MediaSourceAndListener(maskingMediaSource, mediaSourceCaller, forwardingEventListener));
        maskingMediaSource.IsEnabledMessage(Util.ColorUtilsCompanion(), (MediaSourceEventListener) forwardingEventListener);
        maskingMediaSource.IsEnabledMessage(Util.ColorUtilsCompanion(), (DrmSessionEventListener) forwardingEventListener);
        maskingMediaSource.IsEnabledMessage(mediaSourceCaller, this.ToggleMessage, this.WakelockPlusApiCodec);
    }

    private void IsEnabledMessageCompanion(MediaSourceHolder mediaSourceHolder) {
        if (mediaSourceHolder.ColorUtilsCompanion && mediaSourceHolder.ColorUtils.isEmpty()) {
            MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.FlutterError(this.FlutterError.remove(mediaSourceHolder));
            mediaSourceAndListener.IsEnabledMessageCompanion.ColorUtils(mediaSourceAndListener.FlutterError);
            mediaSourceAndListener.IsEnabledMessageCompanion.IsEnabledMessageCompanion(mediaSourceAndListener.ColorUtilsCompanion);
            mediaSourceAndListener.IsEnabledMessageCompanion.ColorUtilsCompanion(mediaSourceAndListener.ColorUtilsCompanion);
            this.ColorUtils.remove(mediaSourceHolder);
        }
    }

    static Object IsEnabledMessage(Object obj) {
        return PlaylistTimeline.IsEnabledMessageCompanion(obj);
    }

    static Object ColorUtilsCompanion(Object obj) {
        return PlaylistTimeline.IsEnabledMessage(obj);
    }

    static final class MediaSourceHolder implements MediaSourceInfoHolder {
        public boolean ColorUtilsCompanion;
        public final MaskingMediaSource FlutterError;
        public int IsEnabledMessageCompanion;
        public final List<MediaSource.MediaPeriodId> ColorUtils = new ArrayList();
        public final Object IsEnabledMessage = new Object();

        public MediaSourceHolder(MediaSource mediaSource, boolean z) {
            this.FlutterError = new MaskingMediaSource(mediaSource, z);
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        public final Timeline IsEnabledMessageCompanion() {
            return this.FlutterError.IsEnabledMessageCompanion;
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        public final Object ColorUtilsCompanion() {
            return this.IsEnabledMessage;
        }
    }

    static final class MediaSourceAndListener {
        public final ForwardingEventListener ColorUtilsCompanion;
        public final MediaSource.MediaSourceCaller FlutterError;
        public final MediaSource IsEnabledMessageCompanion;

        public MediaSourceAndListener(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller, ForwardingEventListener forwardingEventListener) {
            this.IsEnabledMessageCompanion = mediaSource;
            this.FlutterError = mediaSourceCaller;
            this.ColorUtilsCompanion = forwardingEventListener;
        }
    }

    final class ForwardingEventListener implements MediaSourceEventListener, DrmSessionEventListener {
        private final MediaSourceHolder ColorUtilsCompanion;

        public ForwardingEventListener(MediaSourceHolder mediaSourceHolder) {
            this.ColorUtilsCompanion = mediaSourceHolder;
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        public final void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            final Pair<Integer, MediaSource.MediaPeriodId> pairFlutterError = FlutterError(i, mediaPeriodId);
            if (pairFlutterError != null) {
                MediaSourceList.this.WakelockPlusApi.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda11
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.FlutterError;
                        Pair pair = pairFlutterError;
                        MediaSourceList.this.ArtificialStackFrames.ColorUtils(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        public final void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            final Pair<Integer, MediaSource.MediaPeriodId> pairFlutterError = FlutterError(i, mediaPeriodId);
            if (pairFlutterError != null) {
                MediaSourceList.this.WakelockPlusApi.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.IsEnabledMessage;
                        Pair pair = pairFlutterError;
                        MediaSourceList.this.ArtificialStackFrames.FlutterError(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        public final void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            final Pair<Integer, MediaSource.MediaPeriodId> pairFlutterError = FlutterError(i, mediaPeriodId);
            if (pairFlutterError != null) {
                MediaSourceList.this.WakelockPlusApi.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.IsEnabledMessageCompanion;
                        Pair pair = pairFlutterError;
                        MediaSourceList.this.ArtificialStackFrames.IsEnabledMessage(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        public final void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z) {
            final Pair<Integer, MediaSource.MediaPeriodId> pairFlutterError = FlutterError(i, mediaPeriodId);
            if (pairFlutterError != null) {
                MediaSourceList.this.WakelockPlusApi.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.ColorUtilsCompanion;
                        Pair pair = pairFlutterError;
                        MediaSourceList.this.ArtificialStackFrames.FlutterError(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData, iOException, z);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        public final void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
            final Pair<Integer, MediaSource.MediaPeriodId> pairFlutterError = FlutterError(i, mediaPeriodId);
            if (pairFlutterError != null) {
                MediaSourceList.this.WakelockPlusApi.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.ColorUtilsCompanion;
                        Pair pair = pairFlutterError;
                        MediaSourceList.this.ArtificialStackFrames.IsEnabledMessage(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) Assertions.FlutterError((MediaSource.MediaPeriodId) pair.second), mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        public final void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
            final Pair<Integer, MediaSource.MediaPeriodId> pairFlutterError = FlutterError(i, mediaPeriodId);
            if (pairFlutterError != null) {
                MediaSourceList.this.WakelockPlusApi.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.IsEnabledMessageCompanion;
                        Pair pair = pairFlutterError;
                        MediaSourceList.this.ArtificialStackFrames.FlutterError(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId, final int i2) {
            final Pair<Integer, MediaSource.MediaPeriodId> pairFlutterError = FlutterError(i, mediaPeriodId);
            if (pairFlutterError != null) {
                MediaSourceList.this.WakelockPlusApi.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda10
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.IsEnabledMessage;
                        Pair pair = pairFlutterError;
                        MediaSourceList.this.ArtificialStackFrames.ColorUtils(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, i2);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair<Integer, MediaSource.MediaPeriodId> pairFlutterError = FlutterError(i, mediaPeriodId);
            if (pairFlutterError != null) {
                MediaSourceList.this.WakelockPlusApi.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.IsEnabledMessage;
                        Pair pair = pairFlutterError;
                        MediaSourceList.this.ArtificialStackFrames.ColorUtils(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void ColorUtilsCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId, final Exception exc) {
            final Pair<Integer, MediaSource.MediaPeriodId> pairFlutterError = FlutterError(i, mediaPeriodId);
            if (pairFlutterError != null) {
                MediaSourceList.this.WakelockPlusApi.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.IsEnabledMessage;
                        Pair pair = pairFlutterError;
                        MediaSourceList.this.ArtificialStackFrames.ColorUtilsCompanion(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, exc);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair<Integer, MediaSource.MediaPeriodId> pairFlutterError = FlutterError(i, mediaPeriodId);
            if (pairFlutterError != null) {
                MediaSourceList.this.WakelockPlusApi.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.IsEnabledMessage;
                        Pair pair = pairFlutterError;
                        MediaSourceList.this.ArtificialStackFrames.IsEnabledMessage(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void ColorUtilsCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair<Integer, MediaSource.MediaPeriodId> pairFlutterError = FlutterError(i, mediaPeriodId);
            if (pairFlutterError != null) {
                MediaSourceList.this.WakelockPlusApi.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.IsEnabledMessageCompanion;
                        Pair pair = pairFlutterError;
                        MediaSourceList.this.ArtificialStackFrames.ColorUtilsCompanion(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final void IsEnabledMessageCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair<Integer, MediaSource.MediaPeriodId> pairFlutterError = FlutterError(i, mediaPeriodId);
            if (pairFlutterError != null) {
                MediaSourceList.this.WakelockPlusApi.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.IsEnabledMessageCompanion;
                        Pair pair = pairFlutterError;
                        MediaSourceList.this.ArtificialStackFrames.IsEnabledMessageCompanion(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
                    }
                });
            }
        }

        private Pair<Integer, MediaSource.MediaPeriodId> FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            MediaSource.MediaPeriodId mediaPeriodId2 = null;
            if (mediaPeriodId != null) {
                MediaSource.MediaPeriodId mediaPeriodIdIsEnabledMessageCompanion = MediaSourceList.IsEnabledMessageCompanion(this.ColorUtilsCompanion, mediaPeriodId);
                if (mediaPeriodIdIsEnabledMessageCompanion == null) {
                    return null;
                }
                mediaPeriodId2 = mediaPeriodIdIsEnabledMessageCompanion;
            }
            return Pair.create(Integer.valueOf(MediaSourceList.ColorUtilsCompanion(this.ColorUtilsCompanion, i)), mediaPeriodId2);
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        public final /* synthetic */ void ColorUtilsCompanion() {
            DrmSessionEventListener.CC.FlutterError();
        }
    }

    static /* synthetic */ MediaSource.MediaPeriodId IsEnabledMessageCompanion(MediaSourceHolder mediaSourceHolder, MediaSource.MediaPeriodId mediaPeriodId) {
        for (int i = 0; i < mediaSourceHolder.ColorUtils.size(); i++) {
            if (mediaSourceHolder.ColorUtils.get(i).ColorUtilsCompanion == mediaPeriodId.ColorUtilsCompanion) {
                return mediaPeriodId.IsEnabledMessageCompanion(PlaylistTimeline.FlutterError(mediaSourceHolder.IsEnabledMessage, mediaPeriodId.IsEnabledMessage));
            }
        }
        return null;
    }

    static /* synthetic */ int ColorUtilsCompanion(MediaSourceHolder mediaSourceHolder, int i) {
        return i + mediaSourceHolder.IsEnabledMessageCompanion;
    }
}
