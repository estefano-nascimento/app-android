package okio.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.SegmentedByteString;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lokio/SegmentedByteString;", "", "p0", "FlutterError", "(Lokio/SegmentedByteString;I)I"}, k = 2, mv = {1, 4, 1})
public final class SegmentedByteStringKt {
    public static final int FlutterError(SegmentedByteString segmentedByteString, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(segmentedByteString, "");
        int[] iArr = segmentedByteString.ColorUtilsCompanion;
        int i3 = i + 1;
        int length = segmentedByteString.IsEnabledMessageCompanion.length;
        Intrinsics.checkNotNullParameter(iArr, "");
        int i4 = length - 1;
        int i5 = 0;
        while (true) {
            if (i5 <= i4) {
                i2 = (i5 + i4) >>> 1;
                int i6 = iArr[i2];
                if (i6 >= i3) {
                    if (i6 <= i3) {
                        break;
                    }
                    i4 = i2 - 1;
                } else {
                    i5 = i2 + 1;
                }
            } else {
                i2 = (-i5) - 1;
                break;
            }
        }
        return i2 < 0 ? ~i2 : i2;
    }
}
