package br.com.xpinc.financeui.bankcontacts.detail.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.appconfig.firebase.pix.limits.IPixBeneficiaryLimitsFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.pix.limits.PixBeneficiaryLimitsFeatureToggleImpl;
import br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.transference.TEDFeatureFlag;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financeui.bankcontacts.detail.data.BankContactDetailRepository;
import br.com.xpinc.financeui.bankcontacts.detail.data.IBankContactDetailRepository;
import br.com.xpinc.financeui.bankcontacts.detail.data.mapper.BeneficiaryLimitMapper;
import br.com.xpinc.financeui.bankcontacts.detail.domain.DeleteContactUseCaseImpl;
import br.com.xpinc.financeui.bankcontacts.detail.domain.GetBankContactUseCaseImpl;
import br.com.xpinc.financeui.bankcontacts.detail.domain.GetTransferenceActionUseCaseImpl;
import br.com.xpinc.financeui.bankcontacts.detail.domain.GetTransferenceNavigationUseCaseImpl;
import br.com.xpinc.financeui.bankcontacts.detail.domain.IDeleteContactUseCase;
import br.com.xpinc.financeui.bankcontacts.detail.domain.IGetBankContactUseCase;
import br.com.xpinc.financeui.bankcontacts.detail.domain.IGetTransferenceActionUseCase;
import br.com.xpinc.financeui.bankcontacts.detail.domain.IGetTransferenceNavigationUseCase;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.BeneficiaryLimit;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailUIModel;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.IBankContactDetailUIModel;
import br.com.xpinc.financeui.bankcontacts.service.model.BeneficiaryLimitResponse;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000b\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0007\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0018H'¢\u0006\u0004\b\u0007\u0010\u001aJ\u0017\u0010\u0016\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001bH'¢\u0006\u0004\b\u0016\u0010\u001dJ#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f2\u0006\u0010\u0005\u001a\u00020\u001eH'¢\u0006\u0004\b\u0007\u0010\"J\u0017\u0010\u0007\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020#H'¢\u0006\u0004\b\u0007\u0010%"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/di/BankContactDetailModule;", "", "<init>", "()V", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/DeleteContactUseCaseImpl;", "p0", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IDeleteContactUseCase;", "FlutterError", "(Lbr/com/xpinc/financeui/bankcontacts/detail/domain/DeleteContactUseCaseImpl;)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IDeleteContactUseCase;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/GetBankContactUseCaseImpl;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetBankContactUseCase;", "ColorUtils", "(Lbr/com/xpinc/financeui/bankcontacts/detail/domain/GetBankContactUseCaseImpl;)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetBankContactUseCase;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/GetTransferenceActionUseCaseImpl;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetTransferenceActionUseCase;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financeui/bankcontacts/detail/domain/GetTransferenceActionUseCaseImpl;)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetTransferenceActionUseCase;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/GetTransferenceNavigationUseCaseImpl;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetTransferenceNavigationUseCase;", "(Lbr/com/xpinc/financeui/bankcontacts/detail/domain/GetTransferenceNavigationUseCaseImpl;)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetTransferenceNavigationUseCase;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailUIModel;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/IBankContactDetailUIModel;", "IsEnabledMessage", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailUIModel;)Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/IBankContactDetailUIModel;", "Lbr/com/xpinc/finance/appconfig/firebase/pix/limits/PixBeneficiaryLimitsFeatureToggleImpl;", "Lbr/com/xpinc/finance/appconfig/firebase/pix/limits/IPixBeneficiaryLimitsFeatureToggle;", "(Lbr/com/xpinc/finance/appconfig/firebase/pix/limits/PixBeneficiaryLimitsFeatureToggleImpl;)Lbr/com/xpinc/finance/appconfig/firebase/pix/limits/IPixBeneficiaryLimitsFeatureToggle;", "Lbr/com/xpinc/financeui/bankcontacts/detail/data/BankContactDetailRepository;", "Lbr/com/xpinc/financeui/bankcontacts/detail/data/IBankContactDetailRepository;", "(Lbr/com/xpinc/financeui/bankcontacts/detail/data/BankContactDetailRepository;)Lbr/com/xpinc/financeui/bankcontacts/detail/data/IBankContactDetailRepository;", "Lbr/com/xpinc/financeui/bankcontacts/detail/data/mapper/BeneficiaryLimitMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryLimitResponse;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryLimit;", "(Lbr/com/xpinc/financeui/bankcontacts/detail/data/mapper/BeneficiaryLimitMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class BankContactDetailModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Binds
    public abstract IGetBankContactUseCase ColorUtils(GetBankContactUseCaseImpl p0);

    @Binds
    public abstract IGetTransferenceNavigationUseCase ColorUtils(GetTransferenceNavigationUseCaseImpl p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel FlutterError(BankContactDetailViewModel p0);

    @Binds
    public abstract IPixBeneficiaryLimitsFeatureToggle FlutterError(PixBeneficiaryLimitsFeatureToggleImpl p0);

    @Binds
    public abstract IMapper<BeneficiaryLimitResponse, BeneficiaryLimit> FlutterError(BeneficiaryLimitMapper p0);

    @Binds
    public abstract IDeleteContactUseCase FlutterError(DeleteContactUseCaseImpl p0);

    @Binds
    public abstract IBankContactDetailRepository IsEnabledMessage(BankContactDetailRepository p0);

    @Binds
    public abstract IBankContactDetailUIModel IsEnabledMessage(BankContactDetailUIModel p0);

    @Binds
    public abstract IGetTransferenceActionUseCase IsEnabledMessageCompanion(GetTransferenceActionUseCaseImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/di/BankContactDetailModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "Lbr/com/xpinc/finance/financecomponents/allowlist/transference/ITEDFeatureFlag;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)Lbr/com/xpinc/finance/financecomponents/allowlist/transference/ITEDFeatureFlag;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ITEDFeatureFlag IsEnabledMessageCompanion(ICache p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            TEDFeatureFlag tEDFeatureFlag = new TEDFeatureFlag(p0, "isTEDToOtherOwnershipEnabled");
            int i2 = IsEnabledMessage + 59;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 76 / 0;
            }
            return tEDFeatureFlag;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ITEDFeatureFlag ColorUtils(ICache iCache) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITEDFeatureFlag iTEDFeatureFlagIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(iCache);
        int i4 = ColorUtilsCompanion + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iTEDFeatureFlagIsEnabledMessageCompanion;
        }
        throw null;
    }

    static {
        int i = FlutterError + 47;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
