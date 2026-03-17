package br.com.xpinc.mobile.facialbiometrics.shared.extensions;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Landroid/graphics/Bitmap;", "IsEnabledMessage", "(Ljava/lang/String;)Landroid/graphics/Bitmap;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StringExtensionsKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public static final Bitmap IsEnabledMessage(String str) {
        Bitmap bitmapDecodeByteArray;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            byte[] bArrDecode = Base64.decode(str, 1);
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            byte[] bArrDecode2 = Base64.decode(str, 0);
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode2, 0, bArrDecode2.length);
        }
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeByteArray, "");
        int i3 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return bitmapDecodeByteArray;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
