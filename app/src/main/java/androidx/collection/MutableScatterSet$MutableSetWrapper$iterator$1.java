package androidx.collection;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u00020\n8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/collection/MutableScatterSet$MutableSetWrapper$iterator$1;", "", "", "hasNext", "()Z", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "", ProductAction.ACTION_REMOVE, "()V", "", "IsEnabledMessageCompanion", "I", "FlutterError", "", "IsEnabledMessage", "Ljava/util/Iterator;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableScatterSet$MutableSetWrapper$iterator$1<E> implements Iterator<E>, KMutableIterator {
    final /* synthetic */ MutableScatterSet<E> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Iterator<E> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int FlutterError = -1;

    MutableScatterSet$MutableSetWrapper$iterator$1(MutableScatterSet<E> mutableScatterSet) {
        this.ColorUtilsCompanion = mutableScatterSet;
        this.IsEnabledMessageCompanion = SequencesKt.iterator(new MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1(mutableScatterSet, this, null));
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.IsEnabledMessageCompanion.hasNext();
    }

    @Override // java.util.Iterator
    public final E next() {
        return this.IsEnabledMessageCompanion.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.FlutterError;
        if (i != -1) {
            this.ColorUtilsCompanion.ColorUtilsCompanion(i);
            this.FlutterError = -1;
        }
    }
}
