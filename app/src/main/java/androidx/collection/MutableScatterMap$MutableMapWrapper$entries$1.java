package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0010'\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010)\n\u0002\b\u0004\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0001J)\u0010\u0006\u001a\u00020\u00052\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000b\u001a\u00020\u00052\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0011\u001a\u00020\u00052\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0007J)\u0010\u0012\u001a\u00020\u00052\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0007"}, d2 = {"Landroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1;", "", "", "", "p0", "", "addAll", "(Ljava/util/Collection;)Z", "", "clear", "()V", "containsAll", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "removeAll", "retainAll"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableScatterMap$MutableMapWrapper$entries$1<K, V> implements Set<Map.Entry<K, V>>, KMutableSet {
    final /* synthetic */ MutableScatterMap<K, V> IsEnabledMessageCompanion;

    MutableScatterMap$MutableMapWrapper$entries$1(MutableScatterMap<K, V> mutableScatterMap) {
        this.IsEnabledMessageCompanion = mutableScatterMap;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* synthetic */ boolean add(Object obj) {
        Intrinsics.checkNotNullParameter((Map.Entry) obj, "");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        if (!TypeIntrinsics.isMutableMapEntry(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(entry, "");
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion((K) entry.getKey()), entry.getValue());
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0085, code lost:
    
        r3 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0090, code lost:
    
        if (((r9 & ((~r9) << 6)) & (-9187201950435737472L)) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0092, code lost:
    
        r13 = -1;
     */
    @Override // java.util.Set, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean remove(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            boolean r1 = kotlin.jvm.internal.TypeIntrinsics.isMutableMapEntry(r20)
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r1 = r20
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.String r3 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            androidx.collection.MutableScatterMap<K, V> r3 = r0.IsEnabledMessageCompanion
            androidx.collection.ScatterMap r3 = (androidx.collection.ScatterMap) r3
            java.lang.Object r4 = r1.getKey()
            if (r4 == 0) goto L22
            int r5 = r4.hashCode()
            goto L23
        L22:
            r5 = r2
        L23:
            r6 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r5 = r5 * r6
            int r6 = r5 << 16
            r5 = r5 ^ r6
            int r6 = r3.ColorUtilsCompanion
            int r7 = r5 >>> 7
            r7 = r7 & r6
            r8 = r2
        L30:
            long[] r9 = r3.FlutterError
            int r10 = r7 >> 3
            r11 = r7 & 7
            int r11 = r11 << 3
            r12 = r9[r10]
            r14 = 1
            int r10 = r10 + r14
            r15 = r9[r10]
            int r9 = 64 - r11
            long r9 = r15 << r9
            long r14 = (long) r11
            long r14 = -r14
            r16 = 63
            long r14 = r14 >> r16
            long r9 = r9 & r14
            long r11 = r12 >>> r11
            long r9 = r9 | r11
            r11 = r5 & 127(0x7f, float:1.78E-43)
            long r11 = (long) r11
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r11 = r11 * r13
            long r11 = r11 ^ r9
            r16 = r3
            long r2 = ~r11
            long r11 = r11 - r13
            long r2 = r2 & r11
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r11
        L61:
            r13 = 0
            int r17 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            if (r17 == 0) goto L85
            int r13 = java.lang.Long.numberOfTrailingZeros(r2)
            int r13 = r13 >> 3
            int r13 = r13 + r7
            r13 = r13 & r6
            r14 = r16
            java.lang.Object[] r15 = r14.IsEnabledMessage
            r15 = r15[r13]
            boolean r15 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r4)
            if (r15 == 0) goto L7c
            goto L93
        L7c:
            r17 = 1
            long r17 = r2 - r17
            long r2 = r2 & r17
            r16 = r14
            goto L61
        L85:
            r3 = r16
            long r13 = ~r9
            r2 = 6
            long r13 = r13 << r2
            long r9 = r9 & r13
            long r9 = r9 & r11
            r11 = 0
            int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r2 == 0) goto Lae
            r13 = -1
        L93:
            if (r13 < 0) goto Lac
            androidx.collection.MutableScatterMap<K, V> r2 = r0.IsEnabledMessageCompanion
            java.lang.Object[] r2 = r2.IsEnabledMessageCompanion
            r2 = r2[r13]
            java.lang.Object r1 = r1.getValue()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 == 0) goto Lac
            androidx.collection.MutableScatterMap<K, V> r1 = r0.IsEnabledMessageCompanion
            r1.IsEnabledMessageCompanion(r13)
            r1 = 1
            return r1
        Lac:
            r2 = 0
            return r2
        Lae:
            r2 = 0
            int r8 = r8 + 8
            int r7 = r7 + r8
            r7 = r7 & r6
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1.remove(java.lang.Object):boolean");
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return this.IsEnabledMessageCompanion.ColorUtils;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new MutableScatterMap$MutableMapWrapper$entries$1$iterator$1(this.IsEnabledMessageCompanion);
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.IsEnabledMessageCompanion.ColorUtils();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Collection<? extends Object> collection = p0;
        MutableScatterMap<K, V> mutableScatterMap = this.IsEnabledMessageCompanion;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!Intrinsics.areEqual(mutableScatterMap.IsEnabledMessageCompanion((K) entry.getKey()), entry.getValue())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection<? extends Map.Entry<K, V>> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> p0) {
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "");
        MutableScatterMap<K, V> mutableScatterMap = this.IsEnabledMessageCompanion;
        long[] jArr = mutableScatterMap.FlutterError;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            boolean z2 = false;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8;
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            Iterator<? extends Object> it = p0.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    if (!Intrinsics.areEqual(entry.getKey(), mutableScatterMap.IsEnabledMessage[i5]) || !Intrinsics.areEqual(entry.getValue(), mutableScatterMap.IsEnabledMessageCompanion[i5])) {
                                    }
                                } else {
                                    mutableScatterMap.IsEnabledMessageCompanion(i5);
                                    z2 = true;
                                    break;
                                }
                            }
                        }
                        j >>= 8;
                        i4++;
                        i2 = 8;
                    }
                    if (i3 != i2) {
                        return z2;
                    }
                }
                if (i == length) {
                    z = z2;
                    break;
                }
                i++;
            }
        } else {
            z = false;
        }
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> p0) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(p0, "");
        MutableScatterMap<K, V> mutableScatterMap = this.IsEnabledMessageCompanion;
        long[] jArr = mutableScatterMap.FlutterError;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            Iterator<? extends Object> it = p0.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                if (Intrinsics.areEqual(entry.getKey(), mutableScatterMap.IsEnabledMessage[i6]) && Intrinsics.areEqual(entry.getValue(), mutableScatterMap.IsEnabledMessageCompanion[i6])) {
                                    mutableScatterMap.IsEnabledMessageCompanion(i6);
                                    z2 = true;
                                    break;
                                }
                            }
                            i = 8;
                        } else {
                            i = i3;
                        }
                        j >>= i;
                        i5++;
                        i3 = i;
                    }
                    if (i4 != i3) {
                        return z2;
                    }
                }
                if (i2 == length) {
                    z = z2;
                    break;
                }
                i2++;
            }
        } else {
            z = false;
        }
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.IsEnabledMessageCompanion.ColorUtils == 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "");
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }
}
