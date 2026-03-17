package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "p0", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 176)
public final class LazyGridDslKt$itemsIndexed$4 extends Lambda implements Function1<Integer, Object> {
    final /* synthetic */ List<T> $IsEnabledMessage;
    final /* synthetic */ Function2<Integer, T, Object> $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Integer num) {
        return IsEnabledMessageCompanion(num.intValue());
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object IsEnabledMessageCompanion(int i) {
        return this.$IsEnabledMessageCompanion.invoke(Integer.valueOf(i), (T) this.$IsEnabledMessage.get(i));
    }
}
