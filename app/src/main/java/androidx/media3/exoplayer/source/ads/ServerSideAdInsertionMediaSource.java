package androidx.media3.exoplayer.source.ads;

import android.os.Handler;
import android.util.Pair;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.BaseMediaSource;
import androidx.media3.exoplayer.source.EmptySampleStream;
import androidx.media3.exoplayer.source.ForwardingTimeline;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.collect.ListMultimap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class ServerSideAdInsertionMediaSource extends BaseMediaSource implements MediaSource.MediaSourceCaller, MediaSourceEventListener, DrmSessionEventListener {
    private SharedMediaPeriod ColorUtils;
    private final AdPlaybackStateUpdater ColorUtilsCompanion;
    private ImmutableMap<Object, AdPlaybackState> FlutterError;
    private final DrmSessionEventListener.EventDispatcher IsEnabledMessage;
    private final ListMultimap<Pair<Long, Object>, SharedMediaPeriod> IsEnabledMessageCompanion;
    private final MediaSource ToggleMessage;
    private final MediaSourceEventListener.EventDispatcher ToggleMessageCompanion;
    private Handler WakelockPlusApiCompanion;

    public interface AdPlaybackStateUpdater {
        boolean IsEnabledMessageCompanion();
    }

    final /* synthetic */ void ColorUtils(ImmutableMap immutableMap, Timeline timeline) {
        AdPlaybackState adPlaybackState;
        for (SharedMediaPeriod sharedMediaPeriod : this.IsEnabledMessageCompanion.values()) {
            AdPlaybackState adPlaybackState2 = (AdPlaybackState) immutableMap.get(sharedMediaPeriod.WakelockPlusApiCompanioncodec2);
            if (adPlaybackState2 != null) {
                sharedMediaPeriod.ColorUtils = adPlaybackState2;
            }
        }
        SharedMediaPeriod sharedMediaPeriod2 = this.ColorUtils;
        if (sharedMediaPeriod2 != null && (adPlaybackState = (AdPlaybackState) immutableMap.get(sharedMediaPeriod2.WakelockPlusApiCompanioncodec2)) != null) {
            this.ColorUtils.ColorUtils = adPlaybackState;
        }
        this.FlutterError = immutableMap;
        ColorUtilsCompanion(new ServerSideAdInsertionTimeline(timeline, immutableMap));
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaItem IsEnabledMessageCompanion() {
        return this.ToggleMessage.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void ColorUtils(MediaItem mediaItem) {
        this.ToggleMessage.ColorUtils(mediaItem);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtilsCompanion(TransferListener transferListener) {
        Handler handlerIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion();
        synchronized (this) {
            this.WakelockPlusApiCompanion = handlerIsEnabledMessageCompanion;
        }
        this.ToggleMessage.IsEnabledMessage(handlerIsEnabledMessageCompanion, (MediaSourceEventListener) this);
        this.ToggleMessage.IsEnabledMessage(handlerIsEnabledMessageCompanion, (DrmSessionEventListener) this);
        this.ToggleMessage.IsEnabledMessage(this, transferListener, Messages_gKt());
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void FlutterError() throws IOException {
        this.ToggleMessage.FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void ToggleMessageCompanion() {
        this.ToggleMessage.IsEnabledMessageCompanion((MediaSource.MediaSourceCaller) this);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void WakelockPlusApi() {
        IsEnabledMessage();
        this.ToggleMessage.IsEnabledMessage(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
    public final void ColorUtils(MediaSource mediaSource, Timeline timeline) {
        AdPlaybackStateUpdater adPlaybackStateUpdater = this.ColorUtilsCompanion;
        if ((adPlaybackStateUpdater == null || !adPlaybackStateUpdater.IsEnabledMessageCompanion()) && !this.FlutterError.isEmpty()) {
            ColorUtilsCompanion(new ServerSideAdInsertionTimeline(timeline, this.FlutterError));
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtils() {
        IsEnabledMessage();
        synchronized (this) {
            this.WakelockPlusApiCompanion = null;
        }
        this.ToggleMessage.ColorUtils(this);
        this.ToggleMessage.IsEnabledMessageCompanion((MediaSourceEventListener) this);
        this.ToggleMessage.ColorUtilsCompanion(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    @Override // androidx.media3.exoplayer.source.MediaSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.media3.exoplayer.source.MediaPeriod ColorUtilsCompanion(androidx.media3.exoplayer.source.MediaSource.MediaPeriodId r12, androidx.media3.exoplayer.upstream.Allocator r13, long r14) {
        /*
            r11 = this;
            android.util.Pair r0 = new android.util.Pair
            long r1 = r12.ColorUtilsCompanion
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Object r2 = r12.IsEnabledMessage
            r0.<init>(r1, r2)
            androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod r1 = r11.ColorUtils
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L36
            java.lang.Object r1 = androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.SharedMediaPeriod.IsEnabledMessage(r1)
            java.lang.Object r4 = r12.IsEnabledMessage
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L28
            androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod r1 = r11.ColorUtils
            com.google.common.collect.ListMultimap<android.util.Pair<java.lang.Long, java.lang.Object>, androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod> r4 = r11.IsEnabledMessageCompanion
            r4.put(r0, r1)
            r4 = 1
            goto L33
        L28:
            androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod r1 = r11.ColorUtils
            androidx.media3.exoplayer.source.MediaSource r4 = r11.ToggleMessage
            androidx.media3.exoplayer.source.MediaPeriod r1 = r1.IsEnabledMessage
            r4.IsEnabledMessageCompanion(r1)
            r1 = r2
            r4 = r3
        L33:
            r11.ColorUtils = r2
            goto L38
        L36:
            r1 = r2
            r4 = r3
        L38:
            if (r1 != 0) goto L99
            com.google.common.collect.ListMultimap<android.util.Pair<java.lang.Long, java.lang.Object>, androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod> r1 = r11.IsEnabledMessageCompanion
            java.util.List r1 = r1.get(r0)
            java.lang.Object r1 = com.google.common.collect.Iterables.getLast(r1, r2)
            androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod r1 = (androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.SharedMediaPeriod) r1
            if (r1 == 0) goto L69
            java.util.List<androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl> r2 = r1.WakelockPlusApiCompanion
            java.lang.Object r2 = com.google.common.collect.Iterables.getLast(r2)
            androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl r2 = (androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.MediaPeriodImpl) r2
            androidx.media3.common.AdPlaybackState r5 = r1.ColorUtils
            long r5 = IsEnabledMessageCompanion(r2, r5)
            androidx.media3.exoplayer.source.MediaSource$MediaPeriodId r2 = r2.WakelockPlusApiCompanion
            androidx.media3.common.AdPlaybackState r7 = r1.ColorUtils
            long r5 = androidx.media3.exoplayer.source.ads.ServerSideAdInsertionUtil.ColorUtils(r5, r2, r7)
            androidx.media3.common.AdPlaybackState r2 = r1.ColorUtils
            long r7 = androidx.media3.exoplayer.source.ads.ServerSideAdInsertionUtil.ColorUtils(r14, r12, r2)
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 != 0) goto L69
            goto L99
        L69:
            com.google.common.collect.ImmutableMap<java.lang.Object, androidx.media3.common.AdPlaybackState> r1 = r11.FlutterError
            java.lang.Object r2 = r12.IsEnabledMessage
            java.lang.Object r1 = r1.get(r2)
            androidx.media3.common.AdPlaybackState r1 = (androidx.media3.common.AdPlaybackState) r1
            java.lang.Object r1 = androidx.media3.common.util.Assertions.FlutterError(r1)
            androidx.media3.common.AdPlaybackState r1 = (androidx.media3.common.AdPlaybackState) r1
            long r5 = androidx.media3.exoplayer.source.ads.ServerSideAdInsertionUtil.ColorUtils(r14, r12, r1)
            androidx.media3.exoplayer.source.MediaSource r2 = r11.ToggleMessage
            androidx.media3.exoplayer.source.MediaSource$MediaPeriodId r7 = new androidx.media3.exoplayer.source.MediaSource$MediaPeriodId
            java.lang.Object r8 = r12.IsEnabledMessage
            long r9 = r12.ColorUtilsCompanion
            r7.<init>(r8, r9)
            androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod r8 = new androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod
            androidx.media3.exoplayer.source.MediaPeriod r13 = r2.ColorUtilsCompanion(r7, r13, r5)
            java.lang.Object r2 = r12.IsEnabledMessage
            r8.<init>(r13, r2, r1)
            com.google.common.collect.ListMultimap<android.util.Pair<java.lang.Long, java.lang.Object>, androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod> r13 = r11.IsEnabledMessageCompanion
            r13.put(r0, r8)
            r1 = r8
        L99:
            androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl r13 = new androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl
            androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher r0 = r11.WakelockPlusApi
            androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher r2 = new androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher
            java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r0 = r0.ColorUtils
            r2.<init>(r0, r3, r12)
            androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher r0 = r11.Messages_gKt
            androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher r5 = new androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher
            java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher$ListenerAndHandler> r0 = r0.ColorUtilsCompanion
            r5.<init>(r0, r3, r12)
            r13.<init>(r1, r12, r2, r5)
            java.util.List<androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl> r12 = r1.WakelockPlusApiCompanion
            r12.add(r13)
            if (r4 == 0) goto Lbf
            androidx.media3.exoplayer.trackselection.ExoTrackSelection[] r12 = r1.ToggleMessageCompanion
            int r12 = r12.length
            if (r12 <= 0) goto Lbf
            r13.IsEnabledMessage(r14)
        Lbf:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.ColorUtilsCompanion(androidx.media3.exoplayer.source.MediaSource$MediaPeriodId, androidx.media3.exoplayer.upstream.Allocator, long):androidx.media3.exoplayer.source.MediaPeriod");
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        MediaPeriodImpl mediaPeriodImpl = (MediaPeriodImpl) mediaPeriod;
        SharedMediaPeriod sharedMediaPeriod = mediaPeriodImpl.Messages_gKt;
        if (mediaPeriodImpl.equals(sharedMediaPeriod.ToggleMessage)) {
            sharedMediaPeriod.ToggleMessage = null;
            sharedMediaPeriod.IsEnabledMessageCompanion.clear();
        }
        sharedMediaPeriod.WakelockPlusApiCompanion.remove(mediaPeriodImpl);
        if (mediaPeriodImpl.Messages_gKt.WakelockPlusApiCompanion.isEmpty()) {
            this.IsEnabledMessageCompanion.remove(new Pair(Long.valueOf(mediaPeriodImpl.WakelockPlusApiCompanion.ColorUtilsCompanion), mediaPeriodImpl.WakelockPlusApiCompanion.IsEnabledMessage), mediaPeriodImpl.Messages_gKt);
            if (this.IsEnabledMessageCompanion.isEmpty()) {
                this.ColorUtils = mediaPeriodImpl.Messages_gKt;
            } else {
                this.ToggleMessage.IsEnabledMessageCompanion(mediaPeriodImpl.Messages_gKt.IsEnabledMessage);
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId, int i2) {
        MediaPeriodImpl mediaPeriodImplColorUtils = ColorUtils(mediaPeriodId, (MediaLoadData) null, true);
        if (mediaPeriodImplColorUtils == null) {
            this.IsEnabledMessage.ColorUtils(i2);
        } else {
            mediaPeriodImplColorUtils.ColorUtils.ColorUtils(i2);
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplColorUtils = ColorUtils(mediaPeriodId, (MediaLoadData) null, false);
        if (mediaPeriodImplColorUtils == null) {
            this.IsEnabledMessage.ColorUtilsCompanion();
        } else {
            mediaPeriodImplColorUtils.ColorUtils.ColorUtilsCompanion();
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final void ColorUtilsCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
        MediaPeriodImpl mediaPeriodImplColorUtils = ColorUtils(mediaPeriodId, (MediaLoadData) null, false);
        if (mediaPeriodImplColorUtils == null) {
            this.IsEnabledMessage.ColorUtilsCompanion(exc);
        } else {
            mediaPeriodImplColorUtils.ColorUtils.ColorUtilsCompanion(exc);
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplColorUtils = ColorUtils(mediaPeriodId, (MediaLoadData) null, false);
        if (mediaPeriodImplColorUtils == null) {
            this.IsEnabledMessage.IsEnabledMessage();
        } else {
            mediaPeriodImplColorUtils.ColorUtils.IsEnabledMessage();
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final void ColorUtilsCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplColorUtils = ColorUtils(mediaPeriodId, (MediaLoadData) null, false);
        if (mediaPeriodImplColorUtils == null) {
            this.IsEnabledMessage.ColorUtils();
        } else {
            mediaPeriodImplColorUtils.ColorUtils.ColorUtils();
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final void IsEnabledMessageCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplColorUtils = ColorUtils(mediaPeriodId, (MediaLoadData) null, false);
        if (mediaPeriodImplColorUtils == null) {
            this.IsEnabledMessage.IsEnabledMessageCompanion();
        } else {
            mediaPeriodImplColorUtils.ColorUtils.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public final void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplColorUtils = ColorUtils(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplColorUtils == null) {
            this.ToggleMessageCompanion.IsEnabledMessage(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodImplColorUtils.Messages_gKt.IsEnabledMessageCompanion.put(Long.valueOf(loadEventInfo.ColorUtilsCompanion), Pair.create(loadEventInfo, mediaLoadData));
            mediaPeriodImplColorUtils.ToggleMessageCompanion.IsEnabledMessage(loadEventInfo, IsEnabledMessage(mediaPeriodImplColorUtils, mediaLoadData, (AdPlaybackState) Assertions.FlutterError(this.FlutterError.get(mediaPeriodImplColorUtils.WakelockPlusApiCompanion.IsEnabledMessage))));
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public final void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplColorUtils = ColorUtils(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplColorUtils == null) {
            this.ToggleMessageCompanion.ColorUtils(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodImplColorUtils.Messages_gKt.IsEnabledMessageCompanion.remove(Long.valueOf(loadEventInfo.ColorUtilsCompanion));
            mediaPeriodImplColorUtils.ToggleMessageCompanion.ColorUtils(loadEventInfo, IsEnabledMessage(mediaPeriodImplColorUtils, mediaLoadData, (AdPlaybackState) Assertions.FlutterError(this.FlutterError.get(mediaPeriodImplColorUtils.WakelockPlusApiCompanion.IsEnabledMessage))));
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public final void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplColorUtils = ColorUtils(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplColorUtils == null) {
            this.ToggleMessageCompanion.ColorUtilsCompanion(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodImplColorUtils.Messages_gKt.IsEnabledMessageCompanion.remove(Long.valueOf(loadEventInfo.ColorUtilsCompanion));
            mediaPeriodImplColorUtils.ToggleMessageCompanion.ColorUtilsCompanion(loadEventInfo, IsEnabledMessage(mediaPeriodImplColorUtils, mediaLoadData, (AdPlaybackState) Assertions.FlutterError(this.FlutterError.get(mediaPeriodImplColorUtils.WakelockPlusApiCompanion.IsEnabledMessage))));
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public final void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        MediaPeriodImpl mediaPeriodImplColorUtils = ColorUtils(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplColorUtils == null) {
            this.ToggleMessageCompanion.ColorUtilsCompanion(loadEventInfo, mediaLoadData, iOException, z);
            return;
        }
        if (z) {
            mediaPeriodImplColorUtils.Messages_gKt.IsEnabledMessageCompanion.remove(Long.valueOf(loadEventInfo.ColorUtilsCompanion));
        }
        mediaPeriodImplColorUtils.ToggleMessageCompanion.ColorUtilsCompanion(loadEventInfo, IsEnabledMessage(mediaPeriodImplColorUtils, mediaLoadData, (AdPlaybackState) Assertions.FlutterError(this.FlutterError.get(mediaPeriodImplColorUtils.WakelockPlusApiCompanion.IsEnabledMessage))), iOException, z);
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public final void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplColorUtils = ColorUtils(mediaPeriodId, mediaLoadData, false);
        if (mediaPeriodImplColorUtils == null) {
            this.ToggleMessageCompanion.FlutterError(mediaLoadData);
        } else {
            mediaPeriodImplColorUtils.ToggleMessageCompanion.FlutterError(IsEnabledMessage(mediaPeriodImplColorUtils, mediaLoadData, (AdPlaybackState) Assertions.FlutterError(this.FlutterError.get(mediaPeriodImplColorUtils.WakelockPlusApiCompanion.IsEnabledMessage))));
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public final void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        int i2;
        MediaPeriodImpl mediaPeriodImplColorUtils = ColorUtils(mediaPeriodId, mediaLoadData, false);
        if (mediaPeriodImplColorUtils == null) {
            this.ToggleMessageCompanion.ColorUtils(mediaLoadData);
            return;
        }
        SharedMediaPeriod sharedMediaPeriod = mediaPeriodImplColorUtils.Messages_gKt;
        if (mediaLoadData.ColorUtilsCompanion != null) {
            i2 = 0;
            loop0: while (true) {
                ExoTrackSelection[] exoTrackSelectionArr = sharedMediaPeriod.ToggleMessageCompanion;
                if (i2 >= exoTrackSelectionArr.length) {
                    break;
                }
                ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i2];
                if (exoTrackSelection != null) {
                    TrackGroup trackGroupToggleMessageCompanion = exoTrackSelection.ToggleMessageCompanion();
                    boolean z = mediaLoadData.WakelockPlusApi == 0 && trackGroupToggleMessageCompanion.equals(sharedMediaPeriod.IsEnabledMessage.FlutterError().ColorUtils.get(0));
                    for (int i3 = 0; i3 < trackGroupToggleMessageCompanion.IsEnabledMessage; i3++) {
                        Format format = trackGroupToggleMessageCompanion.IsEnabledMessageCompanion[i3];
                        if (format.equals(mediaLoadData.ColorUtilsCompanion) || (z && format.ITrustedWebActivityServiceStub != null && format.ITrustedWebActivityServiceStub.equals(mediaLoadData.ColorUtilsCompanion.ITrustedWebActivityServiceStub))) {
                            break loop0;
                        }
                    }
                }
                i2++;
            }
        } else {
            i2 = -1;
        }
        if (i2 != -1) {
            sharedMediaPeriod.Messages_gKt[i2] = mediaLoadData;
            mediaPeriodImplColorUtils.FlutterError[i2] = true;
        }
        mediaPeriodImplColorUtils.ToggleMessageCompanion.ColorUtils(IsEnabledMessage(mediaPeriodImplColorUtils, mediaLoadData, (AdPlaybackState) Assertions.FlutterError(this.FlutterError.get(mediaPeriodImplColorUtils.WakelockPlusApiCompanion.IsEnabledMessage))));
    }

    private void IsEnabledMessage() {
        SharedMediaPeriod sharedMediaPeriod = this.ColorUtils;
        if (sharedMediaPeriod != null) {
            this.ToggleMessage.IsEnabledMessageCompanion(sharedMediaPeriod.IsEnabledMessage);
            this.ColorUtils = null;
        }
    }

    private MediaPeriodImpl ColorUtils(MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData, boolean z) {
        MediaPeriodImpl mediaPeriodImpl;
        if (mediaPeriodId == null) {
            return null;
        }
        List<SharedMediaPeriod> list = this.IsEnabledMessageCompanion.get(new Pair<>(Long.valueOf(mediaPeriodId.ColorUtilsCompanion), mediaPeriodId.IsEnabledMessage));
        if (list.isEmpty()) {
            return null;
        }
        if (z) {
            SharedMediaPeriod sharedMediaPeriod = (SharedMediaPeriod) Iterables.getLast(list);
            return sharedMediaPeriod.ToggleMessage != null ? sharedMediaPeriod.ToggleMessage : (MediaPeriodImpl) Iterables.getLast(sharedMediaPeriod.WakelockPlusApiCompanion);
        }
        for (int i = 0; i < list.size(); i++) {
            SharedMediaPeriod sharedMediaPeriod2 = list.get(i);
            if (mediaLoadData == null || mediaLoadData.ColorUtils == C.TIME_UNSET) {
                mediaPeriodImpl = null;
            } else {
                for (int i2 = 0; i2 < sharedMediaPeriod2.WakelockPlusApiCompanion.size(); i2++) {
                    mediaPeriodImpl = sharedMediaPeriod2.WakelockPlusApiCompanion.get(i2);
                    if (mediaPeriodImpl.ColorUtilsCompanion) {
                        long jColorUtilsCompanion = ServerSideAdInsertionUtil.ColorUtilsCompanion(Util.ColorUtilsCompanion(mediaLoadData.ColorUtils), mediaPeriodImpl.WakelockPlusApiCompanion, sharedMediaPeriod2.ColorUtils);
                        long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(mediaPeriodImpl, sharedMediaPeriod2.ColorUtils);
                        if (jColorUtilsCompanion >= 0 && jColorUtilsCompanion < jIsEnabledMessageCompanion) {
                            break;
                        }
                    }
                }
                mediaPeriodImpl = null;
            }
            if (mediaPeriodImpl != null) {
                return mediaPeriodImpl;
            }
        }
        return (MediaPeriodImpl) list.get(0).WakelockPlusApiCompanion.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MediaLoadData IsEnabledMessage(MediaPeriodImpl mediaPeriodImpl, MediaLoadData mediaLoadData, AdPlaybackState adPlaybackState) {
        return new MediaLoadData(mediaLoadData.IsEnabledMessageCompanion, mediaLoadData.WakelockPlusApi, mediaLoadData.ColorUtilsCompanion, mediaLoadData.ToggleMessageCompanion, mediaLoadData.FlutterError, ColorUtilsCompanion(mediaLoadData.ColorUtils, mediaPeriodImpl, adPlaybackState), ColorUtilsCompanion(mediaLoadData.IsEnabledMessage, mediaPeriodImpl, adPlaybackState));
    }

    private static long ColorUtilsCompanion(long j, MediaPeriodImpl mediaPeriodImpl, AdPlaybackState adPlaybackState) {
        long jColorUtils;
        if (j == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        long jColorUtilsCompanion = Util.ColorUtilsCompanion(j);
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodImpl.WakelockPlusApiCompanion;
        if (mediaPeriodId.IsEnabledMessageCompanion != -1) {
            jColorUtils = ServerSideAdInsertionUtil.ColorUtilsCompanion(jColorUtilsCompanion, mediaPeriodId.IsEnabledMessageCompanion, mediaPeriodId.FlutterError, adPlaybackState);
        } else {
            jColorUtils = ServerSideAdInsertionUtil.ColorUtils(jColorUtilsCompanion, -1, adPlaybackState);
        }
        return Util.ColorUtils(jColorUtils);
    }

    static final class SharedMediaPeriod implements MediaPeriod.Callback {
        AdPlaybackState ColorUtils;
        boolean ColorUtilsCompanion;
        boolean FlutterError;
        final MediaPeriod IsEnabledMessage;
        MediaPeriodImpl ToggleMessage;
        private final Object WakelockPlusApiCompanioncodec2;
        final List<MediaPeriodImpl> WakelockPlusApiCompanion = new ArrayList();
        final Map<Long, Pair<LoadEventInfo, MediaLoadData>> IsEnabledMessageCompanion = new HashMap();
        public ExoTrackSelection[] ToggleMessageCompanion = new ExoTrackSelection[0];
        public SampleStream[] WakelockPlusApi = new SampleStream[0];
        public MediaLoadData[] Messages_gKt = new MediaLoadData[0];

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        public final /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
            MediaPeriodImpl mediaPeriodImpl = this.ToggleMessage;
            if (mediaPeriodImpl != null) {
                ((MediaPeriod.Callback) Assertions.FlutterError(mediaPeriodImpl.IsEnabledMessage)).ColorUtilsCompanion(this.ToggleMessage);
            }
        }

        public SharedMediaPeriod(MediaPeriod mediaPeriod, Object obj, AdPlaybackState adPlaybackState) {
            this.IsEnabledMessage = mediaPeriod;
            this.WakelockPlusApiCompanioncodec2 = obj;
            this.ColorUtils = adPlaybackState;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
        public final void ColorUtilsCompanion(MediaPeriod mediaPeriod) {
            this.FlutterError = true;
            for (int i = 0; i < this.WakelockPlusApiCompanion.size(); i++) {
                MediaPeriodImpl mediaPeriodImpl = this.WakelockPlusApiCompanion.get(i);
                MediaPeriod.Callback callback = mediaPeriodImpl.IsEnabledMessage;
                if (callback != null) {
                    callback.ColorUtilsCompanion((MediaPeriod) mediaPeriodImpl);
                }
                mediaPeriodImpl.ColorUtilsCompanion = true;
            }
        }

        final long FlutterError(MediaPeriodImpl mediaPeriodImpl, long j) {
            if (j < mediaPeriodImpl.IsEnabledMessageCompanion) {
                return ServerSideAdInsertionUtil.ColorUtils(mediaPeriodImpl.IsEnabledMessageCompanion, mediaPeriodImpl.WakelockPlusApiCompanion, this.ColorUtils) - (mediaPeriodImpl.IsEnabledMessageCompanion - j);
            }
            return ServerSideAdInsertionUtil.ColorUtils(j, mediaPeriodImpl.WakelockPlusApiCompanion, this.ColorUtils);
        }

        final long ColorUtilsCompanion(MediaPeriodImpl mediaPeriodImpl, long j) {
            if (j == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            long jColorUtilsCompanion = ServerSideAdInsertionUtil.ColorUtilsCompanion(j, mediaPeriodImpl.WakelockPlusApiCompanion, this.ColorUtils);
            if (jColorUtilsCompanion >= ServerSideAdInsertionMediaSource.IsEnabledMessageCompanion(mediaPeriodImpl, this.ColorUtils)) {
                return Long.MIN_VALUE;
            }
            return jColorUtilsCompanion;
        }

        final void IsEnabledMessage(MediaPeriodImpl mediaPeriodImpl, int i) {
            if (mediaPeriodImpl.FlutterError[i] || this.Messages_gKt[i] == null) {
                return;
            }
            mediaPeriodImpl.FlutterError[i] = true;
            mediaPeriodImpl.ToggleMessageCompanion.ColorUtils(ServerSideAdInsertionMediaSource.IsEnabledMessage(mediaPeriodImpl, this.Messages_gKt[i], this.ColorUtils));
        }
    }

    static final class ServerSideAdInsertionTimeline extends ForwardingTimeline {
        private final ImmutableMap<Object, AdPlaybackState> IsEnabledMessageCompanion;

        public ServerSideAdInsertionTimeline(Timeline timeline, ImmutableMap<Object, AdPlaybackState> immutableMap) {
            super(timeline);
            Assertions.FlutterError(timeline.IsEnabledMessage() == 1);
            Timeline.Period period = new Timeline.Period();
            for (int i = 0; i < timeline.FlutterError(); i++) {
                timeline.IsEnabledMessage(i, period, true);
                Assertions.FlutterError(immutableMap.containsKey(Assertions.FlutterError(period.WakelockPlusApi)));
            }
            this.IsEnabledMessageCompanion = immutableMap;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final Timeline.Window IsEnabledMessageCompanion(int i, Timeline.Window window, long j) {
            super.IsEnabledMessageCompanion(i, window, j);
            Timeline.Period period = new Timeline.Period();
            AdPlaybackState adPlaybackState = (AdPlaybackState) Assertions.FlutterError(this.IsEnabledMessageCompanion.get(Assertions.FlutterError(IsEnabledMessage(window.FlutterError, period, true).WakelockPlusApi)));
            long jColorUtils = ServerSideAdInsertionUtil.ColorUtils(window.WakelockPlusApiCompanionExternalSyntheticLambda0, -1, adPlaybackState);
            if (window.ColorUtils != C.TIME_UNSET) {
                Timeline.Period periodIsEnabledMessage = super.IsEnabledMessage(window.ToggleMessageCompanion, period, true);
                long j2 = periodIsEnabledMessage.IsEnabledMessage;
                AdPlaybackState adPlaybackState2 = (AdPlaybackState) Assertions.FlutterError(this.IsEnabledMessageCompanion.get(periodIsEnabledMessage.WakelockPlusApi));
                Timeline.Period periodIsEnabledMessage2 = IsEnabledMessage(window.ToggleMessageCompanion, period, false);
                window.ColorUtils = periodIsEnabledMessage2.IsEnabledMessage + ServerSideAdInsertionUtil.ColorUtils(window.ColorUtils - j2, -1, adPlaybackState2);
            } else if (adPlaybackState.ToggleMessageCompanion != C.TIME_UNSET) {
                window.ColorUtils = adPlaybackState.ToggleMessageCompanion - jColorUtils;
            }
            window.WakelockPlusApiCompanionExternalSyntheticLambda0 = jColorUtils;
            return window;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final Timeline.Period IsEnabledMessage(int i, Timeline.Period period, boolean z) {
            long jColorUtils;
            super.IsEnabledMessage(i, period, true);
            AdPlaybackState adPlaybackState = (AdPlaybackState) Assertions.FlutterError(this.IsEnabledMessageCompanion.get(period.WakelockPlusApi));
            long j = period.FlutterError;
            if (j == C.TIME_UNSET) {
                jColorUtils = adPlaybackState.ToggleMessageCompanion;
            } else {
                jColorUtils = ServerSideAdInsertionUtil.ColorUtils(j, -1, adPlaybackState);
            }
            long j2 = jColorUtils;
            Timeline.Period period2 = new Timeline.Period();
            long jColorUtils2 = 0;
            for (int i2 = 0; i2 < i + 1; i2++) {
                this.ColorUtils.IsEnabledMessage(i2, period2, true);
                AdPlaybackState adPlaybackState2 = (AdPlaybackState) Assertions.FlutterError(this.IsEnabledMessageCompanion.get(period2.WakelockPlusApi));
                if (i2 == 0) {
                    jColorUtils2 = -ServerSideAdInsertionUtil.ColorUtils(-period2.IsEnabledMessage, -1, adPlaybackState2);
                }
                if (i2 != i) {
                    jColorUtils2 += ServerSideAdInsertionUtil.ColorUtils(period2.FlutterError, -1, adPlaybackState2);
                }
            }
            period.IsEnabledMessageCompanion(period.ColorUtils, period.WakelockPlusApi, period.Messages_gKt, j2, jColorUtils2, adPlaybackState, period.ColorUtilsCompanion);
            return period;
        }
    }

    static final class MediaPeriodImpl implements MediaPeriod {
        public final DrmSessionEventListener.EventDispatcher ColorUtils;
        public boolean ColorUtilsCompanion;
        public boolean[] FlutterError = new boolean[0];
        public MediaPeriod.Callback IsEnabledMessage;
        public long IsEnabledMessageCompanion;
        public final SharedMediaPeriod Messages_gKt;
        public final MediaSourceEventListener.EventDispatcher ToggleMessageCompanion;
        public final MediaSource.MediaPeriodId WakelockPlusApiCompanion;

        public MediaPeriodImpl(SharedMediaPeriod sharedMediaPeriod, MediaSource.MediaPeriodId mediaPeriodId, MediaSourceEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener.EventDispatcher eventDispatcher2) {
            this.Messages_gKt = sharedMediaPeriod;
            this.WakelockPlusApiCompanion = mediaPeriodId;
            this.ToggleMessageCompanion = eventDispatcher;
            this.ColorUtils = eventDispatcher2;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final void IsEnabledMessageCompanion() throws IOException {
            this.Messages_gKt.IsEnabledMessage.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final TrackGroupArray FlutterError() {
            return this.Messages_gKt.IsEnabledMessage.FlutterError();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final long IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
            SampleStream emptySampleStream;
            SampleStream[] sampleStreamArr2;
            if (this.FlutterError.length == 0) {
                this.FlutterError = new boolean[sampleStreamArr.length];
            }
            SharedMediaPeriod sharedMediaPeriod = this.Messages_gKt;
            this.IsEnabledMessageCompanion = j;
            if (equals(sharedMediaPeriod.WakelockPlusApiCompanion.get(0))) {
                sharedMediaPeriod.ToggleMessageCompanion = (ExoTrackSelection[]) Arrays.copyOf(exoTrackSelectionArr, exoTrackSelectionArr.length);
                long jColorUtils = ServerSideAdInsertionUtil.ColorUtils(j, this.WakelockPlusApiCompanion, sharedMediaPeriod.ColorUtils);
                SampleStream[] sampleStreamArr3 = sharedMediaPeriod.WakelockPlusApi;
                if (sampleStreamArr3.length == 0) {
                    sampleStreamArr2 = new SampleStream[exoTrackSelectionArr.length];
                } else {
                    sampleStreamArr2 = (SampleStream[]) Arrays.copyOf(sampleStreamArr3, sampleStreamArr3.length);
                }
                SampleStream[] sampleStreamArr4 = sampleStreamArr2;
                long jIsEnabledMessageCompanion = sharedMediaPeriod.IsEnabledMessage.IsEnabledMessageCompanion(exoTrackSelectionArr, zArr, sampleStreamArr4, zArr2, jColorUtils);
                sharedMediaPeriod.WakelockPlusApi = (SampleStream[]) Arrays.copyOf(sampleStreamArr4, sampleStreamArr4.length);
                sharedMediaPeriod.Messages_gKt = (MediaLoadData[]) Arrays.copyOf(sharedMediaPeriod.Messages_gKt, sampleStreamArr4.length);
                for (int i = 0; i < sampleStreamArr4.length; i++) {
                    if (sampleStreamArr4[i] == null) {
                        sampleStreamArr[i] = null;
                        sharedMediaPeriod.Messages_gKt[i] = null;
                    } else if (sampleStreamArr[i] == null || zArr2[i]) {
                        sampleStreamArr[i] = new SampleStreamImpl(this, i);
                        sharedMediaPeriod.Messages_gKt[i] = null;
                    }
                }
                return ServerSideAdInsertionUtil.ColorUtilsCompanion(jIsEnabledMessageCompanion, this.WakelockPlusApiCompanion, sharedMediaPeriod.ColorUtils);
            }
            for (int i2 = 0; i2 < exoTrackSelectionArr.length; i2++) {
                ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i2];
                boolean z = true;
                if (exoTrackSelection != null) {
                    if (zArr[i2] && sampleStreamArr[i2] != null) {
                        z = false;
                    }
                    zArr2[i2] = z;
                    if (z) {
                        if (Util.IsEnabledMessageCompanion(sharedMediaPeriod.ToggleMessageCompanion[i2], exoTrackSelection)) {
                            emptySampleStream = new SampleStreamImpl(this, i2);
                        } else {
                            emptySampleStream = new EmptySampleStream();
                        }
                        sampleStreamArr[i2] = emptySampleStream;
                    }
                } else {
                    sampleStreamArr[i2] = null;
                    zArr2[i2] = true;
                }
            }
            return j;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final long ToggleMessageCompanion() {
            SharedMediaPeriod sharedMediaPeriod = this.Messages_gKt;
            if (!equals(sharedMediaPeriod.WakelockPlusApiCompanion.get(0))) {
                return C.TIME_UNSET;
            }
            long jToggleMessageCompanion = sharedMediaPeriod.IsEnabledMessage.ToggleMessageCompanion();
            return jToggleMessageCompanion != C.TIME_UNSET ? ServerSideAdInsertionUtil.ColorUtilsCompanion(jToggleMessageCompanion, this.WakelockPlusApiCompanion, sharedMediaPeriod.ColorUtils) : C.TIME_UNSET;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final long ColorUtils() {
            SharedMediaPeriod sharedMediaPeriod = this.Messages_gKt;
            return sharedMediaPeriod.ColorUtilsCompanion(this, sharedMediaPeriod.IsEnabledMessage.ColorUtils());
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final long IsEnabledMessage() {
            SharedMediaPeriod sharedMediaPeriod = this.Messages_gKt;
            return sharedMediaPeriod.ColorUtilsCompanion(this, sharedMediaPeriod.IsEnabledMessage.IsEnabledMessage());
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final boolean FlutterError(LoadingInfo loadingInfo) {
            SharedMediaPeriod sharedMediaPeriod = this.Messages_gKt;
            MediaPeriodImpl mediaPeriodImpl = sharedMediaPeriod.ToggleMessage;
            if (mediaPeriodImpl != null && !equals(mediaPeriodImpl)) {
                for (Pair<LoadEventInfo, MediaLoadData> pair : sharedMediaPeriod.IsEnabledMessageCompanion.values()) {
                    mediaPeriodImpl.ToggleMessageCompanion.ColorUtils((LoadEventInfo) pair.first, ServerSideAdInsertionMediaSource.IsEnabledMessage(mediaPeriodImpl, (MediaLoadData) pair.second, sharedMediaPeriod.ColorUtils));
                    this.ToggleMessageCompanion.IsEnabledMessage((LoadEventInfo) pair.first, ServerSideAdInsertionMediaSource.IsEnabledMessage(this, (MediaLoadData) pair.second, sharedMediaPeriod.ColorUtils));
                }
            }
            sharedMediaPeriod.ToggleMessage = this;
            long jFlutterError = sharedMediaPeriod.FlutterError(this, loadingInfo.ColorUtilsCompanion);
            MediaPeriod mediaPeriod = sharedMediaPeriod.IsEnabledMessage;
            LoadingInfo.Builder builder = new LoadingInfo.Builder(loadingInfo, (byte) 0);
            builder.ColorUtils = jFlutterError;
            return mediaPeriod.FlutterError(new LoadingInfo(builder, (byte) 0));
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final boolean A_() {
            SharedMediaPeriod sharedMediaPeriod = this.Messages_gKt;
            return equals(sharedMediaPeriod.ToggleMessage) && sharedMediaPeriod.IsEnabledMessage.A_();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final void IsEnabledMessageCompanion(long j) {
            SharedMediaPeriod sharedMediaPeriod = this.Messages_gKt;
            sharedMediaPeriod.IsEnabledMessage.IsEnabledMessageCompanion(sharedMediaPeriod.FlutterError(this, j));
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final void ColorUtilsCompanion(long j, boolean z) {
            SharedMediaPeriod sharedMediaPeriod = this.Messages_gKt;
            sharedMediaPeriod.IsEnabledMessage.ColorUtilsCompanion(ServerSideAdInsertionUtil.ColorUtils(j, this.WakelockPlusApiCompanion, sharedMediaPeriod.ColorUtils), z);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final long FlutterError(long j, SeekParameters seekParameters) {
            SharedMediaPeriod sharedMediaPeriod = this.Messages_gKt;
            return ServerSideAdInsertionUtil.ColorUtilsCompanion(sharedMediaPeriod.IsEnabledMessage.FlutterError(ServerSideAdInsertionUtil.ColorUtils(j, this.WakelockPlusApiCompanion, sharedMediaPeriod.ColorUtils), seekParameters), this.WakelockPlusApiCompanion, sharedMediaPeriod.ColorUtils);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
            this.IsEnabledMessage = callback;
            SharedMediaPeriod sharedMediaPeriod = this.Messages_gKt;
            this.IsEnabledMessageCompanion = j;
            if (!sharedMediaPeriod.ColorUtilsCompanion) {
                sharedMediaPeriod.ColorUtilsCompanion = true;
                sharedMediaPeriod.IsEnabledMessage.IsEnabledMessage(sharedMediaPeriod, ServerSideAdInsertionUtil.ColorUtils(j, this.WakelockPlusApiCompanion, sharedMediaPeriod.ColorUtils));
            } else if (sharedMediaPeriod.FlutterError) {
                MediaPeriod.Callback callback2 = this.IsEnabledMessage;
                if (callback2 != null) {
                    callback2.ColorUtilsCompanion((MediaPeriod) this);
                }
                this.ColorUtilsCompanion = true;
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final long IsEnabledMessage(long j) {
            SharedMediaPeriod sharedMediaPeriod = this.Messages_gKt;
            return ServerSideAdInsertionUtil.ColorUtilsCompanion(sharedMediaPeriod.IsEnabledMessage.IsEnabledMessage(ServerSideAdInsertionUtil.ColorUtils(j, this.WakelockPlusApiCompanion, sharedMediaPeriod.ColorUtils)), this.WakelockPlusApiCompanion, sharedMediaPeriod.ColorUtils);
        }
    }

    static final class SampleStreamImpl implements SampleStream {
        private final int ColorUtils;
        private final MediaPeriodImpl IsEnabledMessageCompanion;

        public SampleStreamImpl(MediaPeriodImpl mediaPeriodImpl, int i) {
            this.IsEnabledMessageCompanion = mediaPeriodImpl;
            this.ColorUtils = i;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final boolean C_() {
            SharedMediaPeriod sharedMediaPeriod = this.IsEnabledMessageCompanion.Messages_gKt;
            return ((SampleStream) Util.ColorUtilsCompanion(sharedMediaPeriod.WakelockPlusApi[this.ColorUtils])).C_();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final void D_() throws IOException {
            SharedMediaPeriod sharedMediaPeriod = this.IsEnabledMessageCompanion.Messages_gKt;
            ((SampleStream) Util.ColorUtilsCompanion(sharedMediaPeriod.WakelockPlusApi[this.ColorUtils])).D_();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int ColorUtilsCompanion(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            SharedMediaPeriod sharedMediaPeriod = this.IsEnabledMessageCompanion.Messages_gKt;
            MediaPeriodImpl mediaPeriodImpl = this.IsEnabledMessageCompanion;
            int i2 = this.ColorUtils;
            long jColorUtilsCompanion = sharedMediaPeriod.ColorUtilsCompanion(mediaPeriodImpl, sharedMediaPeriod.IsEnabledMessage.ColorUtils());
            int iColorUtilsCompanion = ((SampleStream) Util.ColorUtilsCompanion(sharedMediaPeriod.WakelockPlusApi[i2])).ColorUtilsCompanion(formatHolder, decoderInputBuffer, i | 5);
            long jColorUtilsCompanion2 = sharedMediaPeriod.ColorUtilsCompanion(mediaPeriodImpl, decoderInputBuffer.ToggleMessage);
            if ((iColorUtilsCompanion == -4 && jColorUtilsCompanion2 == Long.MIN_VALUE) || (iColorUtilsCompanion == -3 && jColorUtilsCompanion == Long.MIN_VALUE && !decoderInputBuffer.ToggleMessageCompanion)) {
                sharedMediaPeriod.IsEnabledMessage(mediaPeriodImpl, i2);
                decoderInputBuffer.FlutterError();
                decoderInputBuffer.IsEnabledMessage |= 4;
                return -4;
            }
            if (iColorUtilsCompanion == -4) {
                sharedMediaPeriod.IsEnabledMessage(mediaPeriodImpl, i2);
                ((SampleStream) Util.ColorUtilsCompanion(sharedMediaPeriod.WakelockPlusApi[i2])).ColorUtilsCompanion(formatHolder, decoderInputBuffer, i);
                decoderInputBuffer.ToggleMessage = jColorUtilsCompanion2;
            }
            return iColorUtilsCompanion;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int FlutterError(long j) {
            SharedMediaPeriod sharedMediaPeriod = this.IsEnabledMessageCompanion.Messages_gKt;
            MediaPeriodImpl mediaPeriodImpl = this.IsEnabledMessageCompanion;
            int i = this.ColorUtils;
            return ((SampleStream) Util.ColorUtilsCompanion(sharedMediaPeriod.WakelockPlusApi[i])).FlutterError(ServerSideAdInsertionUtil.ColorUtils(j, mediaPeriodImpl.WakelockPlusApiCompanion, sharedMediaPeriod.ColorUtils));
        }
    }

    static /* synthetic */ long IsEnabledMessageCompanion(MediaPeriodImpl mediaPeriodImpl, AdPlaybackState adPlaybackState) {
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodImpl.WakelockPlusApiCompanion;
        if (mediaPeriodId.IsEnabledMessageCompanion != -1) {
            int i = mediaPeriodId.IsEnabledMessageCompanion;
            int i2 = adPlaybackState.WakelockPlusApiCompanion;
            AdPlaybackState.AdGroup adGroup = i < i2 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i2];
            if (adGroup.FlutterError == -1) {
                return 0L;
            }
            return adGroup.ColorUtilsCompanion[mediaPeriodId.FlutterError];
        }
        if (mediaPeriodId.ColorUtils == -1) {
            return Long.MAX_VALUE;
        }
        int i3 = mediaPeriodId.ColorUtils;
        int i4 = adPlaybackState.WakelockPlusApiCompanion;
        AdPlaybackState.AdGroup adGroup2 = i3 < i4 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i3 - i4];
        if (adGroup2.Messages_gKt != Long.MIN_VALUE) {
            return adGroup2.Messages_gKt;
        }
        return Long.MAX_VALUE;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final /* synthetic */ void ColorUtilsCompanion() {
        DrmSessionEventListener.CC.FlutterError();
    }
}
