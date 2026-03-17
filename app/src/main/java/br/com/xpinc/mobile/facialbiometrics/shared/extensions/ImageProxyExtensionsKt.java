package br.com.xpinc.mobile.facialbiometrics.shared.extensions;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import androidx.camera.core.ImageProxy;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/camera/core/ImageProxy;", "Landroid/graphics/Bitmap;", "IsEnabledMessage", "(Landroidx/camera/core/ImageProxy;)Landroid/graphics/Bitmap;", "", "p0", "IsEnabledMessageCompanion", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "p1", "FlutterError", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ImageProxyExtensionsKt {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public static final Bitmap IsEnabledMessage(ImageProxy imageProxy) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(imageProxy, "");
        ByteBuffer byteBufferIsEnabledMessage = imageProxy.FlutterError()[0].IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(byteBufferIsEnabledMessage, "");
        int iRemaining = byteBufferIsEnabledMessage.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBufferIsEnabledMessage.get(bArr);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iRemaining);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeByteArray, "");
        Bitmap bitmapIsEnabledMessageCompanion = IsEnabledMessageCompanion(bitmapDecodeByteArray, imageProxy.IsEnabledMessage().IsEnabledMessageCompanion());
        int i4 = ColorUtils + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return bitmapIsEnabledMessageCompanion;
    }

    private static Bitmap IsEnabledMessageCompanion(Bitmap bitmap, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(bitmap, "");
        if (i != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
            Intrinsics.checkNotNullExpressionValue(bitmap, "");
        }
        int i5 = FlutterError + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bitmap;
    }

    public static final Bitmap FlutterError(Bitmap bitmap) {
        int i;
        int i2;
        int i3 = 2 % 2;
        int i4 = FlutterError + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bitmap, "");
            i = 20054;
            i2 = 8768;
        } else {
            Intrinsics.checkNotNullParameter(bitmap, "");
            i = 320;
            i2 = 480;
        }
        return Bitmap.createScaledBitmap(bitmap, i, i2, true);
    }
}
