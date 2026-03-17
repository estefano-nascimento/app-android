package androidx.core.splashscreen;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.window.SplashScreenView;
import androidx.core.splashscreen.SplashScreen;
import androidx.core.splashscreen.ThemeUtils;
import androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0005\t\n\u000b\f\rB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/core/splashscreen/SplashScreen;", "", "Landroid/app/Activity;", "p0", "<init>", "(Landroid/app/Activity;)V", "Landroidx/core/splashscreen/SplashScreen$Impl;", "IsEnabledMessageCompanion", "Landroidx/core/splashscreen/SplashScreen$Impl;", "Companion", "Impl", "Impl31", "KeepOnScreenCondition", "OnExitAnimationListener"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SplashScreen {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public final Impl IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition;", "", "", "ColorUtils", "()Z"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface KeepOnScreenCondition {
        boolean ColorUtils();
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001"}, d2 = {"Landroidx/core/splashscreen/SplashScreen$OnExitAnimationListener;", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface OnExitAnimationListener {
    }

    private SplashScreen(Activity activity) {
        Impl31 impl;
        if (Build.VERSION.SDK_INT >= 31) {
            impl = new Impl31(activity);
        } else {
            impl = new Impl(activity);
        }
        this.IsEnabledMessageCompanion = impl;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(SplashScreen splashScreen) {
        splashScreen.IsEnabledMessageCompanion.ColorUtils();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/core/splashscreen/SplashScreen$Companion;", "", "<init>", "()V", "Landroid/app/Activity;", "Landroidx/core/splashscreen/SplashScreen;", "FlutterError", "(Landroid/app/Activity;)Landroidx/core/splashscreen/SplashScreen;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static SplashScreen FlutterError(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "");
            SplashScreen splashScreen = new SplashScreen(activity, null);
            SplashScreen.IsEnabledMessageCompanion(splashScreen);
            return splashScreen;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\n\u001a\u00020\u00072\n\u0010\u0003\u001a\u00060\u000fR\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\n\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\n\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u0018\u0010\b\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR\u0016\u0010\u0016\u001a\u00020\u001c8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\u0016\u0010!\u001a\u00020\u001f8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\b\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\r\u0010#R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010%R\u0016\u0010'\u001a\u00020\f8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b$\u0010&"}, d2 = {"Landroidx/core/splashscreen/SplashScreen$Impl;", "", "Landroid/app/Activity;", "p0", "<init>", "(Landroid/app/Activity;)V", "Landroidx/core/splashscreen/SplashScreenViewProvider;", "", "ColorUtilsCompanion", "(Landroidx/core/splashscreen/SplashScreenViewProvider;)V", "ColorUtils", "()V", "Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition;", "IsEnabledMessageCompanion", "(Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition;)V", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "Landroid/util/TypedValue;", "p1", "(Landroid/content/res/Resources$Theme;Landroid/util/TypedValue;)V", "WakelockPlusApi", "Landroid/app/Activity;", "IsEnabledMessage", "()Landroid/app/Activity;", "FlutterError", "Landroidx/core/splashscreen/SplashScreen$OnExitAnimationListener;", "WakelockPlusApiCompanion", "Landroidx/core/splashscreen/SplashScreen$OnExitAnimationListener;", "", "Ljava/lang/Integer;", "I", "", "Z", "Messages_gKt", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "ToggleMessage", "Landroidx/core/splashscreen/SplashScreenViewProvider;", "Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition;", "ToggleMessageCompanion"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static class Impl {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        public int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        public boolean Messages_gKt;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        public Integer ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public Integer ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public Drawable ToggleMessage;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private SplashScreenViewProvider WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        KeepOnScreenCondition ToggleMessageCompanion;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private final Activity FlutterError;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private OnExitAnimationListener IsEnabledMessageCompanion;

        public static /* synthetic */ boolean IsEnabledMessageCompanion() {
            return false;
        }

        public Impl(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "");
            this.FlutterError = activity;
            this.ToggleMessageCompanion = new KeepOnScreenCondition() { // from class: androidx.core.splashscreen.SplashScreen$Impl$$ExternalSyntheticLambda1
                @Override // androidx.core.splashscreen.SplashScreen.KeepOnScreenCondition
                public final boolean ColorUtils() {
                    return SplashScreen.Impl.IsEnabledMessageCompanion();
                }
            };
        }

        public void ColorUtils() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = this.FlutterError.getTheme();
            if (theme.resolveAttribute(R.attr.IsEnabledMessageCompanion, typedValue, true)) {
                this.ColorUtilsCompanion = Integer.valueOf(typedValue.resourceId);
                this.ColorUtils = Integer.valueOf(typedValue.data);
            }
            if (theme.resolveAttribute(R.attr.IsEnabledMessage, typedValue, true)) {
                this.ToggleMessage = theme.getDrawable(typedValue.resourceId);
            }
            if (theme.resolveAttribute(R.attr.FlutterError, typedValue, true)) {
                this.Messages_gKt = typedValue.resourceId == R.dimen.FlutterError;
            }
            Intrinsics.checkNotNullExpressionValue(theme, "");
            ColorUtils(theme, typedValue);
        }

        protected final void ColorUtils(Resources.Theme p0, TypedValue p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0.resolveAttribute(R.attr.ColorUtils, p1, true)) {
                int i = p1.resourceId;
                this.IsEnabledMessage = i;
                if (i != 0) {
                    this.FlutterError.setTheme(i);
                }
            }
        }

        public void IsEnabledMessageCompanion(KeepOnScreenCondition p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ToggleMessageCompanion = p0;
            final View viewFindViewById = this.FlutterError.findViewById(android.R.id.content);
            viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: androidx.core.splashscreen.SplashScreen$Impl$setKeepOnScreenCondition$1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    if (this.FlutterError.ToggleMessageCompanion.ColorUtils()) {
                        return false;
                    }
                    viewFindViewById.getViewTreeObserver().removeOnPreDrawListener(this);
                    SplashScreenViewProvider splashScreenViewProvider = this.FlutterError.WakelockPlusApiCompanion;
                    if (splashScreenViewProvider == null) {
                        return true;
                    }
                    this.FlutterError.ColorUtilsCompanion(splashScreenViewProvider);
                    return true;
                }
            });
        }

        public final void ColorUtilsCompanion(final SplashScreenViewProvider p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            final OnExitAnimationListener onExitAnimationListener = this.IsEnabledMessageCompanion;
            if (onExitAnimationListener == null) {
                return;
            }
            this.IsEnabledMessageCompanion = null;
            p0.FlutterError.FlutterError().postOnAnimation(new Runnable() { // from class: androidx.core.splashscreen.SplashScreen$Impl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SplashScreen.Impl.IsEnabledMessage(p0, onExitAnimationListener);
                }
            });
        }

        public static /* synthetic */ void IsEnabledMessage(SplashScreenViewProvider splashScreenViewProvider, OnExitAnimationListener onExitAnimationListener) {
            Intrinsics.checkNotNullParameter(splashScreenViewProvider, "");
            Intrinsics.checkNotNullParameter(onExitAnimationListener, "");
            splashScreenViewProvider.FlutterError.FlutterError().bringToFront();
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final Activity getFlutterError() {
            return this.FlutterError;
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u000e\u001a\u00020\u00108\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00078\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Landroidx/core/splashscreen/SplashScreen$Impl31;", "Landroidx/core/splashscreen/SplashScreen$Impl;", "Landroid/app/Activity;", "p0", "<init>", "(Landroid/app/Activity;)V", "Landroid/window/SplashScreenView;", "", "iI_", "(Landroid/window/SplashScreenView;)Z", "", "ColorUtils", "()V", "Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition;", "IsEnabledMessageCompanion", "(Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition;)V", "Landroid/view/ViewGroup$OnHierarchyChangeListener;", "WakelockPlusApiCompanion", "Landroid/view/ViewGroup$OnHierarchyChangeListener;", "WakelockPlusApi", "Z", "FlutterError", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "Messages_gKt", "Landroid/view/ViewTreeObserver$OnPreDrawListener;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static final class Impl31 extends Impl {

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        public ViewTreeObserver.OnPreDrawListener ColorUtils;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        boolean FlutterError;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private final ViewGroup.OnHierarchyChangeListener IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Impl31(final Activity activity) {
            super(activity);
            Intrinsics.checkNotNullParameter(activity, "");
            this.FlutterError = true;
            this.IsEnabledMessageCompanion = new ViewGroup.OnHierarchyChangeListener() { // from class: androidx.core.splashscreen.SplashScreen$Impl31$hierarchyListener$1
                @Override // android.view.ViewGroup.OnHierarchyChangeListener
                public final void onChildViewRemoved(View p0, View p1) {
                }

                @Override // android.view.ViewGroup.OnHierarchyChangeListener
                public final void onChildViewAdded(View p0, View p1) {
                    if (HalfKt$$ExternalSyntheticApiModelOutline0.Messages_gKt(p1)) {
                        this.IsEnabledMessageCompanion.FlutterError = SplashScreen.Impl31.iI_(HalfKt$$ExternalSyntheticApiModelOutline0.jw_(p1));
                        ((ViewGroup) activity.getWindow().getDecorView()).setOnHierarchyChangeListener(null);
                    }
                }
            };
        }

        public static boolean iI_(SplashScreenView p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            WindowInsets windowInsetsBuild = HalfKt$$ExternalSyntheticApiModelOutline0.jp_().build();
            Intrinsics.checkNotNullExpressionValue(windowInsetsBuild, "");
            Rect rect = new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
            return (windowInsetsBuild == p0.getRootView().computeSystemWindowInsets(windowInsetsBuild, rect) && rect.isEmpty()) ? false : true;
        }

        @Override // androidx.core.splashscreen.SplashScreen.Impl
        public final void ColorUtils() {
            Resources.Theme theme = getFlutterError().getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "");
            ColorUtils(theme, new TypedValue());
            ((ViewGroup) getFlutterError().getWindow().getDecorView()).setOnHierarchyChangeListener(this.IsEnabledMessageCompanion);
        }

        public static /* synthetic */ void iH_(Impl31 impl31, OnExitAnimationListener onExitAnimationListener, SplashScreenView splashScreenView) {
            Intrinsics.checkNotNullParameter(impl31, "");
            Intrinsics.checkNotNullParameter(onExitAnimationListener, "");
            Intrinsics.checkNotNullParameter(splashScreenView, "");
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = impl31.getFlutterError().getTheme();
            Window window = impl31.getFlutterError().getWindow();
            if (theme.resolveAttribute(android.R.attr.statusBarColor, typedValue, true)) {
                window.setStatusBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(android.R.attr.navigationBarColor, typedValue, true)) {
                window.setNavigationBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(android.R.attr.windowDrawsSystemBarBackgrounds, typedValue, true)) {
                if (typedValue.data != 0) {
                    window.addFlags(Integer.MIN_VALUE);
                } else {
                    window.clearFlags(Integer.MIN_VALUE);
                }
            }
            if (theme.resolveAttribute(android.R.attr.enforceNavigationBarContrast, typedValue, true)) {
                window.setNavigationBarContrastEnforced(typedValue.data != 0);
            }
            if (theme.resolveAttribute(android.R.attr.enforceStatusBarContrast, typedValue, true)) {
                window.setStatusBarContrastEnforced(typedValue.data != 0);
            }
            ViewGroup viewGroup = (ViewGroup) window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(theme, "");
            ThemeUtils.Api31.ColorUtils(theme, viewGroup, typedValue);
            viewGroup.setOnHierarchyChangeListener(null);
            window.setDecorFitsSystemWindows(impl31.FlutterError);
            new SplashScreenViewProvider(splashScreenView, impl31.getFlutterError());
        }

        @Override // androidx.core.splashscreen.SplashScreen.Impl
        public final void IsEnabledMessageCompanion(KeepOnScreenCondition p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p0, "");
            this.ToggleMessageCompanion = p0;
            final View viewFindViewById = getFlutterError().findViewById(android.R.id.content);
            ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
            if (this.ColorUtils != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.ColorUtils);
            }
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: androidx.core.splashscreen.SplashScreen$Impl31$setKeepOnScreenCondition$1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    if (this.FlutterError.ToggleMessageCompanion.ColorUtils()) {
                        return false;
                    }
                    viewFindViewById.getViewTreeObserver().removeOnPreDrawListener(this);
                    return true;
                }
            };
            this.ColorUtils = onPreDrawListener;
            viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
        }
    }

    public /* synthetic */ SplashScreen(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }
}
