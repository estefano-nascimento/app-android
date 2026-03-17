package br.com.xp.carteira.splash.presentation;

import android.content.Intent;
import android.net.Uri;
import br.com.xp.carteira.splash.domain.SplashContract;
import br.com.xp.carteira.splash.domain.model.IdTokenData;
import br.com.xp.carteira.splash.qualifiers.ShouldFinishForResultQualifier;
import br.com.xp.main.v2.main.data.AppInitTracker;
import br.com.xp.notificationdata.data.NotificationCache;
import br.com.xp.push.router.NotificationRouter;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.mobile.commons.cache.deeplink.DeeplinkCache;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import br.com.xpinc.mobile.commons.rasp.domain.RaspDetection;
import br.com.xpinc.mobile.commons.rasp.domain.model.RaspDetectionReport;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.auth.domain.CleanUserSession;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.mobile.commons.session.eventbus.Eventbus;
import br.com.xpinc.mobile.commons.session.eventbus.model.EventbusData;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.squareup.moshi.Moshi;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 |2\u00020\u0001:\u0001|B_\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0003\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u0019\u0010!\u001a\u00020\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J)\u0010%\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020#2\b\u0010\u0007\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0017H\u0016¢\u0006\u0004\b'\u0010\u0019J'\u0010+\u001a\u00020\u00172\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020)\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010(H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0017H\u0016¢\u0006\u0004\b-\u0010\u0019J\u000f\u0010.\u001a\u00020\u0017H\u0016¢\u0006\u0004\b.\u0010\u0019J\u000f\u0010/\u001a\u00020\u0017H\u0016¢\u0006\u0004\b/\u0010\u0019R\u0014\u00102\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00105\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010;\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010+\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b<\u0010:R\u0014\u0010>\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b;\u0010=R\u0014\u00109\u001a\u00020\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010<\u001a\u00020\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b>\u0010AR\u0014\u0010C\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u0010BR\u0014\u00103\u001a\u00020\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b8\u0010DR\u0014\u0010G\u001a\u00020E8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b+\u0010FR\u0018\u00106\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bC\u0010HR\u0018\u0010?\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b2\u0010JR\"\u0010L\u001a\u00020K8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010a\u001a\u00020`8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010h\u001a\u00020g8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010o\u001a\u00020n8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010v\u001a\u00020u8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{"}, d2 = {"Lbr/com/xp/carteira/splash/presentation/SplashPresenter;", "Lbr/com/xp/carteira/splash/domain/SplashContract$IPresenter;", "Lbr/com/xp/carteira/splash/domain/SplashContract$IView;", "p0", "Lbr/com/xp/carteira/splash/domain/SplashContract$IInteractor;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p5", "", "p6", "Lbr/com/xpinc/mobile/commons/cache/deeplink/DeeplinkCache;", "p7", "Lbr/com/xpinc/mobile/commons/session/auth/domain/CleanUserSession;", "p8", "Lbr/com/xp/main/v2/main/data/AppInitTracker;", "p9", "<init>", "(Lbr/com/xp/carteira/splash/domain/SplashContract$IView;Lbr/com/xp/carteira/splash/domain/SplashContract$IInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;ZLbr/com/xpinc/mobile/commons/cache/deeplink/DeeplinkCache;Lbr/com/xpinc/mobile/commons/session/auth/domain/CleanUserSession;Lbr/com/xp/main/v2/main/data/AppInitTracker;)V", "", "attachView", "()V", "validateRemoteConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/mobile/commons/rasp/domain/model/RaspDetectionReport;", "startRaspCheck", "(Lbr/com/xpinc/mobile/commons/rasp/domain/model/RaspDetectionReport;)V", "verifySavedAccountsToLogin", "Landroid/os/Bundle;", "verifyIntentData", "(Landroid/os/Bundle;)V", "", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "listenEventbusChannelFlutter", "", "", "", "IsEnabledMessage", "(Ljava/util/Map;)V", "clearOldLoginData", "trackAppInitialization", "detachView", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xp/carteira/splash/domain/SplashContract$IView;", "FlutterError", "WakelockPlusApiCompanion", "Lbr/com/xp/carteira/splash/domain/SplashContract$IInteractor;", "IsEnabledMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ColorUtils", "Messages_gKt", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "WakelockPlusApi", "ArtificialStackFrames", "Z", "Lbr/com/xpinc/mobile/commons/cache/deeplink/DeeplinkCache;", "Lbr/com/xpinc/mobile/commons/session/auth/domain/CleanUserSession;", "ToggleMessage", "Lbr/com/xp/main/v2/main/data/AppInitTracker;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "WakelockPlusApiCompanioncodec2", "Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "Lbr/com/xp/notificationdata/data/NotificationCache;", "notificationCache", "Lbr/com/xp/notificationdata/data/NotificationCache;", "getNotificationCache", "()Lbr/com/xp/notificationdata/data/NotificationCache;", "setNotificationCache", "(Lbr/com/xp/notificationdata/data/NotificationCache;)V", "Lbr/com/xpinc/mobile/commons/rasp/domain/RaspDetection;", "raspDetection", "Lbr/com/xpinc/mobile/commons/rasp/domain/RaspDetection;", "getRaspDetection", "()Lbr/com/xpinc/mobile/commons/rasp/domain/RaspDetection;", "setRaspDetection", "(Lbr/com/xpinc/mobile/commons/rasp/domain/RaspDetection;)V", "Lbr/com/xp/push/router/NotificationRouter;", "notificationRouter", "Lbr/com/xp/push/router/NotificationRouter;", "getNotificationRouter", "()Lbr/com/xp/push/router/NotificationRouter;", "setNotificationRouter", "(Lbr/com/xp/push/router/NotificationRouter;)V", "Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;", "eventbus", "Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;", "getEventbus", "()Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;", "setEventbus", "(Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;)V", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "logger", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "getLogger", "()Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "setLogger", "(Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;)V", "Lcom/squareup/moshi/Moshi;", "moshi", "Lcom/squareup/moshi/Moshi;", "getMoshi", "()Lcom/squareup/moshi/Moshi;", "setMoshi", "(Lcom/squareup/moshi/Moshi;)V", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "selectedFlavor", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "getSelectedFlavor", "()Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "setSelectedFlavor", "(Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SplashPresenter implements SplashContract.IPresenter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ICustomTabsCallback = 1;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private static int _CREATION;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final boolean Messages_gKt;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AppInitTracker WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CustomerCache WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Customer ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CleanUserSession ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private String WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final DeeplinkCache ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final SplashContract.IInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final IReporter ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final SplashContract.IView FlutterError;

    @Inject
    public Eventbus eventbus;

    @Inject
    public Logger logger;

    @Inject
    public Moshi moshi;

    @Inject
    public NotificationCache notificationCache;

    @Inject
    public NotificationRouter notificationRouter;

    @Inject
    public RaspDetection raspDetection;

    @Inject
    public SelectedFlavor selectedFlavor;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i) | i3);
        int i8 = ~((~i3) | i6);
        int i9 = i8 | i7;
        int i10 = i8 | (~((~i6) | i3));
        int i11 = i3 + i6 + i4 + (762724209 * i2) + (1201824936 * i5);
        int i12 = i11 * i11;
        int i13 = ((-126223985) * i3) + 43253760 + (1339426419 * i6) + ((-1465650404) * i7) + (1465650404 * i9) + (1414658446 * i10) + ((-1540882432) * i4) + (1302855680 * i2) + (1514143744 * i5) + (1905524736 * i12);
        int i14 = ((i3 * 162561953) - 555857873) + (i6 * 162559997) + (i7 * 1956) + (i9 * (-1956)) + (i10 * 978) + (i4 * 162560975) + (i2 * 701011807) + (i5 * 237771736) + (i12 * (-223608832));
        switch (i13 + (i14 * i14 * 703332352)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i15 = 2 % 2;
                int i16 = WakelockPlusApiCodec + 77;
                WakelockPlusApiCompanioncodec2 = i16 % 128;
                int i17 = i16 % 2;
                Intrinsics.checkNotNullParameter(function1, "");
                function1.invoke(obj);
                int i18 = WakelockPlusApiCompanioncodec2 + 63;
                WakelockPlusApiCodec = i18 % 128;
                int i19 = i18 % 2;
                return null;
            case 3:
                SplashPresenter splashPresenter = (SplashPresenter) objArr[0];
                RaspDetectionReport raspDetectionReport = (RaspDetectionReport) objArr[1];
                int i20 = 2 % 2;
                int i21 = WakelockPlusApiCompanioncodec2 + 33;
                WakelockPlusApiCodec = i21 % 128;
                int i22 = i21 % 2;
                Intrinsics.checkNotNullParameter(raspDetectionReport, "");
                if (!(!splashPresenter.getRaspDetection().ColorUtilsCompanion(raspDetectionReport))) {
                    splashPresenter.FlutterError.finishVerification();
                }
                int i23 = WakelockPlusApiCodec + 19;
                WakelockPlusApiCompanioncodec2 = i23 % 128;
                int i24 = i23 % 2;
                return null;
            case 4:
                Function1 function12 = (Function1) objArr[0];
                Object obj2 = objArr[1];
                int i25 = 2 % 2;
                int i26 = WakelockPlusApiCodec + 81;
                WakelockPlusApiCompanioncodec2 = i26 % 128;
                int i27 = i26 % 2;
                Intrinsics.checkNotNullParameter(function12, "");
                function12.invoke(obj2);
                int i28 = WakelockPlusApiCodec + 93;
                WakelockPlusApiCompanioncodec2 = i28 % 128;
                int i29 = i28 % 2;
                return null;
            case 5:
                return IsEnabledMessageCompanion(objArr);
            case 6:
                return FlutterError(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    @Inject
    public SplashPresenter(SplashContract.IView iView, SplashContract.IInteractor iInteractor, IReporter iReporter, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, CustomerCache customerCache, @ShouldFinishForResultQualifier boolean z, DeeplinkCache deeplinkCache, CleanUserSession cleanUserSession, AppInitTracker appInitTracker) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(deeplinkCache, "");
        Intrinsics.checkNotNullParameter(cleanUserSession, "");
        Intrinsics.checkNotNullParameter(appInitTracker, "");
        this.FlutterError = iView;
        this.IsEnabledMessageCompanion = iInteractor;
        this.ColorUtils = iReporter;
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.WakelockPlusApi = customerCache;
        this.Messages_gKt = z;
        this.ToggleMessageCompanion = deeplinkCache;
        this.ToggleMessage = cleanUserSession;
        this.WakelockPlusApiCompanion = appInitTracker;
        this.WakelockPlusApiCompanioncodec2 = new CompositeDisposable();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SplashPresenter(SplashContract.IView iView, SplashContract.IInteractor iInteractor, IReporter iReporter, Scheduler scheduler, Scheduler scheduler2, CustomerCache customerCache, boolean z, DeeplinkCache deeplinkCache, CleanUserSession cleanUserSession, AppInitTracker appInitTracker, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z2;
        if ((i & 64) != 0) {
            int i2 = WakelockPlusApiCodec + 113;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = 2 % 2;
            z2 = i2 % 2 != 0;
        } else {
            z2 = z;
        }
        this(iView, iInteractor, iReporter, scheduler, scheduler2, customerCache, z2, deeplinkCache, cleanUserSession, appInitTracker);
    }

    public static final /* synthetic */ SplashContract.IInteractor access$getInteractor$p(SplashPresenter splashPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 91;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        SplashContract.IInteractor iInteractor = splashPresenter.IsEnabledMessageCompanion;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 75;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return iInteractor;
    }

    public final NotificationCache getNotificationCache() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 117;
        WakelockPlusApiCodec = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        NotificationCache notificationCache = this.notificationCache;
        if (notificationCache == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 117;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return notificationCache;
    }

    public final RaspDetection getRaspDetection() {
        int i = 2 % 2;
        RaspDetection raspDetection = this.raspDetection;
        if (raspDetection != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 75;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 / 0;
            }
            return raspDetection;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = WakelockPlusApiCodec + 113;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final NotificationRouter getNotificationRouter() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 47;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        NotificationRouter notificationRouter = this.notificationRouter;
        if (notificationRouter != null) {
            int i4 = i3 + 47;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            return notificationRouter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i6 = WakelockPlusApiCodec + 3;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    public final Eventbus getEventbus() {
        int i = 2 % 2;
        Eventbus eventbus = this.eventbus;
        if (eventbus != null) {
            int i2 = WakelockPlusApiCodec + 81;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            return eventbus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xp.carteira.splash.presentation.SplashPresenter.WakelockPlusApiCodec + 73;
        br.com.xp.carteira.splash.presentation.SplashPresenter.WakelockPlusApiCompanioncodec2 = r1 % 128;
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if ((r1 % 2) != 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        r0.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.commons.monitor.log.logger.Logger getLogger() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.splash.presentation.SplashPresenter.WakelockPlusApiCodec
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xp.carteira.splash.presentation.SplashPresenter.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xpinc.mobile.commons.monitor.log.logger.Logger r1 = r3.logger
            r2 = 9
            int r2 = r2 / 0
            if (r1 == 0) goto L1c
            goto L1b
        L17:
            br.com.xpinc.mobile.commons.monitor.log.logger.Logger r1 = r3.logger
            if (r1 == 0) goto L1c
        L1b:
            return r1
        L1c:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xp.carteira.splash.presentation.SplashPresenter.WakelockPlusApiCodec
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xp.carteira.splash.presentation.SplashPresenter.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            r0 = 0
            if (r1 != 0) goto L2e
            return r0
        L2e:
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.presentation.SplashPresenter.getLogger():br.com.xpinc.mobile.commons.monitor.log.logger.Logger");
    }

    public final Moshi getMoshi() {
        int i = 2 % 2;
        Moshi moshi = this.moshi;
        if (moshi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 79;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 51;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            return moshi;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xp.carteira.splash.presentation.SplashPresenter.WakelockPlusApiCodec + 81;
        br.com.xp.carteira.splash.presentation.SplashPresenter.WakelockPlusApiCompanioncodec2 = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.commons.flavor.SelectedFlavor getSelectedFlavor() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.splash.presentation.SplashPresenter.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xp.carteira.splash.presentation.SplashPresenter.WakelockPlusApiCodec = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xpinc.mobile.commons.flavor.SelectedFlavor r1 = r3.selectedFlavor
            r2 = 78
            int r2 = r2 / 0
            if (r1 == 0) goto L1c
            goto L1b
        L17:
            br.com.xpinc.mobile.commons.flavor.SelectedFlavor r1 = r3.selectedFlavor
            if (r1 == 0) goto L1c
        L1b:
            return r1
        L1c:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xp.carteira.splash.presentation.SplashPresenter.WakelockPlusApiCodec
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xp.carteira.splash.presentation.SplashPresenter.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.presentation.SplashPresenter.getSelectedFlavor():br.com.xpinc.mobile.commons.flavor.SelectedFlavor");
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        this.ToggleMessage.FlutterError();
        CompositeDisposable compositeDisposable = this.WakelockPlusApiCompanioncodec2;
        Flowable<String> flowableSubscribeOn = this.IsEnabledMessageCompanion.getUserIp().observeOn(this.ColorUtilsCompanion).subscribeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 45;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$Q2SpaLj2ETZY3GDBHQ4n6FmOEoY = SplashPresenter.$r8$lambda$Q2SpaLj2ETZY3GDBHQ4n6FmOEoY(this.IsEnabledMessageCompanion, (String) obj);
                int i5 = ColorUtilsCompanion + 3;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 25 / 0;
                }
                return unit$r8$lambda$Q2SpaLj2ETZY3GDBHQ4n6FmOEoY;
            }
        };
        Consumer<? super String> consumer = new Consumer() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    SplashPresenter.$r8$lambda$r8qLWoUmkhsjFK_VT39MurPKzG4(function1, obj);
                    int i4 = 39 / 0;
                } else {
                    SplashPresenter.$r8$lambda$r8qLWoUmkhsjFK_VT39MurPKzG4(function1, obj);
                }
                int i5 = IsEnabledMessage + 63;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$3UlHPwYe9fn1HvqEZF9gXuwp92s = SplashPresenter.$r8$lambda$3UlHPwYe9fn1HvqEZF9gXuwp92s(this.IsEnabledMessage, (Throwable) obj);
                int i5 = FlutterError + 13;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 10 / 0;
                }
                return unit$r8$lambda$3UlHPwYe9fn1HvqEZF9gXuwp92s;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda18
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SplashPresenter.$r8$lambda$xa7h2pUWJxYiXENJDWs44Rr_sYk(function12, obj);
                int i5 = FlutterError + 65;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 121;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(SplashPresenter splashPresenter, String str) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(splashPresenter, "");
            SplashContract.IInteractor iInteractor = splashPresenter.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(str);
            iInteractor.saveUserIP(str);
            unit = Unit.INSTANCE;
            int i3 = 94 / 0;
        } else {
            Intrinsics.checkNotNullParameter(splashPresenter, "");
            SplashContract.IInteractor iInteractor2 = splashPresenter.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(str);
            iInteractor2.saveUserIP(str);
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 105;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 3;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 95;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(SplashPresenter splashPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(splashPresenter, "");
            IReporter iReporter = splashPresenter.ColorUtils;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(splashPresenter, "");
        IReporter iReporter2 = splashPresenter.ColorUtils;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xp.carteira.splash.presentation.SplashPresenter$validateRemoteConfig$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lio/reactivex/Completable;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SplashPresenter.kt", FlutterError = "br.com.xp.carteira.splash.presentation.SplashPresenter$validateRemoteConfig$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Completable>, Object> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        int ColorUtilsCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = 2 % 2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ColorUtilsCompanion != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = IsEnabledMessage + 53;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ResultKt.throwOnFailure(obj);
            SplashPresenter splashPresenter = SplashPresenter.this;
            if (i3 == 0) {
                SplashPresenter.access$getInteractor$p(splashPresenter).validateConfigStale();
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            Completable completableValidateConfigStale = SplashPresenter.access$getInteractor$p(splashPresenter).validateConfigStale();
            int i4 = IsEnabledMessage + 73;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return completableValidateConfigStale;
        }

        private Object ColorUtils(CoroutineScope coroutineScope, Continuation<? super Completable> continuation) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 111;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Object objInvokeSuspend = ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            int i4 = FlutterError + 7;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return objInvokeSuspend;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Completable> continuation) {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils = ColorUtils(coroutineScope, continuation);
            int i4 = IsEnabledMessage + 63;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return objColorUtils;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int i = 2 % 2;
            AnonymousClass2 anonymousClass2 = SplashPresenter.this.new AnonymousClass2(continuation);
            int i2 = IsEnabledMessage + 97;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 82 / 0;
            }
            return anonymousClass2;
        }

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IPresenter
    public final Object validateRemoteConfig(Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        Object objFlutterError = TimeoutKt.FlutterError(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, new AnonymousClass2(null), continuation);
        if (objFlutterError != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        int i2 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 6 / 0;
        }
        return objFlutterError;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final SplashPresenter splashPresenter = (SplashPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        CompositeDisposable compositeDisposable = splashPresenter.WakelockPlusApiCompanioncodec2;
        Flowable<Pair<Boolean, Customer>> flowableVerifySavedCustomersInSharedPrefs = splashPresenter.IsEnabledMessageCompanion.verifySavedCustomersInSharedPrefs();
        if (splashPresenter.IsEnabledMessageCompanion.isFirstOpen()) {
            int i4 = WakelockPlusApiCompanioncodec2 + 93;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            flowableVerifySavedCustomersInSharedPrefs = flowableVerifySavedCustomersInSharedPrefs.delay(3L, TimeUnit.SECONDS, splashPresenter.IsEnabledMessage);
        }
        Flowable<Pair<Boolean, Customer>> flowableDoOnComplete = flowableVerifySavedCustomersInSharedPrefs.observeOn(splashPresenter.ColorUtilsCompanion).subscribeOn(splashPresenter.IsEnabledMessage).doOnComplete(new Action() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda19
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 5;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                SplashPresenter.$r8$lambda$GGwc8nORlP4M3DhPowzT3SsvkTc(this.IsEnabledMessageCompanion);
                int i9 = IsEnabledMessage + 95;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda20
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 109;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    SplashPresenter.$r8$lambda$7sFkqqX8MzWRVoPReXgJP5hRCxI(this.IsEnabledMessage, (Pair) obj);
                    throw null;
                }
                Unit unit$r8$lambda$7sFkqqX8MzWRVoPReXgJP5hRCxI = SplashPresenter.$r8$lambda$7sFkqqX8MzWRVoPReXgJP5hRCxI(this.IsEnabledMessage, (Pair) obj);
                int i8 = IsEnabledMessageCompanion + 5;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 28 / 0;
                }
                return unit$r8$lambda$7sFkqqX8MzWRVoPReXgJP5hRCxI;
            }
        };
        Consumer<? super Pair<Boolean, Customer>> consumer = new Consumer() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda21
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 27;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    SplashPresenter.m98$r8$lambda$HyWWQE2nLhWFcFHI_C4MNZeQ_I(function1, obj);
                    throw null;
                }
                SplashPresenter.m98$r8$lambda$HyWWQE2nLhWFcFHI_C4MNZeQ_I(function1, obj);
                int i8 = IsEnabledMessage + 75;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 119;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unitM94$r8$lambda$25F45CrHkLdjPz0JbhGaZfaK6o = SplashPresenter.m94$r8$lambda$25F45CrHkLdjPz0JbhGaZfaK6o(this.FlutterError, (Throwable) obj);
                int i9 = ColorUtilsCompanion + 113;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 3 / 0;
                }
                return unitM94$r8$lambda$25F45CrHkLdjPz0JbhGaZfaK6o;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableDoOnComplete.subscribe(consumer, new Consumer() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda23
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 19;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                SplashPresenter.$r8$lambda$YRuW8zVxfIUkGFUv08Y8n4at6EI(function12, obj);
                if (i8 == 0) {
                    int i9 = 75 / 0;
                }
            }
        }));
        int i6 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCodec = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 56 / 0;
        }
        return null;
    }

    private static final void IsEnabledMessage(SplashPresenter splashPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(splashPresenter, "");
        splashPresenter.IsEnabledMessageCompanion.setFirstOpen();
        int i4 = WakelockPlusApiCodec + 13;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 85;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 49;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit ColorUtils(SplashPresenter splashPresenter, Pair pair) {
        String str;
        Uri uri;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 81;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(splashPresenter, "");
        if (((Boolean) pair.getFirst()).booleanValue()) {
            int i4 = WakelockPlusApiCompanioncodec2 + 35;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            Customer customer = (Customer) pair.getSecond();
            splashPresenter.ArtificialStackFrames = customer;
            splashPresenter.FlutterError.goToLogin(customer, splashPresenter.Messages_gKt);
        } else {
            splashPresenter.FlutterError.goToLogin(splashPresenter.ArtificialStackFrames, splashPresenter.Messages_gKt);
        }
        if (KotlinExtensionsKt.ColorUtilsCompanion(splashPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0) && (str = splashPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0) != null && (uri = Uri.parse(str)) != null) {
            int i6 = WakelockPlusApiCompanioncodec2 + 113;
            WakelockPlusApiCodec = i6 % 128;
            int i7 = i6 % 2;
            splashPresenter.FlutterError.goToPushContent(uri);
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 12 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit Messages_gKt(SplashPresenter splashPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(splashPresenter, "");
            IReporter iReporter = splashPresenter.ColorUtils;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(splashPresenter, "");
        IReporter iReporter2 = splashPresenter.ColorUtils;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // br.com.xp.carteira.splash.domain.SplashContract.IPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void verifyIntentData(android.os.Bundle r11) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.presentation.SplashPresenter.verifyIntentData(android.os.Bundle):void");
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IPresenter
    public final void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 31;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        if (p0 == 2) {
            int i5 = i2 + 47;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            this.FlutterError.goToLogin(this.ArtificialStackFrames, this.Messages_gKt);
            this.FlutterError.finishVerification();
            return;
        }
        if (p1 != -1) {
            this.FlutterError.finishVerification();
        } else if (p0 == 1) {
            FlutterError(new Object[]{this}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -435953300, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 435953306);
        }
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 45;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 97;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(SplashPresenter splashPresenter, EventbusData eventbusData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(splashPresenter, "");
        if (!Intrinsics.areEqual(String.valueOf(eventbusData.getValue()), splashPresenter.IsEnabledMessageCompanion.getLastEvent())) {
            int i4 = WakelockPlusApiCodec + 111;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            if (i4 % 2 != 0) {
                splashPresenter.IsEnabledMessageCompanion.setLastEvent(String.valueOf(eventbusData.getValue()));
                splashPresenter.IsEnabledMessage((Map<String, ? extends Object>) eventbusData.getValue());
                splashPresenter.FlutterError.goToHome();
                int i5 = 84 / 0;
            } else {
                splashPresenter.IsEnabledMessageCompanion.setLastEvent(String.valueOf(eventbusData.getValue()));
                splashPresenter.IsEnabledMessage((Map<String, ? extends Object>) eventbusData.getValue());
                splashPresenter.FlutterError.goToHome();
            }
            int i6 = WakelockPlusApiCompanioncodec2 + 17;
            WakelockPlusApiCodec = i6 % 128;
            int i7 = i6 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 123;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 103;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(SplashPresenter splashPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(splashPresenter, "");
            IReporter iReporter = splashPresenter.ColorUtils;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(splashPresenter, "");
        IReporter iReporter2 = splashPresenter.ColorUtils;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(SplashPresenter splashPresenter, EventbusData eventbusData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 27;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(splashPresenter, "");
        if (!Intrinsics.areEqual(String.valueOf(eventbusData.getValue()), splashPresenter.IsEnabledMessageCompanion.getLastEvent())) {
            int i4 = WakelockPlusApiCompanioncodec2 + 13;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 == 0) {
                splashPresenter.IsEnabledMessageCompanion.setLastEvent(String.valueOf(eventbusData.getValue()));
                splashPresenter.IsEnabledMessage((Map<String, ? extends Object>) eventbusData.getValue());
                splashPresenter.FlutterError.goToHome();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            splashPresenter.IsEnabledMessageCompanion.setLastEvent(String.valueOf(eventbusData.getValue()));
            splashPresenter.IsEnabledMessage((Map<String, ? extends Object>) eventbusData.getValue());
            splashPresenter.FlutterError.goToHome();
        }
        return Unit.INSTANCE;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 81 / 0;
        }
    }

    private static final Unit FlutterError(SplashPresenter splashPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(splashPresenter, "");
        IReporter iReporter = splashPresenter.ColorUtils;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 3;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return unit;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 55;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 0 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SplashPresenter splashPresenter = (SplashPresenter) objArr[0];
        EventbusData eventbusData = (EventbusData) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        WakelockPlusApiCodec = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(splashPresenter, "");
            Intrinsics.areEqual(String.valueOf(eventbusData.getValue()), splashPresenter.IsEnabledMessageCompanion.getLastEvent());
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(splashPresenter, "");
        if (!Intrinsics.areEqual(String.valueOf(eventbusData.getValue()), splashPresenter.IsEnabledMessageCompanion.getLastEvent())) {
            int i3 = WakelockPlusApiCompanioncodec2 + 9;
            WakelockPlusApiCodec = i3 % 128;
            if (i3 % 2 == 0) {
                splashPresenter.IsEnabledMessageCompanion.setLastEvent(String.valueOf(eventbusData.getValue()));
                splashPresenter.IsEnabledMessage((Map<String, ? extends Object>) eventbusData.getValue());
                splashPresenter.FlutterError.finishVerification();
                obj.hashCode();
                throw null;
            }
            splashPresenter.IsEnabledMessageCompanion.setLastEvent(String.valueOf(eventbusData.getValue()));
            splashPresenter.IsEnabledMessage((Map<String, ? extends Object>) eventbusData.getValue());
            splashPresenter.FlutterError.finishVerification();
        }
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(SplashPresenter splashPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(splashPresenter, "");
            IReporter iReporter = splashPresenter.ColorUtils;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(splashPresenter, "");
        IReporter iReporter2 = splashPresenter.ColorUtils;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        int i3 = 43 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(SplashPresenter splashPresenter, EventbusData eventbusData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(splashPresenter, "");
        Map<String, Object> value = eventbusData.getValue();
        Object obj = null;
        if (!(!Intrinsics.areEqual((value != null ? value.get("finish") : null) instanceof Boolean ? (Boolean) r4 : null, Boolean.TRUE))) {
            int i2 = WakelockPlusApiCompanioncodec2 + 119;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            splashPresenter.FlutterError.goToLogin(splashPresenter.ArtificialStackFrames, splashPresenter.Messages_gKt);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 103;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(SplashPresenter splashPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 3;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(splashPresenter, "");
        IReporter iReporter = splashPresenter.ColorUtils;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 57;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IPresenter
    public final void listenEventbusChannelFlutter() {
        int i = 2 % 2;
        Observable<EventbusData> observableObserveOn = getEventbus().IsEnabledMessage("go_to_onboarding").subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda24
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit$r8$lambda$Bu_rEVBbgJuFPDO5g958ArCSy9k;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 49;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unit$r8$lambda$Bu_rEVBbgJuFPDO5g958ArCSy9k = SplashPresenter.$r8$lambda$Bu_rEVBbgJuFPDO5g958ArCSy9k(this.FlutterError, (EventbusData) obj);
                    int i4 = 76 / 0;
                } else {
                    unit$r8$lambda$Bu_rEVBbgJuFPDO5g958ArCSy9k = SplashPresenter.$r8$lambda$Bu_rEVBbgJuFPDO5g958ArCSy9k(this.FlutterError, (EventbusData) obj);
                }
                int i5 = ColorUtilsCompanion + 91;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$Bu_rEVBbgJuFPDO5g958ArCSy9k;
            }
        };
        Consumer<? super EventbusData> consumer = new Consumer() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SplashPresenter.m97$r8$lambda$FkHobCITlmlwOOc4BSe_JJ7aA(function1, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit$r8$lambda$ZCgen8A5JOyf3JHoBcakL601Yjo;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    unit$r8$lambda$ZCgen8A5JOyf3JHoBcakL601Yjo = SplashPresenter.$r8$lambda$ZCgen8A5JOyf3JHoBcakL601Yjo(this.ColorUtils, (Throwable) obj);
                    int i4 = 72 / 0;
                } else {
                    unit$r8$lambda$ZCgen8A5JOyf3JHoBcakL601Yjo = SplashPresenter.$r8$lambda$ZCgen8A5JOyf3JHoBcakL601Yjo(this.ColorUtils, (Throwable) obj);
                }
                int i5 = FlutterError + 61;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit$r8$lambda$ZCgen8A5JOyf3JHoBcakL601Yjo;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda9
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SplashPresenter.m99$r8$lambda$UGDCJGOPIYqtshq6AsHHaXneSE(function12, obj);
                int i5 = IsEnabledMessageCompanion + 25;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 69 / 0;
                }
            }
        }));
        Observable<EventbusData> observableObserveOn2 = getEventbus().IsEnabledMessage("activation_onboarding_completed").subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        final Function1 function13 = new Function1() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    SplashPresenter.m100$r8$lambda$WZrWRFx7_KLKpl6iv6JLl7dYoY(this.IsEnabledMessage, (EventbusData) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitM100$r8$lambda$WZrWRFx7_KLKpl6iv6JLl7dYoY = SplashPresenter.m100$r8$lambda$WZrWRFx7_KLKpl6iv6JLl7dYoY(this.IsEnabledMessage, (EventbusData) obj);
                int i4 = ColorUtilsCompanion + 53;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 93 / 0;
                }
                return unitM100$r8$lambda$WZrWRFx7_KLKpl6iv6JLl7dYoY;
            }
        };
        Consumer<? super EventbusData> consumer2 = new Consumer() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda12
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 15;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SplashPresenter.m95$r8$lambda$6fi9fM0jLxt579oqNz1dmBGFOE(function13, obj);
                if (i4 == 0) {
                    int i5 = 38 / 0;
                }
            }
        };
        final Function1 function14 = new Function1() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM96$r8$lambda$70cKDdSRqQE3nMiIdcoU8Ol2xo = SplashPresenter.m96$r8$lambda$70cKDdSRqQE3nMiIdcoU8Ol2xo(this.IsEnabledMessage, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 61;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitM96$r8$lambda$70cKDdSRqQE3nMiIdcoU8Ol2xo;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(observableObserveOn2.subscribe(consumer2, new Consumer() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 105;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SplashPresenter.$r8$lambda$49emv87ct7DNsry9g5ISb7jStRs(function14, obj);
                int i5 = ColorUtilsCompanion + 97;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        Observable<EventbusData> observableObserveOn3 = getEventbus().IsEnabledMessage("setup_sdk_manager").subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        final Function1 function15 = new Function1() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda15
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM101$r8$lambda$bY3jL1qQ07PZayO2anf0ghv27c = SplashPresenter.m101$r8$lambda$bY3jL1qQ07PZayO2anf0ghv27c(this.IsEnabledMessage, (EventbusData) obj);
                int i5 = IsEnabledMessageCompanion + 103;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitM101$r8$lambda$bY3jL1qQ07PZayO2anf0ghv27c;
            }
        };
        Consumer<? super EventbusData> consumer3 = new Consumer() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda16
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SplashPresenter.$r8$lambda$OwYEjginjBaOVsKA4Yu1l3aGD2Q(function15, obj);
                int i5 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function16 = new Function1() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 125;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    SplashPresenter.$r8$lambda$CuOCbOfHtUmQ3_Byng5wmM4Xum0(this.IsEnabledMessageCompanion, (Throwable) obj);
                    throw null;
                }
                Unit unit$r8$lambda$CuOCbOfHtUmQ3_Byng5wmM4Xum0 = SplashPresenter.$r8$lambda$CuOCbOfHtUmQ3_Byng5wmM4Xum0(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i4 = FlutterError + 113;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return unit$r8$lambda$CuOCbOfHtUmQ3_Byng5wmM4Xum0;
                }
                throw null;
            }
        };
        this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(observableObserveOn3.subscribe(consumer3, new Consumer() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    SplashPresenter.$r8$lambda$GLyFAjxnoUjBfIB8vlglAMa0XNM(function16, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SplashPresenter.$r8$lambda$GLyFAjxnoUjBfIB8vlglAMa0XNM(function16, obj);
                int i4 = ColorUtils + 31;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        }));
        Observable<EventbusData> observableObserveOn4 = getEventbus().IsEnabledMessage("waiting_room_event_completed").subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        final Function1 function17 = new Function1() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 109;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    SplashPresenter.$r8$lambda$ua_P_pMB7M_3VwdrNHkgKQdwj3k(this.ColorUtils, (EventbusData) obj);
                    throw null;
                }
                Unit unit$r8$lambda$ua_P_pMB7M_3VwdrNHkgKQdwj3k = SplashPresenter.$r8$lambda$ua_P_pMB7M_3VwdrNHkgKQdwj3k(this.ColorUtils, (EventbusData) obj);
                int i4 = ColorUtilsCompanion + 21;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unit$r8$lambda$ua_P_pMB7M_3VwdrNHkgKQdwj3k;
            }
        };
        Consumer<? super EventbusData> consumer4 = new Consumer() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SplashPresenter.$r8$lambda$8q2v2zMbvYPaYp169RSEHRSl1KM(function17, obj);
                int i5 = IsEnabledMessageCompanion + 55;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 40 / 0;
                }
            }
        };
        final Function1 function18 = new Function1() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 3;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM93$r8$lambda$1rnLY7z0wX_Z1q5pdWOr_rC5Ac = SplashPresenter.m93$r8$lambda$1rnLY7z0wX_Z1q5pdWOr_rC5Ac(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = FlutterError + 89;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitM93$r8$lambda$1rnLY7z0wX_Z1q5pdWOr_rC5Ac;
            }
        };
        this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(observableObserveOn4.subscribe(consumer4, new Consumer() { // from class: br.com.xp.carteira.splash.presentation.SplashPresenter$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 45;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SplashPresenter.$r8$lambda$1PkoEmToYPAqcRSGEQI8m9Ppu0U(function18, obj);
                int i5 = IsEnabledMessageCompanion + 77;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessage(Map<String, ? extends Object> p0) {
        Object obj;
        String str;
        String str2;
        String givenName;
        String givenName2;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApi.ToggleMessageCompanion();
        IdTokenData idTokenData = this.IsEnabledMessageCompanion.getLastLoggedUser().getIdTokenData(getMoshi(), getSelectedFlavor().IsEnabledMessage());
        String strColorUtils = getSelectedFlavor().IsEnabledMessage().ColorUtils();
        Object obj2 = null;
        if (p0 != null) {
            int i4 = WakelockPlusApiCompanioncodec2 + 111;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 == 0) {
                p0.get(Constants.IDENTIFIER);
                obj2.hashCode();
                throw null;
            }
            obj = p0.get(Constants.IDENTIFIER);
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            int i5 = WakelockPlusApiCompanioncodec2 + 57;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
            str = (String) obj;
        } else {
            str = null;
        }
        if (str == null) {
            int i7 = WakelockPlusApiCodec + 1;
            WakelockPlusApiCompanioncodec2 = i7 % 128;
            if (i7 % 2 != 0) {
                obj2.hashCode();
                throw null;
            }
            str2 = "";
        } else {
            str2 = str;
        }
        Customer customer = new Customer(strColorUtils, str2, (idTokenData == null || (givenName2 = idTokenData.getGivenName()) == null) ? "" : givenName2, getSelectedFlavor().IsEnabledMessage() != Flavor.WakelockPlusApi ? 0 : 1, 0, null, null, null, null, 0, false, false, null, null, 0, null, null, null, false, false, null, null, null, null, null, null, null, 134217712, null);
        CustomerCache customerCache = this.WakelockPlusApi;
        if (idTokenData == null || (givenName = idTokenData.getGivenName()) == null) {
            givenName = "";
        }
        customerCache.ColorUtilsCompanion(givenName);
        this.WakelockPlusApi.FlutterError(customer);
        int i8 = WakelockPlusApiCompanioncodec2 + 21;
        WakelockPlusApiCodec = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 8 / 0;
        }
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IPresenter
    public final void clearOldLoginData() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.clearOldLoginData();
            return;
        }
        this.IsEnabledMessageCompanion.clearOldLoginData();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IPresenter
    public final void trackAppInitialization() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 43;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanion.IsEnabledMessage();
            throw null;
        }
        this.WakelockPlusApiCompanion.IsEnabledMessage();
        int i3 = WakelockPlusApiCodec + 31;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 25;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion();
            throw null;
        }
        this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion();
        int i3 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/carteira/splash/presentation/SplashPresenter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IPresenter
    public final void verifySavedAccountsToLogin() {
        FlutterError(new Object[]{this}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -435953300, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 435953306);
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IPresenter
    public final void startRaspCheck(RaspDetectionReport p0) {
        FlutterError(new Object[]{this, p0}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 1034999244, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -1034999241);
    }

    public final void setSelectedFlavor(SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        this.selectedFlavor = selectedFlavor;
        int i4 = WakelockPlusApiCodec + 55;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setRaspDetection(RaspDetection raspDetection) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(raspDetection, "");
        this.raspDetection = raspDetection;
        int i4 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNotificationRouter(NotificationRouter notificationRouter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 21;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(notificationRouter, "");
        this.notificationRouter = notificationRouter;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNotificationCache(NotificationCache notificationCache) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 85;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(notificationCache, "");
        this.notificationCache = notificationCache;
        if (i3 == 0) {
            int i4 = 20 / 0;
        }
        int i5 = WakelockPlusApiCodec + 111;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 34 / 0;
        }
    }

    public final void setMoshi(Moshi moshi) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(moshi, "");
        this.moshi = moshi;
        int i4 = WakelockPlusApiCompanioncodec2 + 81;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setLogger(Logger logger) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(logger, "");
        this.logger = logger;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setEventbus(Eventbus eventbus) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(eventbus, "");
        this.eventbus = eventbus;
        int i4 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        FlutterError(new Object[]{function1, obj}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 935264436, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -935264435);
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        FlutterError(new Object[]{function1, obj}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -25681968, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 25681973);
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        FlutterError(new Object[]{function1, obj}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 58591340, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -58591336);
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        FlutterError(new Object[]{function1, obj}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 55805358, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -55805356);
    }

    private static final Unit FlutterError(SplashPresenter splashPresenter, EventbusData eventbusData) {
        return (Unit) FlutterError(new Object[]{splashPresenter, eventbusData}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 1030495620, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -1030495620);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ICustomTabsCallback + 69;
        _CREATION = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$xa7h2pUWJxYiXENJDWs44Rr_sYk(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 45;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 19;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$ua_P_pMB7M_3VwdrNHkgKQdwj3k(SplashPresenter splashPresenter, EventbusData eventbusData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 81;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(splashPresenter, eventbusData);
        int i4 = WakelockPlusApiCompanioncodec2 + 63;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$r8qLWoUmkhsjFK_VT39MurPKzG4(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$bY3jL1qQ07PZayO2anf0ghv-27c, reason: not valid java name */
    public static /* synthetic */ Unit m101$r8$lambda$bY3jL1qQ07PZayO2anf0ghv27c(SplashPresenter splashPresenter, EventbusData eventbusData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(new Object[]{splashPresenter, eventbusData}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 1030495620, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -1030495620);
        int i4 = WakelockPlusApiCodec + 91;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Unit $r8$lambda$ZCgen8A5JOyf3JHoBcakL601Yjo(SplashPresenter splashPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(splashPresenter, th);
        }
        ColorUtilsCompanion(splashPresenter, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$YRuW8zVxfIUkGFUv08Y8n4at6EI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 83;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(new Object[]{function1, obj}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -25681968, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 25681973);
        int i4 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$WZrWRFx7-_KLKpl6iv6JLl7dYoY, reason: not valid java name */
    public static /* synthetic */ Unit m100$r8$lambda$WZrWRFx7_KLKpl6iv6JLl7dYoY(SplashPresenter splashPresenter, EventbusData eventbusData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 49;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(splashPresenter, eventbusData);
        }
        ColorUtilsCompanion(splashPresenter, eventbusData);
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$UGDC-JGOPIYqtshq6AsHHaXneSE, reason: not valid java name */
    public static /* synthetic */ void m99$r8$lambda$UGDCJGOPIYqtshq6AsHHaXneSE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = WakelockPlusApiCodec + 39;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$Q2SpaLj2ETZY3GDBHQ4n6FmOEoY(SplashPresenter splashPresenter, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(splashPresenter, str);
        int i4 = WakelockPlusApiCodec + 89;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void $r8$lambda$OwYEjginjBaOVsKA4Yu1l3aGD2Q(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 59;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$HyWWQE2-nLhWFcFHI_C4MNZeQ_I, reason: not valid java name */
    public static /* synthetic */ void m98$r8$lambda$HyWWQE2nLhWFcFHI_C4MNZeQ_I(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(new Object[]{function1, obj}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 935264436, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -935264435);
        int i4 = WakelockPlusApiCodec + 39;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$GLyFAjxnoUjBfIB8vlglAMa0XNM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 105;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(new Object[]{function1, obj}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 55805358, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -55805356);
            throw null;
        }
        FlutterError(new Object[]{function1, obj}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 55805358, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -55805356);
        int i3 = WakelockPlusApiCompanioncodec2 + 1;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 15 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$GGwc8nORlP4M3DhPowzT3SsvkTc(SplashPresenter splashPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(splashPresenter);
        int i4 = WakelockPlusApiCodec + 37;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$F-kHobCITlmlwOOc4-BSe_JJ7aA, reason: not valid java name */
    public static /* synthetic */ void m97$r8$lambda$FkHobCITlmlwOOc4BSe_JJ7aA(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 121;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$CuOCbOfHtUmQ3_Byng5wmM4Xum0(SplashPresenter splashPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 93;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(splashPresenter, th);
        int i4 = WakelockPlusApiCodec + 79;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$Bu_rEVBbgJuFPDO5g958ArCSy9k(SplashPresenter splashPresenter, EventbusData eventbusData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(splashPresenter, eventbusData);
        }
        IsEnabledMessageCompanion(splashPresenter, eventbusData);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$8q2v2zMbvYPaYp169RSEHRSl1KM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(new Object[]{function1, obj}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 58591340, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -58591336);
            int i3 = 15 / 0;
        } else {
            FlutterError(new Object[]{function1, obj}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 58591340, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -58591336);
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$7sFkqqX8MzWRVoPReXgJP5hRCxI(SplashPresenter splashPresenter, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(splashPresenter, pair);
        int i4 = WakelockPlusApiCodec + 17;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    /* JADX INFO: renamed from: $r8$lambda$70cKDdSRqQE3nMiIdc-oU8Ol2xo, reason: not valid java name */
    public static /* synthetic */ Unit m96$r8$lambda$70cKDdSRqQE3nMiIdcoU8Ol2xo(SplashPresenter splashPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(splashPresenter, th);
        int i4 = WakelockPlusApiCompanioncodec2 + 65;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
        return unitFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$6fi9fM0jLxt5-79oqNz1dmBGFOE, reason: not valid java name */
    public static /* synthetic */ void m95$r8$lambda$6fi9fM0jLxt579oqNz1dmBGFOE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$49emv87ct7DNsry9g5ISb7jStRs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 79 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$3UlHPwYe9fn1HvqEZF9gXuwp92s(SplashPresenter splashPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(splashPresenter, th);
        }
        ColorUtils(splashPresenter, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$25F45CrH-kLdjPz0JbhGaZfaK6o, reason: not valid java name */
    public static /* synthetic */ Unit m94$r8$lambda$25F45CrHkLdjPz0JbhGaZfaK6o(SplashPresenter splashPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(splashPresenter, th);
        int i4 = WakelockPlusApiCodec + 115;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    /* JADX INFO: renamed from: $r8$lambda$1rnLY7z0wX_Z1q5pdW-Or_rC5Ac, reason: not valid java name */
    public static /* synthetic */ Unit m93$r8$lambda$1rnLY7z0wX_Z1q5pdWOr_rC5Ac(SplashPresenter splashPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(splashPresenter, th);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(splashPresenter, th);
        int i3 = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void $r8$lambda$1PkoEmToYPAqcRSGEQI8m9Ppu0U(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 3;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
