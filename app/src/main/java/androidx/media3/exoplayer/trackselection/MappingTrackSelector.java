package androidx.media3.exoplayer.trackselection;

import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.RendererConfiguration;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MappingTrackSelector extends TrackSelector {
    public MappedTrackInfo IsEnabledMessage;

    protected abstract Pair<RendererConfiguration[], ExoTrackSelection[]> IsEnabledMessageCompanion(MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2) throws ExoPlaybackException;

    public static final class MappedTrackInfo {
        final int[] ColorUtils;
        final TrackGroupArray[] ColorUtilsCompanion;
        final int[] FlutterError;
        final int IsEnabledMessage;
        final int[][][] IsEnabledMessageCompanion;
        private final String[] WakelockPlusApi;
        final TrackGroupArray WakelockPlusApiCompanion;

        /* JADX INFO: loaded from: classes2.dex */
        @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface RendererSupport {
        }

        MappedTrackInfo(String[] strArr, int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.WakelockPlusApi = strArr;
            this.ColorUtils = iArr;
            this.ColorUtilsCompanion = trackGroupArrayArr;
            this.IsEnabledMessageCompanion = iArr3;
            this.FlutterError = iArr2;
            this.WakelockPlusApiCompanion = trackGroupArray;
            this.IsEnabledMessage = iArr.length;
        }
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    public final void IsEnabledMessage(Object obj) {
        this.IsEnabledMessage = (MappedTrackInfo) obj;
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    public final TrackSelectorResult ColorUtilsCompanion(RendererCapabilities[] rendererCapabilitiesArr, TrackGroupArray trackGroupArray, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) throws ExoPlaybackException {
        int[] iArr;
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        boolean z = true;
        int[] iArr2 = new int[rendererCapabilitiesArr.length + 1];
        int length = rendererCapabilitiesArr.length + 1;
        TrackGroup[][] trackGroupArr = new TrackGroup[length][];
        int[][][] iArr3 = new int[rendererCapabilitiesArr.length + 1][][];
        for (int i = 0; i < length; i++) {
            trackGroupArr[i] = new TrackGroup[trackGroupArray2.ColorUtilsCompanion];
            iArr3[i] = new int[trackGroupArray2.ColorUtilsCompanion][];
        }
        int length2 = rendererCapabilitiesArr.length;
        int[] iArr4 = new int[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            iArr4[i2] = rendererCapabilitiesArr[i2].IEngagementSignalsCallbackStub();
        }
        int i3 = 0;
        while (i3 < trackGroupArray2.ColorUtilsCompanion) {
            TrackGroup trackGroup = trackGroupArray2.ColorUtils.get(i3);
            boolean z2 = trackGroup.ColorUtils == 5 ? z : false;
            int length3 = rendererCapabilitiesArr.length;
            boolean z3 = z;
            int i4 = 0;
            for (int i5 = 0; i5 < rendererCapabilitiesArr.length; i5++) {
                RendererCapabilities rendererCapabilities = rendererCapabilitiesArr[i5];
                int iMax = 0;
                for (int i6 = 0; i6 < trackGroup.IsEnabledMessage; i6++) {
                    iMax = Math.max(iMax, RendererCapabilities.CC.ColorUtils(rendererCapabilities.IsEnabledMessage(trackGroup.IsEnabledMessageCompanion[i6])));
                }
                boolean z4 = iArr2[i5] == 0;
                if (iMax > i4 || (iMax == i4 && z2 && !z3 && z4)) {
                    z3 = z4;
                    i4 = iMax;
                    length3 = i5;
                }
            }
            if (length3 == rendererCapabilitiesArr.length) {
                iArr = new int[trackGroup.IsEnabledMessage];
            } else {
                RendererCapabilities rendererCapabilities2 = rendererCapabilitiesArr[length3];
                int[] iArr5 = new int[trackGroup.IsEnabledMessage];
                for (int i7 = 0; i7 < trackGroup.IsEnabledMessage; i7++) {
                    iArr5[i7] = rendererCapabilities2.IsEnabledMessage(trackGroup.IsEnabledMessageCompanion[i7]);
                }
                iArr = iArr5;
            }
            int i8 = iArr2[length3];
            trackGroupArr[length3][i8] = trackGroup;
            iArr3[length3][i8] = iArr;
            iArr2[length3] = i8 + 1;
            i3++;
            z = true;
            trackGroupArray2 = trackGroupArray;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[rendererCapabilitiesArr.length];
        String[] strArr = new String[rendererCapabilitiesArr.length];
        int[] iArr6 = new int[rendererCapabilitiesArr.length];
        for (int i9 = 0; i9 < rendererCapabilitiesArr.length; i9++) {
            int i10 = iArr2[i9];
            trackGroupArrayArr[i9] = new TrackGroupArray((TrackGroup[]) Util.IsEnabledMessage(trackGroupArr[i9], i10));
            iArr3[i9] = (int[][]) Util.IsEnabledMessage(iArr3[i9], i10);
            strArr[i9] = rendererCapabilitiesArr[i9].IPostMessageService();
            iArr6[i9] = rendererCapabilitiesArr[i9].WakelockPlusApiCompanioncodec2();
        }
        MappedTrackInfo mappedTrackInfo = new MappedTrackInfo(strArr, iArr6, trackGroupArrayArr, iArr4, iArr3, new TrackGroupArray((TrackGroup[]) Util.IsEnabledMessage(trackGroupArr[rendererCapabilitiesArr.length], iArr2[rendererCapabilitiesArr.length])));
        Pair<RendererConfiguration[], ExoTrackSelection[]> pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(mappedTrackInfo, iArr3, iArr4);
        return new TrackSelectorResult((RendererConfiguration[]) pairIsEnabledMessageCompanion.first, (ExoTrackSelection[]) pairIsEnabledMessageCompanion.second, TrackSelectionUtil.FlutterError(mappedTrackInfo, (TrackSelection[]) pairIsEnabledMessageCompanion.second), mappedTrackInfo);
    }
}
