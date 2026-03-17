package br.com.xpinc.finance.digitalaccount.home.domain.mapper;

import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsEntryType;
import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsResponse;
import br.com.xpinc.finance.digitalaccount.service.model.TransactionEntryResponse;
import br.com.xpinc.finance.service.core.request.RestfulError;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.patterns.ResponseToStateMapper;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsSection;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsState;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionSectionStatementItem;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionStatementEntryType;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/LastTransactionsToTransactionSectionMapper;", "Lbr/com/xpinc/financecomponenents/patterns/ResponseToStateMapper;", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsResponse;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsSection;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsEntryType;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionStatementEntryType;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "IsEnabledMessage", "(Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsResponse;)Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsSection;", "", "ColorUtilsCompanion", "(Ljava/lang/Throwable;)Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsSection;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LastTransactionsToTransactionSectionMapper implements ResponseToStateMapper<LastTransactionsResponse, LastTransactionsSection> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final IMapper<LastTransactionsEntryType, TransactionStatementEntryType> ColorUtils;

    @Inject
    public LastTransactionsToTransactionSectionMapper(IMapper<LastTransactionsEntryType, TransactionStatementEntryType> iMapper) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.ColorUtils = iMapper;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.ResponseToStateMapper
    public final /* synthetic */ LastTransactionsSection ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        LastTransactionsSection lastTransactionsSectionColorUtilsCompanion = ColorUtilsCompanion(th);
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        int i5 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return lastTransactionsSectionColorUtilsCompanion;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.ResponseToStateMapper
    public final /* synthetic */ LastTransactionsSection ColorUtilsCompanion(LastTransactionsResponse lastTransactionsResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        LastTransactionsResponse lastTransactionsResponse2 = lastTransactionsResponse;
        if (i2 % 2 == 0) {
            IsEnabledMessage(lastTransactionsResponse2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LastTransactionsSection lastTransactionsSectionIsEnabledMessage = IsEnabledMessage(lastTransactionsResponse2);
        int i3 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return lastTransactionsSectionIsEnabledMessage;
    }

    private LastTransactionsSection IsEnabledMessage(LastTransactionsResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String sessionTitle = p0.getSessionTitle();
        List<TransactionEntryResponse> lastEntries = p0.getLastEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(lastEntries, 10));
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        for (TransactionEntryResponse transactionEntryResponse : lastEntries) {
            arrayList.add(new TransactionSectionStatementItem(transactionEntryResponse.getDescription(), transactionEntryResponse.getValue(), transactionEntryResponse.getDate(), this.ColorUtils.IsEnabledMessageCompanion(transactionEntryResponse.getEntryType()), null, 16, null));
        }
        return new LastTransactionsSection(new LastTransactionsState.Success(arrayList), sessionTitle, null, 4, null);
    }

    private static LastTransactionsSection ColorUtilsCompanion(Throwable p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0 instanceof RestfulError.Code204;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof RestfulError.Code204) {
            return new LastTransactionsSection(new LastTransactionsState.Empty(R.drawable.IsEnabledMessageCompanion, R.color.ColorUtils, R.string.IPostMessageServiceStubProxy), null, Integer.valueOf(R.string.IEngagementSignalsCallbackStubProxy), 2, null);
        }
        LastTransactionsSection lastTransactionsSection = new LastTransactionsSection(new LastTransactionsState.Error(R.drawable.IsEnabledMessage, R.string.IPostMessageServiceDefault, R.string.IPostMessageService), null, Integer.valueOf(R.string.IEngagementSignalsCallbackStubProxy), 2, null);
        int i3 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return lastTransactionsSection;
    }
}
