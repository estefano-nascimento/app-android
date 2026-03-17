package androidx.core.splashscreen;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.window.SplashScreenView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\f\rB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/core/splashscreen/SplashScreenViewProvider;", "", "Landroid/window/SplashScreenView;", "p0", "Landroid/app/Activity;", "p1", "<init>", "(Landroid/window/SplashScreenView;Landroid/app/Activity;)V", "(Landroid/app/Activity;)V", "Landroidx/core/splashscreen/SplashScreenViewProvider$ViewImpl;", "FlutterError", "Landroidx/core/splashscreen/SplashScreenViewProvider$ViewImpl;", "ViewImpl", "ViewImpl31"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SplashScreenViewProvider {
    final ViewImpl FlutterError;

    private SplashScreenViewProvider(Activity activity) {
        ViewImpl31 viewImpl;
        Intrinsics.checkNotNullParameter(activity, "");
        if (Build.VERSION.SDK_INT >= 31) {
            viewImpl = new ViewImpl31(activity);
        } else {
            viewImpl = new ViewImpl(activity);
        }
        viewImpl.IsEnabledMessageCompanion();
        this.FlutterError = viewImpl;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SplashScreenViewProvider(SplashScreenView splashScreenView, Activity activity) {
        this(activity);
        Intrinsics.checkNotNullParameter(splashScreenView, "");
        Intrinsics.checkNotNullParameter(activity, "");
        ViewImpl31 viewImpl31 = (ViewImpl31) this.FlutterError;
        Intrinsics.checkNotNullParameter(splashScreenView, "");
        viewImpl31.FlutterError = splashScreenView;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\f\u001a\u00020\t8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\r"}, d2 = {"Landroidx/core/splashscreen/SplashScreenViewProvider$ViewImpl;", "", "Landroid/app/Activity;", "p0", "<init>", "(Landroid/app/Activity;)V", "", "IsEnabledMessageCompanion", "()V", "Landroid/view/ViewGroup;", "ColorUtilsCompanion", "Lkotlin/Lazy;", "ColorUtils", "()Landroid/view/ViewGroup;", "FlutterError", "Landroid/app/Activity;", "()Landroid/app/Activity;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static class ViewImpl {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Lazy ColorUtils;
        private final Activity FlutterError;

        public ViewImpl(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "");
            this.FlutterError = activity;
            this.ColorUtils = LazyKt.lazy(new Function0<ViewGroup>() { // from class: androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl$_splashScreenView$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                public final ViewGroup invoke() {
                    View viewInflate = FrameLayout.inflate(this.FlutterError.getFlutterError(), R.layout.ColorUtilsCompanion, null);
                    if (viewInflate != null) {
                        return (ViewGroup) viewInflate;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                }

                {
                    super(0);
                }
            });
        }

        private final ViewGroup ColorUtils() {
            return (ViewGroup) this.ColorUtils.getValue();
        }

        public void IsEnabledMessageCompanion() {
            View rootView = ((ViewGroup) this.FlutterError.findViewById(android.R.id.content)).getRootView();
            ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
            if (viewGroup != null) {
                viewGroup.addView(ColorUtils());
            }
        }

        public ViewGroup FlutterError() {
            return ColorUtils();
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final Activity getFlutterError() {
            return this.FlutterError;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0007@\u0007X\u0086,¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/core/splashscreen/SplashScreenViewProvider$ViewImpl31;", "Landroidx/core/splashscreen/SplashScreenViewProvider$ViewImpl;", "Landroid/app/Activity;", "p0", "<init>", "(Landroid/app/Activity;)V", "", "IsEnabledMessageCompanion", "()V", "Landroid/window/SplashScreenView;", "IsEnabledMessage", "Landroid/window/SplashScreenView;", "FlutterError"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static final class ViewImpl31 extends ViewImpl {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public SplashScreenView FlutterError;

        @Override // androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl
        public final void IsEnabledMessageCompanion() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewImpl31(Activity activity) {
            super(activity);
            Intrinsics.checkNotNullParameter(activity, "");
        }

        @Override // androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl
        public final /* synthetic */ ViewGroup FlutterError() {
            SplashScreenView splashScreenView = this.FlutterError;
            if (splashScreenView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                splashScreenView = null;
            }
            return splashScreenView;
        }
    }
}
