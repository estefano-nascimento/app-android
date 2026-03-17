package androidx.media3.exoplayer.source;

import android.os.Bundle;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class TrackGroupArray {
    public final ImmutableList<TrackGroup> ColorUtils;
    public final int ColorUtilsCompanion;
    private int FlutterError;
    public static final TrackGroupArray IsEnabledMessageCompanion = new TrackGroupArray(new TrackGroup[0]);
    public static final String IsEnabledMessage = Util.WakelockPlusApi(0);

    public TrackGroupArray(TrackGroup... trackGroupArr) {
        this.ColorUtils = ImmutableList.copyOf(trackGroupArr);
        this.ColorUtilsCompanion = trackGroupArr.length;
        int i = 0;
        while (i < this.ColorUtils.size()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.ColorUtils.size(); i3++) {
                if (this.ColorUtils.get(i).equals(this.ColorUtils.get(i3))) {
                    Log.ColorUtilsCompanion("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final int hashCode() {
        if (this.FlutterError == 0) {
            this.FlutterError = this.ColorUtils.hashCode();
        }
        return this.FlutterError;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackGroupArray trackGroupArray = (TrackGroupArray) obj;
        return this.ColorUtilsCompanion == trackGroupArray.ColorUtilsCompanion && this.ColorUtils.equals(trackGroupArray.ColorUtils);
    }

    public static TrackGroupArray ColorUtils(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(IsEnabledMessage);
        if (parcelableArrayList == null) {
            return new TrackGroupArray(new TrackGroup[0]);
        }
        return new TrackGroupArray((TrackGroup[]) BundleCollectionUtil.IsEnabledMessageCompanion(new Function() { // from class: androidx.media3.exoplayer.source.TrackGroupArray$$ExternalSyntheticLambda2
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return TrackGroup.IsEnabledMessageCompanion((Bundle) obj);
            }
        }, parcelableArrayList).toArray(new TrackGroup[0]));
    }
}
