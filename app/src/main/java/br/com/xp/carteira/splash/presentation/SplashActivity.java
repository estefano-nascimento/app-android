package br.com.xp.carteira.splash.presentation;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.splashscreen.SplashScreen;
import androidx.view.LifecycleCoroutineScope;
import androidx.view.LifecycleOwnerKt;
import br.com.rico.mobile.R;
import br.com.xp.base.BaseActivity;
import br.com.xp.carteira.databinding.ActivitySplashBinding;
import br.com.xp.carteira.domain.AppPerformanceMonitor;
import br.com.xp.carteira.navigator.account.OnboardingNavigator;
import br.com.xp.carteira.security.RootDetection;
import br.com.xp.carteira.splash.data.SplashAnalytics;
import br.com.xp.carteira.splash.domain.SplashContract;
import br.com.xp.main.v2.main.data.AppInitTracker;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedMutex;
import br.com.xpinc.mobile.commons.rasp.domain.model.RaspDetectionReport;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import com.appsamurai.storyly.exoplayer2.core.drm.DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.appsflyer.AppsFlyerLib;
import com.dynatrace.android.agent.Dynatrace;
import com.google.android.gms.internal.gtm.zznx;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.selects.SelectClause2Impl;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 w2\u00020\u00012\u00020\u0002:\u0001wB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004J)\u0010$\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0014¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0004R\"\u0010(\u001a\u00020'8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010K\u001a\u00020J8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010Y\u001a\u00020X8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010`\u001a\u00020_8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010g\u001a\u00020f8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0016\u0010\u000b\u001a\u00020m8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0010\u0010nR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010oR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020q0p8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010rR\u001b\u0010\u0013\u001a\u00020s8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bt\u0010v"}, d2 = {"Lbr/com/xp/carteira/splash/presentation/SplashActivity;", "Lbr/com/xp/base/BaseActivity;", "Lbr/com/xp/carteira/splash/domain/SplashContract$IView;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "WakelockPlusApiCompanion", "ColorUtilsCompanion", "", "", "FlutterError", "(Ljava/lang/String;)Z", "ColorUtils", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "IsEnabledMessage", "(Ljava/lang/Throwable;)V", "startVerifications", "Landroid/net/Uri;", "goToPushContent", "(Landroid/net/Uri;)V", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "p1", "goToLogin", "(Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;Z)V", "goToHome", "sendScreenName", "logoutUser", "finishVerification", "", "Landroid/content/Intent;", "p2", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "Lbr/com/xp/carteira/splash/domain/SplashContract$IPresenter;", "presenter", "Lbr/com/xp/carteira/splash/domain/SplashContract$IPresenter;", "getPresenter", "()Lbr/com/xp/carteira/splash/domain/SplashContract$IPresenter;", "setPresenter", "(Lbr/com/xp/carteira/splash/domain/SplashContract$IPresenter;)V", "Lbr/com/xp/carteira/splash/data/SplashAnalytics;", "analytics", "Lbr/com/xp/carteira/splash/data/SplashAnalytics;", "getAnalytics", "()Lbr/com/xp/carteira/splash/data/SplashAnalytics;", "setAnalytics", "(Lbr/com/xp/carteira/splash/data/SplashAnalytics;)V", "Lcom/appsflyer/AppsFlyerLib;", "appsFlyerLib", "Lcom/appsflyer/AppsFlyerLib;", "getAppsFlyerLib", "()Lcom/appsflyer/AppsFlyerLib;", "setAppsFlyerLib", "(Lcom/appsflyer/AppsFlyerLib;)V", "Lbr/com/xp/carteira/navigator/account/OnboardingNavigator;", "onboardingNavigator", "Lbr/com/xp/carteira/navigator/account/OnboardingNavigator;", "getOnboardingNavigator", "()Lbr/com/xp/carteira/navigator/account/OnboardingNavigator;", "setOnboardingNavigator", "(Lbr/com/xp/carteira/navigator/account/OnboardingNavigator;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutex;", "mutex", "Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutex;", "getMutex", "()Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutex;", "setMutex", "(Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutex;)V", "Lbr/com/xp/main/v2/main/data/AppInitTracker;", "appInitTracker", "Lbr/com/xp/main/v2/main/data/AppInitTracker;", "getAppInitTracker", "()Lbr/com/xp/main/v2/main/data/AppInitTracker;", "setAppInitTracker", "(Lbr/com/xp/main/v2/main/data/AppInitTracker;)V", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "remoteConfig", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)V", "Lbr/com/xp/carteira/domain/AppPerformanceMonitor;", "appPerformanceMonitor", "Lbr/com/xp/carteira/domain/AppPerformanceMonitor;", "getAppPerformanceMonitor", "()Lbr/com/xp/carteira/domain/AppPerformanceMonitor;", "setAppPerformanceMonitor", "(Lbr/com/xp/carteira/domain/AppPerformanceMonitor;)V", "Lbr/com/xp/carteira/databinding/ActivitySplashBinding;", "Lbr/com/xp/carteira/databinding/ActivitySplashBinding;", "Z", "Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xpinc/mobile/commons/rasp/domain/model/RaspDetectionReport;", "Lio/reactivex/subjects/PublishSubject;", "Landroidx/browser/customtabs/CustomTabsIntent;", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "()Landroidx/browser/customtabs/CustomTabsIntent;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SplashActivity extends BaseActivity implements SplashContract.IView {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char[] FlutterError;
    private static char ToggleMessage;
    private static char ToggleMessageCompanion;
    private static char WakelockPlusApi;
    private static char WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ActivitySplashBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean ColorUtils = true;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PublishSubject<RaspDetectionReport> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    @Inject
    public SplashAnalytics analytics;

    @Inject
    public AppInitTracker appInitTracker;

    @Inject
    public AppPerformanceMonitor appPerformanceMonitor;

    @Inject
    public AppsFlyerLib appsFlyerLib;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;

    @Inject
    public UnauthorizedMutex mutex;

    @Inject
    public OnboardingNavigator onboardingNavigator;

    @Inject
    public SplashContract.IPresenter presenter;

    @Inject
    public FirebaseRemoteConfig remoteConfig;

    @Inject
    public IReporter reporter;
    private static final byte[] $$c = {52, 62, 91, -7};
    private static final int $$d = 103;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {92, -119, -102, -57, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 121;
    private static int WakelockPlusApiCodec = 1;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r7, short r8, byte r9) {
        /*
            int r8 = r8 * 2
            int r8 = r8 + 1
            byte[] r0 = br.com.xp.carteira.splash.presentation.SplashActivity.$$c
            int r9 = r9 * 3
            int r9 = 4 - r9
            int r7 = r7 + 104
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r9
            r5 = r2
            goto L2b
        L14:
            r3 = r2
        L15:
            r6 = r9
            r9 = r7
            r7 = r6
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r6
        L2b:
            int r9 = r9 + 1
            int r7 = r7 + r3
            r3 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.presentation.SplashActivity.$$e(int, short, byte):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = ~i3;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i8 | i4 | i3);
        int i12 = (~(i3 | i4)) | (~(i7 | i9)) | i8;
        int i13 = i5 + i4 + i6 + (62936680 * i) + ((-2032430997) * i2);
        int i14 = i13 * i13;
        int i15 = ((-476632153) * i5) + 797966336 + (1756943451 * i4) + (i10 * (-1030695846)) + ((-1030695846) * i11) + (1030695846 * i12) + ((-1507328000) * i6) + ((-264241152) * i) + ((-222822400) * i2) + (2040594432 * i14);
        int i16 = ((i5 * 1175661207) - 43826732) + (i4 * 1175659659) + (i10 * (-774)) + (i11 * (-774)) + (i12 * 774) + (i6 * 1175660433) + (i * 1188219112) + (i2 * (-816965221)) + (i14 * 1798373376);
        int i17 = i15 + (i16 * i16 * 914292736);
        if (i17 != 1) {
            return i17 != 2 ? i17 != 3 ? i17 != 4 ? ColorUtils(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
        }
        SplashActivity splashActivity = (SplashActivity) objArr[0];
        int i18 = 2 % 2;
        int i19 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        Messages_gKt = i19 % 128;
        int i20 = i19 % 2;
        super.onPause();
        int i21 = Messages_gKt + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i21 % 128;
        int i22 = i21 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(byte r7, int r8, int r9, java.lang.Object[] r10) {
        /*
            byte[] r0 = br.com.xp.carteira.splash.presentation.SplashActivity.$$a
            int r7 = r7 * 3
            int r7 = 73 - r7
            int r8 = r8 + 4
            int r9 = r9 + 10
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r8
            r7 = r9
            r4 = r2
            goto L2a
        L13:
            r3 = r2
        L14:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r9) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L23:
            int r8 = r8 + 1
            r3 = r0[r8]
            r6 = r3
            r3 = r8
            r8 = r6
        L2a:
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.presentation.SplashActivity.b(byte, int, int, java.lang.Object[]):void");
    }

    public SplashActivity() {
        PublishSubject<RaspDetectionReport> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        this.FlutterError = publishSubjectIsEnabledMessage;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xp.carteira.splash.presentation.SplashActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 27;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    SplashActivity.$r8$lambda$ZoAQsoeCXsqA65nBqCLxQcY4bwo(this.IsEnabledMessage);
                    throw null;
                }
                CustomTabsIntent customTabsIntent$r8$lambda$ZoAQsoeCXsqA65nBqCLxQcY4bwo = SplashActivity.$r8$lambda$ZoAQsoeCXsqA65nBqCLxQcY4bwo(this.IsEnabledMessage);
                int i3 = ColorUtils + 71;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return customTabsIntent$r8$lambda$ZoAQsoeCXsqA65nBqCLxQcY4bwo;
            }
        });
    }

    public static final /* synthetic */ PublishSubject access$getMustRedirectToCallback$p(SplashActivity splashActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        PublishSubject<RaspDetectionReport> publishSubject = splashActivity.FlutterError;
        int i5 = i3 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 24 / 0;
        }
        return publishSubject;
    }

    public static final /* synthetic */ void access$securityCheck(SplashActivity splashActivity) throws Throwable {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        splashActivity.WakelockPlusApiCompanion();
        if (i3 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ Object access$startListeningRaspCallback(SplashActivity splashActivity, Continuation continuation) throws Throwable {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return splashActivity.ColorUtils((Continuation<? super Unit>) continuation);
        }
        splashActivity.ColorUtils((Continuation<? super Unit>) continuation);
        throw null;
    }

    public final SplashContract.IPresenter getPresenter() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SplashContract.IPresenter iPresenter = this.presenter;
        if (iPresenter != null) {
            return iPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 82 / 0;
        }
        return null;
    }

    public final SplashAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 119;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        SplashAnalytics splashAnalytics = this.analytics;
        if (splashAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 87;
        int i6 = i5 % 128;
        Messages_gKt = i6;
        if (i5 % 2 != 0) {
            throw null;
        }
        int i7 = i6 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return splashAnalytics;
    }

    public final AppsFlyerLib getAppsFlyerLib() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        AppsFlyerLib appsFlyerLib = this.appsFlyerLib;
        if (appsFlyerLib == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i3 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return appsFlyerLib;
    }

    public final OnboardingNavigator getOnboardingNavigator() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        OnboardingNavigator onboardingNavigator = this.onboardingNavigator;
        if (onboardingNavigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 23;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 88 / 0;
        }
        return onboardingNavigator;
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        IReporter iReporter = this.reporter;
        if (iReporter != null) {
            int i2 = Messages_gKt + 125;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 != 0) {
                return iReporter;
            }
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final UnauthorizedMutex getMutex() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 5;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        UnauthorizedMutex unauthorizedMutex = this.mutex;
        if (unauthorizedMutex != null) {
            int i5 = i2 + 107;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            return unauthorizedMutex;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i7 = Messages_gKt + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if ((r1 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        r0 = 80 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xp.carteira.splash.presentation.SplashActivity.Messages_gKt + 23;
        br.com.xp.carteira.splash.presentation.SplashActivity.WakelockPlusApiCompanionExternalSyntheticLambda0 = r1 % 128;
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if ((r1 % 2) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        r0.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r1 = r1 + 35;
        br.com.xp.carteira.splash.presentation.SplashActivity.Messages_gKt = r1 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xp.main.v2.main.data.AppInitTracker getAppInitTracker() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.splash.presentation.SplashActivity.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r2 = r1 + 49
            int r3 = r2 % 128
            br.com.xp.carteira.splash.presentation.SplashActivity.Messages_gKt = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L17
            br.com.xp.main.v2.main.data.AppInitTracker r2 = r4.appInitTracker
            r3 = 75
            int r3 = r3 / 0
            if (r2 == 0) goto L29
            goto L1b
        L17:
            br.com.xp.main.v2.main.data.AppInitTracker r2 = r4.appInitTracker
            if (r2 == 0) goto L29
        L1b:
            int r1 = r1 + 35
            int r3 = r1 % 128
            br.com.xp.carteira.splash.presentation.SplashActivity.Messages_gKt = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L28
            r0 = 80
            int r0 = r0 / 0
        L28:
            return r2
        L29:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xp.carteira.splash.presentation.SplashActivity.Messages_gKt
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xp.carteira.splash.presentation.SplashActivity.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            r0 = 0
            if (r1 == 0) goto L3b
            return r0
        L3b:
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.presentation.SplashActivity.getAppInitTracker():br.com.xp.main.v2.main.data.AppInitTracker");
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 17;
        Messages_gKt = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        if (flutterCrossingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 13;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return flutterCrossingManager;
        }
        throw null;
    }

    public final FirebaseRemoteConfig getRemoteConfig() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = Messages_gKt + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 68 / 0;
        }
        return null;
    }

    public final AppPerformanceMonitor getAppPerformanceMonitor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 53;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        AppPerformanceMonitor appPerformanceMonitor = this.appPerformanceMonitor;
        if (appPerformanceMonitor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 105;
        int i6 = i5 % 128;
        Messages_gKt = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
        int i9 = i8 % 2;
        return appPerformanceMonitor;
    }

    private final CustomTabsIntent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Object value = this.IsEnabledMessage.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "");
            return (CustomTabsIntent) value;
        }
        Object value2 = this.IsEnabledMessage.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "");
        throw null;
    }

    private static final CustomTabsIntent ColorUtilsCompanion(SplashActivity splashActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(splashActivity, "");
        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder(null);
        SplashActivity splashActivity2 = splashActivity;
        builder.IsEnabledMessage.IsEnabledMessage = Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{splashActivity2, Integer.valueOf(R.color.soma_color_neutral_dark_pure)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue() | (-16777216));
        builder.FlutterError.putExtra("android.support.customtabs.extra.CLOSE_BUTTON_ICON", BitmapFactory.decodeResource(splashActivity.getResources(), R.drawable.ic_arrow_left_white));
        builder.ColorUtilsCompanion = ActivityOptions.makeCustomAnimation(splashActivity2, R.anim.enter_from_right, R.anim.abc_fade_out);
        builder.FlutterError.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", ActivityOptionsCompat.IsEnabledMessage(splashActivity2, R.anim.fade_in_animation, R.anim.exit_to_right).IsEnabledMessageCompanion());
        CustomTabsIntent customTabsIntentColorUtilsCompanion = builder.ColorUtilsCompanion();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return customTabsIntentColorUtilsCompanion;
    }

    private static void c(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        int i3 = $11 + 59;
        $10 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 4 / 4;
        }
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            int i5 = $10 + 123;
            $11 = i5 % 128;
            int i6 = 58224;
            if (i5 % 2 == 0) {
                cArr3[0] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
            } else {
                cArr3[0] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
            }
            for (int i7 = 0; i7 < 16; i7++) {
                int i8 = $11 + 29;
                $10 = i8 % 128;
                int i9 = i8 % 2;
                char c = cArr3[1];
                char c2 = cArr3[0];
                try {
                    Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf((c2 + i6) ^ ((c2 << 4) + ((char) (((long) ToggleMessage) ^ 4302155562274205189L)))), Integer.valueOf(c2 >>> 5), Integer.valueOf(ToggleMessageCompanion)};
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        char mode = (char) View.MeasureSpec.getMode(0);
                        int i10 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 906;
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 38;
                        byte b = (byte) ($$d & 11);
                        byte b2 = (byte) (b - 3);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(mode, i10, bitsPerPixel, 418503545, false, $$e(b, b2, b2), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr3[0]), Integer.valueOf((cCharValue + i6) ^ ((cCharValue << 4) + ((char) (((long) WakelockPlusApi) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(WakelockPlusApiCompanion)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        char c3 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                        int size = 907 - View.MeasureSpec.getSize(0);
                        int i11 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 37;
                        byte b3 = (byte) ($$d & 11);
                        byte b4 = (byte) (b3 - 3);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c3, size, i11, 418503545, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr3[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i6 -= 40503;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr3[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr3[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), TextUtils.getOffsetBefore("", 0) + 47, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 26, -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    /* JADX INFO: renamed from: br.com.xp.carteira.splash.presentation.SplashActivity$onCreate$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SplashActivity.kt", FlutterError = "br.com.xp.carteira.splash.presentation.SplashActivity$onCreate$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {120}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        int ColorUtils;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = 2 % 2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.ColorUtils;
            if (i2 != 0) {
                int i3 = ColorUtilsCompanion + 51;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0 ? i2 != 1 : i2 != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int i4 = ColorUtilsCompanion + 103;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            } else {
                ResultKt.throwOnFailure(obj);
                this.ColorUtils = 1;
                if (SplashActivity.access$startListeningRaspCallback(SplashActivity.this, this) == coroutine_suspended) {
                    int i6 = FlutterError + 121;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    return coroutine_suspended;
                }
            }
            Unit unit = Unit.INSTANCE;
            int i8 = ColorUtilsCompanion + 89;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return unit;
        }

        private Object ColorUtils(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object objInvokeSuspend = ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            int i4 = ColorUtilsCompanion + 19;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return objInvokeSuspend;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils = ColorUtils(coroutineScope, continuation);
            int i4 = FlutterError + 121;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 83 / 0;
            }
            return objColorUtils;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int i = 2 % 2;
            AnonymousClass2 anonymousClass2 = SplashActivity.this.new AnonymousClass2(continuation);
            int i2 = FlutterError + 83;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return anonymousClass2;
        }

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }
    }

    /* JADX INFO: renamed from: br.com.xp.carteira.splash.presentation.SplashActivity$onCreate$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SplashActivity.kt", FlutterError = "br.com.xp.carteira.splash.presentation.SplashActivity$onCreate$3", IsEnabledMessage = {}, IsEnabledMessageCompanion = {128}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        int FlutterError;
        private /* synthetic */ Object IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = 2 % 2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.FlutterError;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.IsEnabledMessageCompanion;
                    Deferred[] deferredArr = {BuildersKt__Builders_commonKt.IsEnabledMessageCompanion$default(coroutineScope, null, null, new SplashActivity$onCreate$3$dSecurityCheck$1(SplashActivity.this, null), 3, null), BuildersKt__Builders_commonKt.IsEnabledMessageCompanion$default(coroutineScope, null, null, new SplashActivity$onCreate$3$dAppsFlyerSendPush$1(SplashActivity.this, null), 3, null), BuildersKt__Builders_commonKt.IsEnabledMessageCompanion$default(coroutineScope, null, null, new SplashActivity$onCreate$3$dRemoteConfigStale$1(SplashActivity.this, null), 3, null)};
                    this.FlutterError = 1;
                    if (AwaitKt.IsEnabledMessageCompanion(deferredArr, this) == coroutine_suspended) {
                        int i3 = ColorUtilsCompanion + 7;
                        IsEnabledMessage = i3 % 128;
                        int i4 = i3 % 2;
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i5 = IsEnabledMessage + 3;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    ResultKt.throwOnFailure(obj);
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                SplashActivity.this.getReporter().FlutterError(e2);
            }
            return Unit.INSTANCE;
        }

        private Object IsEnabledMessage(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 105;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Object objInvokeSuspend = ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            if (i3 == 0) {
                int i4 = 33 / 0;
            }
            return objInvokeSuspend;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i2 % 128;
            CoroutineScope coroutineScope2 = coroutineScope;
            Continuation<? super Unit> continuation2 = continuation;
            if (i2 % 2 == 0) {
                IsEnabledMessage(coroutineScope2, continuation2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Object objIsEnabledMessage = IsEnabledMessage(coroutineScope2, continuation2);
            int i3 = IsEnabledMessage + 123;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return objIsEnabledMessage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int i = 2 % 2;
            AnonymousClass3 anonymousClass3 = SplashActivity.this.new AnonymousClass3(continuation);
            anonymousClass3.IsEnabledMessageCompanion = obj;
            AnonymousClass3 anonymousClass32 = anonymousClass3;
            int i2 = IsEnabledMessage + 57;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return anonymousClass32;
        }

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8 A[Catch: all -> 0x0086, TryCatch #1 {all -> 0x0086, blocks: (B:7:0x0023, B:9:0x0034, B:10:0x006d, B:31:0x00d0, B:33:0x00e8, B:34:0x0125, B:37:0x013c, B:39:0x0155, B:40:0x0188), top: B:78:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0155 A[Catch: all -> 0x0086, TryCatch #1 {all -> 0x0086, blocks: (B:7:0x0023, B:9:0x0034, B:10:0x006d, B:31:0x00d0, B:33:0x00e8, B:34:0x0125, B:37:0x013c, B:39:0x0155, B:40:0x0188), top: B:78:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(boolean r26, int[] r27, byte[] r28, java.lang.Object[] r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 650
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.presentation.SplashActivity.a(boolean, int[], byte[], java.lang.Object[]):void");
    }

    /* JADX INFO: renamed from: br.com.xp.carteira.splash.presentation.SplashActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/carteira/splash/presentation/SplashActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final boolean FlutterError(SplashActivity splashActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(splashActivity, "");
        boolean z = splashActivity.ColorUtils;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        SplashScreen splashScreenFlutterError;
        Object[] objArr;
        int i = 2 % 2;
        if (getIntent().getData() == null) {
            int i2 = Messages_gKt + 115;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 == 0) {
                SplashScreen.Companion companion = SplashScreen.INSTANCE;
                SplashScreen.Companion.FlutterError(this);
                throw null;
            }
            SplashScreen.Companion companion2 = SplashScreen.INSTANCE;
            splashScreenFlutterError = SplashScreen.Companion.FlutterError(this);
        } else {
            splashScreenFlutterError = null;
        }
        super.onCreate(p0);
        AppPerformanceMonitor.ColorUtilsCompanion(1641977173, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -1641977173, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{getAppPerformanceMonitor(), "splash_on_create"});
        if (splashScreenFlutterError != null) {
            SplashScreen.KeepOnScreenCondition keepOnScreenCondition = new SplashScreen.KeepOnScreenCondition() { // from class: br.com.xp.carteira.splash.presentation.SplashActivity$$ExternalSyntheticLambda1
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // androidx.core.splashscreen.SplashScreen.KeepOnScreenCondition
                public final boolean ColorUtils() {
                    int i3 = 2 % 2;
                    int i4 = ColorUtils + 63;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    boolean zM92$r8$lambda$PpwYfsSSFRnfMg47c48z4UA4pg = SplashActivity.m92$r8$lambda$PpwYfsSSFRnfMg47c48z4UA4pg(this.FlutterError);
                    int i6 = ColorUtils + 103;
                    IsEnabledMessageCompanion = i6 % 128;
                    if (i6 % 2 == 0) {
                        return zM92$r8$lambda$PpwYfsSSFRnfMg47c48z4UA4pg;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            };
            Intrinsics.checkNotNullParameter(keepOnScreenCondition, "");
            splashScreenFlutterError.IsEnabledMessageCompanion.IsEnabledMessageCompanion(keepOnScreenCondition);
        }
        setTheme(2132018934);
        ActivitySplashBinding activitySplashBindingColorUtilsCompanion = ActivitySplashBinding.ColorUtilsCompanion(getLayoutInflater());
        this.ColorUtilsCompanion = activitySplashBindingColorUtilsCompanion;
        if (activitySplashBindingColorUtilsCompanion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activitySplashBindingColorUtilsCompanion = null;
        }
        ConstraintLayout constraintLayout = activitySplashBindingColorUtilsCompanion.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        setContentView(constraintLayout);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
            int iMyTid = 872 - (Process.myTid() >> 22);
            int offsetAfter = TextUtils.getOffsetAfter("", 0) + 35;
            Object[] objArr2 = new Object[1];
            b(r2[15], r2[11], (byte) (-$$a[23]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(maximumFlingVelocity, iMyTid, offsetAfter, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        c(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.in_progress).substring(2, 3).codePointAt(0) - 10, new char[]{3532, 54705, 15093, 4020, 41383, 7399, 52059, 38029, 21266, 26806, 37897, 24617, 39933, 5315, 16488, 23975, 54914, 17342, 25981, 846, 57470, 46610}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        c((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 15, new char[]{22249, 41279, 4915, 46531, 31695, 10394, 52131, 21681, 44598, 55838, 42849, 17074, 54529, 52615, 31737, 50334}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
            int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0, 0);
            int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 35;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            b((byte) (-bArr[18]), (byte) (-bArr[12]), bArr[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iLastIndexOf, iNormalizeMetaState, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                int scrollBarSize = 872 - (ViewConfiguration.getScrollBarSize() >> 8);
                int defaultSize = 35 - View.getDefaultSize(0, 0);
                Object[] objArr6 = new Object[1];
                b(r0[8], (byte) ($$b & 160), (byte) (-$$a[18]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), scrollBarSize, defaultSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i5 = ((((~((~r0) | (-76678161))) * TsExtractor.TS_STREAM_TYPE_HDMV_DTS) - 1950809200) + (((~(Process.myTid() | (-76678161))) | 541905002) * TsExtractor.TS_STREAM_TYPE_HDMV_DTS)) - 480598434;
            int i6 = (i5 << 13) ^ i5;
            int i7 = i6 ^ (i6 >>> 17);
            ((int[]) objArr[0])[0] = i7 ^ (i7 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            c(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_shift_shortcut_label).substring(0, 6).codePointAt(1) - 88, new char[]{55596, 54792, 6321, 16184, 52144, 15728, 3532, 54705, 15706, 39854, 30026, 54087, 26180, 33489, 37977, 15787}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            c((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 16, new char[]{40667, 51069, 47433, 41588, 17352, 48807, 9794, 42269, 59652, 18710, 49754, 3340, 59546, 7195, 36746, 41829}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1301601439};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getWindowTouchSlop() >> 8), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1189, 32 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -480598434, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 873;
                    int iIndexOf = TextUtils.indexOf("", "", 0) + 35;
                    Object[] objArr12 = new Object[1];
                    b(r14[8], (byte) ($$b & 160), (byte) (-$$a[18]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, packedPositionChild, iIndexOf, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.blue(0), (ViewConfiguration.getScrollBarSize() >> 8) + 1090, TextUtils.indexOf("", "", 0, 0) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int i8 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 871;
                    int i9 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
                    Object[] objArr14 = new Object[1];
                    b(r3[8], (byte) ($$b & 160), (byte) (-$$a[18]), objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c, i8, i9, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    c(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, new char[]{3532, 54705, 15093, 4020, 41383, 7399, 52059, 38029, 21266, 26806, 37897, 24617, 39933, 5315, 16488, 23975, 54914, 17342, 25981, 846, 57470, 46610}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    c((Process.myPid() >> 22) + 15, new char[]{22249, 41279, 4915, 46531, 31695, 10394, 52131, 21681, 44598, 55838, 42849, 17074, 54529, 52615, 31737, 50334}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cResolveSize = (char) View.resolveSize(0, 0);
                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 872;
                        int iMyPid = (Process.myPid() >> 22) + 35;
                        byte[] bArr2 = $$a;
                        Object[] objArr17 = new Object[1];
                        b((byte) (-bArr2[18]), (byte) (-bArr2[12]), bArr2[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, absoluteGravity, iMyPid, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                        int defaultSize2 = 872 - View.getDefaultSize(0, 0);
                        int i10 = 36 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                        Object[] objArr18 = new Object[1];
                        b(r3[15], r3[11], (byte) (-$$a[23]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, defaultSize2, i10, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i11 = ((int[]) objArr[3])[0];
        int i12 = ((int[]) objArr[2])[0];
        if (i12 != i11) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i12));
        }
        int i13 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        Messages_gKt = i13 % 128;
        int i14 = i13 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i15 = ((int[]) objArr[0])[0];
        int i16 = ((int[]) objArr[2])[0];
        int i17 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i18 = i15 + (-1399287972) + (((~((-652251973) | iIdentityHashCode)) | (-1054922565)) * AppToAppConstants.ERROR_INVALID_CARD) + ((~((~iIdentityHashCode) | (-551584005))) * AppToAppConstants.ERROR_INVALID_CARD) + (((~(iIdentityHashCode | (-503338561))) | (-652251973)) * 502);
        int i19 = (i18 << 13) ^ i18;
        int i20 = i19 ^ (i19 >>> 17);
        ((int[]) objArr19[0])[0] = i20 ^ (i20 << 5);
        getMutex().FlutterError();
        NotificationManagerCompat.FlutterError(this).IsEnabledMessageCompanion();
        SplashActivity splashActivity = this;
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(LifecycleOwnerKt.getLifecycleScope(splashActivity), Dispatchers.IsEnabledMessageCompanion(), null, new AnonymousClass2(null), 2, null);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(splashActivity);
        CoroutineDispatcher coroutineDispatcherIsEnabledMessageCompanion = Dispatchers.IsEnabledMessageCompanion();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(null);
        int i21 = ((int[]) objArr19[0])[0];
        int i22 = i21 * i21;
        int i23 = -(240522479 * i21);
        int i24 = (i22 & i23) + (i22 | i23);
        int i25 = -(i21 * (-1496197741));
        int i26 = (i24 ^ i25) + ((i25 & i24) << 1);
        int i27 = (i26 ^ 1201371777) + ((1201371777 & i26) << 1);
        int i28 = ((i27 >> 18) - 32767) / 16384;
        int i29 = (i28 ^ 1) + ((i28 & 1) << 1);
        int i30 = (i27 & i29) + (i29 | i27);
        int i31 = ((i27 >> 20) - 8191) / 4096;
        int i32 = (-(i30 ^ ((i31 ^ 1) + ((i31 & 1) << 1)))) + 8;
        int i33 = i32 >> 25;
        int i34 = ((i33 ^ (-255)) + ((i33 & (-255)) << 1)) / 128;
        int i35 = ((i34 | 1) << 1) - (i34 ^ 1);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(lifecycleScope, coroutineDispatcherIsEnabledMessageCompanion, null, anonymousClass3, 23024 / ((i32 & (-((i35 & 1) + (i35 | 1)))) * 1439), null);
        ColorUtilsCompanion();
        getPresenter().listenEventbusChannelFlutter();
        startVerifications();
    }

    private final void WakelockPlusApiCompanion() throws Throwable {
        int i = 2 % 2;
        AppPerformanceMonitor appPerformanceMonitor = getAppPerformanceMonitor();
        Object[] objArr = new Object[1];
        a(false, new int[]{0, 21, 0, 0}, new byte[]{1, 1, 0, 1, 0, 1, 1, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 1, 1, 0, 0}, objArr);
        appPerformanceMonitor.IsEnabledMessage(((String) objArr[0]).intern(), new Function0() { // from class: br.com.xp.carteira.splash.presentation.SplashActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$G00PRGtd06Xld2iJgpzZT9VVshs = SplashActivity.$r8$lambda$G00PRGtd06Xld2iJgpzZT9VVshs(this.FlutterError);
                int i5 = IsEnabledMessage + 69;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$G00PRGtd06Xld2iJgpzZT9VVshs;
            }
        });
        int i2 = Messages_gKt + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SplashActivity splashActivity = (SplashActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(splashActivity, "");
            RootDetection.ColorUtilsCompanion(zznx.ColorUtils(), new Object[]{RootDetection.INSTANCE, splashActivity, splashActivity.FlutterError}, 1588921660, -1588921658, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(splashActivity, "");
        RootDetection.ColorUtilsCompanion(zznx.ColorUtils(), new Object[]{RootDetection.INSTANCE, splashActivity, splashActivity.FlutterError}, 1588921660, -1588921658, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (FlutterError(String.valueOf(getIntent().getData()))) {
            int i4 = Messages_gKt + 113;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            getAppsFlyerLib().performOnDeepLinking(getIntent(), this);
        }
    }

    private final boolean FlutterError(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{getString(R.string.one_link_host_xp), getString(R.string.one_link_host_xpi), getString(R.string.one_link_host_ricocomvc), getString(R.string.one_link_host_ricocomv), getString(R.string.one_link_host_clear)});
        if (listListOf instanceof Collection) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                listListOf.isEmpty();
                throw null;
            }
            if (listListOf.isEmpty()) {
                return false;
            }
        }
        for (String str2 : listListOf) {
            int i5 = Messages_gKt + 47;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.checkNotNull(str2);
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [br.com.xp.carteira.splash.presentation.SplashActivity] */
    /* JADX WARN: Type inference failed for: r3v17, types: [br.com.xp.carteira.splash.presentation.SplashActivity] */
    /* JADX WARN: Type inference failed for: r3v18, types: [br.com.xp.carteira.splash.presentation.SplashActivity] */
    /* JADX WARN: Type inference failed for: r3v21, types: [br.com.xp.carteira.splash.presentation.SplashActivity] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [br.com.xp.carteira.splash.presentation.SplashActivity, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [br.com.xp.carteira.splash.presentation.SplashActivity] */
    /* JADX WARN: Type inference failed for: r5v24, types: [br.com.xp.carteira.splash.presentation.SplashActivity] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object ColorUtils(kotlin.coroutines.Continuation<? super kotlin.Unit> r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 471
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.presentation.SplashActivity.ColorUtils(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static void IsEnabledMessage(Throwable p0) {
        int i = 2 % 2;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject("{\n  \"dominio\": \"rico\",\n  \"type\": \"logs\",\n  \"identifier\": \"appsec.rasp.callback_timeout\",\n  \"logType\": \"info\"\n}");
            String message = p0.getMessage();
            Object obj = null;
            if (message == null) {
                int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
                Messages_gKt = i2 % 128;
                if (i2 % 2 != 0) {
                    throw null;
                }
                message = "No message";
            }
            jSONObject.put("exceptionMessage", message);
            if (p0 instanceof TimeoutException) {
                int i3 = Messages_gKt + 75;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
                if (i3 % 2 == 0) {
                    jSONObject.put("exceptionType", "TimeoutException");
                    obj.hashCode();
                    throw null;
                }
                jSONObject.put("exceptionType", "TimeoutException");
            } else {
                jSONObject.put("exceptionType", p0.getClass().getSimpleName());
            }
            Dynatrace.sendBizEvent("Log", jSONObject);
            Result.m1872constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IView
    public final void startVerifications() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            getPresenter().verifyIntentData(getIntent().getExtras());
            getPresenter().attachView();
            getPresenter().verifySavedAccountsToLogin();
        } else {
            getPresenter().verifyIntentData(getIntent().getExtras());
            getPresenter().attachView();
            getPresenter().verifySavedAccountsToLogin();
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SplashActivity splashActivity = (SplashActivity) objArr[0];
        Uri uri = (Uri) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(uri, "");
            splashActivity.FlutterError();
            uri.getScheme();
            throw null;
        }
        Intrinsics.checkNotNullParameter(uri, "");
        splashActivity.FlutterError();
        String scheme = uri.getScheme();
        if (scheme != null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0 ? StringsKt.startsWith$default(scheme, "http", false, 2, (Object) null) : !StringsKt.startsWith$default(scheme, "http", false, 5, (Object) null)) {
                try {
                    splashActivity.IsEnabledMessageCompanion().IsEnabledMessage.setData(uri);
                    SplashAnalytics analytics = splashActivity.getAnalytics();
                    String string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    analytics.sendUTMEvent(string);
                    Intent intent = splashActivity.IsEnabledMessageCompanion().IsEnabledMessage;
                    Intrinsics.checkNotNullExpressionValue(intent, "");
                    splashActivity.startActivityForResult(intent, 2);
                    int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
                    Messages_gKt = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 76 / 0;
                    }
                    return null;
                } catch (Exception e) {
                    splashActivity.getAnalytics().sendCrashReport(e);
                    return null;
                }
            }
        }
        Intent intent2 = new Intent();
        String string2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        intent2.setData(DeeplinkExtensionsKt.FlutterError(splashActivity, string2));
        intent2.setFlags(268468224);
        splashActivity.startActivity(intent2);
        return null;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IView
    public final void goToLogin(Customer p0, boolean p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        getPresenter().clearOldLoginData();
        getAppInitTracker().IsEnabledMessage();
        FlutterError();
        startActivity(FlutterCrossingManager.DefaultImpls.buildIntent$default(getFlutterCrossingManager(), this, "/login/welcome", null, true, 4, null));
        this.ColorUtils = false;
        reportFullyDrawn();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IView
    public final void goToHome() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError();
        getOnboardingNavigator().IsEnabledMessageCompanion(this);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IView
    public final void sendScreenName() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        getAnalytics().sendScreenName(this, "Onboarding_splash_screen");
        int i4 = Messages_gKt + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Intent launchIntentForPackage;
        SplashActivity splashActivity = (SplashActivity) objArr[0];
        int i = 2 % 2;
        PackageManager packageManager = splashActivity.getPackageManager();
        if (packageManager != null) {
            int i2 = Messages_gKt + 23;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 == 0) {
                launchIntentForPackage = packageManager.getLaunchIntentForPackage(splashActivity.getPackageName());
                int i3 = 9 / 0;
            } else {
                launchIntentForPackage = packageManager.getLaunchIntentForPackage(splashActivity.getPackageName());
            }
        } else {
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                splashActivity.FlutterError();
                ActivityCompat.IsEnabledMessage(splashActivity);
                splashActivity.startActivity(launchIntentForPackage);
                splashActivity.finish();
                int i5 = 1 / 0;
            } else {
                splashActivity.FlutterError();
                ActivityCompat.IsEnabledMessage(splashActivity);
                splashActivity.startActivity(launchIntentForPackage);
                splashActivity.finish();
            }
        }
        return null;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IView
    public final void finishVerification() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            finish();
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 14 / 0;
                return;
            }
            return;
        }
        FlutterError();
        finish();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SplashActivity splashActivity = (SplashActivity) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int iIntValue2 = ((Number) objArr[2]).intValue();
        Intent intent = (Intent) objArr[3];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            super.onActivityResult(iIntValue, iIntValue2, intent);
            splashActivity.getPresenter().onActivityResult(iIntValue, iIntValue2, intent);
            return null;
        }
        super.onActivityResult(iIntValue, iIntValue2, intent);
        splashActivity.getPresenter().onActivityResult(iIntValue, iIntValue2, intent);
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError();
        super.onDestroy();
        getPresenter().detachView();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        getAppPerformanceMonitor().ColorUtilsCompanion("splash_on_create");
        getAppPerformanceMonitor().ColorUtils();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
            int deadChar = KeyEvent.getDeadChar(0, 0) + 872;
            int touchSlop = 35 - (ViewConfiguration.getTouchSlop() >> 8);
            Object[] objArr2 = new Object[1];
            b(r1[15], r1[11], (byte) (-$$a[23]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, deadChar, touchSlop, 573025130, false, (String) objArr2[0], null);
        }
        Object obj = null;
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        c(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.zxing_msg_camera_framework_bug).substring(18, 19).length() + 21, new char[]{3532, 54705, 15093, 4020, 41383, 7399, 52059, 38029, 21266, 26806, 37897, 24617, 39933, 5315, 16488, 23975, 54914, 17342, 25981, 846, 57470, 46610}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        c(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_shareactionprovider_share_with).substring(7, 8).length() + 14, new char[]{22249, 41279, 4915, 46531, 31695, 10394, 52131, 21681, 44598, 55838, 42849, 17074, 54529, 52615, 31737, 50334}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cAlpha = (char) Color.alpha(0);
            int iRed = 872 - Color.red(0);
            int iResolveSize = View.resolveSize(0, 0) + 35;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            b((byte) (-bArr[18]), (byte) (-bArr[12]), bArr[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, iRed, iResolveSize, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cBlue = (char) Color.blue(0);
                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 872;
                int i4 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 34;
                Object[] objArr6 = new Object[1];
                b(r0[8], (byte) ($$b & 160), (byte) (-$$a[18]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cBlue, iCombineMeasuredStates, i4, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i7 = (((((~((-8716357) | r0)) | 878319136) * 449) - 1214654976) + (((~((~System.identityHashCode(this)) | (-8716357))) | 878319136) * 449)) - 1440578195;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            c = 2;
        } else {
            Object[] objArr8 = new Object[1];
            c(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, new char[]{55596, 54792, 6321, 16184, 52144, 15728, 3532, 54705, 15706, 39854, 30026, 54087, 26180, 33489, 37977, 15787}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            c(17 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), new char[]{40667, 51069, 47433, 41588, 17352, 48807, 9794, 42269, 59652, 18710, 49754, 3340, 59546, 7195, 36746, 41829}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {359126829};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1188, 33 - (ViewConfiguration.getLongPressTimeout() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1440578195, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char trimmedLength = (char) TextUtils.getTrimmedLength("");
                    int keyRepeatTimeout = 872 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 35;
                    Object[] objArr12 = new Object[1];
                    b(r14[8], (byte) ($$b & 160), (byte) (-$$a[18]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, keyRepeatTimeout, tapTimeout, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((Process.getThreadPriority(0) + 20) >> 6), 1090 - (ViewConfiguration.getWindowTouchSlop() >> 8), 52 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cMyPid = (char) (Process.myPid() >> 22);
                    int mode = View.MeasureSpec.getMode(0) + 872;
                    int i10 = 36 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    Object[] objArr13 = new Object[1];
                    b(r4[8], (byte) ($$b & 160), (byte) (-$$a[18]), objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, mode, i10, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    c(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, new char[]{3532, 54705, 15093, 4020, 41383, 7399, 52059, 38029, 21266, 26806, 37897, 24617, 39933, 5315, 16488, 23975, 54914, 17342, 25981, 846, 57470, 46610}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    c(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_title_text).substring(5, 7).codePointAt(1) - 22, new char[]{22249, 41279, 4915, 46531, 31695, 10394, 52131, 21681, 44598, 55838, 42849, 17074, 54529, 52615, 31737, 50334}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0') + 1);
                        int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                        int iRgb = (-16777181) - Color.rgb(0, 0, 0);
                        byte[] bArr2 = $$a;
                        Object[] objArr16 = new Object[1];
                        b((byte) (-bArr2[18]), (byte) (-bArr2[12]), bArr2[15], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iIndexOf, iRgb, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                        int modifierMetaStateMask = 871 - ((byte) KeyEvent.getModifierMetaStateMask());
                        int i11 = 36 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        Object[] objArr17 = new Object[1];
                        b(r3[15], r3[11], (byte) (-$$a[23]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, modifierMetaStateMask, i11, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i12 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
                    Messages_gKt = i12 % 128;
                    c = 2;
                    int i13 = i12 % 2;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i14 = ((int[]) objArr[3])[0];
        int i15 = ((int[]) objArr[c])[0];
        if (i15 == i14) {
            Object[] objArr18 = new Object[4];
            objArr18[0] = new int[1];
            objArr18[c] = new int[]{i};
            objArr18[3] = new int[]{i};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[c])[0];
            int i18 = ((int[]) objArr[3])[0];
            objArr18[1] = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i19 = ~iIdentityHashCode;
            int i20 = i16 + (-309326716) + ((311694960 | i19) * (-192)) + (((~((-690710923) | i19)) | 153184650) * (-384)) + (((~(iIdentityHashCode | 1002405882)) | (~(i19 | (-537526273))) | (~((-153184651) | iIdentityHashCode))) * 192);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr18[0])[0] = i22 ^ (i22 << 5);
            int i23 = Messages_gKt + 103;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i23 % 128;
            if (i23 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr[1];
        if (strArr2 != null) {
            int i24 = Messages_gKt + 15;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i24 % 128;
            int i25 = i24 % 2;
            for (String str : strArr2) {
                arrayList.add(str);
            }
        }
        Toast.makeText((Context) null, i15 / (((i15 - 1) * i15) % 2), 0).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i26 = ((int[]) objArr[0])[0];
        int i27 = ((int[]) objArr[2])[0];
        int i28 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i29 = ~(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_dialog_icon_description).substring(4, 5).codePointAt(0) - 419986377);
        int i30 = i26 + ((((-1019669852) + (((~(i29 | (-278151171))) | (~((-709527161) | i29))) * (-184))) + (((83956101 | (~((-793483262) | i29))) | (~((-362107272) | i29))) * 184)) - 387760312);
        int i31 = (i30 << 13) ^ i30;
        int i32 = i31 ^ (i31 >>> 17);
        ((int[]) objArr19[0])[0] = i32 ^ (i32 << 5);
    }

    static void IsEnabledMessage() {
        WakelockPlusApi = (char) 1696;
        WakelockPlusApiCompanion = (char) 24152;
        ToggleMessage = (char) 33101;
        ToggleMessageCompanion = (char) 42101;
    }

    static void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        FlutterError = new char[]{7780, 7724, 7731, 7739, 7735, 7728, 7742, 7732, 7729, 7737, 7729, 7726, 7728, 7731, 7723, 7729, 7740, 7736, 7739, 7737, 7738, 7697, 7887, 7893, 7895, 7890, 7886, 7877, 7884, 7891, 7885, 7885, 7890, 7893, 7888, 7891, 7890, 7883, 7889, 7899, 7898, 7894, 7884, 7889, 7899, 7898, 7889, 7881, 7883, 7886, 7894, 7788, 7740, 7743, 7738, 7704, 7703, 7731, 7734, 7732, 7735, 7727, 7721, 7742, 7700, 7703, 7692, 7781, 7708, 7743, 7739, 7729};
        int i5 = i3 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        IsEnabledMessageCompanion(1046558521 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_dismiss_description).substring(0, 3).codePointAt(1), SelectClause2Impl.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_headline).substring(6, 7).codePointAt(0) + 991523718, new Object[]{this}, 1046657239, -1046657238, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.zxing_msg_default_status).substring(1, 2).length() - 2072456735);
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onStart();
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        int i4 = Messages_gKt + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setRemoteConfig(FirebaseRemoteConfig firebaseRemoteConfig) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        this.remoteConfig = firebaseRemoteConfig;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setPresenter(SplashContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPresenter, "");
        this.presenter = iPresenter;
        int i4 = Messages_gKt + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setOnboardingNavigator(OnboardingNavigator onboardingNavigator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(onboardingNavigator, "");
        this.onboardingNavigator = onboardingNavigator;
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setMutex(UnauthorizedMutex unauthorizedMutex) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(unauthorizedMutex, "");
        this.mutex = unauthorizedMutex;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        int i4 = Messages_gKt + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAppsFlyerLib(AppsFlyerLib appsFlyerLib) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(appsFlyerLib, "");
        this.appsFlyerLib = appsFlyerLib;
        if (i3 == 0) {
            throw null;
        }
        int i4 = Messages_gKt + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAppPerformanceMonitor(AppPerformanceMonitor appPerformanceMonitor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(appPerformanceMonitor, "");
        this.appPerformanceMonitor = appPerformanceMonitor;
        int i4 = Messages_gKt + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAppInitTracker(AppInitTracker appInitTracker) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(appInitTracker, "");
        this.appInitTracker = appInitTracker;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
    }

    public final void setAnalytics(SplashAnalytics splashAnalytics) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(splashAnalytics, "");
        this.analytics = splashAnalytics;
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int p0, int p1, Intent p2) {
        IsEnabledMessageCompanion(DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1956785599, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 889656395, new Object[]{this, Integer.valueOf(p0), Integer.valueOf(p1), p2}, 222665667, -222665664, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_shareactionprovider_share_with).substring(7, 8).codePointAt(0) + 1401938102);
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IView
    public final void logoutUser() {
        IsEnabledMessageCompanion(DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), SelectClause2Impl.IsEnabledMessageCompanion(), new Object[]{this}, -1677627383, 1677627383, SelectClause2Impl.IsEnabledMessageCompanion());
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IView
    public final void goToPushContent(Uri p0) {
        IsEnabledMessageCompanion(SelectClause2Impl.IsEnabledMessageCompanion(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), SelectClause2Impl.IsEnabledMessageCompanion(), new Object[]{this, p0}, 650563386, -650563382, SelectClause2Impl.IsEnabledMessageCompanion());
    }

    private static final Unit ColorUtils(SplashActivity splashActivity) {
        return (Unit) IsEnabledMessageCompanion(DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{splashActivity}, 763820446, -763820444, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    static {
        WakelockPlusApiCompanioncodec2 = 0;
        IsEnabledMessage();
        ColorUtils();
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCodec + 1;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 != 0) {
            int i2 = 83 / 0;
        }
    }

    public static /* synthetic */ CustomTabsIntent $r8$lambda$ZoAQsoeCXsqA65nBqCLxQcY4bwo(SplashActivity splashActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        CustomTabsIntent customTabsIntentColorUtilsCompanion = ColorUtilsCompanion(splashActivity);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return customTabsIntentColorUtilsCompanion;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$PpwYfsSSF-RnfMg47c48z4UA4pg, reason: not valid java name */
    public static /* synthetic */ boolean m92$r8$lambda$PpwYfsSSFRnfMg47c48z4UA4pg(SplashActivity splashActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        boolean zFlutterError = FlutterError(splashActivity);
        int i4 = Messages_gKt + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return zFlutterError;
    }

    public static /* synthetic */ Unit $r8$lambda$G00PRGtd06Xld2iJgpzZT9VVshs(SplashActivity splashActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) IsEnabledMessageCompanion(DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{splashActivity}, 763820446, -763820444, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage());
        int i3 = Messages_gKt + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }
}
