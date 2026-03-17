package br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class CollapsedTransferReceiptAnalytics$$ExternalSyntheticLambda2 implements Function1 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ CollapsedTransferReceiptAnalytics IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (AnalyticsImpl.AnalyticsParams) CollapsedTransferReceiptAnalytics.IsEnabledMessage(-492225423, 492225423, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this.IsEnabledMessageCompanion, (AnalyticsImpl.AnalyticsParams) obj});
        }
        int i3 = 18 / 0;
        return (AnalyticsImpl.AnalyticsParams) CollapsedTransferReceiptAnalytics.IsEnabledMessage(-492225423, 492225423, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this.IsEnabledMessageCompanion, (AnalyticsImpl.AnalyticsParams) obj});
    }
}
