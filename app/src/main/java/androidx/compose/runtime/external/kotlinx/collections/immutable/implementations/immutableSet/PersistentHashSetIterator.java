package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import io.ktor.http.LinkHeader;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\bR\u0016\u0010\u0010\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R&\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\u00158\u0005X\u0084\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0010\u0010\u0018R\u001c\u0010\u0007\u001a\u00020\u000f8\u0004@\u0005X\u0085\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u0019\"\u0004\b\u0013\u0010\u001a"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetIterator;", "E", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "p0", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;)V", "ColorUtils", "()Ljava/lang/Object;", "", "IsEnabledMessageCompanion", "()V", "", "hasNext", "()Z", "", "FlutterError", "(I)I", LinkHeader.Rel.Next, "IsEnabledMessage", "Z", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNodeIterator;", "Ljava/util/List;", "()Ljava/util/List;", "I", "(I)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class PersistentHashSetIterator<E> implements Iterator<E>, KMappedMarker {
    private int ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<TrieNodeIterator<E>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean FlutterError;

    public PersistentHashSetIterator(TrieNode<E> trieNode) {
        List<TrieNodeIterator<E>> listMutableListOf = CollectionsKt.mutableListOf(new TrieNodeIterator());
        this.IsEnabledMessageCompanion = listMutableListOf;
        this.FlutterError = true;
        TrieNodeIterator.FlutterError(listMutableListOf.get(0), trieNode.IsEnabledMessageCompanion);
        this.ColorUtils = 0;
        IsEnabledMessageCompanion();
    }

    private final int FlutterError(int p0) {
        while (true) {
            TrieNodeIterator<E> trieNodeIterator = this.IsEnabledMessageCompanion.get(p0);
            if (trieNodeIterator.FlutterError < trieNodeIterator.ColorUtilsCompanion.length && !(trieNodeIterator.ColorUtilsCompanion[trieNodeIterator.FlutterError] instanceof TrieNode)) {
                return p0;
            }
            TrieNodeIterator<E> trieNodeIterator2 = this.IsEnabledMessageCompanion.get(p0);
            if (trieNodeIterator2.FlutterError >= trieNodeIterator2.ColorUtilsCompanion.length || !(trieNodeIterator2.ColorUtilsCompanion[trieNodeIterator2.FlutterError] instanceof TrieNode)) {
                return -1;
            }
            TrieNode<? extends E> trieNodeFlutterError = this.IsEnabledMessageCompanion.get(p0).FlutterError();
            p0++;
            if (p0 == this.IsEnabledMessageCompanion.size()) {
                this.IsEnabledMessageCompanion.add(new TrieNodeIterator<>());
            }
            TrieNodeIterator.FlutterError(this.IsEnabledMessageCompanion.get(p0), trieNodeFlutterError.IsEnabledMessageCompanion);
        }
    }

    private final void IsEnabledMessageCompanion() {
        TrieNodeIterator<E> trieNodeIterator = this.IsEnabledMessageCompanion.get(this.ColorUtils);
        if (trieNodeIterator.FlutterError >= trieNodeIterator.ColorUtilsCompanion.length || (trieNodeIterator.ColorUtilsCompanion[trieNodeIterator.FlutterError] instanceof TrieNode)) {
            for (int i = this.ColorUtils; i >= 0; i--) {
                int iFlutterError = FlutterError(i);
                if (iFlutterError == -1) {
                    TrieNodeIterator<E> trieNodeIterator2 = this.IsEnabledMessageCompanion.get(i);
                    if (trieNodeIterator2.FlutterError < trieNodeIterator2.ColorUtilsCompanion.length) {
                        TrieNodeIterator<E> trieNodeIterator3 = this.IsEnabledMessageCompanion.get(i);
                        int i2 = trieNodeIterator3.FlutterError;
                        int length = trieNodeIterator3.ColorUtilsCompanion.length;
                        CommonFunctionsKt.IsEnabledMessage();
                        trieNodeIterator3.FlutterError++;
                        iFlutterError = FlutterError(i);
                    }
                }
                if (iFlutterError != -1) {
                    this.ColorUtils = iFlutterError;
                    return;
                }
                if (i > 0) {
                    TrieNodeIterator<E> trieNodeIterator4 = this.IsEnabledMessageCompanion.get(i - 1);
                    int i3 = trieNodeIterator4.FlutterError;
                    int length2 = trieNodeIterator4.ColorUtilsCompanion.length;
                    CommonFunctionsKt.IsEnabledMessage();
                    trieNodeIterator4.FlutterError++;
                }
                TrieNodeIterator<E> trieNodeIterator5 = this.IsEnabledMessageCompanion.get(i);
                TrieNode.Companion companion = TrieNode.INSTANCE;
                trieNodeIterator5.ColorUtilsCompanion = TrieNode.Companion.IsEnabledMessageCompanion().IsEnabledMessageCompanion;
                trieNodeIterator5.FlutterError = 0;
            }
            this.FlutterError = false;
        }
    }

    @Override // java.util.Iterator
    public E next() {
        if (!this.FlutterError) {
            throw new NoSuchElementException();
        }
        TrieNodeIterator<E> trieNodeIterator = this.IsEnabledMessageCompanion.get(this.ColorUtils);
        if (trieNodeIterator.FlutterError < trieNodeIterator.ColorUtilsCompanion.length) {
            Object obj = trieNodeIterator.ColorUtilsCompanion[trieNodeIterator.FlutterError];
        }
        CommonFunctionsKt.IsEnabledMessage();
        Object[] objArr = trieNodeIterator.ColorUtilsCompanion;
        int i = trieNodeIterator.FlutterError;
        trieNodeIterator.FlutterError = i + 1;
        E e = (E) objArr[i];
        IsEnabledMessageCompanion();
        return e;
    }

    protected final E ColorUtils() {
        hasNext();
        CommonFunctionsKt.IsEnabledMessage();
        TrieNodeIterator<E> trieNodeIterator = this.IsEnabledMessageCompanion.get(this.ColorUtils);
        if (trieNodeIterator.FlutterError < trieNodeIterator.ColorUtilsCompanion.length) {
            Object obj = trieNodeIterator.ColorUtilsCompanion[trieNodeIterator.FlutterError];
        }
        CommonFunctionsKt.IsEnabledMessage();
        return (E) trieNodeIterator.ColorUtilsCompanion[trieNodeIterator.FlutterError];
    }

    protected final void IsEnabledMessage(int i) {
        this.ColorUtils = i;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.FlutterError;
    }

    protected final List<TrieNodeIterator<E>> FlutterError() {
        return this.IsEnabledMessageCompanion;
    }
}
