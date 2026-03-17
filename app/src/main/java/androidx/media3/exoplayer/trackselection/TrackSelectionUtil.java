package androidx.media3.exoplayer.trackselection;

import android.os.SystemClock;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.MappingTrackSelector;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class TrackSelectionUtil {

    public interface AdaptiveTrackSelectionFactory {
        ExoTrackSelection IsEnabledMessage(ExoTrackSelection.Definition definition);
    }

    private TrackSelectionUtil() {
    }

    public static ExoTrackSelection[] IsEnabledMessage(ExoTrackSelection.Definition[] definitionArr, AdaptiveTrackSelectionFactory adaptiveTrackSelectionFactory) {
        ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
        boolean z = false;
        for (int i = 0; i < definitionArr.length; i++) {
            ExoTrackSelection.Definition definition = definitionArr[i];
            if (definition != null) {
                if (definition.ColorUtilsCompanion.length > 1 && !z) {
                    exoTrackSelectionArr[i] = adaptiveTrackSelectionFactory.IsEnabledMessage(definition);
                    z = true;
                } else {
                    exoTrackSelectionArr[i] = new FixedTrackSelection(definition.FlutterError, definition.ColorUtilsCompanion[0], definition.ColorUtils);
                }
            }
        }
        return exoTrackSelectionArr;
    }

    public static LoadErrorHandlingPolicy.FallbackOptions IsEnabledMessage(ExoTrackSelection exoTrackSelection) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iMessages_gKt = exoTrackSelection.Messages_gKt();
        int i = 0;
        for (int i2 = 0; i2 < iMessages_gKt; i2++) {
            if (exoTrackSelection.IsEnabledMessage(i2, jElapsedRealtime)) {
                i++;
            }
        }
        return new LoadErrorHandlingPolicy.FallbackOptions(1, 0, iMessages_gKt, i);
    }

    public static Tracks FlutterError(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, TrackSelection[] trackSelectionArr) {
        boolean z;
        List[] listArr = new List[trackSelectionArr.length];
        for (int i = 0; i < trackSelectionArr.length; i++) {
            TrackSelection trackSelection = trackSelectionArr[i];
            listArr[i] = trackSelection != null ? ImmutableList.of(trackSelection) : ImmutableList.of();
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int i2 = 0; i2 < mappedTrackInfo.IsEnabledMessage; i2++) {
            TrackGroupArray trackGroupArray = mappedTrackInfo.ColorUtilsCompanion[i2];
            List list = listArr[i2];
            for (int i3 = 0; i3 < trackGroupArray.ColorUtilsCompanion; i3++) {
                TrackGroup trackGroup = trackGroupArray.ColorUtils.get(i3);
                int i4 = mappedTrackInfo.ColorUtilsCompanion[i2].ColorUtils.get(i3).IsEnabledMessage;
                int[] iArr = new int[i4];
                int i5 = 0;
                for (int i6 = 0; i6 < i4; i6++) {
                    if (RendererCapabilities.CC.ColorUtils(mappedTrackInfo.IsEnabledMessageCompanion[i2][i3][i6]) == 4) {
                        iArr[i5] = i6;
                        i5++;
                    }
                }
                int[] iArrCopyOf = Arrays.copyOf(iArr, i5);
                int iMin = 16;
                String str = null;
                int i7 = 0;
                boolean z2 = false;
                int i8 = 0;
                while (i7 < iArrCopyOf.length) {
                    String str2 = mappedTrackInfo.ColorUtilsCompanion[i2].ColorUtils.get(i3).IsEnabledMessageCompanion[iArrCopyOf[i7]].MediaBrowserCompatApi21Impl;
                    if (i8 == 0) {
                        str = str2;
                    } else {
                        z2 |= !Util.IsEnabledMessageCompanion(str, str2);
                    }
                    iMin = Math.min(iMin, RendererCapabilities.CC.IsEnabledMessageCompanion(mappedTrackInfo.IsEnabledMessageCompanion[i2][i3][i7]));
                    i7++;
                    i8++;
                }
                if (z2) {
                    iMin = Math.min(iMin, mappedTrackInfo.FlutterError[i2]);
                }
                boolean z3 = iMin != 0;
                int[] iArr2 = new int[trackGroup.IsEnabledMessage];
                boolean[] zArr = new boolean[trackGroup.IsEnabledMessage];
                for (int i9 = 0; i9 < trackGroup.IsEnabledMessage; i9++) {
                    iArr2[i9] = RendererCapabilities.CC.ColorUtils(mappedTrackInfo.IsEnabledMessageCompanion[i2][i3][i9]);
                    int i10 = 0;
                    while (true) {
                        if (i10 >= list.size()) {
                            z = false;
                            break;
                        }
                        TrackSelection trackSelection2 = (TrackSelection) list.get(i10);
                        if (trackSelection2.ToggleMessageCompanion().equals(trackGroup) && trackSelection2.ColorUtilsCompanion(i9) != -1) {
                            z = true;
                            break;
                        }
                        i10++;
                    }
                    zArr[i9] = z;
                }
                builder.add(new Tracks.Group(trackGroup, z3, iArr2, zArr));
            }
        }
        TrackGroupArray trackGroupArray2 = mappedTrackInfo.WakelockPlusApiCompanion;
        for (int i11 = 0; i11 < trackGroupArray2.ColorUtilsCompanion; i11++) {
            TrackGroup trackGroup2 = trackGroupArray2.ColorUtils.get(i11);
            int[] iArr3 = new int[trackGroup2.IsEnabledMessage];
            Arrays.fill(iArr3, 0);
            builder.add(new Tracks.Group(trackGroup2, false, iArr3, new boolean[trackGroup2.IsEnabledMessage]));
        }
        return new Tracks(builder.build());
    }
}
