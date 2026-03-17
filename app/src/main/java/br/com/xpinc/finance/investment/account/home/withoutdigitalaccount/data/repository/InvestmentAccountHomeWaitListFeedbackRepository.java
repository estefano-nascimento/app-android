package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.IDigitalAccountWaitListFeedbackDataSource;
import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.model.DigitalAccountWaitListFeedbackDTO;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeWaitListFeedbackRepository;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\f\u0012\b\u0012\u0006*\u00020\u00040\u00040\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeWaitListFeedbackRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeWaitListFeedbackRepository;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/model/DigitalAccountWaitListFeedbackDTO;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;", "p0", "Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/IDigitalAccountWaitListFeedbackDataSource;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p2", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IMapper;Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/IDigitalAccountWaitListFeedbackDataSource;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;)V", "Lio/reactivex/Single;", "FlutterError", "()Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "ColorUtils", "Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/IDigitalAccountWaitListFeedbackDataSource;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeWaitListFeedbackRepository implements IInvestmentAccountHomeWaitListFeedbackRepository {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IDigitalAccountWaitListFeedbackDataSource IsEnabledMessageCompanion;
    private final SchedulerFacade IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IMapper<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback> ColorUtils;

    @Inject
    public InvestmentAccountHomeWaitListFeedbackRepository(IMapper<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback> iMapper, IDigitalAccountWaitListFeedbackDataSource iDigitalAccountWaitListFeedbackDataSource, SchedulerFacade schedulerFacade) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountWaitListFeedbackDataSource, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        this.ColorUtils = iMapper;
        this.IsEnabledMessageCompanion = iDigitalAccountWaitListFeedbackDataSource;
        this.IsEnabledMessage = schedulerFacade;
    }

    private static final DigitalAccountWaitListFeedback ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        DigitalAccountWaitListFeedback digitalAccountWaitListFeedback = (DigitalAccountWaitListFeedback) function1.invoke(obj);
        int i4 = FlutterError + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountWaitListFeedback;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeWaitListFeedbackRepository
    public final Single<DigitalAccountWaitListFeedback> FlutterError() {
        int i = 2 % 2;
        Single<DigitalAccountWaitListFeedbackDTO> singleFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        final InvestmentAccountHomeWaitListFeedbackRepository$getDigitalAccountWaitListFeedback$1 investmentAccountHomeWaitListFeedbackRepository$getDigitalAccountWaitListFeedback$1 = new InvestmentAccountHomeWaitListFeedbackRepository$getDigitalAccountWaitListFeedback$1(this.ColorUtils);
        Single<DigitalAccountWaitListFeedback> singleSubscribeOn = singleFlutterError.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeWaitListFeedbackRepository$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 7;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountWaitListFeedback digitalAccountWaitListFeedbackFlutterError = InvestmentAccountHomeWaitListFeedbackRepository.FlutterError(investmentAccountHomeWaitListFeedbackRepository$getDigitalAccountWaitListFeedback$1, obj);
                if (i4 == 0) {
                    int i5 = 64 / 0;
                }
                return digitalAccountWaitListFeedbackFlutterError;
            }
        }).subscribeOn(this.IsEnabledMessage.ColorUtils());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "");
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return singleSubscribeOn;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountWaitListFeedback FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountWaitListFeedback digitalAccountWaitListFeedbackColorUtils = ColorUtils(function1, obj);
        int i4 = FlutterError + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountWaitListFeedbackColorUtils;
    }
}
