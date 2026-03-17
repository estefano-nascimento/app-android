package com.adobe.marketing.mobile.services.internal.context;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.os.Bundle;
import com.adobe.marketing.mobile.services.AppContextService;
import com.adobe.marketing.mobile.services.AppState;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0005*+,-.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)"}, d2 = {"Lcom/adobe/marketing/mobile/services/internal/context/App;", "Lcom/adobe/marketing/mobile/services/AppContextService;", "<init>", "()V", "Lcom/adobe/marketing/mobile/services/AppState;", "getAppState", "()Lcom/adobe/marketing/mobile/services/AppState;", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "Landroid/net/ConnectivityManager;", "getConnectivityManager", "()Landroid/net/ConnectivityManager;", "Landroid/app/Activity;", "getCurrentActivity", "()Landroid/app/Activity;", "Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityLifecycleCallbacks;", "callback", "", "registerActivityLifecycleCallbacks", "(Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityLifecycleCallbacks;)V", "reset", MimeTypes.BASE_TYPE_APPLICATION, "setApplication", "(Landroid/app/Application;)V", "Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityTracker;", "activityTracker", "Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityTracker;", "Lcom/adobe/marketing/mobile/services/internal/context/App$AppStateTracker;", "appStateTracker", "Lcom/adobe/marketing/mobile/services/internal/context/App$AppStateTracker;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "applicationContext", "connectivityManager", "Landroid/net/ConnectivityManager;", "Lcom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleCallbacks;", "systemActivityLifecycleCallbacks", "Lcom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleCallbacks;", "ActivityLifecycleCallbacks", "ActivityTracker", "AppStateTracker", "InternalActivityLifecycleCallbacks", "InternalActivityLifecycleListener"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class App implements AppContextService {
    public static final App INSTANCE = new App();
    private static ActivityTracker activityTracker = new ActivityTracker();
    private static AppStateTracker appStateTracker = new AppStateTracker();
    private static volatile WeakReference<Application> application;
    private static volatile WeakReference<Context> applicationContext;
    private static volatile ConnectivityManager connectivityManager;
    private static InternalActivityLifecycleCallbacks systemActivityLifecycleCallbacks;

    private App() {
    }

    @Override // com.adobe.marketing.mobile.services.AppContextService
    public final void setApplication(Application application2) {
        Intrinsics.checkNotNullParameter(application2, "");
        WeakReference<Application> weakReference = application;
        if ((weakReference != null ? weakReference.get() : null) != null) {
            return;
        }
        application = new WeakReference<>(application2);
        Context applicationContext2 = application2.getApplicationContext();
        if (applicationContext2 != null) {
            applicationContext = new WeakReference<>(applicationContext2);
        }
        Object systemService = application2.getSystemService("connectivity");
        connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        InternalActivityLifecycleCallbacks internalActivityLifecycleCallbacks = new InternalActivityLifecycleCallbacks(CollectionsKt.listOf((Object[]) new InternalActivityLifecycleListener[]{activityTracker, appStateTracker}));
        systemActivityLifecycleCallbacks = internalActivityLifecycleCallbacks;
        application2.registerActivityLifecycleCallbacks(internalActivityLifecycleCallbacks);
        application2.registerComponentCallbacks(systemActivityLifecycleCallbacks);
    }

    @Override // com.adobe.marketing.mobile.services.AppContextService
    public final Application getApplication() {
        WeakReference<Application> weakReference = application;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.services.AppContextService
    public final Context getApplicationContext() {
        WeakReference<Context> weakReference = applicationContext;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.services.AppContextService
    public final Activity getCurrentActivity() {
        WeakReference<Activity> currentActivity = activityTracker.getCurrentActivity();
        if (currentActivity != null) {
            return currentActivity.get();
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.services.AppContextService
    public final AppState getAppState() {
        return appStateTracker.getAppState();
    }

    public final void registerActivityLifecycleCallbacks(ActivityLifecycleCallbacks callback) {
        Intrinsics.checkNotNullParameter(callback, "");
        activityTracker.getActivityCallbacks().add(callback);
    }

    public final void reset() {
        Application application2;
        WeakReference<Application> weakReference = application;
        if (weakReference != null && (application2 = weakReference.get()) != null) {
            application2.unregisterActivityLifecycleCallbacks(systemActivityLifecycleCallbacks);
            application2.unregisterComponentCallbacks(systemActivityLifecycleCallbacks);
        }
        application = null;
        applicationContext = null;
        systemActivityLifecycleCallbacks = null;
        connectivityManager = null;
        activityTracker = new ActivityTracker();
        appStateTracker = new AppStateTracker();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bb\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleListener;", "Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityLifecycleCallbacks;", "", FirebaseAnalytics.Param.LEVEL, "", "onTrimMemory", "(I)V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    interface InternalActivityLifecycleListener extends ActivityLifecycleCallbacks {
        void onTrimMemory(int i);

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class DefaultImpls {
            public static void onTrimMemory(InternalActivityLifecycleListener internalActivityLifecycleListener, int i) {
            }

            public static void onActivityPaused(InternalActivityLifecycleListener internalActivityLifecycleListener, Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "");
                ActivityLifecycleCallbacks.DefaultImpls.onActivityPaused(internalActivityLifecycleListener, activity);
            }

            public static void onActivityResumed(InternalActivityLifecycleListener internalActivityLifecycleListener, Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "");
                ActivityLifecycleCallbacks.DefaultImpls.onActivityResumed(internalActivityLifecycleListener, activity);
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/services/internal/context/App$AppStateTracker;", "Lcom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleListener;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "onActivityResumed", "(Landroid/app/Activity;)V", "", FirebaseAnalytics.Param.LEVEL, "onTrimMemory", "(I)V", "Lcom/adobe/marketing/mobile/services/AppState;", "appState", "Lcom/adobe/marketing/mobile/services/AppState;", "getAppState", "()Lcom/adobe/marketing/mobile/services/AppState;", "setAppState", "(Lcom/adobe/marketing/mobile/services/AppState;)V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class AppStateTracker implements InternalActivityLifecycleListener {
        public static final int $stable = 8;
        private volatile AppState appState = AppState.UNKNOWN;

        @Override // com.adobe.marketing.mobile.services.internal.context.App.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            InternalActivityLifecycleListener.DefaultImpls.onActivityPaused(this, activity);
        }

        @Override // com.adobe.marketing.mobile.services.internal.context.App.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "");
            this.appState = AppState.FOREGROUND;
        }

        @Override // com.adobe.marketing.mobile.services.internal.context.App.InternalActivityLifecycleListener
        public final void onTrimMemory(int i) {
            if (i >= 20) {
                this.appState = AppState.BACKGROUND;
            }
        }

        public final void setAppState(AppState appState) {
            Intrinsics.checkNotNullParameter(appState, "");
            this.appState = appState;
        }

        public final AppState getAppState() {
            return this.appState;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00128\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018"}, d2 = {"Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityTracker;", "Lcom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleListener;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "onActivityPaused", "(Landroid/app/Activity;)V", "onActivityResumed", "", "Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityLifecycleCallbacks;", "activityCallbacks", "Ljava/util/List;", "getActivityCallbacks", "()Ljava/util/List;", "setActivityCallbacks", "(Ljava/util/List;)V", "Ljava/lang/ref/WeakReference;", "currentActivity", "Ljava/lang/ref/WeakReference;", "getCurrentActivity", "()Ljava/lang/ref/WeakReference;", "setCurrentActivity", "(Ljava/lang/ref/WeakReference;)V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class ActivityTracker implements InternalActivityLifecycleListener {
        public static final int $stable = 8;
        private volatile List<ActivityLifecycleCallbacks> activityCallbacks = new ArrayList();
        private volatile WeakReference<Activity> currentActivity;

        @Override // com.adobe.marketing.mobile.services.internal.context.App.InternalActivityLifecycleListener
        public final void onTrimMemory(int i) {
            InternalActivityLifecycleListener.DefaultImpls.onTrimMemory(this, i);
        }

        @Override // com.adobe.marketing.mobile.services.internal.context.App.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "");
            this.currentActivity = new WeakReference<>(activity);
            Iterator<T> it = this.activityCallbacks.iterator();
            while (it.hasNext()) {
                ((ActivityLifecycleCallbacks) it.next()).onActivityResumed(activity);
            }
        }

        @Override // com.adobe.marketing.mobile.services.internal.context.App.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "");
            Iterator<T> it = this.activityCallbacks.iterator();
            while (it.hasNext()) {
                ((ActivityLifecycleCallbacks) it.next()).onActivityPaused(activity);
            }
        }

        public final void setCurrentActivity(WeakReference<Activity> weakReference) {
            this.currentActivity = weakReference;
        }

        public final void setActivityCallbacks(List<ActivityLifecycleCallbacks> list) {
            Intrinsics.checkNotNullParameter(list, "");
            this.activityCallbacks = list;
        }

        public final WeakReference<Activity> getCurrentActivity() {
            return this.currentActivity;
        }

        public final List<ActivityLifecycleCallbacks> getActivityCallbacks() {
            return this.activityCallbacks;
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!"}, d2 = {"Lcom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleCallbacks;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroid/content/ComponentCallbacks2;", "", "Lcom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleListener;", "listeners", "<init>", "(Ljava/util/List;)V", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityDestroyed", "(Landroid/app/Activity;)V", "onActivityPaused", "onActivityResumed", "outState", "onActivitySaveInstanceState", "onActivityStarted", "onActivityStopped", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "", FirebaseAnalytics.Param.LEVEL, "onTrimMemory", "(I)V", "Ljava/util/List;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class InternalActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
        private final List<InternalActivityLifecycleListener> listeners;

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public InternalActivityLifecycleCallbacks(List<? extends InternalActivityLifecycleListener> list) {
            Intrinsics.checkNotNullParameter(list, "");
            this.listeners = list;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "");
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((InternalActivityLifecycleListener) it.next()).onActivityResumed(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "");
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((InternalActivityLifecycleListener) it.next()).onActivityPaused(activity);
            }
        }

        @Override // android.content.ComponentCallbacks2
        public final void onTrimMemory(int i) {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((InternalActivityLifecycleListener) it.next()).onTrimMemory(i);
            }
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration newConfig) {
            Intrinsics.checkNotNullParameter(newConfig, "");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "");
            Intrinsics.checkNotNullParameter(outState, "");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "");
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityLifecycleCallbacks;", "", "Landroid/app/Activity;", "activity", "", "onActivityPaused", "(Landroid/app/Activity;)V", "onActivityResumed"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface ActivityLifecycleCallbacks {
        void onActivityPaused(Activity activity);

        void onActivityResumed(Activity activity);

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class DefaultImpls {
            public static void onActivityResumed(ActivityLifecycleCallbacks activityLifecycleCallbacks, Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "");
            }

            public static void onActivityPaused(ActivityLifecycleCallbacks activityLifecycleCallbacks, Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "");
            }
        }
    }

    @Override // com.adobe.marketing.mobile.services.AppContextService
    public final ConnectivityManager getConnectivityManager() {
        return connectivityManager;
    }
}
