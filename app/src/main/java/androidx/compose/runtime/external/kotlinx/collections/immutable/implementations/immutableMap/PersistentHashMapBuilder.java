package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001f\n\u0002\b\u0003\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0006\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\u000b2\u0014\u0010\u0006\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u001d\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0001¢\u0006\u0004\b\u0019\u0010\u001aR&\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001c0\u001b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\"\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020%8\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b$\u0010&R\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010(8\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b!\u0010)R\u0018\u0010\"\u001a\u0004\u0018\u00018\u00018\u0000@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0016\u0010-\u001a\u00020+8\u0007@EX\u0087\f¢\u0006\u0006\n\u0004\b'\u0010,R\u001c\u00100\u001a\u00020%8\u0017@WX\u0097\f¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b.\u0010/R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00028\u0001018WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "K", "V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap$Builder;", "Lkotlin/collections/AbstractMutableMap;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMap;", "p0", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMap;)V", "ColorUtilsCompanion", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMap;", "", "clear", "()V", "", "containsKey", "(Ljava/lang/Object;)Z", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "p1", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "putAll", "(Ljava/util/Map;)V", ProductAction.ACTION_REMOVE, "(Ljava/lang/Object;Ljava/lang/Object;)Z", "", "", "getEntries", "()Ljava/util/Set;", "IsEnabledMessageCompanion", "getKeys", "ColorUtils", "WakelockPlusApi", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMap;", "FlutterError", "", "I", "IsEnabledMessage", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "Ljava/lang/Object;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "Messages_gKt", "getSize", "()I", "WakelockPlusApiCompanion", "", "getValues", "()Ljava/util/Collection;", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class PersistentHashMapBuilder<K, V> extends AbstractMutableMap<K, V> implements PersistentMap.Builder<K, V> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public TrieNode<K, V> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public MutabilityOwnership Messages_gKt = new MutabilityOwnership();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    V WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private PersistentHashMap<K, V> FlutterError;

    public PersistentHashMapBuilder(PersistentHashMap<K, V> persistentHashMap) {
        this.FlutterError = persistentHashMap;
        this.ColorUtilsCompanion = this.FlutterError.IsEnabledMessage();
        this.WakelockPlusApiCompanion = this.FlutterError.size();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public PersistentHashMap<K, V> FlutterError() {
        PersistentHashMap<K, V> persistentHashMap;
        if (this.ColorUtilsCompanion == this.FlutterError.IsEnabledMessage()) {
            persistentHashMap = this.FlutterError;
        } else {
            this.Messages_gKt = new MutabilityOwnership();
            persistentHashMap = new PersistentHashMap<>(this.ColorUtilsCompanion, size());
        }
        this.FlutterError = persistentHashMap;
        return persistentHashMap;
    }

    @Override // kotlin.collections.AbstractMutableMap
    public Set<Map.Entry<K, V>> getEntries() {
        return new PersistentHashMapBuilderEntries(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    public Set<K> getKeys() {
        return new PersistentHashMapBuilderKeys(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    public Collection<V> getValues() {
        return new PersistentHashMapBuilderValues(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(K p0) {
        return this.ColorUtilsCompanion.FlutterError(p0 != null ? p0.hashCode() : 0, p0, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(K p0) {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0 != null ? p0.hashCode() : 0, p0, 0);
    }

    @Override // kotlin.collections.AbstractMutableMap, java.util.AbstractMap, java.util.Map
    public V put(K p0, V p1) {
        this.WakelockPlusApi = null;
        this.ColorUtilsCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0 != null ? p0.hashCode() : 0, p0, p1, 0, this);
        return this.WakelockPlusApi;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> p0) {
        PersistentHashMap<K, V> persistentHashMapFlutterError = p0 instanceof PersistentHashMap ? (PersistentHashMap) p0 : null;
        if (persistentHashMapFlutterError == null) {
            PersistentHashMapBuilder persistentHashMapBuilder = p0 instanceof PersistentHashMapBuilder ? (PersistentHashMapBuilder) p0 : null;
            persistentHashMapFlutterError = persistentHashMapBuilder != null ? persistentHashMapBuilder.FlutterError() : null;
        }
        if (persistentHashMapFlutterError != null) {
            DeltaCounter deltaCounter = new DeltaCounter(0, 1, null);
            int size = size();
            TrieNode<K, V> trieNode = this.ColorUtilsCompanion;
            TrieNode<K, V> trieNodeIsEnabledMessage = persistentHashMapFlutterError.IsEnabledMessage();
            Intrinsics.checkNotNull(trieNodeIsEnabledMessage, "");
            this.ColorUtilsCompanion = trieNode.FlutterError(trieNodeIsEnabledMessage, 0, deltaCounter, this);
            int size2 = (persistentHashMapFlutterError.size() + size) - deltaCounter.ColorUtilsCompanion;
            if (size != size2) {
                this.WakelockPlusApiCompanion = size2;
                this.IsEnabledMessage++;
                return;
            }
            return;
        }
        super.putAll(p0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(K k) {
        this.WakelockPlusApi = null;
        TrieNode<K, V> trieNodeColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(k != null ? k.hashCode() : 0, k, 0, this);
        if (trieNodeColorUtilsCompanion == null) {
            TrieNode.Companion companion = TrieNode.INSTANCE;
            trieNodeColorUtilsCompanion = TrieNode.Companion.IsEnabledMessageCompanion();
            Intrinsics.checkNotNull(trieNodeColorUtilsCompanion, "");
        }
        this.ColorUtilsCompanion = trieNodeColorUtilsCompanion;
        return this.WakelockPlusApi;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int size = size();
        TrieNode<K, V> trieNodeColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (trieNodeColorUtilsCompanion == null) {
            TrieNode.Companion companion = TrieNode.INSTANCE;
            trieNodeColorUtilsCompanion = TrieNode.Companion.IsEnabledMessageCompanion();
            Intrinsics.checkNotNull(trieNodeColorUtilsCompanion, "");
        }
        this.ColorUtilsCompanion = trieNodeColorUtilsCompanion;
        return size != size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        TrieNode.Companion companion = TrieNode.INSTANCE;
        TrieNode<K, V> trieNodeIsEnabledMessageCompanion = TrieNode.Companion.IsEnabledMessageCompanion();
        Intrinsics.checkNotNull(trieNodeIsEnabledMessageCompanion, "");
        this.ColorUtilsCompanion = trieNodeIsEnabledMessageCompanion;
        this.WakelockPlusApiCompanion = 0;
        this.IsEnabledMessage++;
    }

    @Override // kotlin.collections.AbstractMutableMap
    /* JADX INFO: renamed from: getSize, reason: from getter */
    public int getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }
}
