package br.com.xpinc.mobile.commons.session.balanceprovider;

import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.model.FutureEntriesBalanceResponse;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class BalanceProvider$$ExternalSyntheticLambda9 implements Function1 {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        FutureEntriesBalanceResponse futureEntriesBalanceResponse = (FutureEntriesBalanceResponse) obj;
        if (i2 % 2 != 0) {
            return BalanceProvider.ColorUtilsCompanion(futureEntriesBalanceResponse);
        }
        BalanceProvider.ColorUtilsCompanion(futureEntriesBalanceResponse);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
