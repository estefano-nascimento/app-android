package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class IntervalListKt {
    public static final /* synthetic */ int IsEnabledMessage(MutableVector mutableVector, int i) {
        int i2 = mutableVector.ColorUtils - 1;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = ((i2 - i3) / 2) + i3;
            int colorUtils = ((IntervalList.Interval) mutableVector.IsEnabledMessage[i4]).getColorUtils();
            if (colorUtils == i) {
                return i4;
            }
            if (colorUtils < i) {
                i3 = i4 + 1;
                if (i < ((IntervalList.Interval) mutableVector.IsEnabledMessage[i3]).getColorUtils()) {
                    return i4;
                }
            } else {
                i2 = i4 - 1;
            }
        }
        return i3;
    }
}
