package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import androidx.view.MutableLiveData;
import br.com.xpinc.antifraud.MFAEnrollmentResult;
import br.com.xpinc.antifraud.MFAFailStatus;
import br.com.xpinc.antifraud.MFAResultStatus;
import br.com.xpinc.finance.activation.advertisement.R;
import br.com.xpinc.finance.activation.advertisement.domain.interactor.IDigitalAccountAdvertisementInteractor;
import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountBanner;
import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.activation.advertisement.presentation.analytics.IDigitalAccountAdvertisementAnalytics;
import br.com.xpinc.finance.activation.advertisement.presentation.model.DigitalAccountAdvertisementIntent;
import br.com.xpinc.finance.activation.advertisement.presentation.model.PageVO;
import br.com.xpinc.finance.navigations.model.activation.DigitalAccountActivationFeedbackVO;
import br.com.xpinc.finance.navigations.model.activation.ToDigitalAccountActivationFeedback;
import br.com.xpinc.finance.navigations.model.activation.ToDigitalAccountActivationNavDirection;
import br.com.xpinc.finance.navigations.model.feedback.ToFeedbackNavDirection;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import io.reactivex.Single;
import io.reactivex.functions.Action;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 F2\u00020\u0001:\u0001FB9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u0012J\u000f\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\u000f\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u0012J\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010\u0012J\u000f\u0010#\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010\u0012J\u000f\u0010$\u001a\u00020\u0010H\u0002¢\u0006\u0004\b$\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020%H\u0002¢\u0006\u0004\b\u001a\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010 \u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00103\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00105\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00104R!\u0010*\u001a\b\u0012\u0004\u0012\u000207068GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u00108\u001a\u0004\b9\u0010:R!\u0010<\u001a\b\u0012\u0004\u0012\u00020;068GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\b/\u0010:R!\u00109\u001a\b\u0012\u0004\u0012\u00020>0=8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b9\u00108\u001a\u0004\b1\u0010?R!\u0010A\u001a\b\u0012\u0004\u0012\u00020@0=8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bA\u00108\u001a\u0004\bB\u0010?R!\u0010,\u001a\b\u0012\u0004\u0012\u00020C0=8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b3\u00108\u001a\u0004\b*\u0010?R'\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0D0=8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b5\u00108\u001a\u0004\bE\u0010?R!\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00100=8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u00108\u001a\u0004\bA\u0010?"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/analytics/IDigitalAccountAdvertisementAnalytics;", "p0", "Lbr/com/xpinc/finance/activation/advertisement/domain/interactor/IDigitalAccountAdvertisementInteractor;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/IDigitalAccountAdvertisementUIModel;", "p4", "Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;", "p5", "<init>", "(Lbr/com/xpinc/finance/activation/advertisement/presentation/analytics/IDigitalAccountAdvertisementAnalytics;Lbr/com/xpinc/finance/activation/advertisement/domain/interactor/IDigitalAccountAdvertisementInteractor;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/IDigitalAccountAdvertisementUIModel;Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;)V", "", "onCreate", "()V", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent;)V", "ICustomTabsServiceStubProxy", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackDefault", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner;)V", "ICustomTabsServiceDefault", "CoroutineDebuggingKt", "IEngagementSignalsCallback", "Lbr/com/xpinc/antifraud/MFAEnrollmentResult;", "ColorUtilsCompanion", "(Lbr/com/xpinc/antifraud/MFAEnrollmentResult;)V", "IEngagementSignalsCallbackDefault", "IEngagementSignalsCallback_Parcel", "ICustomTabsCallback", "", "(I)V", "ICustomTabsCallbackStubProxy", "()Lkotlin/Unit;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/analytics/IDigitalAccountAdvertisementAnalytics;", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/activation/advertisement/domain/interactor/IDigitalAccountAdvertisementInteractor;", "WakelockPlusApiCodec", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "FlutterError", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/IDigitalAccountAdvertisementUIModel;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;", "Messages_gKt", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "Lkotlin/Lazy;", "WakelockPlusApi", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/PageVO;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "ToggleMessage", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/financecomponenents/ScreenState;", "", "ArtificialStackFrames", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountAdvertisementViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int CoroutineDebuggingKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int _CREATION = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FinanceAntifraudCommand Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IDigitalAccountAdvertisementAnalytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IDigitalAccountAdvertisementInteractor IsEnabledMessage;
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final SchedulerFacade FlutterError;
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final IDigitalAccountAdvertisementUIModel ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final IReporter ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = (~((~i5) | i4)) | i2;
        int i8 = ~i2;
        int i9 = (~(i8 | i4)) | (~(i8 | i5)) | (~(i4 | i5));
        int i10 = (~(i5 | (~i4))) | i8;
        int i11 = i2 + i4 + i3 + ((-2137991558) * i6) + (111092868 * i);
        int i12 = i11 * i11;
        int i13 = (((-431794203) * i2) - 566755328) + (427185167 * i4) + (i7 * 1717982222) + (1717982222 * i9) + ((-1717982222) * i10) + ((-1290797056) * i3) + ((-1247805440) * i6) + ((-1807745024) * i) + ((-591921152) * i12);
        int i14 = (i2 * (-1469267343)) + 1003592187 + (i4 * (-1469268429)) + (i7 * (-362)) + (i9 * (-362)) + (i10 * 362) + (i3 * (-1469268067)) + (i6 * 1951436498) + (i * (-746069772)) + (i12 * (-1529348096));
        switch (i13 + (i14 * i14 * 1762131968)) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                return WakelockPlusApiCompanion(objArr);
            case 9:
                return ToggleMessageCompanion(objArr);
            case 10:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 11:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 12:
                return ArtificialStackFrames(objArr);
            case 13:
                DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = (DigitalAccountAdvertisementViewModel) objArr[0];
                FeedbackVO feedbackVO = (FeedbackVO) objArr[1];
                int i15 = 2 % 2;
                int i16 = ArtificialStackFrames + 77;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i16 % 128;
                int i17 = i16 % 2;
                Unit unitColorUtilsCompanion = ColorUtilsCompanion(digitalAccountAdvertisementViewModel, feedbackVO);
                int i18 = ArtificialStackFrames + 79;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i18 % 128;
                int i19 = i18 % 2;
                return unitColorUtilsCompanion;
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    public static final /* synthetic */ void ColorUtils(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, MFAEnrollmentResult mFAEnrollmentResult) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountAdvertisementViewModel.ColorUtilsCompanion(mFAEnrollmentResult);
        if (i3 != 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void ColorUtilsCompanion(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, DigitalAccountBanner digitalAccountBanner) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountAdvertisementViewModel.IsEnabledMessageCompanion(digitalAccountBanner);
        if (i3 != 0) {
            throw null;
        }
    }

    @Inject
    public DigitalAccountAdvertisementViewModel(IDigitalAccountAdvertisementAnalytics iDigitalAccountAdvertisementAnalytics, IDigitalAccountAdvertisementInteractor iDigitalAccountAdvertisementInteractor, SchedulerFacade schedulerFacade, IReporter iReporter, IDigitalAccountAdvertisementUIModel iDigitalAccountAdvertisementUIModel, FinanceAntifraudCommand financeAntifraudCommand) {
        Intrinsics.checkNotNullParameter(iDigitalAccountAdvertisementAnalytics, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountAdvertisementInteractor, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountAdvertisementUIModel, "");
        Intrinsics.checkNotNullParameter(financeAntifraudCommand, "");
        this.IsEnabledMessageCompanion = iDigitalAccountAdvertisementAnalytics;
        this.IsEnabledMessage = iDigitalAccountAdvertisementInteractor;
        this.FlutterError = schedulerFacade;
        this.ColorUtilsCompanion = iReporter;
        this.ColorUtils = iDigitalAccountAdvertisementUIModel;
        this.Messages_gKt = financeAntifraudCommand;
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 61;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataColorUtilsCompanion = DigitalAccountAdvertisementViewModel.ColorUtilsCompanion();
                int i4 = ColorUtils + 123;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return mutableLiveDataColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 125;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataMessages_gKt = DigitalAccountAdvertisementViewModel.Messages_gKt();
                int i4 = ColorUtilsCompanion + 119;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveDataMessages_gKt;
            }
        });
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 3;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return DigitalAccountAdvertisementViewModel.WakelockPlusApiCompanion();
                }
                DigitalAccountAdvertisementViewModel.WakelockPlusApiCompanion();
                throw null;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 91;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventColorUtils = DigitalAccountAdvertisementViewModel.ColorUtils();
                int i4 = IsEnabledMessageCompanion + 65;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleLiveEventColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApiCodec = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 49;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return DigitalAccountAdvertisementViewModel.FlutterError();
                }
                DigitalAccountAdvertisementViewModel.FlutterError();
                throw null;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 3;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return DigitalAccountAdvertisementViewModel.IsEnabledMessageCompanion();
                }
                DigitalAccountAdvertisementViewModel.IsEnabledMessageCompanion();
                throw null;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda9
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 31;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return DigitalAccountAdvertisementViewModel.IsEnabledMessage();
                }
                DigitalAccountAdvertisementViewModel.IsEnabledMessage();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final MutableLiveData WakelockPlusApiCodec() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<FinanceButtonState> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return (MutableLiveData) this.ToggleMessageCompanion.getValue();
        }
        int i3 = 34 / 0;
        return (MutableLiveData) this.ToggleMessageCompanion.getValue();
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = (DigitalAccountAdvertisementViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return (MutableLiveData) digitalAccountAdvertisementViewModel.WakelockPlusApiCompanion.getValue();
        }
        int i3 = 19 / 0;
        return (MutableLiveData) digitalAccountAdvertisementViewModel.WakelockPlusApiCompanion.getValue();
    }

    private static final MutableLiveData ICustomTabsServiceStub() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsCallbackStub() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<NavDirection> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent<NavDirection> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApi.getValue();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return singleLiveEvent;
        }
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsService() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ArtificialStackFrames + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<String> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleLiveEvent) this.ToggleMessage.getValue();
        }
        throw null;
    }

    private static final SingleLiveEvent _BOUNDARY() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<ScreenState> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this.WakelockPlusApiCodec.getValue();
        }
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsService_Parcel() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 65 / 0;
        }
        return singleLiveEvent;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = (DigitalAccountAdvertisementViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleLiveEvent) digitalAccountAdvertisementViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue();
        }
        int i3 = 5 / 0;
        return (SingleLiveEvent) digitalAccountAdvertisementViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue();
    }

    private static final SingleLiveEvent _CREATION() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Unit> ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue();
        int i4 = ArtificialStackFrames + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = (DigitalAccountAdvertisementViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate();
            FlutterError(new Object[]{digitalAccountAdvertisementViewModel}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1324623433, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1324623429, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
            int i3 = 90 / 0;
            return null;
        }
        super.onCreate();
        FlutterError(new Object[]{digitalAccountAdvertisementViewModel}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1324623433, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1324623429, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
        return null;
    }

    public final void IsEnabledMessage(DigitalAccountAdvertisementIntent p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof DigitalAccountAdvertisementIntent.ActionButtonClicked) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 143116077, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -143116066, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
            return;
        }
        if (p0 instanceof DigitalAccountAdvertisementIntent.CloseButtonClicked) {
            int i4 = ArtificialStackFrames + 99;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 == 0) {
                ICustomTabsServiceStubProxy();
                return;
            }
            ICustomTabsServiceStubProxy();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 instanceof DigitalAccountAdvertisementIntent.PageSelected) {
            IsEnabledMessageCompanion(((DigitalAccountAdvertisementIntent.PageSelected) p0).getPosition());
        } else {
            if (!(p0 instanceof DigitalAccountAdvertisementIntent.AnyDoubtsButtonClicked)) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = ArtificialStackFrames + 29;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            ICustomTabsCallbackStubProxy();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        PageVO pageVO = (PageVO) ((MutableLiveData) FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1577028337, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1577028339, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).getValue();
        if (pageVO != null) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(pageVO.getAnalyticsTag());
        }
        ToggleMessage().setValue(Unit.INSTANCE);
        int i4 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        ArtificialStackFrames = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ToggleMessage(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
            digitalAccountAdvertisementViewModel.WakelockPlusApi().getValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
        FinanceButtonState value = digitalAccountAdvertisementViewModel.WakelockPlusApi().getValue();
        if (value != null) {
            digitalAccountAdvertisementViewModel.WakelockPlusApi().setValue(new FinanceButtonState.Loading(value.FlutterError()));
        }
        Unit unit = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
        if (bool.booleanValue()) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
            digitalAccountAdvertisementViewModel.ICustomTabsCallback();
        } else {
            digitalAccountAdvertisementViewModel.ICustomTabsServiceDefault();
        }
        return Unit.INSTANCE;
    }

    private static final Unit WakelockPlusApi(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            digitalAccountAdvertisementViewModel.ColorUtilsCompanion.FlutterError(th);
            FlutterError(new Object[]{digitalAccountAdvertisementViewModel}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 737050775, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -737050769, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        digitalAccountAdvertisementViewModel.ColorUtilsCompanion.FlutterError(th);
        FlutterError(new Object[]{digitalAccountAdvertisementViewModel}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 737050775, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -737050769, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        final DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = (DigitalAccountAdvertisementViewModel) objArr[0];
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(digitalAccountAdvertisementViewModel.IsEnabledMessage.IsEnabledMessage(), digitalAccountAdvertisementViewModel.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda18
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 33;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) DigitalAccountAdvertisementViewModel.FlutterError(new Object[]{this.ColorUtils}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -561672633, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 561672638, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
                int i5 = IsEnabledMessageCompanion + 11;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleDoOnSubscribe = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda19
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 119;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    DigitalAccountAdvertisementViewModel.IsEnabledMessageCompanion(function1, obj);
                    throw null;
                }
                DigitalAccountAdvertisementViewModel.IsEnabledMessageCompanion(function1, obj);
                int i4 = FlutterError + 9;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnSubscribe, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda20
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 43;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) DigitalAccountAdvertisementViewModel.FlutterError(new Object[]{this.IsEnabledMessage, (Throwable) obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1254651421, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1254651409, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
                }
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda21
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 53;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                Unit unit = (Unit) DigitalAccountAdvertisementViewModel.FlutterError(new Object[]{this.ColorUtilsCompanion, (Boolean) obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1072095703, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1072095713, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
                int i4 = FlutterError + 83;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        }), digitalAccountAdvertisementViewModel.getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        ArtificialStackFrames = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
        digitalAccountAdvertisementViewModel.ToggleMessageCompanion().setValue(ScreenState.FlutterError);
        Unit unit = Unit.INSTANCE;
        int i4 = ArtificialStackFrames + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Unit unit;
        DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = (DigitalAccountAdvertisementViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            digitalAccountAdvertisementViewModel.ColorUtilsCompanion.FlutterError(th);
            FlutterError(new Object[]{digitalAccountAdvertisementViewModel}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 737050775, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -737050769, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
            unit = Unit.INSTANCE;
            int i3 = 96 / 0;
        } else {
            Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            digitalAccountAdvertisementViewModel.ColorUtilsCompanion.FlutterError(th);
            FlutterError(new Object[]{digitalAccountAdvertisementViewModel}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 737050775, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -737050769, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
            unit = Unit.INSTANCE;
        }
        int i4 = ArtificialStackFrames + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = (DigitalAccountAdvertisementViewModel) objArr[0];
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(digitalAccountAdvertisementViewModel.IsEnabledMessage.FlutterError(), digitalAccountAdvertisementViewModel.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 119;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = DigitalAccountAdvertisementViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessageCompanion + 23;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Single singleDoOnSubscribe = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda11
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 97;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountAdvertisementViewModel.ColorUtils(function1, obj);
                    int i4 = 85 / 0;
                } else {
                    DigitalAccountAdvertisementViewModel.ColorUtils(function1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 123;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnSubscribe, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 25;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) DigitalAccountAdvertisementViewModel.FlutterError(new Object[]{this.IsEnabledMessage, (Throwable) obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -182155518, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 182155525, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
                }
                throw null;
            }
        }, new DigitalAccountAdvertisementViewModel$getDigitalAccountOfferBannerType$2(digitalAccountAdvertisementViewModel)), digitalAccountAdvertisementViewModel.getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private final void IsEnabledMessageCompanion(DigitalAccountBanner p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            if (p0 instanceof DigitalAccountBanner.Feedback) {
                WakelockPlusApiCompanionExternalSyntheticLambda1().setValue(new ToFeedbackNavDirection(this.ColorUtils.IsEnabledMessage((DigitalAccountBanner.Feedback) p0)));
                int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
                ArtificialStackFrames = i3 % 128;
                if (i3 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
            if (!(p0 instanceof DigitalAccountBanner.Offer)) {
                throw new NoWhenBranchMatchedException();
            }
            List<PageVO> listIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
            ((SingleLiveEvent) FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1338783657, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1338783649, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).setValue(listIsEnabledMessageCompanion);
            ((MutableLiveData) FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1577028337, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1577028339, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).setValue(listIsEnabledMessageCompanion.get(0));
            WakelockPlusApi().setValue(new FinanceButtonState.Enabled(this.ColorUtils.ColorUtils(!(p0 instanceof DigitalAccountBanner.Offer.Activation))));
            ToggleMessageCompanion().setValue(ScreenState.ColorUtilsCompanion);
            return;
        }
        boolean z = p0 instanceof DigitalAccountBanner.Feedback;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
        if (!z) {
            digitalAccountAdvertisementViewModel.CoroutineDebuggingKt();
        } else {
            int i4 = ArtificialStackFrames + 11;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            digitalAccountAdvertisementViewModel.IEngagementSignalsCallback();
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
            ArtificialStackFrames = i6 % 128;
            int i7 = i6 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final Unit WakelockPlusApiCompanion(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            digitalAccountAdvertisementViewModel.ColorUtilsCompanion.FlutterError(th);
            digitalAccountAdvertisementViewModel.IEngagementSignalsCallbackDefault();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        digitalAccountAdvertisementViewModel.ColorUtilsCompanion.FlutterError(th);
        digitalAccountAdvertisementViewModel.IEngagementSignalsCallbackDefault();
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void ICustomTabsServiceDefault() {
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(this.IsEnabledMessage.ColorUtils(), this.FlutterError), (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda16
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 49;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = this.IsEnabledMessage;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return DigitalAccountAdvertisementViewModel.IsEnabledMessageCompanion(digitalAccountAdvertisementViewModel, th);
                }
                Unit unitIsEnabledMessageCompanion = DigitalAccountAdvertisementViewModel.IsEnabledMessageCompanion(digitalAccountAdvertisementViewModel, th);
                int i5 = 21 / 0;
                return unitIsEnabledMessageCompanion;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 125;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = this.IsEnabledMessageCompanion;
                Boolean bool = (Boolean) obj;
                if (i4 != 0) {
                    return DigitalAccountAdvertisementViewModel.ColorUtils(digitalAccountAdvertisementViewModel, bool.booleanValue());
                }
                Unit unitColorUtils = DigitalAccountAdvertisementViewModel.ColorUtils(digitalAccountAdvertisementViewModel, bool.booleanValue());
                int i5 = 88 / 0;
                return unitColorUtils;
            }
        }), getCompositeDisposable());
        int i2 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        PageVO pageVO = (PageVO) ((MutableLiveData) FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1577028337, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1577028339, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).getValue();
        if (pageVO != null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(pageVO.getAnalyticsTag());
            int i6 = ArtificialStackFrames + 57;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 3 % 2;
            }
        }
        WakelockPlusApiCompanionExternalSyntheticLambda1().setValue(ToDigitalAccountActivationNavDirection.INSTANCE);
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit Messages_gKt(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
            digitalAccountAdvertisementViewModel.IsEnabledMessageCompanion.ColorUtils();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
        digitalAccountAdvertisementViewModel.IsEnabledMessageCompanion.ColorUtils();
        int i3 = 76 / 0;
        return Unit.INSTANCE;
    }

    private static final void WakelockPlusApi(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
        digitalAccountAdvertisementViewModel.WakelockPlusApi().setValue(new FinanceButtonState.Enabled(R.string.IsEnabledMessageCompanion));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ToggleMessage(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        digitalAccountAdvertisementViewModel.ColorUtilsCompanion.FlutterError(th);
        digitalAccountAdvertisementViewModel.IsEnabledMessageCompanion.FlutterError();
        digitalAccountAdvertisementViewModel.IEngagementSignalsCallbackDefault();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void IEngagementSignalsCallback() {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.Messages_gKt.IsEnabledMessageCompanion(), this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 93;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = this.ColorUtilsCompanion;
                if (i4 == 0) {
                    return DigitalAccountAdvertisementViewModel.FlutterError(digitalAccountAdvertisementViewModel);
                }
                DigitalAccountAdvertisementViewModel.FlutterError(digitalAccountAdvertisementViewModel);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleDoAfterTerminate = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 71;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountAdvertisementViewModel.IsEnabledMessage(function1, obj);
                int i5 = FlutterError + 43;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountAdvertisementViewModel.IsEnabledMessage(this.FlutterError);
                if (i4 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoAfterTerminate, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoAfterTerminate, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda14
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = DigitalAccountAdvertisementViewModel.ColorUtils(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = FlutterError + 103;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 69 / 0;
                }
                return unitColorUtils;
            }
        }, new DigitalAccountAdvertisementViewModel$registerAntiFraudBiometrics$3(this)), getCompositeDisposable());
        int i2 = ArtificialStackFrames + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion(MFAEnrollmentResult p0) {
        int i = 2 % 2;
        MFAResultStatus status = p0.getStatus();
        if (status instanceof MFAResultStatus.SUCCESS) {
            int i2 = ArtificialStackFrames + 17;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            this.IsEnabledMessageCompanion.IsEnabledMessage();
            CoroutineDebuggingKt();
            return;
        }
        if (!(status instanceof MFAResultStatus.FAILED)) {
            throw new NoWhenBranchMatchedException();
        }
        int i4 = WhenMappings.$EnumSwitchMapping$0[((MFAResultStatus.FAILED) status).getFailStatus().ordinal()];
        if (i4 == 1) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            CoroutineDebuggingKt();
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
            ArtificialStackFrames = i5 % 128;
            if (i5 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (i4 == 2) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            IEngagementSignalsCallbackDefault();
            return;
        }
        int i6 = ArtificialStackFrames + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
        this.IsEnabledMessageCompanion.FlutterError();
        IEngagementSignalsCallbackDefault();
    }

    private final void IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1().setValue(new ToDigitalAccountActivationFeedback(new DigitalAccountActivationFeedbackVO(R.drawable.ColorUtils, R.string.WakelockPlusApiCompanion, R.string.Messages_gKt, true, false)));
        int i2 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        int i = 2 % 2;
        ((DigitalAccountAdvertisementViewModel) objArr[0]).WakelockPlusApiCompanionExternalSyntheticLambda1().setValue(new ToFeedbackNavDirection(new FeedbackVO.Res(R.string.WakelockPlusApi, R.string.ColorUtilsCompanion, R.string.FlutterError, R.drawable.ColorUtils, null, null, null, null, PsExtractor.VIDEO_STREAM_MASK, null)));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        ArtificialStackFrames = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        FeedbackVO feedbackVO = (FeedbackVO) function1.invoke(obj);
        int i3 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return feedbackVO;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, FeedbackVO feedbackVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
        SingleLiveEvent<NavDirection> singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1 = digitalAccountAdvertisementViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1();
        Intrinsics.checkNotNull(feedbackVO);
        singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1.setValue(new ToFeedbackNavDirection(feedbackVO));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = (DigitalAccountAdvertisementViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        digitalAccountAdvertisementViewModel.ColorUtilsCompanion.FlutterError(th);
        digitalAccountAdvertisementViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1().setValue(new ToFeedbackNavDirection(digitalAccountAdvertisementViewModel.ColorUtils.IsEnabledMessage()));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 22 / 0;
        }
        return unit;
    }

    private final void ICustomTabsCallback() {
        int i = 2 % 2;
        Single<DigitalAccountWaitListFeedback> singleIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion();
        final DigitalAccountAdvertisementViewModel$insertInWaitList$1 digitalAccountAdvertisementViewModel$insertInWaitList$1 = new DigitalAccountAdvertisementViewModel$insertInWaitList$1(this.ColorUtils);
        Single<R> map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda22
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FeedbackVO feedbackVOFlutterError = DigitalAccountAdvertisementViewModel.FlutterError(digitalAccountAdvertisementViewModel$insertInWaitList$1, obj);
                if (i4 != 0) {
                    int i5 = 81 / 0;
                }
                return feedbackVOFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(map, this.FlutterError), (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = DigitalAccountAdvertisementViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessage + 83;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 7;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) DigitalAccountAdvertisementViewModel.FlutterError(new Object[]{this.FlutterError, (FeedbackVO) obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 450497613, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -450497600, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
                }
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 52 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(int p0) {
        PageVO pageVOIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        List list = (List) ((SingleLiveEvent) FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1338783657, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1338783649, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).getValue();
        if (list != null) {
            if (p0 < list.size()) {
                int i3 = ArtificialStackFrames + 81;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
                int i4 = i3 % 2;
                pageVOIsEnabledMessage = (PageVO) list.get(p0);
                int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
                ArtificialStackFrames = i5 % 128;
                int i6 = i5 % 2;
            } else {
                pageVOIsEnabledMessage = this.ColorUtils.IsEnabledMessage(p0);
            }
            ((MutableLiveData) FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1577028337, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1577028339, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).setValue(pageVOIsEnabledMessage);
            this.IsEnabledMessageCompanion.ColorUtils(pageVOIsEnabledMessage.getAnalyticsTag());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Unit ICustomTabsCallbackStubProxy() {
        Unit unit;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        PageVO pageVO = (PageVO) ((MutableLiveData) FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1577028337, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1577028339, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).getValue();
        if (pageVO != null) {
            this.IsEnabledMessageCompanion.FlutterError(pageVO.getAnalyticsTag());
            WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(this.ColorUtils.FlutterError().FlutterError());
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = (DigitalAccountAdvertisementViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(digitalAccountAdvertisementViewModel, th);
        int i4 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApi;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = (DigitalAccountAdvertisementViewModel) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(digitalAccountAdvertisementViewModel, bool);
            throw null;
        }
        Unit unitFlutterError = FlutterError(digitalAccountAdvertisementViewModel, bool);
        int i3 = ArtificialStackFrames + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = (DigitalAccountAdvertisementViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(new Object[]{digitalAccountAdvertisementViewModel, th}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 747742119, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -747742119, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
        int i4 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = (DigitalAccountAdvertisementViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            ToggleMessage(digitalAccountAdvertisementViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitToggleMessage = ToggleMessage(digitalAccountAdvertisementViewModel);
        int i3 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return unitToggleMessage;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 324900872, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -324900863, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    public final MutableLiveData<PageVO> WakelockPlusApiCompanioncodec2() {
        return (MutableLiveData) FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1577028337, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1577028339, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    public final SingleLiveEvent<List<PageVO>> ArtificialStackFrames() {
        return (SingleLiveEvent) FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1338783657, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1338783649, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    private final void IEngagementSignalsCallback_Parcel() {
        FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 737050775, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -737050769, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    private final void ICustomTabsCallback_Parcel() {
        FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 143116077, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -143116066, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    private static final Unit Messages_gKt(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, Throwable th) {
        return (Unit) FlutterError(new Object[]{digitalAccountAdvertisementViewModel, th}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1530145425, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1530145428, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    private static final FeedbackVO ToggleMessage(Function1 function1, Object obj) {
        return (FeedbackVO) FlutterError(new Object[]{function1, obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -705997865, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 705997866, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    private static final Unit ToggleMessageCompanion(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, Throwable th) {
        return (Unit) FlutterError(new Object[]{digitalAccountAdvertisementViewModel, th}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 747742119, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -747742119, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    private final void ICustomTabsCallbackDefault() {
        FlutterError(new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1324623433, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1324623429, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    static {
        int i = CoroutineDebuggingKt + 15;
        _CREATION = i % 128;
        if (i % 2 == 0) {
            int i2 = 94 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, FeedbackVO feedbackVO) {
        return (Unit) FlutterError(new Object[]{digitalAccountAdvertisementViewModel, feedbackVO}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 450497613, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -450497600, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            ICustomTabsCallbackStub();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent singleLiveEventICustomTabsCallbackStub = ICustomTabsCallbackStub();
        int i3 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEventICustomTabsCallbackStub;
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel) {
        return (Unit) FlutterError(new Object[]{digitalAccountAdvertisementViewModel}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -561672633, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 561672638, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    public static /* synthetic */ MutableLiveData Messages_gKt() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataICustomTabsServiceStub = ICustomTabsServiceStub();
        int i4 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataICustomTabsServiceStub;
    }

    public static /* synthetic */ Unit FlutterError(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return Messages_gKt(digitalAccountAdvertisementViewModel);
        }
        Messages_gKt(digitalAccountAdvertisementViewModel);
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ToggleMessageCompanion(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(digitalAccountAdvertisementViewModel, th);
        int i4 = ArtificialStackFrames + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return _BOUNDARY();
        }
        _BOUNDARY();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalAccountAdvertisementViewModel, z);
        int i4 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessage(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(digitalAccountAdvertisementViewModel);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            ICustomTabsService();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent singleLiveEventICustomTabsService = ICustomTabsService();
        int i3 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEventICustomTabsService;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(digitalAccountAdvertisementViewModel);
        }
        IsEnabledMessageCompanion(digitalAccountAdvertisementViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, Throwable th) {
        return (Unit) FlutterError(new Object[]{digitalAccountAdvertisementViewModel, th}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -182155518, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 182155525, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        SingleLiveEvent singleLiveEvent_CREATION;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            singleLiveEvent_CREATION = _CREATION();
            int i3 = 16 / 0;
        } else {
            singleLiveEvent_CREATION = _CREATION();
        }
        int i4 = ArtificialStackFrames + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent_CREATION;
    }

    public static /* synthetic */ Unit IsEnabledMessage(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(new Object[]{digitalAccountAdvertisementViewModel, th}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1530145425, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1530145428, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return unit;
    }

    public static /* synthetic */ FeedbackVO FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FeedbackVO feedbackVO = (FeedbackVO) FlutterError(new Object[]{function1, obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -705997865, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 705997866, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
        int i4 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
        return feedbackVO;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ArtificialStackFrames + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, Boolean bool) {
        return (Unit) FlutterError(new Object[]{digitalAccountAdvertisementViewModel, bool}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1072095703, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1072095713, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit FlutterError(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, Throwable th) {
        return (Unit) FlutterError(new Object[]{digitalAccountAdvertisementViewModel, th}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1254651421, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1254651409, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(digitalAccountAdvertisementViewModel, th);
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
        return unitToggleMessage;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[MFAFailStatus.values().length];
            try {
                iArr[MFAFailStatus.ToggleMessage.ordinal()] = 1;
                int i = ColorUtils + 77;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MFAFailStatus.WakelockPlusApiCompanion.ordinal()] = 2;
                int i3 = IsEnabledMessageCompanion + 27;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2 != 0 ? 5 : 2;
                int i5 = i4 % i4;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        SingleLiveEvent singleLiveEventICustomTabsService_Parcel;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            singleLiveEventICustomTabsService_Parcel = ICustomTabsService_Parcel();
            int i3 = 38 / 0;
        } else {
            singleLiveEventICustomTabsService_Parcel = ICustomTabsService_Parcel();
        }
        int i4 = ArtificialStackFrames + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 48 / 0;
        }
        return singleLiveEventICustomTabsService_Parcel;
    }

    public static /* synthetic */ MutableLiveData ColorUtilsCompanion() {
        MutableLiveData mutableLiveDataWakelockPlusApiCodec;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            mutableLiveDataWakelockPlusApiCodec = WakelockPlusApiCodec();
            int i3 = 39 / 0;
        } else {
            mutableLiveDataWakelockPlusApiCodec = WakelockPlusApiCodec();
        }
        int i4 = ArtificialStackFrames + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataWakelockPlusApiCodec;
    }
}
