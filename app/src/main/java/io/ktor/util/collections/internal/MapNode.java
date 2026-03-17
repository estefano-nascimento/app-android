package io.ktor.util.collections.internal;

import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.utils.io.NativeUtilsJvmKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010RS\u0010\u0019\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0018\u00010\u00112\u001a\u0010\u0012\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0018\u00010\u00118A@AX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\u00020\u001a8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00028\u00008\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!R+\u0010\u0005\u001a\u00028\u00012\u0006\u0010\u0012\u001a\u00028\u00018W@WX\u0097\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010!\"\u0004\b\f\u0010$"}, d2 = {"Lio/ktor/util/collections/internal/MapNode;", "Key", "Value", "", Constants.KEY, "value", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "remove$ktor_utils", "()V", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "Lio/ktor/util/collections/internal/ForwardListNode;", "<set-?>", "backReference$delegate", "Lkotlin/properties/ReadWriteProperty;", "getBackReference$ktor_utils", "()Lio/ktor/util/collections/internal/ForwardListNode;", "setBackReference$ktor_utils", "(Lio/ktor/util/collections/internal/ForwardListNode;)V", "backReference", "", "hash", "I", "getHash", "()I", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "value$delegate", "getValue", "(Ljava/lang/Object;)V"}, k = 1, mv = {1, 4, 1})
public final class MapNode<Key, Value> implements Map.Entry<Key, Value>, KMutableMap.Entry {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(MapNode.class, "backReference", "getBackReference$ktor_utils()Lio/ktor/util/collections/internal/ForwardListNode;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(MapNode.class, "value", "getValue()Ljava/lang/Object;", 0))};

    /* JADX INFO: renamed from: backReference$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty backReference;
    private final int hash;
    private final Key key;

    /* JADX INFO: renamed from: value$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty value;

    public MapNode(Key key, final Value value) {
        this.key = key;
        final Object obj = null;
        this.backReference = new ReadWriteProperty<Object, ForwardListNode<MapNode<Key, Value>>>(obj) { // from class: io.ktor.util.collections.internal.MapNode$$special$$inlined$shared$1
            final /* synthetic */ Object $value;
            private ForwardListNode<MapNode<Key, Value>> value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = obj;
                this.value = obj;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, ForwardListNode<MapNode<Key, Value>> value2) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value2;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final ForwardListNode<MapNode<Key, Value>> getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        this.value = new ReadWriteProperty<Object, Value>(value) { // from class: io.ktor.util.collections.internal.MapNode$$special$$inlined$shared$2
            final /* synthetic */ Object $value;
            private Value value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = value;
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, Value value2) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value2;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final Value getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        Key key2 = getKey();
        this.hash = key2 != null ? key2.hashCode() : 0;
        NativeUtilsJvmKt.makeShared(this);
    }

    @Override // java.util.Map.Entry
    public final Value setValue(Value newValue) {
        Value value = getValue();
        setValue((Object) newValue);
        return value;
    }

    public final void remove$ktor_utils() {
        ForwardListNode<MapNode<Key, Value>> backReference$ktor_utils = getBackReference$ktor_utils();
        Intrinsics.checkNotNull(backReference$ktor_utils);
        backReference$ktor_utils.remove();
        setBackReference$ktor_utils(null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapItem[");
        sb.append(getKey());
        sb.append(", ");
        sb.append(getValue());
        sb.append(']');
        return sb.toString();
    }

    @Override // java.util.Map.Entry
    public final void setValue(Value value) {
        this.value.setValue(this, $$delegatedProperties[1], value);
    }

    public final void setBackReference$ktor_utils(ForwardListNode<MapNode<Key, Value>> forwardListNode) {
        this.backReference.setValue(this, $$delegatedProperties[0], forwardListNode);
    }

    @Override // java.util.Map.Entry
    public final Value getValue() {
        return (Value) this.value.getValue(this, $$delegatedProperties[1]);
    }

    @Override // java.util.Map.Entry
    public final Key getKey() {
        return this.key;
    }

    public final int getHash() {
        return this.hash;
    }

    public final ForwardListNode<MapNode<Key, Value>> getBackReference$ktor_utils() {
        return (ForwardListNode) this.backReference.getValue(this, $$delegatedProperties[0]);
    }
}
