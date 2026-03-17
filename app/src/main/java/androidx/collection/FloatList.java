package androidx.collection;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0082\u0001\u0001\u0014"}, d2 = {"Landroidx/collection/FloatList;", "", "", "p0", "<init>", "(I)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "I", "", "ColorUtilsCompanion", "[F", "FlutterError", "Landroidx/collection/MutableFloatList;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class FloatList {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public float[] FlutterError;
    public int IsEnabledMessage;

    private FloatList(int i) {
        float[] fArrColorUtilsCompanion;
        if (i == 0) {
            fArrColorUtilsCompanion = FloatSetKt.ColorUtilsCompanion();
        } else {
            fArrColorUtilsCompanion = new float[i];
        }
        this.FlutterError = fArrColorUtilsCompanion;
    }

    public boolean equals(Object p0) {
        if (p0 instanceof FloatList) {
            FloatList floatList = (FloatList) p0;
            int i = floatList.IsEnabledMessage;
            int i2 = this.IsEnabledMessage;
            if (i == i2) {
                float[] fArr = this.FlutterError;
                float[] fArr2 = floatList.FlutterError;
                IntRange intRangeUntil = RangesKt.until(0, i2);
                int first = intRangeUntil.getFirst();
                int last = intRangeUntil.getLast();
                if (first > last) {
                    return true;
                }
                while (fArr[first] == fArr2[first]) {
                    if (first == last) {
                        return true;
                    }
                    first++;
                }
                return false;
            }
        }
        return false;
    }

    public String toString() {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str, "");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str);
        float[] fArr = this.FlutterError;
        int i = this.IsEnabledMessage;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                sb.append((CharSequence) str);
                break;
            }
            float f = fArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) str);
                break;
            }
            if (i2 != 0) {
                sb.append((CharSequence) str);
            }
            sb.append(f);
            i2++;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public int hashCode() {
        float[] fArr = this.FlutterError;
        int i = this.IsEnabledMessage;
        int iFloatToIntBits = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iFloatToIntBits += Float.floatToIntBits(fArr[i2]) * 31;
        }
        return iFloatToIntBits;
    }

    public /* synthetic */ FloatList(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }
}
