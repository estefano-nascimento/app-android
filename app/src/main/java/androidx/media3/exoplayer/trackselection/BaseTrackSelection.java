package androidx.media3.exoplayer.trackselection;

import android.os.SystemClock;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.chunk.Chunk;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseTrackSelection implements ExoTrackSelection {
    private final Format[] ColorUtils;
    protected final int[] ColorUtilsCompanion;
    protected final TrackGroup FlutterError;
    protected final int IsEnabledMessage;
    private final long[] IsEnabledMessageCompanion;
    private final int ToggleMessage;
    private int WakelockPlusApi;

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public void ColorUtilsCompanion(float f) {
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public void IsEnabledMessage() {
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public void IsEnabledMessageCompanion() {
    }

    public BaseTrackSelection(TrackGroup trackGroup, int... iArr) {
        this(trackGroup, iArr, 0);
    }

    public BaseTrackSelection(TrackGroup trackGroup, int[] iArr, int i) {
        Assertions.FlutterError(iArr.length > 0);
        this.ToggleMessage = i;
        this.FlutterError = (TrackGroup) Assertions.FlutterError(trackGroup);
        int length = iArr.length;
        this.IsEnabledMessage = length;
        this.ColorUtils = new Format[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.ColorUtils[i2] = trackGroup.IsEnabledMessageCompanion[iArr[i2]];
        }
        Arrays.sort(this.ColorUtils, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.BaseTrackSelection$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return BaseTrackSelection.ColorUtils((Format) obj, (Format) obj2);
            }
        });
        this.ColorUtilsCompanion = new int[this.IsEnabledMessage];
        int i3 = 0;
        while (true) {
            int i4 = this.IsEnabledMessage;
            if (i3 < i4) {
                int[] iArr2 = this.ColorUtilsCompanion;
                Format format = this.ColorUtils[i3];
                int i5 = 0;
                while (true) {
                    Format[] formatArr = trackGroup.IsEnabledMessageCompanion;
                    if (i5 >= formatArr.length) {
                        i5 = -1;
                        break;
                    } else if (format == formatArr[i5]) {
                        break;
                    } else {
                        i5++;
                    }
                }
                iArr2[i3] = i5;
                i3++;
            } else {
                this.IsEnabledMessageCompanion = new long[i4];
                return;
            }
        }
    }

    static /* synthetic */ int ColorUtils(Format format, Format format2) {
        return format2.IEngagementSignalsCallbackStubProxy - format.IEngagementSignalsCallbackStubProxy;
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    public final int Messages_gKt() {
        return this.ColorUtilsCompanion.length;
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    public final Format FlutterError(int i) {
        return this.ColorUtils[i];
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    public final int ColorUtils(int i) {
        return this.ColorUtilsCompanion[i];
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    public final int IsEnabledMessageCompanion(Format format) {
        for (int i = 0; i < this.IsEnabledMessage; i++) {
            if (this.ColorUtils[i] == format) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    public final int ColorUtilsCompanion(int i) {
        for (int i2 = 0; i2 < this.IsEnabledMessage; i2++) {
            if (this.ColorUtilsCompanion[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final Format WakelockPlusApiCompanion() {
        return this.ColorUtils[FlutterError()];
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final int WakelockPlusApi() {
        return this.ColorUtilsCompanion[FlutterError()];
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public int IsEnabledMessageCompanion(long j, List<? extends MediaChunk> list) {
        return list.size();
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final boolean IsEnabledMessageCompanion(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.IsEnabledMessageCompanion[i] > jElapsedRealtime;
        int i2 = 0;
        while (i2 < this.IsEnabledMessage && !z) {
            z = i2 != i && this.IsEnabledMessageCompanion[i2] <= jElapsedRealtime;
            i2++;
        }
        if (!z) {
            return false;
        }
        long[] jArr = this.IsEnabledMessageCompanion;
        jArr[i] = Math.max(jArr[i], Util.IsEnabledMessageCompanion(jElapsedRealtime, j));
        return true;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final boolean IsEnabledMessage(int i, long j) {
        return this.IsEnabledMessageCompanion[i] > j;
    }

    public int hashCode() {
        if (this.WakelockPlusApi == 0) {
            this.WakelockPlusApi = (System.identityHashCode(this.FlutterError) * 31) + Arrays.hashCode(this.ColorUtilsCompanion);
        }
        return this.WakelockPlusApi;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseTrackSelection baseTrackSelection = (BaseTrackSelection) obj;
        return this.FlutterError.equals(baseTrackSelection.FlutterError) && Arrays.equals(this.ColorUtilsCompanion, baseTrackSelection.ColorUtilsCompanion);
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final /* synthetic */ boolean ColorUtils(long j, Chunk chunk, List list) {
        return ExoTrackSelection.CC.ColorUtilsCompanion();
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        ExoTrackSelection.CC.ColorUtils();
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final /* synthetic */ void FlutterError(boolean z) {
        ExoTrackSelection.CC.IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final /* synthetic */ void WakelockPlusApiCodec() {
        ExoTrackSelection.CC.FlutterError();
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    public final TrackGroup ToggleMessageCompanion() {
        return this.FlutterError;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public /* synthetic */ long ToggleMessage() {
        return ExoTrackSelection.CC.IsEnabledMessageCompanion();
    }
}
