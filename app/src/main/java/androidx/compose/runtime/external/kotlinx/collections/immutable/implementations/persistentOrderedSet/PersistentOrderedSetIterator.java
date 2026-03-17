package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet;

import io.ktor.http.LinkHeader;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B%\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u00058\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/PersistentOrderedSetIterator;", "E", "", "", "p0", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/Links;", "p1", "<init>", "(Ljava/lang/Object;Ljava/util/Map;)V", "", "hasNext", "()Z", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "", "IsEnabledMessage", "I", "ColorUtils", "()I", "IsEnabledMessageCompanion", "(I)V", "ColorUtilsCompanion", "Ljava/util/Map;", "Ljava/lang/Object;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class PersistentOrderedSetIterator<E> implements Iterator<E>, KMappedMarker {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Object FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Map<E, Links> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    public PersistentOrderedSetIterator(Object obj, Map<E, Links> map) {
        this.FlutterError = obj;
        this.IsEnabledMessageCompanion = map;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.ColorUtilsCompanion < this.IsEnabledMessageCompanion.size();
    }

    @Override // java.util.Iterator
    public E next() {
        if (hasNext()) {
            E e = (E) this.FlutterError;
            this.ColorUtilsCompanion++;
            Links links = this.IsEnabledMessageCompanion.get(e);
            if (links == null) {
                StringBuilder sb = new StringBuilder("Hash code of an element (");
                sb.append(e);
                sb.append(") has changed after it was added to the persistent set.");
                throw new ConcurrentModificationException(sb.toString());
            }
            this.FlutterError = links.getColorUtils();
            return e;
        }
        throw new NoSuchElementException();
    }

    public final void IsEnabledMessageCompanion(int i) {
        this.ColorUtilsCompanion = i;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
