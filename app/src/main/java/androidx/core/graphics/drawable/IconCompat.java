package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public class IconCompat extends CustomVersionedParcelable {
    static final PorterDuff.Mode IsEnabledMessageCompanion = PorterDuff.Mode.SRC_IN;
    public byte[] ColorUtils;
    public int ColorUtilsCompanion;
    public int FlutterError;
    Object IsEnabledMessage;
    public String Messages_gKt;
    public ColorStateList ToggleMessage;
    public Parcelable ToggleMessageCompanion;
    PorterDuff.Mode WakelockPlusApi;
    public String WakelockPlusApiCompanion;
    public int WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface IconType {
    }

    public static IconCompat IsEnabledMessage(Context context, int i) {
        ObjectsCompat.ColorUtilsCompanion(context);
        return ColorUtilsCompanion(context.getResources(), context.getPackageName(), i);
    }

    public static IconCompat ColorUtilsCompanion(Resources resources, String str, int i) {
        ObjectsCompat.ColorUtilsCompanion(str);
        if (i == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.FlutterError = i;
        if (resources != null) {
            try {
                iconCompat.IsEnabledMessage = resources.getResourceName(i);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.IsEnabledMessage = str;
        }
        iconCompat.WakelockPlusApiCompanion = str;
        return iconCompat;
    }

    public static IconCompat FlutterError(Bitmap bitmap) {
        ObjectsCompat.ColorUtilsCompanion(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.IsEnabledMessage = bitmap;
        return iconCompat;
    }

    public static IconCompat IsEnabledMessageCompanion(String str) {
        ObjectsCompat.ColorUtilsCompanion(str);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.IsEnabledMessage = str;
        return iconCompat;
    }

    public static IconCompat IsEnabledMessageCompanion(Uri uri) {
        ObjectsCompat.ColorUtilsCompanion(uri);
        return IsEnabledMessageCompanion(uri.toString());
    }

    public static IconCompat FlutterError(String str) {
        ObjectsCompat.ColorUtilsCompanion(str);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.IsEnabledMessage = str;
        return iconCompat;
    }

    public static IconCompat ColorUtilsCompanion(Uri uri) {
        ObjectsCompat.ColorUtilsCompanion(uri);
        return FlutterError(uri.toString());
    }

    public IconCompat() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
        this.ColorUtils = null;
        this.ToggleMessageCompanion = null;
        this.FlutterError = 0;
        this.ColorUtilsCompanion = 0;
        this.ToggleMessage = null;
        this.WakelockPlusApi = IsEnabledMessageCompanion;
        this.Messages_gKt = null;
    }

    IconCompat(int i) {
        this.ColorUtils = null;
        this.ToggleMessageCompanion = null;
        this.FlutterError = 0;
        this.ColorUtilsCompanion = 0;
        this.ToggleMessage = null;
        this.WakelockPlusApi = IsEnabledMessageCompanion;
        this.Messages_gKt = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
    }

    public int IsEnabledMessage() {
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        return i == -1 ? Api23Impl.IsEnabledMessageCompanion(this.IsEnabledMessage) : i;
    }

    public String IsEnabledMessageCompanion() {
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i == -1) {
            return Api23Impl.IsEnabledMessage(this.IsEnabledMessage);
        }
        if (i == 2) {
            String str = this.WakelockPlusApiCompanion;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.IsEnabledMessage).split(Global.COLON, -1)[0] : this.WakelockPlusApiCompanion;
        }
        StringBuilder sb = new StringBuilder("called getResPackage() on ");
        sb.append(this);
        throw new IllegalStateException(sb.toString());
    }

    public int ColorUtils() {
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i == -1) {
            return Api23Impl.FlutterError(this.IsEnabledMessage);
        }
        if (i == 2) {
            return this.FlutterError;
        }
        StringBuilder sb = new StringBuilder("called getResId() on ");
        sb.append(this);
        throw new IllegalStateException(sb.toString());
    }

    public Bitmap FlutterError() {
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i == -1) {
            Object obj = this.IsEnabledMessage;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i == 1) {
            return (Bitmap) this.IsEnabledMessage;
        }
        if (i == 5) {
            return ColorUtilsCompanion((Bitmap) this.IsEnabledMessage, true);
        }
        StringBuilder sb = new StringBuilder("called getBitmap() on ");
        sb.append(this);
        throw new IllegalStateException(sb.toString());
    }

    public Uri ColorUtilsCompanion() {
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i == -1) {
            return Api23Impl.ColorUtils(this.IsEnabledMessage);
        }
        if (i != 4 && i != 6) {
            StringBuilder sb = new StringBuilder("called getUri() on ");
            sb.append(this);
            throw new IllegalStateException(sb.toString());
        }
        return Uri.parse((String) this.IsEnabledMessage);
    }

    @Deprecated
    public Icon WakelockPlusApiCompanion() {
        return FlutterError((Context) null);
    }

    public Icon FlutterError(Context context) {
        return Api23Impl.FlutterError(this, context);
    }

    public void ColorUtilsCompanion(Context context) {
        Object obj;
        int identifier;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 2 || (obj = this.IsEnabledMessage) == null) {
            return;
        }
        String str = (String) obj;
        if (str.contains(Global.COLON)) {
            String str2 = str.split(Global.COLON, -1)[1];
            String str3 = str2.split("/", -1)[0];
            String str4 = str2.split("/", -1)[1];
            String str5 = str.split(Global.COLON, -1)[0];
            if ("0_resource_name_obfuscated".equals(str4) || this.FlutterError == (identifier = IsEnabledMessage(context, IsEnabledMessageCompanion()).getIdentifier(str4, str3, str5))) {
                return;
            }
            this.FlutterError = identifier;
        }
    }

    public Drawable IsEnabledMessageCompanion(Context context) {
        ColorUtilsCompanion(context);
        return Api23Impl.IsEnabledMessageCompanion(FlutterError(context), context);
    }

    public InputStream ColorUtils(Context context) {
        Uri uriColorUtilsCompanion = ColorUtilsCompanion();
        String scheme = uriColorUtilsCompanion.getScheme();
        if ("content".equals(scheme) || Constants.FILE.equals(scheme)) {
            return context.getContentResolver().openInputStream(uriColorUtilsCompanion);
        }
        try {
            return new FileInputStream(new File((String) this.IsEnabledMessage));
        } catch (FileNotFoundException | Exception unused) {
            return null;
        }
    }

    static Resources IsEnabledMessage(Context context, String str) {
        if (EventMetricsAggregator.TECHNOLOGY_TYPE.equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 8192);
            if (applicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfo);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    public Bundle Messages_gKt() {
        Bundle bundle = new Bundle();
        switch (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            case -1:
                bundle.putParcelable("obj", (Parcelable) this.IsEnabledMessage);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.IsEnabledMessage);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.IsEnabledMessage);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.IsEnabledMessage);
                break;
        }
        bundle.putInt("type", this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        bundle.putInt("int1", this.FlutterError);
        bundle.putInt("int2", this.ColorUtilsCompanion);
        bundle.putString("string1", this.WakelockPlusApiCompanion);
        ColorStateList colorStateList = this.ToggleMessage;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.WakelockPlusApi;
        if (mode != IsEnabledMessageCompanion) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    public String toString() {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == -1) {
            return String.valueOf(this.IsEnabledMessage);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0));
        switch (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.IsEnabledMessage).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.IsEnabledMessage).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.WakelockPlusApiCompanion);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(ColorUtils())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.FlutterError);
                if (this.ColorUtilsCompanion != 0) {
                    sb.append(" off=");
                    sb.append(this.ColorUtilsCompanion);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.IsEnabledMessage);
                break;
        }
        if (this.ToggleMessage != null) {
            sb.append(" tint=");
            sb.append(this.ToggleMessage);
        }
        if (this.WakelockPlusApi != IsEnabledMessageCompanion) {
            sb.append(" mode=");
            sb.append(this.WakelockPlusApi);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void ColorUtilsCompanion(boolean z) {
        this.Messages_gKt = this.WakelockPlusApi.name();
        switch (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            case -1:
                if (z) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.ToggleMessageCompanion = (Parcelable) this.IsEnabledMessage;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (z) {
                    Bitmap bitmap = (Bitmap) this.IsEnabledMessage;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.ColorUtils = byteArrayOutputStream.toByteArray();
                    return;
                }
                this.ToggleMessageCompanion = (Parcelable) this.IsEnabledMessage;
                return;
            case 2:
                this.ColorUtils = ((String) this.IsEnabledMessage).getBytes(Charset.forName(C.UTF16_NAME));
                return;
            case 3:
                this.ColorUtils = (byte[]) this.IsEnabledMessage;
                return;
            case 4:
            case 6:
                this.ColorUtils = this.IsEnabledMessage.toString().getBytes(Charset.forName(C.UTF16_NAME));
                return;
        }
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void ToggleMessageCompanion() {
        this.WakelockPlusApi = PorterDuff.Mode.valueOf(this.Messages_gKt);
        switch (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            case -1:
                Parcelable parcelable = this.ToggleMessageCompanion;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.IsEnabledMessage = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.ToggleMessageCompanion;
                if (parcelable2 != null) {
                    this.IsEnabledMessage = parcelable2;
                    return;
                }
                byte[] bArr = this.ColorUtils;
                this.IsEnabledMessage = bArr;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 3;
                this.FlutterError = 0;
                this.ColorUtilsCompanion = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.ColorUtils, Charset.forName(C.UTF16_NAME));
                this.IsEnabledMessage = str;
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 2 && this.WakelockPlusApiCompanion == null) {
                    this.WakelockPlusApiCompanion = str.split(Global.COLON, -1)[0];
                    return;
                }
                return;
            case 3:
                this.IsEnabledMessage = this.ColorUtils;
                return;
        }
    }

    public static IconCompat ColorUtils(Icon icon) {
        return Api23Impl.ColorUtilsCompanion(icon);
    }

    static Bitmap ColorUtilsCompanion(Bitmap bitmap, boolean z) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f = iMin;
        float f2 = 0.5f * f;
        float f3 = 0.9166667f * f2;
        if (z) {
            float f4 = 0.010416667f * f;
            paint.setColor(0);
            paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f2, f2, f3, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static String IsEnabledMessageCompanion(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        static int IsEnabledMessage(Object obj) {
            return ((Icon) obj).getType();
        }

        static int ColorUtils(Object obj) {
            return ((Icon) obj).getResId();
        }

        static Uri ColorUtilsCompanion(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    static class Api26Impl {
        private Api26Impl() {
        }

        static Icon FlutterError(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        static Icon FlutterError(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static int IsEnabledMessageCompanion(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return Api28Impl.IsEnabledMessage(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return -1;
            }
        }

        static String IsEnabledMessage(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return Api28Impl.IsEnabledMessageCompanion(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }

        static IconCompat ColorUtilsCompanion(Object obj) {
            Preconditions.IsEnabledMessage(obj);
            int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(obj);
            if (iIsEnabledMessageCompanion == 2) {
                return IconCompat.ColorUtilsCompanion(null, IsEnabledMessage(obj), FlutterError(obj));
            }
            if (iIsEnabledMessageCompanion == 4) {
                return IconCompat.IsEnabledMessageCompanion(ColorUtils(obj));
            }
            if (iIsEnabledMessageCompanion == 6) {
                return IconCompat.ColorUtilsCompanion(ColorUtils(obj));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.IsEnabledMessage = obj;
            return iconCompat;
        }

        static int FlutterError(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return Api28Impl.ColorUtils(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return 0;
            }
        }

        static Uri ColorUtils(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return Api28Impl.ColorUtilsCompanion(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }

        static Icon FlutterError(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                case -1:
                    return (Icon) iconCompat.IsEnabledMessage;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.IsEnabledMessage);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.IsEnabledMessageCompanion(), iconCompat.FlutterError);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.IsEnabledMessage, iconCompat.FlutterError, iconCompat.ColorUtilsCompanion);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.IsEnabledMessage);
                    break;
                case 5:
                    if (Build.VERSION.SDK_INT >= 26) {
                        iconCreateWithBitmap = Api26Impl.FlutterError((Bitmap) iconCompat.IsEnabledMessage);
                    } else {
                        iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.ColorUtilsCompanion((Bitmap) iconCompat.IsEnabledMessage, false));
                    }
                    break;
                case 6:
                    if (Build.VERSION.SDK_INT >= 30) {
                        iconCreateWithBitmap = Api30Impl.FlutterError(iconCompat.ColorUtilsCompanion());
                    } else {
                        if (context == null) {
                            StringBuilder sb = new StringBuilder("Context is required to resolve the file uri of the icon: ");
                            sb.append(iconCompat.ColorUtilsCompanion());
                            throw new IllegalArgumentException(sb.toString());
                        }
                        InputStream inputStreamColorUtils = iconCompat.ColorUtils(context);
                        if (inputStreamColorUtils == null) {
                            StringBuilder sb2 = new StringBuilder("Cannot load adaptive icon from uri: ");
                            sb2.append(iconCompat.ColorUtilsCompanion());
                            throw new IllegalStateException(sb2.toString());
                        }
                        if (Build.VERSION.SDK_INT >= 26) {
                            iconCreateWithBitmap = Api26Impl.FlutterError(BitmapFactory.decodeStream(inputStreamColorUtils));
                        } else {
                            iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.ColorUtilsCompanion(BitmapFactory.decodeStream(inputStreamColorUtils), false));
                        }
                    }
                    break;
            }
            if (iconCompat.ToggleMessage != null) {
                iconCreateWithBitmap.setTintList(iconCompat.ToggleMessage);
            }
            if (iconCompat.WakelockPlusApi != IconCompat.IsEnabledMessageCompanion) {
                iconCreateWithBitmap.setTintMode(iconCompat.WakelockPlusApi);
            }
            return iconCreateWithBitmap;
        }

        static Drawable IsEnabledMessageCompanion(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }
    }

    private static String FlutterError(int i) {
        switch (i) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }
}
