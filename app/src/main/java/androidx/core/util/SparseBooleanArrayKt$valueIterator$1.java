package androidx.core.util;

import android.util.SparseBooleanArray;
import kotlin.Metadata;
import kotlin.collections.BooleanIterator;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004R\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/core/util/SparseBooleanArrayKt$valueIterator$1;", "Lkotlin/collections/BooleanIterator;", "", "hasNext", "()Z", "nextBoolean", "", "FlutterError", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SparseBooleanArrayKt$valueIterator$1 extends BooleanIterator {
    public int FlutterError;
    final /* synthetic */ SparseBooleanArray IsEnabledMessage;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.FlutterError < this.IsEnabledMessage.size();
    }

    @Override // kotlin.collections.BooleanIterator
    public final boolean nextBoolean() {
        SparseBooleanArray sparseBooleanArray = this.IsEnabledMessage;
        int i = this.FlutterError;
        this.FlutterError = i + 1;
        return sparseBooleanArray.valueAt(i);
    }
}
