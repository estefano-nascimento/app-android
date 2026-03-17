package br.com.xp.components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.shared.util.ConvertUnit;
import br.com.xp.xpviewcomponents.R;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010 \u001a\u00020\r2\u0006\u0010#\u001a\u00020\u0013¢\u0006\u0004\b \u0010$J\u0017\u0010%\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b%\u0010\u001bJ\u0015\u0010'\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u0013¢\u0006\u0004\b'\u0010$R\u0018\u0010*\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\"\u0010+\u001a\u00020\u00188\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u001bR\"\u0010\u0019\u001a\u00020\u00188\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010,\u001a\u0004\b0\u0010.\"\u0004\b1\u0010\u001bR\"\u00102\u001a\u00020\b8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u0010\u001eR\"\u00107\u001a\u00020\b8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b7\u00103\u001a\u0004\b8\u00105\"\u0004\b9\u0010\u001eR\"\u0010\u001c\u001a\u00020\b8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001c\u00103\u001a\u0004\b:\u00105\"\u0004\b;\u0010\u001eR\"\u0010=\u001a\u00020<8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010C\u001a\u00020<8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bC\u0010>\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR\"\u0010F\u001a\u00020\u00148\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010L\u001a\u00020\u00148\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bL\u0010G\u001a\u0004\bM\u0010I\"\u0004\bN\u0010KR\"\u0010O\u001a\u00020\u00148\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bO\u0010G\u001a\u0004\bP\u0010I\"\u0004\bQ\u0010KR\"\u0010R\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bR\u00103\u001a\u0004\bS\u00105\"\u0004\bT\u0010\u001eR\"\u0010U\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u00103\u001a\u0004\bV\u00105\"\u0004\bW\u0010\u001eR\"\u0010X\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bX\u00103\u001a\u0004\bY\u00105\"\u0004\bZ\u0010\u001e"}, d2 = {"Lbr/com/xp/components/XPCircularProgress;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "p0", "IsEnabledMessage", "(I)I", "p1", "", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "", "Landroid/graphics/Paint;", "p2", "ColorUtils", "(Landroid/graphics/Canvas;Ljava/lang/String;Landroid/graphics/Paint;)V", "", "progress", "setProgress", "(F)V", "startAngle", "setStartAngle", "(I)V", "intValue", "setColor", "ColorUtilsCompanion", "()V", TtmlNode.ATTR_TTS_COLOR, "(Ljava/lang/String;)V", "setProgressWithAnimation", "value", "setProgressText", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError", "stroke", CoreConstants.Wrapper.Type.FLUTTER, "getStroke$xpviewcomponents_ricoRelease", "()F", "setStroke$xpviewcomponents_ricoRelease", "getProgress$xpviewcomponents_ricoRelease", "setProgress$xpviewcomponents_ricoRelease", "min", "I", "getMin$xpviewcomponents_ricoRelease", "()I", "setMin$xpviewcomponents_ricoRelease", "max", "getMax$xpviewcomponents_ricoRelease", "setMax$xpviewcomponents_ricoRelease", "getStartAngle$xpviewcomponents_ricoRelease", "setStartAngle$xpviewcomponents_ricoRelease", "Landroid/graphics/RectF;", "primaryRectF", "Landroid/graphics/RectF;", "getPrimaryRectF$xpviewcomponents_ricoRelease", "()Landroid/graphics/RectF;", "setPrimaryRectF$xpviewcomponents_ricoRelease", "(Landroid/graphics/RectF;)V", "secondaryRectF", "getSecondaryRectF$xpviewcomponents_ricoRelease", "setSecondaryRectF$xpviewcomponents_ricoRelease", "progressBackgroundPaint", "Landroid/graphics/Paint;", "getProgressBackgroundPaint$xpviewcomponents_ricoRelease", "()Landroid/graphics/Paint;", "setProgressBackgroundPaint$xpviewcomponents_ricoRelease", "(Landroid/graphics/Paint;)V", "progressColorPaint", "getProgressColorPaint$xpviewcomponents_ricoRelease", "setProgressColorPaint$xpviewcomponents_ricoRelease", "progressTextPaint", "getProgressTextPaint$xpviewcomponents_ricoRelease", "setProgressTextPaint$xpviewcomponents_ricoRelease", "progressColor", "getProgressColor", "setProgressColor", "progressTextColor", "getProgressTextColor", "setProgressTextColor", "progressBackgroundColor", "getProgressBackgroundColor", "setProgressBackgroundColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class XPCircularProgress extends View {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private String FlutterError;
    private int max;
    private int min;
    private RectF primaryRectF;
    private float progress;
    private int progressBackgroundColor;
    private Paint progressBackgroundPaint;
    private int progressColor;
    private Paint progressColorPaint;
    private int progressTextColor;
    private Paint progressTextPaint;
    private RectF secondaryRectF;
    private int startAngle;
    private float stroke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPCircularProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.stroke = 1.0f;
        this.max = 100;
        this.primaryRectF = new RectF();
        this.secondaryRectF = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.BackHandlerKtBackHandler11, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        try {
            this.stroke = typedArrayObtainStyledAttributes.getDimension(R.styleable.LocalFullyDrawnReporterOwner, this.stroke);
            this.progress = typedArrayObtainStyledAttributes.getFloat(R.styleable.BackHandlerKtBackHandler3, this.progress);
            this.progressColor = typedArrayObtainStyledAttributes.getColor(R.styleable.BackHandlerKtBackHandlerbackCallback11, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            this.progressBackgroundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.BackHandlerKtBackHandler21, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.FlutterError)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            this.progressTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.LocalActivityResultRegistryOwnerLocalComposition1, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ICustomTabsService)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            this.FlutterError = typedArrayObtainStyledAttributes.getString(R.styleable.ComponentActivityKt);
            this.min = typedArrayObtainStyledAttributes.getInt(R.styleable.BackHandlerKtBackHandler21invokeinlinedonDispose1, this.min);
            this.max = typedArrayObtainStyledAttributes.getInt(R.styleable.BackHandlerKt, this.max);
            this.startAngle = IsEnabledMessage(typedArrayObtainStyledAttributes.getInt(R.styleable.LocalActivityResultRegistryOwner, this.startAngle));
            typedArrayObtainStyledAttributes.recycle();
            Paint paint = new Paint(1);
            this.progressBackgroundPaint = paint;
            paint.setColor(this.progressBackgroundColor);
            paint.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 1.0f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.stroke);
            Paint paint2 = new Paint(1);
            this.progressColorPaint = paint2;
            paint2.setColor(this.progressColor);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(this.stroke);
            Paint paint3 = new Paint();
            this.progressTextPaint = paint3;
            paint3.setTypeface(Typeface.SANS_SERIF);
            paint3.setColor(this.progressTextColor);
            paint3.setAntiAlias(true);
            paint3.setStyle(Paint.Style.FILL);
            ConvertUnit.Companion companion = ConvertUnit.INSTANCE;
            paint3.setTextSize(ConvertUnit.Companion.ColorUtilsCompanion());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private static int IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = ((p0 * SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) / 100) - 90;
        int i6 = i2 + 87;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    @Override // android.view.View
    protected void onMeasure(int p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iMin = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), p0), View.getDefaultSize(getSuggestedMinimumHeight(), p1));
        setMeasuredDimension(iMin, iMin);
        RectF rectF = this.secondaryRectF;
        float f = this.stroke / 2.0f;
        float f2 = 0.0f + f;
        float f3 = iMin - f;
        rectF.set(f2, f2, f3, f3);
        this.primaryRectF.set(this.stroke, this.secondaryRectF.top + this.stroke, this.secondaryRectF.right - this.stroke, this.secondaryRectF.bottom - this.stroke);
        int i4 = IsEnabledMessage + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    protected void onDraw(Canvas p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onDraw(p0);
        p0.drawOval(this.primaryRectF, this.progressBackgroundPaint);
        p0.drawArc(this.primaryRectF, this.startAngle, (this.progress * 360.0f) / this.max, false, this.progressColorPaint);
        ColorUtils(p0, String.valueOf(this.progress), this.progressTextPaint);
        int i4 = FlutterError + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 46 / 0;
        }
    }

    private void ColorUtils(Canvas p0, String p1, Paint p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        String strToggleMessageCompanion = KotlinExtensionsKt.ToggleMessageCompanion(String.valueOf(this.progress));
        if (!(!KotlinExtensionsKt.ColorUtilsCompanion(this.FlutterError))) {
            int i4 = IsEnabledMessage + 107;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.checkNotNull(this.FlutterError);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            strToggleMessageCompanion = this.FlutterError;
            Intrinsics.checkNotNull(strToggleMessageCompanion);
        }
        p0.drawText(strToggleMessageCompanion, (getWidth() / 2.0f) - (p2.measureText(strToggleMessageCompanion) / 2.0f), (getHeight() / 2.0f) - ((p2.descent() + p2.ascent()) / 2.0f), p2);
    }

    public final void setProgress(float progress) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.progress = progress;
            invalidate();
            throw null;
        }
        this.progress = progress;
        invalidate();
        int i3 = IsEnabledMessage + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setStartAngle(int startAngle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.startAngle = IsEnabledMessage(startAngle);
        int i4 = IsEnabledMessage + 25;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setColor(int intValue) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        this.progressColor = ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(intValue)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.progressColorPaint.setColor(this.progressColor);
            this.progressTextPaint.setColor(this.progressTextColor);
            invalidate();
            requestLayout();
            return;
        }
        this.progressColorPaint.setColor(this.progressColor);
        this.progressTextPaint.setColor(this.progressTextColor);
        invalidate();
        requestLayout();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setColor(String color) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(color, "");
            this.progressColor = Color.parseColor(color);
            ColorUtilsCompanion();
        } else {
            Intrinsics.checkNotNullParameter(color, "");
            this.progressColor = Color.parseColor(color);
            ColorUtilsCompanion();
            int i3 = 20 / 0;
        }
    }

    public void setProgressWithAnimation(float progress) {
        ObjectAnimator objectAnimatorOfFloat;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            float[] fArr = new float[1];
            fArr[1] = progress;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "progress", fArr);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "progress", progress);
        }
        objectAnimatorOfFloat.setDuration(1500L);
        objectAnimatorOfFloat.start();
        int i3 = FlutterError + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setProgressText(String value) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(value, "");
        this.FlutterError = value;
        invalidate();
        int i4 = IsEnabledMessage + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setStroke$xpviewcomponents_ricoRelease(float f) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.stroke = f;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setStartAngle$xpviewcomponents_ricoRelease(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        this.startAngle = i;
        int i6 = i3 + 1;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setSecondaryRectF$xpviewcomponents_ricoRelease(RectF rectF) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rectF, "");
        this.secondaryRectF = rectF;
        int i4 = FlutterError + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
    }

    public final void setProgressTextPaint$xpviewcomponents_ricoRelease(Paint paint) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(paint, "");
        this.progressTextPaint = paint;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setProgressTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        this.progressTextColor = i;
        if (i5 == 0) {
            int i6 = 87 / 0;
        }
        int i7 = i3 + 99;
        FlutterError = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 37 / 0;
        }
    }

    public final void setProgressColorPaint$xpviewcomponents_ricoRelease(Paint paint) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(paint, "");
        this.progressColorPaint = paint;
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        int i5 = IsEnabledMessage + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 73 / 0;
        }
    }

    public final void setProgressColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        this.progressColor = i;
        if (i5 != 0) {
            int i6 = 37 / 0;
        }
        int i7 = i3 + 45;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
    }

    public final void setProgressBackgroundPaint$xpviewcomponents_ricoRelease(Paint paint) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(paint, "");
        this.progressBackgroundPaint = paint;
        int i4 = FlutterError + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setProgressBackgroundColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 31;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        this.progressBackgroundColor = i;
        if (i5 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i6 = i4 + 5;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setProgress$xpviewcomponents_ricoRelease(float f) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.progress = f;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setPrimaryRectF$xpviewcomponents_ricoRelease(RectF rectF) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rectF, "");
        this.primaryRectF = rectF;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setMin$xpviewcomponents_ricoRelease(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 33;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        this.min = i;
        int i6 = i4 + 23;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setMax$xpviewcomponents_ricoRelease(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        this.max = i;
        int i6 = i3 + 47;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final float getStroke$xpviewcomponents_ricoRelease() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.stroke;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getStartAngle$xpviewcomponents_ricoRelease() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.startAngle;
        int i5 = i2 + 97;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final RectF getSecondaryRectF$xpviewcomponents_ricoRelease() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        RectF rectF = this.secondaryRectF;
        int i5 = i2 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return rectF;
    }

    public final Paint getProgressTextPaint$xpviewcomponents_ricoRelease() {
        Paint paint;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            paint = this.progressTextPaint;
            int i4 = 51 / 0;
        } else {
            paint = this.progressTextPaint;
        }
        int i5 = i2 + 5;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return paint;
    }

    public final int getProgressTextColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.progressTextColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Paint getProgressColorPaint$xpviewcomponents_ricoRelease() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Paint paint = this.progressColorPaint;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return paint;
        }
        throw null;
    }

    public final int getProgressColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.progressColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Paint getProgressBackgroundPaint$xpviewcomponents_ricoRelease() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Paint paint = this.progressBackgroundPaint;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return paint;
    }

    public final int getProgressBackgroundColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.progressBackgroundColor;
        int i6 = i3 + 73;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final float getProgress$xpviewcomponents_ricoRelease() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.progress;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final RectF getPrimaryRectF$xpviewcomponents_ricoRelease() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        RectF rectF = this.primaryRectF;
        int i4 = i3 + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return rectF;
    }

    public final int getMin$xpviewcomponents_ricoRelease() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.min;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getMax$xpviewcomponents_ricoRelease() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.max;
        int i6 = i3 + 27;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }
}
