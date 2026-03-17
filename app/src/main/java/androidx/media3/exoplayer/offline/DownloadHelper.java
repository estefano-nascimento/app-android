package androidx.media3.exoplayer.offline;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.SparseIntArray;
import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.RendererCapabilitiesList;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import androidx.media3.exoplayer.trackselection.BaseTrackSelection;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.MappingTrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class DownloadHelper {
    public static final DefaultTrackSelector.Parameters ColorUtils;
    private final DefaultTrackSelector ArtificialStackFrames;
    private List<ExoTrackSelection>[][] ColorUtilsCompanion;
    Callback FlutterError;
    private boolean IsEnabledMessage;
    private final Handler IsEnabledMessageCompanion;
    private MappingTrackSelector.MappedTrackInfo[] Messages_gKt;
    private final SparseIntArray ToggleMessage;
    private TrackGroupArray[] ToggleMessageCompanion;
    private final RendererCapabilitiesList WakelockPlusApi;
    private MediaPreparer WakelockPlusApiCompanion;
    private List<ExoTrackSelection>[][] WakelockPlusApiCompanionExternalSyntheticLambda1;

    public interface Callback {
    }

    public static class LiveContentUnsupportedException extends IOException {
    }

    static /* synthetic */ void ColorUtils() {
    }

    static /* synthetic */ DrmSessionManager FlutterError(DrmSessionManager drmSessionManager) {
        return drmSessionManager;
    }

    static /* synthetic */ void IsEnabledMessage() {
    }

    static /* synthetic */ void IsEnabledMessageCompanion() {
    }

    static /* synthetic */ void FlutterError(final DownloadHelper downloadHelper) throws ExoPlaybackException {
        Assertions.FlutterError(downloadHelper.WakelockPlusApiCompanion);
        Assertions.FlutterError(downloadHelper.WakelockPlusApiCompanion.IsEnabledMessageCompanion);
        Assertions.FlutterError(downloadHelper.WakelockPlusApiCompanion.IsEnabledMessage);
        int length = downloadHelper.WakelockPlusApiCompanion.IsEnabledMessageCompanion.length;
        int iColorUtilsCompanion = downloadHelper.WakelockPlusApi.ColorUtilsCompanion();
        downloadHelper.WakelockPlusApiCompanionExternalSyntheticLambda1 = (List[][]) Array.newInstance((Class<?>) List.class, length, iColorUtilsCompanion);
        downloadHelper.ColorUtilsCompanion = (List[][]) Array.newInstance((Class<?>) List.class, length, iColorUtilsCompanion);
        for (int i = 0; i < length; i++) {
            for (int i2 = 0; i2 < iColorUtilsCompanion; i2++) {
                downloadHelper.WakelockPlusApiCompanionExternalSyntheticLambda1[i][i2] = new ArrayList();
                downloadHelper.ColorUtilsCompanion[i][i2] = Collections.unmodifiableList(downloadHelper.WakelockPlusApiCompanionExternalSyntheticLambda1[i][i2]);
            }
        }
        downloadHelper.ToggleMessageCompanion = new TrackGroupArray[length];
        downloadHelper.Messages_gKt = new MappingTrackSelector.MappedTrackInfo[length];
        for (int i3 = 0; i3 < length; i3++) {
            downloadHelper.ToggleMessageCompanion[i3] = downloadHelper.WakelockPlusApiCompanion.IsEnabledMessageCompanion[i3].FlutterError();
            TrackSelectorResult trackSelectorResultColorUtilsCompanion = downloadHelper.ArtificialStackFrames.ColorUtilsCompanion(downloadHelper.WakelockPlusApi.IsEnabledMessageCompanion(), downloadHelper.ToggleMessageCompanion[i3], new MediaSource.MediaPeriodId(downloadHelper.WakelockPlusApiCompanion.IsEnabledMessage.ColorUtils(i3)), downloadHelper.WakelockPlusApiCompanion.IsEnabledMessage);
            for (int i4 = 0; i4 < trackSelectorResultColorUtilsCompanion.FlutterError; i4++) {
                ExoTrackSelection exoTrackSelection = trackSelectorResultColorUtilsCompanion.IsEnabledMessage[i4];
                if (exoTrackSelection != null) {
                    List<ExoTrackSelection> list = downloadHelper.WakelockPlusApiCompanionExternalSyntheticLambda1[i3][i4];
                    int i5 = 0;
                    while (true) {
                        if (i5 < list.size()) {
                            ExoTrackSelection exoTrackSelection2 = list.get(i5);
                            if (exoTrackSelection2.ToggleMessageCompanion().equals(exoTrackSelection.ToggleMessageCompanion())) {
                                downloadHelper.ToggleMessage.clear();
                                for (int i6 = 0; i6 < exoTrackSelection2.Messages_gKt(); i6++) {
                                    downloadHelper.ToggleMessage.put(exoTrackSelection2.ColorUtils(i6), 0);
                                }
                                for (int i7 = 0; i7 < exoTrackSelection.Messages_gKt(); i7++) {
                                    downloadHelper.ToggleMessage.put(exoTrackSelection.ColorUtils(i7), 0);
                                }
                                int[] iArr = new int[downloadHelper.ToggleMessage.size()];
                                for (int i8 = 0; i8 < downloadHelper.ToggleMessage.size(); i8++) {
                                    iArr[i8] = downloadHelper.ToggleMessage.keyAt(i8);
                                }
                                list.set(i5, new DownloadTrackSelection(exoTrackSelection2.ToggleMessageCompanion(), iArr));
                            } else {
                                i5++;
                            }
                        } else {
                            list.add(exoTrackSelection);
                            break;
                        }
                    }
                }
            }
            downloadHelper.ArtificialStackFrames.IsEnabledMessage = (MappingTrackSelector.MappedTrackInfo) trackSelectorResultColorUtilsCompanion.ColorUtils;
            downloadHelper.Messages_gKt[i3] = (MappingTrackSelector.MappedTrackInfo) Assertions.FlutterError(downloadHelper.ArtificialStackFrames.IsEnabledMessage);
        }
        downloadHelper.IsEnabledMessage = true;
        ((Handler) Assertions.FlutterError(downloadHelper.IsEnabledMessageCompanion)).post(new Runnable() { // from class: androidx.media3.exoplayer.offline.DownloadHelper$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }

    static /* synthetic */ void IsEnabledMessage(final DownloadHelper downloadHelper, final IOException iOException) {
        ((Handler) Assertions.FlutterError(downloadHelper.IsEnabledMessageCompanion)).post(new Runnable() { // from class: androidx.media3.exoplayer.offline.DownloadHelper$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }

    static {
        byte b = 0;
        DefaultTrackSelector.Parameters.Builder builderColorUtilsCompanion = new DefaultTrackSelector.Parameters.Builder(DefaultTrackSelector.Parameters.IPostMessageService, b).ColorUtilsCompanion(true);
        builderColorUtilsCompanion.FlutterError = false;
        ColorUtils = new DefaultTrackSelector.Parameters(builderColorUtilsCompanion, b);
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.offline.DownloadHelper$1, reason: invalid class name */
    class AnonymousClass1 implements VideoRendererEventListener {
        AnonymousClass1() {
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final /* synthetic */ void ColorUtils(VideoSize videoSize) {
            VideoRendererEventListener.CC.ToggleMessage();
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final /* synthetic */ void a_(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            VideoRendererEventListener.CC.WakelockPlusApiCompanion();
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final /* synthetic */ void IsEnabledMessage(long j, int i) {
            VideoRendererEventListener.CC.WakelockPlusApi();
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final /* synthetic */ void IsEnabledMessage(DecoderCounters decoderCounters) {
            VideoRendererEventListener.CC.Messages_gKt();
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final /* synthetic */ void a_(DecoderCounters decoderCounters) {
            VideoRendererEventListener.CC.ToggleMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final /* synthetic */ void ColorUtils(String str) {
            VideoRendererEventListener.CC.ColorUtils();
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final /* synthetic */ void IsEnabledMessage(String str, long j, long j2) {
            VideoRendererEventListener.CC.ColorUtilsCompanion();
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final /* synthetic */ void IsEnabledMessageCompanion(Exception exc) {
            VideoRendererEventListener.CC.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final /* synthetic */ void ColorUtils(Object obj, long j) {
            VideoRendererEventListener.CC.IsEnabledMessage();
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final /* synthetic */ void FlutterError(int i, long j) {
            VideoRendererEventListener.CC.FlutterError();
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.offline.DownloadHelper$2, reason: invalid class name */
    class AnonymousClass2 implements AudioRendererEventListener {
        AnonymousClass2() {
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final /* synthetic */ void FlutterError(boolean z) {
            AudioRendererEventListener.CC.WakelockPlusApiCompanionExternalSyntheticLambda0();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final /* synthetic */ void IsEnabledMessage(int i, long j, long j2) {
            AudioRendererEventListener.CC.ArtificialStackFrames();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final /* synthetic */ void IsEnabledMessageCompanion(AudioSink.AudioTrackConfig audioTrackConfig) {
            AudioRendererEventListener.CC.ToggleMessage();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final /* synthetic */ void FlutterError(AudioSink.AudioTrackConfig audioTrackConfig) {
            AudioRendererEventListener.CC.ToggleMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final /* synthetic */ void FlutterError(Exception exc) {
            AudioRendererEventListener.CC.WakelockPlusApi();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final /* synthetic */ void FlutterError(long j) {
            AudioRendererEventListener.CC.WakelockPlusApiCompanion();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final /* synthetic */ void FlutterError(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            AudioRendererEventListener.CC.Messages_gKt();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final /* synthetic */ void ColorUtils(DecoderCounters decoderCounters) {
            AudioRendererEventListener.CC.IsEnabledMessage();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final /* synthetic */ void FlutterError(DecoderCounters decoderCounters) {
            AudioRendererEventListener.CC.FlutterError();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final /* synthetic */ void FlutterError(String str) {
            AudioRendererEventListener.CC.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final /* synthetic */ void ColorUtils(String str, long j, long j2) {
            AudioRendererEventListener.CC.ColorUtilsCompanion();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final /* synthetic */ void ColorUtilsCompanion(Exception exc) {
            AudioRendererEventListener.CC.ColorUtils();
        }
    }

    static final class MediaPreparer implements MediaSource.MediaSourceCaller, MediaPeriod.Callback, Handler.Callback {
        private final DownloadHelper ColorUtils;
        private final Allocator ColorUtilsCompanion;
        private final Handler FlutterError;
        public Timeline IsEnabledMessage;
        public MediaPeriod[] IsEnabledMessageCompanion;
        private final HandlerThread Messages_gKt;
        private final Handler ToggleMessage;
        private final ArrayList<MediaPeriod> ToggleMessageCompanion;
        private final MediaSource WakelockPlusApi;
        private boolean WakelockPlusApiCompanion;

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        public final /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
            MediaPeriod mediaPeriod = (MediaPeriod) sequenceableLoader;
            if (this.ToggleMessageCompanion.contains(mediaPeriod)) {
                this.ToggleMessage.obtainMessage(3, mediaPeriod).sendToTarget();
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                this.WakelockPlusApi.IsEnabledMessage(this, null, PlayerId.IsEnabledMessage);
                this.ToggleMessage.sendEmptyMessage(2);
                return true;
            }
            int i2 = 0;
            if (i == 2) {
                try {
                    if (this.IsEnabledMessageCompanion == null) {
                        this.WakelockPlusApi.FlutterError();
                    } else {
                        while (i2 < this.ToggleMessageCompanion.size()) {
                            this.ToggleMessageCompanion.get(i2).IsEnabledMessageCompanion();
                            i2++;
                        }
                    }
                    this.ToggleMessage.sendEmptyMessageDelayed(2, 100L);
                } catch (IOException e) {
                    this.FlutterError.obtainMessage(2, e).sendToTarget();
                }
                return true;
            }
            if (i == 3) {
                MediaPeriod mediaPeriod = (MediaPeriod) message.obj;
                if (this.ToggleMessageCompanion.contains(mediaPeriod)) {
                    LoadingInfo.Builder builder = new LoadingInfo.Builder();
                    builder.ColorUtils = 0L;
                    mediaPeriod.FlutterError(new LoadingInfo(builder, (byte) 0));
                }
                return true;
            }
            if (i != 4) {
                return false;
            }
            MediaPeriod[] mediaPeriodArr = this.IsEnabledMessageCompanion;
            if (mediaPeriodArr != null) {
                int length = mediaPeriodArr.length;
                while (i2 < length) {
                    this.WakelockPlusApi.IsEnabledMessageCompanion(mediaPeriodArr[i2]);
                    i2++;
                }
            }
            this.WakelockPlusApi.ColorUtils(this);
            this.ToggleMessage.removeCallbacksAndMessages(null);
            this.Messages_gKt.quit();
            return true;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
        public final void ColorUtils(MediaSource mediaSource, Timeline timeline) {
            MediaPeriod[] mediaPeriodArr;
            if (this.IsEnabledMessage != null) {
                return;
            }
            if (timeline.IsEnabledMessageCompanion(0, new Timeline.Window(), 0L).ToggleMessage != null) {
                this.FlutterError.obtainMessage(2, new LiveContentUnsupportedException()).sendToTarget();
                return;
            }
            this.IsEnabledMessage = timeline;
            this.IsEnabledMessageCompanion = new MediaPeriod[timeline.FlutterError()];
            int i = 0;
            while (true) {
                mediaPeriodArr = this.IsEnabledMessageCompanion;
                if (i >= mediaPeriodArr.length) {
                    break;
                }
                MediaPeriod mediaPeriodColorUtilsCompanion = this.WakelockPlusApi.ColorUtilsCompanion(new MediaSource.MediaPeriodId(timeline.ColorUtils(i)), this.ColorUtilsCompanion, 0L);
                this.IsEnabledMessageCompanion[i] = mediaPeriodColorUtilsCompanion;
                this.ToggleMessageCompanion.add(mediaPeriodColorUtilsCompanion);
                i++;
            }
            for (MediaPeriod mediaPeriod : mediaPeriodArr) {
                mediaPeriod.IsEnabledMessage(this, 0L);
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
        public final void ColorUtilsCompanion(MediaPeriod mediaPeriod) {
            this.ToggleMessageCompanion.remove(mediaPeriod);
            if (this.ToggleMessageCompanion.isEmpty()) {
                this.ToggleMessage.removeMessages(2);
                this.FlutterError.sendEmptyMessage(1);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean ColorUtils(Message message) {
            if (this.WakelockPlusApiCompanion) {
                return false;
            }
            int i = message.what;
            if (i == 1) {
                try {
                    DownloadHelper.FlutterError(this.ColorUtils);
                } catch (ExoPlaybackException e) {
                    this.FlutterError.obtainMessage(2, new IOException(e)).sendToTarget();
                }
                return true;
            }
            if (i != 2) {
                return false;
            }
            if (!this.WakelockPlusApiCompanion) {
                this.WakelockPlusApiCompanion = true;
                this.ToggleMessage.sendEmptyMessage(4);
            }
            DownloadHelper.IsEnabledMessage(this.ColorUtils, (IOException) Util.ColorUtilsCompanion(message.obj));
            return true;
        }
    }

    static final class DownloadTrackSelection extends BaseTrackSelection {
        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final Object ColorUtils() {
            return null;
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final int ColorUtilsCompanion() {
            return 0;
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final int FlutterError() {
            return 0;
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final void IsEnabledMessageCompanion(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr) {
        }

        static final class Factory implements ExoTrackSelection.Factory {
            private Factory() {
            }

            @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection.Factory
            public final ExoTrackSelection[] IsEnabledMessageCompanion(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter) {
                ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
                for (int i = 0; i < definitionArr.length; i++) {
                    ExoTrackSelection.Definition definition = definitionArr[i];
                    exoTrackSelectionArr[i] = definition == null ? null : new DownloadTrackSelection(definition.FlutterError, definitionArr[i].ColorUtilsCompanion);
                }
                return exoTrackSelectionArr;
            }
        }

        public DownloadTrackSelection(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
        }
    }

    static final class FakeBandwidthMeter implements BandwidthMeter {
        @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
        public final void ColorUtils(Handler handler, BandwidthMeter.EventListener eventListener) {
        }

        @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
        public final TransferListener ColorUtilsCompanion() {
            return null;
        }

        @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
        public final long FlutterError() {
            return 0L;
        }

        @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
        public final void FlutterError(BandwidthMeter.EventListener eventListener) {
        }

        private FakeBandwidthMeter() {
        }

        @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
        public final /* synthetic */ long IsEnabledMessageCompanion() {
            return BandwidthMeter.CC.IsEnabledMessageCompanion();
        }
    }

    static final class UnreleaseableRendererCapabilitiesList implements RendererCapabilitiesList {
        private final RendererCapabilities[] IsEnabledMessage;

        @Override // androidx.media3.exoplayer.RendererCapabilitiesList
        public final int ColorUtilsCompanion() {
            return this.IsEnabledMessage.length;
        }

        @Override // androidx.media3.exoplayer.RendererCapabilitiesList
        public final RendererCapabilities[] IsEnabledMessageCompanion() {
            return this.IsEnabledMessage;
        }
    }
}
