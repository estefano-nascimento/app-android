package androidx.core.app;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.ActivityCompat;
import androidx.core.app.SharedElementCallback;
import androidx.core.content.ContextCompat;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ActivityCompat extends ContextCompat {
    private static PermissionCompatDelegate ColorUtilsCompanion;

    /* JADX INFO: loaded from: classes.dex */
    public interface OnRequestPermissionsResultCallback {
        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
    }

    public interface PermissionCompatDelegate {
        boolean IsEnabledMessage(Activity activity, String[] strArr, int i);
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface RequestPermissionsRequestCodeValidator {
        void validateRequestPermissionsRequestCode(int i);
    }

    protected ActivityCompat() {
    }

    public static void IsEnabledMessage(Activity activity, Intent intent, int i, Bundle bundle) {
        activity.startActivityForResult(intent, i, bundle);
    }

    public static void ColorUtilsCompanion(Activity activity, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    public static void IsEnabledMessage(Activity activity) {
        activity.finishAffinity();
    }

    public static void IsEnabledMessageCompanion(Activity activity) {
        Api21Impl.ColorUtils(activity);
    }

    public static <T extends View> T FlutterError(Activity activity, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) Api28Impl.ColorUtils(activity, i);
        }
        T t = (T) activity.findViewById(i);
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Activity");
    }

    public static void IsEnabledMessage(Activity activity, SharedElementCallback sharedElementCallback) {
        Api21Impl.IsEnabledMessage(activity, sharedElementCallback != null ? new SharedElementCallback21Impl(sharedElementCallback) : null);
    }

    public static void IsEnabledMessageCompanion(Activity activity, SharedElementCallback sharedElementCallback) {
        Api21Impl.FlutterError(activity, sharedElementCallback != null ? new SharedElementCallback21Impl(sharedElementCallback) : null);
    }

    public static void FlutterError(Activity activity) {
        Api21Impl.IsEnabledMessage(activity);
    }

    public static void ToggleMessageCompanion(Activity activity) {
        Api21Impl.FlutterError(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void FlutterError(Activity activity, String[] strArr, int i) {
        PermissionCompatDelegate permissionCompatDelegate = ColorUtilsCompanion;
        if (permissionCompatDelegate == null || !permissionCompatDelegate.IsEnabledMessage(activity, strArr, i)) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (TextUtils.isEmpty(strArr[i2])) {
                    StringBuilder sb = new StringBuilder("Permission request for permissions ");
                    sb.append(Arrays.toString(strArr));
                    sb.append(" must not contain null or empty values");
                    throw new IllegalArgumentException(sb.toString());
                }
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i2], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i2));
                }
            }
            int size = hashSet.size();
            String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
            if (size > 0) {
                if (size == strArr.length) {
                    return;
                }
                int i3 = 0;
                for (int i4 = 0; i4 < strArr.length; i4++) {
                    if (!hashSet.contains(Integer.valueOf(i4))) {
                        strArr2[i3] = strArr[i4];
                        i3++;
                    }
                }
            }
            if (activity instanceof RequestPermissionsRequestCodeValidator) {
                ((RequestPermissionsRequestCodeValidator) activity).validateRequestPermissionsRequestCode(i);
            }
            Api23Impl.ColorUtilsCompanion(activity, strArr, i);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.ActivityCompat$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ String[] ColorUtilsCompanion;
        final /* synthetic */ Activity IsEnabledMessage;
        final /* synthetic */ int IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.ColorUtilsCompanion.length];
            PackageManager packageManager = this.IsEnabledMessage.getPackageManager();
            String packageName = this.IsEnabledMessage.getPackageName();
            int length = this.ColorUtilsCompanion.length;
            for (int i = 0; i < length; i++) {
                iArr[i] = packageManager.checkPermission(this.ColorUtilsCompanion[i], packageName);
            }
            ((OnRequestPermissionsResultCallback) this.IsEnabledMessage).onRequestPermissionsResult(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, iArr);
        }
    }

    public static boolean IsEnabledMessage(Activity activity, String str) {
        if (Build.VERSION.SDK_INT < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 32) {
            return Api32Impl.IsEnabledMessageCompanion(activity, str);
        }
        if (Build.VERSION.SDK_INT == 31) {
            return Api31Impl.FlutterError(activity, str);
        }
        return Api23Impl.FlutterError(activity, str);
    }

    public static void ColorUtils(final Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new Handler(activity.getMainLooper()).post(new Runnable() { // from class: androidx.core.app.ActivityCompat$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ActivityCompat.ColorUtilsCompanion(activity);
                }
            });
        }
    }

    static /* synthetic */ void ColorUtilsCompanion(Activity activity) {
        if (activity.isFinishing() || ActivityRecreator.ColorUtilsCompanion(activity)) {
            return;
        }
        activity.recreate();
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class SharedElementCallback21Impl extends android.app.SharedElementCallback {
        private final SharedElementCallback ColorUtils;

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List<String> list, Map<String, View> map) {
        }

        @Override // android.app.SharedElementCallback
        public void onRejectSharedElements(List<View> list) {
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementStart(List<String> list, List<View> list2, List<View> list3) {
        }

        SharedElementCallback21Impl(SharedElementCallback sharedElementCallback) {
            this.ColorUtils = sharedElementCallback;
        }

        @Override // android.app.SharedElementCallback
        public View onCreateSnapshotView(Context context, Parcelable parcelable) {
            return SharedElementCallback.FlutterError(context, parcelable);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementsArrived(List<String> list, List<View> list2, final SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
            SharedElementCallback.ColorUtilsCompanion(new SharedElementCallback.OnSharedElementsReadyListener() { // from class: androidx.core.app.ActivityCompat$SharedElementCallback21Impl$$ExternalSyntheticLambda0
                @Override // androidx.core.app.SharedElementCallback.OnSharedElementsReadyListener
                public final void ColorUtilsCompanion() {
                    ActivityCompat.Api23Impl.FlutterError(onSharedElementsReadyListener);
                }
            });
        }

        @Override // android.app.SharedElementCallback
        public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
            Bitmap bitmapColorUtilsCompanion;
            SharedElementCallback sharedElementCallback = this.ColorUtils;
            if (view instanceof ImageView) {
                ImageView imageView = (ImageView) view;
                Drawable drawable = imageView.getDrawable();
                Drawable background = imageView.getBackground();
                if (drawable != null && background == null && (bitmapColorUtilsCompanion = SharedElementCallback.ColorUtilsCompanion(drawable)) != null) {
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("sharedElement:snapshot:bitmap", bitmapColorUtilsCompanion);
                    bundle.putString("sharedElement:snapshot:imageScaleType", imageView.getScaleType().toString());
                    if (imageView.getScaleType() == ImageView.ScaleType.MATRIX) {
                        float[] fArr = new float[9];
                        imageView.getImageMatrix().getValues(fArr);
                        bundle.putFloatArray("sharedElement:snapshot:imageMatrix", fArr);
                    }
                    return bundle;
                }
            }
            int iRound = Math.round(rectF.width());
            int iRound2 = Math.round(rectF.height());
            if (iRound <= 0 || iRound2 <= 0) {
                return null;
            }
            float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound2));
            int i = (int) (iRound * fMin);
            int i2 = (int) (iRound2 * fMin);
            if (sharedElementCallback.ColorUtilsCompanion == null) {
                sharedElementCallback.ColorUtilsCompanion = new Matrix();
            }
            sharedElementCallback.ColorUtilsCompanion.set(matrix);
            sharedElementCallback.ColorUtilsCompanion.postTranslate(-rectF.left, -rectF.top);
            sharedElementCallback.ColorUtilsCompanion.postScale(fMin, fMin);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.concat(sharedElementCallback.ColorUtilsCompanion);
            view.draw(canvas);
            return bitmapCreateBitmap;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api30Impl {
        private Api30Impl() {
        }
    }

    static class Api31Impl {
        private Api31Impl() {
        }

        static boolean FlutterError(Activity activity, String str) {
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return activity.shouldShowRequestPermissionRationale(str);
            }
        }
    }

    static class Api32Impl {
        private Api32Impl() {
        }

        static boolean IsEnabledMessageCompanion(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api21Impl {
        private Api21Impl() {
        }

        static void ColorUtils(Activity activity) {
            activity.finishAfterTransition();
        }

        static void IsEnabledMessage(Activity activity, android.app.SharedElementCallback sharedElementCallback) {
            activity.setEnterSharedElementCallback(sharedElementCallback);
        }

        static void FlutterError(Activity activity, android.app.SharedElementCallback sharedElementCallback) {
            activity.setExitSharedElementCallback(sharedElementCallback);
        }

        static void IsEnabledMessage(Activity activity) {
            activity.postponeEnterTransition();
        }

        static void FlutterError(Activity activity) {
            activity.startPostponedEnterTransition();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api22Impl {
        private Api22Impl() {
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static <T> T ColorUtils(Activity activity, int i) {
            return (T) activity.requireViewById(i);
        }
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static void ColorUtilsCompanion(Activity activity, String[] strArr, int i) {
            activity.requestPermissions(strArr, i);
        }

        static boolean FlutterError(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static void FlutterError(Object obj) {
            ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
        }
    }
}
