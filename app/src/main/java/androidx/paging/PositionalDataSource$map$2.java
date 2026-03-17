package androidx.paging;

import androidx.arch.core.util.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [T, V] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00030\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00028\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "V", "T", "", "p0", "IsEnabledMessageCompanion", "(Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {1, 4, 2})
final class PositionalDataSource$map$2<I, O, T, V> implements Function<List<? extends T>, List<? extends V>> {
    final /* synthetic */ Function1 $ColorUtilsCompanion;

    @Override // androidx.arch.core.util.Function
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public final List<V> FlutterError(List<? extends T> list) {
        Intrinsics.checkNotNullExpressionValue(list, "");
        List<? extends T> list2 = list;
        Function1 function1 = this.$ColorUtilsCompanion;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(function1.invoke(it.next()));
        }
        return arrayList;
    }
}
