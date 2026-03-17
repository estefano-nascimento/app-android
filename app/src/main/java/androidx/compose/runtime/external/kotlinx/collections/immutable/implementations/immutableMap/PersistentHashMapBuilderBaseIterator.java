package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u00042\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005B;\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u001e\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00122\u000e\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00132\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001b\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0018\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilderBaseIterator;", "K", "V", "T", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBaseIterator;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "p0", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "p1", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;)V", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "", ProductAction.ACTION_REMOVE, "()V", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "p2", "p3", "ColorUtilsCompanion", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;Ljava/lang/Object;I)V", "ColorUtils", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "FlutterError", "I", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "", "IsEnabledMessage", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class PersistentHashMapBuilderBaseIterator<K, V, T> extends PersistentHashMapBaseIterator<K, V, T> implements Iterator<T>, KMutableIterator {
    private final PersistentHashMapBuilder<K, V> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private K FlutterError;

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBaseIterator, java.util.Iterator
    public T next() {
        if (this.ColorUtilsCompanion.IsEnabledMessage == this.IsEnabledMessageCompanion) {
            this.FlutterError = FlutterError();
            this.ColorUtils = true;
            return (T) super.next();
        }
        throw new ConcurrentModificationException();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBaseIterator, java.util.Iterator
    public void remove() {
        if (this.ColorUtils) {
            if (getIsEnabledMessage()) {
                K kFlutterError = FlutterError();
                TypeIntrinsics.asMutableMap(this.ColorUtilsCompanion).remove(this.FlutterError);
                ColorUtilsCompanion(kFlutterError != null ? kFlutterError.hashCode() : 0, this.ColorUtilsCompanion.ColorUtilsCompanion, kFlutterError, 0);
            } else {
                TypeIntrinsics.asMutableMap(this.ColorUtilsCompanion).remove(this.FlutterError);
            }
            this.FlutterError = null;
            this.ColorUtils = false;
            this.IsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessage;
            return;
        }
        throw new IllegalStateException();
    }

    public final void ColorUtils(K p0, V p1) {
        if (this.ColorUtilsCompanion.containsKey(p0)) {
            if (getIsEnabledMessage()) {
                K kFlutterError = FlutterError();
                this.ColorUtilsCompanion.put(p0, p1);
                ColorUtilsCompanion(kFlutterError != null ? kFlutterError.hashCode() : 0, this.ColorUtilsCompanion.ColorUtilsCompanion, kFlutterError, 0);
            } else {
                this.ColorUtilsCompanion.put(p0, p1);
            }
            this.IsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessage;
        }
    }

    private final void ColorUtilsCompanion(int p0, TrieNode<?, ?> p1, K p2, int p3) {
        while (true) {
            int i = p3 * 5;
            if (i > 30) {
                TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator = ColorUtilsCompanion()[p3];
                Object[] objArr = p1.ColorUtilsCompanion;
                int length = p1.ColorUtilsCompanion.length;
                trieNodeBaseIterator.IsEnabledMessage = objArr;
                trieNodeBaseIterator.ColorUtilsCompanion = length;
                trieNodeBaseIterator.FlutterError = 0;
                while (true) {
                    TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator2 = ColorUtilsCompanion()[p3];
                    int i2 = trieNodeBaseIterator2.FlutterError;
                    int i3 = trieNodeBaseIterator2.ColorUtilsCompanion;
                    CommonFunctionsKt.IsEnabledMessage();
                    if (!Intrinsics.areEqual(trieNodeBaseIterator2.IsEnabledMessage[trieNodeBaseIterator2.FlutterError], p2)) {
                        TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator3 = ColorUtilsCompanion()[p3];
                        int i4 = trieNodeBaseIterator3.FlutterError;
                        int i5 = trieNodeBaseIterator3.ColorUtilsCompanion;
                        CommonFunctionsKt.IsEnabledMessage();
                        trieNodeBaseIterator3.FlutterError += 2;
                    } else {
                        ColorUtils(p3);
                        return;
                    }
                }
            } else {
                int iIsEnabledMessage = 1 << TrieNodeKt.IsEnabledMessage(p0, i);
                if ((p1.FlutterError & iIsEnabledMessage) != 0) {
                    int iBitCount = Integer.bitCount(p1.FlutterError & (iIsEnabledMessage - 1)) * 2;
                    TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator4 = ColorUtilsCompanion()[p3];
                    Object[] objArr2 = p1.ColorUtilsCompanion;
                    int iBitCount2 = Integer.bitCount(p1.FlutterError) * 2;
                    trieNodeBaseIterator4.IsEnabledMessage = objArr2;
                    trieNodeBaseIterator4.ColorUtilsCompanion = iBitCount2;
                    trieNodeBaseIterator4.FlutterError = iBitCount;
                    ColorUtils(p3);
                    return;
                }
                int length2 = (p1.ColorUtilsCompanion.length - 1) - Integer.bitCount((iIsEnabledMessage - 1) & p1.ColorUtils);
                Object obj = p1.ColorUtilsCompanion[length2];
                Intrinsics.checkNotNull(obj, "");
                TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator5 = ColorUtilsCompanion()[p3];
                Object[] objArr3 = p1.ColorUtilsCompanion;
                int iBitCount3 = Integer.bitCount(p1.FlutterError) * 2;
                trieNodeBaseIterator5.IsEnabledMessage = objArr3;
                trieNodeBaseIterator5.ColorUtilsCompanion = iBitCount3;
                trieNodeBaseIterator5.FlutterError = length2;
                p3++;
                p1 = (TrieNode) obj;
            }
        }
    }

    public PersistentHashMapBuilderBaseIterator(PersistentHashMapBuilder<K, V> persistentHashMapBuilder, TrieNodeBaseIterator<K, V, T>[] trieNodeBaseIteratorArr) {
        super(persistentHashMapBuilder.ColorUtilsCompanion, trieNodeBaseIteratorArr);
        this.ColorUtilsCompanion = persistentHashMapBuilder;
        this.IsEnabledMessageCompanion = persistentHashMapBuilder.IsEnabledMessage;
    }
}
