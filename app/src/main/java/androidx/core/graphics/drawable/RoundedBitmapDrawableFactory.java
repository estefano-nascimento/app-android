package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.core.view.GravityCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class RoundedBitmapDrawableFactory {

    /* JADX INFO: loaded from: classes6.dex */
    static class DefaultRoundedBitmapDrawable extends RoundedBitmapDrawable {
        @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
        void ColorUtilsCompanion(int i, int i2, int i3, Rect rect, Rect rect2) {
            GravityCompat.FlutterError(i, i2, i3, rect, rect2, 0);
        }
    }

    public static RoundedBitmapDrawable ColorUtilsCompanion(Resources resources, Bitmap bitmap) {
        return new RoundedBitmapDrawable21(resources, bitmap);
    }

    private RoundedBitmapDrawableFactory() {
    }
}
