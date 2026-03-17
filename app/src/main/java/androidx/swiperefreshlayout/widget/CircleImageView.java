package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.swiperefreshlayout.R;

/* JADX INFO: loaded from: classes2.dex */
class CircleImageView extends ImageView {
    private int ColorUtils;
    private int ColorUtilsCompanion;
    private Animation.AnimationListener IsEnabledMessageCompanion;

    CircleImageView(Context context) {
        super(context);
        float f = getContext().getResources().getDisplayMetrics().density;
        this.ColorUtils = (int) (3.5f * f);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(R.styleable.ToggleMessage);
        this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.WakelockPlusApi, -328966);
        typedArrayObtainStyledAttributes.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        ViewCompat.ColorUtils(this, f * 4.0f);
        shapeDrawable.getPaint().setColor(this.ColorUtilsCompanion);
        ViewCompat.ColorUtilsCompanion(this, shapeDrawable);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.IsEnabledMessageCompanion;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.IsEnabledMessageCompanion;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i);
            this.ColorUtilsCompanion = i;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class OvalShadow extends OvalShape {
        private CircleImageView FlutterError;
        private Paint IsEnabledMessage;
        private int IsEnabledMessageCompanion;

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float f, float f2) {
            super.onResize(f, f2);
            float f3 = ((int) f) / 2;
            this.IsEnabledMessage.setShader(new RadialGradient(f3, f3, this.IsEnabledMessageCompanion, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            float width = this.FlutterError.getWidth() / 2;
            float height = this.FlutterError.getHeight() / 2;
            canvas.drawCircle(width, height, width, this.IsEnabledMessage);
            canvas.drawCircle(width, height, r0 - this.IsEnabledMessageCompanion, paint);
        }
    }

    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.IsEnabledMessageCompanion = animationListener;
    }
}
