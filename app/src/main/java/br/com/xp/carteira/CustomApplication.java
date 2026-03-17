package br.com.xp.carteira;

import android.app.Activity;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.topaz.heartbeat.Heartbeat;
import br.com.topaz.heartbeat.StartCallback;
import br.com.xp.analytics.appsflyer.IAppsFlyerConfigurator;
import br.com.xp.carteira.di.AppComponent;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xp.carteira.domain.AppPerformanceMonitor;
import br.com.xp.carteira.eventbus.CustomApplicationFlutterEventbus;
import br.com.xp.components.XPValueSelectorView;
import br.com.xp.notificationcenter.NotificationCenter;
import br.com.xp.notificationcenter.domain.AuthProvider;
import br.com.xp.notificationcenter.network.Environment;
import br.com.xp.shared.environment.IEnvironmentConfig;
import br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandler;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.analytics.LogAnalytics;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.debugging.base.shortcuts.DebuggingShortcutsKt;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.lifecycle.ApplicationLifecycleObserver;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import br.com.xpinc.xmd.XMD;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.common.base.Ascii;
import com.google.firebase.messaging.FirebaseMessaging;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import dagger.android.AndroidInjector;
import dagger.android.DaggerApplication;
import dagger.android.DispatchingAndroidInjector;
import io.reactivex.functions.Consumer;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import o.ICustomTabsService;
import o._CREATION;
import okhttp3.internal.tls.BasicTrustRootIndex;
import org.koin.android.ext.koin.KoinExtKt;
import org.koin.core.KoinApplication;
import org.koin.core.context.ContextFunctionsKt;
import org.koin.core.context.GlobalContext;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ¬\u00012\u00020\u0001:\u0004¬\u0001\u00ad\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\f\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0003J\u0017\u0010\f\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020$H\u0002¢\u0006\u0004\b\f\u0010&R(\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u00100\u001a\b\u0012\u0004\u0012\u00020/0'8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R\"\u00104\u001a\u0002038\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010e\u001a\u00020d8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010s\u001a\u00020r8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\"\u0010z\u001a\u00020y8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR*\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0007@\u0007X\u0087.¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R*\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0007@\u0007X\u0087.¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R*\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0007@\u0007X\u0087.¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R*\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0007@\u0007X\u0087.¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0018\u0010\u009e\u0001\u001a\u00030\u009c\u00018BX\u0083\u0084\u0002¢\u0006\u0007\n\u0005\b\f\u0010\u009d\u0001R\u0018\u0010\u0005\u001a\u00030\u009f\u00018\u0002@\u0002X\u0083.¢\u0006\u0007\n\u0005\b\r\u0010 \u0001R*\u0010¢\u0001\u001a\u00030¡\u00018\u0007@\u0007X\u0087.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R \u0010«\u0001\u001a\u00030¨\u00018CX\u0083\u0084\u0002¢\u0006\u000f\n\u0005\b\u0005\u0010\u009d\u0001\u001a\u0006\b©\u0001\u0010ª\u0001"}, d2 = {"Lbr/com/xp/carteira/CustomApplication;", "Ldagger/android/DaggerApplication;", "<init>", "()V", "Ldagger/android/AndroidInjector;", "IsEnabledMessageCompanion", "()Ldagger/android/AndroidInjector;", "", "onCreate", "onLowMemory", "onTerminate", "ToggleMessageCompanion", "FlutterError", "ColorUtilsCompanion", "ICustomTabsServiceDefault", "ICustomTabsService", "WakelockPlusApiCompanionExternalSyntheticLambda0", "_BOUNDARY", "_CREATION", "ICustomTabsCallback", "ICustomTabsCallbackDefault", "", "WakelockPlusApiCompanion", "()Ljava/lang/String;", "CoroutineDebuggingKt", "ArtificialStackFrames", "Lbr/com/xp/notificationcenter/network/Environment;", "WakelockPlusApi", "()Lbr/com/xp/notificationcenter/network/Environment;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Messages_gKt", "p0", "", "p1", "(Ljava/lang/String;Ljava/lang/CharSequence;)V", "WakelockPlusApiCodec", "", "", "(Ljava/lang/Throwable;)Z", "Ldagger/android/DispatchingAndroidInjector;", "Landroid/content/BroadcastReceiver;", "receiverDispatchingAndroidInjector", "Ldagger/android/DispatchingAndroidInjector;", "getReceiverDispatchingAndroidInjector", "()Ldagger/android/DispatchingAndroidInjector;", "setReceiverDispatchingAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "Landroid/app/Service;", "receiverServiceDispatchingAndroidInjector", "getReceiverServiceDispatchingAndroidInjector", "setReceiverServiceDispatchingAndroidInjector", "Lbr/com/xp/analytics/appsflyer/IAppsFlyerConfigurator;", "appsFlyerConfigurator", "Lbr/com/xp/analytics/appsflyer/IAppsFlyerConfigurator;", "getAppsFlyerConfigurator", "()Lbr/com/xp/analytics/appsflyer/IAppsFlyerConfigurator;", "setAppsFlyerConfigurator", "(Lbr/com/xp/analytics/appsflyer/IAppsFlyerConfigurator;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "selectedEnvironment", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "getSelectedEnvironment", "()Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "setSelectedEnvironment", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)V", "Lbr/com/xp/shared/environment/IEnvironmentConfig;", "environmentConfig", "Lbr/com/xp/shared/environment/IEnvironmentConfig;", "getEnvironmentConfig", "()Lbr/com/xp/shared/environment/IEnvironmentConfig;", "setEnvironmentConfig", "(Lbr/com/xp/shared/environment/IEnvironmentConfig;)V", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "selectedFlavor", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "getSelectedFlavor", "()Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "setSelectedFlavor", "(Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)V", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "authProvider", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "getAuthProvider", "()Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "setAuthProvider", "(Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;)V", "Lbr/com/xpinc/mobile/commons/lifecycle/ApplicationLifecycleObserver;", "appLifecycle", "Lbr/com/xpinc/mobile/commons/lifecycle/ApplicationLifecycleObserver;", "getAppLifecycle", "()Lbr/com/xpinc/mobile/commons/lifecycle/ApplicationLifecycleObserver;", "setAppLifecycle", "(Lbr/com/xpinc/mobile/commons/lifecycle/ApplicationLifecycleObserver;)V", "Landroid/app/Application$ActivityLifecycleCallbacks;", "activityLifecycleCallbacks", "Landroid/app/Application$ActivityLifecycleCallbacks;", "getActivityLifecycleCallbacks", "()Landroid/app/Application$ActivityLifecycleCallbacks;", "setActivityLifecycleCallbacks", "(Landroid/app/Application$ActivityLifecycleCallbacks;)V", "Lbr/com/xpinc/mobile/commons/analytics/LogAnalytics;", "logAnalytics", "Lbr/com/xpinc/mobile/commons/analytics/LogAnalytics;", "getLogAnalytics", "()Lbr/com/xpinc/mobile/commons/analytics/LogAnalytics;", "setLogAnalytics", "(Lbr/com/xpinc/mobile/commons/analytics/LogAnalytics;)V", "Lbr/com/xpinc/commons/exceptionhandler/handler/ExceptionHandler;", "exceptionHandler", "Lbr/com/xpinc/commons/exceptionhandler/handler/ExceptionHandler;", "getExceptionHandler", "()Lbr/com/xpinc/commons/exceptionhandler/handler/ExceptionHandler;", "setExceptionHandler", "(Lbr/com/xpinc/commons/exceptionhandler/handler/ExceptionHandler;)V", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "userSessionManager", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "getUserSessionManager", "()Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "setUserSessionManager", "(Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;)V", "Lbr/com/xp/carteira/eventbus/CustomApplicationFlutterEventbus;", "eventbus", "Lbr/com/xp/carteira/eventbus/CustomApplicationFlutterEventbus;", "getEventbus", "()Lbr/com/xp/carteira/eventbus/CustomApplicationFlutterEventbus;", "setEventbus", "(Lbr/com/xp/carteira/eventbus/CustomApplicationFlutterEventbus;)V", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "deeplinkCache", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "getDeeplinkCache", "()Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "setDeeplinkCache", "(Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;)V", "Landroid/content/SharedPreferences;", "preferences", "Landroid/content/SharedPreferences;", "getPreferences", "()Landroid/content/SharedPreferences;", "setPreferences", "(Landroid/content/SharedPreferences;)V", "Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", MessagingConstants.ContentCard.UIKeys.ADOBE, "Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", "getAdobe", "()Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", "setAdobe", "(Lbr/com/xpinc/mobile/commons/adobe/IAdobe;)V", "Lretrofit2/converter/scalars/ScalarsConverterFactory;", "Lkotlin/Lazy;", "ColorUtils", "Lbr/com/xp/carteira/di/AppComponent;", "Lbr/com/xp/carteira/di/AppComponent;", "Lbr/com/xp/carteira/domain/AppPerformanceMonitor;", "appPerformanceMonitor", "Lbr/com/xp/carteira/domain/AppPerformanceMonitor;", "getAppPerformanceMonitor", "()Lbr/com/xp/carteira/domain/AppPerformanceMonitor;", "setAppPerformanceMonitor", "(Lbr/com/xp/carteira/domain/AppPerformanceMonitor;)V", "Lkotlinx/coroutines/CoroutineScope;", "ToggleMessage", "()Lkotlinx/coroutines/CoroutineScope;", "IsEnabledMessage", "Companion", "GlobalOrientationManager"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomApplication extends DaggerApplication {
    private static char[] ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private AppComponent IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xp.carteira.CustomApplication$$ExternalSyntheticLambda8
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ScalarsConverterFactory scalarsConverterFactory$r8$lambda$gjgwJAvcdDJz28M22wCiJJ2npdI = CustomApplication.$r8$lambda$gjgwJAvcdDJz28M22wCiJJ2npdI();
            int i4 = IsEnabledMessage + 39;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 50 / 0;
            }
            return scalarsConverterFactory$r8$lambda$gjgwJAvcdDJz28M22wCiJJ2npdI;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xp.carteira.CustomApplication$$ExternalSyntheticLambda9
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                CustomApplication.m78$r8$lambda$sL6fAsIQPAonEoxtoVrD60ZQEI();
                obj.hashCode();
                throw null;
            }
            CoroutineScope coroutineScopeM78$r8$lambda$sL6fAsIQPAonEoxtoVrD60ZQEI = CustomApplication.m78$r8$lambda$sL6fAsIQPAonEoxtoVrD60ZQEI();
            int i3 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return coroutineScopeM78$r8$lambda$sL6fAsIQPAonEoxtoVrD60ZQEI;
            }
            throw null;
        }
    });

    @Inject
    public Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;

    @Inject
    public IAdobe adobe;

    @Inject
    public ApplicationLifecycleObserver appLifecycle;

    @Inject
    public AppPerformanceMonitor appPerformanceMonitor;

    @Inject
    public IAppsFlyerConfigurator appsFlyerConfigurator;

    @Inject
    public BearerProviderSession authProvider;

    @Inject
    public IDeeplinkCache deeplinkCache;

    @Inject
    public IEnvironmentConfig environmentConfig;

    @Inject
    public CustomApplicationFlutterEventbus eventbus;

    @Inject
    public ExceptionHandler exceptionHandler;

    @Inject
    public LogAnalytics logAnalytics;

    @Inject
    public SharedPreferences preferences;

    @Inject
    public DispatchingAndroidInjector<BroadcastReceiver> receiverDispatchingAndroidInjector;

    @Inject
    public DispatchingAndroidInjector<Service> receiverServiceDispatchingAndroidInjector;

    @Inject
    public IReporter reporter;

    @Inject
    public SelectedEnvironment selectedEnvironment;

    @Inject
    public SelectedFlavor selectedFlavor;

    @Inject
    public UserSessionManager userSessionManager;
    private static final byte[] $$c = {Ascii.ESC, 106, -47, 60};
    private static final int $$d = 128;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {72, -116, 71, 34, -46, 1, -5, -5, Ascii.ESC, -33, 9, -5, -9, 46, -46, 0, -5, Ascii.CR, -15, 3, -8, -1, -46, 1, -5, -5, Ascii.ESC, -33, 9, -5, -9, -44, 44, -43, Ascii.VT, -3, -12, 5, -1, Ascii.NAK, -26, -16, -2, 16, -8, 0};
    private static final int $$b = 171;
    private static int ToggleMessage = 0;
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r7, byte r8, int r9) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 1
            int r9 = r9 + 104
            int r8 = r8 + 4
            byte[] r0 = br.com.xp.carteira.CustomApplication.$$c
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r9
            r5 = r2
            r9 = r8
            goto L29
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L21
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L21:
            int r8 = r8 + 1
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r6
        L29:
            int r8 = -r8
            int r8 = r8 + r3
            r3 = r5
            r6 = r9
            r9 = r8
            r8 = r6
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.CustomApplication.$$e(int, byte, int):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i;
        int i9 = (~(i7 | i5)) | (~(i7 | i8));
        int i10 = ~i5;
        int i11 = (~(i | i10 | i6)) | i9;
        int i12 = ~(i8 | i10);
        int i13 = i5 + i6 + i2 + ((-1228711472) * i4) + ((-141981132) * i3);
        int i14 = i13 * i13;
        int i15 = (((-639131287) * i5) - 2072313856) + (1118068377 * i6) + (i11 * (-1268883816)) + ((-1757199664) * i9) + ((-1268883816) * i12) + ((-1908015104) * i2) + ((-287309824) * i4) + ((-1573388288) * i3) + ((-2138374144) * i14);
        int i16 = ((i5 * (-646461497)) - 273503129) + (i6 * (-646460521)) + (i11 * 488) + (i9 * (-976)) + (i12 * 488) + (i2 * (-646461009)) + (i4 * 1623110960) + (i3 * (-2035004020)) + (i14 * 33882112);
        int i17 = i15 + (i16 * i16 * (-1051394048));
        if (i17 == 1) {
            return IsEnabledMessage(objArr);
        }
        if (i17 == 2) {
            return FlutterError(objArr);
        }
        if (i17 != 3) {
            return i17 != 4 ? i17 != 5 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
        }
        CustomApplication customApplication = (CustomApplication) objArr[0];
        int i18 = 2 % 2;
        int i19 = WakelockPlusApi + 11;
        IsEnabledMessage = i19 % 128;
        int i20 = i19 % 2;
        customApplication.getSelectedEnvironment().ColorUtils(customApplication.getEnvironmentConfig().Messages_gKt());
        int i21 = WakelockPlusApi + 41;
        IsEnabledMessage = i21 % 128;
        int i22 = i21 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002c -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(short r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r0 = 19 - r6
            int r8 = r8 * 9
            int r8 = 30 - r8
            byte[] r1 = br.com.xp.carteira.CustomApplication.$$a
            int r7 = r7 * 6
            int r7 = 73 - r7
            byte[] r0 = new byte[r0]
            int r6 = 18 - r6
            r2 = 0
            if (r1 != 0) goto L19
            r4 = r6
            r7 = r8
            r3 = r2
            goto L30
        L19:
            r3 = r2
            r5 = r8
            r8 = r7
            r7 = r5
        L1d:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r7 = r7 + 1
            if (r3 != r6) goto L2c
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L2c:
            int r3 = r3 + 1
            r4 = r1[r7]
        L30:
            int r4 = -r4
            int r8 = r8 + r4
            int r8 = r8 + (-2)
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.CustomApplication.b(short, byte, int, java.lang.Object[]):void");
    }

    public static final /* synthetic */ void access$clearDeeplinkCache(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        customApplication.FlutterError();
        int i4 = IsEnabledMessage + 37;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void access$clearSession(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        customApplication.ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 121;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ String access$getInstallationId(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strWakelockPlusApiCompanion = customApplication.WakelockPlusApiCompanion();
        int i4 = WakelockPlusApi + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 90 / 0;
        }
        return strWakelockPlusApiCompanion;
    }

    public static final /* synthetic */ void access$initAppsFlyer(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        customApplication.Messages_gKt();
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
    }

    public static final /* synthetic */ void access$listenEventbus(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(new Object[]{customApplication}, XPValueSelectorView.FlutterError(), BasicTrustRootIndex.IsEnabledMessageCompanion(), BasicTrustRootIndex.IsEnabledMessageCompanion(), XPValueSelectorView.FlutterError(), 2125488049, -2125488048);
        int i4 = IsEnabledMessage + 71;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void access$rulesToSkipHandlerRx(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        customApplication.WakelockPlusApiCodec();
        int i4 = IsEnabledMessage + 1;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void access$setEnvironment(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(new Object[]{customApplication}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(0) + 738533864, BasicTrustRootIndex.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_notification_channel_name).substring(0, 9).length() - 193630199, BasicTrustRootIndex.IsEnabledMessageCompanion(), -2016403284, 2016403287);
        } else {
            FlutterError(new Object[]{customApplication}, 738533864 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(0), BasicTrustRootIndex.IsEnabledMessageCompanion(), (-193630199) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_notification_channel_name).substring(0, 9).length(), BasicTrustRootIndex.IsEnabledMessageCompanion(), -2016403284, 2016403287);
            throw null;
        }
    }

    public static final /* synthetic */ void access$setupActivitiesListener(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        customApplication.WakelockPlusApiCompanionExternalSyntheticLambda0();
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
    }

    public static final /* synthetic */ void access$setupAdobe(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        customApplication.ArtificialStackFrames();
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 63;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void access$setupFirebase(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackDefault();
        int i4 = WakelockPlusApi + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
    }

    public static final /* synthetic */ void access$setupHeartBeat(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        customApplication._CREATION();
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 65;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void access$setupKoin(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(new Object[]{customApplication}, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), BasicTrustRootIndex.IsEnabledMessageCompanion(), 1001816710, -1001816705);
        int i4 = IsEnabledMessage + 67;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void access$setupNotification(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        customApplication.CoroutineDebuggingKt();
        if (i3 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void access$setupXmd(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        customApplication.ICustomTabsCallback();
        if (i3 != 0) {
            int i4 = 8 / 0;
        }
    }

    public static final /* synthetic */ void access$startDebugging(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(new Object[]{customApplication}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(1) + 1879714046, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -1831945160, 1831945160);
        int i4 = WakelockPlusApi + 45;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
    }

    public static final /* synthetic */ void access$startExceptionHandling(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        customApplication.ICustomTabsServiceDefault();
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 48 / 0;
        }
    }

    public final DispatchingAndroidInjector<BroadcastReceiver> getReceiverDispatchingAndroidInjector() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        DispatchingAndroidInjector<BroadcastReceiver> dispatchingAndroidInjector = this.receiverDispatchingAndroidInjector;
        if (dispatchingAndroidInjector == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return dispatchingAndroidInjector;
        }
        throw null;
    }

    public final DispatchingAndroidInjector<Service> getReceiverServiceDispatchingAndroidInjector() {
        int i = 2 % 2;
        DispatchingAndroidInjector<Service> dispatchingAndroidInjector = this.receiverServiceDispatchingAndroidInjector;
        if (dispatchingAndroidInjector == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 95;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return dispatchingAndroidInjector;
    }

    public final IAppsFlyerConfigurator getAppsFlyerConfigurator() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        IAppsFlyerConfigurator iAppsFlyerConfigurator = this.appsFlyerConfigurator;
        if (iAppsFlyerConfigurator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i3 + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iAppsFlyerConfigurator;
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        IReporter iReporter = this.reporter;
        if (iReporter != null) {
            return iReporter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = IsEnabledMessage + 115;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final SelectedEnvironment getSelectedEnvironment() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SelectedEnvironment selectedEnvironment = this.selectedEnvironment;
        if (selectedEnvironment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return selectedEnvironment;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xp.carteira.CustomApplication.IsEnabledMessage + 99;
        br.com.xp.carteira.CustomApplication.WakelockPlusApi = r1 % 128;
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
    public final br.com.xp.shared.environment.IEnvironmentConfig getEnvironmentConfig() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.CustomApplication.IsEnabledMessage
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xp.carteira.CustomApplication.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xp.shared.environment.IEnvironmentConfig r1 = r3.environmentConfig
            r2 = 81
            int r2 = r2 / 0
            if (r1 == 0) goto L1c
            goto L1b
        L17:
            br.com.xp.shared.environment.IEnvironmentConfig r1 = r3.environmentConfig
            if (r1 == 0) goto L1c
        L1b:
            return r1
        L1c:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xp.carteira.CustomApplication.IsEnabledMessage
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xp.carteira.CustomApplication.WakelockPlusApi = r2
            int r1 = r1 % r0
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.CustomApplication.getEnvironmentConfig():br.com.xp.shared.environment.IEnvironmentConfig");
    }

    public final SelectedFlavor getSelectedFlavor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        SelectedFlavor selectedFlavor = this.selectedFlavor;
        Object obj = null;
        if (selectedFlavor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 95;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return selectedFlavor;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if ((r2 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        r2 = r2 + 27;
        br.com.xp.carteira.CustomApplication.IsEnabledMessage = r2 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession getAuthProvider() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.CustomApplication.IsEnabledMessage
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xp.carteira.CustomApplication.WakelockPlusApi = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L18
            br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession r1 = r5.authProvider
            r4 = 69
            int r4 = r4 / 0
            if (r1 == 0) goto L2a
            goto L1c
        L18:
            br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession r1 = r5.authProvider
            if (r1 == 0) goto L2a
        L1c:
            int r2 = r2 + 27
            int r4 = r2 % 128
            br.com.xp.carteira.CustomApplication.IsEnabledMessage = r4
            int r2 = r2 % r0
            if (r2 != 0) goto L26
            return r1
        L26:
            r3.hashCode()
            throw r3
        L2a:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.CustomApplication.getAuthProvider():br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession");
    }

    public final ApplicationLifecycleObserver getAppLifecycle() {
        int i = 2 % 2;
        ApplicationLifecycleObserver applicationLifecycleObserver = this.appLifecycle;
        if (applicationLifecycleObserver != null) {
            int i2 = WakelockPlusApi + 63;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 92 / 0;
            }
            return applicationLifecycleObserver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = WakelockPlusApi + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 52 / 0;
        }
        return null;
    }

    public final Application.ActivityLifecycleCallbacks getActivityLifecycleCallbacks() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.activityLifecycleCallbacks;
        if (activityLifecycleCallbacks != null) {
            return activityLifecycleCallbacks;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = IsEnabledMessage + 19;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final LogAnalytics getLogAnalytics() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        LogAnalytics logAnalytics = this.logAnalytics;
        if (logAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 5;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return logAnalytics;
    }

    public final ExceptionHandler getExceptionHandler() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ExceptionHandler exceptionHandler = this.exceptionHandler;
        if (exceptionHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 99;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
        return exceptionHandler;
    }

    public final UserSessionManager getUserSessionManager() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        UserSessionManager userSessionManager = this.userSessionManager;
        if (userSessionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return userSessionManager;
        }
        obj.hashCode();
        throw null;
    }

    public final CustomApplicationFlutterEventbus getEventbus() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        CustomApplicationFlutterEventbus customApplicationFlutterEventbus = this.eventbus;
        if (customApplicationFlutterEventbus == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 13;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return customApplicationFlutterEventbus;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xp.carteira.CustomApplication.WakelockPlusApi + 35;
        br.com.xp.carteira.CustomApplication.IsEnabledMessage = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        if ((r1 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r1 = r1 + 29;
        br.com.xp.carteira.CustomApplication.WakelockPlusApi = r1 % 128;
        r1 = r1 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache getDeeplinkCache() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.CustomApplication.IsEnabledMessage
            int r2 = r1 + 57
            int r3 = r2 % 128
            br.com.xp.carteira.CustomApplication.WakelockPlusApi = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L17
            br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache r2 = r4.deeplinkCache
            r3 = 54
            int r3 = r3 / 0
            if (r2 == 0) goto L23
            goto L1b
        L17:
            br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache r2 = r4.deeplinkCache
            if (r2 == 0) goto L23
        L1b:
            int r1 = r1 + 29
            int r3 = r1 % 128
            br.com.xp.carteira.CustomApplication.WakelockPlusApi = r3
            int r1 = r1 % r0
            return r2
        L23:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xp.carteira.CustomApplication.WakelockPlusApi
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xp.carteira.CustomApplication.IsEnabledMessage = r2
            int r1 = r1 % r0
            r0 = 0
            if (r1 != 0) goto L35
            return r0
        L35:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.CustomApplication.getDeeplinkCache():br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache");
    }

    public final SharedPreferences getPreferences() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        SharedPreferences sharedPreferences = this.preferences;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 87;
        int i6 = i5 % 128;
        IsEnabledMessage = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 79;
        WakelockPlusApi = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 21 / 0;
        }
        return sharedPreferences;
    }

    public final IAdobe getAdobe() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        IAdobe iAdobe = this.adobe;
        if (iAdobe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i3 + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iAdobe;
        }
        throw null;
    }

    private static final ScalarsConverterFactory WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ScalarsConverterFactory.ColorUtilsCompanion();
            throw null;
        }
        ScalarsConverterFactory scalarsConverterFactoryColorUtilsCompanion = ScalarsConverterFactory.ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 79;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return scalarsConverterFactoryColorUtilsCompanion;
    }

    public final AppPerformanceMonitor getAppPerformanceMonitor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AppPerformanceMonitor appPerformanceMonitor = this.appPerformanceMonitor;
        if (appPerformanceMonitor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 65;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return appPerformanceMonitor;
        }
        throw null;
    }

    private final CoroutineScope ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CoroutineScope coroutineScope = (CoroutineScope) this.IsEnabledMessage.getValue();
        int i4 = WakelockPlusApi + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return coroutineScope;
    }

    private static final CoroutineScope ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return CoroutineScopeKt.ColorUtils();
        }
        CoroutineScopeKt.ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CustomApplication customApplication = (CustomApplication) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AppComponent appComponentColorUtils = DaggerAppComponent.ColorUtilsCompanion().FlutterError(customApplication).ColorUtils();
        customApplication.IsEnabledMessageCompanion = appComponentColorUtils;
        appComponentColorUtils.FlutterError(customApplication);
        AppComponent appComponent = customApplication.IsEnabledMessageCompanion;
        if (appComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessage + 97;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            appComponent = null;
        }
        return appComponent;
    }

    /* JADX INFO: renamed from: br.com.xp.carteira.CustomApplication$onCreate$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CustomApplication.kt", FlutterError = "br.com.xp.carteira.CustomApplication$onCreate$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {179}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: br.com.xp.carteira.CustomApplication$onCreate$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CustomApplication.kt", FlutterError = "br.com.xp.carteira.CustomApplication$onCreate$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {181}, ToggleMessage = {}, ToggleMessageCompanion = {})
        static final class C01351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;
            int ColorUtils;
            final /* synthetic */ CustomApplication FlutterError;
            private /* synthetic */ Object IsEnabledMessage;

            /* JADX INFO: renamed from: br.com.xp.carteira.CustomApplication$onCreate$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CustomApplication.kt", FlutterError = "br.com.xp.carteira.CustomApplication$onCreate$1$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class C01361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                private static int FlutterError = 1;
                private static int IsEnabledMessage;
                int ColorUtils;
                final /* synthetic */ CustomApplication ColorUtilsCompanion;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 15;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.ColorUtils != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = IsEnabledMessage + 85;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    ResultKt.throwOnFailure(obj);
                    CustomApplication.access$initAppsFlyer(this.ColorUtilsCompanion);
                    Unit unit = Unit.INSTANCE;
                    if (i5 == 0) {
                        int i6 = 38 / 0;
                    }
                    return unit;
                }

                private Object FlutterError(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    int i = 2 % 2;
                    int i2 = FlutterError + 51;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    Object objInvokeSuspend = ((C01361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    int i4 = IsEnabledMessage + 95;
                    FlutterError = i4 % 128;
                    if (i4 % 2 != 0) {
                        return objInvokeSuspend;
                    }
                    throw null;
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 3;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    Object objFlutterError = FlutterError(coroutineScope, continuation);
                    int i4 = IsEnabledMessage + 43;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return objFlutterError;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    int i = 2 % 2;
                    C01361 c01361 = new C01361(this.ColorUtilsCompanion, continuation);
                    int i2 = IsEnabledMessage + 27;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    return c01361;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01361(CustomApplication customApplication, Continuation<? super C01361> continuation) {
                    super(2, continuation);
                    this.ColorUtilsCompanion = customApplication;
                }
            }

            /* JADX INFO: renamed from: br.com.xp.carteira.CustomApplication$onCreate$1$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CustomApplication.kt", FlutterError = "br.com.xp.carteira.CustomApplication$onCreate$1$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;
                int FlutterError;
                final /* synthetic */ CustomApplication IsEnabledMessageCompanion;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 55;
                    ColorUtilsCompanion = i2 % 128;
                    Object obj2 = null;
                    if (i2 % 2 == 0) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        throw null;
                    }
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.FlutterError != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    CustomApplication.access$setupHeartBeat(this.IsEnabledMessageCompanion);
                    Unit unit = Unit.INSTANCE;
                    int i3 = ColorUtils + 15;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        return unit;
                    }
                    obj2.hashCode();
                    throw null;
                }

                private Object IsEnabledMessageCompanion(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 117;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Object objInvokeSuspend = ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    int i4 = ColorUtilsCompanion + 123;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    return objInvokeSuspend;
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 3;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(coroutineScope, continuation);
                    int i4 = ColorUtilsCompanion + 37;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 21 / 0;
                    }
                    return objIsEnabledMessageCompanion;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    int i = 2 % 2;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.IsEnabledMessageCompanion, continuation);
                    int i2 = ColorUtils + 119;
                    ColorUtilsCompanion = i2 % 128;
                    if (i2 % 2 == 0) {
                        int i3 = 52 / 0;
                    }
                    return anonymousClass2;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(CustomApplication customApplication, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.IsEnabledMessageCompanion = customApplication;
                }
            }

            /* JADX INFO: renamed from: br.com.xp.carteira.CustomApplication$onCreate$1$1$3, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CustomApplication.kt", FlutterError = "br.com.xp.carteira.CustomApplication$onCreate$1$1$3", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;
                int ColorUtils;
                final /* synthetic */ CustomApplication ColorUtilsCompanion;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 123;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.ColorUtils != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = IsEnabledMessageCompanion + 79;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    ResultKt.throwOnFailure(obj);
                    CustomApplication.access$setupXmd(this.ColorUtilsCompanion);
                    Unit unit = Unit.INSTANCE;
                    if (i5 == 0) {
                        return unit;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }

                private Object ColorUtils(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 25;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    Object objInvokeSuspend = ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    int i4 = IsEnabledMessage + 71;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        return objInvokeSuspend;
                    }
                    throw null;
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 43;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Object objColorUtils = ColorUtils(coroutineScope, continuation);
                    int i4 = IsEnabledMessage + 91;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return objColorUtils;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    int i = 2 % 2;
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.ColorUtilsCompanion, continuation);
                    int i2 = IsEnabledMessageCompanion + 77;
                    IsEnabledMessage = i2 % 128;
                    if (i2 % 2 == 0) {
                        return anonymousClass3;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(CustomApplication customApplication, Continuation<? super AnonymousClass3> continuation) {
                    super(2, continuation);
                    this.ColorUtilsCompanion = customApplication;
                }
            }

            /* JADX INFO: renamed from: br.com.xp.carteira.CustomApplication$onCreate$1$1$4, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CustomApplication.kt", FlutterError = "br.com.xp.carteira.CustomApplication$onCreate$1$1$4", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;
                final /* synthetic */ CustomApplication ColorUtils;
                int IsEnabledMessageCompanion;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    int i = 2 % 2;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.IsEnabledMessageCompanion != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = IsEnabledMessage + 107;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    ResultKt.throwOnFailure(obj);
                    CustomApplication.access$setupFirebase(this.ColorUtils);
                    Unit unit = Unit.INSTANCE;
                    int i4 = IsEnabledMessage + 103;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return unit;
                }

                private Object FlutterError(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 41;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Object objInvokeSuspend = ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    int i4 = ColorUtilsCompanion + 113;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 76 / 0;
                    }
                    return objInvokeSuspend;
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 41;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Object objFlutterError = FlutterError(coroutineScope, continuation);
                    int i4 = ColorUtilsCompanion + 99;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 == 0) {
                        return objFlutterError;
                    }
                    throw null;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    int i = 2 % 2;
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.ColorUtils, continuation);
                    int i2 = IsEnabledMessage + 39;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return anonymousClass4;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(CustomApplication customApplication, Continuation<? super AnonymousClass4> continuation) {
                    super(2, continuation);
                    this.ColorUtils = customApplication;
                }
            }

            /* JADX INFO: renamed from: br.com.xp.carteira.CustomApplication$onCreate$1$1$5, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CustomApplication.kt", FlutterError = "br.com.xp.carteira.CustomApplication$onCreate$1$1$5", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;
                int FlutterError;
                final /* synthetic */ CustomApplication IsEnabledMessageCompanion;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 95;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.FlutterError != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    CustomApplication.access$setupAdobe(this.IsEnabledMessageCompanion);
                    Unit unit = Unit.INSTANCE;
                    int i4 = IsEnabledMessage + 15;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return unit;
                }

                private Object ColorUtils(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 15;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    AnonymousClass5 anonymousClass5 = (AnonymousClass5) create(coroutineScope, continuation);
                    if (i3 != 0) {
                        anonymousClass5.invokeSuspend(Unit.INSTANCE);
                        throw null;
                    }
                    Object objInvokeSuspend = anonymousClass5.invokeSuspend(Unit.INSTANCE);
                    int i4 = ColorUtilsCompanion + 111;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    return objInvokeSuspend;
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 77;
                    IsEnabledMessage = i2 % 128;
                    CoroutineScope coroutineScope2 = coroutineScope;
                    Continuation<? super Unit> continuation2 = continuation;
                    if (i2 % 2 != 0) {
                        ColorUtils(coroutineScope2, continuation2);
                        throw null;
                    }
                    Object objColorUtils = ColorUtils(coroutineScope2, continuation2);
                    int i3 = ColorUtilsCompanion + 55;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 == 0) {
                        return objColorUtils;
                    }
                    throw null;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    int i = 2 % 2;
                    AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.IsEnabledMessageCompanion, continuation);
                    int i2 = ColorUtilsCompanion + 9;
                    IsEnabledMessage = i2 % 128;
                    if (i2 % 2 == 0) {
                        return anonymousClass5;
                    }
                    throw null;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass5(CustomApplication customApplication, Continuation<? super AnonymousClass5> continuation) {
                    super(2, continuation);
                    this.IsEnabledMessageCompanion = customApplication;
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = 2 % 2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.ColorUtils;
                try {
                    if (i2 != 0) {
                        int i3 = ColorUtilsCompanion + 45;
                        IsEnabledMessageCompanion = i3 % 128;
                        if (i3 % 2 != 0 ? i2 != 1 : i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        int i4 = IsEnabledMessageCompanion + 91;
                        ColorUtilsCompanion = i4 % 128;
                        int i5 = i4 % 2;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        CoroutineScope coroutineScope = (CoroutineScope) this.IsEnabledMessage;
                        Deferred[] deferredArr = {BuildersKt__Builders_commonKt.IsEnabledMessageCompanion$default(coroutineScope, null, null, new C01361(this.FlutterError, null), 3, null), BuildersKt__Builders_commonKt.IsEnabledMessageCompanion$default(coroutineScope, null, null, new AnonymousClass2(this.FlutterError, null), 3, null), BuildersKt__Builders_commonKt.IsEnabledMessageCompanion$default(coroutineScope, null, null, new AnonymousClass3(this.FlutterError, null), 3, null), BuildersKt__Builders_commonKt.IsEnabledMessageCompanion$default(coroutineScope, null, null, new AnonymousClass4(this.FlutterError, null), 3, null), BuildersKt__Builders_commonKt.IsEnabledMessageCompanion$default(coroutineScope, null, null, new AnonymousClass5(this.FlutterError, null), 3, null)};
                        this.ColorUtils = 1;
                        obj = AwaitKt.IsEnabledMessageCompanion(deferredArr, this);
                        if (obj == coroutine_suspended) {
                            int i6 = ColorUtilsCompanion + 117;
                            IsEnabledMessageCompanion = i6 % 128;
                            int i7 = i6 % 2;
                            return coroutine_suspended;
                        }
                    }
                    return obj;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    this.FlutterError.getReporter().FlutterError(e2);
                    return Unit.INSTANCE;
                }
            }

            private Object IsEnabledMessage(CoroutineScope coroutineScope, Continuation<Object> continuation) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 43;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Object objInvokeSuspend = ((C01351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                int i4 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return objInvokeSuspend;
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 109;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Object objIsEnabledMessage = IsEnabledMessage(coroutineScope, continuation);
                int i4 = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 53 / 0;
                }
                return objIsEnabledMessage;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                int i = 2 % 2;
                C01351 c01351 = new C01351(this.FlutterError, continuation);
                c01351.IsEnabledMessage = obj;
                C01351 c013512 = c01351;
                int i2 = IsEnabledMessageCompanion + 111;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return c013512;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01351(CustomApplication customApplication, Continuation<? super C01351> continuation) {
                super(2, continuation);
                this.FlutterError = customApplication;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = 2 % 2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.IsEnabledMessageCompanion;
            Object obj2 = null;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                CustomApplication.access$setEnvironment(CustomApplication.this);
                CustomApplication.access$rulesToSkipHandlerRx(CustomApplication.this);
                CustomApplication.access$startExceptionHandling(CustomApplication.this);
                CustomApplication.access$setupNotification(CustomApplication.this);
                CustomApplication.access$setupKoin(CustomApplication.this);
                CustomApplication.this.registerActivityLifecycleCallbacks(new GlobalOrientationManager());
                CustomApplication.access$clearDeeplinkCache(CustomApplication.this);
                CustomApplication.access$clearSession(CustomApplication.this);
                CustomApplication.access$startDebugging(CustomApplication.this);
                CustomApplication.access$setupActivitiesListener(CustomApplication.this);
                CustomApplication.access$listenEventbus(CustomApplication.this);
                this.IsEnabledMessageCompanion = 1;
                if (BuildersKt.IsEnabledMessageCompanion(Dispatchers.IsEnabledMessageCompanion(), new C01351(CustomApplication.this, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = FlutterError + 69;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    int i4 = 71 / 0;
                } else {
                    ResultKt.throwOnFailure(obj);
                }
            }
            CustomApplication.this.getAppPerformanceMonitor().ColorUtilsCompanion("application_on_create");
            Unit unit = Unit.INSTANCE;
            int i5 = FlutterError + 75;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return unit;
            }
            obj2.hashCode();
            throw null;
        }

        private Object FlutterError(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = ColorUtils + 65;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create(coroutineScope, continuation);
            Unit unit = Unit.INSTANCE;
            if (i3 == 0) {
                anonymousClass1.invokeSuspend(unit);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Object objInvokeSuspend = anonymousClass1.invokeSuspend(unit);
            int i4 = FlutterError + 45;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 83 / 0;
            }
            return objInvokeSuspend;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = FlutterError + 29;
            ColorUtils = i2 % 128;
            CoroutineScope coroutineScope2 = coroutineScope;
            Continuation<? super Unit> continuation2 = continuation;
            if (i2 % 2 == 0) {
                return FlutterError(coroutineScope2, continuation2);
            }
            FlutterError(coroutineScope2, continuation2);
            throw null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int i = 2 % 2;
            AnonymousClass1 anonymousClass1 = CustomApplication.this.new AnonymousClass1(continuation);
            int i2 = FlutterError + 71;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return anonymousClass1;
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }
    }

    private static void a(boolean z, int[] iArr, byte[] bArr, Object[] objArr) throws Throwable {
        int i = 2 % 2;
        _CREATION _creation = new _CREATION();
        int i2 = 0;
        int i3 = iArr[0];
        int i4 = 1;
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        char[] cArr = ColorUtils;
        int i8 = 65428;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i9 = 0;
            while (i9 < length) {
                try {
                    Object[] objArr2 = new Object[i4];
                    objArr2[i2] = Integer.valueOf(cArr[i9]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        char cCombineMeasuredStates = (char) (View.combineMeasuredStates(i2, i2) + i8);
                        int longPressTimeout = 3080 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        int iAlpha = Color.alpha(i2) + 40;
                        byte b = (byte) i2;
                        byte b2 = (byte) (b - 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, longPressTimeout, iAlpha, -452356506, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE});
                    }
                    cArr2[i9] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i9++;
                    i2 = 0;
                    i4 = 1;
                    i8 = 65428;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i3, cArr3, 0, i5);
        if (bArr != null) {
            int i10 = $10 + 25;
            $11 = i10 % 128;
            int i11 = i10 % 2;
            char[] cArr4 = new char[i5];
            _creation.FlutterError = 0;
            char c = 0;
            while (_creation.FlutterError < i5) {
                if (bArr[_creation.FlutterError] == 1) {
                    int i12 = _creation.FlutterError;
                    Object[] objArr3 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-1316338894);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 - 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0')), 981 - TextUtils.getOffsetBefore("", 0), 48 - (ViewConfiguration.getTouchSlop() >> 8), 1245306614, false, $$e(b3, b4, (byte) (-b4)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i12] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                } else {
                    int i13 = _creation.FlutterError;
                    Object[] objArr4 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1757979146);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), (ViewConfiguration.getTapTimeout() >> 16) + 220, 27 - (ViewConfiguration.getPressedStateDuration() >> 16), -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i13] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                }
                c = cArr4[_creation.FlutterError];
                Object[] objArr5 = {_creation, _creation};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils4 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = (byte) (b5 - 1);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (View.MeasureSpec.getMode(0) + 65428), Color.rgb(0, 0, 0) + 16780296, 40 - (ViewConfiguration.getPressedStateDuration() >> 16), 1584975169, false, $$e(b5, b6, (byte) (b6 + 3)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i7 > 0) {
            int i14 = $11 + 51;
            $10 = i14 % 128;
            int i15 = i14 % 2;
            char[] cArr5 = new char[i5];
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i16 = i5 - i7;
            System.arraycopy(cArr5, 0, cArr3, i16, i7);
            System.arraycopy(cArr5, i7, cArr3, 0, i16);
        }
        if (z) {
            int i17 = $10 + 97;
            $11 = i17 % 128;
            int i18 = i17 % 2;
            char[] cArr6 = new char[i5];
            int i19 = 0;
            while (true) {
                _creation.FlutterError = i19;
                if (_creation.FlutterError >= i5) {
                    break;
                }
                cArr6[_creation.FlutterError] = cArr3[(i5 - _creation.FlutterError) - 1];
                i19 = _creation.FlutterError + 1;
            }
            cArr3 = cArr6;
        }
        if (i6 > 0) {
            int i20 = $11 + 49;
            $10 = i20 % 128;
            int i21 = i20 % 2;
            int i22 = 0;
            loop3: while (true) {
                _creation.FlutterError = i22;
                while (_creation.FlutterError < i5) {
                    int i23 = $10 + 105;
                    $11 = i23 % 128;
                    if (i23 % 2 == 0) {
                        cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] + iArr[5]);
                        _creation.FlutterError %= 0;
                    }
                }
                cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] - iArr[2]);
                i22 = _creation.FlutterError + 1;
            }
        }
        String str = new String(cArr3);
        int i24 = $10 + 45;
        $11 = i24 % 128;
        if (i24 % 2 == 0) {
            throw null;
        }
        objArr[0] = str;
    }

    @Override // dagger.android.DaggerApplication, android.app.Application
    public final void onCreate() throws Throwable {
        int i = 2 % 2;
        Callback.onCreate(this);
        super.onCreate();
        Object[] objArr = new Object[1];
        a(true, new int[]{0, 16, 67, 0}, new byte[]{1, 1, 0, 1, 0, 0, 0, 1, 1, 1, 1, 0, 1, 1, 1, 1}, objArr);
        Class<?> cls = Class.forName((String) objArr[0]);
        Object[] objArr2 = new Object[1];
        a(false, new int[]{16, 13, 0, 5}, new byte[]{0, 0, 1, 0, 1, 1, 0, 1, 0, 1, 1, 0, 0}, objArr2);
        Thread thread = (Thread) cls.getMethod((String) objArr2[0], new Class[0]).invoke(null, new Object[0]);
        Object[] objArr3 = new Object[1];
        a(true, new int[]{0, 16, 67, 0}, new byte[]{1, 1, 0, 1, 0, 0, 0, 1, 1, 1, 1, 0, 1, 1, 1, 1}, objArr3);
        Class<?> cls2 = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        a(false, new int[]{29, 13, 65, 0}, new byte[]{0, 0, 1, 1, 1, 1, 0, 0, 1, 0, 1, 0, 0}, objArr4);
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) cls2.getMethod((String) objArr4[0], new Class[0]).invoke(thread, new Object[0]);
        try {
            Object objColorUtils = ICustomTabsService.ColorUtils(-1261693423);
            if (objColorUtils == null) {
                char deadChar = (char) (49854 - KeyEvent.getDeadChar(0, 0));
                int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 1253;
                int gidForName = 37 - Process.getGidForName("");
                byte[] bArr = $$a;
                Object[] objArr5 = new Object[1];
                b(bArr[15], bArr[5], bArr[19], objArr5);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(deadChar, iResolveSizeAndState, gidForName, 1333758933, false, (String) objArr5[0], new Class[0]);
            }
            Object[] objArr6 = (Object[]) ((Method) objColorUtils).invoke(null, null);
            Object[] objArr7 = new Object[1];
            a(false, new int[]{42, 27, 32, 0}, new byte[]{0, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 1, 0, 1, 0, 0, 0, 1, 1, 0, 0, 1, 0}, objArr7);
            Class<?> cls3 = Class.forName((String) objArr7[0]);
            Object[] objArr8 = new Object[1];
            a(false, new int[]{69, 12, 0, 0}, new byte[]{1, 0, 1, 1, 1, 1, 0, 0, 1, 1, 0, 0}, objArr8);
            Method method = cls3.getMethod((String) objArr8[0], new Class[0]);
            Object objColorUtils2 = ICustomTabsService.ColorUtils(-1266959655);
            if (objColorUtils2 == null) {
                char cIndexOf = (char) (TextUtils.indexOf("", "", 0) + 52089);
                int i2 = 514 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 29;
                byte[] bArr2 = $$a;
                byte b = bArr2[19];
                byte b2 = bArr2[5];
                Object[] objArr9 = new Object[1];
                b(b, b2, b2, objArr9);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i2, iIndexOf, 1338517277, false, (String) objArr9[0], null);
            }
            ((Field) objColorUtils2).setInt(null, 0);
            int length = stackTraceElementArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTraceElementArr[i3];
                int length2 = objArr6.length;
                int i4 = 0;
                while (i4 < length2) {
                    if (objArr6[i4].equals((String) method.invoke(stackTraceElement, new Object[0]))) {
                        int i5 = IsEnabledMessage + 47;
                        WakelockPlusApi = i5 % 128;
                        int i6 = i5 % 2;
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(-1266959655);
                        if (objColorUtils3 == null) {
                            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 52090);
                            int iMakeMeasureSpec = 513 - View.MeasureSpec.makeMeasureSpec(0, 0);
                            int scrollBarFadeDuration = 28 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            byte[] bArr3 = $$a;
                            byte b3 = bArr3[19];
                            byte b4 = bArr3[5];
                            Object[] objArr10 = new Object[1];
                            b(b3, b4, b4, objArr10);
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iMakeMeasureSpec, scrollBarFadeDuration, 1338517277, false, (String) objArr10[0], null);
                        }
                        ((Field) objColorUtils3).setInt(null, 1);
                        int i7 = WakelockPlusApi + 91;
                        IsEnabledMessage = i7 % 128;
                        int i8 = i7 % 2;
                    } else {
                        i4++;
                        int i9 = WakelockPlusApi + 9;
                        IsEnabledMessage = i9 % 128;
                        int i10 = i9 % 2;
                    }
                }
                i3++;
            }
            Object objColorUtils4 = ICustomTabsService.ColorUtils(-1406590426);
            if (objColorUtils4 == null) {
                char minimumFlingVelocity = (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 49854);
                int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1253;
                int i11 = 37 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                byte[] bArr4 = $$a;
                byte b5 = bArr4[5];
                byte b6 = bArr4[15];
                Object[] objArr11 = new Object[1];
                b(b5, b6, b6, objArr11);
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, doubleTapTimeout, i11, 1469759458, false, (String) objArr11[0], null);
            }
            ((Field) objColorUtils4).set(null, -1L);
            getAppPerformanceMonitor().IsEnabledMessage("rico");
            AppPerformanceMonitor.ColorUtilsCompanion(1641977173, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -1641977173, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{getAppPerformanceMonitor(), "application_on_create"});
            long jCurrentTimeMillis = System.currentTimeMillis();
            getAppLifecycle().ColorUtils();
            getAppPerformanceMonitor().ColorUtilsCompanion("application_setup_app_observer", System.currentTimeMillis() - jCurrentTimeMillis);
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(ToggleMessage(), null, null, new AnonymousClass1(null), 3, null);
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onLowMemory() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onLowMemory();
        CoroutineScopeKt.IsEnabledMessage(ToggleMessage(), (CancellationException) null);
        int i4 = WakelockPlusApi + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Application
    public final void onTerminate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            getEventbus().IsEnabledMessage();
            super.onTerminate();
        } else {
            getEventbus().IsEnabledMessage();
            super.onTerminate();
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CustomApplication customApplication = (CustomApplication) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        customApplication.getEventbus().FlutterError();
        int i4 = WakelockPlusApi + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        getDeeplinkCache().ColorUtils("");
        int i4 = IsEnabledMessage + 113;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        getExceptionHandler().FlutterError();
        int i4 = IsEnabledMessage + 29;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        final CustomApplication customApplication = (CustomApplication) objArr[0];
        int i = 2 % 2;
        new Function0() { // from class: br.com.xp.carteira.CustomApplication$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CustomApplication customApplication2 = this.FlutterError;
                if (i4 == 0) {
                    return CustomApplication.$r8$lambda$S0wCzjkawdwUQRK2WiV8TyHRfk8(customApplication2);
                }
                CustomApplication.$r8$lambda$S0wCzjkawdwUQRK2WiV8TyHRfk8(customApplication2);
                throw null;
            }
        };
        DebuggingShortcutsKt.ColorUtils(customApplication);
        int i2 = WakelockPlusApi + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customApplication, "");
        customApplication.getLogAnalytics().IsEnabledMessageCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        registerActivityLifecycleCallbacks(getActivityLifecycleCallbacks());
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final CustomApplication customApplication = (CustomApplication) objArr[0];
        int i = 2 % 2;
        ContextFunctionsKt.IsEnabledMessageCompanion(new GlobalContext(), new Function1() { // from class: br.com.xp.carteira.CustomApplication$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 67;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CustomApplication customApplication2 = this.IsEnabledMessage;
                KoinApplication koinApplication = (KoinApplication) obj;
                if (i4 != 0) {
                    return CustomApplication.m77$r8$lambda$rpcCq8BTHYxor7DIDpY4XBts_c(customApplication2, koinApplication);
                }
                CustomApplication.m77$r8$lambda$rpcCq8BTHYxor7DIDpY4XBts_c(customApplication2, koinApplication);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 35;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 62 / 0;
        }
        return null;
    }

    private static final Unit IsEnabledMessage(CustomApplication customApplication, KoinApplication koinApplication) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customApplication, "");
        Intrinsics.checkNotNullParameter(koinApplication, "");
        KoinExtKt.IsEnabledMessageCompanion(koinApplication, customApplication);
        KoinExtKt.IsEnabledMessage(koinApplication);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 81;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void _CREATION() {
        int i = 2 % 2;
        Heartbeat.start(this, getEnvironmentConfig().FlutterError(), new StartCallback() { // from class: br.com.xp.carteira.CustomApplication$setupHeartBeat$1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // br.com.topaz.heartbeat.StartCallback
            public final void onFailure(int p0) {
                int i2 = 2 % 2;
                IReporter reporter = this.IsEnabledMessage.getReporter();
                StringBuilder sb = new StringBuilder();
                sb.append(p0);
                sb.append(" error start heartbeat");
                reporter.FlutterError(new Throwable(sb.toString()));
                int i3 = ColorUtilsCompanion + 35;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 86 / 0;
                }
            }

            @Override // br.com.topaz.heartbeat.StartCallback
            public final void onSuccess(int p0) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            }
        });
        int i2 = WakelockPlusApi + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xp/carteira/CustomApplication$Companion;", "", "<init>", "()V", "", "p0", "FlutterError", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static String FlutterError(String p0) {
            String str = "3";
            int i = 2 % 2;
            if (p0 == null) {
                return AdkSettings.PLATFORM_TYPE_MOBILE;
            }
            switch (p0.hashCode()) {
                case 48:
                    p0.equals(AdkSettings.PLATFORM_TYPE_MOBILE);
                    int i2 = IsEnabledMessageCompanion + 97;
                    FlutterError = i2 % 128;
                    if (i2 % 2 != 0) {
                        return AdkSettings.PLATFORM_TYPE_MOBILE;
                    }
                    int i3 = 3 % 3;
                    return AdkSettings.PLATFORM_TYPE_MOBILE;
                case 49:
                    str = "1";
                    if (!p0.equals("1")) {
                        return AdkSettings.PLATFORM_TYPE_MOBILE;
                    }
                    return str;
                case 50:
                    if (!p0.equals("2")) {
                        return AdkSettings.PLATFORM_TYPE_MOBILE;
                    }
                    return "2";
                case 51:
                    if (!p0.equals("3")) {
                        int i4 = IsEnabledMessageCompanion + 117;
                        FlutterError = i4 % 128;
                        if (i4 % 2 != 0) {
                            return AdkSettings.PLATFORM_TYPE_MOBILE;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    return str;
                case 52:
                    if (!p0.equals("4")) {
                        return AdkSettings.PLATFORM_TYPE_MOBILE;
                    }
                    return "2";
                case 53:
                    if (!p0.equals("5")) {
                        return AdkSettings.PLATFORM_TYPE_MOBILE;
                    }
                    return "2";
                default:
                    return AdkSettings.PLATFORM_TYPE_MOBILE;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void ICustomTabsCallback() {
        XMD.Environment environment;
        int i = 2 % 2;
        try {
            if (WhenMappings.$EnumSwitchMapping$0[getSelectedEnvironment().IsEnabledMessageCompanion().ToggleMessage().ordinal()] != 1) {
                environment = XMD.Environment.IsEnabledMessageCompanion;
            } else {
                int i2 = WakelockPlusApi + 21;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                environment = XMD.Environment.IsEnabledMessage;
                int i4 = IsEnabledMessage + 125;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
            }
            new XMD.Builder().IsEnabledMessageCompanion(environment).FlutterError(new CustomApplication$setupXmd$1(this));
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "");
            XMD.Builder.ColorUtils(applicationContext);
        } catch (Exception unused) {
        }
    }

    private static void ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            FirebaseMessaging.getInstance().subscribeToTopic("PUSH_RC");
            return;
        }
        FirebaseMessaging.getInstance().subscribeToTopic("PUSH_RC");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final String WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        UserSessionManager userSessionManager = getUserSessionManager();
        if (i3 == 0) {
            return userSessionManager.ColorUtils();
        }
        userSessionManager.ColorUtils();
        throw null;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\f"}, d2 = {"Lbr/com/xp/carteira/CustomApplication$GlobalOrientationManager;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", "Landroid/app/Activity;", "p0", "Landroid/os/Bundle;", "p1", "", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "onActivityDestroyed"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class GlobalOrientationManager implements Application.ActivityLifecycleCallbacks {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity p0, Bundle p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (Build.VERSION.SDK_INT != 26) {
                int i4 = IsEnabledMessage + 5;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                p0.setRequestedOrientation(1);
            }
            int i6 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 85;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int i4 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int i4 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (i3 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (i3 != 0) {
                throw null;
            }
            int i4 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (i3 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int i4 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 19 / 0;
            }
        }
    }

    private final void CoroutineDebuggingKt() {
        int i = 2 % 2;
        AuthProvider authProvider = new AuthProvider() { // from class: br.com.xp.carteira.CustomApplication$setupNotification$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // br.com.xp.notificationcenter.domain.AuthProvider
            public final String IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 45;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    this.FlutterError.getAuthProvider().FlutterError();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                String strFlutterError = this.FlutterError.getAuthProvider().FlutterError();
                int i4 = IsEnabledMessage + 59;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return strFlutterError;
            }
        };
        Environment environmentWakelockPlusApi = WakelockPlusApi();
        SelectedFlavor selectedFlavor = getSelectedFlavor();
        Moshi moshiBuild = new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build();
        Intrinsics.checkNotNullExpressionValue(moshiBuild, "");
        NotificationCenter.init$default(NotificationCenter.ColorUtils, this, authProvider, environmentWakelockPlusApi, selectedFlavor, null, null, null, moshiBuild, false, 368, null);
        String string = getString(br.com.rico.mobile.R.string.channel_general);
        Intrinsics.checkNotNullExpressionValue(string, "");
        FlutterError(AdkSettings.PLATFORM_TYPE_MOBILE, string);
        String string2 = getString(br.com.rico.mobile.R.string.channel_terms);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        FlutterError("1", string2);
        String string3 = getString(br.com.rico.mobile.R.string.channel_orders);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        FlutterError("2", string3);
        String string4 = getString(br.com.rico.mobile.R.string.channel_news);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        FlutterError("3", string4);
        int i2 = IsEnabledMessage + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ArtificialStackFrames() {
        int i = 2 % 2;
        getAdobe().FlutterError();
        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener() { // from class: br.com.xp.carteira.CustomApplication$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CustomApplication.$r8$lambda$LeWuqLyyfEel765ypK3yJbypRIk(this.IsEnabledMessage, task);
                int i5 = FlutterError + 99;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = WakelockPlusApi + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessage(CustomApplication customApplication, Task task) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customApplication, "");
        Intrinsics.checkNotNullParameter(task, "");
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            IAdobe adobe = customApplication.getAdobe();
            Intrinsics.checkNotNull(str);
            adobe.IsEnabledMessage(str);
        }
        int i4 = WakelockPlusApi + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final Environment WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Environment environmentToggleMessage = getEnvironmentConfig().ToggleMessage();
        int i4 = IsEnabledMessage + 71;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return environmentToggleMessage;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        getAppsFlyerConfigurator().FlutterError();
        if (i3 != 0) {
            int i4 = 96 / 0;
        }
    }

    private final void FlutterError(String p0, CharSequence p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (Build.VERSION.SDK_INT >= 26) {
            CustomApplication$$ExternalSyntheticApiModelOutline0.m80m();
            NotificationChannel notificationChannelM = CustomApplication$$ExternalSyntheticApiModelOutline0.m(p0, p1, 4);
            CustomApplication$$ExternalSyntheticApiModelOutline0.m(notificationChannelM, p1.toString());
            CustomApplication$$ExternalSyntheticApiModelOutline0.m((NotificationManager) getSystemService(NotificationManager.class), notificationChannelM);
            int i4 = IsEnabledMessage + 121;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 79 / 0;
        }
    }

    private final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        final Function1 function1 = new Function1() { // from class: br.com.xp.carteira.CustomApplication$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 125;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CustomApplication customApplication = this.ColorUtilsCompanion;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return CustomApplication.$r8$lambda$3ZTX92vAIt_aUZWxiV_4zn106SU(customApplication, th);
                }
                CustomApplication.$r8$lambda$3ZTX92vAIt_aUZWxiV_4zn106SU(customApplication, th);
                throw null;
            }
        };
        RxJavaPlugins.ColorUtilsCompanion((Consumer<? super Throwable>) new Consumer() { // from class: br.com.xp.carteira.CustomApplication$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                CustomApplication.$r8$lambda$pijlj1kJHglNQMJG_XChic__S2E(function1, obj);
                int i5 = FlutterError + 21;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xp.carteira.CustomApplication r21, java.lang.Throwable r22) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.CustomApplication.IsEnabledMessage(br.com.xp.carteira.CustomApplication, java.lang.Throwable):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r6) {
        /*
            r0 = 0
            r6 = r6[r0]
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            r1 = 2
            int r2 = r1 % r1
            boolean r2 = r6 instanceof io.reactivex.exceptions.UndeliverableException
            r3 = 1
            if (r2 != 0) goto L41
            boolean r2 = r6 instanceof java.net.SocketException
            if (r2 != 0) goto L41
            boolean r2 = r6 instanceof io.reactivex.exceptions.OnErrorNotImplementedException
            if (r2 != 0) goto L41
            int r2 = br.com.xp.carteira.CustomApplication.WakelockPlusApi
            int r4 = r2 + 39
            int r5 = r4 % 128
            br.com.xp.carteira.CustomApplication.IsEnabledMessage = r5
            int r4 = r4 % r1
            if (r4 != 0) goto L3d
            boolean r4 = r6 instanceof rico.com.br.library.bull.socketsdk.connection.socket.error.BullConnectionRequiredException
            if (r4 != 0) goto L41
            int r4 = r2 + 115
            int r5 = r4 % 128
            br.com.xp.carteira.CustomApplication.IsEnabledMessage = r5
            int r4 = r4 % r1
            boolean r4 = r6 instanceof rico.com.br.library.bull.socketsdk.connection.socket.error.SocketDisconnectedException
            if (r4 == r3) goto L41
            boolean r6 = r6 instanceof rico.com.br.library.bull.socketsdk.connection.socket.error.SocketSendRequestException
            if (r6 != 0) goto L41
            int r2 = r2 + 123
            int r6 = r2 % 128
            br.com.xp.carteira.CustomApplication.IsEnabledMessage = r6
            int r2 = r2 % r1
            if (r2 == 0) goto L42
            goto L41
        L3d:
            boolean r6 = r6 instanceof rico.com.br.library.bull.socketsdk.connection.socket.error.BullConnectionRequiredException
            r6 = 0
            throw r6
        L41:
            r0 = r3
        L42:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.CustomApplication.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences.Editor editorEdit = getPreferences().edit();
        editorEdit.remove("session_id_key");
        editorEdit.remove("cached_sync_id");
        editorEdit.apply();
        int i4 = IsEnabledMessage + 5;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // dagger.android.DaggerApplication, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object[] objArr = new Object[1];
        a(true, new int[]{0, 16, 67, 0}, new byte[]{1, 1, 0, 1, 0, 0, 0, 1, 1, 1, 1, 0, 1, 1, 1, 1}, objArr);
        Class<?> cls = Class.forName((String) objArr[0]);
        Object[] objArr2 = new Object[1];
        a(false, new int[]{16, 13, 0, 5}, new byte[]{0, 0, 1, 0, 1, 1, 0, 1, 0, 1, 1, 0, 0}, objArr2);
        Thread thread = (Thread) cls.getMethod((String) objArr2[0], new Class[0]).invoke(null, new Object[0]);
        Object[] objArr3 = new Object[1];
        a(true, new int[]{0, 16, 67, 0}, new byte[]{1, 1, 0, 1, 0, 0, 0, 1, 1, 1, 1, 0, 1, 1, 1, 1}, objArr3);
        Class<?> cls2 = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        a(false, new int[]{29, 13, 65, 0}, new byte[]{0, 0, 1, 1, 1, 1, 0, 0, 1, 0, 1, 0, 0}, objArr4);
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) cls2.getMethod((String) objArr4[0], new Class[0]).invoke(thread, new Object[0]);
        try {
            Object objColorUtils = ICustomTabsService.ColorUtils(-1261693423);
            if (objColorUtils == null) {
                char packedPositionGroup = (char) (ExpandableListView.getPackedPositionGroup(0L) + 49854);
                int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 1253;
                int iIndexOf = TextUtils.indexOf("", "", 0, 0) + 38;
                byte[] bArr = $$a;
                Object[] objArr5 = new Object[1];
                b(bArr[15], bArr[5], bArr[19], objArr5);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, scrollBarSize, iIndexOf, 1333758933, false, (String) objArr5[0], new Class[0]);
            }
            Object[] objArr6 = (Object[]) ((Method) objColorUtils).invoke(null, null);
            Object[] objArr7 = new Object[1];
            a(false, new int[]{42, 27, 32, 0}, new byte[]{0, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 1, 0, 1, 0, 0, 0, 1, 1, 0, 0, 1, 0}, objArr7);
            Class<?> cls3 = Class.forName((String) objArr7[0]);
            Object[] objArr8 = new Object[1];
            a(false, new int[]{69, 12, 0, 0}, new byte[]{1, 0, 1, 1, 1, 1, 0, 0, 1, 1, 0, 0}, objArr8);
            Method method = cls3.getMethod((String) objArr8[0], new Class[0]);
            Object objColorUtils2 = ICustomTabsService.ColorUtils(-1266959655);
            if (objColorUtils2 == null) {
                char scrollBarFadeDuration = (char) (52089 - (ViewConfiguration.getScrollBarFadeDuration() >> 16));
                int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 513;
                int tapTimeout = 28 - (ViewConfiguration.getTapTimeout() >> 16);
                byte[] bArr2 = $$a;
                byte b = bArr2[19];
                byte b2 = bArr2[5];
                Object[] objArr9 = new Object[1];
                b(b, b2, b2, objArr9);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, iResolveOpacity, tapTimeout, 1338517277, false, (String) objArr9[0], null);
            }
            ((Field) objColorUtils2).setInt(null, 0);
            int length = stackTraceElementArr.length;
            int i2 = IsEnabledMessage + 61;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTraceElementArr[i4];
                int length2 = objArr6.length;
                int i5 = 0;
                while (i5 < length2) {
                    int i6 = IsEnabledMessage + 93;
                    WakelockPlusApi = i6 % 128;
                    int i7 = i6 % 2;
                    if (!objArr6[i5].equals((String) method.invoke(stackTraceElement, new Object[0]))) {
                        i5++;
                        int i8 = WakelockPlusApi + 31;
                        IsEnabledMessage = i8 % 128;
                        int i9 = i8 % 2;
                    } else {
                        int i10 = IsEnabledMessage + 115;
                        WakelockPlusApi = i10 % 128;
                        int i11 = i10 % 2;
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(-1266959655);
                        if (objColorUtils3 == null) {
                            char defaultSize = (char) (52089 - View.getDefaultSize(0, 0));
                            int i12 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 512;
                            int mode = 28 - View.MeasureSpec.getMode(0);
                            byte[] bArr3 = $$a;
                            byte b3 = bArr3[19];
                            byte b4 = bArr3[5];
                            Object[] objArr10 = new Object[1];
                            b(b3, b4, b4, objArr10);
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, i12, mode, 1338517277, false, (String) objArr10[0], null);
                        }
                        ((Field) objColorUtils3).setInt(null, 1);
                    }
                }
                i4++;
            }
            Object objColorUtils4 = ICustomTabsService.ColorUtils(-1406590426);
            if (objColorUtils4 == null) {
                char maximumDrawingCacheSize = (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 49854);
                int i13 = 1254 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                int iIndexOf2 = 37 - TextUtils.indexOf((CharSequence) "", '0');
                byte[] bArr4 = $$a;
                byte b5 = bArr4[5];
                byte b6 = bArr4[15];
                Object[] objArr11 = new Object[1];
                b(b5, b6, b6, objArr11);
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, i13, iIndexOf2, 1469759458, false, (String) objArr11[0], null);
            }
            ((Field) objColorUtils4).set(null, -1L);
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    static void IsEnabledMessage() {
        ColorUtils = new char[]{7694, 7928, 7931, 7923, 7917, 7932, 7897, 7888, 7920, 7927, 7924, 7885, 7895, 7923, 7923, 7925, 7785, 7728, 7734, 7742, 7743, 7742, 7729, 7726, 7727, 7734, 7732, 7724, 7737, 7689, 7930, 7920, 7929, 7929, 7926, 7934, 7925, 7933, 7929, 7927, 7934, 7928, 7704, 7896, 7894, 7894, 7738, 7728, 7899, 7898, 7895, 7735, 7741, 7902, 7895, 7903, 7898, 7714, 7902, 7892, 7903, 7897, 7720, 7717, 7893, 7892, 7892, 7892, 7884, 7790, 7739, 7729, 7686, 7690, 7739, 7735, 7726, 7741, 7690, 7738, 7732};
    }

    public final void setUserSessionManager(UserSessionManager userSessionManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(userSessionManager, "");
        this.userSessionManager = userSessionManager;
        int i4 = IsEnabledMessage + 15;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setSelectedFlavor(SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        this.selectedFlavor = selectedFlavor;
        int i4 = WakelockPlusApi + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSelectedEnvironment(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectedEnvironment, "");
        this.selectedEnvironment = selectedEnvironment;
        int i4 = IsEnabledMessage + 67;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        int i4 = IsEnabledMessage + 107;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setReceiverServiceDispatchingAndroidInjector(DispatchingAndroidInjector<Service> dispatchingAndroidInjector) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dispatchingAndroidInjector, "");
        this.receiverServiceDispatchingAndroidInjector = dispatchingAndroidInjector;
        int i4 = IsEnabledMessage + 31;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setReceiverDispatchingAndroidInjector(DispatchingAndroidInjector<BroadcastReceiver> dispatchingAndroidInjector) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dispatchingAndroidInjector, "");
        this.receiverDispatchingAndroidInjector = dispatchingAndroidInjector;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setPreferences(SharedPreferences sharedPreferences) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.preferences = sharedPreferences;
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
    }

    public final void setLogAnalytics(LogAnalytics logAnalytics) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(logAnalytics, "");
        this.logAnalytics = logAnalytics;
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 37;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setExceptionHandler(ExceptionHandler exceptionHandler) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(exceptionHandler, "");
        this.exceptionHandler = exceptionHandler;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setEventbus(CustomApplicationFlutterEventbus customApplicationFlutterEventbus) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customApplicationFlutterEventbus, "");
        this.eventbus = customApplicationFlutterEventbus;
        if (i3 != 0) {
            int i4 = 56 / 0;
        }
    }

    public final void setEnvironmentConfig(IEnvironmentConfig iEnvironmentConfig) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iEnvironmentConfig, "");
        this.environmentConfig = iEnvironmentConfig;
        int i4 = WakelockPlusApi + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setDeeplinkCache(IDeeplinkCache iDeeplinkCache) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iDeeplinkCache, "");
        this.deeplinkCache = iDeeplinkCache;
        int i4 = WakelockPlusApi + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
    }

    public final void setAuthProvider(BearerProviderSession bearerProviderSession) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        this.authProvider = bearerProviderSession;
        int i4 = WakelockPlusApi + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAppsFlyerConfigurator(IAppsFlyerConfigurator iAppsFlyerConfigurator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAppsFlyerConfigurator, "");
        this.appsFlyerConfigurator = iAppsFlyerConfigurator;
        int i4 = IsEnabledMessage + 29;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAppPerformanceMonitor(AppPerformanceMonitor appPerformanceMonitor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(appPerformanceMonitor, "");
        this.appPerformanceMonitor = appPerformanceMonitor;
        int i4 = IsEnabledMessage + 111;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAppLifecycle(ApplicationLifecycleObserver applicationLifecycleObserver) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(applicationLifecycleObserver, "");
        this.appLifecycle = applicationLifecycleObserver;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setAdobe(IAdobe iAdobe) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAdobe, "");
        this.adobe = iAdobe;
        int i4 = WakelockPlusApi + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
    }

    public final void setActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(activityLifecycleCallbacks, "");
        this.activityLifecycleCallbacks = activityLifecycleCallbacks;
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        int i5 = WakelockPlusApi + 97;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
    }

    @Override // dagger.android.DaggerApplication
    public final AndroidInjector<? extends DaggerApplication> IsEnabledMessageCompanion() {
        return (AndroidInjector) FlutterError(new Object[]{this}, XPValueSelectorView.FlutterError(), (-821968549) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_quiz_with_title).substring(2, 3).length(), BasicTrustRootIndex.IsEnabledMessageCompanion(), XPValueSelectorView.FlutterError(), -1753098461, 1753098463);
    }

    private final void ICustomTabsService() {
        FlutterError(new Object[]{this}, 1879714046 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(1), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -1831945160, 1831945160);
    }

    private final void _BOUNDARY() {
        FlutterError(new Object[]{this}, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), BasicTrustRootIndex.IsEnabledMessageCompanion(), 1001816710, -1001816705);
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        FlutterError(new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(0) + 738533864, BasicTrustRootIndex.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_notification_channel_name).substring(0, 9).length() - 193630199, BasicTrustRootIndex.IsEnabledMessageCompanion(), -2016403284, 2016403287);
    }

    private final void ToggleMessageCompanion() {
        FlutterError(new Object[]{this}, XPValueSelectorView.FlutterError(), BasicTrustRootIndex.IsEnabledMessageCompanion(), BasicTrustRootIndex.IsEnabledMessageCompanion(), XPValueSelectorView.FlutterError(), 2125488049, -2125488048);
    }

    private static boolean FlutterError(Throwable p0) {
        return ((Boolean) FlutterError(new Object[]{p0}, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -1892247350, 1892247354)).booleanValue();
    }

    static {
        WakelockPlusApiCompanion = 1;
        IsEnabledMessage();
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 73;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$sL6fAsIQPAonEoxtoVrD-60ZQEI, reason: not valid java name */
    public static /* synthetic */ CoroutineScope m78$r8$lambda$sL6fAsIQPAonEoxtoVrD60ZQEI() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CoroutineScope coroutineScopeColorUtils = ColorUtils();
        int i3 = WakelockPlusApi + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return coroutineScopeColorUtils;
    }

    /* JADX INFO: renamed from: $r8$lambda$rpcCq8BTHYx-or7DIDpY4XBts_c, reason: not valid java name */
    public static /* synthetic */ Unit m77$r8$lambda$rpcCq8BTHYxor7DIDpY4XBts_c(CustomApplication customApplication, KoinApplication koinApplication) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(customApplication, koinApplication);
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void $r8$lambda$pijlj1kJHglNQMJG_XChic__S2E(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        int i5 = WakelockPlusApi + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ ScalarsConverterFactory $r8$lambda$gjgwJAvcdDJz28M22wCiJJ2npdI() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ScalarsConverterFactory scalarsConverterFactoryWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        int i4 = WakelockPlusApi + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return scalarsConverterFactoryWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ Unit $r8$lambda$S0wCzjkawdwUQRK2WiV8TyHRfk8(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(customApplication);
        int i4 = WakelockPlusApi + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[EnvironmentType.values().length];
            try {
                iArr[EnvironmentType.ColorUtils.ordinal()] = 1;
                int i = FlutterError + 45;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = FlutterError + 1;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public static /* synthetic */ void $r8$lambda$LeWuqLyyfEel765ypK3yJbypRIk(CustomApplication customApplication, Task task) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(customApplication, task);
        if (i3 != 0) {
            int i4 = 88 / 0;
        }
        int i5 = IsEnabledMessage + 23;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$3ZTX92vAIt_aUZWxiV_4zn106SU(CustomApplication customApplication, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(customApplication, th);
        int i4 = IsEnabledMessage + 103;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }
}
