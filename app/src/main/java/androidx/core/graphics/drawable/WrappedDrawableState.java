package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes6.dex */
final class WrappedDrawableState extends Drawable.ConstantState {
    int ColorUtils;
    PorterDuff.Mode ColorUtilsCompanion;
    ColorStateList FlutterError;
    Drawable.ConstantState IsEnabledMessage;

    WrappedDrawableState(WrappedDrawableState wrappedDrawableState) {
        this.FlutterError = null;
        this.ColorUtilsCompanion = WrappedDrawableApi14.IsEnabledMessage;
        if (wrappedDrawableState != null) {
            this.ColorUtils = wrappedDrawableState.ColorUtils;
            this.IsEnabledMessage = wrappedDrawableState.IsEnabledMessage;
            this.FlutterError = wrappedDrawableState.FlutterError;
            this.ColorUtilsCompanion = wrappedDrawableState.ColorUtilsCompanion;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new WrappedDrawableApi21(this, resources);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        int i = this.ColorUtils;
        Drawable.ConstantState constantState = this.IsEnabledMessage;
        return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }
}
