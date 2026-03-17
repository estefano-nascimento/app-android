package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.finance.navigations.model.limits.model.LimitType;
import br.com.xpinc.finance.navigations.model.pix.ToChangePixLimitsNavDirection;
import br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit;
import br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime;
import br.com.xpinc.finance.navigations.model.transference.ToTEDNavDirection;
import br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.domain.SelectedTransferType;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.financeui.bankcontacts.detail.domain.IDeleteContactUseCase;
import br.com.xpinc.financeui.bankcontacts.detail.domain.IGetBankContactUseCase;
import br.com.xpinc.financeui.bankcontacts.detail.domain.IGetTransferenceActionUseCase;
import br.com.xpinc.financeui.bankcontacts.detail.domain.IGetTransferenceNavigationUseCase;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.BeneficiaryLimit;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.TransferenceActionEnum;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.TransferenceNavigationEnum;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.PixAccountContactCellVO;
import br.com.xpinc.financeui.bankcontacts.model.BankContactData;
import br.com.xpinc.financeui.bankcontacts.model.BeneficiaryAccountType;
import br.com.xpinc.financeui.bankcontacts.model.PixContactData;
import br.com.xpinc.financeui.bankcontacts.model.TefContactData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import com.qualtrics.digital.SamplingUtil;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001d¢\u0006\u0004\b\u001b\u0010\u001eJ\u001d\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020 ¢\u0006\u0004\b\u0018\u0010!J\r\u0010\"\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010\u0014J\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001f¢\u0006\u0004\b\u001b\u0010#J\u001f\u0010%\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020\u001fH\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020+2\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010)\u001a\u00020.2\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010/R\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00100R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00101R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00102R\u0014\u0010,\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00103R\u0014\u0010%\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00108R!\u00104\u001a\b\u0012\u0004\u0012\u00020;0:8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010<\u001a\u0004\b9\u0010=R!\u00106\u001a\b\u0012\u0004\u0012\u00020>0:8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b9\u0010<\u001a\u0004\b)\u0010=R!\u0010\"\u001a\b\u0012\u0004\u0012\u00020?0:8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b%\u0010<\u001a\u0004\b\u001b\u0010="}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IDeleteContactUseCase;", "p0", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetBankContactUseCase;", "p1", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetTransferenceNavigationUseCase;", "p2", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetTransferenceActionUseCase;", "p3", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/IBankContactDetailUIModel;", "p4", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p5", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p6", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IDeleteContactUseCase;Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetBankContactUseCase;Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetTransferenceNavigationUseCase;Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetTransferenceActionUseCase;Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/IBankContactDetailUIModel;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "onCreate", "()V", "onDestroy", "Messages_gKt", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)V", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;", "ColorUtilsCompanion", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;)V", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/PixAccountContactCellVO;", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/PixAccountContactCellVO;)V", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;", "Lbr/com/xpinc/financecomponenents/bottomsheet/transferenceoptions/domain/SelectedTransferType;", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;Lbr/com/xpinc/financecomponenents/bottomsheet/transferenceoptions/domain/SelectedTransferType;)V", "ToggleMessageCompanion", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;)V", "", "FlutterError", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;Ljava/lang/String;)V", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)V", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToPixXPBankDataFlow;", "ColorUtils", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;)Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToPixXPBankDataFlow;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToPixBankDataFlow;", "IsEnabledMessage", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToPixBankDataFlow;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToTransferTEDFlow;", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToTransferTEDFlow;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IDeleteContactUseCase;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetBankContactUseCase;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetTransferenceNavigationUseCase;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetTransferenceActionUseCase;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/IBankContactDetailUIModel;", "ToggleMessage", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactDetailViewModel extends BaseViewModel {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final IGetBankContactUseCase ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IGetTransferenceActionUseCase IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IGetTransferenceNavigationUseCase IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IDeleteContactUseCase ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final SchedulerFacade Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IReporter WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final IBankContactDetailUIModel FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i);
        int i9 = ~(i5 | i);
        int i10 = i7 | (~i);
        int i11 = i9 | (~(i10 | i2));
        int i12 = (~i2) | i10;
        int i13 = i5 + i + i4 + (770105990 * i6) + ((-157043368) * i3);
        int i14 = i13 * i13;
        int i15 = ((315592168 * i5) - 1432092672) + ((-1000312294) * i) + ((-1315904462) * i8) + ((-657952231) * i11) + (657952231 * i12) + ((-342360064) * i4) + ((-2121269248) * i6) + (1950351360 * i3) + ((-66846720) * i14);
        int i16 = (i5 * 105828664) + 1394048361 + (i * 105827886) + (i8 * (-778)) + (i11 * (-389)) + (i12 * 389) + (i4 * 105828275) + (i6 * (-227623502)) + (i3 * 619312264) + (i14 * 1925971968);
        switch (i15 + (i16 * i16 * 261881856)) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return FlutterError(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                return WakelockPlusApiCompanion(objArr);
            default:
                BankContactDetailViewModel bankContactDetailViewModel = (BankContactDetailViewModel) objArr[0];
                BankContactListItem bankContactListItem = (BankContactListItem) objArr[1];
                int i17 = 2 % 2;
                int i18 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
                WakelockPlusApiCompanioncodec2 = i18 % 128;
                int i19 = i18 % 2;
                Intrinsics.checkNotNullParameter(bankContactListItem, "");
                UseCaseResult<BankContact> useCaseResultFlutterError = bankContactDetailViewModel.ColorUtils.FlutterError();
                if (useCaseResultFlutterError instanceof UseCaseResult.Success) {
                    int i20 = WakelockPlusApiCompanioncodec2 + 97;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i20 % 128;
                    int i21 = i20 % 2;
                    bankContactDetailViewModel.FlutterError((BankContact) ((UseCaseResult.Success) useCaseResultFlutterError).getValue(), bankContactListItem.getId());
                } else {
                    if (!(useCaseResultFlutterError instanceof UseCaseResult.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    int i22 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
                    WakelockPlusApiCompanioncodec2 = i22 % 128;
                    int i23 = i22 % 2;
                    bankContactDetailViewModel.WakelockPlusApi.FlutterError(((UseCaseResult.Failure) useCaseResultFlutterError).getError());
                    bankContactDetailViewModel.WakelockPlusApi().setValue(BankContactDetailViewModelState.OnDeleteContactAccountError.INSTANCE);
                }
                return null;
        }
    }

    @Inject
    public BankContactDetailViewModel(IDeleteContactUseCase iDeleteContactUseCase, IGetBankContactUseCase iGetBankContactUseCase, IGetTransferenceNavigationUseCase iGetTransferenceNavigationUseCase, IGetTransferenceActionUseCase iGetTransferenceActionUseCase, IBankContactDetailUIModel iBankContactDetailUIModel, SchedulerFacade schedulerFacade, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iDeleteContactUseCase, "");
        Intrinsics.checkNotNullParameter(iGetBankContactUseCase, "");
        Intrinsics.checkNotNullParameter(iGetTransferenceNavigationUseCase, "");
        Intrinsics.checkNotNullParameter(iGetTransferenceActionUseCase, "");
        Intrinsics.checkNotNullParameter(iBankContactDetailUIModel, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtilsCompanion = iDeleteContactUseCase;
        this.ColorUtils = iGetBankContactUseCase;
        this.IsEnabledMessageCompanion = iGetTransferenceNavigationUseCase;
        this.IsEnabledMessage = iGetTransferenceActionUseCase;
        this.FlutterError = iBankContactDetailUIModel;
        this.Messages_gKt = schedulerFacade;
        this.WakelockPlusApi = iReporter;
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 5;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventIsEnabledMessageCompanion = BankContactDetailViewModel.IsEnabledMessageCompanion();
                int i4 = IsEnabledMessageCompanion + 97;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventIsEnabledMessageCompanion;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 97;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return BankContactDetailViewModel.IsEnabledMessage();
                }
                BankContactDetailViewModel.IsEnabledMessage();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 17;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventFlutterError = BankContactDetailViewModel.FlutterError();
                int i4 = ColorUtils + 39;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventFlutterError;
            }
        });
    }

    private static final SingleLiveEvent WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanioncodec2 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 91 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<BankContactDetailViewModelState> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<BankContactDetailViewModelState> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanion.getValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent ToggleMessage() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Boolean> singleLiveEvent = (SingleLiveEvent) this.ToggleMessage.getValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent WakelockPlusApiCompanion() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<NavDirection> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<NavDirection> singleLiveEvent = (SingleLiveEvent) this.ToggleMessageCompanion.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return singleLiveEvent;
    }

    /* JADX INFO: renamed from: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$onCreate$1 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        public final void IsEnabledMessage(Throwable th) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(th, "");
                ((IReporter) this.receiver).FlutterError(th);
                throw null;
            }
            Intrinsics.checkNotNullParameter(th, "");
            ((IReporter) this.receiver).FlutterError(th);
            int i3 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Throwable th) {
            Unit unit;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessage(th);
            if (i3 != 0) {
                unit = Unit.INSTANCE;
                int i4 = 88 / 0;
            } else {
                unit = Unit.INSTANCE;
            }
            int i5 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return unit;
            }
            throw null;
        }

        AnonymousClass1(Object obj) {
            super(1, obj, IReporter.class, "logErrorEvent", "logErrorEvent(Ljava/lang/Throwable;)V", 0);
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$onCreate$2 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<IBankContact, List<? extends BankContactListItem>> {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        public final List<BankContactListItem> IsEnabledMessageCompanion(IBankContact iBankContact) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(iBankContact, "");
            List<BankContactListItem> listColorUtils = ((IBankContactDetailUIModel) this.receiver).ColorUtils(iBankContact);
            int i4 = IsEnabledMessageCompanion + 83;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return listColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ List<? extends BankContactListItem> invoke(IBankContact iBankContact) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            List<BankContactListItem> listIsEnabledMessageCompanion = IsEnabledMessageCompanion(iBankContact);
            int i4 = FlutterError + 57;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 20 / 0;
            }
            return listIsEnabledMessageCompanion;
        }

        AnonymousClass2(Object obj) {
            super(1, obj, IBankContactDetailUIModel.class, "getContactVO", "getContactVO(Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact;)Ljava/util/List;", 0);
        }
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final Unit ColorUtilsCompanion(BankContactDetailViewModel bankContactDetailViewModel, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankContactDetailViewModel, "");
        SingleLiveEvent<BankContactDetailViewModelState> singleLiveEventWakelockPlusApi = bankContactDetailViewModel.WakelockPlusApi();
        Intrinsics.checkNotNull(list);
        singleLiveEventWakelockPlusApi.setValue(new BankContactDetailViewModelState.OnGetBankContactDetail(list));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit Messages_gKt(BankContactDetailViewModel bankContactDetailViewModel, Throwable th) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankContactDetailViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            bankContactDetailViewModel.WakelockPlusApi().setValue(BankContactDetailViewModelState.OnGetBankContactDetailError.INSTANCE);
            unit = Unit.INSTANCE;
            int i3 = 12 / 0;
        } else {
            Intrinsics.checkNotNullParameter(bankContactDetailViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            bankContactDetailViewModel.WakelockPlusApi().setValue(BankContactDetailViewModelState.OnGetBankContactDetailError.INSTANCE);
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.ColorUtils.IsEnabledMessage(), this.Messages_gKt);
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.WakelockPlusApi);
        Single singleDoOnError = singleFlutterError.doOnError(new Consumer() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 59;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                BankContactDetailViewModel.IsEnabledMessage(anonymousClass1, obj);
                if (i4 != 0) {
                    int i5 = 86 / 0;
                }
            }
        });
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.FlutterError);
        Single map = singleDoOnError.map(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 53;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listColorUtils = BankContactDetailViewModel.ColorUtils(anonymousClass2, obj);
                int i5 = ColorUtils + 121;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 56 / 0;
                }
                return listColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(map, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = BankContactDetailViewModel.ColorUtils(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = ColorUtils + 107;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 78 / 0;
                }
                return unitColorUtils;
            }
        }, new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                BankContactDetailViewModel bankContactDetailViewModel = this.IsEnabledMessageCompanion;
                List list = (List) obj;
                if (i4 == 0) {
                    return BankContactDetailViewModel.ColorUtils(bankContactDetailViewModel, list);
                }
                BankContactDetailViewModel.ColorUtils(bankContactDetailViewModel, list);
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        this.ColorUtils.IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(BankContactDetailViewModel bankContactDetailViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankContactDetailViewModel, "");
            bankContactDetailViewModel.ColorUtils().setValue(Boolean.TRUE);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bankContactDetailViewModel, "");
        bankContactDetailViewModel.ColorUtils().setValue(Boolean.TRUE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 69 / 0;
        }
        return unit2;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 15 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        BankContactDetailViewModel bankContactDetailViewModel = (BankContactDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bankContactDetailViewModel, "");
            bankContactDetailViewModel.ColorUtils().setValue(Boolean.FALSE);
            bankContactDetailViewModel.WakelockPlusApi().setValue(BankContactDetailViewModelState.OnDeleteFullContactSuccess.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(bankContactDetailViewModel, "");
        bankContactDetailViewModel.ColorUtils().setValue(Boolean.FALSE);
        bankContactDetailViewModel.WakelockPlusApi().setValue(BankContactDetailViewModelState.OnDeleteFullContactSuccess.INSTANCE);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        BankContactDetailViewModel bankContactDetailViewModel = (BankContactDetailViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankContactDetailViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        bankContactDetailViewModel.ColorUtils().setValue(Boolean.FALSE);
        bankContactDetailViewModel.WakelockPlusApi().setValue(BankContactDetailViewModelState.OnDeleteFullContactError.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
        return unit;
    }

    private final void IsEnabledMessageCompanion(BankContact p0) {
        int i = 2 % 2;
        Object[] objArr = {this.ColorUtilsCompanion.ColorUtilsCompanion(p0.getContactId()), this.Messages_gKt};
        Completable completable = (Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = BankContactDetailViewModel.FlutterError(this.IsEnabledMessage);
                int i5 = ColorUtilsCompanion + 115;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        Completable completableDoOnSubscribe = completable.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                BankContactDetailViewModel.ColorUtilsCompanion(-524853323, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{function1, obj}, 524853324, SamplingUtil.IsEnabledMessage());
                int i5 = ColorUtilsCompanion + 25;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final BankContactDetailViewModel$deleteFullContact$2 bankContactDetailViewModel$deleteFullContact$2 = new BankContactDetailViewModel$deleteFullContact$2(this.WakelockPlusApi);
        Completable completableDoOnError = completableDoOnSubscribe.doOnError(new Consumer() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda10
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                BankContactDetailViewModel.ColorUtilsCompanion(bankContactDetailViewModel$deleteFullContact$2, obj);
                int i5 = FlutterError + 89;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableDoOnError, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(completableDoOnError, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda11
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = BankContactDetailViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessage + 83;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        }, (Function0<Unit>) new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 89;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = BankContactDetailViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion);
                int i5 = FlutterError + 91;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        BankContactDetailViewModel bankContactDetailViewModel = (BankContactDetailViewModel) objArr[0];
        PixAccountContactCellVO pixAccountContactCellVO = (PixAccountContactCellVO) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pixAccountContactCellVO, "");
        bankContactDetailViewModel.WakelockPlusApi().setValue(new BankContactDetailViewModelState.OnGoToPixKeyFlow(new PixContactData(pixAccountContactCellVO.getKey())));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        BankContactDetailViewModel bankContactDetailViewModel = (BankContactDetailViewModel) objArr[0];
        DeleteActionResult deleteActionResult = (DeleteActionResult) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankContactDetailViewModel, "");
            boolean z = deleteActionResult instanceof DeleteActionResult.ChildDeleted;
            throw null;
        }
        Intrinsics.checkNotNullParameter(bankContactDetailViewModel, "");
        if (deleteActionResult instanceof DeleteActionResult.ChildDeleted) {
            DeleteActionResult.ChildDeleted childDeleted = (DeleteActionResult.ChildDeleted) deleteActionResult;
            bankContactDetailViewModel.ColorUtils.IsEnabledMessageCompanion(childDeleted.getBankContact());
            bankContactDetailViewModel.WakelockPlusApi().setValue(new BankContactDetailViewModelState.OnGetBankContactDetailAfterRemoval(bankContactDetailViewModel.FlutterError.ColorUtilsCompanion(childDeleted.getIndexOfRemovedElement())));
            bankContactDetailViewModel.WakelockPlusApi().setValue(BankContactDetailViewModelState.OnDeleteContactAccountSuccess.INSTANCE);
            int i3 = WakelockPlusApiCompanioncodec2 + 83;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
        } else {
            if (!Intrinsics.areEqual(deleteActionResult, DeleteActionResult.FatherDeleted.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = WakelockPlusApiCompanioncodec2 + 67;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            bankContactDetailViewModel.WakelockPlusApi().setValue(BankContactDetailViewModelState.OnDeleteFullContactSuccess.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessage(BankContactDetailViewModel bankContactDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankContactDetailViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            bankContactDetailViewModel.WakelockPlusApi().setValue(BankContactDetailViewModelState.OnDeleteContactAccountError.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(bankContactDetailViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        bankContactDetailViewModel.WakelockPlusApi().setValue(BankContactDetailViewModelState.OnDeleteContactAccountError.INSTANCE);
        int i3 = 9 / 0;
        return Unit.INSTANCE;
    }

    private final void FlutterError(BankContact p0, String p1) {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.ColorUtilsCompanion.IsEnabledMessage(p0, p1), this.Messages_gKt);
        final BankContactDetailViewModel$deleteBankAccountEntry$1 bankContactDetailViewModel$deleteBankAccountEntry$1 = new BankContactDetailViewModel$deleteBankAccountEntry$1(this.WakelockPlusApi);
        Single singleDoOnError = singleFlutterError.doOnError(new Consumer() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 123;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                BankContactDetailViewModel.ColorUtilsCompanion(452934562, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{bankContactDetailViewModel$deleteBankAccountEntry$1, obj}, -452934554, SamplingUtil.IsEnabledMessage());
                int i5 = ColorUtilsCompanion + 83;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnError, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda14
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 81;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = BankContactDetailViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessage + 87;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = BankContactDetailViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (DeleteActionResult) obj);
                int i5 = ColorUtils + 49;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion(BankAccountContactCellVO p0, BankContact p1) {
        BankContactDetailViewModelState.OnGoToTransferTEDFlow onGoToTransferTEDFlowColorUtils;
        int i = 2 % 2;
        SingleLiveEvent<BankContactDetailViewModelState> singleLiveEventWakelockPlusApi = WakelockPlusApi();
        int i2 = WhenMappings.$EnumSwitchMapping$2[this.IsEnabledMessageCompanion.ColorUtils(p0.getTransactionOptions(), p0.getIspbCode()).ordinal()];
        if (i2 == 1) {
            onGoToTransferTEDFlowColorUtils = ColorUtils(p0, p1);
        } else if (i2 != 2) {
            int i3 = WakelockPlusApiCompanioncodec2 + 101;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            if (i3 % 2 == 0 ? i2 != 3 : i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            onGoToTransferTEDFlowColorUtils = IsEnabledMessage(p0, p1);
        } else {
            onGoToTransferTEDFlowColorUtils = ColorUtils(p0);
        }
        singleLiveEventWakelockPlusApi.setValue(onGoToTransferTEDFlowColorUtils);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
    }

    private static BankContactDetailViewModelState.OnGoToPixXPBankDataFlow ColorUtils(BankAccountContactCellVO p0) {
        int i = 2 % 2;
        BankContactDetailViewModelState.OnGoToPixXPBankDataFlow onGoToPixXPBankDataFlow = new BankContactDetailViewModelState.OnGoToPixXPBankDataFlow(new TefContactData(p0.getAgency(), p0.getBankAccount()));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return onGoToPixXPBankDataFlow;
        }
        throw null;
    }

    private static BankContactDetailViewModelState.OnGoToPixBankDataFlow IsEnabledMessage(BankAccountContactCellVO p0, BankContact p1) {
        int i = 2 % 2;
        String name = p1.getName();
        String document = p1.getDocument();
        String heading = p0.getHeading();
        long bankCode = p0.getBankCode();
        long ispbCode = p0.getIspbCode();
        String agency = p0.getAgency();
        String bankAccount = p0.getBankAccount();
        BeneficiaryAccountType.Companion companion = BeneficiaryAccountType.INSTANCE;
        BankContactDetailViewModelState.OnGoToPixBankDataFlow onGoToPixBankDataFlow = new BankContactDetailViewModelState.OnGoToPixBankDataFlow(new BankContactData(name, document, heading, bankCode, ispbCode, agency, bankAccount, BeneficiaryAccountType.Companion.IsEnabledMessageCompanion(p0.getAccountType())));
        int i2 = WakelockPlusApiCompanioncodec2 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return onGoToPixBankDataFlow;
        }
        throw null;
    }

    private static BankContactDetailViewModelState.OnGoToTransferTEDFlow ColorUtils(BankAccountContactCellVO p0, BankContact p1) {
        int i = 2 % 2;
        String bankAccount = p0.getBankAccount();
        BeneficiaryAccountType.Companion companion = BeneficiaryAccountType.INSTANCE;
        int beneficiaryTEDId = BeneficiaryAccountType.Companion.IsEnabledMessageCompanion(p0.getAccountType()).getBeneficiaryTEDId();
        String agency = p0.getAgency();
        long ispbCode = p0.getIspbCode();
        long bankCode = p0.getBankCode();
        String heading = p0.getHeading();
        BankContactDetailViewModelState.OnGoToTransferTEDFlow onGoToTransferTEDFlow = new BankContactDetailViewModelState.OnGoToTransferTEDFlow(new ToTEDNavDirection.FromBankContacts(p1.getName(), p1.getDocument(), heading, bankCode, ispbCode, agency, beneficiaryTEDId, bankAccount));
        int i2 = WakelockPlusApiCompanioncodec2 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 69 / 0;
        }
        return onGoToTransferTEDFlow;
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        UseCaseResult<BankContact> useCaseResultFlutterError = this.ColorUtils.FlutterError();
        if (useCaseResultFlutterError instanceof UseCaseResult.Success) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessageCompanion((BankContact) ((UseCaseResult.Success) useCaseResultFlutterError).getValue());
            return;
        }
        if (!(useCaseResultFlutterError instanceof UseCaseResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            this.WakelockPlusApi.FlutterError(((UseCaseResult.Failure) useCaseResultFlutterError).getError());
            WakelockPlusApi().setValue(BankContactDetailViewModelState.OnDeleteFullContactError.INSTANCE);
        } else {
            this.WakelockPlusApi.FlutterError(((UseCaseResult.Failure) useCaseResultFlutterError).getError());
            WakelockPlusApi().setValue(BankContactDetailViewModelState.OnDeleteFullContactError.INSTANCE);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0057 A[PHI: r1 r2 r7
      0x0057: PHI (r1v11 br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact) = 
      (r1v10 br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact)
      (r1v15 br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact)
     binds: [B:35:0x0055, B:32:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r2v6 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState>) = 
      (r2v5 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState>)
      (r2v9 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState>)
     binds: [B:35:0x0055, B:32:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r7v5 int) = (r7v4 int), (r7v8 int) binds: [B:35:0x0055, B:32:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076 A[PHI: r1 r2
      0x0076: PHI (r1v12 br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact) = 
      (r1v10 br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact)
      (r1v15 br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact)
     binds: [B:35:0x0055, B:32:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0076: PHI (r2v8 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState>) = 
      (r2v5 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState>)
      (r2v9 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState>)
     binds: [B:35:0x0055, B:32:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO r6, br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.domain.SelectedTransferType r7) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            br.com.xpinc.financeui.bankcontacts.detail.domain.IGetBankContactUseCase r1 = r5.ColorUtils
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult r1 = r1.FlutterError()
            boolean r2 = r1 instanceof br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult.Success
            if (r2 == 0) goto L80
            int r2 = br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel.WakelockPlusApiCompanioncodec2
            int r2 = r2 + 23
            int r3 = r2 % 128
            br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r3
            int r2 = r2 % r0
            r3 = 1
            if (r2 == 0) goto L41
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult$Success r1 = (br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult.Success) r1
            java.lang.Object r1 = r1.getValue()
            br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact r1 = (br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact) r1
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r2 = r5.WakelockPlusApi()
            int[] r4 = br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel.WhenMappings.$EnumSwitchMapping$0
            int r7 = r7.ordinal()
            r7 = r4[r7]
            if (r7 == r3) goto L76
            goto L57
        L41:
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult$Success r1 = (br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult.Success) r1
            java.lang.Object r1 = r1.getValue()
            br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact r1 = (br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact) r1
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r2 = r5.WakelockPlusApi()
            int[] r4 = br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel.WhenMappings.$EnumSwitchMapping$0
            int r7 = r7.ordinal()
            r7 = r4[r7]
            if (r7 == r3) goto L76
        L57:
            int r3 = br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel.WakelockPlusApiCompanioncodec2
            int r3 = r3 + 9
            int r4 = r3 % 128
            br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r4
            int r3 = r3 % r0
            if (r7 != r0) goto L70
            int r4 = r4 + 121
            int r7 = r4 % 128
            br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel.WakelockPlusApiCompanioncodec2 = r7
            int r4 = r4 % r0
            br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState$OnGoToTransferTEDFlow r6 = ColorUtils(r6, r1)
            br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState r6 = (br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState) r6
            goto L7c
        L70:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L76:
            br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState$OnGoToPixBankDataFlow r6 = IsEnabledMessage(r6, r1)
            br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState r6 = (br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState) r6
        L7c:
            r2.setValue(r6)
            return
        L80:
            boolean r6 = r1 instanceof br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult.Failure
            if (r6 == 0) goto L99
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult$Failure r1 = (br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult.Failure) r1
            java.lang.Throwable r6 = r1.getError()
            br.com.xpinc.mobile.commons.reporter.IReporter r7 = r5.WakelockPlusApi
            r7.FlutterError(r6)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r6 = r5.WakelockPlusApi()
            br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState$OnDefaultError r7 = br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModelState.OnDefaultError.INSTANCE
            r6.setValue(r7)
            return
        L99:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel.IsEnabledMessageCompanion(br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO, br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.domain.SelectedTransferType):void");
    }

    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            boolean z = this.ColorUtils.ColorUtilsCompanion() instanceof UseCaseResult.Success;
            obj.hashCode();
            throw null;
        }
        UseCaseResult<BeneficiaryLimit> useCaseResultColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        if (useCaseResultColorUtilsCompanion instanceof UseCaseResult.Success) {
            BeneficiaryLimit beneficiaryLimit = (BeneficiaryLimit) ((UseCaseResult.Success) useCaseResultColorUtilsCompanion).getValue();
            SingleLiveEvent<NavDirection> singleLiveEventColorUtilsCompanion = ColorUtilsCompanion();
            LimitType limitType = LimitType.Beneficiary;
            double maxLimit = beneficiaryLimit.getLimitActual().getMaxLimit();
            singleLiveEventColorUtilsCompanion.setValue(new ToChangePixLimitsNavDirection(new PixLimitDayTime(new PixCurrentLimit(beneficiaryLimit.getLimitActual().getActualValue(), beneficiaryLimit.getLimitActual().getMinLimit(), Double.valueOf(maxLimit)), null, null, 2, null), limitType, beneficiaryLimit.getTaxIdNumber()));
            return;
        }
        if (!(useCaseResultColorUtilsCompanion instanceof UseCaseResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            this.WakelockPlusApi.FlutterError(((UseCaseResult.Failure) useCaseResultColorUtilsCompanion).getError());
            WakelockPlusApi().setValue(BankContactDetailViewModelState.OnDefaultError.INSTANCE);
        } else {
            this.WakelockPlusApi.FlutterError(((UseCaseResult.Failure) useCaseResultColorUtilsCompanion).getError());
            WakelockPlusApi().setValue(BankContactDetailViewModelState.OnDefaultError.INSTANCE);
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        BankContactDetailViewModel bankContactDetailViewModel = (BankContactDetailViewModel) objArr[0];
        BankAccountContactCellVO bankAccountContactCellVO = (BankAccountContactCellVO) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankAccountContactCellVO, "");
        UseCaseResult<BankContact> useCaseResultFlutterError = bankContactDetailViewModel.ColorUtils.FlutterError();
        Object obj = null;
        if (!(useCaseResultFlutterError instanceof UseCaseResult.Success)) {
            if (!(useCaseResultFlutterError instanceof UseCaseResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            int i2 = WakelockPlusApiCompanioncodec2 + 63;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            bankContactDetailViewModel.WakelockPlusApi.FlutterError(((UseCaseResult.Failure) useCaseResultFlutterError).getError());
            bankContactDetailViewModel.WakelockPlusApi().setValue(BankContactDetailViewModelState.OnDefaultError.INSTANCE);
            return null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        BankContact bankContact = (BankContact) ((UseCaseResult.Success) useCaseResultFlutterError).getValue();
        int i6 = WhenMappings.$EnumSwitchMapping$1[bankContactDetailViewModel.IsEnabledMessage.IsEnabledMessage(bankAccountContactCellVO.getTransactionOptions()).ordinal()];
        if (i6 == 1) {
            bankContactDetailViewModel.ColorUtilsCompanion(bankAccountContactCellVO, bankContact);
            return null;
        }
        int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        if (i7 % 2 != 0 ? i6 != 2 : i6 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        bankContactDetailViewModel.WakelockPlusApi().setValue(new BankContactDetailViewModelState.OnShowChooseTransferType(bankAccountContactCellVO));
        int i8 = WakelockPlusApiCompanioncodec2 + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
        if (i8 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 27 / 0;
        }
        return null;
    }

    public final void ColorUtilsCompanion(PixAccountContactCellVO p0) {
        ColorUtilsCompanion(-2019877374, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{this, p0}, 2019877376, SamplingUtil.IsEnabledMessage());
    }

    public final void ColorUtilsCompanion(BankContactListItem p0) {
        ColorUtilsCompanion(-1723683881, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{this, p0}, 1723683881, SamplingUtil.IsEnabledMessage());
    }

    public final void ColorUtilsCompanion(BankAccountContactCellVO p0) {
        ColorUtilsCompanion(1271985718, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{this, p0}, -1271985714, SamplingUtil.IsEnabledMessage());
    }

    private static final List Messages_gKt(Function1 function1, Object obj) {
        return (List) ColorUtilsCompanion(1653481326, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{function1, obj}, -1653481323, SamplingUtil.IsEnabledMessage());
    }

    private static final Unit ColorUtils(BankContactDetailViewModel bankContactDetailViewModel) {
        return (Unit) ColorUtilsCompanion(626066648, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{bankContactDetailViewModel}, -626066643, SamplingUtil.IsEnabledMessage());
    }

    private static final Unit FlutterError(BankContactDetailViewModel bankContactDetailViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(-601792418, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{bankContactDetailViewModel, th}, 601792425, SamplingUtil.IsEnabledMessage());
    }

    private static final Unit ColorUtils(BankContactDetailViewModel bankContactDetailViewModel, DeleteActionResult deleteActionResult) {
        return (Unit) ColorUtilsCompanion(-1483332261, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{bankContactDetailViewModel, deleteActionResult}, 1483332267, SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        SingleLiveEvent singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
            int i3 = 31 / 0;
        } else {
            singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(BankContactDetailViewModel bankContactDetailViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 == 0) {
            objArr[0] = bankContactDetailViewModel;
            throw null;
        }
        objArr[0] = bankContactDetailViewModel;
        Unit unit = (Unit) ColorUtilsCompanion(626066648, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), objArr, -626066643, SamplingUtil.IsEnabledMessage());
        int i3 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(BankContactDetailViewModel bankContactDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Messages_gKt(bankContactDetailViewModel, th);
            throw null;
        }
        Unit unitMessages_gKt = Messages_gKt(bankContactDetailViewModel, th);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit FlutterError(BankContactDetailViewModel bankContactDetailViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(bankContactDetailViewModel);
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(BankContactDetailViewModel bankContactDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(bankContactDetailViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(BankContactDetailViewModel bankContactDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(-601792418, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{bankContactDetailViewModel, th}, 601792425, SamplingUtil.IsEnabledMessage());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(BankContactDetailViewModel bankContactDetailViewModel, DeleteActionResult deleteActionResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(-1483332261, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{bankContactDetailViewModel, deleteActionResult}, 1483332267, SamplingUtil.IsEnabledMessage());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 62 / 0;
        }
        return unit;
    }

    public static /* synthetic */ List ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return (List) ColorUtilsCompanion(1653481326, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{function1, obj}, -1653481323, SamplingUtil.IsEnabledMessage());
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[SelectedTransferType.values().length];
            try {
                iArr[SelectedTransferType.IsEnabledMessageCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectedTransferType.ColorUtils.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TransferenceActionEnum.values().length];
            try {
                iArr2[TransferenceActionEnum.NAVIGATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TransferenceActionEnum.SHOW_SHEET_WITH_OPTIONS.ordinal()] = 2;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[TransferenceNavigationEnum.values().length];
            try {
                iArr3[TransferenceNavigationEnum.TO_TED.ordinal()] = 1;
                int i2 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                int i4 = 2 % 2;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[TransferenceNavigationEnum.TO_TEF.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[TransferenceNavigationEnum.TO_PIX.ordinal()] = 3;
                int i5 = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 2 % 2;
                }
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessage();
        }
        ToggleMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(BankContactDetailViewModel bankContactDetailViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(bankContactDetailViewModel, list);
        }
        ColorUtilsCompanion(bankContactDetailViewModel, list);
        throw null;
    }
}
