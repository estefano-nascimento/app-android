package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0006\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0001¢\u0006\u0004\b\u0017\u0010\u0018R&\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a0\u00198WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0006\u001a\u0004\u0018\u00010\u001d8\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001eR,\u0010%\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010!0 8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00198WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u001cR\u0018\u0010'\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001eR\"\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00028\u00010.8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMapBuilder;", "K", "V", "Lkotlin/collections/AbstractMutableMap;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap$Builder;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMap;", "p0", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMap;)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "ColorUtils", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "", "clear", "()V", "", "containsKey", "(Ljava/lang/Object;)Z", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "p1", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", ProductAction.ACTION_REMOVE, "(Ljava/lang/Object;Ljava/lang/Object;)Z", "", "", "getEntries", "()Ljava/util/Set;", "", "Ljava/lang/Object;", "FlutterError", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/LinkedValue;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "ColorUtilsCompanion", "getKeys", "IsEnabledMessage", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMap;", "ToggleMessageCompanion", "", "getSize", "()I", "WakelockPlusApi", "", "getValues", "()Ljava/util/Collection;", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersistentOrderedMapBuilder<K, V> extends AbstractMutableMap<K, V> implements PersistentMap.Builder<K, V> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Object FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PersistentHashMapBuilder<K, LinkedValue<V>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private PersistentOrderedMap<K, V> ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Object IsEnabledMessage;

    public PersistentOrderedMapBuilder(PersistentOrderedMap<K, V> persistentOrderedMap) {
        this.ToggleMessageCompanion = persistentOrderedMap;
        this.FlutterError = persistentOrderedMap.getIsEnabledMessageCompanion();
        this.IsEnabledMessage = this.ToggleMessageCompanion.getColorUtils();
        this.ColorUtilsCompanion = this.ToggleMessageCompanion.IsEnabledMessage().ColorUtils();
    }

    @Override // kotlin.collections.AbstractMutableMap
    /* JADX INFO: renamed from: getSize */
    public final int getWakelockPlusApiCompanion() {
        return this.ColorUtilsCompanion.size();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder
    /* JADX INFO: renamed from: ColorUtils */
    public final PersistentMap<K, V> FlutterError() {
        PersistentOrderedMap<K, V> persistentOrderedMap;
        PersistentHashMap<K, LinkedValue<V>> persistentHashMapFlutterError = this.ColorUtilsCompanion.FlutterError();
        if (persistentHashMapFlutterError == this.ToggleMessageCompanion.IsEnabledMessage()) {
            this.ToggleMessageCompanion.getIsEnabledMessageCompanion();
            CommonFunctionsKt.IsEnabledMessage();
            this.ToggleMessageCompanion.getColorUtils();
            CommonFunctionsKt.IsEnabledMessage();
            persistentOrderedMap = this.ToggleMessageCompanion;
        } else {
            persistentOrderedMap = new PersistentOrderedMap<>(this.FlutterError, this.IsEnabledMessage, persistentHashMapFlutterError);
        }
        this.ToggleMessageCompanion = persistentOrderedMap;
        return persistentOrderedMap;
    }

    @Override // kotlin.collections.AbstractMutableMap
    public final Set<Map.Entry<K, V>> getEntries() {
        return new PersistentOrderedMapBuilderEntries(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    public final Set<K> getKeys() {
        return new PersistentOrderedMapBuilderKeys(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    public final Collection<V> getValues() {
        return new PersistentOrderedMapBuilderValues(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object p0) {
        return this.ColorUtilsCompanion.containsKey(p0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object p0) {
        LinkedValue<V> linkedValue = this.ColorUtilsCompanion.get(p0);
        if (linkedValue != null) {
            return linkedValue.IsEnabledMessage();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractMutableMap, java.util.AbstractMap, java.util.Map
    public final V put(K p0, V p1) {
        LinkedValue<V> linkedValue = this.ColorUtilsCompanion.get(p0);
        if (linkedValue != null) {
            if (linkedValue.IsEnabledMessage() == p1) {
                return p1;
            }
            this.ColorUtilsCompanion.put(p0, new LinkedValue<>(p1, linkedValue.IsEnabledMessage, linkedValue.ColorUtils));
            return linkedValue.IsEnabledMessage();
        }
        if (isEmpty()) {
            this.FlutterError = p0;
            this.IsEnabledMessage = p0;
            this.ColorUtilsCompanion.put(p0, new LinkedValue<>(p1));
            return null;
        }
        Object obj = this.IsEnabledMessage;
        LinkedValue<V> linkedValue2 = this.ColorUtilsCompanion.get(obj);
        Intrinsics.checkNotNull(linkedValue2);
        LinkedValue<V> linkedValue3 = linkedValue2;
        Object obj2 = linkedValue3.ColorUtils;
        EndOfChain endOfChain = EndOfChain.INSTANCE;
        CommonFunctionsKt.IsEnabledMessage();
        this.ColorUtilsCompanion.put(obj, new LinkedValue(linkedValue3.FlutterError, linkedValue3.IsEnabledMessage, p0));
        this.ColorUtilsCompanion.put(p0, new LinkedValue<>(p1, obj));
        this.IsEnabledMessage = p0;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object p0) {
        LinkedValue<V> linkedValueRemove = this.ColorUtilsCompanion.remove(p0);
        if (linkedValueRemove == null) {
            return null;
        }
        if (linkedValueRemove.IsEnabledMessage != EndOfChain.INSTANCE) {
            LinkedValue<V> linkedValue = this.ColorUtilsCompanion.get(linkedValueRemove.getIsEnabledMessage());
            Intrinsics.checkNotNull(linkedValue);
            LinkedValue<V> linkedValue2 = linkedValue;
            this.ColorUtilsCompanion.put(linkedValueRemove.getIsEnabledMessage(), new LinkedValue(linkedValue2.FlutterError, linkedValue2.IsEnabledMessage, linkedValueRemove.getColorUtils()));
        } else {
            this.FlutterError = linkedValueRemove.getColorUtils();
        }
        if (linkedValueRemove.ColorUtils != EndOfChain.INSTANCE) {
            LinkedValue<V> linkedValue3 = this.ColorUtilsCompanion.get(linkedValueRemove.getColorUtils());
            Intrinsics.checkNotNull(linkedValue3);
            LinkedValue<V> linkedValue4 = linkedValue3;
            this.ColorUtilsCompanion.put(linkedValueRemove.getColorUtils(), new LinkedValue(linkedValue4.FlutterError, linkedValueRemove.getIsEnabledMessage(), linkedValue4.ColorUtils));
        } else {
            this.IsEnabledMessage = linkedValueRemove.getIsEnabledMessage();
        }
        return linkedValueRemove.IsEnabledMessage();
    }

    @Override // java.util.Map
    public final boolean remove(Object p0, Object p1) {
        LinkedValue<V> linkedValue = this.ColorUtilsCompanion.get(p0);
        if (linkedValue == null || !Intrinsics.areEqual(linkedValue.IsEnabledMessage(), p1)) {
            return false;
        }
        remove(p0);
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.ColorUtilsCompanion.clear();
        this.FlutterError = EndOfChain.INSTANCE;
        this.IsEnabledMessage = EndOfChain.INSTANCE;
    }

    public final PersistentHashMapBuilder<K, LinkedValue<V>> IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
