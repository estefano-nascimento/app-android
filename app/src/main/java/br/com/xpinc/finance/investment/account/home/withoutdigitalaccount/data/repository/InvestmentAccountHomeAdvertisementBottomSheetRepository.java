package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.activation.advertisement.data.cache.IDigitalAccountAdvertisementBottomSheetCache;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeAdvertisementBottomSheetRepository;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeAdvertisementBottomSheetRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeAdvertisementBottomSheetRepository;", "Lbr/com/xpinc/finance/activation/advertisement/data/cache/IDigitalAccountAdvertisementBottomSheetCache;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "<init>", "(Lbr/com/xpinc/finance/activation/advertisement/data/cache/IDigitalAccountAdvertisementBottomSheetCache;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;)V", "Lio/reactivex/Single;", "", "ColorUtils", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/activation/advertisement/data/cache/IDigitalAccountAdvertisementBottomSheetCache;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeAdvertisementBottomSheetRepository implements IInvestmentAccountHomeAdvertisementBottomSheetRepository {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IDigitalAccountAdvertisementBottomSheetCache IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SchedulerFacade ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i6);
        int i9 = ~i2;
        int i10 = ~i6;
        int i11 = i8 | (~(i9 | i10 | i5));
        int i12 = (~(i6 | i9 | i5)) | (~(i10 | i7));
        int i13 = ~(i7 | i9);
        int i14 = i2 + i5 + i3 + (563899752 * i) + (667302295 * i4);
        int i15 = i14 * i14;
        int i16 = ((i2 * 1426164010) - 416808960) + (1426164010 * i5) + (i11 * 480671447) + (i12 * 480671447) + (480671447 * i13) + (1906835456 * i3) + ((-1270874112) * i) + (1914175488 * i4) + ((-1995833344) * i15);
        int i17 = (i2 * (-901935710)) + 144807674 + (i5 * (-901935710)) + (i11 * 171) + (i12 * 171) + (i13 * 171) + (i3 * (-901935539)) + (i * 42244168) + (i4 * (-913566613)) + (i15 * (-1006501888));
        return i16 + ((i17 * i17) * (-1006239744)) != 1 ? ColorUtilsCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public InvestmentAccountHomeAdvertisementBottomSheetRepository(IDigitalAccountAdvertisementBottomSheetCache iDigitalAccountAdvertisementBottomSheetCache, SchedulerFacade schedulerFacade) {
        Intrinsics.checkNotNullParameter(iDigitalAccountAdvertisementBottomSheetCache, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        this.IsEnabledMessageCompanion = iDigitalAccountAdvertisementBottomSheetCache;
        this.ColorUtils = schedulerFacade;
    }

    private static final Boolean FlutterError(InvestmentAccountHomeAdvertisementBottomSheetRepository investmentAccountHomeAdvertisementBottomSheetRepository) {
        boolean zIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeAdvertisementBottomSheetRepository, "");
            zIsEnabledMessageCompanion = investmentAccountHomeAdvertisementBottomSheetRepository.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        } else {
            Intrinsics.checkNotNullParameter(investmentAccountHomeAdvertisementBottomSheetRepository, "");
            zIsEnabledMessageCompanion = !investmentAccountHomeAdvertisementBottomSheetRepository.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        }
        Boolean boolValueOf = Boolean.valueOf(zIsEnabledMessageCompanion);
        int i3 = FlutterError + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return boolValueOf;
    }

    private static final SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = FlutterError + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return singleSource;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeAdvertisementBottomSheetRepository
    public final Single<Boolean> ColorUtils() {
        int i = 2 % 2;
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeAdvertisementBottomSheetRepository$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolColorUtils = InvestmentAccountHomeAdvertisementBottomSheetRepository.ColorUtils(this.ColorUtils);
                int i5 = IsEnabledMessageCompanion + 75;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return boolColorUtils;
                }
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeAdvertisementBottomSheetRepository$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = InvestmentAccountHomeAdvertisementBottomSheetRepository.ColorUtilsCompanion(this.IsEnabledMessage, (Boolean) obj);
                int i5 = ColorUtils + 75;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 73 / 0;
                }
                return singleSourceColorUtilsCompanion;
            }
        };
        Single<Boolean> singleSubscribeOn = singleFromCallable.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeAdvertisementBottomSheetRepository$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                SingleSource singleSource;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    singleSource = (SingleSource) InvestmentAccountHomeAdvertisementBottomSheetRepository.IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1150080435, new Object[]{function1, obj}, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1150080436, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
                    int i4 = 11 / 0;
                } else {
                    singleSource = (SingleSource) InvestmentAccountHomeAdvertisementBottomSheetRepository.IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1150080435, new Object[]{function1, obj}, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1150080436, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
                }
                int i5 = ColorUtils + 45;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSource;
            }
        }).subscribeOn(this.ColorUtils.ColorUtils());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "");
        int i2 = IsEnabledMessageCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return singleSubscribeOn;
    }

    private static final SingleSource IsEnabledMessageCompanion(InvestmentAccountHomeAdvertisementBottomSheetRepository investmentAccountHomeAdvertisementBottomSheetRepository, Boolean bool) {
        Single singleDefault;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeAdvertisementBottomSheetRepository, "");
        Intrinsics.checkNotNullParameter(bool, "");
        if (!bool.booleanValue()) {
            singleDefault = Single.just(bool);
        } else {
            int i4 = IsEnabledMessageCompanion + 17;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            singleDefault = investmentAccountHomeAdvertisementBottomSheetRepository.IsEnabledMessageCompanion().toSingleDefault(bool);
        }
        Single single = singleDefault;
        int i6 = IsEnabledMessageCompanion + 97;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return single;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        InvestmentAccountHomeAdvertisementBottomSheetRepository investmentAccountHomeAdvertisementBottomSheetRepository = (InvestmentAccountHomeAdvertisementBottomSheetRepository) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeAdvertisementBottomSheetRepository, "");
        investmentAccountHomeAdvertisementBottomSheetRepository.IsEnabledMessageCompanion.FlutterError();
        int i4 = FlutterError + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
        return null;
    }

    private final Completable IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Completable completableFromAction = Completable.fromAction(new Action() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeAdvertisementBottomSheetRepository$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 31;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeAdvertisementBottomSheetRepository.ColorUtilsCompanion(this.ColorUtils);
                int i5 = IsEnabledMessageCompanion + 85;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromAction, "");
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return completableFromAction;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            int i4 = 2 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceIsEnabledMessage;
    }

    private static final void IsEnabledMessage(InvestmentAccountHomeAdvertisementBottomSheetRepository investmentAccountHomeAdvertisementBottomSheetRepository) {
        IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 828801091, new Object[]{investmentAccountHomeAdvertisementBottomSheetRepository}, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -828801091, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Boolean ColorUtils(InvestmentAccountHomeAdvertisementBottomSheetRepository investmentAccountHomeAdvertisementBottomSheetRepository) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(investmentAccountHomeAdvertisementBottomSheetRepository);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean boolFlutterError = FlutterError(investmentAccountHomeAdvertisementBottomSheetRepository);
        int i3 = IsEnabledMessageCompanion + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return boolFlutterError;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(InvestmentAccountHomeAdvertisementBottomSheetRepository investmentAccountHomeAdvertisementBottomSheetRepository, Boolean bool) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentAccountHomeAdvertisementBottomSheetRepository, bool);
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void ColorUtilsCompanion(InvestmentAccountHomeAdvertisementBottomSheetRepository investmentAccountHomeAdvertisementBottomSheetRepository) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 828801091, new Object[]{investmentAccountHomeAdvertisementBottomSheetRepository}, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -828801091, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
        } else {
            IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 828801091, new Object[]{investmentAccountHomeAdvertisementBottomSheetRepository}, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -828801091, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
            throw null;
        }
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        return (SingleSource) IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1150080435, new Object[]{function1, obj}, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1150080436, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }
}
