package br.com.xpinc.stock.trading.tradinginformation.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.trading.tradinginformation.presentation.model.StockTradingInformationUIModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/trading/tradinginformation/presentation/viewmodel/StockTradingnformationViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "", "p0", "", "p1", "<init>", "(DLjava/lang/String;)V", "ColorUtils", "D", "FlutterError", "IsEnabledMessageCompanion", "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/trading/tradinginformation/presentation/model/StockTradingInformationUIModel;", "IsEnabledMessage", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingnformationViewModel extends BaseViewModel {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final double FlutterError;
    private final MutableLiveData<StockTradingInformationUIModel> IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    @Inject
    public StockTradingnformationViewModel(double d, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.FlutterError = d;
        this.IsEnabledMessageCompanion = str;
        MutableLiveData<StockTradingInformationUIModel> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(new StockTradingInformationUIModel(String.valueOf((int) d), str));
        this.IsEnabledMessage = mutableLiveData;
    }

    public final MutableLiveData<StockTradingInformationUIModel> ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<StockTradingInformationUIModel> mutableLiveData = this.IsEnabledMessage;
        int i5 = i2 + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }
}
