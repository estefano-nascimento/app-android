package androidx.compose.material.pullrefresh;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class PullRefreshKt$pullRefresh$2$2 extends AdaptedFunctionReference implements Function2<Float, Continuation<? super Float>, Object>, SuspendFunction {
    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Float f, Continuation<? super Float> continuation) {
        return PullRefreshKt.IsEnabledMessageCompanion((PullRefreshState) this.receiver, f.floatValue());
    }
}
