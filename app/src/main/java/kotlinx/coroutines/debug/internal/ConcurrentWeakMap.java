package kotlinx.coroutines.debug.internal;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.common.util.concurrent.Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.ContentDisposition;
import io.ktor.http.LinkHeader;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.AbstractMutableMap;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.debug.internal.ConcurrentWeakMap;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0004:\u0003()*B\u000f\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0014\u0010\u0019\u001a\u00020\u001a2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u001aH\u0002J\u0018\u0010\u001f\u001a\u0004\u0018\u00018\u00012\u0006\u0010 \u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010!J\u001f\u0010\"\u001a\u0004\u0018\u00018\u00012\u0006\u0010 \u001a\u00028\u00002\u0006\u0010#\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010$J!\u0010%\u001a\u0004\u0018\u00018\u00012\u0006\u0010 \u001a\u00028\u00002\b\u0010#\u001a\u0004\u0018\u00018\u0001H\u0002¢\u0006\u0002\u0010$J\u0017\u0010&\u001a\u0004\u0018\u00018\u00012\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010!J\u0006\u0010'\u001a\u00020\u001aR\t\u0010\b\u001a\u00020\tX\u0082\u0004R\u001f\u0010\n\u001a\u0018\u0012\u0014\u0012\u00120\fR\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00000\u000bX\u0082\u0004R&\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f0\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "K", "", "V", "Lkotlin/collections/AbstractMutableMap;", "weakRefQueue", "", "(Z)V", "_size", "Lkotlinx/atomicfu/AtomicInt;", "core", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "getEntries", "()Ljava/util/Set;", UserMetadata.KEYDATA_FILENAME, "getKeys", ContentDisposition.Parameters.Size, "", "getSize", "()I", "Ljava/lang/ref/ReferenceQueue;", "cleanWeakRef", "", "w", "Lkotlinx/coroutines/debug/internal/HashedWeakRef;", "clear", "decrementSize", "get", Constants.KEY, "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "value", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putSynchronized", ProductAction.ACTION_REMOVE, "runWeakRefQueueCleaningLoopUntilInterrupted", "Core", "Entry", "KeyValueSet", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ConcurrentWeakMap<K, V> extends AbstractMutableMap<K, V> {
    final ReferenceQueue<K> ColorUtils;

    @Volatile
    private volatile int _size;

    @Volatile
    private volatile Object core;
    private static final AtomicIntegerFieldUpdater FlutterError = AtomicIntegerFieldUpdater.newUpdater(ConcurrentWeakMap.class, "_size");
    static final AtomicReferenceFieldUpdater ColorUtilsCompanion = AtomicReferenceFieldUpdater.newUpdater(ConcurrentWeakMap.class, Object.class, "core");

    public static final /* synthetic */ void FlutterError(ConcurrentWeakMap concurrentWeakMap) {
        FlutterError.decrementAndGet(concurrentWeakMap);
    }

    public /* synthetic */ ConcurrentWeakMap(byte b) {
        this(false);
    }

    public ConcurrentWeakMap(boolean z) {
        this.core = new Core(16);
        this.ColorUtils = z ? new ReferenceQueue<>() : null;
    }

    @Override // kotlin.collections.AbstractMutableMap
    /* JADX INFO: renamed from: getSize */
    public final int getWakelockPlusApiCompanion() {
        return FlutterError.get(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object key) {
        if (key == null) {
            return null;
        }
        Core core = (Core) ColorUtilsCompanion.get(this);
        int iHashCode = (key.hashCode() * (-1640531527)) >>> core.ColorUtils;
        while (true) {
            HashedWeakRef hashedWeakRef = (HashedWeakRef) core.IsEnabledMessageCompanion.get(iHashCode);
            if (hashedWeakRef == null) {
                return null;
            }
            T t = hashedWeakRef.get();
            if (Intrinsics.areEqual(key, t)) {
                V v = (V) core.IsEnabledMessage.get(iHashCode);
                return v instanceof Marked ? (V) ((Marked) v).IsEnabledMessage : v;
            }
            if (t == 0) {
                core.ColorUtils(iHashCode);
            }
            if (iHashCode == 0) {
                iHashCode = core.FlutterError;
            }
            iHashCode--;
        }
    }

    @Override // kotlin.collections.AbstractMutableMap, java.util.AbstractMap, java.util.Map
    public final V put(K key, V value) {
        V vFlutterError = (V) Core.ColorUtils((Core) ColorUtilsCompanion.get(this), key, value);
        if (vFlutterError == ConcurrentWeakMapKt.ColorUtilsCompanion) {
            vFlutterError = FlutterError(key, value);
        }
        if (vFlutterError == null) {
            FlutterError.incrementAndGet(this);
        }
        return vFlutterError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object key) {
        if (key == 0) {
            return null;
        }
        V vFlutterError = (V) Core.ColorUtils((Core) ColorUtilsCompanion.get(this), key, null);
        if (vFlutterError == ConcurrentWeakMapKt.ColorUtilsCompanion) {
            vFlutterError = FlutterError(key, null);
        }
        if (vFlutterError != null) {
            FlutterError.decrementAndGet(this);
        }
        return vFlutterError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final V FlutterError(K k, V v) {
        V v2;
        Core core;
        int i;
        Object obj;
        synchronized (this) {
            Core core2 = (Core) ColorUtilsCompanion.get(this);
            while (true) {
                v2 = (V) Core.ColorUtils(core2, k, v);
                if (v2 == ConcurrentWeakMapKt.ColorUtilsCompanion) {
                    while (true) {
                        core = ConcurrentWeakMap.this.new Core(Integer.highestOneBit(RangesKt.coerceAtLeast(ConcurrentWeakMap.this.size(), 4)) * 4);
                        int i2 = core2.FlutterError;
                        while (i < i2) {
                            HashedWeakRef hashedWeakRef = (HashedWeakRef) core2.IsEnabledMessageCompanion.get(i);
                            Object obj2 = hashedWeakRef != null ? hashedWeakRef.get() : null;
                            if (hashedWeakRef != null && obj2 == null) {
                                core2.ColorUtils(i);
                            }
                            while (true) {
                                obj = core2.IsEnabledMessage.get(i);
                                if (obj instanceof Marked) {
                                    obj = ((Marked) obj).IsEnabledMessage;
                                    break;
                                }
                                if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(core2.IsEnabledMessage, i, obj, ConcurrentWeakMapKt.FlutterError(obj))) {
                                    break;
                                }
                            }
                            i = (obj2 == null || obj == null || core.FlutterError(obj2, obj, hashedWeakRef) != ConcurrentWeakMapKt.ColorUtilsCompanion) ? i + 1 : 0;
                        }
                    }
                    ColorUtilsCompanion.set(this, core);
                    core2 = core;
                }
            }
        }
        return v2;
    }

    @Override // kotlin.collections.AbstractMutableMap
    public final Set<K> getKeys() {
        return new KeyValueSet(new Function2<K, V, K>() { // from class: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$keys$1
            @Override // kotlin.jvm.functions.Function2
            public final K invoke(K k, V v) {
                return k;
            }
        });
    }

    @Override // kotlin.collections.AbstractMutableMap
    public final Set<Map.Entry<K, V>> getEntries() {
        return new KeyValueSet(new Function2<K, V, Map.Entry<K, V>>() { // from class: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$entries$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Map.Entry<K, V> invoke(K k, V v) {
                return new ConcurrentWeakMap.Entry(k, v);
            }
        });
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001:\u0001!B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0007J\u0015\u0010\u0010\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003H\u0002J,\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00170\u0016\"\u0004\b\u0002\u0010\u00172\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u0002H\u00170\u0019J1\u0010\u001a\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00028\u00002\b\u0010\u001b\u001a\u0004\u0018\u00018\u00012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00120\u0000R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001fJ\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00070\u0006X\u0082\u0004R\t\u0010\b\u001a\u00020\tX\u0082\u0004R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006X\u0082\u0004¨\u0006\""}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core;", "", "allocated", "", "(Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;I)V", UserMetadata.KEYDATA_FILENAME, "Lkotlinx/atomicfu/AtomicArray;", "Lkotlinx/coroutines/debug/internal/HashedWeakRef;", "load", "Lkotlinx/atomicfu/AtomicInt;", "shift", "threshold", "values", "cleanWeakRef", "", "weakRef", "getImpl", Constants.KEY, "(Ljava/lang/Object;)Ljava/lang/Object;", FirebaseAnalytics.Param.INDEX, "hash", "keyValueIterator", "", "E", "factory", "Lkotlin/Function2;", "putImpl", "value", "weakKey0", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlinx/coroutines/debug/internal/HashedWeakRef;)Ljava/lang/Object;", "rehash", "Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "removeCleanedAt", "KeyValueIterator", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class Core {
        private static final AtomicIntegerFieldUpdater ToggleMessageCompanion = AtomicIntegerFieldUpdater.newUpdater(Core.class, "load");
        final int ColorUtils;
        final int FlutterError;
        final AtomicReferenceArray IsEnabledMessage;
        final AtomicReferenceArray IsEnabledMessageCompanion;
        private final int WakelockPlusApiCompanion;

        @Volatile
        private volatile int load;

        public Core(int i) {
            this.FlutterError = i;
            this.ColorUtils = Integer.numberOfLeadingZeros(i) + 1;
            this.WakelockPlusApiCompanion = (i * 2) / 3;
            this.IsEnabledMessageCompanion = new AtomicReferenceArray(i);
            this.IsEnabledMessage = new AtomicReferenceArray(i);
        }

        final void ColorUtils(int i) {
            Object obj;
            do {
                obj = this.IsEnabledMessage.get(i);
                if (obj == null || (obj instanceof Marked)) {
                    return;
                }
            } while (!Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(this.IsEnabledMessage, i, obj, null));
            ConcurrentWeakMap.FlutterError(ConcurrentWeakMap.this);
        }

        public static /* synthetic */ Object ColorUtils(Core core, Object obj, Object obj2) {
            return core.FlutterError(obj, obj2, null);
        }

        public final Object FlutterError(K k, V v, HashedWeakRef<K> hashedWeakRef) {
            int i;
            Object obj;
            int iHashCode = (k.hashCode() * (-1640531527)) >>> this.ColorUtils;
            boolean z = false;
            while (true) {
                HashedWeakRef hashedWeakRef2 = (HashedWeakRef) this.IsEnabledMessageCompanion.get(iHashCode);
                if (hashedWeakRef2 != null) {
                    T t = hashedWeakRef2.get();
                    if (!Intrinsics.areEqual(k, t)) {
                        if (t == 0) {
                            ColorUtils(iHashCode);
                        }
                        if (iHashCode == 0) {
                            iHashCode = this.FlutterError;
                        }
                        iHashCode--;
                    } else if (z) {
                        ToggleMessageCompanion.decrementAndGet(this);
                    }
                } else if (v != null) {
                    if (!z) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ToggleMessageCompanion;
                        do {
                            i = atomicIntegerFieldUpdater.get(this);
                            if (i >= this.WakelockPlusApiCompanion) {
                                return ConcurrentWeakMapKt.ColorUtilsCompanion;
                            }
                        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1));
                        z = true;
                    }
                    if (hashedWeakRef == null) {
                        hashedWeakRef = new HashedWeakRef<>(k, ConcurrentWeakMap.this.ColorUtils);
                    }
                    if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(this.IsEnabledMessageCompanion, iHashCode, null, hashedWeakRef)) {
                        break;
                    }
                } else {
                    return null;
                }
            }
            do {
                obj = this.IsEnabledMessage.get(iHashCode);
                if (obj instanceof Marked) {
                    return ConcurrentWeakMapKt.ColorUtilsCompanion;
                }
            } while (!Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(this.IsEnabledMessage, iHashCode, obj, v));
            return obj;
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0004\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B!\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR&\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0012\u001a\u00028\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010\u0016"}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core$KeyValueIterator;", "E", "", "Lkotlin/Function2;", "p0", "<init>", "(Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core;Lkotlin/jvm/functions/Function2;)V", "", "ColorUtils", "()V", "", "hasNext", "()Z", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "FlutterError", "Lkotlin/jvm/functions/Function2;", "", "IsEnabledMessageCompanion", "I", "IsEnabledMessage", "ColorUtilsCompanion", "Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
        final class KeyValueIterator<E> implements Iterator<E>, KMutableIterator {

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private V IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private K ColorUtils;
            private final Function2<K, V, E> FlutterError;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private int IsEnabledMessage = -1;

            /* JADX WARN: Multi-variable type inference failed */
            public KeyValueIterator(Function2<? super K, ? super V, ? extends E> function2) {
                this.FlutterError = function2;
                ColorUtils();
            }

            private final void ColorUtils() {
                K k;
                while (true) {
                    int i = this.IsEnabledMessage + 1;
                    this.IsEnabledMessage = i;
                    if (i >= Core.this.FlutterError) {
                        return;
                    }
                    HashedWeakRef hashedWeakRef = (HashedWeakRef) Core.this.IsEnabledMessageCompanion.get(this.IsEnabledMessage);
                    if (hashedWeakRef != null && (k = (K) hashedWeakRef.get()) != null) {
                        this.ColorUtils = k;
                        Object obj = (V) Core.this.IsEnabledMessage.get(this.IsEnabledMessage);
                        if (obj instanceof Marked) {
                            obj = (V) ((Marked) obj).IsEnabledMessage;
                        }
                        if (obj != null) {
                            this.IsEnabledMessageCompanion = (V) obj;
                            return;
                        }
                    }
                }
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.IsEnabledMessage < Core.this.FlutterError;
            }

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
            @Override // java.util.Iterator
            public final E next() {
                if (this.IsEnabledMessage >= Core.this.FlutterError) {
                    throw new NoSuchElementException();
                }
                Function2<K, V, E> function2 = this.FlutterError;
                K k = this.ColorUtils;
                if (k == false) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    k = (K) Unit.INSTANCE;
                }
                V v = this.IsEnabledMessageCompanion;
                if (v == false) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    v = (V) Unit.INSTANCE;
                }
                E e = (E) function2.invoke(k, v);
                ColorUtils();
                return e;
            }

            @Override // java.util.Iterator
            public final /* synthetic */ void remove() {
                ConcurrentWeakMapKt.ColorUtilsCompanion();
                throw new KotlinNothingValueException();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\b\u000e\b\u0002\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0002\u0012\u0006\u0010\u0005\u001a\u00028\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00028\u00032\u0006\u0010\u0004\u001a\u00028\u0003H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000e\u001a\u00028\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00028\u00038\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\r"}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Entry;", "K", "V", "", "p0", "p1", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "ColorUtils", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "FlutterError", "ColorUtilsCompanion", "getValue", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Entry<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final K FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final V IsEnabledMessageCompanion;

        public Entry(K k, V v) {
            this.FlutterError = k;
            this.IsEnabledMessageCompanion = v;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V p0) {
            ConcurrentWeakMapKt.ColorUtilsCompanion();
            throw new KotlinNothingValueException();
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.FlutterError;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0004\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B!\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR&\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00108WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$KeyValueSet;", "E", "Lkotlin/collections/AbstractMutableSet;", "Lkotlin/Function2;", "p0", "<init>", "(Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;Lkotlin/jvm/functions/Function2;)V", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "iterator", "()Ljava/util/Iterator;", "ColorUtils", "Lkotlin/jvm/functions/Function2;", "FlutterError", "", "getSize", "()I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class KeyValueSet<E> extends AbstractMutableSet<E> {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Function2<K, V, E> FlutterError;

        /* JADX WARN: Multi-variable type inference failed */
        public KeyValueSet(Function2<? super K, ? super V, ? extends E> function2) {
            this.FlutterError = function2;
        }

        @Override // kotlin.collections.AbstractMutableSet
        /* JADX INFO: renamed from: getSize */
        public final int getIsEnabledMessage() {
            return ConcurrentWeakMap.this.size();
        }

        @Override // kotlin.collections.AbstractMutableSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(E p0) {
            ConcurrentWeakMapKt.ColorUtilsCompanion();
            throw new KotlinNothingValueException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<E> iterator() {
            return ((Core) ConcurrentWeakMap.ColorUtilsCompanion.get(ConcurrentWeakMap.this)).new KeyValueIterator(this.FlutterError);
        }
    }

    public ConcurrentWeakMap() {
        this((byte) 0);
    }
}
