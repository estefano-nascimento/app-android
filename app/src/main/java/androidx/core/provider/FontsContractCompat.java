package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.provider.BaseColumns;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class FontsContractCompat {

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Columns implements BaseColumns {
    }

    public static class FontRequestCallback {

        @Retention(RetentionPolicy.SOURCE)
        public @interface FontRequestFailReason {
        }

        public void ColorUtils(int i) {
        }

        public void IsEnabledMessageCompanion(Typeface typeface) {
        }
    }

    private FontsContractCompat() {
    }

    public static Typeface ColorUtilsCompanion(Context context, CancellationSignal cancellationSignal, FontInfo[] fontInfoArr) {
        return TypefaceCompat.IsEnabledMessage(context, cancellationSignal, fontInfoArr, 0);
    }

    public static FontFamilyResult FlutterError(Context context, CancellationSignal cancellationSignal, FontRequest fontRequest) throws PackageManager.NameNotFoundException {
        return FontProvider.ColorUtilsCompanion(context, fontRequest, cancellationSignal);
    }

    public static Typeface IsEnabledMessage(Context context, FontRequest fontRequest, int i, boolean z, int i2, Handler handler, FontRequestCallback fontRequestCallback) {
        CallbackWithHandler callbackWithHandler = new CallbackWithHandler(fontRequestCallback, handler);
        if (z) {
            return FontRequestWorker.IsEnabledMessageCompanion(context, fontRequest, callbackWithHandler, i, i2);
        }
        return FontRequestWorker.IsEnabledMessage(context, fontRequest, i, callbackWithHandler);
    }

    public static class FontInfo {
        private final int ColorUtils;
        private final int ColorUtilsCompanion;
        private final Uri FlutterError;
        private final int IsEnabledMessage;
        private final boolean IsEnabledMessageCompanion;

        @Deprecated
        public FontInfo(Uri uri, int i, int i2, boolean z, int i3) {
            this.FlutterError = (Uri) Preconditions.IsEnabledMessage(uri);
            this.IsEnabledMessage = i;
            this.ColorUtilsCompanion = i2;
            this.IsEnabledMessageCompanion = z;
            this.ColorUtils = i3;
        }

        static FontInfo FlutterError(Uri uri, int i, int i2, boolean z, int i3) {
            return new FontInfo(uri, i, i2, z, i3);
        }

        public boolean FlutterError() {
            return this.IsEnabledMessageCompanion;
        }

        public int IsEnabledMessageCompanion() {
            return this.ColorUtilsCompanion;
        }

        public Uri ColorUtilsCompanion() {
            return this.FlutterError;
        }

        public int IsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        public int ColorUtils() {
            return this.ColorUtils;
        }
    }

    public static class FontFamilyResult {
        private final int ColorUtils;
        private final FontInfo[] FlutterError;

        @Deprecated
        public FontFamilyResult(int i, FontInfo[] fontInfoArr) {
            this.ColorUtils = i;
            this.FlutterError = fontInfoArr;
        }

        static FontFamilyResult ColorUtils(int i, FontInfo[] fontInfoArr) {
            return new FontFamilyResult(i, fontInfoArr);
        }

        public int ColorUtils() {
            return this.ColorUtils;
        }

        public FontInfo[] IsEnabledMessage() {
            return this.FlutterError;
        }
    }
}
