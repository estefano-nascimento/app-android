package io.ktor.util.collections;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import io.ktor.util.collections.internal.ForwardListNode;
import io.ktor.util.collections.internal.MapNode;
import io.ktor.utils.io.NativeUtilsJvmKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: Add missing generic type declarations: [Value, Key] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nRS\u0010\u0014\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f\u0018\u00010\u000b2\u001a\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f\u0018\u00010\u000b8C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0016\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f\u0018\u00010\u000b8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011"}, d2 = {"Lio/ktor/util/collections/ConcurrentMap$iterator$1;", "", "", "", "hasNext", "()Z", LinkHeader.Rel.Next, "()Ljava/util/Map$Entry;", "", ProductAction.ACTION_REMOVE, "()V", "Lio/ktor/util/collections/internal/ForwardListNode;", "Lio/ktor/util/collections/internal/MapNode;", "<set-?>", "current$delegate", "Lkotlin/properties/ReadWriteProperty;", "getCurrent", "()Lio/ktor/util/collections/internal/ForwardListNode;", "setCurrent", "(Lio/ktor/util/collections/internal/ForwardListNode;)V", "current", "getPrevious", "previous"}, k = 1, mv = {1, 4, 1})
public final class ConcurrentMap$iterator$1<Key, Value> implements Iterator<Map.Entry<Key, Value>>, KMutableIterator {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(ConcurrentMap$iterator$1.class, "current", "getCurrent()Lio/ktor/util/collections/internal/ForwardListNode;", 0))};

    /* JADX INFO: renamed from: current$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty current;
    final /* synthetic */ ConcurrentMap this$0;

    ConcurrentMap$iterator$1(ConcurrentMap concurrentMap) {
        this.this$0 = concurrentMap;
        final ForwardListNode forwardListNodeFirst = concurrentMap.getInsertionOrder().first();
        this.current = new ReadWriteProperty<Object, ForwardListNode<MapNode<Key, Value>>>(forwardListNodeFirst) { // from class: io.ktor.util.collections.ConcurrentMap$iterator$1$$special$$inlined$shared$1
            final /* synthetic */ Object $value;
            private ForwardListNode<MapNode<Key, Value>> value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = forwardListNodeFirst;
                this.value = forwardListNodeFirst;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, ForwardListNode<MapNode<Key, Value>> value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final ForwardListNode<MapNode<Key, Value>> getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        NativeUtilsJvmKt.makeShared(this);
    }

    private final ForwardListNode<MapNode<Key, Value>> getPrevious() {
        ForwardListNode<MapNode<Key, Value>> current = getCurrent();
        if (current != null) {
            return current.getPrevious();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return getCurrent() != null;
    }

    @Override // java.util.Iterator
    public final Map.Entry<Key, Value> next() {
        ForwardListNode<MapNode<Key, Value>> current = getCurrent();
        Intrinsics.checkNotNull(current);
        MapNode<Key, Value> item = current.getItem();
        Intrinsics.checkNotNull(item);
        MapNode<Key, Value> mapNode = item;
        ForwardListNode<MapNode<Key, Value>> current2 = getCurrent();
        setCurrent(current2 != null ? current2.getNext() : null);
        return mapNode;
    }

    @Override // java.util.Iterator
    public final void remove() {
        ForwardListNode<MapNode<Key, Value>> previous = getPrevious();
        Intrinsics.checkNotNull(previous);
        MapNode<Key, Value> item = previous.getItem();
        Intrinsics.checkNotNull(item);
        this.this$0.remove(item.getKey());
    }

    private final void setCurrent(ForwardListNode<MapNode<Key, Value>> forwardListNode) {
        this.current.setValue(this, $$delegatedProperties[0], forwardListNode);
    }

    private final ForwardListNode<MapNode<Key, Value>> getCurrent() {
        return (ForwardListNode) this.current.getValue(this, $$delegatedProperties[0]);
    }
}
