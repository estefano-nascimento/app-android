package br.com.xpinc.finance.digitalaccount.home.domain.delegate;

import br.com.xpinc.financecomponenents.patterns.ResponseToStateMapper;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountStateDelegate$getLastTransactionsObservable$2 extends FunctionReferenceImpl implements Function1<Throwable, LastTransactionsState> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public final LastTransactionsState ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(th, "");
            return (LastTransactionsState) ((ResponseToStateMapper) this.receiver).ColorUtils(th);
        }
        Intrinsics.checkNotNullParameter(th, "");
        int i3 = 49 / 0;
        return (LastTransactionsState) ((ResponseToStateMapper) this.receiver).ColorUtils(th);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ LastTransactionsState invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LastTransactionsState lastTransactionsStateColorUtils = ColorUtils(th);
        int i4 = FlutterError + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return lastTransactionsStateColorUtils;
    }

    DigitalAccountStateDelegate$getLastTransactionsObservable$2(Object obj) {
        super(1, obj, ResponseToStateMapper.class, "ColorUtils", "ColorUtils(Ljava/lang/Throwable;)Ljava/lang/Object;", 0);
    }
}
