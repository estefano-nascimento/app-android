package br.com.xpinc.stock.management.position.faq.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.management.position.faq.domain.StockPositionFaqAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/management/position/faq/presentation/StockPositionFaqViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/management/position/faq/domain/StockPositionFaqAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/stock/management/position/faq/domain/StockPositionFaqAnalytics;)V", "", "onStart", "()V", "ColorUtils", "IsEnabledMessage", "Lbr/com/xpinc/stock/management/position/faq/domain/StockPositionFaqAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "FlutterError", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionFaqViewModel extends BaseViewModel {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final StockPositionFaqAnalytics ColorUtils;

    @Inject
    public StockPositionFaqViewModel(StockPositionFaqAnalytics stockPositionFaqAnalytics) {
        Intrinsics.checkNotNullParameter(stockPositionFaqAnalytics, "");
        this.ColorUtils = stockPositionFaqAnalytics;
        this.IsEnabledMessage = new MutableLiveData<>();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            super.onStart();
            this.ColorUtils.FlutterError();
            int i3 = 98 / 0;
        } else {
            super.onStart();
            this.ColorUtils.FlutterError();
        }
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.IsEnabledMessage();
            this.IsEnabledMessage.setValue(Unit.INSTANCE);
        } else {
            this.ColorUtils.IsEnabledMessage();
            this.IsEnabledMessage.setValue(Unit.INSTANCE);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final MutableLiveData<Unit> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Unit> mutableLiveData = this.IsEnabledMessage;
        if (i3 == 0) {
            int i4 = 29 / 0;
        }
        return mutableLiveData;
    }
}
