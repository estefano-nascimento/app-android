package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.Multimap;
import com.google.common.collect.MultimapBuilder;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AdaptiveTrackSelection extends BaseTrackSelection {
    private final long ArtificialStackFrames;
    private final float ColorUtils;
    private float CoroutineDebuggingKt;
    private int ICustomTabsCallbackDefault;
    private final ImmutableList<AdaptationCheckpoint> IsEnabledMessageCompanion;
    private long Messages_gKt;
    private final Clock ToggleMessage;
    private final BandwidthMeter ToggleMessageCompanion;
    private final float WakelockPlusApi;
    private final int WakelockPlusApiCodec;
    private MediaChunk WakelockPlusApiCompanion;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long WakelockPlusApiCompanioncodec2;
    private final long _BOUNDARY;
    private int _CREATION;

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final Object ColorUtils() {
        return null;
    }

    public static class Factory implements ExoTrackSelection.Factory {
        private final int ColorUtils;
        private final float ColorUtilsCompanion;
        private final int FlutterError;
        private final Clock IsEnabledMessage;
        private final float IsEnabledMessageCompanion;
        private final int Messages_gKt;
        private final int ToggleMessage;
        private final int ToggleMessageCompanion;

        public Factory() {
            this((byte) 0);
        }

        private Factory(byte b) {
            this(10000, 25000, 25000, 0.7f, Clock.ColorUtilsCompanion);
        }

        private Factory(int i, int i2, int i3, float f, Clock clock) {
            this.Messages_gKt = 10000;
            this.FlutterError = 25000;
            this.ToggleMessageCompanion = 25000;
            this.ToggleMessage = com.appsamurai.storyly.exoplayer2.core.trackselection.AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD;
            this.ColorUtils = com.appsamurai.storyly.exoplayer2.core.trackselection.AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD;
            this.ColorUtilsCompanion = 0.7f;
            this.IsEnabledMessageCompanion = 0.75f;
            this.IsEnabledMessage = clock;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection.Factory
        public final ExoTrackSelection[] IsEnabledMessageCompanion(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter) {
            ExoTrackSelection adaptiveTrackSelection;
            ImmutableList immutableListColorUtilsCompanion = AdaptiveTrackSelection.ColorUtilsCompanion(definitionArr);
            ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
            for (int i = 0; i < definitionArr.length; i++) {
                ExoTrackSelection.Definition definition = definitionArr[i];
                if (definition != null && definition.ColorUtilsCompanion.length != 0) {
                    if (definition.ColorUtilsCompanion.length == 1) {
                        adaptiveTrackSelection = new FixedTrackSelection(definition.FlutterError, definition.ColorUtilsCompanion[0], definition.ColorUtils);
                    } else {
                        adaptiveTrackSelection = new AdaptiveTrackSelection(definition.FlutterError, definition.ColorUtilsCompanion, definition.ColorUtils, bandwidthMeter, this.Messages_gKt, this.FlutterError, this.ToggleMessageCompanion, this.ToggleMessage, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, (ImmutableList) immutableListColorUtilsCompanion.get(i), this.IsEnabledMessage);
                    }
                    exoTrackSelectionArr[i] = adaptiveTrackSelection;
                }
            }
            return exoTrackSelectionArr;
        }
    }

    protected AdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, int i, BandwidthMeter bandwidthMeter, long j, long j2, long j3, int i2, int i3, float f, float f2, List<AdaptationCheckpoint> list, Clock clock) {
        BandwidthMeter bandwidthMeter2;
        long j4;
        super(trackGroup, iArr, i);
        if (j3 < j) {
            Log.ColorUtils("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            bandwidthMeter2 = bandwidthMeter;
            j4 = j;
        } else {
            bandwidthMeter2 = bandwidthMeter;
            j4 = j3;
        }
        this.ToggleMessageCompanion = bandwidthMeter2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j * 1000;
        this.ArtificialStackFrames = j2 * 1000;
        this._BOUNDARY = j4 * 1000;
        this.WakelockPlusApiCodec = i2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        this.ColorUtils = f;
        this.WakelockPlusApi = f2;
        this.IsEnabledMessageCompanion = ImmutableList.copyOf((Collection) list);
        this.ToggleMessage = clock;
        this.CoroutineDebuggingKt = 1.0f;
        this._CREATION = 0;
        this.Messages_gKt = C.TIME_UNSET;
        this.WakelockPlusApiCompanioncodec2 = -2147483647L;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(long r7, long r9, long r11, java.util.List<? extends androidx.media3.exoplayer.source.chunk.MediaChunk> r13, androidx.media3.exoplayer.source.chunk.MediaChunkIterator[] r14) {
        /*
            r6 = this;
            androidx.media3.common.util.Clock r7 = r6.ToggleMessage
            long r7 = r7.FlutterError()
            int r0 = r6.ICustomTabsCallbackDefault
            int r1 = r14.length
            if (r0 >= r1) goto L21
            r0 = r14[r0]
            boolean r0 = r0.IsEnabledMessageCompanion()
            if (r0 == 0) goto L21
            int r0 = r6.ICustomTabsCallbackDefault
            r14 = r14[r0]
            long r0 = r14.IsEnabledMessage()
            long r2 = r14.ColorUtilsCompanion()
        L1f:
            long r0 = r0 - r2
            goto L3d
        L21:
            int r0 = r14.length
            r1 = 0
        L23:
            if (r1 >= r0) goto L39
            r2 = r14[r1]
            boolean r3 = r2.IsEnabledMessageCompanion()
            if (r3 == 0) goto L36
            long r0 = r2.IsEnabledMessage()
            long r2 = r2.ColorUtilsCompanion()
            goto L1f
        L36:
            int r1 = r1 + 1
            goto L23
        L39:
            long r0 = ColorUtilsCompanion(r13)
        L3d:
            int r14 = r6._CREATION
            if (r14 != 0) goto L4b
            r9 = 1
            r6._CREATION = r9
            int r7 = r6.IsEnabledMessageCompanion(r7, r0)
            r6.ICustomTabsCallbackDefault = r7
            return
        L4b:
            int r2 = r6.ICustomTabsCallbackDefault
            boolean r3 = r13.isEmpty()
            r4 = -1
            if (r3 == 0) goto L56
            r3 = r4
            goto L62
        L56:
            java.lang.Object r3 = com.google.common.collect.Iterables.getLast(r13)
            androidx.media3.exoplayer.source.chunk.MediaChunk r3 = (androidx.media3.exoplayer.source.chunk.MediaChunk) r3
            androidx.media3.common.Format r3 = r3.ICustomTabsCallback
            int r3 = r6.IsEnabledMessageCompanion(r3)
        L62:
            if (r3 == r4) goto L6d
            java.lang.Object r13 = com.google.common.collect.Iterables.getLast(r13)
            androidx.media3.exoplayer.source.chunk.MediaChunk r13 = (androidx.media3.exoplayer.source.chunk.MediaChunk) r13
            int r14 = r13._CREATION
            r2 = r3
        L6d:
            int r13 = r6.IsEnabledMessageCompanion(r7, r0)
            if (r13 == r2) goto Lb4
            boolean r7 = r6.IsEnabledMessage(r2, r7)
            if (r7 != 0) goto Lb4
            androidx.media3.common.Format r7 = r6.FlutterError(r2)
            androidx.media3.common.Format r8 = r6.FlutterError(r13)
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r5 != 0) goto L8d
            long r11 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1
            goto L9d
        L8d:
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L92
            long r11 = r11 - r0
        L92:
            float r11 = (float) r11
            float r12 = r6.WakelockPlusApi
            float r11 = r11 * r12
            long r11 = (long) r11
            long r0 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1
            long r11 = java.lang.Math.min(r11, r0)
        L9d:
            int r0 = r8.IEngagementSignalsCallbackStubProxy
            int r1 = r7.IEngagementSignalsCallbackStubProxy
            if (r0 <= r1) goto La7
            int r11 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r11 < 0) goto Lb3
        La7:
            int r8 = r8.IEngagementSignalsCallbackStubProxy
            int r7 = r7.IEngagementSignalsCallbackStubProxy
            if (r8 >= r7) goto Lb4
            long r7 = r6.ArtificialStackFrames
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 < 0) goto Lb4
        Lb3:
            r13 = r2
        Lb4:
            if (r13 == r2) goto Lb7
            r14 = 3
        Lb7:
            r6._CREATION = r14
            r6.ICustomTabsCallbackDefault = r13
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection.IsEnabledMessageCompanion(long, long, long, java.util.List, androidx.media3.exoplayer.source.chunk.MediaChunkIterator[]):void");
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final int IsEnabledMessageCompanion(long j, List<? extends MediaChunk> list) {
        long jFlutterError = this.ToggleMessage.FlutterError();
        long j2 = this.Messages_gKt;
        if (j2 != C.TIME_UNSET && jFlutterError - j2 < 1000 && (list.isEmpty() || ((MediaChunk) Iterables.getLast(list)).equals(this.WakelockPlusApiCompanion))) {
            return list.size();
        }
        this.Messages_gKt = jFlutterError;
        this.WakelockPlusApiCompanion = list.isEmpty() ? null : (MediaChunk) Iterables.getLast(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jIsEnabledMessage = Util.IsEnabledMessage(list.get(size - 1).ArtificialStackFrames - j, this.CoroutineDebuggingKt);
        long j3 = this._BOUNDARY;
        if (jIsEnabledMessage < j3) {
            return size;
        }
        Format formatFlutterError = FlutterError(IsEnabledMessageCompanion(jFlutterError, ColorUtilsCompanion(list)));
        for (int i = 0; i < size; i++) {
            MediaChunk mediaChunk = list.get(i);
            Format format = mediaChunk.ICustomTabsCallback;
            if (Util.IsEnabledMessage(mediaChunk.ArtificialStackFrames - j, this.CoroutineDebuggingKt) >= j3 && format.IEngagementSignalsCallbackStubProxy < formatFlutterError.IEngagementSignalsCallbackStubProxy && format.INotificationSideChannel != -1 && format.INotificationSideChannel <= this.WakelockPlusApiCompanionExternalSyntheticLambda0 && format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal != -1 && format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal <= this.WakelockPlusApiCodec && format.INotificationSideChannel < formatFlutterError.INotificationSideChannel) {
                return i;
            }
        }
        return size;
    }

    private static long ColorUtilsCompanion(List<? extends MediaChunk> list) {
        if (list.isEmpty()) {
            return C.TIME_UNSET;
        }
        MediaChunk mediaChunk = (MediaChunk) Iterables.getLast(list);
        return (mediaChunk.ArtificialStackFrames == C.TIME_UNSET || mediaChunk.WakelockPlusApiCodec == C.TIME_UNSET) ? C.TIME_UNSET : mediaChunk.WakelockPlusApiCodec - mediaChunk.ArtificialStackFrames;
    }

    private static void IsEnabledMessageCompanion(List<ImmutableList.Builder<AdaptationCheckpoint>> list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            ImmutableList.Builder<AdaptationCheckpoint> builder = list.get(i);
            if (builder != null) {
                builder.add(new AdaptationCheckpoint(j, jArr[i]));
            }
        }
    }

    public static final class AdaptationCheckpoint {
        public final long ColorUtils;
        public final long IsEnabledMessageCompanion;

        public AdaptationCheckpoint(long j, long j2) {
            this.ColorUtils = j;
            this.IsEnabledMessageCompanion = j2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdaptationCheckpoint)) {
                return false;
            }
            AdaptationCheckpoint adaptationCheckpoint = (AdaptationCheckpoint) obj;
            return this.ColorUtils == adaptationCheckpoint.ColorUtils && this.IsEnabledMessageCompanion == adaptationCheckpoint.IsEnabledMessageCompanion;
        }

        public final int hashCode() {
            return (((int) this.ColorUtils) * 31) + ((int) this.IsEnabledMessageCompanion);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ ImmutableList ColorUtilsCompanion(ExoTrackSelection.Definition[] definitionArr) {
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= definitionArr.length) {
                break;
            }
            ExoTrackSelection.Definition definition = definitionArr[i4];
            if (definition != null && definition.ColorUtilsCompanion.length > 1) {
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.add(new AdaptationCheckpoint(0L, 0L));
                arrayList.add(builder);
            } else {
                arrayList.add(null);
            }
            i4++;
        }
        int length = definitionArr.length;
        long[][] jArr = new long[length][];
        for (int i5 = 0; i5 < definitionArr.length; i5++) {
            ExoTrackSelection.Definition definition2 = definitionArr[i5];
            if (definition2 == null) {
                jArr[i5] = new long[0];
            } else {
                jArr[i5] = new long[definition2.ColorUtilsCompanion.length];
                for (int i6 = 0; i6 < definition2.ColorUtilsCompanion.length; i6++) {
                    long j = definition2.FlutterError.IsEnabledMessageCompanion[definition2.ColorUtilsCompanion[i6]].IEngagementSignalsCallbackStubProxy;
                    long[] jArr2 = jArr[i5];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i6] = j;
                }
                Arrays.sort(jArr[i5]);
            }
        }
        int[] iArr = new int[length];
        long[] jArr3 = new long[length];
        for (int i7 = 0; i7 < length; i7++) {
            long[] jArr4 = jArr[i7];
            jArr3[i7] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        IsEnabledMessageCompanion(arrayList, jArr3);
        Multimap multimapBuild = MultimapBuilder.treeKeys().arrayListValues().build();
        int i8 = 0;
        while (i8 < length) {
            long[] jArr5 = jArr[i8];
            if (jArr5.length > i) {
                int length2 = jArr5.length;
                double[] dArr = new double[length2];
                int i9 = i3;
                while (true) {
                    long[] jArr6 = jArr[i8];
                    int length3 = jArr6.length;
                    double dLog = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    if (i9 >= length3) {
                        break;
                    }
                    int i10 = length;
                    long j2 = jArr6[i9];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i9] = dLog;
                    i9++;
                    length = i10;
                }
                i2 = length;
                int i11 = length2 - 1;
                double d = dArr[i11] - dArr[0];
                int i12 = 0;
                while (i12 < i11) {
                    double d2 = dArr[i12];
                    i12++;
                    multimapBuild.put(Double.valueOf(d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1.0d : (((d2 + dArr[i12]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i8));
                }
            } else {
                i2 = length;
            }
            i8++;
            length = i2;
            i3 = 0;
            i = 1;
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(multimapBuild.values());
        for (int i13 = 0; i13 < immutableListCopyOf.size(); i13++) {
            int iIntValue = ((Integer) immutableListCopyOf.get(i13)).intValue();
            int i14 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i14;
            jArr3[iIntValue] = jArr[iIntValue][i14];
            IsEnabledMessageCompanion(arrayList, jArr3);
        }
        for (int i15 = 0; i15 < definitionArr.length; i15++) {
            if (arrayList.get(i15) != null) {
                jArr3[i15] = jArr3[i15] * 2;
            }
        }
        IsEnabledMessageCompanion(arrayList, jArr3);
        ImmutableList.Builder builder2 = ImmutableList.builder();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            ImmutableList.Builder builder3 = (ImmutableList.Builder) arrayList.get(i16);
            builder2.add(builder3 == null ? ImmutableList.of() : builder3.build());
        }
        return builder2.build();
    }

    private int IsEnabledMessageCompanion(long j, long j2) {
        long jMax;
        long jFlutterError = this.ToggleMessageCompanion.FlutterError();
        this.WakelockPlusApiCompanioncodec2 = jFlutterError;
        long j3 = (long) (jFlutterError * this.ColorUtils);
        long jIsEnabledMessageCompanion = this.ToggleMessageCompanion.IsEnabledMessageCompanion();
        if (jIsEnabledMessageCompanion == C.TIME_UNSET || j2 == C.TIME_UNSET) {
            jMax = (long) (j3 / this.CoroutineDebuggingKt);
        } else {
            float f = j2;
            jMax = (long) ((j3 * Math.max((f / this.CoroutineDebuggingKt) - jIsEnabledMessageCompanion, 0.0f)) / f);
        }
        if (!this.IsEnabledMessageCompanion.isEmpty()) {
            int i = 1;
            while (i < this.IsEnabledMessageCompanion.size() - 1 && this.IsEnabledMessageCompanion.get(i).ColorUtils < jMax) {
                i++;
            }
            AdaptationCheckpoint adaptationCheckpoint = this.IsEnabledMessageCompanion.get(i - 1);
            AdaptationCheckpoint adaptationCheckpoint2 = this.IsEnabledMessageCompanion.get(i);
            jMax = ((long) (((jMax - adaptationCheckpoint.ColorUtils) / (adaptationCheckpoint2.ColorUtils - adaptationCheckpoint.ColorUtils)) * (adaptationCheckpoint2.IsEnabledMessageCompanion - adaptationCheckpoint.IsEnabledMessageCompanion))) + adaptationCheckpoint.IsEnabledMessageCompanion;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.IsEnabledMessage; i3++) {
            if (j == Long.MIN_VALUE || !IsEnabledMessage(i3, j)) {
                if (FlutterError(i3).IEngagementSignalsCallbackStubProxy <= jMax) {
                    return i3;
                }
                i2 = i3;
            }
        }
        return i2;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final void ColorUtilsCompanion(float f) {
        this.CoroutineDebuggingKt = f;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final int ColorUtilsCompanion() {
        return this._CREATION;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final int FlutterError() {
        return this.ICustomTabsCallbackDefault;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final long ToggleMessage() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final void IsEnabledMessage() {
        this.Messages_gKt = C.TIME_UNSET;
        this.WakelockPlusApiCompanion = null;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final void IsEnabledMessageCompanion() {
        this.WakelockPlusApiCompanion = null;
    }
}
