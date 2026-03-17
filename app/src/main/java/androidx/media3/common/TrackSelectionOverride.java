package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class TrackSelectionOverride {
    public final TrackGroup ColorUtils;
    public final ImmutableList<Integer> ColorUtilsCompanion;
    static final String IsEnabledMessageCompanion = Util.WakelockPlusApi(0);
    static final String FlutterError = Util.WakelockPlusApi(1);

    private TrackSelectionOverride(TrackGroup trackGroup, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= trackGroup.IsEnabledMessage)) {
            throw new IndexOutOfBoundsException();
        }
        this.ColorUtils = trackGroup;
        this.ColorUtilsCompanion = ImmutableList.copyOf((Collection) list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) obj;
        return this.ColorUtils.equals(trackSelectionOverride.ColorUtils) && this.ColorUtilsCompanion.equals(trackSelectionOverride.ColorUtilsCompanion);
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode() + (this.ColorUtilsCompanion.hashCode() * 31);
    }

    public static TrackSelectionOverride FlutterError(Bundle bundle) {
        return new TrackSelectionOverride(TrackGroup.IsEnabledMessageCompanion((Bundle) Assertions.FlutterError(bundle.getBundle(IsEnabledMessageCompanion))), Ints.asList((int[]) Assertions.FlutterError(bundle.getIntArray(FlutterError))));
    }
}
