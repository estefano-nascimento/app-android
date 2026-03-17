package androidx.compose.material3.pulltorefresh;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "IsEnabledMessage", "()Landroidx/compose/material3/pulltorefresh/PullToRefreshState;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class PullToRefreshKt$rememberPullToRefreshState$2$1 extends Lambda implements Function0<PullToRefreshState> {
    final /* synthetic */ float $IsEnabledMessage;
    final /* synthetic */ Function0<Boolean> $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public final PullToRefreshState invoke() {
        return new PullToRefreshStateImpl(false, this.$IsEnabledMessage, this.$IsEnabledMessageCompanion);
    }
}
