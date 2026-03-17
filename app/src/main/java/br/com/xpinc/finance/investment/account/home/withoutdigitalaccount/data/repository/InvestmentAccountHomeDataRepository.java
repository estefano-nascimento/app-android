package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountData;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeDataRepository;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeDataRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeDataRepository;", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountData;", "p2", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "Lio/reactivex/Single;", "ColorUtils", "()Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "FlutterError", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeDataRepository implements IInvestmentAccountHomeDataRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SchedulerFacade IsEnabledMessage;
    private final IMapper<DigitalAccountDataResponse, InvestmentAccountData> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IDigitalAccountRequestHandler FlutterError;

    @Inject
    public InvestmentAccountHomeDataRepository(IDigitalAccountRequestHandler iDigitalAccountRequestHandler, SchedulerFacade schedulerFacade, IMapper<DigitalAccountDataResponse, InvestmentAccountData> iMapper) {
        Intrinsics.checkNotNullParameter(iDigitalAccountRequestHandler, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.FlutterError = iDigitalAccountRequestHandler;
        this.IsEnabledMessage = schedulerFacade;
        this.ColorUtilsCompanion = iMapper;
    }

    private static final InvestmentAccountData ColorUtilsCompanion(InvestmentAccountHomeDataRepository investmentAccountHomeDataRepository, XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeDataRepository, "");
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        InvestmentAccountData investmentAccountDataIsEnabledMessageCompanion = investmentAccountHomeDataRepository.ColorUtilsCompanion.IsEnabledMessageCompanion((DigitalAccountDataResponse) xPDigitalAccountBody.getResult());
        int i4 = IsEnabledMessage + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentAccountDataIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final InvestmentAccountData IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (InvestmentAccountData) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeDataRepository
    public final Single<InvestmentAccountData> ColorUtils() {
        int i = 2 % 2;
        Single<XPDigitalAccountBody<DigitalAccountDataResponse>> singleSubscribeOn = this.FlutterError.ColorUtilsCompanion().subscribeOn(this.IsEnabledMessage.ColorUtils());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeDataRepository$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 113;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountData investmentAccountDataIsEnabledMessageCompanion = InvestmentAccountHomeDataRepository.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (XPDigitalAccountBody) obj);
                int i5 = IsEnabledMessageCompanion + 91;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return investmentAccountDataIsEnabledMessageCompanion;
            }
        };
        Single map = singleSubscribeOn.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeDataRepository$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return InvestmentAccountHomeDataRepository.ColorUtilsCompanion(function12, obj);
                }
                InvestmentAccountHomeDataRepository.ColorUtilsCompanion(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    public static /* synthetic */ InvestmentAccountData ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        InvestmentAccountData investmentAccountDataIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i3 = FlutterError + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return investmentAccountDataIsEnabledMessage;
    }

    public static /* synthetic */ InvestmentAccountData IsEnabledMessageCompanion(InvestmentAccountHomeDataRepository investmentAccountHomeDataRepository, XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountData investmentAccountDataColorUtilsCompanion = ColorUtilsCompanion(investmentAccountHomeDataRepository, xPDigitalAccountBody);
        int i4 = FlutterError + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
        return investmentAccountDataColorUtilsCompanion;
    }
}
