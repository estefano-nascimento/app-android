package br.com.xpinc.antifraud.provider;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.antifraud.AntifraudConfig;
import br.com.xpinc.antifraud.AntifraudObservabilityManager;
import br.com.xpinc.antifraud.AntifraudObservabilityManagerImpl;
import br.com.xpinc.antifraud.BiometryEnvironment;
import br.com.xpinc.antifraud.OtpProvider;
import br.com.xpinc.antifraud.common.TimeUtils;
import br.com.xpinc.antifraud.common.flags.RemoteConfigFeatureManager;
import br.com.xpinc.antifraud.common.log.model.IAntifraudLoggerEvent;
import br.com.xpinc.antifraud.controller.AntifraudController;
import br.com.xpinc.antifraud.controller.AntifraudControllerImpl;
import br.com.xpinc.antifraud.controller.AntifraudUseCaseFactoryImpl;
import br.com.xpinc.antifraud.controller.OTPController;
import br.com.xpinc.antifraud.controller.OTPControllerImpl;
import br.com.xpinc.antifraud.data.AntifraudRepositoryImpl;
import br.com.xpinc.antifraud.data.service.AntifraudService;
import br.com.xpinc.antifraud.data.service.SSEService;
import br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase;
import br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase;
import br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase;
import br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase;
import br.com.xpinc.antifraud.domain.PreTransactionAnalysisUseCase;
import br.com.xpinc.antifraud.network.AntifraudNetwork;
import br.com.xpinc.antifraud.ui.OtpDialogPresenter;
import br.com.xpinc.antifraud.ui.OtpDialogPresenterImpl;
import br.com.xpinc.antifraud.util.AntifraudIPHelper;
import br.com.xpinc.antifraud.util.AntifraudIPHelperImpl;
import br.com.xpinc.antifraud.util.DeviceInfoHelper;
import br.com.xpinc.antifraud.util.DeviceInfoHelperImpl;
import br.com.xpinc.commons.geolocation.GeolocationUtil;
import br.com.xpinc.commons.geolocation.GeolocationUtilImpl;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsConfig;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsEnvironment;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.facialbiometrics.configuration.FingerPrintSessionProvider;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2;
import com.google.android.gms.internal.measurement.zzbd;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 I2\u00020\u0001:\u0001IB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u000e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u000e\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010%\u001a\u00020*H\u0002¢\u0006\u0004\b%\u0010+J\u000f\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u000f\u0010\"\u001a\u000202H\u0002¢\u0006\u0004\b\"\u00103J\u0017\u00100\u001a\u0002042\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u00105J\u000f\u0010\u0016\u001a\u000206H\u0002¢\u0006\u0004\b\u0016\u00107J\u0017\u0010-\u001a\u0002082\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u00109J\u0017\u0010;\u001a\u00020:2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010=R\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010>R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010?R\u0014\u0010(\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010@R\u001b\u0010\u0013\u001a\u00020A8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010B\u001a\u0004\b\u0013\u0010CR\u001b\u0010\u0016\u001a\u00020D8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b(\u0010B\u001a\u0004\b\u001c\u0010ER\u001b\u00100\u001a\u00020F8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010B\u001a\u0004\b(\u0010GR\u0018\u0010%\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010HR\u001b\u0010-\u001a\u00020\u00108CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b%\u0010B\u001a\u0004\b\u0019\u0010\u0011"}, d2 = {"Lbr/com/xpinc/antifraud/provider/AntifraudProvider;", "", "Lbr/com/xpinc/antifraud/AntifraudConfig;", "p0", "Lio/reactivex/disposables/CompositeDisposable;", "p1", "Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;", "p2", "", "p3", "<init>", "(Lbr/com/xpinc/antifraud/AntifraudConfig;Lio/reactivex/disposables/CompositeDisposable;Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;Ljava/lang/String;)V", "Landroid/content/Context;", "Lbr/com/xpinc/antifraud/data/AntifraudRepositoryImpl;", "FlutterError", "(Landroid/content/Context;)Lbr/com/xpinc/antifraud/data/AntifraudRepositoryImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;", "Lbr/com/xpinc/antifraud/controller/AntifraudController;", "IsEnabledMessageCompanion", "(Landroid/content/Context;)Lbr/com/xpinc/antifraud/controller/AntifraudController;", "Lbr/com/xpinc/antifraud/controller/AntifraudUseCaseFactoryImpl;", "ToggleMessage", "(Landroid/content/Context;)Lbr/com/xpinc/antifraud/controller/AntifraudUseCaseFactoryImpl;", "Lbr/com/xpinc/antifraud/domain/AntifraudAnalysisUseCase;", "ColorUtilsCompanion", "(Landroid/content/Context;)Lbr/com/xpinc/antifraud/domain/AntifraudAnalysisUseCase;", "Lbr/com/xpinc/antifraud/domain/AntifraudFacialBiometricsRegistrationUseCase;", "ColorUtils", "(Landroid/content/Context;)Lbr/com/xpinc/antifraud/domain/AntifraudFacialBiometricsRegistrationUseCase;", "Lbr/com/xpinc/antifraud/domain/PreTransactionAnalysisUseCase;", "ArtificialStackFrames", "(Landroid/content/Context;)Lbr/com/xpinc/antifraud/domain/PreTransactionAnalysisUseCase;", "Lbr/com/xpinc/antifraud/domain/MFAEnrollmentUseCase;", "WakelockPlusApi", "(Landroid/content/Context;)Lbr/com/xpinc/antifraud/domain/MFAEnrollmentUseCase;", "Lbr/com/xpinc/antifraud/domain/GetMfaEnrollmentStatusUseCase;", "Messages_gKt", "(Landroid/content/Context;)Lbr/com/xpinc/antifraud/domain/GetMfaEnrollmentStatusUseCase;", "Lbr/com/xpinc/antifraud/AntifraudObservabilityManager;", "IsEnabledMessage", "(Landroid/content/Context;)Lbr/com/xpinc/antifraud/AntifraudObservabilityManager;", "Lbr/com/xpinc/antifraud/common/flags/RemoteConfigFeatureManager;", "()Lbr/com/xpinc/antifraud/common/flags/RemoteConfigFeatureManager;", "Lbr/com/xpinc/antifraud/OtpProvider;", "WakelockPlusApiCompanion", "()Lbr/com/xpinc/antifraud/OtpProvider;", "Lbr/com/xpinc/antifraud/common/TimeUtils;", "ToggleMessageCompanion", "()Lbr/com/xpinc/antifraud/common/TimeUtils;", "Lbr/com/xpinc/antifraud/controller/OTPController;", "()Lbr/com/xpinc/antifraud/controller/OTPController;", "Lbr/com/xpinc/commons/geolocation/GeolocationUtil;", "(Landroid/content/Context;)Lbr/com/xpinc/commons/geolocation/GeolocationUtil;", "Lbr/com/xpinc/antifraud/util/AntifraudIPHelper;", "()Lbr/com/xpinc/antifraud/util/AntifraudIPHelper;", "Lbr/com/xpinc/antifraud/util/DeviceInfoHelper;", "(Landroid/content/Context;)Lbr/com/xpinc/antifraud/util/DeviceInfoHelper;", "Lbr/com/xpinc/antifraud/ui/OtpDialogPresenter;", "WakelockPlusApiCodec", "(Landroid/content/Context;)Lbr/com/xpinc/antifraud/ui/OtpDialogPresenter;", "Lbr/com/xpinc/antifraud/AntifraudConfig;", "Lio/reactivex/disposables/CompositeDisposable;", "Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;", "Ljava/lang/String;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsEnvironment;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsEnvironment;", "Lbr/com/xpinc/antifraud/provider/AntifraudProvider$fingerPrintSessionProvider$2$1;", "()Lbr/com/xpinc/antifraud/provider/AntifraudProvider$fingerPrintSessionProvider$2$1;", "Lbr/com/xpinc/antifraud/provider/AntifraudProvider$otpTokenProvider$2$1;", "()Lbr/com/xpinc/antifraud/provider/AntifraudProvider$otpTokenProvider$2$1;", "Lbr/com/xpinc/antifraud/data/AntifraudRepositoryImpl;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudProvider {
    private static final Companion Companion = new Companion(null);
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private AntifraudRepositoryImpl Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AntifraudConfig ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CompositeDisposable ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final IAntifraudLoggerEvent FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = (~(i5 | i4)) | i;
        int i8 = i4 | i5 | i;
        int i9 = ~i5;
        int i10 = i5 + i + i2 + ((-421447895) * i6) + ((-859425246) * i3);
        int i11 = i10 * i10;
        int i12 = (i5 * (-629045104)) + 1817116672 + ((-629045104) * i) + (i7 * (-1407420559)) + ((-1407420559) * i8) + (1407420559 * i9) + ((-2036465664) * i2) + ((-2125594624) * i6) + (888930304 * i3) + (441384960 * i11);
        int i13 = (i5 * 1303038832) + 2077918271 + (i * 1303038832) + (i7 * (-49)) + (i8 * (-49)) + (i9 * 49) + (i2 * 1303038783) + (i6 * 1583617559) + (i3 * (-1102559138)) + (i11 * 510722048);
        int i14 = i12 + (i13 * i13 * 607191040);
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? IsEnabledMessageCompanion(objArr) : Messages_gKt(objArr) : FlutterError(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    public AntifraudProvider(AntifraudConfig antifraudConfig, CompositeDisposable compositeDisposable, IAntifraudLoggerEvent iAntifraudLoggerEvent, String str) {
        Intrinsics.checkNotNullParameter(antifraudConfig, "");
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = antifraudConfig;
        this.ColorUtils = compositeDisposable;
        this.FlutterError = iAntifraudLoggerEvent;
        this.IsEnabledMessage = str;
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.antifraud.provider.AntifraudProvider$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 25;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    AntifraudProvider.ColorUtils(this.ColorUtilsCompanion);
                    throw null;
                }
                FacialBiometricsEnvironment facialBiometricsEnvironmentColorUtils = AntifraudProvider.ColorUtils(this.ColorUtilsCompanion);
                int i3 = IsEnabledMessage + 51;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return facialBiometricsEnvironmentColorUtils;
                }
                throw null;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.antifraud.provider.AntifraudProvider$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 47;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    AntifraudProvider.FlutterError(this.ColorUtils);
                    throw null;
                }
                AntifraudProvider$fingerPrintSessionProvider$2$1 antifraudProvider$fingerPrintSessionProvider$2$1FlutterError = AntifraudProvider.FlutterError(this.ColorUtils);
                int i3 = ColorUtilsCompanion + 125;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return antifraudProvider$fingerPrintSessionProvider$2$1FlutterError;
            }
        });
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.antifraud.provider.AntifraudProvider$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                AntifraudProvider$otpTokenProvider$2$1 antifraudProvider$otpTokenProvider$2$1ColorUtilsCompanion;
                int i = 2 % 2;
                int i2 = ColorUtils + 69;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    antifraudProvider$otpTokenProvider$2$1ColorUtilsCompanion = AntifraudProvider.ColorUtilsCompanion(this.FlutterError);
                    int i3 = 13 / 0;
                } else {
                    antifraudProvider$otpTokenProvider$2$1ColorUtilsCompanion = AntifraudProvider.ColorUtilsCompanion(this.FlutterError);
                }
                int i4 = ColorUtils + 111;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 1 / 0;
                }
                return antifraudProvider$otpTokenProvider$2$1ColorUtilsCompanion;
            }
        });
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.antifraud.provider.AntifraudProvider$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 75;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                FacialBiometricsSDK facialBiometricsSDKIsEnabledMessageCompanion = AntifraudProvider.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                int i4 = ColorUtils + 97;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return facialBiometricsSDKIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AntifraudProvider antifraudProvider = (AntifraudProvider) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 37;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        AntifraudConfig antifraudConfig = antifraudProvider.ColorUtilsCompanion;
        if (i4 == 0) {
            int i5 = 56 / 0;
        }
        int i6 = i2 + 43;
        WakelockPlusApiCodec = i6 % 128;
        int i7 = i6 % 2;
        return antifraudConfig;
    }

    private final FacialBiometricsEnvironment IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return (FacialBiometricsEnvironment) this.IsEnabledMessageCompanion.getValue();
        }
        throw null;
    }

    private static final FacialBiometricsEnvironment WakelockPlusApiCompanion(AntifraudProvider antifraudProvider) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudProvider, "");
        Object[] objArr = {antifraudProvider.ColorUtilsCompanion.IsEnabledMessage()};
        String str = (String) BiometryEnvironment.IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), -61869049, zzbd.IsEnabledMessageCompanion(), objArr, zzbd.IsEnabledMessageCompanion(), 61869050, zzbd.IsEnabledMessageCompanion());
        String strColorUtils = antifraudProvider.ColorUtilsCompanion.IsEnabledMessage().ColorUtils();
        String strWakelockPlusApiCompanion = antifraudProvider.ColorUtilsCompanion.IsEnabledMessage().WakelockPlusApiCompanion();
        String strWakelockPlusApi = antifraudProvider.ColorUtilsCompanion.IsEnabledMessage().WakelockPlusApi();
        AntifraudProvider$fingerPrintSessionProvider$2$1 antifraudProvider$fingerPrintSessionProvider$2$1ColorUtils = antifraudProvider.ColorUtils();
        List<Interceptor> listFlutterError = antifraudProvider.ColorUtilsCompanion.IsEnabledMessage().FlutterError();
        BearerProviderSession bearerProviderSessionIsEnabledMessage = antifraudProvider.ColorUtilsCompanion.ColorUtils().IsEnabledMessage();
        AntifraudProvider$otpTokenProvider$2$1 antifraudProvider$otpTokenProvider$2$1IsEnabledMessage = antifraudProvider.IsEnabledMessage();
        String strMessages_gKt = antifraudProvider.ColorUtilsCompanion.IsEnabledMessage().Messages_gKt();
        Object[] objArr2 = {antifraudProvider.ColorUtilsCompanion.IsEnabledMessage()};
        Analytics analytics = (Analytics) BiometryEnvironment.IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), 1315943246, zzbd.IsEnabledMessageCompanion(), objArr2, zzbd.IsEnabledMessageCompanion(), -1315943246, zzbd.IsEnabledMessageCompanion());
        FacialBiometricsEnvironment facialBiometricsEnvironment = new FacialBiometricsEnvironment(str, strColorUtils, strWakelockPlusApiCompanion, strWakelockPlusApi, antifraudProvider$fingerPrintSessionProvider$2$1ColorUtils, bearerProviderSessionIsEnabledMessage, antifraudProvider$otpTokenProvider$2$1IsEnabledMessage, listFlutterError, strMessages_gKt, false, null, antifraudProvider.ColorUtilsCompanion.IsEnabledMessage().WakelockPlusApiCodec(), antifraudProvider.ColorUtilsCompanion.IsEnabledMessage().IsEnabledMessage(), analytics, 1536, null);
        int i2 = WakelockPlusApiCodec + 121;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return facialBiometricsEnvironment;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final AntifraudProvider$fingerPrintSessionProvider$2$1 ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        AntifraudProvider$fingerPrintSessionProvider$2$1 antifraudProvider$fingerPrintSessionProvider$2$1 = (AntifraudProvider$fingerPrintSessionProvider$2$1) this.ToggleMessage.getValue();
        int i3 = WakelockPlusApiCodec + 25;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return antifraudProvider$fingerPrintSessionProvider$2$1;
        }
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.antifraud.provider.AntifraudProvider$fingerPrintSessionProvider$2$1] */
    private static final AntifraudProvider$fingerPrintSessionProvider$2$1 ToggleMessage(final AntifraudProvider antifraudProvider) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudProvider, "");
        ?? r1 = new FingerPrintSessionProvider() { // from class: br.com.xpinc.antifraud.provider.AntifraudProvider$fingerPrintSessionProvider$2$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FingerPrintSessionProvider
            public final String ColorUtils() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.ColorUtilsCompanion};
                    return ((AntifraudConfig) AntifraudProvider.ColorUtils(512753077, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -512753076, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), objArr)).IsEnabledMessage().ToggleMessageCompanion();
                }
                Object[] objArr2 = {this.ColorUtilsCompanion};
                ((AntifraudConfig) AntifraudProvider.ColorUtils(512753077, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -512753076, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), objArr2)).IsEnabledMessage().ToggleMessageCompanion();
                throw null;
            }
        };
        int i2 = WakelockPlusApiCodec + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return r1;
    }

    private final AntifraudProvider$otpTokenProvider$2$1 IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AntifraudProvider$otpTokenProvider$2$1 antifraudProvider$otpTokenProvider$2$1 = (AntifraudProvider$otpTokenProvider$2$1) this.ToggleMessageCompanion.getValue();
        int i4 = WakelockPlusApi + 59;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return antifraudProvider$otpTokenProvider$2$1;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AntifraudProvider antifraudProvider = (AntifraudProvider) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudProvider, "");
        AntifraudProvider$otpTokenProvider$2$1 antifraudProvider$otpTokenProvider$2$1 = new AntifraudProvider$otpTokenProvider$2$1(antifraudProvider);
        int i2 = WakelockPlusApiCodec + 93;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return antifraudProvider$otpTokenProvider$2$1;
        }
        throw null;
    }

    private final AntifraudRepositoryImpl FlutterError(Context p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 53;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AntifraudRepositoryImpl antifraudRepositoryImpl = this.Messages_gKt;
        if (antifraudRepositoryImpl == null) {
            AntifraudRepositoryImpl antifraudRepositoryImpl2 = new AntifraudRepositoryImpl((AntifraudService) AntifraudNetwork.FlutterError(this.ColorUtilsCompanion.FlutterError()).IsEnabledMessage(AntifraudService.class), (SSEService) AntifraudNetwork.ColorUtilsCompanion(this.ColorUtilsCompanion.FlutterError()).IsEnabledMessage(SSEService.class), p0.getSharedPreferences("br.com.xpinc.antifraud_preferences", 0));
            this.Messages_gKt = antifraudRepositoryImpl2;
            Intrinsics.checkNotNull(antifraudRepositoryImpl2);
            antifraudRepositoryImpl = antifraudRepositoryImpl2;
        }
        int i4 = WakelockPlusApiCodec + 121;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return antifraudRepositoryImpl;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        AntifraudProvider antifraudProvider = (AntifraudProvider) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = (FacialBiometricsSDK) antifraudProvider.WakelockPlusApiCompanion.getValue();
        int i4 = WakelockPlusApi + 49;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsSDK;
    }

    private static final FacialBiometricsSDK ToggleMessageCompanion(AntifraudProvider antifraudProvider) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudProvider, "");
        FacialBiometricsSDK facialBiometricsSDKColorUtils = FacialBiometricsSDK.FlutterError.ColorUtilsCompanion(new FacialBiometricsConfig(antifraudProvider.IsEnabledMessageCompanion())).ColorUtilsCompanion(antifraudProvider.FlutterError, antifraudProvider.IsEnabledMessage).ColorUtils(antifraudProvider.ColorUtilsCompanion.ColorUtils().WakelockPlusApiCompanion());
        int i2 = WakelockPlusApiCodec + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return facialBiometricsSDKColorUtils;
    }

    private final FacialBiometricsSDK FlutterError() {
        FacialBiometricsSDK facialBiometricsSDK;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtilsCompanion = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
            facialBiometricsSDK = (FacialBiometricsSDK) ColorUtils(449093145, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), iColorUtilsCompanion, -449093141, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this});
            int i3 = 90 / 0;
        } else {
            int iColorUtilsCompanion2 = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
            facialBiometricsSDK = (FacialBiometricsSDK) ColorUtils(449093145, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), iColorUtilsCompanion2, -449093141, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this});
        }
        int i4 = WakelockPlusApi + 51;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsSDK;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        AntifraudProvider antifraudProvider = (AntifraudProvider) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        AntifraudControllerImpl antifraudControllerImpl = new AntifraudControllerImpl(antifraudProvider.ToggleMessage(context));
        int i2 = WakelockPlusApiCodec + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return antifraudControllerImpl;
        }
        throw null;
    }

    private final AntifraudUseCaseFactoryImpl ToggleMessage(Context p0) {
        int i = 2 % 2;
        AntifraudUseCaseFactoryImpl antifraudUseCaseFactoryImpl = new AntifraudUseCaseFactoryImpl(ColorUtilsCompanion(p0), ColorUtils(p0), ArtificialStackFrames(p0), WakelockPlusApi(p0), Messages_gKt(p0));
        int i2 = WakelockPlusApi + 5;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return antifraudUseCaseFactoryImpl;
    }

    private final AntifraudAnalysisUseCase ColorUtilsCompanion(Context p0) {
        int i = 2 % 2;
        int iColorUtilsCompanion = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        AntifraudAnalysisUseCase antifraudAnalysisUseCase = new AntifraudAnalysisUseCase(FlutterError(p0), FlutterError(), p0, (RemoteConfigFeatureManager) ColorUtils(-514506351, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), iColorUtilsCompanion, 514506353, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this}), WakelockPlusApi(), WakelockPlusApiCodec(p0), this.ColorUtils, IsEnabledMessage(p0), WakelockPlusApiCompanion(p0));
        int i2 = WakelockPlusApi + 23;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 67 / 0;
        }
        return antifraudAnalysisUseCase;
    }

    private final AntifraudFacialBiometricsRegistrationUseCase ColorUtils(Context p0) {
        int i = 2 % 2;
        int iColorUtilsCompanion = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase = new AntifraudFacialBiometricsRegistrationUseCase(FlutterError(p0), WakelockPlusApi(), FlutterError(), p0, (RemoteConfigFeatureManager) ColorUtils(-514506351, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), iColorUtilsCompanion, 514506353, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this}));
        int i2 = WakelockPlusApiCodec + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return antifraudFacialBiometricsRegistrationUseCase;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final PreTransactionAnalysisUseCase ArtificialStackFrames(Context p0) {
        int i = 2 % 2;
        int iColorUtilsCompanion = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        PreTransactionAnalysisUseCase preTransactionAnalysisUseCase = new PreTransactionAnalysisUseCase(FlutterError(p0), (RemoteConfigFeatureManager) ColorUtils(-514506351, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), iColorUtilsCompanion, 514506353, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this}));
        int i2 = WakelockPlusApi + 43;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return preTransactionAnalysisUseCase;
        }
        throw null;
    }

    private final MFAEnrollmentUseCase WakelockPlusApi(Context p0) {
        int i = 2 % 2;
        AntifraudRepositoryImpl antifraudRepositoryImplFlutterError = FlutterError(p0);
        OTPController oTPControllerWakelockPlusApi = WakelockPlusApi();
        int iColorUtilsCompanion = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        int iColorUtilsCompanion3 = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        MFAEnrollmentUseCase mFAEnrollmentUseCase = new MFAEnrollmentUseCase(antifraudRepositoryImplFlutterError, oTPControllerWakelockPlusApi, p0, (FacialBiometricsSDK) ColorUtils(449093145, iColorUtilsCompanion2, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), iColorUtilsCompanion, -449093141, iColorUtilsCompanion3, new Object[]{this}), ToggleMessageCompanion(), (RemoteConfigFeatureManager) ColorUtils(-514506351, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), iColorUtilsCompanion4, 514506353, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this}), this.ColorUtils);
        int i2 = WakelockPlusApi + 109;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return mFAEnrollmentUseCase;
        }
        throw null;
    }

    private final GetMfaEnrollmentStatusUseCase Messages_gKt(Context p0) {
        int i = 2 % 2;
        AntifraudRepositoryImpl antifraudRepositoryImplFlutterError = FlutterError(p0);
        OTPController oTPControllerWakelockPlusApi = WakelockPlusApi();
        OtpDialogPresenter otpDialogPresenterWakelockPlusApiCodec = WakelockPlusApiCodec(p0);
        int iColorUtilsCompanion = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        int iColorUtilsCompanion3 = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase = new GetMfaEnrollmentStatusUseCase(antifraudRepositoryImplFlutterError, oTPControllerWakelockPlusApi, otpDialogPresenterWakelockPlusApiCodec, (FacialBiometricsSDK) ColorUtils(449093145, iColorUtilsCompanion2, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), iColorUtilsCompanion, -449093141, iColorUtilsCompanion3, new Object[]{this}), (RemoteConfigFeatureManager) ColorUtils(-514506351, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), iColorUtilsCompanion4, 514506353, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this}));
        int i2 = WakelockPlusApi + 105;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return getMfaEnrollmentStatusUseCase;
        }
        throw null;
    }

    private final AntifraudObservabilityManager IsEnabledMessage(Context p0) {
        int i = 2 % 2;
        AntifraudObservabilityManagerImpl antifraudObservabilityManagerImpl = new AntifraudObservabilityManagerImpl(FlutterError(p0), this.ColorUtils);
        int i2 = WakelockPlusApi + 39;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return antifraudObservabilityManagerImpl;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        RemoteConfigFeatureManager remoteConfigFeatureManager = new RemoteConfigFeatureManager(((AntifraudProvider) objArr[0]).ColorUtilsCompanion.ColorUtils().WakelockPlusApiCompanion());
        int i2 = WakelockPlusApiCodec + 17;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return remoteConfigFeatureManager;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        AntifraudProvider antifraudProvider = (AntifraudProvider) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return antifraudProvider.ColorUtilsCompanion.ColorUtils().ToggleMessageCompanion();
        }
        antifraudProvider.ColorUtilsCompanion.ColorUtils().ToggleMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static TimeUtils ToggleMessageCompanion() {
        int i = 2 % 2;
        TimeUtils timeUtils = new TimeUtils();
        int i2 = WakelockPlusApi + 23;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return timeUtils;
        }
        throw null;
    }

    private final OTPController WakelockPlusApi() {
        int i = 2 % 2;
        int iColorUtilsCompanion = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        OTPControllerImpl oTPControllerImpl = new OTPControllerImpl((OtpProvider) ColorUtils(1339298996, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), iColorUtilsCompanion, -1339298991, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this}));
        int i2 = WakelockPlusApiCodec + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return oTPControllerImpl;
    }

    private static GeolocationUtil ToggleMessageCompanion(Context p0) {
        int i = 2 % 2;
        GeolocationUtilImpl geolocationUtilImpl = new GeolocationUtilImpl(p0);
        int i2 = WakelockPlusApiCodec + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return geolocationUtilImpl;
    }

    private static AntifraudIPHelper ToggleMessage() {
        int i = 2 % 2;
        AntifraudIPHelperImpl antifraudIPHelperImpl = new AntifraudIPHelperImpl();
        int i2 = WakelockPlusApi + 65;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 40 / 0;
        }
        return antifraudIPHelperImpl;
    }

    private final DeviceInfoHelper WakelockPlusApiCompanion(Context p0) {
        int i = 2 % 2;
        DeviceInfoHelperImpl deviceInfoHelperImpl = new DeviceInfoHelperImpl(ToggleMessageCompanion(p0), ToggleMessage(), FlutterError(p0), this.ColorUtils);
        int i2 = WakelockPlusApi + 119;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return deviceInfoHelperImpl;
        }
        throw null;
    }

    private final OtpDialogPresenter WakelockPlusApiCodec(Context p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 95;
        int i4 = i3 % 128;
        WakelockPlusApiCodec = i4;
        AppCompatActivity appCompatActivity = null;
        if (i3 % 2 == 0) {
            boolean z = p0 instanceof AppCompatActivity;
            appCompatActivity.hashCode();
            throw null;
        }
        if (p0 instanceof AppCompatActivity) {
            int i5 = i2 + 105;
            WakelockPlusApiCodec = i5 % 128;
            appCompatActivity = (AppCompatActivity) p0;
            if (i5 % 2 == 0) {
                int i6 = 5 / 0;
            }
        } else {
            int i7 = i4 + 9;
            WakelockPlusApi = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 2 % 4;
            }
        }
        return new OtpDialogPresenterImpl(appCompatActivity, this.ColorUtils);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/antifraud/provider/AntifraudProvider$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final AntifraudController IsEnabledMessageCompanion(Context p0) {
        Object[] objArr = {this, p0};
        return (AntifraudController) ColorUtils(228817422, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -228817419, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), objArr);
    }

    private final OtpProvider WakelockPlusApiCompanion() {
        Object[] objArr = {this};
        return (OtpProvider) ColorUtils(1339298996, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -1339298991, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), objArr);
    }

    private final RemoteConfigFeatureManager Messages_gKt() {
        Object[] objArr = {this};
        return (RemoteConfigFeatureManager) ColorUtils(-514506351, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 514506353, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), objArr);
    }

    private static final AntifraudProvider$otpTokenProvider$2$1 Messages_gKt(AntifraudProvider antifraudProvider) {
        Object[] objArr = {antifraudProvider};
        return (AntifraudProvider$otpTokenProvider$2$1) ColorUtils(221431078, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -221431078, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), objArr);
    }

    private final FacialBiometricsSDK ColorUtilsCompanion() {
        Object[] objArr = {this};
        return (FacialBiometricsSDK) ColorUtils(449093145, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -449093141, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), objArr);
    }

    public static final /* synthetic */ AntifraudConfig IsEnabledMessage(AntifraudProvider antifraudProvider) {
        Object[] objArr = {antifraudProvider};
        return (AntifraudConfig) ColorUtils(512753077, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -512753076, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), objArr);
    }

    static {
        int i = WakelockPlusApiCompanioncodec2 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ AntifraudProvider$otpTokenProvider$2$1 ColorUtilsCompanion(AntifraudProvider antifraudProvider) {
        AntifraudProvider$otpTokenProvider$2$1 antifraudProvider$otpTokenProvider$2$1;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtilsCompanion = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
            antifraudProvider$otpTokenProvider$2$1 = (AntifraudProvider$otpTokenProvider$2$1) ColorUtils(221431078, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), iColorUtilsCompanion, -221431078, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{antifraudProvider});
            int i3 = 71 / 0;
        } else {
            int iColorUtilsCompanion2 = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
            antifraudProvider$otpTokenProvider$2$1 = (AntifraudProvider$otpTokenProvider$2$1) ColorUtils(221431078, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), iColorUtilsCompanion2, -221431078, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{antifraudProvider});
        }
        int i4 = WakelockPlusApiCodec + 87;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return antifraudProvider$otpTokenProvider$2$1;
        }
        throw null;
    }

    public static /* synthetic */ FacialBiometricsEnvironment ColorUtils(AntifraudProvider antifraudProvider) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsEnvironment facialBiometricsEnvironmentWakelockPlusApiCompanion = WakelockPlusApiCompanion(antifraudProvider);
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
        return facialBiometricsEnvironmentWakelockPlusApiCompanion;
    }

    public static /* synthetic */ AntifraudProvider$fingerPrintSessionProvider$2$1 FlutterError(AntifraudProvider antifraudProvider) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        WakelockPlusApiCodec = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ToggleMessage(antifraudProvider);
            obj.hashCode();
            throw null;
        }
        AntifraudProvider$fingerPrintSessionProvider$2$1 antifraudProvider$fingerPrintSessionProvider$2$1ToggleMessage = ToggleMessage(antifraudProvider);
        int i3 = WakelockPlusApi + 35;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            return antifraudProvider$fingerPrintSessionProvider$2$1ToggleMessage;
        }
        throw null;
    }

    public static /* synthetic */ FacialBiometricsSDK IsEnabledMessageCompanion(AntifraudProvider antifraudProvider) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDKToggleMessageCompanion = ToggleMessageCompanion(antifraudProvider);
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        int i5 = WakelockPlusApiCodec + 1;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return facialBiometricsSDKToggleMessageCompanion;
    }
}
