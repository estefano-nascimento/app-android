package androidx.camera.core.internal.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Logger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageUtil {
    private ImageUtil() {
    }

    public static float[] ColorUtils(Size size) {
        return new float[]{0.0f, 0.0f, size.getWidth(), 0.0f, size.getWidth(), size.getHeight(), 0.0f, size.getHeight()};
    }

    public static float IsEnabledMessageCompanion(float f, float f2, float f3, float f4) {
        return Math.min(Math.min(f, f2), Math.min(f3, f4));
    }

    public static Rational ColorUtilsCompanion(int i, Rational rational) {
        if (i == 90 || i == 270) {
            return rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator());
        }
        return new Rational(rational.getNumerator(), rational.getDenominator());
    }

    public static byte[] ColorUtilsCompanion(ImageProxy imageProxy) throws CodecFailedException {
        if (imageProxy.ColorUtilsCompanion() != 256) {
            if (imageProxy.ColorUtilsCompanion() != 35) {
                imageProxy.ColorUtilsCompanion();
                Logger.IsEnabledMessageCompanion();
                return null;
            }
            byte[] bArrColorUtils = ColorUtils(imageProxy);
            int iToggleMessage = imageProxy.ToggleMessage();
            int iIsEnabledMessageCompanion = imageProxy.IsEnabledMessageCompanion();
            Rect rectColorUtils = IsEnabledMessageCompanion(imageProxy) ? imageProxy.ColorUtils() : null;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            YuvImage yuvImage = new YuvImage(bArrColorUtils, 17, iToggleMessage, iIsEnabledMessageCompanion, null);
            if (rectColorUtils == null) {
                rectColorUtils = new Rect(0, 0, iToggleMessage, iIsEnabledMessageCompanion);
            }
            if (!yuvImage.compressToJpeg(rectColorUtils, 100, byteArrayOutputStream)) {
                throw new CodecFailedException("YuvImage failed to encode jpeg.", CodecFailedException.FailureType.ENCODE_FAILED);
            }
            return byteArrayOutputStream.toByteArray();
        }
        ByteBuffer byteBufferIsEnabledMessage = imageProxy.FlutterError()[0].IsEnabledMessage();
        byte[] bArr = new byte[byteBufferIsEnabledMessage.capacity()];
        byteBufferIsEnabledMessage.rewind();
        byteBufferIsEnabledMessage.get(bArr);
        return IsEnabledMessageCompanion(imageProxy) ? ColorUtilsCompanion(bArr, imageProxy.ColorUtils()) : bArr;
    }

    public static byte[] ColorUtils(ImageProxy imageProxy) {
        ImageProxy.PlaneProxy planeProxy = imageProxy.FlutterError()[0];
        ImageProxy.PlaneProxy planeProxy2 = imageProxy.FlutterError()[1];
        ImageProxy.PlaneProxy planeProxy3 = imageProxy.FlutterError()[2];
        ByteBuffer byteBufferIsEnabledMessage = planeProxy.IsEnabledMessage();
        ByteBuffer byteBufferIsEnabledMessage2 = planeProxy2.IsEnabledMessage();
        ByteBuffer byteBufferIsEnabledMessage3 = planeProxy3.IsEnabledMessage();
        byteBufferIsEnabledMessage.rewind();
        byteBufferIsEnabledMessage2.rewind();
        byteBufferIsEnabledMessage3.rewind();
        int iRemaining = byteBufferIsEnabledMessage.remaining();
        byte[] bArr = new byte[((imageProxy.ToggleMessage() * imageProxy.IsEnabledMessageCompanion()) / 2) + iRemaining];
        int iToggleMessage = 0;
        for (int i = 0; i < imageProxy.IsEnabledMessageCompanion(); i++) {
            byteBufferIsEnabledMessage.get(bArr, iToggleMessage, imageProxy.ToggleMessage());
            iToggleMessage += imageProxy.ToggleMessage();
            byteBufferIsEnabledMessage.position(Math.min(iRemaining, (byteBufferIsEnabledMessage.position() - imageProxy.ToggleMessage()) + planeProxy.FlutterError()));
        }
        int iIsEnabledMessageCompanion = imageProxy.IsEnabledMessageCompanion() / 2;
        int iToggleMessage2 = imageProxy.ToggleMessage() / 2;
        int iFlutterError = planeProxy3.FlutterError();
        int iFlutterError2 = planeProxy2.FlutterError();
        int iColorUtils = planeProxy3.ColorUtils();
        int iColorUtils2 = planeProxy2.ColorUtils();
        byte[] bArr2 = new byte[iFlutterError];
        byte[] bArr3 = new byte[iFlutterError2];
        for (int i2 = 0; i2 < iIsEnabledMessageCompanion; i2++) {
            byteBufferIsEnabledMessage3.get(bArr2, 0, Math.min(iFlutterError, byteBufferIsEnabledMessage3.remaining()));
            byteBufferIsEnabledMessage2.get(bArr3, 0, Math.min(iFlutterError2, byteBufferIsEnabledMessage2.remaining()));
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i3 < iToggleMessage2) {
                bArr[iToggleMessage] = bArr2[i4];
                bArr[iToggleMessage + 1] = bArr3[i5];
                i4 += iColorUtils;
                i5 += iColorUtils2;
                i3++;
                iToggleMessage += 2;
            }
        }
        return bArr;
    }

    private static byte[] ColorUtilsCompanion(byte[] bArr, Rect rect) throws CodecFailedException {
        if (rect == null) {
            return bArr;
        }
        try {
            BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false);
            Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect, new BitmapFactory.Options());
            bitmapRegionDecoderNewInstance.recycle();
            if (bitmapDecodeRegion == null) {
                throw new CodecFailedException("Decode byte array failed.", CodecFailedException.FailureType.DECODE_FAILED);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (!bitmapDecodeRegion.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream)) {
                throw new CodecFailedException("Encode bitmap failed.", CodecFailedException.FailureType.ENCODE_FAILED);
            }
            bitmapDecodeRegion.recycle();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new CodecFailedException("Decode byte array failed.", CodecFailedException.FailureType.DECODE_FAILED);
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder("Decode byte array failed with illegal argument.");
            sb.append(e);
            throw new CodecFailedException(sb.toString(), CodecFailedException.FailureType.DECODE_FAILED);
        }
    }

    public static boolean FlutterError(Size size, Rational rational) {
        if (rational != null && rational.floatValue() > 0.0f) {
            int width = size.getWidth();
            int height = size.getHeight();
            float numerator = rational.getNumerator();
            float denominator = rational.getDenominator();
            if ((height != Math.round((width / numerator) * denominator) || width != Math.round((height / denominator) * numerator)) && !rational.isNaN()) {
                return true;
            }
        }
        return false;
    }

    private static boolean IsEnabledMessageCompanion(ImageProxy imageProxy) {
        return !new Size(imageProxy.ColorUtils().width(), imageProxy.ColorUtils().height()).equals(new Size(imageProxy.ToggleMessage(), imageProxy.IsEnabledMessageCompanion()));
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class CodecFailedException extends Exception {
        public FailureType IsEnabledMessage;

        public enum FailureType {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        CodecFailedException(String str, FailureType failureType) {
            super(str);
            this.IsEnabledMessage = failureType;
        }
    }

    public static Rect ColorUtilsCompanion(Size size, Rational rational) {
        int i;
        if (rational == null || rational.floatValue() <= 0.0f || rational.isNaN()) {
            Logger.IsEnabledMessageCompanion();
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        float f = width;
        float f2 = height;
        float f3 = f / f2;
        int numerator = rational.getNumerator();
        int denominator = rational.getDenominator();
        int i2 = 0;
        if (rational.floatValue() > f3) {
            int iRound = Math.round((f / numerator) * denominator);
            i = (height - iRound) / 2;
            height = iRound;
        } else {
            int iRound2 = Math.round((f2 / denominator) * numerator);
            int i3 = (width - iRound2) / 2;
            width = iRound2;
            i = 0;
            i2 = i3;
        }
        return new Rect(i2, i, width + i2, height + i);
    }
}
