package androidx.core.util;

import android.util.SparseLongArray;
import kotlin.Metadata;
import kotlin.collections.LongIterator;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Landroidx/core/util/SparseLongArrayKt$valueIterator$1;", "Lkotlin/collections/LongIterator;", "", "hasNext", "()Z", "", "nextLong", "()J", "", "IsEnabledMessageCompanion", "I", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SparseLongArrayKt$valueIterator$1 extends LongIterator {
    final /* synthetic */ SparseLongArray FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public int FlutterError;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.FlutterError < this.FlutterError.size();
    }

    @Override // kotlin.collections.LongIterator
    public final long nextLong() {
        SparseLongArray sparseLongArray = this.FlutterError;
        int i = this.FlutterError;
        this.FlutterError = i + 1;
        return sparseLongArray.valueAt(i);
    }
}
