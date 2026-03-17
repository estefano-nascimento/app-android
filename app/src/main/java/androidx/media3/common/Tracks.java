package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Booleans;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class Tracks {
    public static final Tracks FlutterError = new Tracks(ImmutableList.of());
    private static final String IsEnabledMessageCompanion = Util.WakelockPlusApi(0);
    public final ImmutableList<Group> ColorUtilsCompanion;

    public static final class Group {
        final boolean IsEnabledMessageCompanion;
        public final int Messages_gKt;
        public final int[] ToggleMessage;
        public final boolean[] WakelockPlusApi;
        public final TrackGroup WakelockPlusApiCompanion;
        static final String ColorUtils = Util.WakelockPlusApi(0);
        static final String FlutterError = Util.WakelockPlusApi(1);
        static final String ColorUtilsCompanion = Util.WakelockPlusApi(3);
        static final String IsEnabledMessage = Util.WakelockPlusApi(4);

        public Group(TrackGroup trackGroup, boolean z, int[] iArr, boolean[] zArr) {
            int i = trackGroup.IsEnabledMessage;
            this.Messages_gKt = i;
            Assertions.ColorUtilsCompanion(i == iArr.length && i == zArr.length);
            this.WakelockPlusApiCompanion = trackGroup;
            this.IsEnabledMessageCompanion = z && i > 1;
            this.ToggleMessage = (int[]) iArr.clone();
            this.WakelockPlusApi = (boolean[]) zArr.clone();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Group group = (Group) obj;
            return this.IsEnabledMessageCompanion == group.IsEnabledMessageCompanion && this.WakelockPlusApiCompanion.equals(group.WakelockPlusApiCompanion) && Arrays.equals(this.ToggleMessage, group.ToggleMessage) && Arrays.equals(this.WakelockPlusApi, group.WakelockPlusApi);
        }

        public final int hashCode() {
            int iHashCode = this.WakelockPlusApiCompanion.hashCode();
            boolean z = this.IsEnabledMessageCompanion;
            return (((((iHashCode * 31) + (z ? 1 : 0)) * 31) + Arrays.hashCode(this.ToggleMessage)) * 31) + Arrays.hashCode(this.WakelockPlusApi);
        }

        public static Group IsEnabledMessage(Bundle bundle) {
            TrackGroup trackGroupIsEnabledMessageCompanion = TrackGroup.IsEnabledMessageCompanion((Bundle) Assertions.FlutterError(bundle.getBundle(ColorUtils)));
            return new Group(trackGroupIsEnabledMessageCompanion, bundle.getBoolean(IsEnabledMessage, false), (int[]) MoreObjects.firstNonNull(bundle.getIntArray(FlutterError), new int[trackGroupIsEnabledMessageCompanion.IsEnabledMessage]), (boolean[]) MoreObjects.firstNonNull(bundle.getBooleanArray(ColorUtilsCompanion), new boolean[trackGroupIsEnabledMessageCompanion.IsEnabledMessage]));
        }
    }

    public Tracks(List<Group> list) {
        this.ColorUtilsCompanion = ImmutableList.copyOf((Collection) list);
    }

    public final boolean IsEnabledMessageCompanion(int i) {
        for (int i2 = 0; i2 < this.ColorUtilsCompanion.size(); i2++) {
            Group group = this.ColorUtilsCompanion.get(i2);
            if (Booleans.contains(group.WakelockPlusApi, true) && group.WakelockPlusApiCompanion.ColorUtils == i) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.ColorUtilsCompanion.equals(((Tracks) obj).ColorUtilsCompanion);
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion.hashCode();
    }
}
