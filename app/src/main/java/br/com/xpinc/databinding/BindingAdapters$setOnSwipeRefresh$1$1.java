package br.com.xpinc.databinding;

import br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/databinding/BindingAdapters$setOnSwipeRefresh$1$1;", "Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpPullToRefreshView$OnRefreshListener;", "", "IsEnabledMessageCompanion", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters$setOnSwipeRefresh$1$1 implements SomaXpPullToRefreshView.OnRefreshListener {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ Function0<Unit> IsEnabledMessage;

    @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.OnRefreshListener
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.invoke();
            int i3 = 96 / 0;
        } else {
            this.IsEnabledMessage.invoke();
        }
        int i4 = IsEnabledMessageCompanion + 117;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
