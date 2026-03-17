package androidx.media3.exoplayer.source;

import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.chunk.Chunk;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class MergingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {
    private MediaPeriod.Callback ColorUtils;
    private SequenceableLoader FlutterError;
    final MediaPeriod[] IsEnabledMessageCompanion;
    private TrackGroupArray ToggleMessage;
    private final CompositeSequenceableLoaderFactory WakelockPlusApi;
    private final ArrayList<MediaPeriod> ColorUtilsCompanion = new ArrayList<>();
    private final HashMap<TrackGroup, TrackGroup> IsEnabledMessage = new HashMap<>();
    private final IdentityHashMap<SampleStream, Integer> ToggleMessageCompanion = new IdentityHashMap<>();
    private MediaPeriod[] Messages_gKt = new MediaPeriod[0];

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    public final /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
        ((MediaPeriod.Callback) Assertions.FlutterError(this.ColorUtils)).ColorUtilsCompanion(this);
    }

    public MergingMediaPeriod(CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, long[] jArr, MediaPeriod... mediaPeriodArr) {
        this.WakelockPlusApi = compositeSequenceableLoaderFactory;
        this.IsEnabledMessageCompanion = mediaPeriodArr;
        this.FlutterError = compositeSequenceableLoaderFactory.FlutterError();
        for (int i = 0; i < mediaPeriodArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.IsEnabledMessageCompanion[i] = new TimeOffsetMediaPeriod(mediaPeriodArr[i], j);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
        this.ColorUtils = callback;
        Collections.addAll(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
        for (MediaPeriod mediaPeriod : this.IsEnabledMessageCompanion) {
            mediaPeriod.IsEnabledMessage(this, j);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessageCompanion() throws IOException {
        for (MediaPeriod mediaPeriod : this.IsEnabledMessageCompanion) {
            mediaPeriod.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray FlutterError() {
        return (TrackGroupArray) Assertions.FlutterError(this.ToggleMessage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        Integer num;
        int[] iArr = new int[exoTrackSelectionArr.length];
        int[] iArr2 = new int[exoTrackSelectionArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= exoTrackSelectionArr.length) {
                break;
            }
            SampleStream sampleStream = sampleStreamArr[i2];
            num = sampleStream != null ? this.ToggleMessageCompanion.get(sampleStream) : null;
            iArr[i2] = num == null ? -1 : num.intValue();
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i2];
            if (exoTrackSelection != null) {
                TrackGroup trackGroupToggleMessageCompanion = exoTrackSelection.ToggleMessageCompanion();
                iArr2[i2] = Integer.parseInt(trackGroupToggleMessageCompanion.ColorUtilsCompanion.substring(0, trackGroupToggleMessageCompanion.ColorUtilsCompanion.indexOf(Global.COLON)));
            } else {
                iArr2[i2] = -1;
            }
            i2++;
        }
        this.ToggleMessageCompanion.clear();
        int length = exoTrackSelectionArr.length;
        SampleStream[] sampleStreamArr2 = new SampleStream[length];
        SampleStream[] sampleStreamArr3 = new SampleStream[exoTrackSelectionArr.length];
        Object[] objArr = new ExoTrackSelection[exoTrackSelectionArr.length];
        ArrayList arrayList = new ArrayList(this.IsEnabledMessageCompanion.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.IsEnabledMessageCompanion.length) {
            for (int i4 = i; i4 < exoTrackSelectionArr.length; i4++) {
                sampleStreamArr3[i4] = iArr[i4] == i3 ? sampleStreamArr[i4] : num;
                if (iArr2[i4] == i3) {
                    ExoTrackSelection exoTrackSelection2 = (ExoTrackSelection) Assertions.FlutterError(exoTrackSelectionArr[i4]);
                    objArr[i4] = new ForwardingTrackSelection(exoTrackSelection2, (TrackGroup) Assertions.FlutterError(this.IsEnabledMessage.get(exoTrackSelection2.ToggleMessageCompanion())));
                } else {
                    objArr[i4] = num;
                }
            }
            int i5 = i3;
            ArrayList arrayList2 = arrayList;
            Object[] objArr2 = objArr;
            long jIsEnabledMessageCompanion = this.IsEnabledMessageCompanion[i3].IsEnabledMessageCompanion(objArr, zArr, sampleStreamArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jIsEnabledMessageCompanion;
            } else if (jIsEnabledMessageCompanion != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < exoTrackSelectionArr.length; i6++) {
                if (iArr2[i6] == i5) {
                    SampleStream sampleStream2 = (SampleStream) Assertions.FlutterError(sampleStreamArr3[i6]);
                    sampleStreamArr2[i6] = sampleStreamArr3[i6];
                    this.ToggleMessageCompanion.put(sampleStream2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    Assertions.FlutterError(sampleStreamArr3[i6] == 0);
                }
            }
            if (z) {
                arrayList2.add(this.IsEnabledMessageCompanion[i5]);
            }
            i3 = i5 + 1;
            arrayList = arrayList2;
            objArr = objArr2;
            i = 0;
            num = null;
        }
        int i7 = i;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(sampleStreamArr2, i7, sampleStreamArr, i7, length);
        this.Messages_gKt = (MediaPeriod[]) arrayList3.toArray(new MediaPeriod[i7]);
        this.FlutterError = this.WakelockPlusApi.ColorUtilsCompanion(arrayList3, Lists.transform(arrayList3, new Function() { // from class: androidx.media3.exoplayer.source.MergingMediaPeriod$$ExternalSyntheticLambda0
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return ImmutableList.copyOf((Collection) Lists.transform(((MediaPeriod) obj).FlutterError().ColorUtils, new TrackGroupArray$$ExternalSyntheticLambda0()));
            }
        }));
        return j2;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void ColorUtilsCompanion(long j, boolean z) {
        for (MediaPeriod mediaPeriod : this.Messages_gKt) {
            mediaPeriod.ColorUtilsCompanion(j, z);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
        this.FlutterError.IsEnabledMessageCompanion(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        if (!this.ColorUtilsCompanion.isEmpty()) {
            int size = this.ColorUtilsCompanion.size();
            for (int i = 0; i < size; i++) {
                this.ColorUtilsCompanion.get(i).FlutterError(loadingInfo);
            }
            return false;
        }
        return this.FlutterError.FlutterError(loadingInfo);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        return this.FlutterError.A_();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        return this.FlutterError.IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long ToggleMessageCompanion() {
        long j = -9223372036854775807L;
        for (MediaPeriod mediaPeriod : this.Messages_gKt) {
            long jToggleMessageCompanion = mediaPeriod.ToggleMessageCompanion();
            if (jToggleMessageCompanion == C.TIME_UNSET) {
                if (j != C.TIME_UNSET && mediaPeriod.IsEnabledMessage(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == C.TIME_UNSET) {
                for (MediaPeriod mediaPeriod2 : this.Messages_gKt) {
                    if (mediaPeriod2 == mediaPeriod) {
                        break;
                    }
                    if (mediaPeriod2.IsEnabledMessage(jToggleMessageCompanion) != jToggleMessageCompanion) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = jToggleMessageCompanion;
            } else if (jToggleMessageCompanion != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        return this.FlutterError.ColorUtils();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessage(long j) {
        long jIsEnabledMessage = this.Messages_gKt[0].IsEnabledMessage(j);
        int i = 1;
        while (true) {
            MediaPeriod[] mediaPeriodArr = this.Messages_gKt;
            if (i >= mediaPeriodArr.length) {
                return jIsEnabledMessage;
            }
            if (mediaPeriodArr[i].IsEnabledMessage(jIsEnabledMessage) != jIsEnabledMessage) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long FlutterError(long j, SeekParameters seekParameters) {
        MediaPeriod[] mediaPeriodArr = this.Messages_gKt;
        return (mediaPeriodArr.length > 0 ? mediaPeriodArr[0] : this.IsEnabledMessageCompanion[0]).FlutterError(j, seekParameters);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    public final void ColorUtilsCompanion(MediaPeriod mediaPeriod) {
        this.ColorUtilsCompanion.remove(mediaPeriod);
        if (!this.ColorUtilsCompanion.isEmpty()) {
            return;
        }
        int i = 0;
        for (MediaPeriod mediaPeriod2 : this.IsEnabledMessageCompanion) {
            i += mediaPeriod2.FlutterError().ColorUtilsCompanion;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[i];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            MediaPeriod[] mediaPeriodArr = this.IsEnabledMessageCompanion;
            if (i2 < mediaPeriodArr.length) {
                TrackGroupArray trackGroupArrayFlutterError = mediaPeriodArr[i2].FlutterError();
                int i4 = trackGroupArrayFlutterError.ColorUtilsCompanion;
                int i5 = 0;
                while (i5 < i4) {
                    TrackGroup trackGroup = trackGroupArrayFlutterError.ColorUtils.get(i5);
                    Format[] formatArr = new Format[trackGroup.IsEnabledMessage];
                    for (int i6 = 0; i6 < trackGroup.IsEnabledMessage; i6++) {
                        Format format = trackGroup.IsEnabledMessageCompanion[i6];
                        Format.Builder builder = new Format.Builder(format, (byte) 0);
                        StringBuilder sb = new StringBuilder();
                        sb.append(i2);
                        sb.append(Global.COLON);
                        sb.append(format.ITrustedWebActivityServiceStub == null ? "" : format.ITrustedWebActivityServiceStub);
                        builder.WakelockPlusApiCompanioncodec2 = sb.toString();
                        formatArr[i6] = new Format(builder, (byte) 0);
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i2);
                    sb2.append(Global.COLON);
                    sb2.append(trackGroup.ColorUtilsCompanion);
                    TrackGroup trackGroup2 = new TrackGroup(sb2.toString(), formatArr);
                    this.IsEnabledMessage.put(trackGroup2, trackGroup);
                    trackGroupArr[i3] = trackGroup2;
                    i5++;
                    i3++;
                }
                i2++;
            } else {
                this.ToggleMessage = new TrackGroupArray(trackGroupArr);
                ((MediaPeriod.Callback) Assertions.FlutterError(this.ColorUtils)).ColorUtilsCompanion((MediaPeriod) this);
                return;
            }
        }
    }

    static final class ForwardingTrackSelection implements ExoTrackSelection {
        private final TrackGroup ColorUtils;
        private final ExoTrackSelection IsEnabledMessageCompanion;

        public ForwardingTrackSelection(ExoTrackSelection exoTrackSelection, TrackGroup trackGroup) {
            this.IsEnabledMessageCompanion = exoTrackSelection;
            this.ColorUtils = trackGroup;
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        public final int Messages_gKt() {
            return this.IsEnabledMessageCompanion.Messages_gKt();
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        public final Format FlutterError(int i) {
            TrackGroup trackGroup = this.ColorUtils;
            return trackGroup.IsEnabledMessageCompanion[this.IsEnabledMessageCompanion.ColorUtils(i)];
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        public final int ColorUtils(int i) {
            return this.IsEnabledMessageCompanion.ColorUtils(i);
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        public final int IsEnabledMessageCompanion(Format format) {
            ExoTrackSelection exoTrackSelection = this.IsEnabledMessageCompanion;
            TrackGroup trackGroup = this.ColorUtils;
            int i = 0;
            while (true) {
                Format[] formatArr = trackGroup.IsEnabledMessageCompanion;
                if (i >= formatArr.length) {
                    i = -1;
                    break;
                }
                if (format == formatArr[i]) {
                    break;
                }
                i++;
            }
            return exoTrackSelection.ColorUtilsCompanion(i);
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        public final int ColorUtilsCompanion(int i) {
            return this.IsEnabledMessageCompanion.ColorUtilsCompanion(i);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final void IsEnabledMessage() {
            this.IsEnabledMessageCompanion.IsEnabledMessage();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final void IsEnabledMessageCompanion() {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final Format WakelockPlusApiCompanion() {
            TrackGroup trackGroup = this.ColorUtils;
            return trackGroup.IsEnabledMessageCompanion[this.IsEnabledMessageCompanion.WakelockPlusApi()];
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final int WakelockPlusApi() {
            return this.IsEnabledMessageCompanion.WakelockPlusApi();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final int FlutterError() {
            return this.IsEnabledMessageCompanion.FlutterError();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final int ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final Object ColorUtils() {
            return this.IsEnabledMessageCompanion.ColorUtils();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final void ColorUtilsCompanion(float f) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(f);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final void WakelockPlusApiCodec() {
            this.IsEnabledMessageCompanion.WakelockPlusApiCodec();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
            this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final void FlutterError(boolean z) {
            this.IsEnabledMessageCompanion.FlutterError(z);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final void IsEnabledMessageCompanion(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(j, j2, j3, list, mediaChunkIteratorArr);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final int IsEnabledMessageCompanion(long j, List<? extends MediaChunk> list) {
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(j, list);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final boolean ColorUtils(long j, Chunk chunk, List<? extends MediaChunk> list) {
            return this.IsEnabledMessageCompanion.ColorUtils(j, chunk, list);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final boolean IsEnabledMessageCompanion(int i, long j) {
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(i, j);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final boolean IsEnabledMessage(int i, long j) {
            return this.IsEnabledMessageCompanion.IsEnabledMessage(i, j);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final long ToggleMessage() {
            return this.IsEnabledMessageCompanion.ToggleMessage();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForwardingTrackSelection)) {
                return false;
            }
            ForwardingTrackSelection forwardingTrackSelection = (ForwardingTrackSelection) obj;
            return this.IsEnabledMessageCompanion.equals(forwardingTrackSelection.IsEnabledMessageCompanion) && this.ColorUtils.equals(forwardingTrackSelection.ColorUtils);
        }

        public final int hashCode() {
            return ((this.ColorUtils.hashCode() + 527) * 31) + this.IsEnabledMessageCompanion.hashCode();
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        public final TrackGroup ToggleMessageCompanion() {
            return this.ColorUtils;
        }
    }
}
