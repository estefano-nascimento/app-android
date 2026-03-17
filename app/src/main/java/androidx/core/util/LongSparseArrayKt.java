package androidx.core.util;

import android.util.LongSparseArray;
import kotlin.Metadata;
import kotlin.collections.LongIterator;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Landroid/util/LongSparseArray;", "Lkotlin/collections/LongIterator;", "IsEnabledMessage", "(Landroid/util/LongSparseArray;)Lkotlin/collections/LongIterator;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LongSparseArrayKt {
    public static final <T> LongIterator IsEnabledMessage(final LongSparseArray<T> longSparseArray) {
        return new LongIterator() { // from class: androidx.core.util.LongSparseArrayKt$keyIterator$1

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            public int IsEnabledMessage;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.IsEnabledMessage < longSparseArray.size();
            }

            @Override // kotlin.collections.LongIterator
            public final long nextLong() {
                LongSparseArray<T> longSparseArray2 = longSparseArray;
                int i = this.IsEnabledMessage;
                this.IsEnabledMessage = i + 1;
                return longSparseArray2.keyAt(i);
            }
        };
    }
}
