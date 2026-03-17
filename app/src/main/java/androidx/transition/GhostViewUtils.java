package androidx.transition;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes6.dex */
class GhostViewUtils {
    static GhostView FlutterError(View view, ViewGroup viewGroup, Matrix matrix) {
        if (Build.VERSION.SDK_INT == 28) {
            return GhostViewPlatform.FlutterError(view, viewGroup, matrix);
        }
        return GhostViewPort.IsEnabledMessageCompanion(view, viewGroup, matrix);
    }

    static void IsEnabledMessageCompanion(View view) {
        if (Build.VERSION.SDK_INT == 28) {
            GhostViewPlatform.FlutterError(view);
        } else {
            GhostViewPort.ColorUtilsCompanion(view);
        }
    }

    private GhostViewUtils() {
    }
}
