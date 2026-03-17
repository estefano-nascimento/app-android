package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.finance.digitalaccount.service.model.CanReactivateResponse;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeCanReactivateRepository;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeCanReactivateRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeCanReactivateRepository;", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;)V", "Lio/reactivex/Single;", "", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeCanReactivateRepository implements IInvestmentAccountHomeCanReactivateRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SchedulerFacade IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IDigitalAccountRequestHandler ColorUtilsCompanion;

    @Inject
    public InvestmentAccountHomeCanReactivateRepository(IDigitalAccountRequestHandler iDigitalAccountRequestHandler, SchedulerFacade schedulerFacade) {
        Intrinsics.checkNotNullParameter(iDigitalAccountRequestHandler, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        this.ColorUtilsCompanion = iDigitalAccountRequestHandler;
        this.IsEnabledMessage = schedulerFacade;
    }

    private static final Boolean ColorUtilsCompanion(CanReactivateResponse canReactivateResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(canReactivateResponse, "");
        Boolean boolValueOf = Boolean.valueOf(canReactivateResponse.getCanReactive());
        int i4 = ColorUtils + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    private static final Boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 95;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return bool;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeCanReactivateRepository
    public final Single<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<CanReactivateResponse> singleFlutterError = this.ColorUtilsCompanion.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeCanReactivateRepository$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 3;
                ColorUtilsCompanion = i3 % 128;
                CanReactivateResponse canReactivateResponse = (CanReactivateResponse) obj;
                if (i3 % 2 != 0) {
                    return InvestmentAccountHomeCanReactivateRepository.FlutterError(canReactivateResponse);
                }
                InvestmentAccountHomeCanReactivateRepository.FlutterError(canReactivateResponse);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<Boolean> singleSubscribeOn = singleFlutterError.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeCanReactivateRepository$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolColorUtilsCompanion = InvestmentAccountHomeCanReactivateRepository.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtils + 99;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return boolColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeCanReactivateRepository$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolColorUtilsCompanion = InvestmentAccountHomeCanReactivateRepository.ColorUtilsCompanion((Throwable) obj);
                if (i4 != 0) {
                    int i5 = 36 / 0;
                }
                return boolColorUtilsCompanion;
            }
        }).subscribeOn(this.IsEnabledMessage.ColorUtils());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "");
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 65 / 0;
        }
        return singleSubscribeOn;
    }

    private static final Boolean IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        Boolean bool = Boolean.FALSE;
        int i4 = ColorUtils + 27;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolFlutterError = FlutterError(function1, obj);
        int i4 = ColorUtils + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
        return boolFlutterError;
    }

    public static /* synthetic */ Boolean FlutterError(CanReactivateResponse canReactivateResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion(canReactivateResponse);
        int i4 = IsEnabledMessageCompanion + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return boolColorUtilsCompanion;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessageCompanion = IsEnabledMessageCompanion(th);
        int i4 = ColorUtils + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessageCompanion;
    }
}
