package br.com.xpinc.stock.commonsui.onboarding.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.soma.sliders.PresentationVO;
import br.com.xpinc.stock.commonsui.onboarding.presentation.model.StockOnboardingItems;
import br.com.xpinc.stock.commonsui.onboarding.presentation.model.StockOnboardingUIModelKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\t\u0010\nR(\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f8\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/commonsui/onboarding/presentation/viewmodel/StockOnboardingViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "p0", "<init>", "(Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;)V", "", "onCreate", "()V", "FlutterError", "Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "IsEnabledMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "", "Lbr/com/xpinc/mobile/soma/sliders/PresentationVO;", "ColorUtils", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockOnboardingViewModel extends BaseViewModel {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private MutableLiveData<List<PresentationVO>> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockOnboardingItems IsEnabledMessageCompanion;

    @Inject
    public StockOnboardingViewModel(StockOnboardingItems stockOnboardingItems) {
        Intrinsics.checkNotNullParameter(stockOnboardingItems, "");
        this.IsEnabledMessageCompanion = stockOnboardingItems;
        this.IsEnabledMessage = new MutableLiveData<>();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.setValue(StockOnboardingUIModelKt.FlutterError(this.IsEnabledMessageCompanion));
        int i4 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final MutableLiveData<List<PresentationVO>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        MutableLiveData<List<PresentationVO>> mutableLiveData = this.IsEnabledMessage;
        int i5 = i3 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }
}
