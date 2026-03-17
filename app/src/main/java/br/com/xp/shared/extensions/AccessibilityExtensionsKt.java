package br.com.xp.shared.extensions;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/view/View;", "", "p0", "", "IsEnabledMessageCompanion", "(Landroid/view/View;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AccessibilityExtensionsKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public static final void IsEnabledMessageCompanion(final View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: br.com.xp.shared.extensions.AccessibilityExtensionsKt$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AccessibilityExtensionsKt.m405$r8$lambda$uoOaDIGBt8BOrZc31IhB931EMM(view);
                int i5 = IsEnabledMessage + 95;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 73 / 0;
                }
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(View view) {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 87;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            i = 21;
        } else {
            Intrinsics.checkNotNullParameter(view, "");
            i = 8;
        }
        view.sendAccessibilityEvent(i);
    }

    /* JADX INFO: renamed from: $r8$lambda$uoOaDIG-Bt8BOrZc31IhB931EMM, reason: not valid java name */
    public static /* synthetic */ void m405$r8$lambda$uoOaDIGBt8BOrZc31IhB931EMM(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(view);
        int i4 = ColorUtils + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
