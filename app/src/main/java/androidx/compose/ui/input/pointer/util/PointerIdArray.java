package androidx.compose.ui.input.pointer.util;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\n¢\u0006\u0004\b\t\u0010\u000bR\u0016\u0010\t\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n8\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/ui/input/pointer/util/PointerIdArray;", "", "<init>", "()V", "", "p0", "", "FlutterError", "(J)Z", "IsEnabledMessageCompanion", "", "(I)Z", "", "ColorUtils", "[J", "ColorUtilsCompanion", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PointerIdArray {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public long[] IsEnabledMessageCompanion = new long[2];
    public int ColorUtilsCompanion;

    public final boolean IsEnabledMessageCompanion(int p0) {
        int i = this.ColorUtilsCompanion;
        if (p0 >= i) {
            return false;
        }
        while (p0 < i - 1) {
            long[] jArr = this.IsEnabledMessageCompanion;
            int i2 = p0 + 1;
            jArr[p0] = jArr[i2];
            p0 = i2;
        }
        this.ColorUtilsCompanion--;
        return true;
    }

    public final boolean FlutterError(long p0) {
        if (IsEnabledMessageCompanion(p0)) {
            return false;
        }
        int i = this.ColorUtilsCompanion;
        long[] jArr = this.IsEnabledMessageCompanion;
        if (i >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i + 1, jArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "");
            this.IsEnabledMessageCompanion = jArrCopyOf;
        }
        this.IsEnabledMessageCompanion[i] = p0;
        if (i >= this.ColorUtilsCompanion) {
            this.ColorUtilsCompanion = i + 1;
        }
        return true;
    }

    public final boolean IsEnabledMessageCompanion(long p0) {
        int i = this.ColorUtilsCompanion;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.IsEnabledMessageCompanion[i2] == p0) {
                return true;
            }
        }
        return false;
    }
}
