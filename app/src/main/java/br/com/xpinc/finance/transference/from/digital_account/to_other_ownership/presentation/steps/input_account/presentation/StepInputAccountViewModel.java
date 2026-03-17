package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.analytics.IStepInputAccountAnalytics;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.interactor.IAccountDetailsInteractor;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import io.ktor.client.request.BuildersKt$post$$inlined$request$5;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0015\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\"R\u0014\u0010#\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020&0%8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010'\u001a\u0004\b(\u0010)R#\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170%8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010'\u001a\u0004\b*\u0010)R!\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0%8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b\u001f\u0010)R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0+8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b,\u0010-R!\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140+8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010-R!\u0010.\u001a\b\u0012\u0004\u0012\u0002000+8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b\u001d\u0010-"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/interactor/IAccountDetailsInteractor;", "p2", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "p3", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/analytics/IStepInputAccountAnalytics;", "p4", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/interactor/IAccountDetailsInteractor;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/analytics/IStepInputAccountAnalytics;)V", "", "onCreate", "()V", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountIntent;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountIntent;)V", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "FlutterError", "(Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "ICustomTabsCallbackDefault", "ToggleMessageCompanion", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Messages_gKt", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/interactor/IAccountDetailsInteractor;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "ColorUtils", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/analytics/IStepInputAccountAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "Lkotlin/Lazy;", "WakelockPlusApiCompanion", "()Landroidx/lifecycle/MutableLiveData;", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "WakelockPlusApiCompanioncodec2", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepInputAccountViewModel extends BaseViewModel {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;
    private final IStepInputAccountAnalytics ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ArtificialStackFrames;
    private final IUsingXPAccountTransferenceBuilder IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IAccountDetailsInteractor ColorUtilsCompanion;
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SchedulerFacade FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~((~i3) | i7 | i5);
        int i9 = (~i5) | i7;
        int i10 = i8 | (~(i9 | i3)) | (~(i4 | i3 | i5));
        int i11 = ~i9;
        int i12 = (~(i5 | i4)) | i3 | i11;
        int i13 = (~(i7 | i3)) | i11;
        int i14 = i4 + i3 + i6 + (933655473 * i) + ((-1037598838) * i2);
        int i15 = i14 * i14;
        int i16 = (((-1556109539) * i4) - 925892608) + (470833381 * i3) + (i10 * (-1134012188)) + (1134012188 * i12) + ((-1134012188) * i13) + (1604845568 * i6) + ((-1691877376) * i) + ((-393216000) * i2) + ((-1633878016) * i15);
        int i17 = ((i4 * (-727610197)) - 1081761860) + (i3 * (-727608285)) + (i10 * 956) + (i12 * (-956)) + (i13 * 956) + (i6 * (-727609241)) + (i * 1532828727) + (i2 * (-747900794)) + (i15 * 556466176);
        switch (i16 + (i17 * i17 * (-1911357440))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                int i18 = 2 % 2;
                MutableLiveData mutableLiveData = new MutableLiveData();
                int i19 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
                WakelockPlusApiCodec = i19 % 128;
                int i20 = i19 % 2;
                return mutableLiveData;
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return ToggleMessage(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    @Inject
    public StepInputAccountViewModel(SchedulerFacade schedulerFacade, IReporter iReporter, IAccountDetailsInteractor iAccountDetailsInteractor, IUsingXPAccountTransferenceBuilder iUsingXPAccountTransferenceBuilder, IStepInputAccountAnalytics iStepInputAccountAnalytics) {
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iAccountDetailsInteractor, "");
        Intrinsics.checkNotNullParameter(iUsingXPAccountTransferenceBuilder, "");
        Intrinsics.checkNotNullParameter(iStepInputAccountAnalytics, "");
        this.FlutterError = schedulerFacade;
        this.IsEnabledMessageCompanion = iReporter;
        this.ColorUtilsCompanion = iAccountDetailsInteractor;
        this.IsEnabledMessage = iUsingXPAccountTransferenceBuilder;
        this.ColorUtils = iStepInputAccountAnalytics;
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 97;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataColorUtils = StepInputAccountViewModel.ColorUtils();
                int i4 = ColorUtilsCompanion + 29;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return mutableLiveDataColorUtils;
                }
                throw null;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 13;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataIsEnabledMessageCompanion = StepInputAccountViewModel.IsEnabledMessageCompanion();
                int i4 = FlutterError + 3;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return mutableLiveDataIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel$$ExternalSyntheticLambda10
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 99;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
                int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
                MutableLiveData mutableLiveData = (MutableLiveData) StepInputAccountViewModel.IsEnabledMessage(BuildersKt$post$$inlined$request$5.FlutterError(), new Object[0], BuildersKt$post$$inlined$request$5.FlutterError(), 287711808, -287711802, iFlutterError, iFlutterError2);
                int i4 = IsEnabledMessage + 75;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveData;
            }
        });
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 73;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventFlutterError = StepInputAccountViewModel.FlutterError();
                int i4 = IsEnabledMessage + 89;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleLiveEventFlutterError;
                }
                throw null;
            }
        });
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 67;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
                    int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
                    return (SingleLiveEvent) StepInputAccountViewModel.IsEnabledMessage(BuildersKt$post$$inlined$request$5.FlutterError(), new Object[0], BuildersKt$post$$inlined$request$5.FlutterError(), 1225047595, -1225047593, iFlutterError, iFlutterError2);
                }
                int iFlutterError3 = BuildersKt$post$$inlined$request$5.FlutterError();
                int iFlutterError4 = BuildersKt$post$$inlined$request$5.FlutterError();
                throw null;
            }
        });
        this.ArtificialStackFrames = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 93;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventIsEnabledMessage = StepInputAccountViewModel.IsEnabledMessage();
                if (i3 != 0) {
                    int i4 = 53 / 0;
                }
                return singleLiveEventIsEnabledMessage;
            }
        });
    }

    private static final MutableLiveData WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<FinanceButtonState> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<FinanceButtonState> mutableLiveData = (MutableLiveData) this.ToggleMessageCompanion.getValue();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 60 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<String> ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<String> mutableLiveData = (MutableLiveData) this.Messages_gKt.getValue();
        int i4 = WakelockPlusApiCodec + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static final MutableLiveData ICustomTabsCallback() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApiCodec + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<Unit> Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Unit> mutableLiveData = (MutableLiveData) this.ToggleMessage.getValue();
        int i4 = WakelockPlusApiCodec + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static final SingleLiveEvent _BOUNDARY() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Unit> WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApi.getValue();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent _CREATION() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCodec + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<BeneficiaryInformation> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<BeneficiaryInformation> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanion.getValue();
        int i4 = WakelockPlusApiCodec + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StepInputAccountViewModel stepInputAccountViewModel = (StepInputAccountViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) stepInputAccountViewModel.ArtificialStackFrames.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCodec + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StepInputAccountViewModel stepInputAccountViewModel = (StepInputAccountViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        stepInputAccountViewModel.ColorUtils.FlutterError();
        int i4 = WakelockPlusApiCodec + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0019, code lost:
    
        if ((r4 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.GoToInputValueStep) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0021, code lost:
    
        if ((r4 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.GoToInputValueStep) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0023, code lost:
    
        FlutterError(((br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.GoToInputValueStep) r4).IsEnabledMessage());
        r4 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel.WakelockPlusApiCodec + 15;
        br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0035, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0039, code lost:
    
        if ((r4 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.QueryChanged) == true) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x003d, code lost:
    
        if ((r4 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.ConfirmButtonOnBottomSheetClicked) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003f, code lost:
    
        FlutterError(((br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.ConfirmButtonOnBottomSheetClicked) r4).ColorUtilsCompanion());
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0048, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x004e, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x004f, code lost:
    
        IsEnabledMessageCompanion(((br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.QueryChanged) r4).ColorUtilsCompanion());
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0058, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel.WakelockPlusApiCodec
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            boolean r1 = r4 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.GoToInputValueStep
            r2 = 88
            int r2 = r2 / 0
            if (r1 == 0) goto L36
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            boolean r1 = r4 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.GoToInputValueStep
            if (r1 == 0) goto L36
        L23:
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent$GoToInputValueStep r4 = (br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.GoToInputValueStep) r4
            java.lang.String r4 = r4.IsEnabledMessage()
            r3.FlutterError(r4)
            int r4 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel.WakelockPlusApiCodec
            int r4 = r4 + 15
            int r1 = r4 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r1
            int r4 = r4 % r0
            return
        L36:
            boolean r0 = r4 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.QueryChanged
            r1 = 1
            if (r0 == r1) goto L4f
            boolean r0 = r4 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.ConfirmButtonOnBottomSheetClicked
            if (r0 == 0) goto L49
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent$ConfirmButtonOnBottomSheetClicked r4 = (br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.ConfirmButtonOnBottomSheetClicked) r4
            br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation r4 = r4.ColorUtilsCompanion()
            r3.FlutterError(r4)
            return
        L49:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L4f:
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent$QueryChanged r4 = (br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent.QueryChanged) r4
            java.lang.String r4 = r4.ColorUtilsCompanion()
            r3.IsEnabledMessageCompanion(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel.IsEnabledMessage(br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountIntent):void");
    }

    private final void FlutterError(BeneficiaryInformation p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.IsEnabledMessageCompanion();
            this.IsEnabledMessage.ColorUtils(p0);
            ICustomTabsCallbackDefault();
            int i3 = 14 / 0;
        } else {
            this.ColorUtils.IsEnabledMessageCompanion();
            this.IsEnabledMessage.ColorUtils(p0);
            ICustomTabsCallbackDefault();
        }
        int i4 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage().setValue(null);
        if (p0.length() > 3) {
            WakelockPlusApiCompanion().setValue(new FinanceButtonState.Enabled(R.string.IPostMessageServiceDefault));
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        WakelockPlusApiCompanion().setValue(new FinanceButtonState.Disabled(R.string.IPostMessageServiceDefault));
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCodec = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(StepInputAccountViewModel stepInputAccountViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputAccountViewModel, "");
            stepInputAccountViewModel.Messages_gKt().setValue(Unit.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputAccountViewModel, "");
        stepInputAccountViewModel.Messages_gKt().setValue(Unit.INSTANCE);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel r10, java.lang.Throwable r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel.WakelockPlusApiCodec = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            br.com.xpinc.mobile.commons.reporter.IReporter r1 = r10.IsEnabledMessageCompanion
            r1.FlutterError(r11)
            boolean r1 = r11 instanceof br.com.xpinc.finance.service.core.request.RestfulError.Code400
            r3 = 81
            int r3 = r3 / r2
            if (r1 == 0) goto L3f
            goto L33
        L24:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            br.com.xpinc.mobile.commons.reporter.IReporter r1 = r10.IsEnabledMessageCompanion
            r1.FlutterError(r11)
            boolean r1 = r11 instanceof br.com.xpinc.finance.service.core.request.RestfulError.Code400
            if (r1 == 0) goto L3f
        L33:
            androidx.lifecycle.MutableLiveData r10 = r10.ToggleMessage()
            java.lang.String r11 = r11.getMessage()
            r10.setValue(r11)
            goto L69
        L3f:
            r11 = 1
            java.lang.Object[] r4 = new java.lang.Object[r11]
            r4[r2] = r10
            int r8 = io.ktor.client.request.BuildersKt$post$$inlined$request$5.FlutterError()
            int r9 = io.ktor.client.request.BuildersKt$post$$inlined$request$5.FlutterError()
            int r3 = io.ktor.client.request.BuildersKt$post$$inlined$request$5.FlutterError()
            int r5 = io.ktor.client.request.BuildersKt$post$$inlined$request$5.FlutterError()
            r7 = -786288956(0xffffffffd1222ec4, float:-4.353558E10)
            r6 = 786288956(0x2eddd13c, float:1.0087084E-10)
            java.lang.Object r10 = IsEnabledMessage(r3, r4, r5, r6, r7, r8, r9)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r10 = (br.com.xpinc.mobile.commons.livedata.SingleLiveEvent) r10
            int r11 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R.string.IEngagementSignalsCallbackStub
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r10.setValue(r11)
        L69:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            int r11 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r11 = r11 + 5
            int r1 = r11 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel.WakelockPlusApiCodec = r1
            int r11 = r11 % r0
            if (r11 == 0) goto L77
            return r10
        L77:
            r10 = 0
            r10.hashCode()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel.ColorUtils(br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel, java.lang.Throwable):kotlin.Unit");
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        Single singleColorUtilsCompanion = RXExtKt.ColorUtilsCompanion(RXExtKt.FlutterError(this.ColorUtilsCompanion.FlutterError(FinanceStringExtKt.ColorUtilsCompanion(p0)), this.FlutterError), WakelockPlusApiCompanion(), R.string.IPostMessageServiceDefault);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 27;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StepInputAccountViewModel.ColorUtils(this.ColorUtilsCompanion);
                int i5 = FlutterError + 97;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        Single singleDoOnSubscribe = singleColorUtilsCompanion.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StepInputAccountViewModel.IsEnabledMessageCompanion(function1, obj);
                int i5 = ColorUtils + 71;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnSubscribe, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StepInputAccountViewModel.IsEnabledMessageCompanion(this.FlutterError, (Throwable) obj);
                int i5 = IsEnabledMessage + 117;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }, new StepInputAccountViewModel$onNextButtonClick$2(WakelockPlusApiCompanionExternalSyntheticLambda0())), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(StepInputAccountViewModel stepInputAccountViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputAccountViewModel, "");
        stepInputAccountViewModel.Messages_gKt().setValue(Unit.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
        return unit;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ColorUtils(StepInputAccountViewModel stepInputAccountViewModel, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputAccountViewModel, "");
            stepInputAccountViewModel.WakelockPlusApiCompanioncodec2().setValue(unit);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputAccountViewModel, "");
        stepInputAccountViewModel.WakelockPlusApiCompanioncodec2().setValue(unit);
        Unit unit2 = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        Single singleJust = Single.just(Unit.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        Single singleColorUtilsCompanion = RXExtKt.ColorUtilsCompanion(RXExtKt.FlutterError(singleJust, this.FlutterError), WakelockPlusApiCompanion(), R.string.IPostMessageServiceDefault);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StepInputAccountViewModel.IsEnabledMessage(BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this.IsEnabledMessageCompanion}, BuildersKt$post$$inlined$request$5.FlutterError(), -915357592, 915357597, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
                int i5 = ColorUtilsCompanion + 15;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        Single singleDoOnSubscribe = singleColorUtilsCompanion.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 111;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    StepInputAccountViewModel.ColorUtilsCompanion(function1, obj);
                    throw null;
                }
                StepInputAccountViewModel.ColorUtilsCompanion(function1, obj);
                int i4 = IsEnabledMessage + 55;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnSubscribe, new StepInputAccountViewModel$onButtonAction$2(this.IsEnabledMessageCompanion), new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StepInputAccountViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (Unit) obj);
                int i5 = ColorUtilsCompanion + 63;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 91 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }), getCompositeDisposable());
        int i2 = WakelockPlusApiCodec + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataICustomTabsCallback = ICustomTabsCallback();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveDataICustomTabsCallback;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StepInputAccountViewModel stepInputAccountViewModel = (StepInputAccountViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stepInputAccountViewModel);
        int i4 = WakelockPlusApiCodec + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return _CREATION();
        }
        _CREATION();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        IsEnabledMessage(BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this}, BuildersKt$post$$inlined$request$5.FlutterError(), -1441739297, 1441739298, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    public final SingleLiveEvent<Integer> WakelockPlusApi() {
        return (SingleLiveEvent) IsEnabledMessage(BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{this}, BuildersKt$post$$inlined$request$5.FlutterError(), 786288956, -786288956, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    private static final SingleLiveEvent WakelockPlusApiCodec() {
        int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        return (SingleLiveEvent) IsEnabledMessage(BuildersKt$post$$inlined$request$5.FlutterError(), new Object[0], BuildersKt$post$$inlined$request$5.FlutterError(), 1452009069, -1452009066, iFlutterError, iFlutterError2);
    }

    private static final MutableLiveData ArtificialStackFrames() {
        int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        return (MutableLiveData) IsEnabledMessage(BuildersKt$post$$inlined$request$5.FlutterError(), new Object[0], BuildersKt$post$$inlined$request$5.FlutterError(), -1965290629, 1965290633, iFlutterError, iFlutterError2);
    }

    public static /* synthetic */ MutableLiveData ToggleMessageCompanion() {
        int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        return (MutableLiveData) IsEnabledMessage(BuildersKt$post$$inlined$request$5.FlutterError(), new Object[0], BuildersKt$post$$inlined$request$5.FlutterError(), 287711808, -287711802, iFlutterError, iFlutterError2);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtilsCompanion() {
        int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        return (SingleLiveEvent) IsEnabledMessage(BuildersKt$post$$inlined$request$5.FlutterError(), new Object[0], BuildersKt$post$$inlined$request$5.FlutterError(), 1225047595, -1225047593, iFlutterError, iFlutterError2);
    }

    public static /* synthetic */ MutableLiveData ColorUtils() {
        MutableLiveData mutableLiveDataWakelockPlusApiCompanionExternalSyntheticLambda1;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            mutableLiveDataWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
            int i3 = 42 / 0;
        } else {
            mutableLiveDataWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepInputAccountViewModel stepInputAccountViewModel) {
        return (Unit) IsEnabledMessage(BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{stepInputAccountViewModel}, BuildersKt$post$$inlined$request$5.FlutterError(), -915357592, 915357597, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            _BOUNDARY();
            throw null;
        }
        SingleLiveEvent singleLiveEvent_BOUNDARY = _BOUNDARY();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 68 / 0;
        }
        return singleLiveEvent_BOUNDARY;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) IsEnabledMessage(BuildersKt$post$$inlined$request$5.FlutterError(), new Object[0], BuildersKt$post$$inlined$request$5.FlutterError(), 1452009069, -1452009066, iFlutterError, iFlutterError2);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        MutableLiveData mutableLiveData = (MutableLiveData) IsEnabledMessage(BuildersKt$post$$inlined$request$5.FlutterError(), new Object[0], BuildersKt$post$$inlined$request$5.FlutterError(), -1965290629, 1965290633, iFlutterError, iFlutterError2);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepInputAccountViewModel stepInputAccountViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stepInputAccountViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtils(StepInputAccountViewModel stepInputAccountViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stepInputAccountViewModel);
        int i4 = WakelockPlusApiCodec + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepInputAccountViewModel stepInputAccountViewModel, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stepInputAccountViewModel, unit);
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtils;
    }
}
