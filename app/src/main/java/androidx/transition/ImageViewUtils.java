package androidx.transition;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes6.dex */
class ImageViewUtils {
    private static boolean FlutterError = true;

    static void FlutterError(ImageView imageView, Matrix matrix) {
        if (Build.VERSION.SDK_INT >= 29) {
            imageView.animateTransform(matrix);
            return;
        }
        if (matrix == null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                int width = imageView.getWidth();
                int paddingLeft = imageView.getPaddingLeft();
                drawable.setBounds(0, 0, (width - paddingLeft) - imageView.getPaddingRight(), (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom());
                imageView.invalidate();
                return;
            }
            return;
        }
        if (FlutterError) {
            try {
                imageView.animateTransform(matrix);
            } catch (NoSuchMethodError unused) {
                FlutterError = false;
            }
        }
    }

    private ImageViewUtils() {
    }
}
