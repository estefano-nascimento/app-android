package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.mapper;

import br.com.xpinc.finance.extensions.FinanceDateExtKt;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import java.util.Date;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/mapper/TEFSelectedDateMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Ljava/util/Date;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/BusinessDayValidation;", "<init>", "()V", "p0", "ColorUtils", "(Ljava/util/Date;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/BusinessDayValidation;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TEFSelectedDateMapper implements IMapper<Date, BusinessDayValidation> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Inject
    public TEFSelectedDateMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ BusinessDayValidation IsEnabledMessageCompanion(Date date) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BusinessDayValidation businessDayValidationColorUtils = ColorUtils(date);
        int i4 = FlutterError + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return businessDayValidationColorUtils;
    }

    private static BusinessDayValidation ColorUtils(Date p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        Intrinsics.checkNotNullExpressionValue(timeZone, "");
        BusinessDayValidation businessDayValidation = new BusinessDayValidation(FinanceDateExtKt.ColorUtilsCompanion(p0, null, "dd/MM/yyyy", timeZone, 1), false);
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return businessDayValidation;
    }
}
