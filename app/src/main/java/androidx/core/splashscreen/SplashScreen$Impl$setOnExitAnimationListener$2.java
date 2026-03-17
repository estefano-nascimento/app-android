package androidx.core.splashscreen;

import android.view.View;
import androidx.core.splashscreen.SplashScreen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/core/splashscreen/SplashScreen$Impl$setOnExitAnimationListener$2;", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "p0", "", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SplashScreen$Impl$setOnExitAnimationListener$2 implements View.OnLayoutChangeListener {
    final /* synthetic */ SplashScreen.Impl ColorUtils;
    final /* synthetic */ SplashScreenViewProvider ColorUtilsCompanion;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.isAttachedToWindow()) {
            p0.removeOnLayoutChangeListener(this);
            if (this.ColorUtils.ToggleMessageCompanion.ColorUtils()) {
                this.ColorUtils.WakelockPlusApiCompanion = this.ColorUtilsCompanion;
            } else {
                this.ColorUtils.ColorUtilsCompanion(this.ColorUtilsCompanion);
            }
        }
    }
}
