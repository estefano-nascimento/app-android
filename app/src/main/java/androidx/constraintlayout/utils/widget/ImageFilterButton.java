package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.R;

/* JADX INFO: loaded from: classes6.dex */
public class ImageFilterButton extends AppCompatImageButton {
    Drawable[] ColorUtils;
    RectF ColorUtilsCompanion;
    LayerDrawable FlutterError;
    ViewOutlineProvider IsEnabledMessage;
    private float IsEnabledMessageCompanion;
    private ImageFilterView.ImageMatrix Messages_gKt;
    private float ToggleMessage;
    private Path ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private float WakelockPlusApiCompanion;

    public ImageFilterButton(Context context) {
        super(context);
        this.Messages_gKt = new ImageFilterView.ImageMatrix();
        this.IsEnabledMessageCompanion = 0.0f;
        this.WakelockPlusApiCompanion = 0.0f;
        this.ToggleMessage = Float.NaN;
        this.WakelockPlusApi = true;
        IsEnabledMessageCompanion((AttributeSet) null);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Messages_gKt = new ImageFilterView.ImageMatrix();
        this.IsEnabledMessageCompanion = 0.0f;
        this.WakelockPlusApiCompanion = 0.0f;
        this.ToggleMessage = Float.NaN;
        this.WakelockPlusApi = true;
        IsEnabledMessageCompanion(attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Messages_gKt = new ImageFilterView.ImageMatrix();
        this.IsEnabledMessageCompanion = 0.0f;
        this.WakelockPlusApiCompanion = 0.0f;
        this.ToggleMessage = Float.NaN;
        this.WakelockPlusApi = true;
        IsEnabledMessageCompanion(attributeSet);
    }

    private void IsEnabledMessageCompanion(AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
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
                    this.WakelockPlusApi = typedArrayObtainStyledAttributes.getBoolean(index, this.WakelockPlusApi);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.ColorUtils = drawableArr;
                drawableArr[0] = getDrawable();
                this.ColorUtils[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.ColorUtils);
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
        if (this.ColorUtils != null) {
            if (!this.WakelockPlusApi) {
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
        boolean z = this.WakelockPlusApiCompanion != f;
        this.WakelockPlusApiCompanion = f;
        if (f != 0.0f) {
            if (this.ToggleMessageCompanion == null) {
                this.ToggleMessageCompanion = new Path();
            }
            if (this.ColorUtilsCompanion == null) {
                this.ColorUtilsCompanion = new RectF();
            }
            if (this.IsEnabledMessage == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterButton.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), (Math.min(r3, r4) * ImageFilterButton.this.WakelockPlusApiCompanion) / 2.0f);
                    }
                };
                this.IsEnabledMessage = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.WakelockPlusApiCompanion) / 2.0f;
            this.ColorUtilsCompanion.set(0.0f, 0.0f, width, height);
            this.ToggleMessageCompanion.reset();
            this.ToggleMessageCompanion.addRoundRect(this.ColorUtilsCompanion, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.ToggleMessage = f;
            float f2 = this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.ToggleMessage != f;
        this.ToggleMessage = f;
        if (f != 0.0f) {
            if (this.ToggleMessageCompanion == null) {
                this.ToggleMessageCompanion = new Path();
            }
            if (this.ColorUtilsCompanion == null) {
                this.ColorUtilsCompanion = new RectF();
            }
            if (this.IsEnabledMessage == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterButton.2
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.ToggleMessage);
                    }
                };
                this.IsEnabledMessage = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            this.ColorUtilsCompanion.set(0.0f, 0.0f, getWidth(), getHeight());
            this.ToggleMessageCompanion.reset();
            Path path = this.ToggleMessageCompanion;
            RectF rectF = this.ColorUtilsCompanion;
            float f3 = this.ToggleMessage;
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
