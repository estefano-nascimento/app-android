package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class PreloadMediaPeriod implements MediaPeriod {
    MediaPeriod.Callback ColorUtils;
    PreloadTrackSelectionHolder ColorUtilsCompanion;
    boolean FlutterError;
    public final MediaPeriod IsEnabledMessage;
    boolean IsEnabledMessageCompanion;

    static /* synthetic */ boolean IsEnabledMessage(PreloadMediaPeriod preloadMediaPeriod) {
        preloadMediaPeriod.FlutterError = true;
        return true;
    }

    public PreloadMediaPeriod(MediaPeriod mediaPeriod) {
        this.IsEnabledMessage = mediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
        this.ColorUtils = callback;
        if (this.FlutterError) {
            callback.ColorUtilsCompanion((MediaPeriod) this);
        } else {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.IsEnabledMessage.IsEnabledMessage(new AnonymousClass1(), j);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.preload.PreloadMediaPeriod$1, reason: invalid class name */
    class AnonymousClass1 implements MediaPeriod.Callback {
        AnonymousClass1() {
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        public final /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
            ((MediaPeriod.Callback) Assertions.FlutterError(PreloadMediaPeriod.this.ColorUtils)).ColorUtilsCompanion(PreloadMediaPeriod.this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
        public final void ColorUtilsCompanion(MediaPeriod mediaPeriod) {
            PreloadMediaPeriod.IsEnabledMessage(PreloadMediaPeriod.this);
            ((MediaPeriod.Callback) Assertions.FlutterError(PreloadMediaPeriod.this.ColorUtils)).ColorUtilsCompanion((MediaPeriod) PreloadMediaPeriod.this);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessageCompanion() throws IOException {
        this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray FlutterError() {
        return this.IsEnabledMessage.FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        return ColorUtils(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.media3.exoplayer.trackselection.ExoTrackSelection[]] */
    /* JADX WARN: Type inference failed for: r12v2, types: [androidx.media3.exoplayer.trackselection.ExoTrackSelection[]] */
    /* JADX WARN: Type inference failed for: r13v1, types: [androidx.media3.exoplayer.trackselection.ExoTrackSelection] */
    /* JADX WARN: Type inference failed for: r14v0, types: [androidx.media3.exoplayer.trackselection.ExoTrackSelection] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v19, types: [androidx.media3.exoplayer.trackselection.ExoTrackSelection[]] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v9, types: [androidx.media3.exoplayer.trackselection.ExoTrackSelection[]] */
    final long ColorUtils(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        PreloadTrackSelectionHolder preloadTrackSelectionHolder = this.ColorUtilsCompanion;
        if (preloadTrackSelectionHolder == null) {
            return this.IsEnabledMessage.IsEnabledMessageCompanion(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j);
        }
        boolean z = false;
        Assertions.FlutterError(sampleStreamArr.length == preloadTrackSelectionHolder.FlutterError.length);
        ExoTrackSelection exoTrackSelection = null;
        if (j != this.ColorUtilsCompanion.IsEnabledMessage) {
            for (int i = 0; i < this.ColorUtilsCompanion.FlutterError.length; i++) {
                if (this.ColorUtilsCompanion.FlutterError[i] != null) {
                    sampleStreamArr[i] = this.ColorUtilsCompanion.FlutterError[i];
                    zArr[i] = false;
                }
            }
            this.ColorUtilsCompanion = null;
            return this.IsEnabledMessage.IsEnabledMessageCompanion(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j);
        }
        PreloadTrackSelectionHolder preloadTrackSelectionHolder2 = (PreloadTrackSelectionHolder) Assertions.FlutterError(this.ColorUtilsCompanion);
        long jIsEnabledMessageCompanion = preloadTrackSelectionHolder2.IsEnabledMessage;
        boolean[] zArr3 = preloadTrackSelectionHolder2.ColorUtils;
        ?? r10 = ((PreloadTrackSelectionHolder) Assertions.FlutterError(preloadTrackSelectionHolder2)).IsEnabledMessageCompanion;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < exoTrackSelectionArr.length) {
            ?? r13 = exoTrackSelectionArr[i2];
            ?? r14 = r10[i2];
            if (r13 != 0 || r14 != 0) {
                preloadTrackSelectionHolder2.ColorUtilsCompanion[i2] = z;
                if (r13 == 0) {
                    preloadTrackSelectionHolder2.IsEnabledMessageCompanion[i2] = exoTrackSelection;
                } else {
                    if (r14 == 0 || !Objects.equals(r13.ToggleMessageCompanion(), r14.ToggleMessageCompanion()) || r13.Messages_gKt() != r14.Messages_gKt()) {
                        preloadTrackSelectionHolder2.IsEnabledMessageCompanion[i2] = r13;
                        break;
                    }
                    for (?? r3 = z; r3 < r13.Messages_gKt(); r3++) {
                        if (r13.ColorUtils(r3) != r14.ColorUtils(r3)) {
                            preloadTrackSelectionHolder2.IsEnabledMessageCompanion[i2] = r13;
                            break;
                        }
                    }
                    if (r13.ToggleMessageCompanion().ColorUtils == 2 || r13.ToggleMessageCompanion().ColorUtils == 1 || r13.WakelockPlusApi() == r14.WakelockPlusApi()) {
                        preloadTrackSelectionHolder2.ColorUtilsCompanion[i2] = true;
                    } else {
                        preloadTrackSelectionHolder2.IsEnabledMessageCompanion[i2] = r13;
                    }
                }
                z2 = true;
            }
            i2++;
            exoTrackSelection = null;
            z = false;
        }
        if (z2) {
            boolean[] zArr4 = new boolean[zArr3.length];
            jIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(preloadTrackSelectionHolder2.IsEnabledMessageCompanion, preloadTrackSelectionHolder2.ColorUtilsCompanion, preloadTrackSelectionHolder2.FlutterError, zArr4, preloadTrackSelectionHolder2.IsEnabledMessage);
            for (int i3 = 0; i3 < preloadTrackSelectionHolder2.ColorUtilsCompanion.length; i3++) {
                if (preloadTrackSelectionHolder2.ColorUtilsCompanion[i3]) {
                    zArr4[i3] = true;
                }
            }
            zArr3 = zArr4;
        }
        System.arraycopy(preloadTrackSelectionHolder2.FlutterError, 0, sampleStreamArr, 0, preloadTrackSelectionHolder2.FlutterError.length);
        System.arraycopy(zArr3, 0, zArr2, 0, zArr3.length);
        this.ColorUtilsCompanion = null;
        return jIsEnabledMessageCompanion;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void ColorUtilsCompanion(long j, boolean z) {
        this.IsEnabledMessage.ColorUtilsCompanion(j, z);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long ToggleMessageCompanion() {
        return this.IsEnabledMessage.ToggleMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessage(long j) {
        return this.IsEnabledMessage.IsEnabledMessage(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long FlutterError(long j, SeekParameters seekParameters) {
        return this.IsEnabledMessage.FlutterError(j, seekParameters);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        return this.IsEnabledMessage.ColorUtils();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        return this.IsEnabledMessage.IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        return this.IsEnabledMessage.FlutterError(loadingInfo);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        return this.IsEnabledMessage.A_();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(j);
    }

    static class PreloadTrackSelectionHolder {
        public final boolean[] ColorUtils;
        public final boolean[] ColorUtilsCompanion;
        public final SampleStream[] FlutterError;
        public final long IsEnabledMessage;
        public final ExoTrackSelection[] IsEnabledMessageCompanion;

        public PreloadTrackSelectionHolder(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
            this.IsEnabledMessageCompanion = exoTrackSelectionArr;
            this.ColorUtilsCompanion = zArr;
            this.FlutterError = sampleStreamArr;
            this.ColorUtils = zArr2;
            this.IsEnabledMessage = j;
        }
    }
}
