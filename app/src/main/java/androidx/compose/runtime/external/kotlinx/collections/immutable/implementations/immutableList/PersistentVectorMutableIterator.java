package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorMutableIterator;", "T", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractListIterator;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;", "p0", "", "p1", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;I)V", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)V", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "previous", ProductAction.ACTION_REMOVE, "()V", "ColorUtils", "set", "IsEnabledMessage", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;", "FlutterError", "I", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/TrieIterator;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/TrieIterator;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersistentVectorMutableIterator<T> extends AbstractListIterator<T> implements ListIterator<T>, KMutableListIterator {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PersistentVectorBuilder<T> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private TrieIterator<? extends T> ColorUtils;

    public PersistentVectorMutableIterator(PersistentVectorBuilder<T> persistentVectorBuilder, int i) {
        super(i, persistentVectorBuilder.size());
        this.FlutterError = persistentVectorBuilder;
        this.IsEnabledMessage = persistentVectorBuilder.ColorUtils();
        this.IsEnabledMessageCompanion = -1;
        IsEnabledMessage();
    }

    @Override // java.util.ListIterator
    public final T previous() {
        if (this.IsEnabledMessage != this.FlutterError.ColorUtils()) {
            throw new ConcurrentModificationException();
        }
        if (hasPrevious()) {
            this.IsEnabledMessageCompanion = getColorUtilsCompanion() - 1;
            TrieIterator<? extends T> trieIterator = this.ColorUtils;
            if (trieIterator != null) {
                if (getColorUtilsCompanion() <= trieIterator.getFlutterError()) {
                    FlutterError(getColorUtilsCompanion() - 1);
                    return trieIterator.previous();
                }
                Object[] objArr = this.FlutterError.ColorUtilsCompanion;
                FlutterError(getColorUtilsCompanion() - 1);
                return (T) objArr[getColorUtilsCompanion() - trieIterator.getFlutterError()];
            }
            Object[] objArr2 = this.FlutterError.ColorUtilsCompanion;
            FlutterError(getColorUtilsCompanion() - 1);
            return (T) objArr2[getColorUtilsCompanion()];
        }
        throw new NoSuchElementException();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public final T next() {
        if (this.IsEnabledMessage != this.FlutterError.ColorUtils()) {
            throw new ConcurrentModificationException();
        }
        if (hasNext()) {
            this.IsEnabledMessageCompanion = getColorUtilsCompanion();
            TrieIterator<? extends T> trieIterator = this.ColorUtils;
            if (trieIterator != null) {
                if (trieIterator.hasNext()) {
                    FlutterError(getColorUtilsCompanion() + 1);
                    return trieIterator.next();
                }
                Object[] objArr = this.FlutterError.ColorUtilsCompanion;
                int colorUtilsCompanion = getColorUtilsCompanion();
                FlutterError(colorUtilsCompanion + 1);
                return (T) objArr[colorUtilsCompanion - trieIterator.getFlutterError()];
            }
            Object[] objArr2 = this.FlutterError.ColorUtilsCompanion;
            int colorUtilsCompanion2 = getColorUtilsCompanion();
            FlutterError(colorUtilsCompanion2 + 1);
            return (T) objArr2[colorUtilsCompanion2];
        }
        throw new NoSuchElementException();
    }

    private final void ColorUtils() {
        ColorUtilsCompanion(this.FlutterError.size());
        this.IsEnabledMessage = this.FlutterError.ColorUtils();
        this.IsEnabledMessageCompanion = -1;
        IsEnabledMessage();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator
    public final void add(T p0) {
        if (this.IsEnabledMessage == this.FlutterError.ColorUtils()) {
            this.FlutterError.add(getColorUtilsCompanion(), p0);
            FlutterError(getColorUtilsCompanion() + 1);
            ColorUtils();
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        if (this.IsEnabledMessage == this.FlutterError.ColorUtils()) {
            int i = this.IsEnabledMessageCompanion;
            if (i != -1) {
                this.FlutterError.remove(i);
                if (this.IsEnabledMessageCompanion < getColorUtilsCompanion()) {
                    FlutterError(this.IsEnabledMessageCompanion);
                }
                ColorUtils();
                return;
            }
            throw new IllegalStateException();
        }
        throw new ConcurrentModificationException();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator
    public final void set(T p0) {
        if (this.IsEnabledMessage == this.FlutterError.ColorUtils()) {
            int i = this.IsEnabledMessageCompanion;
            if (i != -1) {
                this.FlutterError.set(i, p0);
                this.IsEnabledMessage = this.FlutterError.ColorUtils();
                IsEnabledMessage();
                return;
            }
            throw new IllegalStateException();
        }
        throw new ConcurrentModificationException();
    }

    private final void IsEnabledMessage() {
        Object[] objArr = this.FlutterError.IsEnabledMessageCompanion;
        if (objArr == null) {
            this.ColorUtils = null;
            return;
        }
        int iIsEnabledMessageCompanion = UtilsKt.IsEnabledMessageCompanion(this.FlutterError.size());
        int iCoerceAtMost = RangesKt.coerceAtMost(getColorUtilsCompanion(), iIsEnabledMessageCompanion);
        int i = (this.FlutterError.FlutterError / 5) + 1;
        TrieIterator<? extends T> trieIterator = this.ColorUtils;
        if (trieIterator == null) {
            this.ColorUtils = new TrieIterator<>(objArr, iCoerceAtMost, iIsEnabledMessageCompanion, i);
        } else {
            Intrinsics.checkNotNull(trieIterator);
            trieIterator.IsEnabledMessage(objArr, iCoerceAtMost, iIsEnabledMessageCompanion, i);
        }
    }
}
