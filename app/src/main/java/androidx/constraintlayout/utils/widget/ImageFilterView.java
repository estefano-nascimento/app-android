package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.R;

/* JADX INFO: loaded from: classes6.dex */
public class ImageFilterView extends AppCompatImageView {
    ViewOutlineProvider ColorUtils;
    Drawable[] ColorUtilsCompanion;
    LayerDrawable FlutterError;
    RectF IsEnabledMessage;
    private float IsEnabledMessageCompanion;
    private ImageMatrix Messages_gKt;
    private float ToggleMessage;
    private boolean ToggleMessageCompanion;
    private Path WakelockPlusApi;
    private float WakelockPlusApiCompanion;

    static class ImageMatrix {
        float[] ColorUtilsCompanion = new float[20];
        ColorMatrix IsEnabledMessage = new ColorMatrix();
        ColorMatrix ToggleMessage = new ColorMatrix();
        float ColorUtils = 1.0f;
        float FlutterError = 1.0f;
        float IsEnabledMessageCompanion = 1.0f;
        float WakelockPlusApiCompanion = 1.0f;

        ImageMatrix() {
        }

        private void IsEnabledMessage(float f) {
            float f2 = 1.0f - f;
            float f3 = 0.2999f * f2;
            float f4 = 0.587f * f2;
            float f5 = f2 * 0.114f;
            float[] fArr = this.ColorUtilsCompanion;
            fArr[0] = f3 + f;
            fArr[1] = f4;
            fArr[2] = f5;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f3;
            fArr[6] = f4 + f;
            fArr[7] = f5;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f3;
            fArr[11] = f4;
            fArr[12] = f5 + f;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        private void ColorUtilsCompanion(float f) {
            float fLog;
            float fPow;
            float fLog2;
            if (f <= 0.0f) {
                f = 0.01f;
            }
            float f2 = (5000.0f / f) / 100.0f;
            if (f2 > 66.0f) {
                double d = f2 - 60.0f;
                fPow = ((float) Math.pow(d, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d, 0.07551484555006027d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f2)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            if (f2 < 66.0f) {
                fLog2 = f2 > 19.0f ? (((float) Math.log(f2 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f;
            } else {
                fLog2 = 255.0f;
            }
            float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
            float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
            float fLog3 = (float) Math.log(50.0d);
            float fLog4 = (float) Math.log(40.0d);
            float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float fMin5 = fMin2 / Math.min(255.0f, Math.max((fLog3 * 99.4708f) - 161.11957f, 0.0f));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max((fLog4 * 138.51773f) - 305.0448f, 0.0f));
            float[] fArr = this.ColorUtilsCompanion;
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = fMin6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        private void FlutterError(float f) {
            float[] fArr = this.ColorUtilsCompanion;
            fArr[0] = f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        final void IsEnabledMessageCompanion(ImageView imageView) {
            boolean z;
            this.IsEnabledMessage.reset();
            float f = this.FlutterError;
            boolean z2 = true;
            if (f != 1.0f) {
                IsEnabledMessage(f);
                this.IsEnabledMessage.set(this.ColorUtilsCompanion);
                z = true;
            } else {
                z = false;
            }
            float f2 = this.IsEnabledMessageCompanion;
            if (f2 != 1.0f) {
                this.ToggleMessage.setScale(f2, f2, f2, 1.0f);
                this.IsEnabledMessage.postConcat(this.ToggleMessage);
                z = true;
            }
            float f3 = this.WakelockPlusApiCompanion;
            if (f3 != 1.0f) {
                ColorUtilsCompanion(f3);
                this.ToggleMessage.set(this.ColorUtilsCompanion);
                this.IsEnabledMessage.postConcat(this.ToggleMessage);
            } else {
                z2 = z;
            }
            float f4 = this.ColorUtils;
            if (f4 != 1.0f) {
                FlutterError(f4);
                this.ToggleMessage.set(this.ColorUtilsCompanion);
                this.IsEnabledMessage.postConcat(this.ToggleMessage);
            } else if (!z2) {
                imageView.clearColorFilter();
                return;
            }
            imageView.setColorFilter(new ColorMatrixColorFilter(this.IsEnabledMessage));
        }
    }

    public ImageFilterView(Context context) {
        super(context);
        this.Messages_gKt = new ImageMatrix();
        this.ToggleMessageCompanion = true;
        this.IsEnabledMessageCompanion = 0.0f;
        this.ToggleMessage = 0.0f;
        this.WakelockPlusApiCompanion = Float.NaN;
        IsEnabledMessageCompanion((AttributeSet) null);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Messages_gKt = new ImageMatrix();
        this.ToggleMessageCompanion = true;
        this.IsEnabledMessageCompanion = 0.0f;
        this.ToggleMessage = 0.0f;
        this.WakelockPlusApiCompanion = Float.NaN;
        IsEnabledMessageCompanion(attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Messages_gKt = new ImageMatrix();
        this.ToggleMessageCompanion = true;
        this.IsEnabledMessageCompanion = 0.0f;
        this.ToggleMessage = 0.0f;
        this.WakelockPlusApiCompanion = Float.NaN;
        IsEnabledMessageCompanion(attributeSet);
    }

    private void IsEnabledMessageCompanion(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable._init_lambda4);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.accessensureViewModelStore);
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.accessaddObserverForBackInvoker) {
                    this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == R.styleable.ensureViewModelStore) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R.styleable.addObserverForBackInvoker) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R.styleable._init_lambda5) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R.styleable.addObserverForBackInvokerlambda7) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == R.styleable.createFullyDrawnExecutor) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R.styleable.accessonBackPresseds1027565324) {
                    this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getBoolean(index, this.ToggleMessageCompanion);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.ColorUtilsCompanion = drawableArr;
                drawableArr[0] = getDrawable();
                this.ColorUtilsCompanion[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.ColorUtilsCompanion);
                this.FlutterError = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.IsEnabledMessageCompanion * 255.0f));
                super.setImageDrawable(this.FlutterError);
            }
        }
    }

    public void setSaturation(float f) {
        this.Messages_gKt.FlutterError = f;
        this.Messages_gKt.IsEnabledMessageCompanion(this);
    }

    public void setContrast(float f) {
        this.Messages_gKt.IsEnabledMessageCompanion = f;
        this.Messages_gKt.IsEnabledMessageCompanion(this);
    }

    public void setWarmth(float f) {
        this.Messages_gKt.WakelockPlusApiCompanion = f;
        this.Messages_gKt.IsEnabledMessageCompanion(this);
    }

    public void setCrossfade(float f) {
        this.IsEnabledMessageCompanion = f;
        if (this.ColorUtilsCompanion != null) {
            if (!this.ToggleMessageCompanion) {
                this.FlutterError.getDrawable(0).setAlpha((int) ((1.0f - this.IsEnabledMessageCompanion) * 255.0f));
            }
            this.FlutterError.getDrawable(1).setAlpha((int) (this.IsEnabledMessageCompanion * 255.0f));
            super.setImageDrawable(this.FlutterError);
        }
    }

    public void setBrightness(float f) {
        this.Messages_gKt.ColorUtils = f;
        this.Messages_gKt.IsEnabledMessageCompanion(this);
    }

    public void setRoundPercent(float f) {
        boolean z = this.ToggleMessage != f;
        this.ToggleMessage = f;
        if (f != 0.0f) {
            if (this.WakelockPlusApi == null) {
                this.WakelockPlusApi = new Path();
            }
            if (this.IsEnabledMessage == null) {
                this.IsEnabledMessage = new RectF();
            }
            if (this.ColorUtils == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterView.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), (Math.min(r3, r4) * ImageFilterView.this.ToggleMessage) / 2.0f);
                    }
                };
                this.ColorUtils = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.ToggleMessage) / 2.0f;
            this.IsEnabledMessage.set(0.0f, 0.0f, width, height);
            this.WakelockPlusApi.reset();
            this.WakelockPlusApi.addRoundRect(this.IsEnabledMessage, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.WakelockPlusApiCompanion = f;
            float f2 = this.ToggleMessage;
            this.ToggleMessage = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.WakelockPlusApiCompanion != f;
        this.WakelockPlusApiCompanion = f;
        if (f != 0.0f) {
            if (this.WakelockPlusApi == null) {
                this.WakelockPlusApi = new Path();
            }
            if (this.IsEnabledMessage == null) {
                this.IsEnabledMessage = new RectF();
            }
            if (this.ColorUtils == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterView.2
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.WakelockPlusApiCompanion);
                    }
                };
                this.ColorUtils = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            this.IsEnabledMessage.set(0.0f, 0.0f, getWidth(), getHeight());
            this.WakelockPlusApi.reset();
            Path path = this.WakelockPlusApi;
            RectF rectF = this.IsEnabledMessage;
            float f3 = this.WakelockPlusApiCompanion;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }
}
