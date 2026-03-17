package androidx.compose.material3.pulltorefresh;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "IsEnabledMessage", "(Z)Landroidx/compose/material3/pulltorefresh/PullToRefreshState;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class PullToRefreshStateImpl$Companion$Saver$2 extends Lambda implements Function1<Boolean, PullToRefreshState> {
    final /* synthetic */ float $FlutterError;
    final /* synthetic */ Function0<Boolean> $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ PullToRefreshState invoke(Boolean bool) {
        return IsEnabledMessage(bool.booleanValue());
    }

    public final PullToRefreshState IsEnabledMessage(boolean z) {
        return new PullToRefreshStateImpl(z, this.$FlutterError, this.$IsEnabledMessage);
    }
}
