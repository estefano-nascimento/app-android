package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010)\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\t\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0007J\u001d\u0010\u0012\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0007J\u001d\u0010\u0017\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u0017\u0010\nJ\u001d\u0010\u0018\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u0018\u0010\nR\u001e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00198\u0001@BX\u0080\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR*\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8\u0001@BX\u0080\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u001e\u0010 \u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u001f8\u0001@BX\u0080\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\"R\u001c\u0010#\u001a\u00020\u00198\u0017@WX\u0096\f¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010%"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;", "E", "Lkotlin/collections/AbstractMutableSet;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet$Builder;", "p0", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "addAll", "(Ljava/util/Collection;)Z", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSet;", "FlutterError", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSet;", "", "clear", "()V", "contains", "containsAll", "", "iterator", "()Ljava/util/Iterator;", ProductAction.ACTION_REMOVE, "removeAll", "retainAll", "", "IsEnabledMessageCompanion", "I", "ColorUtils", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "ColorUtilsCompanion", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSet;", "IsEnabledMessage", "getSize", "()I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersistentHashSetBuilder<E> extends AbstractMutableSet<E> implements PersistentSet.Builder<E> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    TrieNode<E> FlutterError;
    MutabilityOwnership ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private PersistentHashSet<E> IsEnabledMessageCompanion;
    int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int ColorUtils;

    private PersistentHashSet<E> FlutterError() {
        PersistentHashSet<E> persistentHashSet;
        if (this.FlutterError == this.IsEnabledMessageCompanion.IsEnabledMessageCompanion()) {
            persistentHashSet = this.IsEnabledMessageCompanion;
        } else {
            this.ColorUtilsCompanion = new MutabilityOwnership();
            persistentHashSet = new PersistentHashSet<>(this.FlutterError, size());
        }
        this.IsEnabledMessageCompanion = persistentHashSet;
        return persistentHashSet;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object p0) {
        return this.FlutterError.FlutterError(p0 != null ? p0.hashCode() : 0, p0, 0);
    }

    @Override // kotlin.collections.AbstractMutableSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(E e) {
        int size = size();
        this.FlutterError = this.FlutterError.ColorUtilsCompanion(e != null ? e.hashCode() : 0, e, 0, this);
        return size != size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection<? extends E> p0) {
        PersistentHashSet<E> persistentHashSetFlutterError = p0 instanceof PersistentHashSet ? (PersistentHashSet) p0 : null;
        if (persistentHashSetFlutterError == null) {
            PersistentHashSetBuilder persistentHashSetBuilder = p0 instanceof PersistentHashSetBuilder ? (PersistentHashSetBuilder) p0 : null;
            persistentHashSetFlutterError = persistentHashSetBuilder != null ? persistentHashSetBuilder.FlutterError() : null;
        }
        if (persistentHashSetFlutterError != null) {
            DeltaCounter deltaCounter = new DeltaCounter(0, 1, null);
            int size = size();
            TrieNode<E> trieNodeColorUtils = this.FlutterError.ColorUtils(persistentHashSetFlutterError.IsEnabledMessageCompanion(), 0, deltaCounter, this);
            int size2 = (p0.size() + size) - deltaCounter.ColorUtilsCompanion;
            if (size != size2) {
                this.FlutterError = trieNodeColorUtils;
                this.IsEnabledMessage = size2;
                this.ColorUtils++;
            }
            return size != size();
        }
        return super.addAll(p0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection<? extends Object> p0) {
        PersistentHashSet<E> persistentHashSetFlutterError = p0 instanceof PersistentHashSet ? (PersistentHashSet) p0 : null;
        if (persistentHashSetFlutterError == null) {
            PersistentHashSetBuilder persistentHashSetBuilder = p0 instanceof PersistentHashSetBuilder ? (PersistentHashSetBuilder) p0 : null;
            persistentHashSetFlutterError = persistentHashSetBuilder != null ? persistentHashSetBuilder.FlutterError() : null;
        }
        if (persistentHashSetFlutterError != null) {
            DeltaCounter deltaCounter = new DeltaCounter(0, 1, null);
            int size = size();
            Object objFlutterError = this.FlutterError.FlutterError((TrieNode) persistentHashSetFlutterError.IsEnabledMessageCompanion(), 0, deltaCounter, (PersistentHashSetBuilder<?>) this);
            int i = deltaCounter.ColorUtilsCompanion;
            if (i == 0) {
                clear();
            } else if (i != size) {
                Intrinsics.checkNotNull(objFlutterError, "");
                this.FlutterError = (TrieNode) objFlutterError;
                this.IsEnabledMessage = i;
                this.ColorUtils++;
            }
            return size != size();
        }
        return super.retainAll(p0);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection<? extends Object> p0) {
        PersistentHashSet<E> persistentHashSetFlutterError = p0 instanceof PersistentHashSet ? (PersistentHashSet) p0 : null;
        if (persistentHashSetFlutterError == null) {
            PersistentHashSetBuilder persistentHashSetBuilder = p0 instanceof PersistentHashSetBuilder ? (PersistentHashSetBuilder) p0 : null;
            persistentHashSetFlutterError = persistentHashSetBuilder != null ? persistentHashSetBuilder.FlutterError() : null;
        }
        if (persistentHashSetFlutterError != null) {
            DeltaCounter deltaCounter = new DeltaCounter(0, 1, null);
            int size = size();
            Object objIsEnabledMessage = this.FlutterError.IsEnabledMessage((TrieNode) persistentHashSetFlutterError.IsEnabledMessageCompanion(), 0, deltaCounter, (PersistentHashSetBuilder<?>) this);
            int i = size - deltaCounter.ColorUtilsCompanion;
            if (i == 0) {
                clear();
            } else if (i != size) {
                Intrinsics.checkNotNull(objIsEnabledMessage, "");
                this.FlutterError = (TrieNode) objIsEnabledMessage;
                this.IsEnabledMessage = i;
                this.ColorUtils++;
            }
            return size != size();
        }
        return super.removeAll(p0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<? extends Object> p0) {
        if (p0 instanceof PersistentHashSet) {
            return this.FlutterError.IsEnabledMessage(((PersistentHashSet) p0).IsEnabledMessageCompanion(), 0);
        }
        if (p0 instanceof PersistentHashSetBuilder) {
            return this.FlutterError.IsEnabledMessage(((PersistentHashSetBuilder) p0).FlutterError, 0);
        }
        return super.containsAll(p0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int size = size();
        this.FlutterError = this.FlutterError.FlutterError(obj != null ? obj.hashCode() : 0, obj, 0, (PersistentHashSetBuilder<?>) this);
        return size != size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        TrieNode.Companion companion = TrieNode.INSTANCE;
        TrieNode<E> trieNodeIsEnabledMessageCompanion = TrieNode.Companion.IsEnabledMessageCompanion();
        Intrinsics.checkNotNull(trieNodeIsEnabledMessageCompanion, "");
        this.FlutterError = trieNodeIsEnabledMessageCompanion;
        this.IsEnabledMessage = 0;
        this.ColorUtils++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        return new PersistentHashSetMutableIterator(this);
    }

    @Override // kotlin.collections.AbstractMutableSet
    /* JADX INFO: renamed from: getSize, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
