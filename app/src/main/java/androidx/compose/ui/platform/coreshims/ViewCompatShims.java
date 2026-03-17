package androidx.compose.ui.platform.coreshims;

import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: loaded from: classes2.dex */
public class ViewCompatShims {
    private ViewCompatShims() {
    }

    public static void FlutterError(View view, int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            Api30Impl.FlutterError(view, i);
        }
    }

    public static ContentCaptureSessionCompat ColorUtilsCompanion(View view) {
        ContentCaptureSession contentCaptureSessionGy_;
        if (Build.VERSION.SDK_INT < 29 || (contentCaptureSessionGy_ = Api29Impl.gy_(view)) == null) {
            return null;
        }
        return ContentCaptureSessionCompat.gm_(contentCaptureSessionGy_, view);
    }

    public static AutofillIdCompat ColorUtils(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return AutofillIdCompat.gk_(Api26Impl.gx_(view));
        }
        return null;
    }

    static class Api26Impl {
        private Api26Impl() {
        }

        public static AutofillId gx_(View view) {
            return view.getAutofillId();
        }
    }

    static class Api29Impl {
        private Api29Impl() {
        }

        static ContentCaptureSession gy_(View view) {
            return view.getContentCaptureSession();
        }
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        static void FlutterError(View view, int i) {
            view.setImportantForContentCapture(i);
        }
    }
}
