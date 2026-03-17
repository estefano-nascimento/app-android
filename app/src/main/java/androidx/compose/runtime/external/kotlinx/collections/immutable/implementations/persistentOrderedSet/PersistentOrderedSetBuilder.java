package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\u0007J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0007R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R&\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00140\u00138\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u001a8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/PersistentOrderedSetBuilder;", "E", "Lkotlin/collections/AbstractMutableSet;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet$Builder;", "p0", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "clear", "()V", "contains", "", "iterator", "()Ljava/util/Iterator;", ProductAction.ACTION_REMOVE, "", "FlutterError", "Ljava/lang/Object;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/Links;", "IsEnabledMessage", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "ColorUtils", "ColorUtilsCompanion", "", "getSize", "()I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersistentOrderedSetBuilder<E> extends AbstractMutableSet<E> implements PersistentSet.Builder<E> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Object ColorUtilsCompanion;
    Object FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PersistentHashMapBuilder<E, Links> ColorUtils;

    @Override // kotlin.collections.AbstractMutableSet
    /* JADX INFO: renamed from: getSize */
    public final int getIsEnabledMessage() {
        return this.ColorUtils.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object p0) {
        return this.ColorUtils.containsKey(p0);
    }

    @Override // kotlin.collections.AbstractMutableSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(E p0) {
        if (this.ColorUtils.containsKey(p0)) {
            return false;
        }
        if (isEmpty()) {
            this.FlutterError = p0;
            this.ColorUtilsCompanion = p0;
            this.ColorUtils.put(p0, new Links());
            return true;
        }
        Links links = this.ColorUtils.get(this.ColorUtilsCompanion);
        Intrinsics.checkNotNull(links);
        this.ColorUtils.put(this.ColorUtilsCompanion, new Links(links.ColorUtilsCompanion, p0));
        this.ColorUtils.put(p0, new Links(this.ColorUtilsCompanion));
        this.ColorUtilsCompanion = p0;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object p0) {
        Links linksRemove = this.ColorUtils.remove(p0);
        if (linksRemove == null) {
            return false;
        }
        if (linksRemove.ColorUtilsCompanion != EndOfChain.INSTANCE) {
            Links links = this.ColorUtils.get(linksRemove.getColorUtilsCompanion());
            Intrinsics.checkNotNull(links);
            this.ColorUtils.put(linksRemove.getColorUtilsCompanion(), new Links(links.ColorUtilsCompanion, linksRemove.getColorUtils()));
        } else {
            this.FlutterError = linksRemove.getColorUtils();
        }
        if (linksRemove.ColorUtils != EndOfChain.INSTANCE) {
            Links links2 = this.ColorUtils.get(linksRemove.getColorUtils());
            Intrinsics.checkNotNull(links2);
            this.ColorUtils.put(linksRemove.getColorUtils(), new Links(linksRemove.getColorUtilsCompanion(), links2.ColorUtils));
            return true;
        }
        this.ColorUtilsCompanion = linksRemove.getColorUtilsCompanion();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.ColorUtils.clear();
        this.FlutterError = EndOfChain.INSTANCE;
        this.ColorUtilsCompanion = EndOfChain.INSTANCE;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        return new PersistentOrderedSetMutableIterator(this);
    }

    public final PersistentHashMapBuilder<E, Links> IsEnabledMessage() {
        return this.ColorUtils;
    }
}
