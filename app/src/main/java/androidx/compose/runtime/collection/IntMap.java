package androidx.compose.runtime.collection;

import android.util.SparseArray;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0017\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\u0005\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/runtime/collection/IntMap;", "E", "", "", "p0", "<init>", "(I)V", "Landroid/util/SparseArray;", "(Landroid/util/SparseArray;)V", "ColorUtilsCompanion", "Landroid/util/SparseArray;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IntMap<E> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final SparseArray<E> ColorUtils;

    private IntMap(SparseArray<E> sparseArray) {
        this.ColorUtils = sparseArray;
    }

    private IntMap(int i) {
        this(new SparseArray(i));
    }

    public /* synthetic */ IntMap(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
