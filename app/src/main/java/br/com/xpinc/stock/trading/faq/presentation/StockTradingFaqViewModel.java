package br.com.xpinc.stock.trading.faq.presentation;

import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.trading.faq.domain.StockTradingFaqAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/trading/faq/presentation/StockTradingFaqViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "", "p0", "Lbr/com/xpinc/stock/trading/faq/domain/StockTradingFaqAnalytics;", "p1", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/trading/faq/domain/StockTradingFaqAnalytics;)V", "", "onCreate", "()V", "IsEnabledMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion", "ColorUtils", "Lbr/com/xpinc/stock/trading/faq/domain/StockTradingFaqAnalytics;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingFaqViewModel extends BaseViewModel {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final StockTradingFaqAnalytics FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    @Inject
    public StockTradingFaqViewModel(String str, StockTradingFaqAnalytics stockTradingFaqAnalytics) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(stockTradingFaqAnalytics, "");
        this.IsEnabledMessageCompanion = str;
        this.FlutterError = stockTradingFaqAnalytics;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            super.onCreate();
            this.FlutterError.ColorUtils(this.IsEnabledMessageCompanion);
            int i3 = FlutterError + 41;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        super.onCreate();
        this.FlutterError.ColorUtils(this.IsEnabledMessageCompanion);
        throw null;
    }
}
