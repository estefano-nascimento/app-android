package androidx.compose.ui.text.caches;

import com.tencent.youtu.sdkkitframework.common.WeJson;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0012\u0010\u000eJ\u001f\u0010\u0012\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00048\u0004@\u0004X\u0084\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0016\u0010\u0012\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u001e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d"}, d2 = {"Landroidx/compose/ui/text/caches/SimpleArrayMap;", "K", "V", "", "", "p0", "<init>", "(I)V", "", "equals", "(Ljava/lang/Object;)Z", "IsEnabledMessage", "(Ljava/lang/Object;)Ljava/lang/Object;", "hashCode", "()I", "p1", "IsEnabledMessageCompanion", "(Ljava/lang/Object;I)I", "FlutterError", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "I", "ColorUtils", "", "[I", "", "ColorUtilsCompanion", "[Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SimpleArrayMap<K, V> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Object[] IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    protected int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int[] FlutterError;

    private int IsEnabledMessageCompanion(Object p0, int p1) {
        int i = this.ColorUtils;
        if (i == 0) {
            return -1;
        }
        int iFlutterError = ContainerHelpersKt.FlutterError(this.FlutterError, i, p1);
        if (iFlutterError < 0 || Intrinsics.areEqual(p0, this.IsEnabledMessageCompanion[iFlutterError << 1])) {
            return iFlutterError;
        }
        int i2 = iFlutterError + 1;
        while (i2 < i && this.FlutterError[i2] == p1) {
            if (Intrinsics.areEqual(p0, this.IsEnabledMessageCompanion[i2 << 1])) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iFlutterError - 1; i3 >= 0 && this.FlutterError[i3] == p1; i3--) {
            if (Intrinsics.areEqual(p0, this.IsEnabledMessageCompanion[i3 << 1])) {
                return i3;
            }
        }
        return ~i2;
    }

    private int FlutterError() {
        int i = this.ColorUtils;
        if (i == 0) {
            return -1;
        }
        int iFlutterError = ContainerHelpersKt.FlutterError(this.FlutterError, i, 0);
        if (iFlutterError < 0 || this.IsEnabledMessageCompanion[iFlutterError << 1] == null) {
            return iFlutterError;
        }
        int i2 = iFlutterError + 1;
        while (i2 < i && this.FlutterError[i2] == 0) {
            if (this.IsEnabledMessageCompanion[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iFlutterError - 1; i3 >= 0 && this.FlutterError[i3] == 0; i3--) {
            if (this.IsEnabledMessageCompanion[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    private SimpleArrayMap(int i) {
        if (i == 0) {
            this.FlutterError = ContainerHelpersKt.IsEnabledMessage;
            this.IsEnabledMessageCompanion = ContainerHelpersKt.ColorUtils;
        } else {
            this.FlutterError = new int[i];
            this.IsEnabledMessageCompanion = new Object[i << 1];
        }
        this.ColorUtils = 0;
    }

    public /* synthetic */ SimpleArrayMap(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public final V FlutterError(K p0, V p1) {
        int iHashCode;
        int iIsEnabledMessageCompanion;
        int i = this.ColorUtils;
        if (p0 == null) {
            iIsEnabledMessageCompanion = FlutterError();
            iHashCode = 0;
        } else {
            iHashCode = p0.hashCode();
            iIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0, iHashCode);
        }
        if (iIsEnabledMessageCompanion >= 0) {
            int i2 = (iIsEnabledMessageCompanion << 1) + 1;
            Object[] objArr = this.IsEnabledMessageCompanion;
            V v = (V) objArr[i2];
            objArr[i2] = p1;
            return v;
        }
        int i3 = ~iIsEnabledMessageCompanion;
        int[] iArr = this.FlutterError;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i4);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "");
            this.FlutterError = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.IsEnabledMessageCompanion, i4 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            this.IsEnabledMessageCompanion = objArrCopyOf;
            if (i != this.ColorUtils) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.FlutterError;
            int i5 = i3 + 1;
            ArraysKt.copyInto(iArr2, iArr2, i5, i3, i);
            Object[] objArr2 = this.IsEnabledMessageCompanion;
            ArraysKt.copyInto(objArr2, objArr2, i5 << 1, i3 << 1, this.ColorUtils << 1);
        }
        int i6 = this.ColorUtils;
        if (i == i6) {
            int[] iArr3 = this.FlutterError;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.IsEnabledMessageCompanion;
                int i7 = i3 << 1;
                objArr3[i7] = p0;
                objArr3[i7 + 1] = p1;
                this.ColorUtils = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        try {
            if (p0 instanceof SimpleArrayMap) {
                SimpleArrayMap simpleArrayMap = (SimpleArrayMap) p0;
                int i = this.ColorUtils;
                if (i != simpleArrayMap.ColorUtils) {
                    return false;
                }
                for (int i2 = 0; i2 < i; i2++) {
                    Object[] objArr = this.IsEnabledMessageCompanion;
                    int i3 = i2 << 1;
                    Object obj = objArr[i3];
                    Object obj2 = objArr[i3 + 1];
                    int iFlutterError = obj == null ? simpleArrayMap.FlutterError() : simpleArrayMap.IsEnabledMessageCompanion(obj, obj.hashCode());
                    Object obj3 = iFlutterError >= 0 ? simpleArrayMap.IsEnabledMessageCompanion[(iFlutterError << 1) + 1] : null;
                    if (obj2 == null) {
                        if (obj3 == null) {
                            if ((obj == null ? simpleArrayMap.FlutterError() : simpleArrayMap.IsEnabledMessageCompanion(obj, obj.hashCode())) >= 0) {
                            }
                        }
                        return false;
                    }
                    if (!Intrinsics.areEqual(obj2, obj3)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(p0 instanceof Map) || this.ColorUtils != ((Map) p0).size()) {
                return false;
            }
            int i4 = this.ColorUtils;
            for (int i5 = 0; i5 < i4; i5++) {
                Object[] objArr2 = this.IsEnabledMessageCompanion;
                int i6 = i5 << 1;
                Object obj4 = objArr2[i6];
                Object obj5 = objArr2[i6 + 1];
                Object obj6 = ((Map) p0).get(obj4);
                if (obj5 == null) {
                    if (obj6 != null || !((Map) p0).containsKey(obj4)) {
                        return false;
                    }
                } else if (!Intrinsics.areEqual(obj5, obj6)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.FlutterError;
        Object[] objArr = this.IsEnabledMessageCompanion;
        int i = this.ColorUtils;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final V IsEnabledMessage(K p0) {
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0, p0.hashCode());
        if (iIsEnabledMessageCompanion >= 0) {
            return (V) this.IsEnabledMessageCompanion[(iIsEnabledMessageCompanion << 1) + 1];
        }
        return null;
    }

    public final String toString() {
        int i = this.ColorUtils;
        if (i <= 0) {
            return WeJson.EMPTY_MAP;
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.ColorUtils;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            int i4 = i3 << 1;
            Object obj = this.IsEnabledMessageCompanion[i4];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.IsEnabledMessageCompanion[i4 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public SimpleArrayMap() {
        this(0, 1, null);
    }
}
