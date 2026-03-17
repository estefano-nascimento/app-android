package androidx.collection;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H$¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0003H$¢\u0006\u0004\b\u0011\u0010\u0006R\u0016\u0010\u0011\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014"}, d2 = {"Landroidx/collection/IndexBasedArrayIterator;", "T", "", "", "p0", "<init>", "(I)V", "ColorUtils", "(I)Ljava/lang/Object;", "", "hasNext", "()Z", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "", ProductAction.ACTION_REMOVE, "()V", "FlutterError", "Z", "IsEnabledMessage", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class IndexBasedArrayIterator<T> implements Iterator<T>, KMutableIterator {
    private int ColorUtils;
    private boolean FlutterError;
    private int IsEnabledMessage;

    protected abstract T ColorUtils(int p0);

    protected abstract void FlutterError(int p0);

    public IndexBasedArrayIterator(int i) {
        this.ColorUtils = i;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        T tColorUtils = ColorUtils(this.IsEnabledMessage);
        this.IsEnabledMessage++;
        this.FlutterError = true;
        return tColorUtils;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.FlutterError) {
            throw new IllegalStateException("Call next() before removing an element.".toString());
        }
        int i = this.IsEnabledMessage - 1;
        this.IsEnabledMessage = i;
        FlutterError(i);
        this.ColorUtils--;
        this.FlutterError = false;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.IsEnabledMessage < this.ColorUtils;
    }
}
