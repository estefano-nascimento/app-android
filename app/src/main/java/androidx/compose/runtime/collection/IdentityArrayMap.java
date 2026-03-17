package androidx.compose.runtime.collection;

import androidx.compose.runtime.ActualJvm_jvmKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0001H\u0086\u0002¢\u0006\u0004\b\f\u0010\rR.\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e2\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e8\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001e\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R.\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e2\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e8\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0010"}, d2 = {"Landroidx/compose/runtime/collection/IdentityArrayMap;", "", "Key", "Value", "", "p0", "<init>", "(I)V", "ColorUtilsCompanion", "(Ljava/lang/Object;)I", "p1", "", "IsEnabledMessageCompanion", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "IsEnabledMessage", "[Ljava/lang/Object;", "ColorUtils", "I", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IdentityArrayMap<Key, Value> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public Object[] FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public Object[] ColorUtils;

    private IdentityArrayMap(int i) {
        this.ColorUtils = new Object[i];
        this.FlutterError = new Object[i];
    }

    public /* synthetic */ IdentityArrayMap(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 16 : i);
    }

    public final void IsEnabledMessageCompanion(Key p0, Value p1) {
        Object[] objArr = this.ColorUtils;
        Object[] objArr2 = this.FlutterError;
        int i = this.IsEnabledMessageCompanion;
        int iColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (iColorUtilsCompanion >= 0) {
            objArr2[iColorUtilsCompanion] = p1;
            return;
        }
        int i2 = -(iColorUtilsCompanion + 1);
        boolean z = i == objArr.length;
        Object[] objArr3 = z ? new Object[i * 2] : objArr;
        int i3 = i2 + 1;
        ArraysKt.copyInto(objArr, objArr3, i3, i2, i);
        if (z) {
            ArraysKt.copyInto$default(objArr, objArr3, 0, 0, i2, 6, (Object) null);
        }
        objArr3[i2] = p0;
        this.ColorUtils = objArr3;
        Object[] objArr4 = z ? new Object[i * 2] : objArr2;
        ArraysKt.copyInto(objArr2, objArr4, i3, i2, i);
        if (z) {
            ArraysKt.copyInto$default(objArr2, objArr4, 0, 0, i2, 6, (Object) null);
        }
        objArr4[i2] = p1;
        this.FlutterError = objArr4;
        this.IsEnabledMessageCompanion++;
    }

    public final int ColorUtilsCompanion(Object p0) {
        int iFlutterError = ActualJvm_jvmKt.FlutterError(p0);
        int i = this.IsEnabledMessageCompanion - 1;
        Object[] objArr = this.ColorUtils;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            Object obj = objArr[i3];
            int iFlutterError2 = ActualJvm_jvmKt.FlutterError(obj);
            if (iFlutterError2 < iFlutterError) {
                i2 = i3 + 1;
            } else if (iFlutterError2 > iFlutterError) {
                i = i3 - 1;
            } else {
                if (p0 == obj) {
                    return i3;
                }
                Object[] objArr2 = this.ColorUtils;
                int i4 = this.IsEnabledMessageCompanion;
                for (int i5 = i3 - 1; i5 >= 0; i5--) {
                    Object obj2 = objArr2[i5];
                    if (obj2 == p0) {
                        return i5;
                    }
                    if (ActualJvm_jvmKt.FlutterError(obj2) != iFlutterError) {
                        break;
                    }
                }
                while (true) {
                    int i6 = i3 + 1;
                    if (i6 >= i4) {
                        return -(i4 + 1);
                    }
                    Object obj3 = objArr2[i6];
                    if (obj3 == p0) {
                        return i6;
                    }
                    if (ActualJvm_jvmKt.FlutterError(obj3) != iFlutterError) {
                        return -(i3 + 2);
                    }
                    i3 = i6;
                }
            }
        }
        return -(i2 + 1);
    }

    public IdentityArrayMap() {
        this(0, 1, null);
    }
}
