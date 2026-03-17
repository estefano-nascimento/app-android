package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010*\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 %*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001%B\u0017\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b\n\u0010\u0011J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\n\u0010\u0013J\u0018\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010 J%\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\u000fR\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u0014\u0010!\u001a\u00020\f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SmallPersistentVector;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractPersistentList;", "", "", "p0", "<init>", "([Ljava/lang/Object;)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "", "p1", "IsEnabledMessage", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "", "(Ljava/util/Collection;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList$Builder;", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList$Builder;", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "", "listIterator", "(I)Ljava/util/ListIterator;", "Lkotlin/Function1;", "", "ColorUtils", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "(I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "FlutterError", "[Ljava/lang/Object;", "getSize", "()I", "Companion_"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SmallPersistentVector<E> extends AbstractPersistentList<E> implements ImmutableList<E> {
    private final Object[] IsEnabledMessage;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ColorUtils = 8;
    private static final SmallPersistentVector FlutterError = new SmallPersistentVector(new Object[0]);

    public SmallPersistentVector(Object[] objArr) {
        this.IsEnabledMessage = objArr;
        int length = objArr.length;
        CommonFunctionsKt.IsEnabledMessage();
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.IsEnabledMessage.length;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList<E> IsEnabledMessageCompanion(E p0) {
        if (size() < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(this.IsEnabledMessage, size() + 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            objArrCopyOf[size()] = p0;
            return new SmallPersistentVector(objArrCopyOf);
        }
        return new PersistentVector(this.IsEnabledMessage, UtilsKt.IsEnabledMessage(p0), size() + 1, 0);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList<E> IsEnabledMessageCompanion(Collection<? extends E> p0) {
        if (size() + p0.size() <= 32) {
            Object[] objArrCopyOf = Arrays.copyOf(this.IsEnabledMessage, size() + p0.size());
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            int size = size();
            Iterator<? extends E> it = p0.iterator();
            while (it.hasNext()) {
                objArrCopyOf[size] = it.next();
                size++;
            }
            return new SmallPersistentVector(objArrCopyOf);
        }
        PersistentList.Builder<E> builderIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        builderIsEnabledMessageCompanion.addAll(p0);
        return builderIsEnabledMessageCompanion.IsEnabledMessage();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList<E> ColorUtils(Function1<? super E, Boolean> p0) {
        Object[] objArrCopyOf = this.IsEnabledMessage;
        int size = size();
        int size2 = size();
        boolean z = false;
        for (int i = 0; i < size2; i++) {
            Object obj = this.IsEnabledMessage[i];
            if (p0.invoke(obj).booleanValue()) {
                if (!z) {
                    Object[] objArr = this.IsEnabledMessage;
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
                    z = true;
                    size = i;
                }
            } else if (z) {
                objArrCopyOf[size] = obj;
                size++;
            }
        }
        if (size == size()) {
            return this;
        }
        if (size == 0) {
            return FlutterError;
        }
        return new SmallPersistentVector(ArraysKt.copyOfRange(objArrCopyOf, 0, size));
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList<E> IsEnabledMessage(int p0, E p1) {
        ListImplementation.FlutterError(p0, size());
        if (p0 == size()) {
            return IsEnabledMessageCompanion(p1);
        }
        if (size() >= 32) {
            Object[] objArr = this.IsEnabledMessage;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            ArraysKt.copyInto(this.IsEnabledMessage, objArrCopyOf, p0 + 1, p0, size() - 1);
            objArrCopyOf[p0] = p1;
            return new PersistentVector(objArrCopyOf, UtilsKt.IsEnabledMessage(this.IsEnabledMessage[31]), size() + 1, 0);
        }
        Object[] objArr2 = new Object[size() + 1];
        ArraysKt.copyInto$default(this.IsEnabledMessage, objArr2, 0, 0, p0, 6, (Object) null);
        ArraysKt.copyInto(this.IsEnabledMessage, objArr2, p0 + 1, p0, size());
        objArr2[p0] = p1;
        return new SmallPersistentVector(objArr2);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList<E> IsEnabledMessage(int p0) {
        ListImplementation.ColorUtilsCompanion(p0, size());
        if (size() == 1) {
            return FlutterError;
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.IsEnabledMessage, size() - 1);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        ArraysKt.copyInto(this.IsEnabledMessage, objArrCopyOf, p0, p0 + 1, size());
        return new SmallPersistentVector(objArrCopyOf);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList.Builder<E> IsEnabledMessageCompanion() {
        return new PersistentVectorBuilder(this, null, this.IsEnabledMessage, 0);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final int indexOf(Object p0) {
        return ArraysKt.indexOf(this.IsEnabledMessage, p0);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final int lastIndexOf(Object p0) {
        return ArraysKt.lastIndexOf(this.IsEnabledMessage, p0);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final ListIterator<E> listIterator(int p0) {
        ListImplementation.FlutterError(p0, size());
        return new BufferIterator(this.IsEnabledMessage, p0, size());
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final E get(int p0) {
        ListImplementation.ColorUtilsCompanion(p0, size());
        return (E) this.IsEnabledMessage[p0];
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList<E> FlutterError(int p0, E p1) {
        ListImplementation.ColorUtilsCompanion(p0, size());
        Object[] objArr = this.IsEnabledMessage;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        objArrCopyOf[p0] = p1;
        return new SmallPersistentVector(objArrCopyOf);
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SmallPersistentVector$Companion_;", "", "<init>", "()V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SmallPersistentVector;", "", "FlutterError", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SmallPersistentVector;", "ColorUtils", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SmallPersistentVector;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static SmallPersistentVector ColorUtils() {
            return SmallPersistentVector.FlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
