package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import androidx.collection.ArraySet;
import androidx.core.app.AppLocalesStorageHelper;
import androidx.core.os.LocaleListCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AppCompatDelegate {
    static SerialExecutor FlutterError = new SerialExecutor(new ThreadPerTaskExecutor());
    private static int ColorUtils = -100;
    private static LocaleListCompat Messages_gKt = null;
    private static LocaleListCompat ToggleMessageCompanion = null;
    private static Boolean WakelockPlusApiCompanion = null;
    private static boolean WakelockPlusApi = false;
    private static final ArraySet<WeakReference<AppCompatDelegate>> IsEnabledMessage = new ArraySet<>();
    private static final Object IsEnabledMessageCompanion = new Object();
    private static final Object ColorUtilsCompanion = new Object();

    @Retention(RetentionPolicy.SOURCE)
    public @interface NightMode {
    }

    public abstract void ArtificialStackFrames();

    public abstract void ColorUtils(Bundle bundle);

    public abstract void ColorUtils(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean ColorUtils(int i);

    public void ColorUtilsCompanion(int i) {
    }

    public abstract void ColorUtilsCompanion(Bundle bundle);

    public abstract void ColorUtilsCompanion(Toolbar toolbar);

    public abstract <T extends View> T FlutterError(int i);

    public abstract void FlutterError(Configuration configuration);

    public abstract void FlutterError(View view);

    public Context IsEnabledMessage() {
        return null;
    }

    public abstract void IsEnabledMessage(Bundle bundle);

    public abstract void IsEnabledMessage(View view, ViewGroup.LayoutParams layoutParams);

    public abstract ActionMode IsEnabledMessageCompanion(ActionMode.Callback callback);

    public abstract void IsEnabledMessageCompanion(int i);

    public abstract void IsEnabledMessageCompanion(CharSequence charSequence);

    public abstract ActionBar Messages_gKt();

    public abstract ActionBarDrawerToggle.Delegate ToggleMessage();

    @Deprecated
    public void ToggleMessage(Context context) {
    }

    public abstract MenuInflater ToggleMessageCompanion();

    public abstract void WakelockPlusApi();

    public abstract void WakelockPlusApiCodec();

    public int WakelockPlusApiCompanion() {
        return -100;
    }

    public abstract void WakelockPlusApiCompanionExternalSyntheticLambda0();

    public abstract void WakelockPlusApiCompanionExternalSyntheticLambda1();

    public abstract void WakelockPlusApiCompanioncodec2();

    public void bz_(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    static class SerialExecutor implements Executor {
        Runnable ColorUtils;
        private final Object FlutterError = new Object();
        final Queue<Runnable> IsEnabledMessage = new ArrayDeque();
        final Executor IsEnabledMessageCompanion;

        SerialExecutor(Executor executor) {
            this.IsEnabledMessageCompanion = executor;
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.FlutterError) {
                this.IsEnabledMessage.add(new Runnable() { // from class: androidx.appcompat.app.AppCompatDelegate$SerialExecutor$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.ColorUtilsCompanion.ColorUtils(runnable);
                    }
                });
                if (this.ColorUtils == null) {
                    ColorUtils();
                }
            }
        }

        /* synthetic */ void ColorUtils(Runnable runnable) {
            try {
                runnable.run();
            } finally {
                ColorUtils();
            }
        }

        protected void ColorUtils() {
            synchronized (this.FlutterError) {
                Runnable runnablePoll = this.IsEnabledMessage.poll();
                this.ColorUtils = runnablePoll;
                if (runnablePoll != null) {
                    this.IsEnabledMessageCompanion.execute(runnablePoll);
                }
            }
        }
    }

    static class ThreadPerTaskExecutor implements Executor {
        ThreadPerTaskExecutor() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    public static AppCompatDelegate IsEnabledMessageCompanion(Activity activity, AppCompatCallback appCompatCallback) {
        return new AppCompatDelegateImpl(activity, appCompatCallback);
    }

    public static AppCompatDelegate IsEnabledMessageCompanion(Dialog dialog, AppCompatCallback appCompatCallback) {
        return new AppCompatDelegateImpl(dialog, appCompatCallback);
    }

    AppCompatDelegate() {
    }

    public Context Messages_gKt(Context context) {
        ToggleMessage(context);
        return context;
    }

    public static LocaleListCompat FlutterError() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objColorUtilsCompanion = ColorUtilsCompanion();
            if (objColorUtilsCompanion != null) {
                return LocaleListCompat.iF_(Api33Impl.bx_(objColorUtilsCompanion));
            }
        } else {
            LocaleListCompat localeListCompat = Messages_gKt;
            if (localeListCompat != null) {
                return localeListCompat;
            }
        }
        return LocaleListCompat.IsEnabledMessage();
    }

    static Object ColorUtilsCompanion() {
        Context contextIsEnabledMessage;
        Iterator<WeakReference<AppCompatDelegate>> it = IsEnabledMessage.iterator();
        while (it.hasNext()) {
            AppCompatDelegate appCompatDelegate = it.next().get();
            if (appCompatDelegate != null && (contextIsEnabledMessage = appCompatDelegate.IsEnabledMessage()) != null) {
                return contextIsEnabledMessage.getSystemService("locale");
            }
        }
        return null;
    }

    static boolean FlutterError(Context context) {
        if (WakelockPlusApiCompanion == null) {
            try {
                ServiceInfo serviceInfoColorUtilsCompanion = AppLocalesMetadataHolderService.ColorUtilsCompanion(context);
                if (serviceInfoColorUtilsCompanion.metaData != null) {
                    WakelockPlusApiCompanion = Boolean.valueOf(serviceInfoColorUtilsCompanion.metaData.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                WakelockPlusApiCompanion = Boolean.FALSE;
            }
        }
        return WakelockPlusApiCompanion.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void IsEnabledMessage(final Context context) {
        if (FlutterError(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (WakelockPlusApi) {
                    return;
                }
                FlutterError.execute(new Runnable() { // from class: androidx.appcompat.app.AppCompatDelegate$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppCompatDelegate.ColorUtilsCompanion(context);
                    }
                });
                return;
            }
            synchronized (ColorUtilsCompanion) {
                LocaleListCompat localeListCompat = Messages_gKt;
                if (localeListCompat == null) {
                    if (ToggleMessageCompanion == null) {
                        ToggleMessageCompanion = LocaleListCompat.FlutterError(AppLocalesStorageHelper.IsEnabledMessageCompanion(context));
                    }
                    if (ToggleMessageCompanion.FlutterError()) {
                    } else {
                        Messages_gKt = ToggleMessageCompanion;
                    }
                } else if (!localeListCompat.equals(ToggleMessageCompanion)) {
                    LocaleListCompat localeListCompat2 = Messages_gKt;
                    ToggleMessageCompanion = localeListCompat2;
                    AppLocalesStorageHelper.IsEnabledMessageCompanion(context, localeListCompat2.ColorUtilsCompanion());
                }
            }
        }
    }

    static /* synthetic */ void ColorUtilsCompanion(Context context) {
        ColorUtils(context);
        WakelockPlusApi = true;
    }

    static void IsEnabledMessage(AppCompatDelegate appCompatDelegate) {
        synchronized (IsEnabledMessageCompanion) {
            IsEnabledMessageCompanion(appCompatDelegate);
            IsEnabledMessage.add(new WeakReference<>(appCompatDelegate));
        }
    }

    static void ColorUtilsCompanion(AppCompatDelegate appCompatDelegate) {
        synchronized (IsEnabledMessageCompanion) {
            IsEnabledMessageCompanion(appCompatDelegate);
        }
    }

    static void ColorUtils(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (FlutterError().FlutterError()) {
                    String strIsEnabledMessageCompanion = AppLocalesStorageHelper.IsEnabledMessageCompanion(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        Api33Impl.by_(systemService, Api24Impl.bw_(strIsEnabledMessageCompanion));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    private static void IsEnabledMessageCompanion(AppCompatDelegate appCompatDelegate) {
        synchronized (IsEnabledMessageCompanion) {
            Iterator<WeakReference<AppCompatDelegate>> it = IsEnabledMessage.iterator();
            while (it.hasNext()) {
                AppCompatDelegate appCompatDelegate2 = it.next().get();
                if (appCompatDelegate2 == appCompatDelegate || appCompatDelegate2 == null) {
                    it.remove();
                }
            }
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static LocaleList bw_(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        static void by_(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }

        static LocaleList bx_(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }
    }

    static LocaleListCompat IsEnabledMessageCompanion() {
        return Messages_gKt;
    }

    public static int ColorUtils() {
        return ColorUtils;
    }
}
