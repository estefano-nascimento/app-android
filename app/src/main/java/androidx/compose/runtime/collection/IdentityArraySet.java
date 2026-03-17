package androidx.compose.runtime.collection;

import androidx.compose.runtime.ActualJvm_jvmKt;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0005J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\tJ\u001d\u0010\u0010\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\tJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001e\u0010 \u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00128\u0017@RX\u0096\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR.\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010!2\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010!8\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\f\u0010\""}, d2 = {"Landroidx/compose/runtime/collection/IdentityArraySet;", "", "T", "", "<init>", "()V", "p0", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "", "IsEnabledMessageCompanion", "(Ljava/util/Collection;)V", "clear", "contains", "containsAll", "(Ljava/util/Collection;)Z", "", "FlutterError", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", ProductAction.ACTION_REMOVE, "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "I", "ColorUtils", "", "[Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IdentityArraySet<T> implements Set<T>, KMappedMarker {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public Object[] ColorUtilsCompanion = new Object[16];

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object p0) {
        return p0 != null && FlutterError(p0) >= 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(T t) {
        int iFlutterError;
        int colorUtils = getColorUtils();
        Object[] objArr = this.ColorUtilsCompanion;
        if (colorUtils > 0) {
            iFlutterError = FlutterError(t);
            if (iFlutterError >= 0) {
                return false;
            }
        } else {
            iFlutterError = -1;
        }
        int i = -(iFlutterError + 1);
        if (colorUtils == objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            ArraysKt.copyInto(objArr, objArr2, i + 1, i, colorUtils);
            ArraysKt.copyInto$default(objArr, objArr2, 0, 0, i, 6, (Object) null);
            this.ColorUtilsCompanion = objArr2;
        } else {
            ArraysKt.copyInto(objArr, objArr, i + 1, i, colorUtils);
        }
        this.ColorUtilsCompanion[i] = t;
        this.ColorUtils = getColorUtils() + 1;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        ArraysKt.fill$default(this.ColorUtilsCompanion, (Object) null, 0, 0, 6, (Object) null);
        this.ColorUtils = 0;
    }

    public final void IsEnabledMessageCompanion(Collection<? extends T> p0) {
        Object[] objArr;
        int i;
        Object obj;
        Object obj2;
        if (p0.isEmpty()) {
            return;
        }
        if (!(p0 instanceof IdentityArraySet)) {
            Iterator<? extends T> it = p0.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
            return;
        }
        Object[] objArr2 = this.ColorUtilsCompanion;
        IdentityArraySet identityArraySet = (IdentityArraySet) p0;
        Object[] objArr3 = identityArraySet.ColorUtilsCompanion;
        int colorUtils = getColorUtils();
        int colorUtils2 = identityArraySet.getColorUtils();
        int i2 = colorUtils + colorUtils2;
        boolean z = this.ColorUtilsCompanion.length < i2;
        boolean z2 = colorUtils == 0 || ActualJvm_jvmKt.FlutterError(objArr2[colorUtils + (-1)]) < ActualJvm_jvmKt.FlutterError(objArr3[0]);
        if (!z && z2) {
            ArraysKt.copyInto(objArr3, objArr2, colorUtils, 0, colorUtils2);
            this.ColorUtils = getColorUtils() + colorUtils2;
            return;
        }
        if (z) {
            objArr = new Object[colorUtils > colorUtils2 ? colorUtils * 2 : colorUtils2 * 2];
        } else {
            objArr = objArr2;
        }
        int i3 = colorUtils - 1;
        int i4 = colorUtils2 - 1;
        int i5 = i2 - 1;
        while (true) {
            if (i3 < 0 && i4 < 0) {
                break;
            }
            if (i3 < 0) {
                i = i4 - 1;
                obj = objArr3[i4];
            } else {
                if (i4 < 0) {
                    obj2 = objArr2[i3];
                } else {
                    obj2 = objArr2[i3];
                    Object obj3 = objArr3[i4];
                    int iFlutterError = ActualJvm_jvmKt.FlutterError(obj2);
                    int iFlutterError2 = ActualJvm_jvmKt.FlutterError(obj3);
                    if (iFlutterError <= iFlutterError2) {
                        if (iFlutterError >= iFlutterError2) {
                            if (obj2 != obj3) {
                                for (int i6 = i3 - 1; i6 >= 0; i6--) {
                                    Object obj4 = objArr2[i6];
                                    if (ActualJvm_jvmKt.FlutterError(obj4) != iFlutterError2) {
                                        break;
                                    }
                                    if (obj3 == obj4) {
                                        i4--;
                                        break;
                                    }
                                }
                            } else {
                                i3--;
                                i4--;
                                Object obj5 = obj2;
                                i = i4;
                                obj = obj5;
                            }
                        }
                        i = i4 - 1;
                        obj = obj3;
                    }
                }
                i3--;
                Object obj52 = obj2;
                i = i4;
                obj = obj52;
            }
            objArr[i5] = obj;
            i5--;
            i4 = i;
        }
        if (i5 >= 0) {
            ArraysKt.copyInto(objArr, objArr, 0, i5 + 1, i2);
        }
        int i7 = i2 - (i5 + 1);
        ArraysKt.fill(objArr, (Object) null, i7, i2);
        this.ColorUtilsCompanion = objArr;
        this.ColorUtils = i7;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return getColorUtils() == 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(T t) {
        if (t == null) {
            return false;
        }
        int iFlutterError = FlutterError(t);
        Object[] objArr = this.ColorUtilsCompanion;
        int colorUtils = getColorUtils();
        if (iFlutterError < 0) {
            return false;
        }
        int i = colorUtils - 1;
        if (iFlutterError < i) {
            ArraysKt.copyInto(objArr, objArr, iFlutterError, iFlutterError + 1, colorUtils);
        }
        objArr[i] = null;
        this.ColorUtils = getColorUtils() - 1;
        return true;
    }

    private final int FlutterError(Object p0) {
        int colorUtils = getColorUtils() - 1;
        int iFlutterError = ActualJvm_jvmKt.FlutterError(p0);
        Object[] objArr = this.ColorUtilsCompanion;
        int i = 0;
        while (i <= colorUtils) {
            int i2 = (i + colorUtils) >>> 1;
            Object obj = objArr[i2];
            int iFlutterError2 = ActualJvm_jvmKt.FlutterError(obj);
            if (iFlutterError2 < iFlutterError) {
                i = i2 + 1;
            } else if (iFlutterError2 > iFlutterError) {
                colorUtils = i2 - 1;
            } else {
                if (obj == p0) {
                    return i2;
                }
                Object[] objArr2 = this.ColorUtilsCompanion;
                int colorUtils2 = getColorUtils();
                for (int i3 = i2 - 1; i3 >= 0; i3--) {
                    Object obj2 = objArr2[i3];
                    if (obj2 == p0) {
                        return i3;
                    }
                    if (ActualJvm_jvmKt.FlutterError(obj2) != iFlutterError) {
                        break;
                    }
                }
                while (true) {
                    int i4 = i2 + 1;
                    if (i4 >= colorUtils2) {
                        return -(colorUtils2 + 1);
                    }
                    Object obj3 = objArr2[i4];
                    if (obj3 == p0) {
                        return i4;
                    }
                    if (ActualJvm_jvmKt.FlutterError(obj3) != iFlutterError) {
                        return -(i2 + 2);
                    }
                    i2 = i4;
                }
            }
        }
        return -(i + 1);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> p0) {
        Collection<? extends Object> collection = p0;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.collection.IdentityArraySet$iterator$1 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/runtime/collection/IdentityArraySet$iterator$1;", "", "", "hasNext", "()Z", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "", "FlutterError", "I", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        public int ColorUtils;
        final /* synthetic */ IdentityArraySet<T> IsEnabledMessageCompanion;

        AnonymousClass1(IdentityArraySet<T> identityArraySet) {
            this.IsEnabledMessageCompanion = identityArraySet;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.ColorUtils < this.IsEnabledMessageCompanion.getColorUtils();
        }

        @Override // java.util.Iterator
        public final T next() {
            Object[] objArr = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
            int i = this.ColorUtils;
            this.ColorUtils = i + 1;
            T t = (T) objArr[i];
            Intrinsics.checkNotNull(t, "");
            return t;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return new AnonymousClass1(this);
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.collection.IdentityArraySet$toString$1 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "p0", "", "ColorUtils", "(Ljava/lang/Object;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class C02981 extends Lambda implements Function1<T, CharSequence> {
        public static final C02981 IsEnabledMessage = ;

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtils */
        public final CharSequence invoke(T t) {
            return t.toString();
        }

        C02981() {
        }
    }

    public final String toString() {
        return CollectionsKt.joinToString$default(this, null, "[", "]", 0, null, C02981.IsEnabledMessage, 25, null);
    }

    @Override // java.util.Set, java.util.Collection
    /* JADX INFO: renamed from: size, reason: from getter */
    public final /* bridge */ int getColorUtils() {
        return this.ColorUtils;
    }

    @Override // java.util.Set, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
