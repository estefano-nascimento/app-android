package androidx.core.util;

import android.content.ClipData;
import android.graphics.Insets;
import android.location.LocationRequest;
import android.os.LocaleList;
import android.text.PrecomputedText;
import android.text.TextPaint;
import android.view.ContentInfo;
import android.view.PointerIcon;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;
import android.window.SplashScreenView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HalfKt$$ExternalSyntheticApiModelOutline0 {
    public static /* synthetic */ void ToggleMessage() {
    }

    public static /* bridge */ /* synthetic */ boolean ToggleMessage(Object obj) {
        return obj instanceof PrecomputedText;
    }

    public static /* bridge */ /* synthetic */ boolean Messages_gKt(Object obj) {
        return obj instanceof SplashScreenView;
    }

    public static /* bridge */ /* synthetic */ SplashScreenView jw_(Object obj) {
        return (SplashScreenView) obj;
    }

    public static /* bridge */ /* synthetic */ WindowInsetsAnimation jv_(Object obj) {
        return (WindowInsetsAnimation) obj;
    }

    public static /* synthetic */ WindowInsetsAnimation ju_(int i, Interpolator interpolator, long j) {
        return new WindowInsetsAnimation(i, interpolator, j);
    }

    public static /* synthetic */ WindowInsetsAnimation.Bounds jt_(Insets insets, Insets insets2) {
        return new WindowInsetsAnimation.Bounds(insets, insets2);
    }

    public static /* synthetic */ WindowInsets.Builder jr_(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }

    public static /* synthetic */ WindowInsets.Builder jp_() {
        return new WindowInsets.Builder();
    }

    public static /* bridge */ /* synthetic */ PointerIcon jn_(Object obj) {
        return (PointerIcon) obj;
    }

    public static /* bridge */ /* synthetic */ ContentInfo jm_(Object obj) {
        return (ContentInfo) obj;
    }

    public static /* synthetic */ ContentInfo.Builder ji_(ClipData clipData, int i) {
        return new ContentInfo.Builder(clipData, i);
    }

    public static /* bridge */ /* synthetic */ PrecomputedText jf_(Object obj) {
        return (PrecomputedText) obj;
    }

    public static /* synthetic */ PrecomputedText.Params.Builder jc_(TextPaint textPaint) {
        return new PrecomputedText.Params.Builder(textPaint);
    }

    public static /* bridge */ /* synthetic */ LocaleList iZ_(Object obj) {
        return (LocaleList) obj;
    }

    public static /* bridge */ /* synthetic */ LocationRequest iX_(Object obj) {
        return (LocationRequest) obj;
    }
}
