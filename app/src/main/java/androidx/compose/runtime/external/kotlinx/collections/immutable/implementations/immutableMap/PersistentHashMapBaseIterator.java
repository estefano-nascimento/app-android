package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import io.ktor.http.LinkHeader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B;\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u001e\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\rR\u0016\u0010\u0019\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0018R2\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b0\u00078\u0005X\u0084\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u001c\u0010\u0015\u001a\u00020\u00148\u0004@\u0005X\u0085\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\"\u0004\b\u001c\u0010\u001e"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBaseIterator;", "K", "V", "T", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "p0", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "p1", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;)V", "FlutterError", "()Ljava/lang/Object;", "", "IsEnabledMessageCompanion", "()V", "", "hasNext", "()Z", "", "ColorUtilsCompanion", "(I)I", LinkHeader.Rel.Next, "Z", "IsEnabledMessage", "[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "()[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "ColorUtils", "I", "(I)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class PersistentHashMapBaseIterator<K, V, T> implements Iterator<T>, KMappedMarker {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TrieNodeBaseIterator<K, V, T>[] IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean IsEnabledMessage = true;

    public PersistentHashMapBaseIterator(TrieNode<K, V> trieNode, TrieNodeBaseIterator<K, V, T>[] trieNodeBaseIteratorArr) {
        this.IsEnabledMessageCompanion = trieNodeBaseIteratorArr;
        TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator = trieNodeBaseIteratorArr[0];
        Object[] objArr = trieNode.ColorUtilsCompanion;
        int iBitCount = Integer.bitCount(trieNode.FlutterError) * 2;
        trieNodeBaseIterator.IsEnabledMessage = objArr;
        trieNodeBaseIterator.ColorUtilsCompanion = iBitCount;
        trieNodeBaseIterator.FlutterError = 0;
        this.ColorUtilsCompanion = 0;
        IsEnabledMessageCompanion();
    }

    private final int ColorUtilsCompanion(int p0) {
        while (true) {
            TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator = this.IsEnabledMessageCompanion[p0];
            if (trieNodeBaseIterator.FlutterError < trieNodeBaseIterator.ColorUtilsCompanion) {
                return p0;
            }
            if (!this.IsEnabledMessageCompanion[p0].IsEnabledMessage()) {
                return -1;
            }
            TrieNode<? extends K, ? extends V> trieNodeColorUtils = this.IsEnabledMessageCompanion[p0].ColorUtils();
            if (p0 == 6) {
                TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator2 = this.IsEnabledMessageCompanion[p0 + 1];
                Object[] objArr = trieNodeColorUtils.ColorUtilsCompanion;
                int length = trieNodeColorUtils.ColorUtilsCompanion.length;
                trieNodeBaseIterator2.IsEnabledMessage = objArr;
                trieNodeBaseIterator2.ColorUtilsCompanion = length;
                trieNodeBaseIterator2.FlutterError = 0;
            } else {
                TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator3 = this.IsEnabledMessageCompanion[p0 + 1];
                Object[] objArr2 = trieNodeColorUtils.ColorUtilsCompanion;
                int iBitCount = Integer.bitCount(trieNodeColorUtils.FlutterError) * 2;
                trieNodeBaseIterator3.IsEnabledMessage = objArr2;
                trieNodeBaseIterator3.ColorUtilsCompanion = iBitCount;
                trieNodeBaseIterator3.FlutterError = 0;
            }
            p0++;
        }
    }

    private final void IsEnabledMessageCompanion() {
        TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator = this.IsEnabledMessageCompanion[this.ColorUtilsCompanion];
        if (trieNodeBaseIterator.FlutterError < trieNodeBaseIterator.ColorUtilsCompanion) {
            return;
        }
        for (int i = this.ColorUtilsCompanion; i >= 0; i--) {
            int iColorUtilsCompanion = ColorUtilsCompanion(i);
            if (iColorUtilsCompanion == -1 && this.IsEnabledMessageCompanion[i].IsEnabledMessage()) {
                TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator2 = this.IsEnabledMessageCompanion[i];
                trieNodeBaseIterator2.IsEnabledMessage();
                CommonFunctionsKt.IsEnabledMessage();
                trieNodeBaseIterator2.FlutterError++;
                iColorUtilsCompanion = ColorUtilsCompanion(i);
            }
            if (iColorUtilsCompanion != -1) {
                this.ColorUtilsCompanion = iColorUtilsCompanion;
                return;
            }
            if (i > 0) {
                TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator3 = this.IsEnabledMessageCompanion[i - 1];
                trieNodeBaseIterator3.IsEnabledMessage();
                CommonFunctionsKt.IsEnabledMessage();
                trieNodeBaseIterator3.FlutterError++;
            }
            TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator4 = this.IsEnabledMessageCompanion[i];
            TrieNode.Companion companion = TrieNode.INSTANCE;
            trieNodeBaseIterator4.IsEnabledMessage = TrieNode.Companion.IsEnabledMessageCompanion().ColorUtilsCompanion;
            trieNodeBaseIterator4.ColorUtilsCompanion = 0;
            trieNodeBaseIterator4.FlutterError = 0;
        }
        this.IsEnabledMessage = false;
    }

    protected final K FlutterError() {
        if (hasNext()) {
            TrieNodeBaseIterator<K, V, T> trieNodeBaseIterator = this.IsEnabledMessageCompanion[this.ColorUtilsCompanion];
            int i = trieNodeBaseIterator.FlutterError;
            int i2 = trieNodeBaseIterator.ColorUtilsCompanion;
            CommonFunctionsKt.IsEnabledMessage();
            return (K) trieNodeBaseIterator.IsEnabledMessage[trieNodeBaseIterator.FlutterError];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            T next = this.IsEnabledMessageCompanion[this.ColorUtilsCompanion].next();
            IsEnabledMessageCompanion();
            return next;
        }
        throw new NoSuchElementException();
    }

    protected final void ColorUtils(int i) {
        this.ColorUtilsCompanion = i;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.IsEnabledMessage;
    }

    protected final TrieNodeBaseIterator<K, V, T>[] ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
