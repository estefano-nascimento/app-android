package br.com.xpinc.finance.transference.ted.presentation;

import androidx.view.MutableLiveData;
import br.com.xp.xpviewcomponents.databinding.ItemRadioBinding;
import br.com.xpinc.antifraud.AntifraudResult;
import br.com.xpinc.antifraud.AntifraudStatusResult;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.domain.interactor.ITransferenceUsingAgencyAndAccountInteractor;
import br.com.xpinc.finance.transference.ted.presentation.ITransferenceUsingAgencyAndAccountUIModel;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Action;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 >2\u00020\u0001:\u0001>BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u0016J\u000f\u0010\u001f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020 H\u0002¢\u0006\u0004\b\u0019\u0010!R\u0014\u0010$\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0019\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u0014\u0010-\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00101R\u0014\u00102\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R!\u00107\u001a\b\u0012\u0004\u0012\u00020\u0018048GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u00105\u001a\u0004\b'\u00106R!\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e048GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b7\u00105\u001a\u0004\b2\u00106R!\u0010'\u001a\b\u0012\u0004\u0012\u000208048GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u00105\u001a\u0004\b-\u00106R!\u0010%\u001a\b\u0012\u0004\u0012\u000209048GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b$\u00105\u001a\u0004\b0\u00106R!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020:048GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b,\u00105\u001a\u0004\b7\u00106R!\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001b0;8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b0\u00105\u001a\u0004\b*\u0010<"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/finance/transference/ted/domain/interactor/ITransferenceUsingAgencyAndAccountInteractor;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lbr/com/xpinc/finance/transference/ted/presentation/ITransferenceUsingAgencyAndAccountUIModel;", "p3", "", "p4", "Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;", "p5", "", "p6", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "p7", "<init>", "(Lbr/com/xpinc/finance/transference/ted/domain/interactor/ITransferenceUsingAgencyAndAccountInteractor;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/transference/ted/presentation/ITransferenceUsingAgencyAndAccountUIModel;ZLbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;Ljava/lang/String;Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;)V", "", "onCreate", "()V", "onCleared", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)V", "", "IsEnabledMessageCompanion", "(Z)I", "WakelockPlusApiCodec", "_CREATION", "", "(Ljava/lang/Throwable;)V", "Messages_gKt", "Lbr/com/xpinc/finance/transference/ted/domain/interactor/ITransferenceUsingAgencyAndAccountInteractor;", "ColorUtilsCompanion", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "IsEnabledMessage", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/finance/transference/ted/presentation/ITransferenceUsingAgencyAndAccountUIModel;", "FlutterError", "WakelockPlusApiCompanion", "Z", "Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;", "ToggleMessageCompanion", "Ljava/lang/String;", "WakelockPlusApi", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Lazy;", "()Landroidx/lifecycle/MutableLiveData;", "ToggleMessage", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Values;", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ArtificialStackFrames", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceUsingAgencyAndAccountViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback = 1;
    private static int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCodec;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FinanceAntifraudCommand ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final ITransferenceUsingAgencyAndAccountInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy ArtificialStackFrames;
    private final IDigitalAccountFeatureToggle WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final ITransferenceUsingAgencyAndAccountUIModel FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final IReporter IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final SchedulerFacade IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = i7 | i8;
        int i10 = ~(i9 | i4);
        int i11 = (~i4) | i7;
        int i12 = i10 | (~(i11 | i6));
        int i13 = (~(i4 | i7)) | (~i9);
        int i14 = (~i11) | (~(i8 | i));
        int i15 = i + i6 + i3 + (783392123 * i5) + ((-786872706) * i2);
        int i16 = i15 * i15;
        int i17 = ((-1525980173) * i) + 1729888256 + (218870266 * i6) + (i12 * 1744850439) + ((-805266418) * i13) + (1744850439 * i14) + (1963720704 * i3) + ((-1731985408) * i5) + ((-471334912) * i2) + ((-600899584) * i16);
        int i18 = (i * 375823119) + 1642083618 + (i6 * 375823682) + (i12 * 563) + (i13 * 1126) + (i14 * 563) + (i3 * 375824245) + (i5 * (-117547465)) + (i2 * 763984278) + (i16 * (-763691008));
        switch (i17 + (i18 * i18 * 1830354944)) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i19 = 2 % 2;
                int i20 = ArtificialStackFrames + 113;
                ICustomTabsCallback = i20 % 128;
                int i21 = i20 % 2;
                Intrinsics.checkNotNullParameter(function1, "");
                function1.invoke(obj);
                int i22 = ArtificialStackFrames + 97;
                ICustomTabsCallback = i22 % 128;
                int i23 = i22 % 2;
                return null;
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return ToggleMessage(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 1;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        transferenceUsingAgencyAndAccountViewModel.ColorUtils(th);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ICustomTabsCallback + 107;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Inject
    public TransferenceUsingAgencyAndAccountViewModel(ITransferenceUsingAgencyAndAccountInteractor iTransferenceUsingAgencyAndAccountInteractor, SchedulerFacade schedulerFacade, IReporter iReporter, ITransferenceUsingAgencyAndAccountUIModel iTransferenceUsingAgencyAndAccountUIModel, boolean z, FinanceAntifraudCommand financeAntifraudCommand, String str, IDigitalAccountFeatureToggle iDigitalAccountFeatureToggle) {
        Intrinsics.checkNotNullParameter(iTransferenceUsingAgencyAndAccountInteractor, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iTransferenceUsingAgencyAndAccountUIModel, "");
        Intrinsics.checkNotNullParameter(financeAntifraudCommand, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountFeatureToggle, "");
        this.ColorUtilsCompanion = iTransferenceUsingAgencyAndAccountInteractor;
        this.IsEnabledMessageCompanion = schedulerFacade;
        this.IsEnabledMessage = iReporter;
        this.FlutterError = iTransferenceUsingAgencyAndAccountUIModel;
        this.ColorUtils = z;
        this.ToggleMessageCompanion = financeAntifraudCommand;
        this.WakelockPlusApiCompanion = str;
        this.WakelockPlusApi = iDigitalAccountFeatureToggle;
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 117;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataIsEnabledMessage = TransferenceUsingAgencyAndAccountViewModel.IsEnabledMessage();
                int i4 = IsEnabledMessage + 93;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return mutableLiveDataIsEnabledMessage;
                }
                throw null;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda10
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 101;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    TransferenceUsingAgencyAndAccountViewModel.FlutterError();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                MutableLiveData mutableLiveDataFlutterError = TransferenceUsingAgencyAndAccountViewModel.FlutterError();
                int i3 = IsEnabledMessage + 21;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return mutableLiveDataFlutterError;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 41;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataIsEnabledMessageCompanion = TransferenceUsingAgencyAndAccountViewModel.IsEnabledMessageCompanion();
                int i4 = ColorUtilsCompanion + 51;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 84 / 0;
                }
                return mutableLiveDataIsEnabledMessageCompanion;
            }
        });
        this.WakelockPlusApiCompanioncodec2 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 99;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataColorUtilsCompanion = TransferenceUsingAgencyAndAccountViewModel.ColorUtilsCompanion();
                int i4 = FlutterError + 21;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return mutableLiveDataColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApiCodec = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 107;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataColorUtils = TransferenceUsingAgencyAndAccountViewModel.ColorUtils();
                int i4 = ColorUtils + 75;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveDataColorUtils;
            }
        });
        this.ArtificialStackFrames = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 111;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventMessages_gKt = TransferenceUsingAgencyAndAccountViewModel.Messages_gKt();
                int i4 = FlutterError + 17;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventMessages_gKt;
            }
        });
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final MutableLiveData _BOUNDARY() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ArtificialStackFrames + 117;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<ReceiptVO> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 105;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return (MutableLiveData) this.ToggleMessage.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final MutableLiveData ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ArtificialStackFrames + 33;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<String> WakelockPlusApi() {
        MutableLiveData<String> mutableLiveData;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 17;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            mutableLiveData = (MutableLiveData) this.Messages_gKt.getValue();
            int i3 = 48 / 0;
        } else {
            mutableLiveData = (MutableLiveData) this.Messages_gKt.getValue();
        }
        int i4 = ICustomTabsCallback + 63;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private static final MutableLiveData ArtificialStackFrames() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ICustomTabsCallback + 83;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<FeedbackVO> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 109;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<FeedbackVO> mutableLiveData = (MutableLiveData) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue();
        int i4 = ICustomTabsCallback + 17;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ICustomTabsCallback + 105;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<FeedbackVO.Values> ToggleMessageCompanion() {
        MutableLiveData<FeedbackVO.Values> mutableLiveData;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 19;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            mutableLiveData = (MutableLiveData) this.WakelockPlusApiCompanioncodec2.getValue();
            int i3 = 85 / 0;
        } else {
            mutableLiveData = (MutableLiveData) this.WakelockPlusApiCompanioncodec2.getValue();
        }
        int i4 = ICustomTabsCallback + 53;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel = (TransferenceUsingAgencyAndAccountViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 91;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveData = (MutableLiveData) transferenceUsingAgencyAndAccountViewModel.WakelockPlusApiCodec.getValue();
        int i4 = ArtificialStackFrames + 95;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return mutableLiveData;
    }

    private static final MutableLiveData ICustomTabsCallback() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ArtificialStackFrames + 105;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel = (TransferenceUsingAgencyAndAccountViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 65;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) transferenceUsingAgencyAndAccountViewModel.ArtificialStackFrames.getValue();
        }
        throw null;
    }

    private static final SingleLiveEvent CoroutineDebuggingKt() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ArtificialStackFrames + 73;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel = (TransferenceUsingAgencyAndAccountViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 9;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        ((SingleLiveEvent) IsEnabledMessageCompanion(1163937741, new Object[]{transferenceUsingAgencyAndAccountViewModel}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), -1163937737)).setValue(Integer.valueOf(transferenceUsingAgencyAndAccountViewModel.FlutterError.ColorUtilsCompanion()));
        transferenceUsingAgencyAndAccountViewModel._CREATION();
        int i4 = ICustomTabsCallback + 119;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel = (TransferenceUsingAgencyAndAccountViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 49;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        super.onCleared();
        transferenceUsingAgencyAndAccountViewModel.ToggleMessageCompanion.ColorUtilsCompanion();
        int i4 = ICustomTabsCallback + 59;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final void IsEnabledMessageCompanion(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountViewModel, "");
        ((MutableLiveData) IsEnabledMessageCompanion(1178871053, new Object[]{transferenceUsingAgencyAndAccountViewModel}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), -1178871051)).setValue(new FinanceButtonState.Enabled(R.string.ColorUtils));
        int i2 = ICustomTabsCallback + 15;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel = (TransferenceUsingAgencyAndAccountViewModel) objArr[0];
        ReceiptVO receiptVO = (ReceiptVO) objArr[1];
        AntifraudResult antifraudResult = (AntifraudResult) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountViewModel, "");
        Intrinsics.checkNotNullParameter(receiptVO, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[antifraudResult.getStatus().ordinal()];
        if (i2 != 1) {
            int i3 = ICustomTabsCallback;
            int i4 = i3 + 115;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 == 0 ? i2 == 2 : i2 == 4) {
                transferenceUsingAgencyAndAccountViewModel.ToggleMessageCompanion().setValue(transferenceUsingAgencyAndAccountViewModel.FlutterError.FlutterError());
            } else {
                int i5 = i3 + 47;
                ArtificialStackFrames = i5 % 128;
                int i6 = i5 % 2;
                transferenceUsingAgencyAndAccountViewModel.WakelockPlusApiCompanion().setValue(transferenceUsingAgencyAndAccountViewModel.WakelockPlusApi.ColorUtilsCompanion() ? transferenceUsingAgencyAndAccountViewModel.FlutterError.IsEnabledMessage(antifraudResult.getCustomerMessage(), antifraudResult.getProductAction()) : ITransferenceUsingAgencyAndAccountUIModel.DefaultImpls.FlutterError(transferenceUsingAgencyAndAccountViewModel.FlutterError));
                IReporter iReporter = transferenceUsingAgencyAndAccountViewModel.IsEnabledMessage;
                AntifraudStatusResult status = antifraudResult.getStatus();
                StringBuilder sb = new StringBuilder("Antifraud error");
                sb.append(status);
                iReporter.FlutterError(new Exception(sb.toString()));
            }
        } else {
            transferenceUsingAgencyAndAccountViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1().setValue(receiptVO);
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtilsCompanion(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 81;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        transferenceUsingAgencyAndAccountViewModel.IsEnabledMessage.FlutterError(th);
        transferenceUsingAgencyAndAccountViewModel.WakelockPlusApiCompanion().setValue(ITransferenceUsingAgencyAndAccountUIModel.DefaultImpls.FlutterError(transferenceUsingAgencyAndAccountViewModel.FlutterError));
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallback + 87;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void ColorUtils(final ReceiptVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single singleDoAfterTerminate = RXExtKt.FlutterError(this.ToggleMessageCompanion.IsEnabledMessageCompanion(IsEnabledMessageCompanion(this.ColorUtils), this.WakelockPlusApiCompanion), this.IsEnabledMessageCompanion).doAfterTerminate(new Action() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TransferenceUsingAgencyAndAccountViewModel.ColorUtilsCompanion(this.ColorUtils);
                int i5 = IsEnabledMessage + 121;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoAfterTerminate, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoAfterTerminate, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 35;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = TransferenceUsingAgencyAndAccountViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 105;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel = this.FlutterError;
                if (i4 == 0) {
                    return TransferenceUsingAgencyAndAccountViewModel.IsEnabledMessage(transferenceUsingAgencyAndAccountViewModel, p0, (AntifraudResult) obj);
                }
                TransferenceUsingAgencyAndAccountViewModel.IsEnabledMessage(transferenceUsingAgencyAndAccountViewModel, p0, (AntifraudResult) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = ICustomTabsCallback + 41;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 101;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 63 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ArtificialStackFrames + 115;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanion(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountViewModel, "");
        ((MutableLiveData) IsEnabledMessageCompanion(1178871053, new Object[]{transferenceUsingAgencyAndAccountViewModel}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), -1178871051)).setValue(new FinanceButtonState.Loading(R.string.ColorUtils));
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsCallback + 69;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit Messages_gKt(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountViewModel, "");
        ((MutableLiveData) IsEnabledMessageCompanion(1178871053, new Object[]{transferenceUsingAgencyAndAccountViewModel}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), -1178871051)).setValue(new FinanceButtonState.Enabled(R.string.ColorUtils));
        Unit unit = Unit.INSTANCE;
        int i2 = ArtificialStackFrames + 103;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    public final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.ColorUtilsCompanion.ColorUtilsCompanion(), this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitFlutterError = TransferenceUsingAgencyAndAccountViewModel.FlutterError(this.ColorUtilsCompanion);
                    int i4 = 26 / 0;
                } else {
                    unitFlutterError = TransferenceUsingAgencyAndAccountViewModel.FlutterError(this.ColorUtilsCompanion);
                }
                int i5 = IsEnabledMessageCompanion + 99;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        Single singleDoOnSubscribe = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TransferenceUsingAgencyAndAccountViewModel.ColorUtils(function1, obj);
                int i5 = ColorUtils + 43;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 7;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = TransferenceUsingAgencyAndAccountViewModel.IsEnabledMessage(this.IsEnabledMessage);
                if (i4 != 0) {
                    int i5 = 58 / 0;
                }
                return unitIsEnabledMessage;
            }
        };
        Single singleDoOnError = singleDoOnSubscribe.doOnError(new Consumer() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 53;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                TransferenceUsingAgencyAndAccountViewModel.IsEnabledMessageCompanion(function12, obj);
                int i5 = ColorUtils + 91;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnError, new TransferenceUsingAgencyAndAccountViewModel$requestTransferenceUsingAgencyAndAccount$3(this), new TransferenceUsingAgencyAndAccountViewModel$requestTransferenceUsingAgencyAndAccount$4(this)), getCompositeDisposable());
        int i2 = ICustomTabsCallback + 51;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel = (TransferenceUsingAgencyAndAccountViewModel) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountViewModel, "");
        ((MutableLiveData) IsEnabledMessageCompanion(1178871053, new Object[]{transferenceUsingAgencyAndAccountViewModel}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), -1178871051)).setValue(new FinanceButtonState.Enabled(R.string.ColorUtils));
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsCallback + 15;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void _CREATION() {
        int i = 2 % 2;
        Object[] objArr = {this.ColorUtilsCompanion.IsEnabledMessage(), this.IsEnabledMessageCompanion};
        DisposableKt.addTo(SubscribersKt.subscribeBy((Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion()), new TransferenceUsingAgencyAndAccountViewModel$populateBuilder$1(this.IsEnabledMessage), (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = TransferenceUsingAgencyAndAccountViewModel.ColorUtils(this.IsEnabledMessage);
                if (i4 != 0) {
                    int i5 = 67 / 0;
                }
                return unitColorUtils;
            }
        }), getCompositeDisposable());
        int i2 = ICustomTabsCallback + 119;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtils(Throwable p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 69;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.FlutterError(p0);
            WakelockPlusApi().setValue(this.FlutterError.IsEnabledMessage(p0));
        } else {
            this.IsEnabledMessage.FlutterError(p0);
            WakelockPlusApi().setValue(this.FlutterError.IsEnabledMessage(p0));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        IsEnabledMessageCompanion(-781428930, new Object[]{this}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 781428937);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        IsEnabledMessageCompanion(-1129040055, new Object[]{this}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 1129040061);
    }

    private static int IsEnabledMessageCompanion(boolean p0) {
        int i;
        int i2 = 2 % 2;
        if (p0) {
            int i3 = ICustomTabsCallback + 111;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            i = 33;
        } else {
            i = 32;
        }
        int i5 = ArtificialStackFrames + 75;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return i;
    }

    public final SingleLiveEvent<Integer> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return (SingleLiveEvent) IsEnabledMessageCompanion(1163937741, new Object[]{this}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), -1163937737);
    }

    public final MutableLiveData<FinanceButtonState> ToggleMessage() {
        return (MutableLiveData) IsEnabledMessageCompanion(1178871053, new Object[]{this}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), -1178871051);
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(-1142945379, new Object[]{function1, obj}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 1142945382);
    }

    private static final Unit ToggleMessage(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel) {
        return (Unit) IsEnabledMessageCompanion(-632526167, new Object[]{transferenceUsingAgencyAndAccountViewModel}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 632526168);
    }

    private static final Unit FlutterError(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel, ReceiptVO receiptVO, AntifraudResult antifraudResult) {
        return (Unit) IsEnabledMessageCompanion(-1196630731, new Object[]{transferenceUsingAgencyAndAccountViewModel, receiptVO, antifraudResult}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 1196630731);
    }

    private static final MutableLiveData WakelockPlusApiCompanioncodec2() {
        int iIsEnabledMessage = ItemRadioBinding.IsEnabledMessage();
        return (MutableLiveData) IsEnabledMessageCompanion(-636454945, new Object[0], ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), iIsEnabledMessage, ItemRadioBinding.IsEnabledMessage(), 636454950);
    }

    static {
        int i = CoroutineDebuggingKt + 89;
        ICustomTabsCallbackDefault = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 35;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(-1142945379, new Object[]{function1, obj}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 1142945382);
        int i4 = ArtificialStackFrames + 99;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 107;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(transferenceUsingAgencyAndAccountViewModel);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 35;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = ICustomTabsCallback + 47;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ SingleLiveEvent Messages_gKt() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 119;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventCoroutineDebuggingKt = CoroutineDebuggingKt();
        int i4 = ArtificialStackFrames + 33;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventCoroutineDebuggingKt;
    }

    public static /* synthetic */ MutableLiveData ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 55;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = ItemRadioBinding.IsEnabledMessage();
        MutableLiveData mutableLiveData = (MutableLiveData) IsEnabledMessageCompanion(-636454945, new Object[0], ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), iIsEnabledMessage, ItemRadioBinding.IsEnabledMessage(), 636454950);
        int i4 = ICustomTabsCallback + 11;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 17;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(transferenceUsingAgencyAndAccountViewModel);
        int i4 = ICustomTabsCallback + 105;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit IsEnabledMessage(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel, ReceiptVO receiptVO, AntifraudResult antifraudResult) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 67;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) IsEnabledMessageCompanion(-1196630731, new Object[]{transferenceUsingAgencyAndAccountViewModel, receiptVO, antifraudResult}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 1196630731);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 125;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataArtificialStackFrames = ArtificialStackFrames();
        int i4 = ArtificialStackFrames + 53;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataArtificialStackFrames;
    }

    public static /* synthetic */ Unit ColorUtils(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 75;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(-632526167, new Object[]{transferenceUsingAgencyAndAccountViewModel}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 632526168);
        int i4 = ICustomTabsCallback + 31;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit FlutterError(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 37;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(transferenceUsingAgencyAndAccountViewModel);
        int i4 = ICustomTabsCallback + 49;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ MutableLiveData FlutterError() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        int i4 = ICustomTabsCallback + 85;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 18 / 0;
        }
        return mutableLiveDataICustomTabsCallbackDefault;
    }

    public static /* synthetic */ Unit IsEnabledMessage(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 59;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(transferenceUsingAgencyAndAccountViewModel, th);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(transferenceUsingAgencyAndAccountViewModel, th);
        int i3 = ArtificialStackFrames + 85;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[AntifraudStatusResult.values().length];
            try {
                iArr[AntifraudStatusResult.IsEnabledMessage.ordinal()] = 1;
                int i = FlutterError + 51;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AntifraudStatusResult.FlutterError.ordinal()] = 2;
                int i4 = IsEnabledMessageCompanion + 25;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i6 = IsEnabledMessageCompanion + 49;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 19;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return _BOUNDARY();
        }
        _BOUNDARY();
        throw null;
    }

    public static /* synthetic */ MutableLiveData ColorUtils() {
        MutableLiveData mutableLiveDataICustomTabsCallback;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 89;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            mutableLiveDataICustomTabsCallback = ICustomTabsCallback();
            int i3 = 60 / 0;
        } else {
            mutableLiveDataICustomTabsCallback = ICustomTabsCallback();
        }
        int i4 = ArtificialStackFrames + 57;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataICustomTabsCallback;
    }
}
