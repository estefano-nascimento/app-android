package androidx.appcompat.widget;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.core.graphics.drawable.WrappedDrawable;

/* JADX INFO: loaded from: classes2.dex */
class AppCompatProgressBarHelper {
    private static final int[] FlutterError = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    private Bitmap ColorUtilsCompanion;
    private final ProgressBar IsEnabledMessageCompanion;

    AppCompatProgressBarHelper(ProgressBar progressBar) {
        this.IsEnabledMessageCompanion = progressBar;
    }

    void ColorUtils(AttributeSet attributeSet, int i) {
        TintTypedArray tintTypedArrayColorUtils = TintTypedArray.ColorUtils(this.IsEnabledMessageCompanion.getContext(), attributeSet, FlutterError, i, 0);
        Drawable drawableFlutterError = tintTypedArrayColorUtils.FlutterError(0);
        if (drawableFlutterError != null) {
            this.IsEnabledMessageCompanion.setIndeterminateDrawable(ColorUtils(drawableFlutterError));
        }
        Drawable drawableFlutterError2 = tintTypedArrayColorUtils.FlutterError(1);
        if (drawableFlutterError2 != null) {
            this.IsEnabledMessageCompanion.setProgressDrawable(FlutterError(drawableFlutterError2, false));
        }
        tintTypedArrayColorUtils.ColorUtilsCompanion.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    Drawable FlutterError(Drawable drawable, boolean z) {
        if (drawable instanceof WrappedDrawable) {
            WrappedDrawable wrappedDrawable = (WrappedDrawable) drawable;
            Drawable drawableIsEnabledMessage = wrappedDrawable.IsEnabledMessage();
            if (drawableIsEnabledMessage != null) {
                wrappedDrawable.FlutterError(FlutterError(drawableIsEnabledMessage, z));
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    drawableArr[i] = FlutterError(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i2 = 0; i2 < numberOfLayers; i2++) {
                    layerDrawable2.setId(i2, layerDrawable.getId(i2));
                    Api23Impl.ColorUtilsCompanion(layerDrawable, layerDrawable2, i2);
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.ColorUtilsCompanion == null) {
                    this.ColorUtilsCompanion = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(FlutterError());
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    private Drawable ColorUtils(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i = 0; i < numberOfFrames; i++) {
            Drawable drawableFlutterError = FlutterError(animationDrawable.getFrame(i), true);
            drawableFlutterError.setLevel(10000);
            animationDrawable2.addFrame(drawableFlutterError, animationDrawable.getDuration(i));
        }
        animationDrawable2.setLevel(10000);
        return animationDrawable2;
    }

    private Shape FlutterError() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        public static void ColorUtilsCompanion(LayerDrawable layerDrawable, LayerDrawable layerDrawable2, int i) {
            layerDrawable2.setLayerGravity(i, layerDrawable.getLayerGravity(i));
            layerDrawable2.setLayerWidth(i, layerDrawable.getLayerWidth(i));
            layerDrawable2.setLayerHeight(i, layerDrawable.getLayerHeight(i));
            layerDrawable2.setLayerInsetLeft(i, layerDrawable.getLayerInsetLeft(i));
            layerDrawable2.setLayerInsetRight(i, layerDrawable.getLayerInsetRight(i));
            layerDrawable2.setLayerInsetTop(i, layerDrawable.getLayerInsetTop(i));
            layerDrawable2.setLayerInsetBottom(i, layerDrawable.getLayerInsetBottom(i));
            layerDrawable2.setLayerInsetStart(i, layerDrawable.getLayerInsetStart(i));
            layerDrawable2.setLayerInsetEnd(i, layerDrawable.getLayerInsetEnd(i));
        }
    }

    Bitmap ColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
