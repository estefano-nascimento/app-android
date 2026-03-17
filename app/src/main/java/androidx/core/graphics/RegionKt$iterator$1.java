package androidx.core.graphics;

import android.graphics.Rect;
import android.graphics.RegionIterator;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Landroidx/core/graphics/RegionKt$iterator$1;", "", "Landroid/graphics/Rect;", "", "hasNext", "()Z", "ColorUtils", "Z", "Landroid/graphics/RegionIterator;", "IsEnabledMessageCompanion", "Landroid/graphics/RegionIterator;", "ColorUtilsCompanion", "IsEnabledMessage", "Landroid/graphics/Rect;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RegionKt$iterator$1 implements Iterator<Rect>, KMappedMarker {
    private boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Rect FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RegionIterator ColorUtilsCompanion;

    @Override // java.util.Iterator
    public final /* synthetic */ Rect next() {
        if (this.ColorUtils) {
            Rect rect = new Rect(this.FlutterError);
            this.ColorUtils = this.ColorUtilsCompanion.next(this.FlutterError);
            return rect;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ColorUtils;
    }
}
