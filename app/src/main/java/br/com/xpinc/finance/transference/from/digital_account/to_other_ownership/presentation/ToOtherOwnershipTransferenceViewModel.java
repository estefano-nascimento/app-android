package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.interactor.IToOtherOwnershipTransferenceInteractor;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.otp.IRxOtpStopWatch;
import br.com.xpinc.financecomponenents.otp.OtpState;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0014\u0010#\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"R!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0$8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b#\u0010&R!\u0010(\u001a\b\u0012\u0004\u0012\u00020'0$8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b\u001e\u0010&R!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020)0$8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b(\u0010&"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/IToOtherOwnershipTransferenceUIModel;", "p2", "Lbr/com/xpinc/financecomponenents/otp/IRxOtpStopWatch;", "p3", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/interactor/IToOtherOwnershipTransferenceInteractor;", "p4", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/IToOtherOwnershipTransferenceUIModel;Lbr/com/xpinc/financecomponenents/otp/IRxOtpStopWatch;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/interactor/IToOtherOwnershipTransferenceInteractor;)V", "", "WakelockPlusApi", "()V", "Messages_gKt", "", "FlutterError", "(Ljava/lang/Throwable;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)V", "ArtificialStackFrames", "Lbr/com/xpinc/financecomponenents/otp/OtpState;", "IsEnabledMessage", "(Lbr/com/xpinc/financecomponenents/otp/OtpState;)V", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ColorUtils", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/IToOtherOwnershipTransferenceUIModel;", "Lbr/com/xpinc/financecomponenents/otp/IRxOtpStopWatch;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/interactor/IToOtherOwnershipTransferenceInteractor;", "IsEnabledMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Lazy;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceState;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToOtherOwnershipTransferenceViewModel extends BaseViewModel {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IRxOtpStopWatch FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IReporter ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IToOtherOwnershipTransferenceInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SchedulerFacade IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IToOtherOwnershipTransferenceUIModel ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i4);
        int i9 = ~i4;
        int i10 = i8 | (~(i9 | i));
        int i11 = (~(i4 | i)) | (~((~i) | i7 | i9));
        int i12 = i7 | i | i9;
        int i13 = i + i5 + i2 + (1362283521 * i6) + ((-853422242) * i3);
        int i14 = i13 * i13;
        int i15 = ((1713903284 * i) - 1228931072) + ((-782767794) * i5) + (i10 * 1248335539) + (1248335539 * i11) + ((-1248335539) * i12) + (i2 * 465567744) + (465567744 * i6) + (1887436800 * i3) + ((-1154482176) * i14);
        int i16 = ((i * 722868660) - 41817558) + (i5 * 722869710) + (i10 * (-525)) + (i11 * (-525)) + (i12 * 525) + (i2 * 722869185) + (i6 * 1172694977) + (i3 * (-747618338)) + (i14 * 791674880);
        int i17 = i15 + (i16 * i16 * 751828992);
        return i17 != 1 ? i17 != 2 ? FlutterError(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ToOtherOwnershipTransferenceViewModel toOtherOwnershipTransferenceViewModel = (ToOtherOwnershipTransferenceViewModel) objArr[0];
        OtpState otpState = (OtpState) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        toOtherOwnershipTransferenceViewModel.IsEnabledMessage(otpState);
        if (i3 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void FlutterError(ToOtherOwnershipTransferenceViewModel toOtherOwnershipTransferenceViewModel, ReceiptVO receiptVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        toOtherOwnershipTransferenceViewModel.ColorUtilsCompanion(receiptVO);
        int i4 = WakelockPlusApi + 71;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void FlutterError(ToOtherOwnershipTransferenceViewModel toOtherOwnershipTransferenceViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        toOtherOwnershipTransferenceViewModel.FlutterError(th);
        int i4 = WakelockPlusApi + 41;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Inject
    public ToOtherOwnershipTransferenceViewModel(SchedulerFacade schedulerFacade, IReporter iReporter, IToOtherOwnershipTransferenceUIModel iToOtherOwnershipTransferenceUIModel, IRxOtpStopWatch iRxOtpStopWatch, IToOtherOwnershipTransferenceInteractor iToOtherOwnershipTransferenceInteractor) {
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iToOtherOwnershipTransferenceUIModel, "");
        Intrinsics.checkNotNullParameter(iRxOtpStopWatch, "");
        Intrinsics.checkNotNullParameter(iToOtherOwnershipTransferenceInteractor, "");
        this.IsEnabledMessage = schedulerFacade;
        this.ColorUtils = iReporter;
        this.ColorUtilsCompanion = iToOtherOwnershipTransferenceUIModel;
        this.FlutterError = iRxOtpStopWatch;
        this.IsEnabledMessageCompanion = iToOtherOwnershipTransferenceInteractor;
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 119;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataColorUtilsCompanion = ToOtherOwnershipTransferenceViewModel.ColorUtilsCompanion();
                int i4 = ColorUtilsCompanion + 69;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveDataColorUtilsCompanion;
            }
        });
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 69;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataFlutterError = ToOtherOwnershipTransferenceViewModel.FlutterError();
                int i4 = FlutterError + 93;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return mutableLiveDataFlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 29;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    ToOtherOwnershipTransferenceViewModel.IsEnabledMessage();
                    throw null;
                }
                MutableLiveData mutableLiveDataIsEnabledMessage = ToOtherOwnershipTransferenceViewModel.IsEnabledMessage();
                int i3 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    return mutableLiveDataIsEnabledMessage;
                }
                throw null;
            }
        });
    }

    private static final MutableLiveData ToggleMessageCompanion() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ToggleMessage + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Unit> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        MutableLiveData<Unit> mutableLiveData = (MutableLiveData) this.WakelockPlusApi.getValue();
        int i3 = WakelockPlusApi + 37;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return mutableLiveData;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ToOtherOwnershipTransferenceViewModel toOtherOwnershipTransferenceViewModel = (ToOtherOwnershipTransferenceViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData mutableLiveData = (MutableLiveData) toOtherOwnershipTransferenceViewModel.WakelockPlusApiCompanion.getValue();
        int i3 = WakelockPlusApi + 63;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveData;
    }

    private static final MutableLiveData ToggleMessage() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ToggleMessage + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ToOtherOwnershipTransferenceViewModel toOtherOwnershipTransferenceViewModel = (ToOtherOwnershipTransferenceViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveData = (MutableLiveData) toOtherOwnershipTransferenceViewModel.Messages_gKt.getValue();
        int i4 = ToggleMessage + 29;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
        return mutableLiveData;
    }

    private static final MutableLiveData WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApi + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final void WakelockPlusApi() {
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.ColorUtilsCompanion(RXExtKt.FlutterError(this.IsEnabledMessageCompanion.FlutterError(), this.IsEnabledMessage), (MutableLiveData<FinanceButtonState>) FlutterError(1636135453, new Object[]{this}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1636135451, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()), R.string.FlutterError), new ToOtherOwnershipTransferenceViewModel$sendThirdPartyTransferRequest$2(this), new ToOtherOwnershipTransferenceViewModel$sendThirdPartyTransferRequest$1(this)), getCompositeDisposable());
        int i2 = WakelockPlusApi + 17;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion().setValue(Unit.INSTANCE);
        int i4 = WakelockPlusApi + 81;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x001c, code lost:
    
        if (br.com.xpinc.finance.extensions.FinanceHttpExtKt.IsEnabledMessageCompanion(r10) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0029, code lost:
    
        if ((!br.com.xpinc.finance.extensions.FinanceHttpExtKt.IsEnabledMessageCompanion(r10)) != true) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x002b, code lost:
    
        r10 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel.ToggleMessage + 77;
        br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel.WakelockPlusApi = r10 % 128;
        r10 = r10 % 2;
        ArtificialStackFrames();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0037, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0038, code lost:
    
        ((androidx.view.MutableLiveData) FlutterError(-1433530791, new java.lang.Object[]{r9}, kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1433530792, kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils())).setValue(new br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferError(r9.ColorUtilsCompanion.ColorUtils(r10)));
        r10 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel.WakelockPlusApi + 47;
        br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel.ToggleMessage = r10 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
    
        if ((r10 % 2) == 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0075, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        r10 = null;
        r10.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(java.lang.Throwable r10) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel.WakelockPlusApi
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel.ToggleMessage = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L1f
            br.com.xpinc.mobile.commons.reporter.IReporter r1 = r9.ColorUtils
            r1.FlutterError(r10)
            boolean r1 = br.com.xpinc.finance.extensions.FinanceHttpExtKt.IsEnabledMessageCompanion(r10)
            r4 = 61
            int r4 = r4 / r2
            if (r1 == 0) goto L38
            goto L2b
        L1f:
            br.com.xpinc.mobile.commons.reporter.IReporter r1 = r9.ColorUtils
            r1.FlutterError(r10)
            boolean r1 = br.com.xpinc.finance.extensions.FinanceHttpExtKt.IsEnabledMessageCompanion(r10)
            r1 = r1 ^ r3
            if (r1 == r3) goto L38
        L2b:
            int r10 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel.ToggleMessage
            int r10 = r10 + 77
            int r1 = r10 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel.WakelockPlusApi = r1
            int r10 = r10 % r0
            r9.ArtificialStackFrames()
            return
        L38:
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r2] = r9
            int r5 = kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()
            int r4 = kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()
            int r7 = kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()
            int r6 = kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()
            r1 = -1433530791(0xffffffffaa8e0e59, float:-2.5234223E-13)
            r8 = 1433530792(0x5571f1a8, float:1.6626263E13)
            r2 = r3
            r3 = r4
            r4 = r6
            r6 = r8
            java.lang.Object r1 = FlutterError(r1, r2, r3, r4, r5, r6, r7)
            androidx.lifecycle.MutableLiveData r1 = (androidx.view.MutableLiveData) r1
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.IToOtherOwnershipTransferenceUIModel r2 = r9.ColorUtilsCompanion
            java.lang.String r10 = r2.ColorUtils(r10)
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState$OnThirdPartyTransferError r2 = new br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState$OnThirdPartyTransferError
            r2.<init>(r10)
            r1.setValue(r2)
            int r10 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel.WakelockPlusApi
            int r10 = r10 + 47
            int r1 = r10 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel.ToggleMessage = r1
            int r10 = r10 % r0
            if (r10 == 0) goto L76
            return
        L76:
            r10 = 0
            r10.hashCode()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel.FlutterError(java.lang.Throwable):void");
    }

    private final void ColorUtilsCompanion(ReceiptVO p0) {
        int i = 2 % 2;
        ((MutableLiveData) FlutterError(-1433530791, new Object[]{this}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1433530792, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils())).setValue(new ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess(p0));
        int i2 = ToggleMessage + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ArtificialStackFrames() {
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(this.FlutterError.IsEnabledMessage(), this.IsEnabledMessage), new ToOtherOwnershipTransferenceViewModel$resolveOtpFlow$2(this.ColorUtils), new ToOtherOwnershipTransferenceViewModel$resolveOtpFlow$1(this)), getCompositeDisposable());
        int i2 = WakelockPlusApi + 97;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(OtpState p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            if (p0 instanceof OtpState.StopwatchPlaceholder) {
                ((MutableLiveData) FlutterError(-1433530791, new Object[]{this}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1433530792, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils())).setValue(new ToOtherOwnershipTransferenceState.OnOtpPlaceholder(((OtpState.StopwatchPlaceholder) p0).ColorUtils()));
                return;
            } else {
                if (!(p0 instanceof OtpState.TakeAction)) {
                    throw new NoWhenBranchMatchedException();
                }
                WakelockPlusApi();
                int i3 = ToggleMessage + 123;
                WakelockPlusApi = i3 % 128;
                if (i3 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        }
        boolean z = p0 instanceof OtpState.StopwatchPlaceholder;
        throw null;
    }

    public final MutableLiveData<ToOtherOwnershipTransferenceState> WakelockPlusApiCompanion() {
        return (MutableLiveData) FlutterError(-1433530791, new Object[]{this}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1433530792, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    public final MutableLiveData<FinanceButtonState> ColorUtils() {
        return (MutableLiveData) FlutterError(1636135453, new Object[]{this}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1636135451, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    public static /* synthetic */ MutableLiveData FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataToggleMessage = ToggleMessage();
        int i4 = ToggleMessage + 55;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataToggleMessage;
    }

    public static /* synthetic */ MutableLiveData ColorUtilsCompanion() {
        MutableLiveData mutableLiveDataToggleMessageCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            mutableLiveDataToggleMessageCompanion = ToggleMessageCompanion();
            int i3 = 6 / 0;
        } else {
            mutableLiveDataToggleMessageCompanion = ToggleMessageCompanion();
        }
        int i4 = ToggleMessage + 37;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataToggleMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessage() {
        MutableLiveData mutableLiveDataWakelockPlusApiCompanioncodec2;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            mutableLiveDataWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
            int i3 = 5 / 0;
        } else {
            mutableLiveDataWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        }
        int i4 = WakelockPlusApi + 117;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataWakelockPlusApiCompanioncodec2;
    }
}
