package androidx.compose.foundation.lazy;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "p0", "", "ColorUtils", "(I)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 176)
public final class LazyDslKt$itemsIndexed$3 extends Lambda implements Function1<Integer, Object> {
    final /* synthetic */ List<T> $ColorUtilsCompanion;
    final /* synthetic */ Function2<Integer, T, Object> $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Integer num) {
        return ColorUtils(num.intValue());
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object ColorUtils(int i) {
        return this.$IsEnabledMessage.invoke(Integer.valueOf(i), (T) this.$ColorUtilsCompanion.get(i));
    }
}
