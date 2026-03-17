package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.ActualJvm_jvmKt;
import androidx.compose.runtime.WeakReference;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0007\u001a\u00020\r8\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\t8\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R$\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00140\u00138\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotWeakSet;", "", "T", "<init>", "()V", "p0", "", "ColorUtilsCompanion", "(Ljava/lang/Object;)Z", "", "p1", "ColorUtils", "(Ljava/lang/Object;I)I", "", "IsEnabledMessageCompanion", "[I", "IsEnabledMessage", "I", "FlutterError", "", "Landroidx/compose/runtime/WeakReference;", "[Landroidx/compose/runtime/WeakReference;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnapshotWeakSet<T> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int[] ColorUtilsCompanion = new int[16];

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    WeakReference<T>[] IsEnabledMessage = new WeakReference[16];

    public final boolean ColorUtilsCompanion(T p0) {
        int iColorUtils;
        int i = this.FlutterError;
        int iFlutterError = ActualJvm_jvmKt.FlutterError(p0);
        if (i > 0) {
            iColorUtils = ColorUtils(p0, iFlutterError);
            if (iColorUtils >= 0) {
                return false;
            }
        } else {
            iColorUtils = -1;
        }
        int i2 = -(iColorUtils + 1);
        WeakReference<T>[] weakReferenceArr = this.IsEnabledMessage;
        int length = weakReferenceArr.length;
        if (i == length) {
            int i3 = length * 2;
            WeakReference<T>[] weakReferenceArr2 = new WeakReference[i3];
            int[] iArr = new int[i3];
            int i4 = i2 + 1;
            ArraysKt.copyInto(weakReferenceArr, weakReferenceArr2, i4, i2, i);
            ArraysKt.copyInto$default(this.IsEnabledMessage, weakReferenceArr2, 0, 0, i2, 6, (Object) null);
            ArraysKt.copyInto(this.ColorUtilsCompanion, iArr, i4, i2, i);
            ArraysKt.copyInto$default(this.ColorUtilsCompanion, iArr, 0, 0, i2, 6, (Object) null);
            this.IsEnabledMessage = weakReferenceArr2;
            this.ColorUtilsCompanion = iArr;
        } else {
            int i5 = i2 + 1;
            ArraysKt.copyInto(weakReferenceArr, weakReferenceArr, i5, i2, i);
            int[] iArr2 = this.ColorUtilsCompanion;
            ArraysKt.copyInto(iArr2, iArr2, i5, i2, i);
        }
        this.IsEnabledMessage[i2] = new WeakReference<>(p0);
        this.ColorUtilsCompanion[i2] = iFlutterError;
        this.FlutterError++;
        return true;
    }

    private final int ColorUtils(T p0, int p1) {
        int i = this.FlutterError - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            int i4 = this.ColorUtilsCompanion[i3];
            if (i4 < p1) {
                i2 = i3 + 1;
            } else {
                if (i4 <= p1) {
                    WeakReference<T> weakReference = this.IsEnabledMessage[i3];
                    if (p0 == (weakReference != null ? weakReference.get() : null)) {
                        return i3;
                    }
                    for (int i5 = i3 - 1; i5 >= 0 && this.ColorUtilsCompanion[i5] == p1; i5--) {
                        WeakReference<T> weakReference2 = this.IsEnabledMessage[i5];
                        if ((weakReference2 != null ? weakReference2.get() : null) == p0) {
                            return i5;
                        }
                    }
                    int i6 = i3 + 1;
                    int i7 = this.FlutterError;
                    while (true) {
                        if (i6 >= i7) {
                            i6 = this.FlutterError;
                            break;
                        }
                        if (this.ColorUtilsCompanion[i6] != p1) {
                            break;
                        }
                        WeakReference<T> weakReference3 = this.IsEnabledMessage[i6];
                        if ((weakReference3 != null ? weakReference3.get() : null) == p0) {
                            return i6;
                        }
                        i6++;
                    }
                    return -(i6 + 1);
                }
                i = i3 - 1;
            }
        }
        return -(i2 + 1);
    }
}
