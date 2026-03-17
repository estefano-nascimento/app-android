package androidx.core.graphics;

import android.graphics.Paint;
import android.graphics.Rect;
import androidx.core.util.Pair;

/* JADX INFO: loaded from: classes6.dex */
public final class PaintCompat {
    private static final ThreadLocal<Pair<Rect, Rect>> ColorUtils = new ThreadLocal<>();

    public static boolean IsEnabledMessageCompanion(Paint paint, String str) {
        return Api23Impl.IsEnabledMessage(paint, str);
    }

    private PaintCompat() {
    }

    static class Api29Impl {
        private Api29Impl() {
        }
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static boolean IsEnabledMessage(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }
}
