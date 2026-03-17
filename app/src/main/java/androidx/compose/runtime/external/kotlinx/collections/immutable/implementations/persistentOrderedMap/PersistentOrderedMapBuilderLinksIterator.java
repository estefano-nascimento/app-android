package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003B%\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0016\u0010\u0015\u001a\u00020\u00178\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMapBuilderLinksIterator;", "K", "V", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/LinkedValue;", "", "p0", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMapBuilder;", "p1", "<init>", "(Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMapBuilder;)V", "", "hasNext", "()Z", "ColorUtils", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/LinkedValue;", "", ProductAction.ACTION_REMOVE, "()V", "ColorUtilsCompanion", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMapBuilder;", "FlutterError", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMapBuilder;", "", "I", "IsEnabledMessage", "Ljava/lang/Object;", "IsEnabledMessageCompanion", "Messages_gKt", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class PersistentOrderedMapBuilderLinksIterator<K, V> implements Iterator<LinkedValue<V>>, KMutableIterator {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PersistentOrderedMapBuilder<K, V> ColorUtils;
    public int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Object ColorUtilsCompanion = EndOfChain.INSTANCE;
    private Object IsEnabledMessageCompanion;
    private boolean Messages_gKt;

    public PersistentOrderedMapBuilderLinksIterator(Object obj, PersistentOrderedMapBuilder<K, V> persistentOrderedMapBuilder) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtils = persistentOrderedMapBuilder;
        this.IsEnabledMessage = persistentOrderedMapBuilder.IsEnabledMessageCompanion().IsEnabledMessage;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.FlutterError < this.ColorUtils.size();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final LinkedValue<V> next() {
        if (this.ColorUtils.IsEnabledMessageCompanion().IsEnabledMessage != this.IsEnabledMessage) {
            throw new ConcurrentModificationException();
        }
        if (hasNext()) {
            this.ColorUtilsCompanion = this.IsEnabledMessageCompanion;
            this.Messages_gKt = true;
            this.FlutterError++;
            LinkedValue<V> linkedValue = this.ColorUtils.IsEnabledMessageCompanion().get(this.IsEnabledMessageCompanion);
            if (linkedValue == null) {
                StringBuilder sb = new StringBuilder("Hash code of a key (");
                sb.append(this.IsEnabledMessageCompanion);
                sb.append(") has changed after it was added to the persistent map.");
                throw new ConcurrentModificationException(sb.toString());
            }
            LinkedValue<V> linkedValue2 = linkedValue;
            this.IsEnabledMessageCompanion = linkedValue2.getColorUtils();
            return linkedValue2;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        if (this.Messages_gKt) {
            TypeIntrinsics.asMutableMap(this.ColorUtils).remove(this.ColorUtilsCompanion);
            this.ColorUtilsCompanion = null;
            this.Messages_gKt = false;
            this.IsEnabledMessage = this.ColorUtils.IsEnabledMessageCompanion().IsEnabledMessage;
            this.FlutterError--;
            return;
        }
        throw new IllegalStateException();
    }

    public final PersistentOrderedMapBuilder<K, V> FlutterError() {
        return this.ColorUtils;
    }
}
