package br.com.xpinc.mobile.facialbiometrics.shared.extensions;

import android.graphics.Bitmap;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/graphics/Bitmap;", "", "ColorUtilsCompanion", "(Landroid/graphics/Bitmap;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BitmapExtensionsKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public static final String ColorUtilsCompanion(Bitmap bitmap) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bitmap, "");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 95, byteArrayOutputStream);
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "");
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return strEncodeToString;
    }
}
