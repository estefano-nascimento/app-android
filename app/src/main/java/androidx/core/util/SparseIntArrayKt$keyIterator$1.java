package androidx.core.util;

import android.util.SparseIntArray;
import kotlin.Metadata;
import kotlin.collections.IntIterator;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Landroidx/core/util/SparseIntArrayKt$keyIterator$1;", "Lkotlin/collections/IntIterator;", "", "hasNext", "()Z", "", "nextInt", "()I", "FlutterError", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SparseIntArrayKt$keyIterator$1 extends IntIterator {
    final /* synthetic */ SparseIntArray ColorUtilsCompanion;
    public int FlutterError;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.FlutterError < this.ColorUtilsCompanion.size();
    }

    @Override // kotlin.collections.IntIterator
    public final int nextInt() {
        SparseIntArray sparseIntArray = this.ColorUtilsCompanion;
        int i = this.FlutterError;
        this.FlutterError = i + 1;
        return sparseIntArray.keyAt(i);
    }
}
