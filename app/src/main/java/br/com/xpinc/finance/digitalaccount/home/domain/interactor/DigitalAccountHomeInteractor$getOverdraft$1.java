package br.com.xpinc.finance.digitalaccount.home.domain.interactor;

import br.com.xpinc.finance.digitalaccount.home.domain.mapper.IOverdraftMapper;
import br.com.xpinc.finance.digitalaccount.home.domain.model.Overdraft;
import br.com.xpinc.finance.digitalaccount.service.model.OverdraftResponse;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeInteractor$getOverdraft$1 extends FunctionReferenceImpl implements Function1<OverdraftResponse, Overdraft> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final Overdraft IsEnabledMessage(OverdraftResponse overdraftResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(overdraftResponse, "");
        Overdraft overdraftColorUtils = ((IOverdraftMapper) this.receiver).ColorUtils(overdraftResponse);
        int i4 = IsEnabledMessageCompanion + 13;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return overdraftColorUtils;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Overdraft invoke(OverdraftResponse overdraftResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Overdraft overdraftIsEnabledMessage = IsEnabledMessage(overdraftResponse);
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 87;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return overdraftIsEnabledMessage;
    }

    DigitalAccountHomeInteractor$getOverdraft$1(Object obj) {
        super(1, obj, IOverdraftMapper.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/finance/digitalaccount/service/model/OverdraftResponse;)Lbr/com/xpinc/finance/digitalaccount/home/domain/model/Overdraft;", 0);
    }
}
