package androidx.core.view;

import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* JADX INFO: loaded from: classes2.dex */
public final class PointerIconCompat {
    private final PointerIcon ColorUtils;

    private PointerIconCompat(PointerIcon pointerIcon) {
        this.ColorUtils = pointerIcon;
    }

    public static PointerIconCompat ColorUtils(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new PointerIconCompat(Api24Impl.kh_(context, i));
        }
        return new PointerIconCompat(null);
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static PointerIcon kh_(Context context, int i) {
            return PointerIcon.getSystemIcon(context, i);
        }
    }

    public final Object IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }
}
