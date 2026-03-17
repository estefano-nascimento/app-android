package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes6.dex */
class ActionBarBackgroundDrawable extends Drawable {
    final ActionBarContainer ColorUtils;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public ActionBarBackgroundDrawable(ActionBarContainer actionBarContainer) {
        this.ColorUtils = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.ColorUtils.ColorUtils) {
            if (this.ColorUtils.IsEnabledMessage != null) {
                this.ColorUtils.IsEnabledMessage.draw(canvas);
            }
        } else {
            if (this.ColorUtils.FlutterError != null) {
                this.ColorUtils.FlutterError.draw(canvas);
            }
            if (this.ColorUtils.IsEnabledMessageCompanion == null || !this.ColorUtils.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtils.IsEnabledMessageCompanion.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.ColorUtils.ColorUtils) {
            if (this.ColorUtils.IsEnabledMessage != null) {
                Api21Impl.ColorUtilsCompanion(this.ColorUtils.FlutterError, outline);
            }
        } else if (this.ColorUtils.FlutterError != null) {
            Api21Impl.ColorUtilsCompanion(this.ColorUtils.FlutterError, outline);
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        public static void ColorUtilsCompanion(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }
}
