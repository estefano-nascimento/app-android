package androidx.legacy.app;

import android.R;
import android.app.ActionBar;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class ActionBarDrawerToggle implements DrawerLayout.DrawerListener {
    private static final int[] IsEnabledMessage = {R.attr.homeAsUpIndicator};
    private final Delegate ColorUtils;
    private final int ColorUtilsCompanion;
    final Activity FlutterError;
    private boolean IsEnabledMessageCompanion;
    private final int Messages_gKt;
    private SlideDrawable ToggleMessage;

    @Deprecated
    public interface Delegate {
    }

    @Deprecated
    public interface DelegateProvider {
    }

    static class SetIndicatorInfo {
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public final void ColorUtils(View view) {
        ActionBar actionBar;
        SlideDrawable slideDrawable = this.ToggleMessage;
        slideDrawable.IsEnabledMessageCompanion = 1.0f;
        slideDrawable.invalidateSelf();
        if (this.IsEnabledMessageCompanion) {
            int i = this.ColorUtilsCompanion;
            if (this.ColorUtils != null || (actionBar = this.FlutterError.getActionBar()) == null) {
                return;
            }
            actionBar.setHomeActionContentDescription(i);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public final void ColorUtilsCompanion(View view) {
        ActionBar actionBar;
        SlideDrawable slideDrawable = this.ToggleMessage;
        slideDrawable.IsEnabledMessageCompanion = 0.0f;
        slideDrawable.invalidateSelf();
        if (this.IsEnabledMessageCompanion) {
            int i = this.Messages_gKt;
            if (this.ColorUtils != null || (actionBar = this.FlutterError.getActionBar()) == null) {
                return;
            }
            actionBar.setHomeActionContentDescription(i);
        }
    }

    class SlideDrawable extends InsetDrawable implements Drawable.Callback {
        private final Rect ColorUtils;
        final /* synthetic */ ActionBarDrawerToggle ColorUtilsCompanion;
        private float FlutterError;
        private final boolean IsEnabledMessage;
        float IsEnabledMessageCompanion;

        @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            copyBounds(this.ColorUtils);
            canvas.save();
            boolean z = ViewCompat.WakelockPlusApiCompanioncodec2(this.ColorUtilsCompanion.FlutterError.getWindow().getDecorView()) == 1;
            int i = z ? -1 : 1;
            float fWidth = this.ColorUtils.width();
            canvas.translate((-this.FlutterError) * fWidth * this.IsEnabledMessageCompanion * i, 0.0f);
            if (z && !this.IsEnabledMessage) {
                canvas.translate(fWidth, 0.0f);
                canvas.scale(-1.0f, 1.0f);
            }
            super.draw(canvas);
            canvas.restore();
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public final void IsEnabledMessage(float f) {
        float fMin;
        float f2 = this.ToggleMessage.IsEnabledMessageCompanion;
        if (f > 0.5f) {
            fMin = Math.max(f2, Math.max(0.0f, f - 0.5f) * 2.0f);
        } else {
            fMin = Math.min(f2, f * 2.0f);
        }
        SlideDrawable slideDrawable = this.ToggleMessage;
        slideDrawable.IsEnabledMessageCompanion = fMin;
        slideDrawable.invalidateSelf();
    }
}
