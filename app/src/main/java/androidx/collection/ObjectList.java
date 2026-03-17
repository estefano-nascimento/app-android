package androidx.collection;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0082\u0001\u0001\u0017"}, d2 = {"Landroidx/collection/ObjectList;", "E", "", "", "p0", "<init>", "(I)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "ColorUtilsCompanion", "(Ljava/lang/Object;)I", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "", "ColorUtils", "[Ljava/lang/Object;", "IsEnabledMessageCompanion", "Landroidx/collection/MutableObjectList;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ObjectList<E> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public Object[] IsEnabledMessageCompanion;
    public int FlutterError;

    private ObjectList(int i) {
        Object[] objArr;
        if (i != 0) {
            objArr = new Object[i];
        } else {
            objArr = ObjectListKt.IsEnabledMessage;
        }
        this.IsEnabledMessageCompanion = objArr;
    }

    public boolean equals(Object p0) {
        if (p0 instanceof ObjectList) {
            ObjectList objectList = (ObjectList) p0;
            int i = objectList.FlutterError;
            int i2 = this.FlutterError;
            if (i == i2) {
                Object[] objArr = this.IsEnabledMessageCompanion;
                Object[] objArr2 = objectList.IsEnabledMessageCompanion;
                IntRange intRangeUntil = RangesKt.until(0, i2);
                int first = intRangeUntil.getFirst();
                int last = intRangeUntil.getLast();
                if (first > last) {
                    return true;
                }
                while (Intrinsics.areEqual(objArr[first], objArr2[first])) {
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
        Function1 function1 = new Function1<E, CharSequence>(this) { // from class: androidx.collection.ObjectList.toString.1
            final /* synthetic */ ObjectList<E> ColorUtils;

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(E e) {
                if (e == this.ColorUtils) {
                    return "(this)";
                }
                return String.valueOf(e);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.ColorUtils = this;
            }
        };
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str, "");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str);
        Object[] objArr = this.IsEnabledMessageCompanion;
        int i = this.FlutterError;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                sb.append((CharSequence) str);
                break;
            }
            Object obj = objArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) str);
                break;
            }
            if (i2 != 0) {
                sb.append((CharSequence) str);
            }
            sb.append((CharSequence) function1.invoke(obj));
            i2++;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public final int ColorUtilsCompanion(E p0) {
        int i = 0;
        if (p0 == null) {
            Object[] objArr = this.IsEnabledMessageCompanion;
            int i2 = this.FlutterError;
            while (i < i2) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        Object[] objArr2 = this.IsEnabledMessageCompanion;
        int i3 = this.FlutterError;
        while (i < i3) {
            if (p0.equals(objArr2[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public int hashCode() {
        Object[] objArr = this.IsEnabledMessageCompanion;
        int i = this.FlutterError;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public /* synthetic */ ObjectList(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }
}
