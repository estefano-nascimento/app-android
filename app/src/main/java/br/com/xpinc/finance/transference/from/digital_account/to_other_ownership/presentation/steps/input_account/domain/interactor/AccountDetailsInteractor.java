package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.interactor;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.data.IAccountDetailsRepository;
import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\f\u0012\b\u0012\u0006*\u00020\u00070\u00070\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R&\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/interactor/AccountDetailsInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/interactor/IAccountDetailsInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/data/IAccountDetailsRepository;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountResponse;", "Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "p1", "<init>", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/data/IAccountDetailsRepository;Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "", "Lio/reactivex/Single;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/data/IAccountDetailsRepository;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AccountDetailsInteractor implements IAccountDetailsInteractor {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IMapper<XPDigitalAccountResponse<AccountDetailsResponse>, BeneficiaryInformation> ColorUtilsCompanion;
    private final IAccountDetailsRepository IsEnabledMessage;

    @Inject
    public AccountDetailsInteractor(IAccountDetailsRepository iAccountDetailsRepository, IMapper<XPDigitalAccountResponse<AccountDetailsResponse>, BeneficiaryInformation> iMapper) {
        Intrinsics.checkNotNullParameter(iAccountDetailsRepository, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.IsEnabledMessage = iAccountDetailsRepository;
        this.ColorUtilsCompanion = iMapper;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/interactor/AccountDetailsInteractor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final BeneficiaryInformation FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        BeneficiaryInformation beneficiaryInformation = (BeneficiaryInformation) function1.invoke(obj);
        int i4 = ColorUtils + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return beneficiaryInformation;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.interactor.IAccountDetailsInteractor
    public final Single<BeneficiaryInformation> FlutterError(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<XPDigitalAccountResponse<AccountDetailsResponse>> singleColorUtils = this.IsEnabledMessage.ColorUtils(p0);
        final AccountDetailsInteractor$getBeneficiaryInformation$1 accountDetailsInteractor$getBeneficiaryInformation$1 = new AccountDetailsInteractor$getBeneficiaryInformation$1(this.ColorUtilsCompanion);
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.interactor.AccountDetailsInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 43;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                BeneficiaryInformation beneficiaryInformationIsEnabledMessageCompanion = AccountDetailsInteractor.IsEnabledMessageCompanion(accountDetailsInteractor$getBeneficiaryInformation$1, obj);
                int i5 = FlutterError + 39;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return beneficiaryInformationIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    static {
        int i = WakelockPlusApiCompanion + 125;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ BeneficiaryInformation IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(function1, obj);
            throw null;
        }
        BeneficiaryInformation beneficiaryInformationFlutterError = FlutterError(function1, obj);
        int i3 = IsEnabledMessageCompanion + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return beneficiaryInformationFlutterError;
    }
}
