package androidx.compose.animation.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "", "p0", "ColorUtilsCompanion", "(J)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 176)
public final class InfiniteAnimationPolicyKt$withInfiniteAnimationFrameMillis$2<R> extends Lambda implements Function1<Long, R> {
    final /* synthetic */ Function1<Long, R> $ColorUtils;

    public final R ColorUtilsCompanion(long j) {
        return this.$ColorUtils.invoke(Long.valueOf(j / 1000000));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Long l) {
        return ColorUtilsCompanion(l.longValue());
    }
}
