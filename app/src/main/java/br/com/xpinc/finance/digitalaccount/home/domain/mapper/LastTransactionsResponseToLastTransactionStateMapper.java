package br.com.xpinc.finance.digitalaccount.home.domain.mapper;

import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsEntryType;
import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsResponse;
import br.com.xpinc.finance.digitalaccount.service.model.TransactionEntryResponse;
import br.com.xpinc.finance.service.core.request.RestfulError;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.patterns.ResponseToStateMapper;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsState;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionSectionStatementItem;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionStatementEntryType;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/LastTransactionsResponseToLastTransactionStateMapper;", "Lbr/com/xpinc/financecomponenents/patterns/ResponseToStateMapper;", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsResponse;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsEntryType;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionStatementEntryType;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsResponse;)Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "", "ColorUtilsCompanion", "(Ljava/lang/Throwable;)Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "FlutterError", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LastTransactionsResponseToLastTransactionStateMapper implements ResponseToStateMapper<LastTransactionsResponse, LastTransactionsState> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IMapper<LastTransactionsEntryType, TransactionStatementEntryType> ColorUtilsCompanion;

    @Inject
    public LastTransactionsResponseToLastTransactionStateMapper(IMapper<LastTransactionsEntryType, TransactionStatementEntryType> iMapper) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.ColorUtilsCompanion = iMapper;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.ResponseToStateMapper
    public final /* synthetic */ LastTransactionsState ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(th);
        }
        ColorUtilsCompanion(th);
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.ResponseToStateMapper
    public final /* synthetic */ LastTransactionsState ColorUtilsCompanion(LastTransactionsResponse lastTransactionsResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        LastTransactionsResponse lastTransactionsResponse2 = lastTransactionsResponse;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(lastTransactionsResponse2);
            throw null;
        }
        LastTransactionsState lastTransactionsStateIsEnabledMessageCompanion = IsEnabledMessageCompanion(lastTransactionsResponse2);
        int i3 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return lastTransactionsStateIsEnabledMessageCompanion;
    }

    private LastTransactionsState IsEnabledMessageCompanion(LastTransactionsResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<TransactionEntryResponse> lastEntries = p0.getLastEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(lastEntries, 10));
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        for (TransactionEntryResponse transactionEntryResponse : lastEntries) {
            arrayList.add(new TransactionSectionStatementItem(transactionEntryResponse.getDescription(), transactionEntryResponse.getValue(), transactionEntryResponse.getDate(), this.ColorUtilsCompanion.IsEnabledMessageCompanion(transactionEntryResponse.getEntryType()), null, 16, null));
        }
        return new LastTransactionsState.Success(arrayList);
    }

    private static LastTransactionsState ColorUtilsCompanion(Throwable p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof RestfulError.Code204) {
            return new LastTransactionsState.Empty(R.drawable.IsEnabledMessageCompanion, R.color.ColorUtils, R.string.IPostMessageServiceStubProxy);
        }
        LastTransactionsState.Error error = new LastTransactionsState.Error(R.drawable.IsEnabledMessage, R.string.IPostMessageServiceDefault, R.string.IPostMessageService);
        int i4 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return error;
    }
}
