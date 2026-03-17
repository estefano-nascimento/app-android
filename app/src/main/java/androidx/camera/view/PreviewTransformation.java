package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import androidx.camera.core.Logger;
import androidx.camera.view.PreviewView;
import androidx.camera.view.internal.compat.quirk.DeviceQuirks;
import androidx.camera.view.internal.compat.quirk.TextureViewRotationQuirk;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class PreviewTransformation {
    private static final PreviewView.ScaleType ToggleMessageCompanion = PreviewView.ScaleType.FILL_CENTER;
    boolean ColorUtils;
    PreviewView.ScaleType ColorUtilsCompanion = ToggleMessageCompanion;
    Size FlutterError;
    int IsEnabledMessage;
    Rect IsEnabledMessageCompanion;
    int Messages_gKt;
    Rect WakelockPlusApi;

    PreviewTransformation() {
    }

    final void IsEnabledMessageCompanion(Size size, int i, View view) {
        Size size2;
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            Logger.IsEnabledMessageCompanion();
            return;
        }
        Rect rect = this.IsEnabledMessageCompanion;
        if (rect == null || (size2 = this.FlutterError) == null) {
            return;
        }
        if (view instanceof TextureView) {
            TextureView textureView = (TextureView) view;
            Preconditions.ColorUtilsCompanion((rect == null || size2 == null) ? false : true);
            RectF rectF = new RectF(0.0f, 0.0f, this.FlutterError.getWidth(), this.FlutterError.getHeight());
            int iFlutterError = -TransformUtils.IsEnabledMessage(this.Messages_gKt);
            if (((TextureViewRotationQuirk) DeviceQuirks.ColorUtils(TextureViewRotationQuirk.class)) != null) {
                iFlutterError += TextureViewRotationQuirk.FlutterError(this.ColorUtils);
            }
            textureView.setTransform(TransformUtils.ColorUtils(rectF, rectF, iFlutterError));
        } else {
            Display display = view.getDisplay();
            if (display != null && display.getRotation() != this.Messages_gKt) {
                Logger.FlutterError();
            }
        }
        Preconditions.ColorUtilsCompanion((this.IsEnabledMessageCompanion == null || this.FlutterError == null) ? false : true);
        Matrix matrixColorUtils = ColorUtils(size, i);
        RectF rectF2 = new RectF(0.0f, 0.0f, this.FlutterError.getWidth(), this.FlutterError.getHeight());
        matrixColorUtils.mapRect(rectF2);
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(rectF2.width() / this.FlutterError.getWidth());
        view.setScaleY(rectF2.height() / this.FlutterError.getHeight());
        view.setTranslationX(rectF2.left - view.getLeft());
        view.setTranslationY(rectF2.top - view.getTop());
    }

    private RectF ColorUtilsCompanion(Size size, int i) {
        Matrix.ScaleToFit scaleToFit;
        RectF rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        Size sizeColorUtils = ColorUtils();
        RectF rectF2 = new RectF(0.0f, 0.0f, sizeColorUtils.getWidth(), sizeColorUtils.getHeight());
        Matrix matrix = new Matrix();
        PreviewView.ScaleType scaleType = this.ColorUtilsCompanion;
        switch (AnonymousClass1.IsEnabledMessageCompanion[scaleType.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case 6:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                Logger.FlutterError();
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (scaleType == PreviewView.ScaleType.FIT_CENTER || scaleType == PreviewView.ScaleType.FIT_START || scaleType == PreviewView.ScaleType.FIT_END) {
            matrix.setRectToRect(rectF2, rectF, scaleToFit);
        } else {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            matrix.invert(matrix);
        }
        matrix.mapRect(rectF2);
        if (i != 1) {
            return rectF2;
        }
        float width = size.getWidth() / 2.0f;
        float f = width + width;
        return new RectF(f - rectF2.right, rectF2.top, f - rectF2.left, rectF2.bottom);
    }

    /* JADX INFO: renamed from: androidx.camera.view.PreviewTransformation$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[PreviewView.ScaleType.values().length];
            IsEnabledMessageCompanion = iArr;
            try {
                iArr[PreviewView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessageCompanion[PreviewView.ScaleType.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessageCompanion[PreviewView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessageCompanion[PreviewView.ScaleType.FILL_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                IsEnabledMessageCompanion[PreviewView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                IsEnabledMessageCompanion[PreviewView.ScaleType.FILL_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private Size ColorUtils() {
        if (TransformUtils.IsEnabledMessageCompanion(this.IsEnabledMessage)) {
            return new Size(this.WakelockPlusApi.height(), this.WakelockPlusApi.width());
        }
        return new Size(this.WakelockPlusApi.width(), this.WakelockPlusApi.height());
    }

    final Matrix FlutterError(Size size, int i) {
        if (this.IsEnabledMessageCompanion == null || this.FlutterError == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        ColorUtils(size, i).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, this.FlutterError.getWidth(), this.FlutterError.getHeight()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    private Matrix ColorUtils(Size size, int i) {
        RectF rectFColorUtilsCompanion;
        Preconditions.ColorUtilsCompanion((this.IsEnabledMessageCompanion == null || this.FlutterError == null) ? false : true);
        if (TransformUtils.IsEnabledMessageCompanion(size, ColorUtils())) {
            rectFColorUtilsCompanion = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        } else {
            rectFColorUtilsCompanion = ColorUtilsCompanion(size, i);
        }
        Matrix matrixColorUtils = TransformUtils.ColorUtils(new RectF(this.IsEnabledMessageCompanion), rectFColorUtilsCompanion, this.IsEnabledMessage);
        if (this.ColorUtils) {
            if (TransformUtils.IsEnabledMessageCompanion(this.IsEnabledMessage)) {
                matrixColorUtils.preScale(1.0f, -1.0f, this.IsEnabledMessageCompanion.centerX(), this.IsEnabledMessageCompanion.centerY());
            } else {
                matrixColorUtils.preScale(-1.0f, 1.0f, this.IsEnabledMessageCompanion.centerX(), this.IsEnabledMessageCompanion.centerY());
            }
        }
        return matrixColorUtils;
    }
}
