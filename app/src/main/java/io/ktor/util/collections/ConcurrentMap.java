package io.ktor.util.collections;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.ContentDisposition;
import io.ktor.util.Hash;
import io.ktor.util.InternalAPI;
import io.ktor.util.Lock;
import io.ktor.util.collections.internal.ConcurrentMapKeys;
import io.ktor.util.collections.internal.ConcurrentMapValues;
import io.ktor.util.collections.internal.MapNode;
import io.ktor.util.collections.internal.MutableMapEntries;
import io.ktor.util.collections.internal.SharedForwardList;
import io.ktor.util.collections.internal.SharedList;
import io.ktor.utils.io.NativeUtilsJvmKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@InternalAPI
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010)\n\u0002\u0010'\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001f\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B%\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\t\u0010\nB\u001b\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u0018J+\u0010\u001f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001e\u0018\u00010\u001d2\u0006\u0010\u0011\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 J)\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001e0\u001d2\u0006\u0010\u0011\u001a\u00028\u0000H\u0002¢\u0006\u0004\b!\u0010 J\u001a\u0010\"\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H\u0007¢\u0006\u0004\b$\u0010\u0015J\u000f\u0010%\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0016H\u0016¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010*0)H\u0000¢\u0006\u0004\b+\u0010,J#\u0010.\u001a\u00028\u0002\"\u0004\b\u0002\u0010-2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00020\u0012H\u0002¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00028\u0001H\u0016¢\u0006\u0004\b0\u00101J%\u00103\u001a\u00020\u000e2\u0014\u00102\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b5\u0010#J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000eH\u0002¢\u0006\u0004\b9\u0010\u0010R&\u0010=\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010*0:8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<RO\u0010E\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001e0\u001d2\u0018\u0010>\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001e0\u001d8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000:8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010<R\u0014\u0010K\u001a\u00020H8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010LR\u0014\u0010N\u001a\u00020\u000b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010&R[\u0010U\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001e0\u001d0O2\u001e\u0010>\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001e0\u001d0O8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\bP\u0010@\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00010V8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X"}, d2 = {"Lio/ktor/util/collections/ConcurrentMap;", "", "Key", "Value", "", "Lio/ktor/util/Lock;", "lock", "", "map", "<init>", "(Lio/ktor/util/Lock;Ljava/util/Map;)V", "", "initialCapacity", "(Lio/ktor/util/Lock;I)V", "", "clear", "()V", Constants.KEY, "Lkotlin/Function0;", "block", "computeIfAbsent", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "containsKey", "(Ljava/lang/Object;)Z", "value", "containsValue", "other", "equals", "Lio/ktor/util/collections/internal/SharedForwardList;", "Lio/ktor/util/collections/internal/MapNode;", "findBucket", "(Ljava/lang/Object;)Lio/ktor/util/collections/internal/SharedForwardList;", "findOrCreateBucket", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "getOrDefault", "hashCode", "()I", "isEmpty", "()Z", "", "", "iterator$ktor_utils", "()Ljava/util/Iterator;", "T", "locked", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", Constants.MessagePayloadKeys.FROM, "putAll", "(Ljava/util/Map;)V", ProductAction.ACTION_REMOVE, "", "toString", "()Ljava/lang/String;", "upsize", "", "getEntries", "()Ljava/util/Set;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "<set-?>", "insertionOrder$delegate", "Lkotlin/properties/ReadWriteProperty;", "getInsertionOrder", "()Lio/ktor/util/collections/internal/SharedForwardList;", "setInsertionOrder", "(Lio/ktor/util/collections/internal/SharedForwardList;)V", "insertionOrder", "getKeys", UserMetadata.KEYDATA_FILENAME, "", "getLoadFactor", "()F", "loadFactor", "Lio/ktor/util/Lock;", "getSize", ContentDisposition.Parameters.Size, "Lio/ktor/util/collections/internal/SharedList;", "table$delegate", "getTable", "()Lio/ktor/util/collections/internal/SharedList;", "setTable", "(Lio/ktor/util/collections/internal/SharedList;)V", "table", "", "getValues", "()Ljava/util/Collection;", "values"}, k = 1, mv = {1, 4, 1})
public final class ConcurrentMap<Key, Value> implements Map<Key, Value>, KMutableMap {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(ConcurrentMap.class, "table", "getTable()Lio/ktor/util/collections/internal/SharedList;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ConcurrentMap.class, "insertionOrder", "getInsertionOrder()Lio/ktor/util/collections/internal/SharedForwardList;", 0))};
    static final AtomicIntegerFieldUpdater _size$FU = AtomicIntegerFieldUpdater.newUpdater(ConcurrentMap.class, "_size");
    volatile int _size;

    /* JADX INFO: renamed from: insertionOrder$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty insertionOrder;
    private final Lock lock;

    /* JADX INFO: renamed from: table$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty table;

    /* JADX INFO: renamed from: io.ktor.util.collections.ConcurrentMap$clear$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Key", "Value", "", "invoke", "()V"}, k = 3, mv = {1, 4, 1})
    static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke */
        public final void invoke2() {
            ConcurrentMap.this.setTable(new SharedList(32));
            ConcurrentMap.this.setInsertionOrder(new SharedForwardList());
        }

        AnonymousClass1() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.collections.ConcurrentMap$containsValue$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Key", "Value", "", "invoke", "()Z"}, k = 3, mv = {1, 4, 1})
    static final class C05021 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ Object $value;

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke */
        public final boolean invoke2() {
            for (SharedForwardList sharedForwardList : ConcurrentMap.this.getTable()) {
                if (sharedForwardList != null) {
                    Iterator it = sharedForwardList.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((MapNode) it.next()).getValue(), obj)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05021(Object obj) {
            super(0);
            obj = obj;
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.collections.ConcurrentMap$equals$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Key", "Value", "", "invoke", "()Z"}, k = 3, mv = {1, 4, 1})
    static final class C05031 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ Object $other;

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke */
        public final boolean invoke2() {
            Object obj = obj;
            if (obj == null || !(obj instanceof Map) || ((Map) obj).size() != ConcurrentMap.this.size()) {
                return false;
            }
            Iterator it = ((Map) obj).entrySet().iterator();
            while (it.hasNext()) {
                Object key = ((Map.Entry) it.next()).getKey();
                if (!Intrinsics.areEqual(ConcurrentMap.this.get(key), r2.getValue())) {
                    return false;
                }
            }
            return true;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05031(Object obj) {
            super(0);
            obj = obj;
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.collections.ConcurrentMap$hashCode$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Key", "Value", "", "invoke", "()I"}, k = 3, mv = {1, 4, 1})
    static final class C05051 extends Lambda implements Function0<Integer> {
        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Integer invoke() {
            return Integer.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke */
        public final int invoke2() {
            int iCombine = 7;
            for (Map.Entry<Key, Value> entry : ConcurrentMap.this.entrySet()) {
                iCombine = Hash.INSTANCE.combine(Integer.valueOf(entry.getKey().hashCode()), Integer.valueOf(entry.getValue().hashCode()), Integer.valueOf(iCombine));
            }
            return iCombine;
        }

        C05051() {
            super(0);
        }
    }

    public ConcurrentMap(Lock lock, int i) {
        Intrinsics.checkNotNullParameter(lock, "");
        this.lock = lock;
        final SharedList sharedList = new SharedList(i);
        this.table = new ReadWriteProperty<Object, SharedList<SharedForwardList<MapNode<Key, Value>>>>(sharedList) { // from class: io.ktor.util.collections.ConcurrentMap$$special$$inlined$shared$1
            final /* synthetic */ Object $value;
            private SharedList<SharedForwardList<MapNode<Key, Value>>> value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = sharedList;
                this.value = sharedList;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, SharedList<SharedForwardList<MapNode<Key, Value>>> value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final SharedList<SharedForwardList<MapNode<Key, Value>>> getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        final SharedForwardList sharedForwardList = new SharedForwardList();
        this.insertionOrder = new ReadWriteProperty<Object, SharedForwardList<MapNode<Key, Value>>>(sharedForwardList) { // from class: io.ktor.util.collections.ConcurrentMap$$special$$inlined$shared$2
            final /* synthetic */ Object $value;
            private SharedForwardList<MapNode<Key, Value>> value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = sharedForwardList;
                this.value = sharedForwardList;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, SharedForwardList<MapNode<Key, Value>> value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final SharedForwardList<MapNode<Key, Value>> getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        this._size = 0;
        NativeUtilsJvmKt.makeShared(this);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<Key, Value>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public final Set<Key> keySet() {
        return getKeys();
    }

    @Override // java.util.Map
    public final int size() {
        return get_size();
    }

    @Override // java.util.Map
    public final Collection<Value> values() {
        return getValues();
    }

    public /* synthetic */ ConcurrentMap(Lock lock, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new Lock() : lock, (i2 & 2) != 0 ? 32 : i);
    }

    public final float getLoadFactor() {
        return this._size / getTable().size();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ConcurrentMap(Lock lock, Map<Key, ? extends Value> map) {
        this(lock, map.size());
        Intrinsics.checkNotNullParameter(lock, "");
        Intrinsics.checkNotNullParameter(map, "");
        putAll(map);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(obj, "");
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object value) {
        if (value == null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(value, "");
        return ((Boolean) locked(new Function0<Boolean>() { // from class: io.ktor.util.collections.ConcurrentMap.containsValue.1
            final /* synthetic */ Object $value;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(invoke2());
            }

            /* JADX INFO: renamed from: invoke */
            public final boolean invoke2() {
                for (SharedForwardList sharedForwardList : ConcurrentMap.this.getTable()) {
                    if (sharedForwardList != null) {
                        Iterator it = sharedForwardList.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((MapNode) it.next()).getValue(), obj)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C05021(Object value2) {
                super(0);
                obj = value2;
            }
        })).booleanValue();
    }

    /* JADX INFO: renamed from: io.ktor.util.collections.ConcurrentMap$get$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00018\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "Key", "Value", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    static final class C05041 extends Lambda implements Function0<Value> {
        final /* synthetic */ Object $key;

        @Override // kotlin.jvm.functions.Function0
        public final Value invoke() {
            Object next;
            SharedForwardList sharedForwardListFindBucket = ConcurrentMap.this.findBucket(obj);
            if (sharedForwardListFindBucket == null) {
                return null;
            }
            Iterator<T> it = sharedForwardListFindBucket.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((MapNode) next).getKey(), obj)) {
                    break;
                }
            }
            MapNode mapNode = (MapNode) next;
            if (mapNode != null) {
                return (Value) mapNode.getValue();
            }
            return null;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05041(Object obj) {
            super(0);
            obj = obj;
        }
    }

    @Override // java.util.Map
    public final Value get(Object obj) {
        if (obj == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(obj, "");
        return (Value) locked(new Function0<Value>() { // from class: io.ktor.util.collections.ConcurrentMap.get.1
            final /* synthetic */ Object $key;

            @Override // kotlin.jvm.functions.Function0
            public final Value invoke() {
                Object next;
                SharedForwardList sharedForwardListFindBucket = ConcurrentMap.this.findBucket(obj);
                if (sharedForwardListFindBucket == null) {
                    return null;
                }
                Iterator<T> it = sharedForwardListFindBucket.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((MapNode) next).getKey(), obj)) {
                        break;
                    }
                }
                MapNode mapNode = (MapNode) next;
                if (mapNode != null) {
                    return (Value) mapNode.getValue();
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C05041(Object obj2) {
                super(0);
                obj = obj2;
            }
        });
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final void clear() {
        locked(new Function0<Unit>() { // from class: io.ktor.util.collections.ConcurrentMap.clear.1
            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke */
            public final void invoke2() {
                ConcurrentMap.this.setTable(new SharedList(32));
                ConcurrentMap.this.setInsertionOrder(new SharedForwardList());
            }

            AnonymousClass1() {
                super(0);
            }
        });
    }

    /* JADX INFO: renamed from: io.ktor.util.collections.ConcurrentMap$put$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00018\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "Key", "Value", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    static final class C05061 extends Lambda implements Function0<Value> {
        final /* synthetic */ Object $key;
        final /* synthetic */ Object $value;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public final Value invoke() {
            Object next;
            if (ConcurrentMap.this.getLoadFactor() > 0.5d) {
                ConcurrentMap.this.upsize();
            }
            SharedForwardList sharedForwardListFindOrCreateBucket = ConcurrentMap.this.findOrCreateBucket(obj);
            Iterator<T> it = sharedForwardListFindOrCreateBucket.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((MapNode) next).getKey(), obj)) {
                    break;
                }
            }
            MapNode mapNode = (MapNode) next;
            if (mapNode != 0) {
                Value value = (Value) mapNode.getValue();
                mapNode.setValue(obj);
                return value;
            }
            MapNode mapNode2 = new MapNode(obj, obj);
            mapNode2.setBackReference$ktor_utils(ConcurrentMap.this.getInsertionOrder().appendLast(mapNode2));
            sharedForwardListFindOrCreateBucket.appendFirst(mapNode2);
            ConcurrentMap._size$FU.incrementAndGet(ConcurrentMap.this);
            return null;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05061(Object obj, Object obj2) {
            super(0);
            obj = obj;
            obj = obj2;
        }
    }

    @Override // java.util.Map
    public final Value put(Key key, Value value) {
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(value, "");
        return (Value) locked(new Function0<Value>() { // from class: io.ktor.util.collections.ConcurrentMap.put.1
            final /* synthetic */ Object $key;
            final /* synthetic */ Object $value;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Value invoke() {
                Object next;
                if (ConcurrentMap.this.getLoadFactor() > 0.5d) {
                    ConcurrentMap.this.upsize();
                }
                SharedForwardList sharedForwardListFindOrCreateBucket = ConcurrentMap.this.findOrCreateBucket(obj);
                Iterator<T> it = sharedForwardListFindOrCreateBucket.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((MapNode) next).getKey(), obj)) {
                        break;
                    }
                }
                MapNode mapNode = (MapNode) next;
                if (mapNode != 0) {
                    Value value2 = (Value) mapNode.getValue();
                    mapNode.setValue(obj);
                    return value2;
                }
                MapNode mapNode2 = new MapNode(obj, obj);
                mapNode2.setBackReference$ktor_utils(ConcurrentMap.this.getInsertionOrder().appendLast(mapNode2));
                sharedForwardListFindOrCreateBucket.appendFirst(mapNode2);
                ConcurrentMap._size$FU.incrementAndGet(ConcurrentMap.this);
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C05061(Object key2, Object value2) {
                super(0);
                obj = key2;
                obj = value2;
            }
        });
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends Key, ? extends Value> map) {
        Intrinsics.checkNotNullParameter(map, "");
        for (Map.Entry<? extends Key, ? extends Value> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.collections.ConcurrentMap$remove$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00018\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "Key", "Value", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    static final class C05071 extends Lambda implements Function0<Value> {
        final /* synthetic */ Object $key;

        @Override // kotlin.jvm.functions.Function0
        public final Value invoke() {
            SharedForwardList sharedForwardListFindBucket = ConcurrentMap.this.findBucket(obj);
            if (sharedForwardListFindBucket == null) {
                return null;
            }
            Iterator it = sharedForwardListFindBucket.iterator();
            while (it.hasNext()) {
                MapNode mapNode = (MapNode) it.next();
                if (Intrinsics.areEqual(mapNode.getKey(), obj)) {
                    Value value = (Value) mapNode.getValue();
                    ConcurrentMap._size$FU.decrementAndGet(ConcurrentMap.this);
                    mapNode.remove$ktor_utils();
                    it.remove();
                    return value;
                }
            }
            return null;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05071(Object obj) {
            super(0);
            obj = obj;
        }
    }

    @Override // java.util.Map
    public final Value remove(Object obj) {
        if (obj == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(obj, "");
        return (Value) locked(new Function0<Value>() { // from class: io.ktor.util.collections.ConcurrentMap.remove.1
            final /* synthetic */ Object $key;

            @Override // kotlin.jvm.functions.Function0
            public final Value invoke() {
                SharedForwardList sharedForwardListFindBucket = ConcurrentMap.this.findBucket(obj);
                if (sharedForwardListFindBucket == null) {
                    return null;
                }
                Iterator it = sharedForwardListFindBucket.iterator();
                while (it.hasNext()) {
                    MapNode mapNode = (MapNode) it.next();
                    if (Intrinsics.areEqual(mapNode.getKey(), obj)) {
                        Value value = (Value) mapNode.getValue();
                        ConcurrentMap._size$FU.decrementAndGet(ConcurrentMap.this);
                        mapNode.remove$ktor_utils();
                        it.remove();
                        return value;
                    }
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C05071(Object obj2) {
                super(0);
                obj = obj2;
            }
        });
    }

    public final Set<Map.Entry<Key, Value>> getEntries() {
        return new MutableMapEntries(this);
    }

    public final Set<Key> getKeys() {
        return new ConcurrentMapKeys(this);
    }

    public final Collection<Value> getValues() {
        return new ConcurrentMapValues(this);
    }

    @Override // java.util.Map
    public final boolean equals(Object other) {
        return ((Boolean) locked(new Function0<Boolean>() { // from class: io.ktor.util.collections.ConcurrentMap.equals.1
            final /* synthetic */ Object $other;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(invoke2());
            }

            /* JADX INFO: renamed from: invoke */
            public final boolean invoke2() {
                Object obj = obj;
                if (obj == null || !(obj instanceof Map) || ((Map) obj).size() != ConcurrentMap.this.size()) {
                    return false;
                }
                Iterator it = ((Map) obj).entrySet().iterator();
                while (it.hasNext()) {
                    Object key = ((Map.Entry) it.next()).getKey();
                    if (!Intrinsics.areEqual(ConcurrentMap.this.get(key), r2.getValue())) {
                        return false;
                    }
                }
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C05031(Object other2) {
                super(0);
                obj = other2;
            }
        })).booleanValue();
    }

    @Override // java.util.Map
    public final int hashCode() {
        return ((Number) locked(new Function0<Integer>() { // from class: io.ktor.util.collections.ConcurrentMap.hashCode.1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Integer invoke() {
                return Integer.valueOf(invoke2());
            }

            /* JADX INFO: renamed from: invoke */
            public final int invoke2() {
                int iCombine = 7;
                for (Map.Entry<Key, Value> entry : ConcurrentMap.this.entrySet()) {
                    iCombine = Hash.INSTANCE.combine(Integer.valueOf(entry.getKey().hashCode()), Integer.valueOf(entry.getValue().hashCode()), Integer.valueOf(iCombine));
                }
                return iCombine;
            }

            C05051() {
                super(0);
            }
        })).intValue();
    }

    /* JADX INFO: renamed from: io.ktor.util.collections.ConcurrentMap$toString$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Key", "Value", "", "invoke", "()Ljava/lang/String;"}, k = 3, mv = {1, 4, 1})
    static final class C05081 extends Lambda implements Function0<String> {
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("{");
            int i = 0;
            for (Object obj : ConcurrentMap.this.entrySet()) {
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(key);
                sb2.append('=');
                sb2.append(value);
                sb.append(sb2.toString());
                if (i != ConcurrentMap.this.size() - 1) {
                    sb.append(", ");
                }
                i++;
            }
            sb.append("}");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }

        C05081() {
            super(0);
        }
    }

    public final String toString() {
        return (String) locked(new Function0<String>() { // from class: io.ktor.util.collections.ConcurrentMap.toString.1
            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("{");
                int i = 0;
                for (Object obj : ConcurrentMap.this.entrySet()) {
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(key);
                    sb2.append('=');
                    sb2.append(value);
                    sb.append(sb2.toString());
                    if (i != ConcurrentMap.this.size() - 1) {
                        sb.append(", ");
                    }
                    i++;
                }
                sb.append("}");
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "");
                return string;
            }

            C05081() {
                super(0);
            }
        });
    }

    public final Iterator<Map.Entry<Key, Value>> iterator$ktor_utils() {
        return new ConcurrentMap$iterator$1(this);
    }

    /* JADX INFO: renamed from: io.ktor.util.collections.ConcurrentMap$computeIfAbsent$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "Key", "Value", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    static final class C05011 extends Lambda implements Function0<Value> {
        final /* synthetic */ Function0 $block;
        final /* synthetic */ Object $key;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.jvm.functions.Function0
        public final Value invoke() {
            Value value = (Value) ConcurrentMap.this.get(obj);
            if (value != null) {
                return value;
            }
            Value value2 = (Value) function0.invoke();
            ConcurrentMap.this.put(obj, value2);
            return value2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05011(Object obj, Function0 function0) {
            super(0);
            obj = obj;
            function0 = function0;
        }
    }

    public final Value computeIfAbsent(Key key, Function0<? extends Value> block) {
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(block, "");
        return (Value) locked(new Function0<Value>() { // from class: io.ktor.util.collections.ConcurrentMap.computeIfAbsent.1
            final /* synthetic */ Function0 $block;
            final /* synthetic */ Object $key;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function0
            public final Value invoke() {
                Value value = (Value) ConcurrentMap.this.get(obj);
                if (value != null) {
                    return value;
                }
                Value value2 = (Value) function0.invoke();
                ConcurrentMap.this.put(obj, value2);
                return value2;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C05011(Object key2, Function0 block2) {
                super(0);
                obj = key2;
                function0 = block2;
            }
        });
    }

    public final SharedForwardList<MapNode<Key, Value>> findBucket(Key key) {
        return getTable().get(key.hashCode() & (getTable().size() - 1));
    }

    public final SharedForwardList<MapNode<Key, Value>> findOrCreateBucket(Key key) {
        int iHashCode = key.hashCode() & (getTable().size() - 1);
        SharedForwardList<MapNode<Key, Value>> sharedForwardList = getTable().get(iHashCode);
        if (sharedForwardList != null) {
            return sharedForwardList;
        }
        SharedForwardList<MapNode<Key, Value>> sharedForwardList2 = new SharedForwardList<>();
        getTable().set(iHashCode, sharedForwardList2);
        return sharedForwardList2;
    }

    public final void upsize() {
        ConcurrentMap concurrentMap = new ConcurrentMap(null, getTable().size() * 2, 1, null);
        concurrentMap.putAll(this);
        setTable(concurrentMap.getTable());
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "This is accidentally does insert instead of get. Use computeIfAbsent or getOrElse instead.")
    public final Value getOrDefault(Key key, Function0<? extends Value> block) {
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(block, "");
        Lock lock = this.lock;
        try {
            lock.lock();
            return computeIfAbsent(key, block);
        } finally {
            lock.unlock();
        }
    }

    private final <T> T locked(Function0<? extends T> block) {
        Lock lock = this.lock;
        try {
            lock.lock();
            return block.invoke();
        } finally {
            lock.unlock();
        }
    }

    /* JADX INFO: renamed from: getSize, reason: from getter */
    public final int get_size() {
        return this._size;
    }

    public final void setTable(SharedList<SharedForwardList<MapNode<Key, Value>>> sharedList) {
        this.table.setValue(this, $$delegatedProperties[0], sharedList);
    }

    public final void setInsertionOrder(SharedForwardList<MapNode<Key, Value>> sharedForwardList) {
        this.insertionOrder.setValue(this, $$delegatedProperties[1], sharedForwardList);
    }

    public final SharedList<SharedForwardList<MapNode<Key, Value>>> getTable() {
        return (SharedList) this.table.getValue(this, $$delegatedProperties[0]);
    }

    public final SharedForwardList<MapNode<Key, Value>> getInsertionOrder() {
        return (SharedForwardList) this.insertionOrder.getValue(this, $$delegatedProperties[1]);
    }

    public ConcurrentMap() {
        this(null, 0, 3, null);
    }
}
