package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J%\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0010\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0010\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0016\u0010\u0010\u001a\u00020\u001f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0016\u0010!\u001a\u00020\u001f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b!\u0010 R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010\""}, d2 = {"Landroidx/compose/foundation/layout/InsetsListener;", "Landroidx/core/view/WindowInsetsAnimationCompat$Callback;", "Ljava/lang/Runnable;", "Landroidx/core/view/OnApplyWindowInsetsListener;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/compose/foundation/layout/WindowInsetsHolder;", "p0", "<init>", "(Landroidx/compose/foundation/layout/WindowInsetsHolder;)V", "Landroid/view/View;", "Landroidx/core/view/WindowInsetsCompat;", "p1", "onApplyWindowInsets", "(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;", "Landroidx/core/view/WindowInsetsAnimationCompat;", "", "FlutterError", "(Landroidx/core/view/WindowInsetsAnimationCompat;)V", "ColorUtilsCompanion", "", "IsEnabledMessage", "(Landroidx/core/view/WindowInsetsCompat;Ljava/util/List;)Landroidx/core/view/WindowInsetsCompat;", "Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat;", "(Landroidx/core/view/WindowInsetsAnimationCompat;Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat;)Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "run", "()V", "Landroidx/compose/foundation/layout/WindowInsetsHolder;", "ColorUtils", "", "Z", "IsEnabledMessageCompanion", "Landroidx/core/view/WindowInsetsCompat;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class InsetsListener extends WindowInsetsAnimationCompat.Callback implements Runnable, OnApplyWindowInsetsListener, View.OnAttachStateChangeListener {
    public WindowInsetsCompat ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final WindowInsetsHolder ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean FlutterError;
    public boolean IsEnabledMessageCompanion;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View p0) {
    }

    public InsetsListener(WindowInsetsHolder windowInsetsHolder) {
        super(!windowInsetsHolder.getFlutterError() ? 1 : 0);
        this.ColorUtils = windowInsetsHolder;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final void ColorUtilsCompanion(WindowInsetsAnimationCompat p0) {
        this.FlutterError = true;
        this.IsEnabledMessageCompanion = true;
        super.ColorUtilsCompanion(p0);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final WindowInsetsAnimationCompat.BoundsCompat FlutterError(WindowInsetsAnimationCompat p0, WindowInsetsAnimationCompat.BoundsCompat p1) {
        this.FlutterError = false;
        return super.FlutterError(p0, p1);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final WindowInsetsCompat IsEnabledMessage(WindowInsetsCompat p0, List<WindowInsetsAnimationCompat> p1) {
        WindowInsetsHolder.ColorUtilsCompanion(this.ColorUtils, p0);
        return this.ColorUtils.getFlutterError() ? WindowInsetsCompat.ColorUtils : p0;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final void FlutterError(WindowInsetsAnimationCompat p0) {
        this.FlutterError = false;
        this.IsEnabledMessageCompanion = false;
        WindowInsetsCompat windowInsetsCompat = this.ColorUtilsCompanion;
        if (p0.ColorUtils() != 0 && windowInsetsCompat != null) {
            this.ColorUtils.Messages_gKt.ColorUtilsCompanion(WindowInsets_androidKt.ColorUtilsCompanion(windowInsetsCompat.IsEnabledMessageCompanion(WindowInsetsCompat.Type.ColorUtils())));
            this.ColorUtils.WakelockPlusApi.ColorUtilsCompanion(WindowInsets_androidKt.ColorUtilsCompanion(windowInsetsCompat.IsEnabledMessageCompanion(WindowInsetsCompat.Type.ColorUtils())));
            WindowInsetsHolder.ColorUtilsCompanion(this.ColorUtils, windowInsetsCompat);
        }
        this.ColorUtilsCompanion = null;
        super.FlutterError(p0);
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View p0, WindowInsetsCompat p1) {
        this.ColorUtilsCompanion = p1;
        this.ColorUtils.WakelockPlusApi.ColorUtilsCompanion(WindowInsets_androidKt.ColorUtilsCompanion(p1.IsEnabledMessageCompanion(WindowInsetsCompat.Type.ColorUtils())));
        if (this.FlutterError) {
            if (Build.VERSION.SDK_INT == 30) {
                p0.post(this);
            }
        } else if (!this.IsEnabledMessageCompanion) {
            this.ColorUtils.Messages_gKt.ColorUtilsCompanion(WindowInsets_androidKt.ColorUtilsCompanion(p1.IsEnabledMessageCompanion(WindowInsetsCompat.Type.ColorUtils())));
            WindowInsetsHolder.ColorUtilsCompanion(this.ColorUtils, p1);
        }
        return this.ColorUtils.getFlutterError() ? WindowInsetsCompat.ColorUtils : p1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.FlutterError) {
            this.FlutterError = false;
            this.IsEnabledMessageCompanion = false;
            WindowInsetsCompat windowInsetsCompat = this.ColorUtilsCompanion;
            if (windowInsetsCompat != null) {
                this.ColorUtils.Messages_gKt.ColorUtilsCompanion(WindowInsets_androidKt.ColorUtilsCompanion(windowInsetsCompat.IsEnabledMessageCompanion(WindowInsetsCompat.Type.ColorUtils())));
                WindowInsetsHolder.ColorUtilsCompanion(this.ColorUtils, windowInsetsCompat);
                this.ColorUtilsCompanion = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View p0) {
        p0.requestApplyInsets();
    }
}
