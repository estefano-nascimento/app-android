package androidx.compose.runtime.collection;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: Add missing generic type declarations: [Value, Key] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u001a\u0010\u0007\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/runtime/collection/IdentityArrayMap$asMap$1;", "", "p0", "", "containsKey", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IdentityArrayMap$asMap$1<Key, Value> implements Map<Key, Value>, KMappedMarker {
    final /* synthetic */ IdentityArrayMap<Key, Value> IsEnabledMessageCompanion;

    public IdentityArrayMap$asMap$1(IdentityArrayMap<Key, Value> identityArrayMap) {
        this.IsEnabledMessageCompanion = identityArrayMap;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object p0) {
        if (p0 == null) {
            return false;
        }
        IdentityArrayMap<Key, Value> identityArrayMap = this.IsEnabledMessageCompanion;
        int iColorUtilsCompanion = identityArrayMap.ColorUtilsCompanion(p0);
        return (iColorUtilsCompanion >= 0 ? identityArrayMap.FlutterError[iColorUtilsCompanion] : null) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object p0) {
        return ArraysKt.contains(this.IsEnabledMessageCompanion.FlutterError, p0);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<Key, Value>> entrySet() {
        return new IdentityArrayMap$asMap$1$entries$1(this.IsEnabledMessageCompanion);
    }

    @Override // java.util.Map
    public final Value get(Object p0) {
        IdentityArrayMap<Key, Value> identityArrayMap;
        int iColorUtilsCompanion;
        if (p0 != null && (iColorUtilsCompanion = (identityArrayMap = this.IsEnabledMessageCompanion).ColorUtilsCompanion(p0)) >= 0) {
            return (Value) identityArrayMap.FlutterError[iColorUtilsCompanion];
        }
        return null;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion == 0;
    }

    @Override // java.util.Map
    public final Set<Key> keySet() {
        return new IdentityArrayMap$asMap$1$keys$1(this.IsEnabledMessageCompanion);
    }

    @Override // java.util.Map
    public final Collection<Value> values() {
        return new IdentityArrayMap$asMap$1$values$1(this.IsEnabledMessageCompanion);
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super Key, ? super Value, ? extends Value> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Key key, Value value, Value value2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Value replace(Key key, Value value) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Value remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Value putIfAbsent(Key key, Value value) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends Key, ? extends Value> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Value put(Key key, Value value) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Value merge(Key key, Value value, BiFunction<? super Value, ? super Value, ? extends Value> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Value computeIfPresent(Key key, BiFunction<? super Key, ? super Value, ? extends Value> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Value computeIfAbsent(Key key, Function<? super Key, ? extends Value> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Value compute(Key key, BiFunction<? super Key, ? super Value, ? extends Value> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
