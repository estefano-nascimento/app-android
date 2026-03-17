package br.com.xpinc.finance.digitalaccount.home.domain.delegate;

import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsResponse;
import br.com.xpinc.financecomponenents.patterns.ResponseToStateMapper;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountStateDelegate$getLastTransactionsObservable$1 extends FunctionReferenceImpl implements Function1<LastTransactionsResponse, LastTransactionsState> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final LastTransactionsState ColorUtilsCompanion(LastTransactionsResponse lastTransactionsResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(lastTransactionsResponse, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(lastTransactionsResponse, "");
        LastTransactionsState lastTransactionsState = (LastTransactionsState) ((ResponseToStateMapper) this.receiver).ColorUtilsCompanion(lastTransactionsResponse);
        int i3 = IsEnabledMessageCompanion + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return lastTransactionsState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ LastTransactionsState invoke(LastTransactionsResponse lastTransactionsResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LastTransactionsState lastTransactionsStateColorUtilsCompanion = ColorUtilsCompanion(lastTransactionsResponse);
        int i4 = FlutterError + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return lastTransactionsStateColorUtilsCompanion;
        }
        throw null;
    }

    DigitalAccountStateDelegate$getLastTransactionsObservable$1(Object obj) {
        super(1, obj, ResponseToStateMapper.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }
}
