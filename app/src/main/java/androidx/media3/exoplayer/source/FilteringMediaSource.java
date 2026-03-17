package androidx.media3.exoplayer.source;

import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class FilteringMediaSource extends WrappingMediaSource {
    private final ImmutableSet<Integer> ColorUtils;

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        return new FilteringMediaPeriod(super.ColorUtilsCompanion(mediaPeriodId, allocator, j), this.ColorUtils);
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        super.IsEnabledMessageCompanion(((FilteringMediaPeriod) mediaPeriod).IsEnabledMessageCompanion);
    }

    static final class FilteringMediaPeriod implements MediaPeriod, MediaPeriod.Callback {
        private MediaPeriod.Callback ColorUtils;
        private TrackGroupArray FlutterError;
        private final ImmutableSet<Integer> IsEnabledMessage;
        public final MediaPeriod IsEnabledMessageCompanion;

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        public final /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
            ((MediaPeriod.Callback) Assertions.FlutterError(this.ColorUtils)).ColorUtilsCompanion(this);
        }

        public FilteringMediaPeriod(MediaPeriod mediaPeriod, ImmutableSet<Integer> immutableSet) {
            this.IsEnabledMessageCompanion = mediaPeriod;
            this.IsEnabledMessage = immutableSet;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
            this.ColorUtils = callback;
            this.IsEnabledMessageCompanion.IsEnabledMessage(this, j);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final void IsEnabledMessageCompanion() throws IOException {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final TrackGroupArray FlutterError() {
            return (TrackGroupArray) Assertions.FlutterError(this.FlutterError);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final long IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final void ColorUtilsCompanion(long j, boolean z) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(j, z);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final long ToggleMessageCompanion() {
            return this.IsEnabledMessageCompanion.ToggleMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final long IsEnabledMessage(long j) {
            return this.IsEnabledMessageCompanion.IsEnabledMessage(j);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public final long FlutterError(long j, SeekParameters seekParameters) {
            return this.IsEnabledMessageCompanion.FlutterError(j, seekParameters);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final long ColorUtils() {
            return this.IsEnabledMessageCompanion.ColorUtils();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final long IsEnabledMessage() {
            return this.IsEnabledMessageCompanion.IsEnabledMessage();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final boolean FlutterError(LoadingInfo loadingInfo) {
            return this.IsEnabledMessageCompanion.FlutterError(loadingInfo);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final boolean A_() {
            return this.IsEnabledMessageCompanion.A_();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public final void IsEnabledMessageCompanion(long j) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(j);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
        public final void ColorUtilsCompanion(MediaPeriod mediaPeriod) {
            TrackGroupArray trackGroupArrayFlutterError = mediaPeriod.FlutterError();
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i = 0; i < trackGroupArrayFlutterError.ColorUtilsCompanion; i++) {
                TrackGroup trackGroup = trackGroupArrayFlutterError.ColorUtils.get(i);
                if (this.IsEnabledMessage.contains(Integer.valueOf(trackGroup.ColorUtils))) {
                    builder.add(trackGroup);
                }
            }
            this.FlutterError = new TrackGroupArray((TrackGroup[]) builder.build().toArray(new TrackGroup[0]));
            ((MediaPeriod.Callback) Assertions.FlutterError(this.ColorUtils)).ColorUtilsCompanion((MediaPeriod) this);
        }
    }
}
