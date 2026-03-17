package br.com.xpinc.stock.home.myadvisory.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.home.myadvisory.presentation.viewmodel.ScreenState;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\n8\u0007¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/MyAdvisoryViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "<init>", "()V", "", "FlutterError", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/ScreenState;", "IsEnabledMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "ColorUtils", "Landroidx/lifecycle/LiveData;", "IsEnabledMessage", "()Landroidx/lifecycle/LiveData;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyAdvisoryViewModel extends BaseViewModel {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LiveData<ScreenState> ColorUtilsCompanion;
    private final MutableLiveData<ScreenState> IsEnabledMessageCompanion;

    @Inject
    public MyAdvisoryViewModel() {
        MutableLiveData<ScreenState> mutableLiveData = new MutableLiveData<>(ScreenState.Idle.INSTANCE);
        this.IsEnabledMessageCompanion = mutableLiveData;
        this.ColorUtilsCompanion = mutableLiveData;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.setValue(ScreenState.InitWidget.INSTANCE);
            return;
        }
        this.IsEnabledMessageCompanion.setValue(ScreenState.InitWidget.INSTANCE);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LiveData<ScreenState> IsEnabledMessage() {
        LiveData<ScreenState> liveData;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            liveData = this.ColorUtilsCompanion;
            int i4 = 15 / 0;
        } else {
            liveData = this.ColorUtilsCompanion;
        }
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 77 / 0;
        }
        return liveData;
    }
}
