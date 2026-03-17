package br.com.xpinc.mobile.facialbiometrics.configuration;

import android.app.Activity;
import br.com.xpinc.antifraud.common.log.model.AntifraudEventTypeEnum;
import br.com.xpinc.antifraud.common.log.model.IAntifraudLoggerEvent;
import br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda6;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.facialbiometrics.configuration.Event;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsAction;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractor;
import br.com.xpinc.mobile.facialbiometrics.core.data.FacialBiometricsRepository;
import br.com.xpinc.mobile.facialbiometrics.core.data.FacialBiometricsRepositoryImpl;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow;
import br.com.xpinc.mobile.facialbiometrics.core.data.service.FacialBiometricsService;
import br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractor;
import br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractorImpl;
import br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocator;
import br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocatorExtensionsKt;
import br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocatorIdentifier;
import br.com.xpinc.mobile.facialbiometrics.network.FacialBiometricsNetwork;
import br.com.xpinc.mobile.facialbiometrics.network.datasource.PostUserActivityRemoteDataSource;
import br.com.xpinc.mobile.facialbiometrics.network.datasource.PostUserActivityRemoteDataSourceImpl;
import br.com.xpinc.mobile.facialbiometrics.network.service.UserActivityService;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.NotLoggedInRecognitionRouterRepositoryImpl;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepository;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepositoryImpl;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.service.RecognitionRouterService;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractor;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractorImpl;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterAnalytics;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterAnalyticsImpl;
import br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics;
import br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalyticsImpl;
import br.com.xpinc.mobile.facialbiometrics.shared.log.BiometricLogger;
import br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers;
import br.com.xpinc.mobile.facialbiometrics.signup.data.NotLoggedInSignupRepositoryImpl;
import br.com.xpinc.mobile.facialbiometrics.signup.data.SignupRepository;
import br.com.xpinc.mobile.facialbiometrics.signup.data.SignupRepositoryImpl;
import br.com.xpinc.mobile.facialbiometrics.signup.data.service.SignupService;
import br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractor;
import br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractorImpl;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.PreSignupAnalytics;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.PreSignupAnalyticsImpl;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalytics;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalyticsImpl;
import br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics;
import br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalyticsImpl;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.transition.FadeModeEvaluators;
import io.ktor.client.request.BuildersKt$post$$inlined$request$5;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0005J\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0005J\u0006\u0010#\u001a\u00020\u001cJ\u000e\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u00020*J\u0018\u00103\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u00010%2\u0006\u0010\"\u001a\u00020\u0005J\u000e\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u00020\rJ\u000e\u00106\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0013J\u0010\u00107\u001a\u00020\u00002\b\u00108\u001a\u0004\u0018\u000109J\b\u0010:\u001a\u00020\u001cH\u0002J \u0010;\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020@H\u0007J \u0010;\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020A2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020@H\u0007JH\u0010B\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020=2\u0006\u0010C\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020\u00052\b\b\u0002\u0010F\u001a\u00020G2\b\b\u0002\u0010H\u001a\u00020G2\b\b\u0002\u0010I\u001a\u00020\u00052\b\b\u0002\u0010J\u001a\u00020GR\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\u0004\u0018\u00010%2\b\u0010$\u001a\u0004\u0018\u00010%@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R*\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020*0)@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u0006K"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;", "", "<init>", "()V", "BUNDLE_FACIAL_BIOMETRICS_RESULT", "", "serviceLocator", "Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocator;", "getServiceLocator$facialbiometrics_release", "()Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocator;", "setServiceLocator$facialbiometrics_release", "(Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocator;)V", "processor", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsProcessor;", "getProcessor$facialbiometrics_release", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsProcessor;", "setProcessor$facialbiometrics_release", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsProcessor;)V", "userStatusListener", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsInteractor$Listener;", "facialBiometricsSdkEvents", "Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/Event;", "kotlin.jvm.PlatformType", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "onFacialBiometricsSdkEvent", "Lkotlin/Function1;", "", "getOnFacialBiometricsSdkEvent", "()Lkotlin/jvm/functions/Function1;", "registerLog", "message", "setFlow", "flow", "initializeListeners", "value", "Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;", "loggerV2", "getLoggerV2", "()Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;", "", "Lbr/com/xpinc/mobile/facialbiometrics/shared/log/BiometricLogger;", "eventLogger", "getEventLogger$facialbiometrics_release", "()Ljava/util/Set;", "setup", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsConfig;", "addLogger", "logger", "addSDKLogger", "addEventListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addUserStatusListener", "addRemoteConfig", "remoteConfig", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "removeListenersAndDispose", "captureNow", "context", "Landroid/app/Activity;", "source", "resultCode", "", "Landroidx/fragment/app/Fragment;", "startFacialBiometricFlow", "action", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAction;", "productId", "shouldShowStatusScreen", "", "shouldShowLoadingScreen", "productAggregateId", "isLoggedIn", "facialbiometrics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricsSDK {
    private static int ArtificialStackFrames = 1;
    public static IAntifraudLoggerEvent ColorUtils = null;
    private static final CompositeDisposable ColorUtilsCompanion;
    public static final FacialBiometricsSDK FlutterError = new FacialBiometricsSDK();
    private static final PublishSubject<Event> IsEnabledMessage;
    public static Set<BiometricLogger> IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 0;
    private static FacialServiceLocator ToggleMessage = null;
    private static FacialBiometricsInteractor.Listener ToggleMessageCompanion = null;
    private static final Function1<Event, Unit> WakelockPlusApi;
    private static int WakelockPlusApiCodec = 0;
    private static FacialBiometricsProcessor WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~((~i6) | i2);
        int i8 = ~i3;
        int i9 = i7 | (~(i8 | i2));
        int i10 = ~i2;
        int i11 = ~(i10 | i8);
        int i12 = ~(i10 | i6);
        int i13 = (~(i8 | i6)) | i11 | i12;
        int i14 = (~(i3 | i10)) | i12;
        int i15 = i6 + i2 + i4 + (1039959776 * i5) + ((-2046201414) * i);
        int i16 = i15 * i15;
        int i17 = ((357140864 * i6) - 8388608) + ((-1785926397) * i2) + ((-2146011519) * i9) + (i13 * 2146011519) + (2146011519 * i14) + ((-1788870656) * i4) + ((-201326592) * i5) + ((-406847488) * i) + (529399808 * i16);
        int i18 = ((i6 * 868240256) - 1765242424) + (i2 * 868238279) + (i9 * (-659)) + (i13 * 659) + (i14 * 659) + (i4 * 868239597) + (i5 * 817356128) + (i * 406493490) + (i16 * 645267456);
        switch (i17 + (i18 * i18 * 681705472)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i19 = 2 % 2;
                int i20 = WakelockPlusApiCompanioncodec2 + 63;
                Messages_gKt = i20 % 128;
                int i21 = i20 % 2;
                Intrinsics.checkNotNullParameter(function1, "");
                function1.invoke(obj);
                int i22 = WakelockPlusApiCompanioncodec2 + 35;
                Messages_gKt = i22 % 128;
                int i23 = i22 % 2;
                return null;
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return ColorUtilsCompanion(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            case 9:
                FacialServiceLocator facialServiceLocator = (FacialServiceLocator) objArr[0];
                int i24 = 2 % 2;
                Intrinsics.checkNotNullParameter(facialServiceLocator, "");
                UserStatusAnalyticsImpl userStatusAnalyticsImpl = new UserStatusAnalyticsImpl((FacialBiometricsAnalytics) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsAnalytics.class), "facialBiometricsAnalytics")));
                int i25 = WakelockPlusApiCompanioncodec2 + 77;
                Messages_gKt = i25 % 128;
                int i26 = i25 % 2;
                return userStatusAnalyticsImpl;
            case 10:
                return WakelockPlusApiCompanion(objArr);
            case 11:
                FacialServiceLocator facialServiceLocator2 = (FacialServiceLocator) objArr[0];
                int i27 = 2 % 2;
                Intrinsics.checkNotNullParameter(facialServiceLocator2, "");
                FacialBiometricsRepositoryImpl facialBiometricsRepositoryImpl = new FacialBiometricsRepositoryImpl((FacialBiometricsService) FacialBiometricsNetwork.FlutterError((FacialBiometricsNetwork) facialServiceLocator2.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsNetwork.class), "networkConfig"))).IsEnabledMessage(FacialBiometricsService.class));
                int i28 = Messages_gKt + 25;
                WakelockPlusApiCompanioncodec2 = i28 % 128;
                int i29 = i28 % 2;
                return facialBiometricsRepositoryImpl;
            default:
                return FlutterError(objArr);
        }
    }

    private FacialBiometricsSDK() {
    }

    static {
        PublishSubject<Event> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        IsEnabledMessage = publishSubjectIsEnabledMessage;
        ColorUtilsCompanion = new CompositeDisposable();
        WakelockPlusApi = new AnonymousClass1(publishSubjectIsEnabledMessage);
        IsEnabledMessageCompanion = new LinkedHashSet();
        int i = ArtificialStackFrames + 45;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    public static void ColorUtilsCompanion(String str) {
        IAntifraudLoggerEvent iAntifraudLoggerEvent;
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            iAntifraudLoggerEvent = ColorUtils;
            int i3 = 55 / 0;
            if (iAntifraudLoggerEvent == null) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            iAntifraudLoggerEvent = ColorUtils;
            if (iAntifraudLoggerEvent == null) {
                return;
            }
        }
        int i4 = Messages_gKt + 93;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        iAntifraudLoggerEvent.logEvent(str, AntifraudEventTypeEnum.INFO);
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit ColorUtils(Event.GetUserStatusWithRetryForPending getUserStatusWithRetryForPending) {
        FacialBiometricsInteractor facialBiometricsInteractor;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 61;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        FacialServiceLocator facialServiceLocator = ToggleMessage;
        if (facialServiceLocator != null && (facialBiometricsInteractor = (FacialBiometricsInteractor) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsInteractor.class), "facialBiometricsInteractor"))) != null) {
            int i3 = WakelockPlusApiCompanioncodec2 + 105;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            facialBiometricsInteractor.IsEnabledMessageCompanion(getUserStatusWithRetryForPending.ColorUtils(), getUserStatusWithRetryForPending.IsEnabledMessageCompanion());
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtilsCompanion(Event.GetUserStatus getUserStatus) {
        FacialBiometricsInteractor facialBiometricsInteractor;
        FacialBiometricsNetwork facialBiometricsNetwork;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FacialServiceLocator facialServiceLocator = ToggleMessage;
        if (facialServiceLocator != null && (facialBiometricsNetwork = (FacialBiometricsNetwork) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsNetwork.class), "networkConfig"))) != null) {
            int i4 = WakelockPlusApiCompanioncodec2 + 7;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                facialBiometricsNetwork.IsEnabledMessageCompanion(getUserStatus.IsEnabledMessage());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            facialBiometricsNetwork.IsEnabledMessageCompanion(getUserStatus.IsEnabledMessage());
        }
        FacialServiceLocator facialServiceLocator2 = ToggleMessage;
        if (facialServiceLocator2 != null && (facialBiometricsInteractor = (FacialBiometricsInteractor) facialServiceLocator2.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsInteractor.class), "facialBiometricsInteractor"))) != null) {
            int i5 = WakelockPlusApiCompanioncodec2 + 27;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            facialBiometricsInteractor.IsEnabledMessageCompanion();
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        obj2.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApi() {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion();
        if (i3 != 0) {
            unit = Unit.INSTANCE;
            int i4 = 48 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i5 = Messages_gKt + 35;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    public static void ToggleMessage() {
        int i = 2 % 2;
        Flowable<Event> flowableShare = IsEnabledMessage.toFlowable(BackpressureStrategy.BUFFER).distinctUntilChanged().share();
        Flowable<U> flowableOfType = flowableShare.ofType(Event.GetUserStatusWithRetryForPending.class);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = FacialBiometricsSDK.FlutterError((Event.GetUserStatusWithRetryForPending) obj);
                int i5 = ColorUtils + 75;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        Disposable disposableSubscribe = flowableOfType.subscribe((Consumer<? super U>) new Consumer() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 15;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsSDK.ColorUtilsCompanion(function1, obj);
                int i5 = FlutterError + 43;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        CompositeDisposable compositeDisposable = ColorUtilsCompanion;
        DisposableKt.addTo(disposableSubscribe, compositeDisposable);
        Flowable<U> flowableOfType2 = flowableShare.ofType(Event.GetUserStatus.class);
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda15
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = FacialBiometricsSDK.IsEnabledMessage((Event.GetUserStatus) obj);
                int i5 = IsEnabledMessage + 19;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Disposable disposableSubscribe2 = flowableOfType2.subscribe((Consumer<? super U>) new Consumer() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda16
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsSDK.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 253823712, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{function12, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -253823712);
                int i5 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "");
        DisposableKt.addTo(disposableSubscribe2, compositeDisposable);
        Flowable<U> flowableOfType3 = flowableShare.ofType(Event.Finish.class);
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = FacialBiometricsSDK.ColorUtils();
                int i5 = ColorUtilsCompanion + 75;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Disposable disposableSubscribe3 = flowableOfType3.subscribe((Consumer<? super U>) new Consumer() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda18
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 35;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsSDK.FlutterError(function13, obj);
                int i5 = ColorUtilsCompanion + 7;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "");
        DisposableKt.addTo(disposableSubscribe3, compositeDisposable);
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$1 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Event, Unit> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        public final void ColorUtilsCompanion(Event event) {
            int i = 2 % 2;
            int i2 = ColorUtils + 21;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(event, "");
            ((PublishSubject) this.receiver).onNext(event);
            int i4 = ColorUtils + 73;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Event event) {
            int i = 2 % 2;
            int i2 = ColorUtils + 121;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ColorUtilsCompanion(event);
            Unit unit = Unit.INSTANCE;
            int i4 = ColorUtils + 91;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return unit;
            }
            throw null;
        }

        AnonymousClass1(Object obj) {
            super(1, obj, PublishSubject.class, "onNext", "onNext(Ljava/lang/Object;)V", 0);
        }
    }

    private static final FacialBiometricsNetwork FlutterError(FacialBiometricsConfig facialBiometricsConfig) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsConfig, "");
        FacialBiometricsNetwork facialBiometricsNetwork = new FacialBiometricsNetwork(facialBiometricsConfig);
        int i2 = Messages_gKt + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return facialBiometricsNetwork;
        }
        throw null;
    }

    private static final AppSchedulers ToggleMessageCompanion() {
        int i = 2 % 2;
        AppSchedulers appSchedulers = new AppSchedulers(null, null, null, 7, null);
        int i2 = Messages_gKt + 15;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return appSchedulers;
    }

    private static final PostUserActivityRemoteDataSource ICustomTabsCallbackStubProxy(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialServiceLocator, "");
        PostUserActivityRemoteDataSourceImpl postUserActivityRemoteDataSourceImpl = new PostUserActivityRemoteDataSourceImpl((UserActivityService) FacialBiometricsNetwork.FlutterError((FacialBiometricsNetwork) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsNetwork.class), "networkConfig"))).IsEnabledMessage(UserActivityService.class));
        int i2 = Messages_gKt + 63;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return postUserActivityRemoteDataSourceImpl;
        }
        throw null;
    }

    private static final RecognitionRouterRepository ICustomTabsCallbackStub(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialServiceLocator, "");
        FacialBiometricsNetwork facialBiometricsNetwork = (FacialBiometricsNetwork) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsNetwork.class), "networkConfig"));
        RecognitionRouterService recognitionRouterService = (RecognitionRouterService) FacialBiometricsNetwork.FlutterError(facialBiometricsNetwork).IsEnabledMessage(RecognitionRouterService.class);
        PostUserActivityRemoteDataSource postUserActivityRemoteDataSource = (PostUserActivityRemoteDataSource) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(PostUserActivityRemoteDataSource.class), "postUserActivityRemoteDataSource"));
        NotLoggedInRecognitionRouterRepositoryImpl recognitionRouterRepositoryImpl = facialBiometricsNetwork.FlutterError() ? new RecognitionRouterRepositoryImpl(recognitionRouterService, postUserActivityRemoteDataSource) : new NotLoggedInRecognitionRouterRepositoryImpl(recognitionRouterService, postUserActivityRemoteDataSource);
        int i2 = Messages_gKt + 11;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return recognitionRouterRepositoryImpl;
    }

    private static final SignupRepository ArtificialStackFrames(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialServiceLocator, "");
        FacialBiometricsNetwork facialBiometricsNetwork = (FacialBiometricsNetwork) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsNetwork.class), "networkConfig"));
        PostUserActivityRemoteDataSource postUserActivityRemoteDataSource = (PostUserActivityRemoteDataSource) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(PostUserActivityRemoteDataSource.class), "postUserActivityRemoteDataSource"));
        SignupService signupService = (SignupService) FacialBiometricsNetwork.FlutterError(facialBiometricsNetwork).IsEnabledMessage(SignupService.class);
        if (!facialBiometricsNetwork.FlutterError()) {
            return new NotLoggedInSignupRepositoryImpl(signupService, postUserActivityRemoteDataSource);
        }
        SignupRepositoryImpl signupRepositoryImpl = new SignupRepositoryImpl(signupService, postUserActivityRemoteDataSource);
        int i2 = Messages_gKt + 19;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return signupRepositoryImpl;
    }

    private static final FacialBiometricsInteractor WakelockPlusApiCodec(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialServiceLocator, "");
        RecognitionRouterRepository recognitionRouterRepository = (RecognitionRouterRepository) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(RecognitionRouterRepository.class), "recognitionRouterRepository"));
        AppSchedulers appSchedulers = (AppSchedulers) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(AppSchedulers.class), "appSchedulers"));
        FacialBiometricsInteractorImpl facialBiometricsInteractorImpl = new FacialBiometricsInteractorImpl(ToggleMessageCompanion, recognitionRouterRepository, ColorUtilsCompanion, appSchedulers);
        int i2 = Messages_gKt + 15;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return facialBiometricsInteractorImpl;
    }

    private static final FacialBiometricsLegacyInteractor ICustomTabsCallback(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialServiceLocator, "");
        FacialBiometricsLegacyInteractorImpl facialBiometricsLegacyInteractorImpl = new FacialBiometricsLegacyInteractorImpl((FacialBiometricsRepository) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsRepository.class), "facialBiometricsRepository")));
        int i2 = Messages_gKt + 57;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return facialBiometricsLegacyInteractorImpl;
    }

    private static final RecognitionRouterInteractor ICustomTabsCallbackDefault(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialServiceLocator, "");
        RecognitionRouterInteractorImpl recognitionRouterInteractorImpl = new RecognitionRouterInteractorImpl((RecognitionRouterRepository) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(RecognitionRouterRepository.class), "recognitionRouterRepository")));
        int i2 = WakelockPlusApiCompanioncodec2 + 81;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return recognitionRouterInteractorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SignupInteractor CoroutineDebuggingKt(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialServiceLocator, "");
        SignupInteractorImpl signupInteractorImpl = new SignupInteractorImpl((SignupRepository) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(SignupRepository.class), "signupRepository")));
        int i2 = WakelockPlusApiCompanioncodec2 + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return signupInteractorImpl;
    }

    private static final FacialBiometricsAnalytics ColorUtilsCompanion(FacialServiceLocator facialServiceLocator, FacialBiometricsConfig facialBiometricsConfig) {
        Boolean boolValueOf;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialServiceLocator, "");
        Intrinsics.checkNotNullParameter(facialBiometricsConfig, "");
        FacialBiometricsNetwork facialBiometricsNetwork = (FacialBiometricsNetwork) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsNetwork.class), "networkConfig"));
        Object[] objArr = {facialBiometricsConfig.ColorUtilsCompanion()};
        Analytics analytics = (Analytics) FacialBiometricsEnvironment.IsEnabledMessageCompanion(-1107918597, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), objArr, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 1107918598);
        FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfigIsEnabledMessage = facialBiometricsConfig.ColorUtilsCompanion().IsEnabledMessage();
        if (facialBiometricsNetwork != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 37;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            boolValueOf = Boolean.valueOf(facialBiometricsNetwork.FlutterError());
        } else {
            boolValueOf = null;
        }
        FacialBiometricsAnalyticsImpl facialBiometricsAnalyticsImpl = new FacialBiometricsAnalyticsImpl(analytics, facialBiometricsAnalyticsConfigIsEnabledMessage, boolValueOf);
        int i4 = Messages_gKt + 123;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsAnalyticsImpl;
    }

    private static final RecognitionRouterAnalytics _BOUNDARY(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialServiceLocator, "");
        RecognitionRouterAnalyticsImpl recognitionRouterAnalyticsImpl = new RecognitionRouterAnalyticsImpl((FacialBiometricsAnalytics) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsAnalytics.class), "facialBiometricsAnalytics")));
        int i2 = Messages_gKt + 21;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return recognitionRouterAnalyticsImpl;
    }

    private static final PreSignupAnalytics _CREATION(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialServiceLocator, "");
        PreSignupAnalyticsImpl preSignupAnalyticsImpl = new PreSignupAnalyticsImpl((FacialBiometricsAnalytics) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsAnalytics.class), "facialBiometricsAnalytics")));
        int i2 = WakelockPlusApiCompanioncodec2 + 121;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 1 / 0;
        }
        return preSignupAnalyticsImpl;
    }

    private static final SignupAnalytics ICustomTabsCallback_Parcel(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialServiceLocator, "");
        SignupAnalyticsImpl signupAnalyticsImpl = new SignupAnalyticsImpl((FacialBiometricsAnalytics) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsAnalytics.class), "facialBiometricsAnalytics")));
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return signupAnalyticsImpl;
    }

    private static final Unit ColorUtilsCompanion(final FacialBiometricsConfig facialBiometricsConfig, final FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsConfig, "");
        Intrinsics.checkNotNullParameter(facialServiceLocator, "");
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsNetwork.class), "networkConfig"), LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda20
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 51;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    FacialBiometricsSDK.ColorUtils(facialBiometricsConfig);
                    obj.hashCode();
                    throw null;
                }
                FacialBiometricsNetwork facialBiometricsNetworkColorUtils = FacialBiometricsSDK.ColorUtils(facialBiometricsConfig);
                int i4 = ColorUtilsCompanion + 59;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return facialBiometricsNetworkColorUtils;
                }
                throw null;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(AppSchedulers.class), "appSchedulers"), LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    FacialBiometricsSDK.FlutterError();
                    throw null;
                }
                AppSchedulers appSchedulersFlutterError = FacialBiometricsSDK.FlutterError();
                int i4 = FlutterError + 23;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return appSchedulersFlutterError;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(PostUserActivityRemoteDataSource.class), "postUserActivityRemoteDataSource"), FacialServiceLocatorExtensionsKt.ColorUtils(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FacialServiceLocator facialServiceLocator2 = facialServiceLocator;
                if (i4 != 0) {
                    return FacialBiometricsSDK.ColorUtils(facialServiceLocator2);
                }
                FacialBiometricsSDK.ColorUtils(facialServiceLocator2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(RecognitionRouterRepository.class), "recognitionRouterRepository"), FacialServiceLocatorExtensionsKt.ColorUtils(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                RecognitionRouterRepository recognitionRouterRepository;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    recognitionRouterRepository = (RecognitionRouterRepository) FacialBiometricsSDK.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 968408922, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{facialServiceLocator}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -968408912);
                    int i4 = 42 / 0;
                } else {
                    recognitionRouterRepository = (RecognitionRouterRepository) FacialBiometricsSDK.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 968408922, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{facialServiceLocator}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -968408912);
                }
                int i5 = ColorUtils + 35;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 75 / 0;
                }
                return recognitionRouterRepository;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(SignupRepository.class), "signupRepository"), FacialServiceLocatorExtensionsKt.ColorUtils(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 7;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SignupRepository signupRepositoryWakelockPlusApiCompanionExternalSyntheticLambda0 = FacialBiometricsSDK.WakelockPlusApiCompanionExternalSyntheticLambda0(facialServiceLocator);
                int i5 = FlutterError + 25;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return signupRepositoryWakelockPlusApiCompanionExternalSyntheticLambda0;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsRepository.class), "facialBiometricsRepository"), FacialServiceLocatorExtensionsKt.ColorUtils(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    FacialBiometricsSDK.ToggleMessage(facialServiceLocator);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                FacialBiometricsRepository facialBiometricsRepositoryToggleMessage = FacialBiometricsSDK.ToggleMessage(facialServiceLocator);
                int i4 = ColorUtils + 27;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return facialBiometricsRepositoryToggleMessage;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsInteractor.class), "facialBiometricsInteractor"), FacialServiceLocatorExtensionsKt.ColorUtils(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 45;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsInteractor facialBiometricsInteractorWakelockPlusApiCompanionExternalSyntheticLambda1 = FacialBiometricsSDK.WakelockPlusApiCompanionExternalSyntheticLambda1(facialServiceLocator);
                int i5 = ColorUtilsCompanion + 49;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return facialBiometricsInteractorWakelockPlusApiCompanionExternalSyntheticLambda1;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsLegacyInteractor.class), "facialBiometricsLegacyInteractor"), FacialServiceLocatorExtensionsKt.ColorUtils(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsLegacyInteractor facialBiometricsLegacyInteractorMessages_gKt = FacialBiometricsSDK.Messages_gKt(facialServiceLocator);
                int i5 = IsEnabledMessageCompanion + 43;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return facialBiometricsLegacyInteractorMessages_gKt;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(RecognitionRouterInteractor.class), "recognitionRouterInteractor"), FacialServiceLocatorExtensionsKt.ColorUtils(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 41;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FacialServiceLocator facialServiceLocator2 = facialServiceLocator;
                if (i4 == 0) {
                    return FacialBiometricsSDK.WakelockPlusApi(facialServiceLocator2);
                }
                FacialBiometricsSDK.WakelockPlusApi(facialServiceLocator2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(SignupInteractor.class), "signupInteractor"), FacialServiceLocatorExtensionsKt.ColorUtils(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda13
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SignupInteractor signupInteractor = (SignupInteractor) FacialBiometricsSDK.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -503290392, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{facialServiceLocator}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 503290399);
                int i5 = IsEnabledMessageCompanion + 3;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 14 / 0;
                }
                return signupInteractor;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsAnalytics.class), "facialBiometricsAnalytics"), FacialServiceLocatorExtensionsKt.ColorUtils(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda21
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 99;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsAnalytics facialBiometricsAnalyticsColorUtils = FacialBiometricsSDK.ColorUtils(facialServiceLocator, facialBiometricsConfig);
                int i5 = IsEnabledMessageCompanion + 81;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return facialBiometricsAnalyticsColorUtils;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(RecognitionRouterAnalytics.class), "recognitionRouterAnalytics"), FacialServiceLocatorExtensionsKt.ColorUtils(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RecognitionRouterAnalytics recognitionRouterAnalyticsColorUtilsCompanion = FacialBiometricsSDK.ColorUtilsCompanion(facialServiceLocator);
                int i5 = ColorUtilsCompanion + 11;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return recognitionRouterAnalyticsColorUtilsCompanion;
                }
                throw null;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(PreSignupAnalytics.class), "preSignupAnalytics"), FacialServiceLocatorExtensionsKt.ColorUtils(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PreSignupAnalytics preSignupAnalyticsFlutterError;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 13;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    preSignupAnalyticsFlutterError = FacialBiometricsSDK.FlutterError(facialServiceLocator);
                    int i4 = 24 / 0;
                } else {
                    preSignupAnalyticsFlutterError = FacialBiometricsSDK.FlutterError(facialServiceLocator);
                }
                int i5 = ColorUtils + 5;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return preSignupAnalyticsFlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(SignupAnalytics.class), "signupAnalytics"), FacialServiceLocatorExtensionsKt.ColorUtils(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 19;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    FacialBiometricsSDK.ToggleMessageCompanion(facialServiceLocator);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SignupAnalytics signupAnalyticsToggleMessageCompanion = FacialBiometricsSDK.ToggleMessageCompanion(facialServiceLocator);
                int i4 = FlutterError + 111;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 28 / 0;
                }
                return signupAnalyticsToggleMessageCompanion;
            }
        }));
        facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(UserStatusAnalytics.class), "userStatusAnalytics"), FacialServiceLocatorExtensionsKt.ColorUtils(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 51;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    FacialBiometricsSDK.WakelockPlusApiCompanion(facialServiceLocator);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                UserStatusAnalytics userStatusAnalyticsWakelockPlusApiCompanion = FacialBiometricsSDK.WakelockPlusApiCompanion(facialServiceLocator);
                int i4 = ColorUtilsCompanion + 63;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return userStatusAnalyticsWakelockPlusApiCompanion;
            }
        }));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    public final FacialBiometricsSDK ColorUtilsCompanion(final FacialBiometricsConfig facialBiometricsConfig) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsConfig, "");
        ToggleMessage = FacialServiceLocatorExtensionsKt.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda14
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 121;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    FacialBiometricsSDK.IsEnabledMessage(facialBiometricsConfig, (FacialServiceLocator) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = FacialBiometricsSDK.IsEnabledMessage(facialBiometricsConfig, (FacialServiceLocator) obj);
                int i4 = IsEnabledMessage + 73;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        });
        IsEnabledMessageCompanion.clear();
        int i2 = Messages_gKt + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return this;
        }
        throw null;
    }

    public final FacialBiometricsSDK ColorUtilsCompanion(IAntifraudLoggerEvent iAntifraudLoggerEvent, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            ColorUtils = iAntifraudLoggerEvent;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        ColorUtils = iAntifraudLoggerEvent;
        if (iAntifraudLoggerEvent != null) {
            iAntifraudLoggerEvent.setFlow(str);
        }
        int i3 = Messages_gKt + 111;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return this;
        }
        throw null;
    }

    public final FacialBiometricsSDK ColorUtils(FacialBiometricsProcessor facialBiometricsProcessor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsProcessor, "");
            WakelockPlusApiCompanion = facialBiometricsProcessor;
            return this;
        }
        Intrinsics.checkNotNullParameter(facialBiometricsProcessor, "");
        WakelockPlusApiCompanion = facialBiometricsProcessor;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FacialBiometricsSDK FlutterError(FacialBiometricsInteractor.Listener listener) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(listener, "");
            ToggleMessageCompanion = listener;
            int i3 = 4 / 0;
        } else {
            Intrinsics.checkNotNullParameter(listener, "");
            ToggleMessageCompanion = listener;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 121;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        FeatureManagerImpl featureManagerImpl = new FeatureManagerImpl((RemoteConfig) objArr[0]);
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return featureManagerImpl;
        }
        throw null;
    }

    private static void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion.ColorUtilsCompanion();
        ToggleMessageCompanion = null;
        int i4 = WakelockPlusApiCompanioncodec2 + 9;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(FacialBiometricsSDK facialBiometricsSDK, Activity activity, FacialBiometricsAction facialBiometricsAction, String str, boolean z, String str2, boolean z2, int i) {
        boolean z3;
        boolean z4;
        int i2 = 2 % 2;
        String str3 = (i & 4) != 0 ? "" : str;
        if ((i & 8) != 0) {
            int i3 = Messages_gKt + 59;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            z3 = true;
        } else {
            z3 = z;
        }
        String str4 = (i & 32) != 0 ? "" : str2;
        if ((i & 64) != 0) {
            int i5 = WakelockPlusApiCompanioncodec2 + 67;
            int i6 = i5 % 128;
            Messages_gKt = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 97;
            WakelockPlusApiCompanioncodec2 = i8 % 128;
            int i9 = i8 % 2;
            z4 = true;
        } else {
            z4 = z2;
        }
        FlutterError(activity, facialBiometricsAction, str3, z3, str4, z4);
    }

    private static void FlutterError(Activity activity, FacialBiometricsAction facialBiometricsAction, String str, boolean z, String str2, boolean z2) {
        FacialBiometricsNetwork facialBiometricsNetwork;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(facialBiometricsAction, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        UserFlow userFlow = new UserFlow(str, null, null, facialBiometricsAction instanceof FacialBiometricsAction.Signup, 0L, 22, null);
        FacialServiceLocator facialServiceLocator = ToggleMessage;
        if (facialServiceLocator != null && (facialBiometricsNetwork = (FacialBiometricsNetwork) facialServiceLocator.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsNetwork.class), "networkConfig"))) != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 95;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            if (Intrinsics.areEqual(str, "-10000")) {
                facialBiometricsNetwork.IsEnabledMessage("pix-3");
                int i4 = WakelockPlusApiCompanioncodec2 + 95;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
            }
            facialBiometricsNetwork.IsEnabledMessageCompanion(str);
            facialBiometricsNetwork.IsEnabledMessage(z2);
            FacialBiometricsNetwork.ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -1033803738, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{facialBiometricsNetwork, str2}, 1033803739, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
        }
        StringBuilder sb = new StringBuilder("[startFacialBiometricFlow] userFlow: ");
        sb.append(userFlow);
        sb.append(" isLegacy: false");
        ColorUtilsCompanion(sb.toString());
        RecognitionRouterActivity.Companion_ companion_ = RecognitionRouterActivity.Companion_;
        RecognitionRouterActivity.Companion_.ColorUtils(activity, userFlow, z);
        int i6 = Messages_gKt + 103;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 50 / 0;
        }
    }

    public final FacialBiometricsSDK ColorUtils(final RemoteConfig remoteConfig) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FacialServiceLocator facialServiceLocator = ToggleMessage;
        if (facialServiceLocator != null) {
            facialServiceLocator.ColorUtilsCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FeatureManager.class), "featureManager"), LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK$$ExternalSyntheticLambda19
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 51;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 != 0) {
                        return (FeatureManager) FacialBiometricsSDK.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1531021112, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{remoteConfig}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -1531021111);
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }));
            int i4 = Messages_gKt + 57;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
        }
        return this;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        FacialServiceLocator facialServiceLocator = (FacialServiceLocator) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        RecognitionRouterRepository recognitionRouterRepositoryICustomTabsCallbackStub = ICustomTabsCallbackStub(facialServiceLocator);
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        return recognitionRouterRepositoryICustomTabsCallbackStub;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 117;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        WakelockPlusApiCompanion = null;
        if (i4 != 0) {
            int i5 = 33 / 0;
        }
        int i6 = i2 + 47;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        FacialServiceLocator facialServiceLocator = (FacialServiceLocator) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        SignupInteractor signupInteractorCoroutineDebuggingKt = CoroutineDebuggingKt(facialServiceLocator);
        int i4 = WakelockPlusApiCompanioncodec2 + 37;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return signupInteractorCoroutineDebuggingKt;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        Function1<Event, Unit> function1 = WakelockPlusApi;
        int i5 = i3 + 49;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return function1;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RemoteConfig remoteConfig = (RemoteConfig) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 11;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FeatureManager featureManager = (FeatureManager) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 938614088, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{remoteConfig}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -938614083);
        int i3 = WakelockPlusApiCompanioncodec2 + 75;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 11 / 0;
        }
        return featureManager;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -18737112, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{function1, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 18737114);
        int i4 = WakelockPlusApiCompanioncodec2 + 113;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public static void Messages_gKt() {
        int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError3 = BuildersKt$post$$inlined$request$5.FlutterError();
        IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -2084191580, iFlutterError, new Object[0], iFlutterError2, iFlutterError3, 2084191588);
    }

    public static FacialServiceLocator IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 123;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static FacialBiometricsProcessor ColorUtilsCompanion() {
        int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError3 = BuildersKt$post$$inlined$request$5.FlutterError();
        return (FacialBiometricsProcessor) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1614171277, iFlutterError, new Object[0], iFlutterError2, iFlutterError3, -1614171274);
    }

    public static Function1<Event, Unit> IsEnabledMessage() {
        int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError3 = BuildersKt$post$$inlined$request$5.FlutterError();
        return (Function1) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 279057986, iFlutterError, new Object[0], iFlutterError2, iFlutterError3, -279057982);
    }

    private static final UserStatusAnalytics ICustomTabsServiceDefault(FacialServiceLocator facialServiceLocator) {
        return (UserStatusAnalytics) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 391632074, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{facialServiceLocator}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -391632065);
    }

    private static final FacialBiometricsRepository WakelockPlusApiCompanioncodec2(FacialServiceLocator facialServiceLocator) {
        return (FacialBiometricsRepository) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1327324417, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{facialServiceLocator}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -1327324406);
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1157968172, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{function1, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -1157968166);
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -18737112, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{function1, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 18737114);
    }

    private static final FeatureManager IsEnabledMessageCompanion(RemoteConfig remoteConfig) {
        return (FeatureManager) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 938614088, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{remoteConfig}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -938614083);
    }

    public static /* synthetic */ Unit IsEnabledMessage(FacialBiometricsConfig facialBiometricsConfig, FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(facialBiometricsConfig, facialServiceLocator);
        int i4 = WakelockPlusApiCompanioncodec2 + 17;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 41 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ FacialBiometricsInteractor WakelockPlusApiCompanionExternalSyntheticLambda1(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsInteractor facialBiometricsInteractorWakelockPlusApiCodec = WakelockPlusApiCodec(facialServiceLocator);
        int i4 = WakelockPlusApiCompanioncodec2 + 113;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsInteractorWakelockPlusApiCodec;
    }

    public static /* synthetic */ SignupRepository WakelockPlusApiCompanionExternalSyntheticLambda0(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SignupRepository signupRepositoryArtificialStackFrames = ArtificialStackFrames(facialServiceLocator);
        int i4 = Messages_gKt + 23;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return signupRepositoryArtificialStackFrames;
        }
        throw null;
    }

    public static /* synthetic */ SignupAnalytics ToggleMessageCompanion(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SignupAnalytics signupAnalyticsICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(facialServiceLocator);
        int i4 = Messages_gKt + 63;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return signupAnalyticsICustomTabsCallback_Parcel;
    }

    public static /* synthetic */ Unit FlutterError(Event.GetUserStatusWithRetryForPending getUserStatusWithRetryForPending) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(getUserStatusWithRetryForPending);
        int i4 = Messages_gKt + 97;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ FacialBiometricsNetwork ColorUtils(FacialBiometricsConfig facialBiometricsConfig) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsNetwork facialBiometricsNetworkFlutterError = FlutterError(facialBiometricsConfig);
        int i4 = WakelockPlusApiCompanioncodec2 + 101;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsNetworkFlutterError;
    }

    public static /* synthetic */ UserStatusAnalytics WakelockPlusApiCompanion(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        UserStatusAnalytics userStatusAnalytics = (UserStatusAnalytics) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 391632074, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{facialServiceLocator}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -391632065);
        int i4 = Messages_gKt + 11;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return userStatusAnalytics;
    }

    public static /* synthetic */ FacialBiometricsLegacyInteractor Messages_gKt(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsLegacyInteractor facialBiometricsLegacyInteractorICustomTabsCallback = ICustomTabsCallback(facialServiceLocator);
        int i4 = WakelockPlusApiCompanioncodec2 + 93;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return facialBiometricsLegacyInteractorICustomTabsCallback;
        }
        throw null;
    }

    public static /* synthetic */ FacialBiometricsRepository ToggleMessage(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FacialBiometricsRepository facialBiometricsRepository = (FacialBiometricsRepository) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1327324417, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{facialServiceLocator}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -1327324406);
        int i3 = WakelockPlusApiCompanioncodec2 + 47;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return facialBiometricsRepository;
    }

    public static /* synthetic */ RecognitionRouterInteractor WakelockPlusApi(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        RecognitionRouterInteractor recognitionRouterInteractorICustomTabsCallbackDefault = ICustomTabsCallbackDefault(facialServiceLocator);
        int i4 = WakelockPlusApiCompanioncodec2 + 105;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return recognitionRouterInteractorICustomTabsCallbackDefault;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RecognitionRouterRepository IsEnabledMessage(FacialServiceLocator facialServiceLocator) {
        return (RecognitionRouterRepository) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 968408922, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{facialServiceLocator}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -968408912);
    }

    public static /* synthetic */ PreSignupAnalytics FlutterError(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        PreSignupAnalytics preSignupAnalytics_CREATION = _CREATION(facialServiceLocator);
        int i4 = WakelockPlusApiCompanioncodec2 + 97;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return preSignupAnalytics_CREATION;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PostUserActivityRemoteDataSource ColorUtils(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        PostUserActivityRemoteDataSource postUserActivityRemoteDataSourceICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(facialServiceLocator);
        int i4 = Messages_gKt + 85;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return postUserActivityRemoteDataSourceICustomTabsCallbackStubProxy;
        }
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 == 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1157968172, BuildersKt$post$$inlined$request$5.FlutterError(), objArr, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -1157968166);
            obj2.hashCode();
            throw null;
        }
        objArr[0] = function1;
        objArr[1] = obj;
        IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1157968172, BuildersKt$post$$inlined$request$5.FlutterError(), objArr, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -1157968166);
        int i3 = Messages_gKt + 89;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ RecognitionRouterAnalytics ColorUtilsCompanion(FacialServiceLocator facialServiceLocator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            _BOUNDARY(facialServiceLocator);
            throw null;
        }
        RecognitionRouterAnalytics recognitionRouterAnalytics_BOUNDARY = _BOUNDARY(facialServiceLocator);
        int i3 = Messages_gKt + 87;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return recognitionRouterAnalytics_BOUNDARY;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Event.GetUserStatus getUserStatus) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(getUserStatus);
        }
        ColorUtilsCompanion(getUserStatus);
        throw null;
    }

    public static /* synthetic */ SignupInteractor IsEnabledMessageCompanion(FacialServiceLocator facialServiceLocator) {
        return (SignupInteractor) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -503290392, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{facialServiceLocator}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), 503290399);
    }

    public static /* synthetic */ FacialBiometricsAnalytics ColorUtils(FacialServiceLocator facialServiceLocator, FacialBiometricsConfig facialBiometricsConfig) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsAnalytics facialBiometricsAnalyticsColorUtilsCompanion = ColorUtilsCompanion(facialServiceLocator, facialBiometricsConfig);
        int i4 = WakelockPlusApiCompanioncodec2 + 41;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return facialBiometricsAnalyticsColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
    }

    public static /* synthetic */ AppSchedulers FlutterError() {
        AppSchedulers appSchedulersToggleMessageCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            appSchedulersToggleMessageCompanion = ToggleMessageCompanion();
            int i3 = 55 / 0;
        } else {
            appSchedulersToggleMessageCompanion = ToggleMessageCompanion();
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 71;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return appSchedulersToggleMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi();
        int i4 = WakelockPlusApiCompanioncodec2 + 67;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ FeatureManager ColorUtilsCompanion(RemoteConfig remoteConfig) {
        return (FeatureManager) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1531021112, BuildersKt$post$$inlined$request$5.FlutterError(), new Object[]{remoteConfig}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), -1531021111);
    }
}
