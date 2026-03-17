package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.DigitalAccountAdvertisementType;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeAdvertisementTypeRepository;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Single;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeAdvertisementTypeRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeAdvertisementTypeRepository;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;", "ColorUtils", "()Lio/reactivex/Single;", "FlutterError", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeAdvertisementTypeRepository implements IInvestmentAccountHomeAdvertisementTypeRepository {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SchedulerFacade FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessage;

    @Inject
    public InvestmentAccountHomeAdvertisementTypeRepository(FirebaseRemoteConfig firebaseRemoteConfig, SchedulerFacade schedulerFacade) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        this.IsEnabledMessage = firebaseRemoteConfig;
        this.FlutterError = schedulerFacade;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeAdvertisementTypeRepository$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final DigitalAccountAdvertisementType IsEnabledMessageCompanion(InvestmentAccountHomeAdvertisementTypeRepository investmentAccountHomeAdvertisementTypeRepository) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeAdvertisementTypeRepository, "");
            investmentAccountHomeAdvertisementTypeRepository.IsEnabledMessage.getBoolean("is_activation_shortcut");
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeAdvertisementTypeRepository, "");
        if (investmentAccountHomeAdvertisementTypeRepository.IsEnabledMessage.getBoolean("is_activation_shortcut")) {
            int i3 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return DigitalAccountAdvertisementType.Shortcut.INSTANCE;
        }
        DigitalAccountAdvertisementType.Banner banner = DigitalAccountAdvertisementType.Banner.INSTANCE;
        int i5 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return banner;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeAdvertisementTypeRepository
    public final Single<DigitalAccountAdvertisementType> ColorUtils() {
        int i = 2 % 2;
        Single<DigitalAccountAdvertisementType> singleSubscribeOn = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeAdvertisementTypeRepository$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountAdvertisementType digitalAccountAdvertisementTypeColorUtilsCompanion = InvestmentAccountHomeAdvertisementTypeRepository.ColorUtilsCompanion(this.FlutterError);
                int i5 = ColorUtils + 87;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return digitalAccountAdvertisementTypeColorUtilsCompanion;
            }
        }).subscribeOn(this.FlutterError.ColorUtils());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "");
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleSubscribeOn;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 23;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountAdvertisementType ColorUtilsCompanion(InvestmentAccountHomeAdvertisementTypeRepository investmentAccountHomeAdvertisementTypeRepository) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountAdvertisementType digitalAccountAdvertisementTypeIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentAccountHomeAdvertisementTypeRepository);
        int i4 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountAdvertisementTypeIsEnabledMessageCompanion;
    }
}
