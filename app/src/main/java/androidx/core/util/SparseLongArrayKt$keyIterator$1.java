package androidx.core.util;

import android.util.SparseLongArray;
import kotlin.Metadata;
import kotlin.collections.IntIterator;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Landroidx/core/util/SparseLongArrayKt$keyIterator$1;", "Lkotlin/collections/IntIterator;", "", "hasNext", "()Z", "", "nextInt", "()I", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SparseLongArrayKt$keyIterator$1 extends IntIterator {
    final /* synthetic */ SparseLongArray FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public int ColorUtilsCompanion;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ColorUtilsCompanion < this.FlutterError.size();
    }

    @Override // kotlin.collections.IntIterator
    public final int nextInt() {
        SparseLongArray sparseLongArray = this.FlutterError;
        int i = this.ColorUtilsCompanion;
        this.ColorUtilsCompanion = i + 1;
        return sparseLongArray.keyAt(i);
    }
}
