package br.com.xp.productoperations.flow.dateSelector.presentation;

import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.riskgenius.authorize.domain.SetScheduledOrderUseCase;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/flow/dateSelector/presentation/DatePickerInvestmentFlowViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/riskgenius/authorize/domain/SetScheduledOrderUseCase;", "p0", "<init>", "(Lbr/com/xpinc/riskgenius/authorize/domain/SetScheduledOrderUseCase;)V", "", "", "ColorUtilsCompanion", "(Z)V", "ColorUtils", "Lbr/com/xpinc/riskgenius/authorize/domain/SetScheduledOrderUseCase;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DatePickerInvestmentFlowViewModel extends BaseViewModel {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SetScheduledOrderUseCase IsEnabledMessageCompanion;

    @Inject
    public DatePickerInvestmentFlowViewModel(SetScheduledOrderUseCase setScheduledOrderUseCase) {
        Intrinsics.checkNotNullParameter(setScheduledOrderUseCase, "");
        this.IsEnabledMessageCompanion = setScheduledOrderUseCase;
    }

    public final void ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
        int i3 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }
}
