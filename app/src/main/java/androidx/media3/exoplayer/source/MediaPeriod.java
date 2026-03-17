package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface MediaPeriod extends SequenceableLoader {

    public interface Callback extends SequenceableLoader.Callback<MediaPeriod> {
        void ColorUtilsCompanion(MediaPeriod mediaPeriod);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    boolean A_();

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    long ColorUtils();

    void ColorUtilsCompanion(long j, boolean z);

    long FlutterError(long j, SeekParameters seekParameters);

    TrackGroupArray FlutterError();

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    boolean FlutterError(LoadingInfo loadingInfo);

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    long IsEnabledMessage();

    long IsEnabledMessage(long j);

    void IsEnabledMessage(Callback callback, long j);

    long IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j);

    void IsEnabledMessageCompanion() throws IOException;

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    void IsEnabledMessageCompanion(long j);

    long ToggleMessageCompanion();
}
