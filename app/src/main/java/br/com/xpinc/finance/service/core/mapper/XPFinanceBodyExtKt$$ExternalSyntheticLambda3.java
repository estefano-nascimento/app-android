package br.com.xpinc.finance.service.core.mapper;

import br.com.xpinc.finance.service.core.model.XPPaymentBody;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XPFinanceBodyExtKt$$ExternalSyntheticLambda3 implements Function {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (XPPaymentBody) XPFinanceBodyExtKt.ColorUtilsCompanion(new Object[]{this.ColorUtils, obj}, 1115140382, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -1115140381);
        }
        int i3 = 63 / 0;
        return (XPPaymentBody) XPFinanceBodyExtKt.ColorUtilsCompanion(new Object[]{this.ColorUtils, obj}, 1115140382, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -1115140381);
    }
}
