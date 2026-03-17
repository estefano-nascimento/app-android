package androidx.media3.exoplayer;

import android.util.SparseArray;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaExtractorCompat {
    private final SparseArray<MediaExtractorSampleQueue> ColorUtils;
    private final ArrayDeque<Integer> ColorUtilsCompanion;
    private final Allocator FlutterError;
    private SeekMap IsEnabledMessage;
    private final ArrayList<MediaExtractorTrack> IsEnabledMessageCompanion;
    private boolean WakelockPlusApi;
    private int WakelockPlusApiCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface SeekMode {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void FlutterError(MediaExtractorSampleQueue mediaExtractorSampleQueue, Format format) {
        boolean z = true;
        this.WakelockPlusApiCompanion++;
        mediaExtractorSampleQueue.IsEnabledMessage(this.IsEnabledMessageCompanion.size());
        byte b = 0;
        this.IsEnabledMessageCompanion.add(new MediaExtractorTrack(mediaExtractorSampleQueue, false, null));
        String strIsEnabledMessageCompanion = MediaCodecUtil.IsEnabledMessageCompanion(format);
        if (strIsEnabledMessageCompanion != null) {
            mediaExtractorSampleQueue.FlutterError(this.IsEnabledMessageCompanion.size());
            this.IsEnabledMessageCompanion.add(new MediaExtractorTrack(mediaExtractorSampleQueue, z, strIsEnabledMessageCompanion));
        }
    }

    final class ExtractorOutputImpl implements ExtractorOutput {
        final /* synthetic */ MediaExtractorCompat IsEnabledMessageCompanion;

        @Override // androidx.media3.extractor.ExtractorOutput
        public final TrackOutput IsEnabledMessage(int i, int i2) {
            MediaExtractorSampleQueue mediaExtractorSampleQueue = (MediaExtractorSampleQueue) this.IsEnabledMessageCompanion.ColorUtils.get(i);
            if (mediaExtractorSampleQueue != null) {
                return mediaExtractorSampleQueue;
            }
            if (this.IsEnabledMessageCompanion.WakelockPlusApi) {
                return new DiscardingTrackOutput();
            }
            MediaExtractorCompat mediaExtractorCompat = this.IsEnabledMessageCompanion;
            MediaExtractorSampleQueue mediaExtractorSampleQueue2 = mediaExtractorCompat.new MediaExtractorSampleQueue(mediaExtractorCompat.FlutterError, i);
            this.IsEnabledMessageCompanion.ColorUtils.put(i, mediaExtractorSampleQueue2);
            return mediaExtractorSampleQueue2;
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        public final void ColorUtilsCompanion() {
            this.IsEnabledMessageCompanion.WakelockPlusApi = true;
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        public final void IsEnabledMessageCompanion(SeekMap seekMap) {
            this.IsEnabledMessageCompanion.IsEnabledMessage = seekMap;
        }
    }

    static final class MediaExtractorTrack {
        public final boolean FlutterError;
        public final MediaExtractorSampleQueue IsEnabledMessage;
        public final String IsEnabledMessageCompanion;

        private MediaExtractorTrack(MediaExtractorSampleQueue mediaExtractorSampleQueue, boolean z, String str) {
            this.IsEnabledMessage = mediaExtractorSampleQueue;
            this.FlutterError = z;
            this.IsEnabledMessageCompanion = str;
        }

        public final String toString() {
            return String.format("MediaExtractorSampleQueue: %s, isCompatibilityTrack: %s, compatibilityTrackMimeType: %s", this.IsEnabledMessage, Boolean.valueOf(this.FlutterError), this.IsEnabledMessageCompanion);
        }
    }

    final class MediaExtractorSampleQueue extends SampleQueue {
        public final int ColorUtils;
        private int FlutterError;
        private int IsEnabledMessage;

        public MediaExtractorSampleQueue(Allocator allocator, int i) {
            super(allocator, null, null);
            this.ColorUtils = i;
            this.FlutterError = -1;
            this.IsEnabledMessage = -1;
        }

        @Override // androidx.media3.exoplayer.source.SampleQueue
        public final Format IsEnabledMessageCompanion(Format format) {
            if (Messages_gKt() == null) {
                MediaExtractorCompat.this.FlutterError(this, format);
            }
            return super.IsEnabledMessageCompanion(format);
        }

        @Override // androidx.media3.exoplayer.source.SampleQueue, androidx.media3.extractor.TrackOutput
        public final void ColorUtilsCompanion(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
            if (this.IsEnabledMessage != -1) {
                MediaExtractorCompat.this.ColorUtilsCompanion.addLast(Integer.valueOf(this.IsEnabledMessage));
            }
            Assertions.FlutterError(this.FlutterError != -1);
            MediaExtractorCompat.this.ColorUtilsCompanion.addLast(Integer.valueOf(this.FlutterError));
            super.ColorUtilsCompanion(j, i & (-536870913), i2, i3, cryptoData);
        }

        public final String toString() {
            return String.format("trackId: %s, mainTrackIndex: %s, compatibilityTrackIndex: %s", Integer.valueOf(this.ColorUtils), Integer.valueOf(this.FlutterError), Integer.valueOf(this.IsEnabledMessage));
        }

        public final void IsEnabledMessage(int i) {
            this.FlutterError = i;
        }

        public final void FlutterError(int i) {
            this.IsEnabledMessage = i;
        }
    }
}
