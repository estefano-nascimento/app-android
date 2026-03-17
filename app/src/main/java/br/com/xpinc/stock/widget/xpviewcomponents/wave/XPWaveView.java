package br.com.xpinc.stock.widget.xpviewcomponents.wave;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.widget.R;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0013J/\u0010\u0018\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u0019R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010$R*\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t8C@CX\u0082\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b%\u0010*R*\u0010-\u001a\u00020+2\u0006\u0010\f\u001a\u00020+8C@CX\u0083\u000e¢\u0006\u0012\n\u0004\b\"\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u0010/\u001a\u00020+2\u0006\u0010\f\u001a\u00020+8C@CX\u0083\u000e¢\u0006\u0012\n\u0004\b%\u0010,\u001a\u0004\b\"\u0010.\"\u0004\b\u0011\u00100R*\u0010(\u001a\u00020+2\u0006\u0010\f\u001a\u00020+8C@CX\u0083\u000e¢\u0006\u0012\n\u0004\b/\u0010,\u001a\u0004\b/\u0010.\"\u0004\b%\u00100R*\u0010\u0017\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t8C@CX\u0083\u000e¢\u0006\u0012\n\u0004\b(\u0010'\u001a\u0004\b \u0010)\"\u0004\b\u0011\u0010*R*\u0010 \u001a\u0002012\u0006\u0010\f\u001a\u0002018C@CX\u0083\u000e¢\u0006\u0012\n\u0004\b-\u00102\u001a\u0004\b%\u00103\"\u0004\b%\u00104R*\u0010&\u001a\u00020+2\u0006\u0010\f\u001a\u00020+8C@CX\u0083\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010,\u001a\u0004\b5\u0010.\"\u0004\b\"\u00100"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/wave/XPWaveView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "p1", "p2", "p3", "", "FlutterError", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "()V", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "WakelockPlusApiCompanion", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "Landroid/graphics/Paint;", "Messages_gKt", "Landroid/graphics/Paint;", "ColorUtils", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "IsEnabledMessage", "ToggleMessage", "I", "ToggleMessageCompanion", "()I", "(I)V", "", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F", "ColorUtilsCompanion", "(F)V", "", "J", "()J", "(J)V", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPWaveView extends View {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private float ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RectF IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private long Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Paint ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private float ToggleMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = i3 | i4 | i;
        int i8 = (~((~i) | i4)) | i3;
        int i9 = ~((~i3) | i4);
        int i10 = i3 + i4 + i2 + (1132004924 * i6) + ((-2047965933) * i5);
        int i11 = i10 * i10;
        int i12 = ((1650805025 * i3) - 289800192) + ((-1513965855) * i4) + ((-565098208) * i7) + (i8 * 565098208) + (565098208 * i9) + ((-2079064064) * i2) + (1823473664 * i6) + (830210048 * i5) + ((-1143341056) * i11);
        int i13 = ((i3 * (-767560105)) - 1188649921) + (i4 * (-767559017)) + (i7 * (-544)) + (i8 * 544) + (i9 * 544) + (i2 * (-767559561)) + (i6 * 1544553956) + (i5 * (-1468578859)) + (i11 * (-2108293120));
        int i14 = i12 + (i13 * i13 * (-2075787264));
        if (i14 != 1) {
            return i14 != 2 ? i14 != 3 ? IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr);
        }
        XPWaveView xPWaveView = (XPWaveView) objArr[0];
        int i15 = 2 % 2;
        int i16 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApi = i16 % 128;
        int i17 = i16 % 2;
        xPWaveView.IsEnabledMessage.set(xPWaveView.getPaddingStart(), xPWaveView.getPaddingTop(), xPWaveView.getWidth() - xPWaveView.getPaddingEnd(), xPWaveView.getHeight() - xPWaveView.getPaddingBottom());
        int i18 = WakelockPlusApi + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i18 % 128;
        int i19 = i18 % 2;
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPWaveView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = new Paint();
        this.IsEnabledMessage = new RectF();
        this.ToggleMessageCompanion = 0.5f;
        this.WakelockPlusApiCompanion = 100;
        this.Messages_gKt = 500L;
        this.ToggleMessage = 20.0f;
        FlutterError(context, null, R.attr.IsEnabledMessage, R.style.WakelockPlusApi);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPWaveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.ColorUtils = new Paint();
        this.IsEnabledMessage = new RectF();
        this.ToggleMessageCompanion = 0.5f;
        this.WakelockPlusApiCompanion = 100;
        this.Messages_gKt = 500L;
        this.ToggleMessage = 20.0f;
        FlutterError(context, attributeSet, R.attr.IsEnabledMessage, R.style.WakelockPlusApi);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPWaveView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.ColorUtils = new Paint();
        this.IsEnabledMessage = new RectF();
        this.ToggleMessageCompanion = 0.5f;
        this.WakelockPlusApiCompanion = 100;
        this.Messages_gKt = 500L;
        this.ToggleMessage = 20.0f;
        FlutterError(context, attributeSet, i, R.style.WakelockPlusApi);
    }

    private final void FlutterError(Context p0, AttributeSet p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = p0.obtainStyledAttributes(p1, R.styleable.ContextAware, p2, p3);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        IsEnabledMessage(typedArrayObtainStyledAttributes.getColor(R.styleable.ContextAwareKtwithContextAvailable21, ContextExtensionKt.ColorUtils(p0, R.color.WakelockPlusApiCodec)));
        FlutterError(typedArrayObtainStyledAttributes.getFloat(R.styleable.ContextAwareKt, 0.0f));
        IsEnabledMessage(typedArrayObtainStyledAttributes.getFloat(R.styleable.ActivityResult, 0.5f));
        FlutterError(typedArrayObtainStyledAttributes.getInt(R.styleable.OnContextAvailableListener, 100));
        IsEnabledMessage(typedArrayObtainStyledAttributes.getInteger(R.styleable.ContextAwareKtwithContextAvailable2listener1, 500));
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1166823291, -1166823291, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{this, Float.valueOf(typedArrayObtainStyledAttributes.getDimension(R.styleable.ActivityResultCompanion, 20.0f))}, QueueFile.ElementInputStream.ColorUtilsCompanion());
        typedArrayObtainStyledAttributes.recycle();
        this.ColorUtils.setColor(ToggleMessageCompanion());
        this.ColorUtils.setStrokeWidth(WakelockPlusApi());
        this.ColorUtils.setDither(true);
        this.ColorUtils.setStyle(Paint.Style.STROKE);
        int i4 = WakelockPlusApi + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessage(XPWaveView xPWaveView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPWaveView, "");
            Intrinsics.checkNotNullParameter(valueAnimator, "");
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "");
            xPWaveView.ColorUtilsCompanion(((Float) animatedValue).floatValue());
            xPWaveView.IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPWaveView, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "");
        xPWaveView.ColorUtilsCompanion(((Float) animatedValue2).floatValue());
        if (xPWaveView.IsEnabledMessageCompanion() >= 0.5f) {
            xPWaveView.ColorUtils.setAlpha((int) ((1.0f - xPWaveView.IsEnabledMessageCompanion()) * 255.0f));
        } else {
            xPWaveView.ColorUtils.setAlpha(255);
        }
        if (xPWaveView.IsEnabledMessageCompanion() > 0.0f) {
            Paint paint = xPWaveView.ColorUtils;
            float f = xPWaveView.IsEnabledMessage.right / 2.0f;
            float f2 = xPWaveView.IsEnabledMessage.bottom / 2.0f;
            float fIsEnabledMessageCompanion = xPWaveView.IsEnabledMessageCompanion();
            int iToggleMessageCompanion = xPWaveView.ToggleMessageCompanion();
            int iToggleMessageCompanion2 = xPWaveView.ToggleMessageCompanion();
            Context context = xPWaveView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            int iColorUtils = ContextExtensionKt.ColorUtils(context, R.color.ToggleMessage);
            Context context2 = xPWaveView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            paint.setShader(new RadialGradient(f, f2, fIsEnabledMessageCompanion * 1000.0f, new int[]{iToggleMessageCompanion, iToggleMessageCompanion2, iColorUtils, ContextExtensionKt.ColorUtils(context2, R.color.ToggleMessage)}, new float[]{0.0f, RangesKt.coerceAtMost(xPWaveView.ColorUtils(), 1.0f), RangesKt.coerceAtMost(xPWaveView.ColorUtils() + ((Float) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -1884119050, 1884119052, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{xPWaveView}, QueueFile.ElementInputStream.ColorUtilsCompanion())).floatValue(), 1.0f), 1.0f}, Shader.TileMode.CLAMP));
        }
        xPWaveView.invalidate();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.wave.XPWaveView$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 33;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                XPWaveView.FlutterError(this.ColorUtils, valueAnimator);
                int i5 = IsEnabledMessage + 65;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        valueAnimatorOfFloat.setDuration(IsEnabledMessage());
        valueAnimatorOfFloat.start();
        int i2 = WakelockPlusApi + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onDraw(p0);
        p0.drawCircle(this.IsEnabledMessage.right / 2.0f, this.IsEnabledMessage.bottom / 2.0f, Messages_gKt() * IsEnabledMessageCompanion(), this.ColorUtils);
        int i4 = WakelockPlusApi + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        XPWaveView xPWaveView = (XPWaveView) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int iIntValue2 = ((Number) objArr[2]).intValue();
        int iIntValue3 = ((Number) objArr[3]).intValue();
        int iIntValue4 = ((Number) objArr[4]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onSizeChanged(iIntValue, iIntValue2, iIntValue3, iIntValue4);
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1335935666, -1335935665, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{xPWaveView}, QueueFile.ElementInputStream.ColorUtilsCompanion());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
        return null;
    }

    @Override // android.view.View
    public final void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.setPadding(left, top, right, bottom);
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1335935666, -1335935665, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{this}, QueueFile.ElementInputStream.ColorUtilsCompanion());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        XPWaveView xPWaveView = (XPWaveView) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        float f = xPWaveView.ToggleMessageCompanion;
        if (i3 != 0) {
            return Float.valueOf(f);
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPWaveView xPWaveView = (XPWaveView) objArr[0];
        float fFloatValue = ((Number) objArr[1]).floatValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        xPWaveView.ToggleMessage = fFloatValue;
        int i5 = i3 + 119;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int p0, int p1, int p2, int p3) {
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 2069837218, -2069837215, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{this, Integer.valueOf(p0), Integer.valueOf(p1), Integer.valueOf(p2), Integer.valueOf(p3)}, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    private final void WakelockPlusApiCompanion() {
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1335935666, -1335935665, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{this}, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    private final void ColorUtils(float f) {
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1166823291, -1166823291, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{this, Float.valueOf(f)}, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    private final void IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i3 + 85;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        this.FlutterError = i;
        if (i5 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i6 = i3 + 91;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi;
        int i4 = i3 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        this.WakelockPlusApiCompanion = i;
        int i6 = i3 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void FlutterError(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 69;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        this.ColorUtilsCompanion = f;
        int i5 = i2 + 5;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void IsEnabledMessage(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        this.ToggleMessageCompanion = f;
        int i5 = i3 + 31;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void IsEnabledMessage(long j) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        this.Messages_gKt = j;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.IsEnabledMessageCompanion = f;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    private final float WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final int ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 69;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.FlutterError;
        int i6 = i2 + 77;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    private final int Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        int i5 = this.WakelockPlusApiCompanion;
        int i6 = i3 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    private final float ColorUtils() {
        float f;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 101;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            f = this.ColorUtilsCompanion;
            int i4 = 0 / 0;
        } else {
            f = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 65;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final float ColorUtilsCompanion() {
        return ((Float) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -1884119050, 1884119052, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{this}, QueueFile.ElementInputStream.ColorUtilsCompanion())).floatValue();
    }

    private final long IsEnabledMessage() {
        long j;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 49;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            j = this.Messages_gKt;
            int i4 = 35 / 0;
        } else {
            j = this.Messages_gKt;
        }
        int i5 = i2 + 15;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 26 / 0;
        }
        return j;
    }

    private final float IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 101;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        float f = this.IsEnabledMessageCompanion;
        int i5 = i2 + 91;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(XPWaveView xPWaveView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPWaveView, valueAnimator);
        if (i3 != 0) {
            throw null;
        }
    }
}
