package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class SilenceMediaSource extends BaseMediaSource {
    private static final byte[] ColorUtilsCompanion;
    private static final MediaItem FlutterError;
    private static final Format IsEnabledMessage;
    private final long ColorUtils;
    private MediaItem IsEnabledMessageCompanion;

    public static final class Factory {
        public long ColorUtils;
        public Object FlutterError;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    protected final void ColorUtils() {
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void FlutterError() {
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
    }

    public /* synthetic */ SilenceMediaSource(long j, MediaItem mediaItem, byte b) {
        this(j, mediaItem);
    }

    static {
        Format.Builder builder = new Format.Builder();
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_RAW);
        builder.FlutterError = 2;
        builder.ICustomTabsServiceStubProxy = 44100;
        builder.ICustomTabsCallback_Parcel = 2;
        Format format = new Format(builder, (byte) 0);
        IsEnabledMessage = format;
        MediaItem.Builder builder2 = new MediaItem.Builder();
        builder2.IsEnabledMessage = (String) Assertions.FlutterError(com.appsamurai.storyly.exoplayer2.core.source.SilenceMediaSource.MEDIA_ID);
        builder2.ToggleMessageCompanion = Uri.EMPTY;
        builder2.ColorUtils = format.MediaBrowserCompatApi21Impl;
        FlutterError = builder2.ColorUtils();
        ColorUtilsCompanion = new byte[Util.IsEnabledMessage(2, 2) * 1024];
    }

    private SilenceMediaSource(long j, MediaItem mediaItem) {
        Assertions.ColorUtilsCompanion(j >= 0);
        this.ColorUtils = j;
        this.IsEnabledMessageCompanion = mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    protected final void ColorUtilsCompanion(TransferListener transferListener) {
        ColorUtilsCompanion(new SinglePeriodTimeline(this.ColorUtils, true, false, IsEnabledMessageCompanion()));
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        return new SilenceMediaPeriod(this.ColorUtils);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaItem IsEnabledMessageCompanion() {
        MediaItem mediaItem;
        synchronized (this) {
            mediaItem = this.IsEnabledMessageCompanion;
        }
        return mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void ColorUtils(MediaItem mediaItem) {
        synchronized (this) {
            this.IsEnabledMessageCompanion = mediaItem;
        }
    }

    static final class SilenceMediaPeriod implements MediaPeriod {
        private static final TrackGroupArray FlutterError = new TrackGroupArray(new TrackGroup(SilenceMediaSource.IsEnabledMessage));
        private final long ColorUtils;
        private final ArrayList<SampleStream> IsEnabledMessageCompanion = new ArrayList<>();

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final boolean A_() {
            return false;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final long ColorUtils() {
            return Long.MIN_VALUE;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final void ColorUtilsCompanion(long j, boolean z) {
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final boolean FlutterError(LoadingInfo loadingInfo) {
            return false;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final long IsEnabledMessage() {
            return Long.MIN_VALUE;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final void IsEnabledMessageCompanion() {
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final void IsEnabledMessageCompanion(long j) {
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final long ToggleMessageCompanion() {
            return C.TIME_UNSET;
        }

        public SilenceMediaPeriod(long j) {
            this.ColorUtils = j;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
            callback.ColorUtilsCompanion((MediaPeriod) this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final long IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
            long jIsEnabledMessage = Util.IsEnabledMessage(j, 0L, this.ColorUtils);
            for (int i = 0; i < exoTrackSelectionArr.length; i++) {
                SampleStream sampleStream = sampleStreamArr[i];
                if (sampleStream != null && (exoTrackSelectionArr[i] == null || !zArr[i])) {
                    this.IsEnabledMessageCompanion.remove(sampleStream);
                    sampleStreamArr[i] = null;
                }
                if (sampleStreamArr[i] == null && exoTrackSelectionArr[i] != null) {
                    SilenceSampleStream silenceSampleStream = new SilenceSampleStream(this.ColorUtils);
                    silenceSampleStream.ColorUtilsCompanion = Util.IsEnabledMessage(SilenceMediaSource.IsEnabledMessage(jIsEnabledMessage), 0L, silenceSampleStream.ColorUtils);
                    this.IsEnabledMessageCompanion.add(silenceSampleStream);
                    sampleStreamArr[i] = silenceSampleStream;
                    zArr2[i] = true;
                }
            }
            return jIsEnabledMessage;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final long IsEnabledMessage(long j) {
            long jIsEnabledMessage = Util.IsEnabledMessage(j, 0L, this.ColorUtils);
            for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
                SilenceSampleStream silenceSampleStream = (SilenceSampleStream) this.IsEnabledMessageCompanion.get(i);
                silenceSampleStream.ColorUtilsCompanion = Util.IsEnabledMessage(SilenceMediaSource.IsEnabledMessage(jIsEnabledMessage), 0L, silenceSampleStream.ColorUtils);
            }
            return jIsEnabledMessage;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final long FlutterError(long j, SeekParameters seekParameters) {
            return Util.IsEnabledMessage(j, 0L, this.ColorUtils);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final TrackGroupArray FlutterError() {
            return FlutterError;
        }
    }

    static final class SilenceSampleStream implements SampleStream {
        final long ColorUtils;
        long ColorUtilsCompanion;
        private boolean IsEnabledMessage;

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final boolean C_() {
            return true;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final void D_() {
        }

        public SilenceSampleStream(long j) {
            long jIsEnabledMessage = SilenceMediaSource.IsEnabledMessage(j);
            this.ColorUtils = jIsEnabledMessage;
            this.ColorUtilsCompanion = Util.IsEnabledMessage(SilenceMediaSource.IsEnabledMessage(0L), 0L, jIsEnabledMessage);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int ColorUtilsCompanion(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            if (!this.IsEnabledMessage || (i & 2) != 0) {
                formatHolder.IsEnabledMessageCompanion = SilenceMediaSource.IsEnabledMessage;
                this.IsEnabledMessage = true;
                return -5;
            }
            long j = this.ColorUtils;
            long j2 = this.ColorUtilsCompanion;
            long j3 = j - j2;
            if (j3 != 0) {
                decoderInputBuffer.ToggleMessage = SilenceMediaSource.IsEnabledMessageCompanion(j2);
                decoderInputBuffer.IsEnabledMessage |= 1;
                int iMin = (int) Math.min(SilenceMediaSource.ColorUtilsCompanion.length, j3);
                if ((i & 4) == 0) {
                    decoderInputBuffer.ColorUtilsCompanion(iMin);
                    decoderInputBuffer.IsEnabledMessageCompanion.put(SilenceMediaSource.ColorUtilsCompanion, 0, iMin);
                }
                if ((i & 1) == 0) {
                    this.ColorUtilsCompanion += (long) iMin;
                }
                return -4;
            }
            decoderInputBuffer.IsEnabledMessage |= 4;
            return -4;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int FlutterError(long j) {
            long j2 = this.ColorUtilsCompanion;
            long jIsEnabledMessage = Util.IsEnabledMessage(SilenceMediaSource.IsEnabledMessage(j), 0L, this.ColorUtils);
            this.ColorUtilsCompanion = jIsEnabledMessage;
            return (int) ((jIsEnabledMessage - j2) / ((long) SilenceMediaSource.ColorUtilsCompanion.length));
        }
    }

    static /* synthetic */ long IsEnabledMessage(long j) {
        return ((long) Util.IsEnabledMessage(2, 2)) * ((j * 44100) / 1000000);
    }

    static /* synthetic */ long IsEnabledMessageCompanion(long j) {
        return ((j / ((long) Util.IsEnabledMessage(2, 2))) * 1000000) / 44100;
    }
}
