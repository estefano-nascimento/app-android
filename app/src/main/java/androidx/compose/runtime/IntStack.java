package androidx.compose.runtime;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/runtime/IntStack;", "", "<init>", "()V", "", "p0", "", "FlutterError", "(I)V", "", "ColorUtilsCompanion", "[I", "IsEnabledMessageCompanion", "ColorUtils", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IntStack {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int[] IsEnabledMessageCompanion = new int[10];

    public final void FlutterError(int p0) {
        int i = this.ColorUtilsCompanion;
        int[] iArr = this.IsEnabledMessageCompanion;
        if (i >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "");
            this.IsEnabledMessageCompanion = iArrCopyOf;
        }
        int[] iArr2 = this.IsEnabledMessageCompanion;
        int i2 = this.ColorUtilsCompanion;
        this.ColorUtilsCompanion = i2 + 1;
        iArr2[i2] = p0;
    }
}
