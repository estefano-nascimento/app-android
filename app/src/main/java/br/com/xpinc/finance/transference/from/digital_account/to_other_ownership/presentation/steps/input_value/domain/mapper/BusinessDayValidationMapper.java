package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.mapper;

import br.com.xpinc.finance.extensions.FinanceDateExtKt;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/mapper/BusinessDayValidationMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountValidationDateResponse;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/BusinessDayValidation;", "<init>", "()V", "p0", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/BusinessDayValidation;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BusinessDayValidationMapper implements IMapper<XPDigitalAccountBody<DigitalAccountValidationDateResponse>, BusinessDayValidation> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    @Inject
    public BusinessDayValidationMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ BusinessDayValidation IsEnabledMessageCompanion(XPDigitalAccountBody<DigitalAccountValidationDateResponse> xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BusinessDayValidation businessDayValidationColorUtilsCompanion = ColorUtilsCompanion(xPDigitalAccountBody);
        int i4 = ColorUtils + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return businessDayValidationColorUtilsCompanion;
        }
        throw null;
    }

    private static BusinessDayValidation ColorUtilsCompanion(XPDigitalAccountBody<DigitalAccountValidationDateResponse> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        BusinessDayValidation businessDayValidation = new BusinessDayValidation(FinanceDateExtKt.IsEnabledMessageCompanion(p0.getResult().getClosestDate(), null, "yyyy-MM-dd", "dd/MM/yyyy", null, null, 25), !p0.getResult().getClosestDateIsToday());
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return businessDayValidation;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
