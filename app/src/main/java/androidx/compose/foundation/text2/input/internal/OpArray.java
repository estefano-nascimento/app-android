package androidx.compose.foundation.text2.input.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0083@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u000f\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u000eR\u0014\u0010\f\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0088\u0001\u0014\u0092\u0001\u00020\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/OpArray;", "", "", "p0", "IsEnabledMessageCompanion", "()[I", "ColorUtilsCompanion", "([II)[I", "p1", "p2", "p3", "", "ColorUtils", "([IIIII)V", "([I)I", "FlutterError", "", "IsEnabledMessage", "[I", "Companion", "values"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class OpArray {
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int[] ColorUtils;

    public static int[] IsEnabledMessageCompanion() {
        return new int[30];
    }

    public static final int IsEnabledMessageCompanion(int[] iArr) {
        return iArr.length / 3;
    }

    public static final void ColorUtils(int[] iArr, int i, int i2, int i3, int i4) {
        int i5 = i * 3;
        iArr[i5] = i2;
        iArr[i5 + 1] = i3;
        iArr[i5 + 2] = i4;
    }

    public static final int[] ColorUtilsCompanion(int[] iArr, int i) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, i * 3);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "");
        return iArrCopyOf;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/OpArray$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof OpArray) && Intrinsics.areEqual(this.ColorUtils, ((OpArray) obj).ColorUtils);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.ColorUtils);
    }

    public final String toString() {
        int[] iArr = this.ColorUtils;
        StringBuilder sb = new StringBuilder("OpArray(values=");
        sb.append(Arrays.toString(iArr));
        sb.append(')');
        return sb.toString();
    }
}
