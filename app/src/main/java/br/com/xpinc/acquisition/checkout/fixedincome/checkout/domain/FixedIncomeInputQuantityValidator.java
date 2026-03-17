package br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain;

import br.com.xpinc.acquisition.components.AcquisitionInputQuantityValidator;
import br.com.xpinc.acquisition.components.inputquantity.model.AcquisitionInputQuantityRulesVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/domain/FixedIncomeInputQuantityValidator;", "Lbr/com/xpinc/acquisition/components/AcquisitionInputQuantityValidator;", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;", "p1", "", "IsEnabledMessage", "(DLbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeInputQuantityValidator implements AcquisitionInputQuantityValidator {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    @Override // br.com.xpinc.acquisition.components.AcquisitionInputQuantityValidator
    public final boolean IsEnabledMessage(double p0, AcquisitionInputQuantityRulesVO p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0 >= p1.getMinimumQuantity()) {
            int i4 = IsEnabledMessageCompanion + 11;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                p1.getMaximumQuantity();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (p0 <= p1.getMaximumQuantity()) {
                int i5 = ColorUtils + 109;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
        }
        return true;
    }
}
