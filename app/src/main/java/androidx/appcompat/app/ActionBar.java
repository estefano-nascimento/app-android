package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R;
import androidx.appcompat.view.ActionMode;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActionBar {

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface DisplayOptions {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface NavigationMode {
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnMenuVisibilityListener {
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Deprecated
    public interface OnNavigationListener {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Deprecated
    public static abstract class Tab {
        public abstract int ColorUtils();

        public abstract Drawable ColorUtilsCompanion();

        public abstract CharSequence FlutterError();

        public abstract CharSequence IsEnabledMessage();

        public abstract View IsEnabledMessageCompanion();

        public abstract void ToggleMessage();
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Deprecated
    public interface TabListener {
    }

    public abstract int ColorUtils();

    public void ColorUtils(Drawable drawable) {
    }

    public void ColorUtils(boolean z) {
    }

    public void ColorUtilsCompanion(int i) {
    }

    public void ColorUtilsCompanion(CharSequence charSequence) {
    }

    public abstract void ColorUtilsCompanion(boolean z);

    public boolean ColorUtilsCompanion() {
        return false;
    }

    public Context FlutterError() {
        return null;
    }

    public void FlutterError(int i) {
    }

    public void FlutterError(Configuration configuration) {
    }

    public abstract void FlutterError(boolean z);

    public ActionMode IsEnabledMessage(ActionMode.Callback callback) {
        return null;
    }

    public abstract void IsEnabledMessage(CharSequence charSequence);

    public void IsEnabledMessage(boolean z) {
    }

    public boolean IsEnabledMessage() {
        return false;
    }

    public abstract void IsEnabledMessageCompanion();

    public void IsEnabledMessageCompanion(float f) {
    }

    public abstract void IsEnabledMessageCompanion(Drawable drawable);

    public void IsEnabledMessageCompanion(CharSequence charSequence) {
    }

    public void IsEnabledMessageCompanion(boolean z) {
    }

    public boolean IsEnabledMessageCompanion(int i, KeyEvent keyEvent) {
        return false;
    }

    public boolean IsEnabledMessageCompanion(KeyEvent keyEvent) {
        return false;
    }

    public abstract boolean Messages_gKt();

    void ToggleMessage() {
    }

    public boolean ToggleMessageCompanion() {
        return false;
    }

    public abstract void WakelockPlusApi();

    public boolean WakelockPlusApiCompanion() {
        return false;
    }

    public abstract void WakelockPlusApiCompanioncodec2();

    public void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        throw new UnsupportedOperationException("Hide on content scroll is not supported in this action bar configuration.");
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int FlutterError;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.FlutterError = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FlutterError);
            this.FlutterError = typedArrayObtainStyledAttributes.getInt(R.styleable.IsEnabledMessageCompanion, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(-2, -2);
            this.FlutterError = 8388627;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.FlutterError = 0;
            this.FlutterError = layoutParams.FlutterError;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.FlutterError = 0;
        }
    }
}
