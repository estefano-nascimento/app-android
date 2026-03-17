package androidx.compose.material3.pulltorefresh;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$PullToRefreshKt {
    public static final ComposableSingletons$PullToRefreshKt ColorUtils = new ComposableSingletons$PullToRefreshKt();
    public static Function3<PullToRefreshState, Composer, Integer, Unit> IsEnabledMessage = ComposableLambdaKt.FlutterError(1116780789, false, new Function3<PullToRefreshState, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Unit invoke(PullToRefreshState pullToRefreshState, Composer composer, Integer num) {
            IsEnabledMessage(pullToRefreshState, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void IsEnabledMessage(PullToRefreshState pullToRefreshState, Composer composer, int i) {
            if ((i & 6) == 0) {
                i |= composer.IsEnabledMessageCompanion(pullToRefreshState) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.ICustomTabsServiceDefault()) {
                composer.ICustomTabsCallbackStub();
            } else {
                PullToRefreshDefaults.IsEnabledMessage.ColorUtils(pullToRefreshState, null, 0L, composer, (i & 14) | 3072, 6);
            }
        }
    });

    public static Function3<PullToRefreshState, Composer, Integer, Unit> IsEnabledMessageCompanion() {
        return IsEnabledMessage;
    }
}
