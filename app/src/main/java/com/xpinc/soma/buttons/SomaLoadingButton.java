package com.xpinc.soma.buttons;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.logging.type.LogSeverity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0017R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0016\u0010\u000e\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'R\u0016\u0010\u001e\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010'R\u0016\u0010,\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010'R\u0016\u0010-\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010'R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010'R\u0014\u0010.\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00100R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00102R\u0018\u0010(\u001a\u0006*\u000204048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00105R*\u00108\u001a\u0002062\u0006\u00107\u001a\u0002068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b8\u0010:\"\u0004\b;\u0010<"}, d2 = {"Lcom/xpinc/soma/buttons/SomaLoadingButton;", "Lcom/xpinc/soma/buttons/SomaButton;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "onDetachedFromWindow", "()V", "ColorUtilsCompanion", "IsEnabledMessage", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", TtmlNode.ATTR_TTS_COLOR, "setTextColor", "(I)V", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "", "WakelockPlusApiCompanion", "Ljava/lang/CharSequence;", "ColorUtils", "Ljava/lang/Integer;", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "IsEnabledMessageCompanion", "", "ToggleMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ArtificialStackFrames", "FlutterError", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "WakelockPlusApi", "ToggleMessage", "Messages_gKt", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "", "value", "isLoading", "Z", "()Z", "setLoading", "(Z)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaLoadingButton extends SomaButton {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private float FlutterError;
    private Integer ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Drawable IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ValueAnimator ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RectF Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private float ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Paint WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private float ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private float ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private CharSequence IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private float WakelockPlusApi;
    private boolean isLoading;

    public /* synthetic */ SomaLoadingButton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaLoadingButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        this.Messages_gKt = new RectF();
        Paint paint = new Paint();
        paint.setStrokeWidth(2.0f);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = paint;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setRepeatCount(-1);
        this.ArtificialStackFrames = valueAnimatorOfFloat;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.RatingCompatStarStyle, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setLoading(typedArrayObtainStyledAttributes.getBoolean(R.styleable.RatingCompat1, false));
        valueAnimatorOfFloat.setDuration(typedArrayObtainStyledAttributes.getInt(R.styleable.IMediaControllerCallback, LogSeverity.ALERT_VALUE));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xpinc.soma.buttons.SomaLoadingButton$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SomaLoadingButton.FlutterError(this.IsEnabledMessageCompanion, valueAnimator);
            }
        });
    }

    @Override // android.view.View
    protected final void onDetachedFromWindow() {
        this.ArtificialStackFrames.removeAllUpdateListeners();
        super.onDetachedFromWindow();
    }

    private final void ColorUtilsCompanion() {
        this.Messages_gKt.set(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom());
        IsEnabledMessage();
    }

    private final void IsEnabledMessage() {
        this.WakelockPlusApiCompanion = this.Messages_gKt.bottom - this.Messages_gKt.top;
        float f = this.Messages_gKt.right - this.Messages_gKt.left;
        this.FlutterError = f;
        float f2 = this.WakelockPlusApiCompanion;
        float f3 = f2 - (f2 / 2.0f);
        float f4 = f / 4.0f;
        if (f4 <= f3) {
            f3 = f4;
        }
        this.WakelockPlusApi = f3;
        this.ToggleMessage = getWidth() / 2;
        this.ToggleMessageCompanion = getHeight() / 2;
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onDraw(Canvas p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.isLoading) {
            p0.save();
            p0.rotate(this.ColorUtilsCompanion, this.ToggleMessage, this.ToggleMessageCompanion);
            float f = this.ToggleMessage;
            float f2 = this.WakelockPlusApi;
            float f3 = this.ToggleMessageCompanion;
            p0.drawLine(f - f2, f3, f + f2, f3, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            p0.restore();
        }
        super.onDraw(p0);
    }

    @Override // android.widget.TextView
    public final void setTextColor(int color) {
        super.setTextColor(color);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setColor(color);
    }

    @Override // com.google.android.material.button.MaterialButton, android.view.View
    public final void onSizeChanged(int p0, int p1, int p2, int p3) {
        super.onSizeChanged(p0, p1, p2, p3);
        ColorUtilsCompanion();
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int left, int top, int right, int bottom) {
        super.setPadding(left, top, right, bottom);
        ColorUtilsCompanion();
    }

    public static /* synthetic */ void FlutterError(SomaLoadingButton somaLoadingButton, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(somaLoadingButton, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "");
        somaLoadingButton.ColorUtilsCompanion = ((Float) animatedValue).floatValue();
        somaLoadingButton.IsEnabledMessage();
    }

    public final void setLoading(boolean z) {
        this.isLoading = z;
        if (!z) {
            CharSequence charSequence = this.IsEnabledMessage;
            if (charSequence != null) {
                setText(charSequence);
            }
            Integer num = this.ColorUtils;
            if (num != null) {
                setMinWidth(num.intValue());
            }
            Drawable drawable = this.IsEnabledMessageCompanion;
            if (drawable != null) {
                setIcon(drawable);
            }
            this.ArtificialStackFrames.cancel();
            return;
        }
        this.IsEnabledMessage = getText();
        this.ColorUtils = Integer.valueOf(getMinWidth());
        this.IsEnabledMessageCompanion = getIcon();
        setText("");
        setMinWidth(getWidth());
        setIcon(null);
        this.ArtificialStackFrames.start();
    }

    /* JADX INFO: renamed from: isLoading, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaLoadingButton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaLoadingButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaLoadingButton(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
