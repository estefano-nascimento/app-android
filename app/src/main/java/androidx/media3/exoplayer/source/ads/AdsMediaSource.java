package androidx.media3.exoplayer.source.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.AdViewProvider;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.source.CompositeMediaSource;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MaskingMediaPeriod;
import androidx.media3.exoplayer.source.MaskingMediaSource;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.ads.AdsLoader;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.exoplayer.upstream.Allocator;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class AdsMediaSource extends CompositeMediaSource<MediaSource.MediaPeriodId> {
    private static final MediaSource.MediaPeriodId ColorUtils = new MediaSource.MediaPeriodId(new Object());
    private final AdsLoader ArtificialStackFrames;
    private final MediaSource.Factory ColorUtilsCompanion;
    private AdPlaybackState FlutterError;
    final MediaItem.DrmConfiguration IsEnabledMessageCompanion;
    private final AdViewProvider ToggleMessage;
    private final DataSpec ToggleMessageCompanion;
    private final Object WakelockPlusApiCompanion;
    private Timeline WakelockPlusApiCompanionExternalSyntheticLambda0;
    private ComponentListener WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final MaskingMediaSource WakelockPlusApiCompanioncodec2;
    private final Handler WakelockPlusApiCodec = new Handler(Looper.getMainLooper());
    private final Timeline.Period _CREATION = new Timeline.Period();
    private AdMediaSourceHolder[][] IsEnabledMessage = new AdMediaSourceHolder[0][];

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    public final /* bridge */ /* synthetic */ MediaSource.MediaPeriodId ColorUtils(MediaSource.MediaPeriodId mediaPeriodId, MediaSource.MediaPeriodId mediaPeriodId2) {
        MediaSource.MediaPeriodId mediaPeriodId3 = mediaPeriodId;
        return mediaPeriodId3.IsEnabledMessageCompanion != -1 ? mediaPeriodId3 : mediaPeriodId2;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ColorUtils */
    public final /* synthetic */ void IsEnabledMessage(MediaSource.MediaPeriodId mediaPeriodId, MediaSource mediaSource, Timeline timeline) {
        MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodId;
        if (mediaPeriodId2.IsEnabledMessageCompanion != -1) {
            AdMediaSourceHolder adMediaSourceHolder = (AdMediaSourceHolder) Assertions.FlutterError(this.IsEnabledMessage[mediaPeriodId2.IsEnabledMessageCompanion][mediaPeriodId2.FlutterError]);
            Assertions.ColorUtilsCompanion(timeline.FlutterError() == 1);
            if (adMediaSourceHolder.Messages_gKt == null) {
                Object objColorUtils = timeline.ColorUtils(0);
                for (int i = 0; i < adMediaSourceHolder.ColorUtils.size(); i++) {
                    MaskingMediaPeriod maskingMediaPeriod = adMediaSourceHolder.ColorUtils.get(i);
                    maskingMediaPeriod.IsEnabledMessage(new MediaSource.MediaPeriodId(objColorUtils, maskingMediaPeriod.FlutterError.ColorUtilsCompanion));
                }
            }
            adMediaSourceHolder.Messages_gKt = timeline;
        } else {
            Assertions.ColorUtilsCompanion(timeline.FlutterError() == 1);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = timeline;
        }
        WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    static /* synthetic */ MediaSourceEventListener.EventDispatcher ColorUtilsCompanion(AdsMediaSource adsMediaSource, MediaSource.MediaPeriodId mediaPeriodId) {
        return new MediaSourceEventListener.EventDispatcher(adsMediaSource.WakelockPlusApi.ColorUtils, 0, mediaPeriodId);
    }

    static /* synthetic */ void FlutterError(AdsMediaSource adsMediaSource, AdPlaybackState adPlaybackState) {
        if (adsMediaSource.FlutterError == null) {
            AdMediaSourceHolder[][] adMediaSourceHolderArr = new AdMediaSourceHolder[adPlaybackState.ColorUtilsCompanion][];
            adsMediaSource.IsEnabledMessage = adMediaSourceHolderArr;
            Arrays.fill(adMediaSourceHolderArr, new AdMediaSourceHolder[0]);
        } else {
            Assertions.FlutterError(adPlaybackState.ColorUtilsCompanion == adsMediaSource.FlutterError.ColorUtilsCompanion);
        }
        adsMediaSource.FlutterError = adPlaybackState;
        adsMediaSource.ColorUtilsCompanion();
        adsMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    public static final class AdLoadException extends IOException {
        public final int ColorUtils;

        /* JADX INFO: loaded from: classes2.dex */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }

        public static AdLoadException ColorUtilsCompanion(Exception exc) {
            return new AdLoadException(exc);
        }

        private AdLoadException(Exception exc) {
            super(exc);
            this.ColorUtils = 0;
        }
    }

    public AdsMediaSource(MediaSource mediaSource, DataSpec dataSpec, Object obj, MediaSource.Factory factory, AdsLoader adsLoader, AdViewProvider adViewProvider) {
        this.WakelockPlusApiCompanioncodec2 = new MaskingMediaSource(mediaSource, true);
        this.IsEnabledMessageCompanion = ((MediaItem.LocalConfiguration) Assertions.FlutterError(mediaSource.IsEnabledMessageCompanion().IsEnabledMessage)).ColorUtilsCompanion;
        this.ColorUtilsCompanion = factory;
        this.ArtificialStackFrames = adsLoader;
        this.ToggleMessage = adViewProvider;
        this.ToggleMessageCompanion = dataSpec;
        this.WakelockPlusApiCompanion = obj;
        factory.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaItem IsEnabledMessageCompanion() {
        return this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void ColorUtils(MediaItem mediaItem) {
        this.WakelockPlusApiCompanioncodec2.ColorUtils(mediaItem);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtilsCompanion(TransferListener transferListener) {
        super.ColorUtilsCompanion(transferListener);
        final ComponentListener componentListener = new ComponentListener();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = componentListener;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion;
        FlutterError(ColorUtils, this.WakelockPlusApiCompanioncodec2);
        this.WakelockPlusApiCodec.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.AdsMediaSource$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        if (((AdPlaybackState) Assertions.FlutterError(this.FlutterError)).ColorUtilsCompanion > 0 && mediaPeriodId.IsEnabledMessageCompanion != -1) {
            int i = mediaPeriodId.IsEnabledMessageCompanion;
            int i2 = mediaPeriodId.FlutterError;
            AdMediaSourceHolder[][] adMediaSourceHolderArr = this.IsEnabledMessage;
            AdMediaSourceHolder[] adMediaSourceHolderArr2 = adMediaSourceHolderArr[i];
            if (adMediaSourceHolderArr2.length <= i2) {
                adMediaSourceHolderArr[i] = (AdMediaSourceHolder[]) Arrays.copyOf(adMediaSourceHolderArr2, i2 + 1);
            }
            AdMediaSourceHolder adMediaSourceHolder = this.IsEnabledMessage[i][i2];
            if (adMediaSourceHolder == null) {
                adMediaSourceHolder = new AdMediaSourceHolder(mediaPeriodId);
                this.IsEnabledMessage[i][i2] = adMediaSourceHolder;
                ColorUtilsCompanion();
            }
            MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j);
            adMediaSourceHolder.ColorUtils.add(maskingMediaPeriod);
            MediaSource mediaSource = adMediaSourceHolder.IsEnabledMessageCompanion;
            if (mediaSource != null) {
                Assertions.FlutterError(maskingMediaPeriod.IsEnabledMessage == null);
                maskingMediaPeriod.IsEnabledMessage = mediaSource;
                maskingMediaPeriod.ColorUtilsCompanion = AdsMediaSource.this.new AdPrepareListener((MediaItem) Assertions.FlutterError(adMediaSourceHolder.ColorUtilsCompanion));
            }
            Timeline timeline = adMediaSourceHolder.Messages_gKt;
            if (timeline != null) {
                maskingMediaPeriod.IsEnabledMessage(new MediaSource.MediaPeriodId(timeline.ColorUtils(0), mediaPeriodId.ColorUtilsCompanion));
            }
            return maskingMediaPeriod;
        }
        MaskingMediaPeriod maskingMediaPeriod2 = new MaskingMediaPeriod(mediaPeriodId, allocator, j);
        MaskingMediaSource maskingMediaSource = this.WakelockPlusApiCompanioncodec2;
        Assertions.FlutterError(maskingMediaPeriod2.IsEnabledMessage == null);
        maskingMediaPeriod2.IsEnabledMessage = maskingMediaSource;
        maskingMediaPeriod2.IsEnabledMessage(mediaPeriodId);
        return maskingMediaPeriod2;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) mediaPeriod;
        MediaSource.MediaPeriodId mediaPeriodId = maskingMediaPeriod.FlutterError;
        if (mediaPeriodId.IsEnabledMessageCompanion != -1) {
            AdMediaSourceHolder adMediaSourceHolder = (AdMediaSourceHolder) Assertions.FlutterError(this.IsEnabledMessage[mediaPeriodId.IsEnabledMessageCompanion][mediaPeriodId.FlutterError]);
            adMediaSourceHolder.ColorUtils.remove(maskingMediaPeriod);
            if (maskingMediaPeriod.IsEnabledMessageCompanion != null) {
                ((MediaSource) Assertions.FlutterError(maskingMediaPeriod.IsEnabledMessage)).IsEnabledMessageCompanion(maskingMediaPeriod.IsEnabledMessageCompanion);
            }
            if (adMediaSourceHolder.ColorUtils.isEmpty()) {
                if (adMediaSourceHolder.IsEnabledMessageCompanion != null) {
                    AdsMediaSource.this.ColorUtils(adMediaSourceHolder.IsEnabledMessage);
                }
                this.IsEnabledMessage[mediaPeriodId.IsEnabledMessageCompanion][mediaPeriodId.FlutterError] = null;
                return;
            }
            return;
        }
        if (maskingMediaPeriod.IsEnabledMessageCompanion != null) {
            ((MediaSource) Assertions.FlutterError(maskingMediaPeriod.IsEnabledMessage)).IsEnabledMessageCompanion(maskingMediaPeriod.IsEnabledMessageCompanion);
        }
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtils() {
        super.ColorUtils();
        final ComponentListener componentListener = (ComponentListener) Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        componentListener.IsEnabledMessage = true;
        componentListener.ColorUtilsCompanion.removeCallbacksAndMessages(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        this.FlutterError = null;
        this.IsEnabledMessage = new AdMediaSourceHolder[0][];
        this.WakelockPlusApiCodec.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.AdsMediaSource$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }

    private void ColorUtilsCompanion() {
        MediaItem mediaItemColorUtils;
        AdPlaybackState adPlaybackState = this.FlutterError;
        if (adPlaybackState == null) {
            return;
        }
        int i = 0;
        while (i < this.IsEnabledMessage.length) {
            int i2 = 0;
            while (true) {
                AdMediaSourceHolder[] adMediaSourceHolderArr = this.IsEnabledMessage[i];
                if (i2 < adMediaSourceHolderArr.length) {
                    AdMediaSourceHolder adMediaSourceHolder = adMediaSourceHolderArr[i2];
                    int i3 = adPlaybackState.WakelockPlusApiCompanion;
                    AdPlaybackState.AdGroup adGroup = i < i3 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i3];
                    if (adMediaSourceHolder != null && adMediaSourceHolder.IsEnabledMessageCompanion == null && i2 < adGroup.WakelockPlusApiCompanion.length && (mediaItemColorUtils = adGroup.WakelockPlusApiCompanion[i2]) != null) {
                        if (this.IsEnabledMessageCompanion != null) {
                            mediaItemColorUtils = new MediaItem.Builder(mediaItemColorUtils, (byte) 0).IsEnabledMessageCompanion(this.IsEnabledMessageCompanion).ColorUtils();
                        }
                        adMediaSourceHolder.ColorUtils(this.ColorUtilsCompanion.IsEnabledMessageCompanion(mediaItemColorUtils), mediaItemColorUtils);
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        Timeline timeline = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        AdPlaybackState adPlaybackState = this.FlutterError;
        if (adPlaybackState == null || timeline == null) {
            return;
        }
        if (adPlaybackState.ColorUtilsCompanion == 0) {
            ColorUtilsCompanion(timeline);
        } else {
            this.FlutterError = this.FlutterError.IsEnabledMessageCompanion(IsEnabledMessage());
            ColorUtilsCompanion((Timeline) new SinglePeriodAdTimeline(timeline, this.FlutterError));
        }
    }

    private long[][] IsEnabledMessage() {
        Timeline timeline;
        long[][] jArr = new long[this.IsEnabledMessage.length][];
        int i = 0;
        while (true) {
            AdMediaSourceHolder[][] adMediaSourceHolderArr = this.IsEnabledMessage;
            if (i >= adMediaSourceHolderArr.length) {
                return jArr;
            }
            jArr[i] = new long[adMediaSourceHolderArr[i].length];
            int i2 = 0;
            while (true) {
                AdMediaSourceHolder[] adMediaSourceHolderArr2 = this.IsEnabledMessage[i];
                if (i2 < adMediaSourceHolderArr2.length) {
                    AdMediaSourceHolder adMediaSourceHolder = adMediaSourceHolderArr2[i2];
                    long[] jArr2 = jArr[i];
                    long j = C.TIME_UNSET;
                    if (adMediaSourceHolder != null && (timeline = adMediaSourceHolder.Messages_gKt) != null) {
                        j = timeline.IsEnabledMessage(0, AdsMediaSource.this._CREATION, false).FlutterError;
                    }
                    jArr2[i2] = j;
                    i2++;
                }
            }
            i++;
        }
    }

    final class ComponentListener implements AdsLoader.EventListener {
        final Handler ColorUtilsCompanion = Util.IsEnabledMessageCompanion();
        volatile boolean IsEnabledMessage;

        public ComponentListener() {
        }
    }

    final class AdPrepareListener implements MaskingMediaPeriod.PrepareListener {
        private final MediaItem FlutterError;

        public AdPrepareListener(MediaItem mediaItem) {
            this.FlutterError = mediaItem;
        }

        @Override // androidx.media3.exoplayer.source.MaskingMediaPeriod.PrepareListener
        public final void FlutterError(final MediaSource.MediaPeriodId mediaPeriodId) {
            AdsMediaSource.this.WakelockPlusApiCodec.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.AdsMediaSource$AdPrepareListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.AdPrepareListener adPrepareListener = this.FlutterError;
                    MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodId;
                    AdsLoader unused = AdsMediaSource.this.ArtificialStackFrames;
                    AdsMediaSource adsMediaSource = AdsMediaSource.this;
                    int i = mediaPeriodId2.IsEnabledMessageCompanion;
                    int i2 = mediaPeriodId2.FlutterError;
                }
            });
        }

        @Override // androidx.media3.exoplayer.source.MaskingMediaPeriod.PrepareListener
        public final void IsEnabledMessage(final MediaSource.MediaPeriodId mediaPeriodId, final IOException iOException) {
            AdsMediaSource.ColorUtilsCompanion(AdsMediaSource.this, mediaPeriodId).IsEnabledMessage(new LoadEventInfo(LoadEventInfo.IsEnabledMessage(), new DataSpec(((MediaItem.LocalConfiguration) Assertions.FlutterError(this.FlutterError.IsEnabledMessage)).ToggleMessage), SystemClock.elapsedRealtime()), 6, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, AdLoadException.ColorUtilsCompanion(iOException), true);
            AdsMediaSource.this.WakelockPlusApiCodec.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.AdsMediaSource$AdPrepareListener$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.AdPrepareListener adPrepareListener = this.ColorUtils;
                    MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodId;
                    AdsLoader unused = AdsMediaSource.this.ArtificialStackFrames;
                    AdsMediaSource adsMediaSource = AdsMediaSource.this;
                    int i = mediaPeriodId2.IsEnabledMessageCompanion;
                    int i2 = mediaPeriodId2.FlutterError;
                }
            });
        }
    }

    final class AdMediaSourceHolder {
        final List<MaskingMediaPeriod> ColorUtils = new ArrayList();
        MediaItem ColorUtilsCompanion;
        final MediaSource.MediaPeriodId IsEnabledMessage;
        MediaSource IsEnabledMessageCompanion;
        Timeline Messages_gKt;

        public AdMediaSourceHolder(MediaSource.MediaPeriodId mediaPeriodId) {
            this.IsEnabledMessage = mediaPeriodId;
        }

        public final void ColorUtils(MediaSource mediaSource, MediaItem mediaItem) {
            this.IsEnabledMessageCompanion = mediaSource;
            this.ColorUtilsCompanion = mediaItem;
            for (int i = 0; i < this.ColorUtils.size(); i++) {
                MaskingMediaPeriod maskingMediaPeriod = this.ColorUtils.get(i);
                Assertions.FlutterError(maskingMediaPeriod.IsEnabledMessage == null);
                maskingMediaPeriod.IsEnabledMessage = mediaSource;
                maskingMediaPeriod.ColorUtilsCompanion = AdsMediaSource.this.new AdPrepareListener(mediaItem);
            }
            AdsMediaSource.this.FlutterError(this.IsEnabledMessage, mediaSource);
        }
    }
}
