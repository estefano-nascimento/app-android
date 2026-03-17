package br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor;

import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceSummaryInteractor$buildUI$1$1 extends FunctionReferenceImpl implements Function1<AccountDetailsResponse, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtilsCompanion(AccountDetailsResponse accountDetailsResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(accountDetailsResponse, "");
            TransferenceSummaryInteractor.ColorUtilsCompanion((TransferenceSummaryInteractor) this.receiver, accountDetailsResponse);
        } else {
            Intrinsics.checkNotNullParameter(accountDetailsResponse, "");
            TransferenceSummaryInteractor.ColorUtilsCompanion((TransferenceSummaryInteractor) this.receiver, accountDetailsResponse);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(AccountDetailsResponse accountDetailsResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(accountDetailsResponse);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    TransferenceSummaryInteractor$buildUI$1$1(Object obj) {
        super(1, obj, TransferenceSummaryInteractor.class, "FlutterError", "FlutterError(Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;)V", 0);
    }
}
