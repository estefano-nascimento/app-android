package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.mapper;

import br.com.xpinc.finance.transference.service.model.DigitalAccountLimitResponse;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.CheckLimit;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/mapper/CheckLimitsMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountLimitResponse;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/CheckLimit;", "<init>", "()V", "p0", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/service/model/DigitalAccountLimitResponse;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/CheckLimit;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CheckLimitsMapper implements IMapper<DigitalAccountLimitResponse, CheckLimit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    @Inject
    public CheckLimitsMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ CheckLimit IsEnabledMessageCompanion(DigitalAccountLimitResponse digitalAccountLimitResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CheckLimit checkLimitColorUtilsCompanion = ColorUtilsCompanion(digitalAccountLimitResponse);
        int i4 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return checkLimitColorUtilsCompanion;
    }

    private static CheckLimit ColorUtilsCompanion(DigitalAccountLimitResponse p0) {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(p0, "");
        boolean hasLimit = p0.getHasLimit();
        String title = p0.getTitle();
        if (title == null) {
            title = "";
        }
        String description = p0.getDescription();
        if (description != null) {
            int i4 = IsEnabledMessage + 45;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            str = description;
        }
        Boolean boolIsTransferForTomorrow = p0.isTransferForTomorrow();
        if (boolIsTransferForTomorrow != null) {
            int i6 = ColorUtilsCompanion + 35;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                boolIsTransferForTomorrow.booleanValue();
                throw null;
            }
            zBooleanValue = boolIsTransferForTomorrow.booleanValue();
            int i7 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            zBooleanValue = false;
        }
        return new CheckLimit(hasLimit, title, str, zBooleanValue);
    }
}
