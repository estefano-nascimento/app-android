package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeWithoutActivationInteractor$waitListProcessor$1$2 extends FunctionReferenceImpl implements Function1<Boolean, Observable<InvestmentHomeResult>> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final Observable<InvestmentHomeResult> IsEnabledMessageCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessage((InvestmentAccountHomeWithoutActivationInteractor) this.receiver, z);
            obj.hashCode();
            throw null;
        }
        Observable<InvestmentHomeResult> observableIsEnabledMessage = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessage((InvestmentAccountHomeWithoutActivationInteractor) this.receiver, z);
        int i3 = ColorUtils + 75;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return observableIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Observable<InvestmentHomeResult> invoke(Boolean bool) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = bool.booleanValue();
        if (i3 != 0) {
            return IsEnabledMessageCompanion(zBooleanValue);
        }
        IsEnabledMessageCompanion(zBooleanValue);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    InvestmentAccountHomeWithoutActivationInteractor$waitListProcessor$1$2(Object obj) {
        super(1, obj, InvestmentAccountHomeWithoutActivationInteractor.class, "mapWaitListInfoToResult", "mapWaitListInfoToResult(Z)Lio/reactivex/Observable;", 0);
    }
}
