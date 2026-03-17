package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.AbstractSet;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\n\b\u0000\u0018\u0000 \u001c*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001cB\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u000bR \u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSet;", "E", "Lkotlin/collections/AbstractSet;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "p0", "", "p1", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;I)V", "IsEnabledMessage", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "", "contains", "(Ljava/lang/Object;)Z", "", "containsAll", "(Ljava/util/Collection;)Z", "", "iterator", "()Ljava/util/Iterator;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "FlutterError", "I", "getSize", "()I", "Companion_"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersistentHashSet<E> extends AbstractSet<E> implements PersistentSet<E> {
    private static final PersistentHashSet ColorUtils;
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TrieNode<E> IsEnabledMessage;
    public static final int ColorUtilsCompanion = 8;

    public PersistentHashSet(TrieNode<E> trieNode, int i) {
        this.IsEnabledMessage = trieNode;
        this.FlutterError = i;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object p0) {
        return this.IsEnabledMessage.FlutterError(p0 != null ? p0.hashCode() : 0, p0, 0);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet
    public final PersistentSet<E> IsEnabledMessage(E p0) {
        TrieNode<E> trieNodeColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(p0 != null ? p0.hashCode() : 0, p0, 0);
        if (this.IsEnabledMessage == trieNodeColorUtilsCompanion) {
            return this;
        }
        return new PersistentHashSet(trieNodeColorUtilsCompanion, size() + 1);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet
    public final PersistentSet<E> IsEnabledMessageCompanion(E p0) {
        TrieNode<E> trieNodeColorUtils = this.IsEnabledMessage.ColorUtils(p0 != null ? p0.hashCode() : 0, p0, 0);
        if (this.IsEnabledMessage == trieNodeColorUtils) {
            return this;
        }
        return new PersistentHashSet(trieNodeColorUtils, size() - 1);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection<? extends Object> p0) {
        if (p0 instanceof PersistentHashSet) {
            return this.IsEnabledMessage.IsEnabledMessage(((PersistentHashSet) p0).IsEnabledMessage, 0);
        }
        if (p0 instanceof PersistentHashSetBuilder) {
            return this.IsEnabledMessage.IsEnabledMessage(((PersistentHashSetBuilder) p0).FlutterError, 0);
        }
        return super.containsAll(p0);
    }

    @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return new PersistentHashSetIterator(this.IsEnabledMessage);
    }

    static {
        TrieNode.Companion companion = TrieNode.INSTANCE;
        ColorUtils = new PersistentHashSet(TrieNode.Companion.IsEnabledMessageCompanion(), 0);
    }

    @Override // kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: getSize, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    public final TrieNode<E> IsEnabledMessageCompanion() {
        return this.IsEnabledMessage;
    }
}
