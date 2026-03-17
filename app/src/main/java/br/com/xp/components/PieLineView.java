package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.xpviewcomponents.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 *2\u00020\u0001:\u0001*B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\fJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u000bJ\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001b¢\u0006\u0004\b\u001a\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u001fH\u0014¢\u0006\u0004\b \u0010!R\u0014\u0010\u0011\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010("}, d2 = {"Lbr/com/xp/components/PieLineView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "attr", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "p0", "p1", "p2", "", "ColorUtils", "", "stroke", "setStroke", "(F)V", "percent", "setPercent", "(I)V", TtmlNode.ATTR_TTS_COLOR, "setPaintColor", "", "(Ljava/lang/String;)V", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Paint;", "IsEnabledMessageCompanion", "Landroid/graphics/Paint;", "I", "Landroid/graphics/RectF;", "ColorUtilsCompanion", "Landroid/graphics/RectF;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PieLineView extends View {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private RectF IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Paint ColorUtils;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/PieLineView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PieLineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        Paint paint = new Paint(1);
        this.ColorUtils = paint;
        this.IsEnabledMessageCompanion = 90;
        this.IsEnabledMessage = new RectF();
        paint.setStyle(Paint.Style.STROKE);
        ColorUtils(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PieLineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        Paint paint = new Paint(1);
        this.ColorUtils = paint;
        this.IsEnabledMessageCompanion = 90;
        this.IsEnabledMessage = new RectF();
        paint.setStyle(Paint.Style.STROKE);
        ColorUtils(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PieLineView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Paint paint = new Paint(1);
        this.ColorUtils = paint;
        this.IsEnabledMessageCompanion = 90;
        this.IsEnabledMessage = new RectF();
        paint.setStyle(Paint.Style.STROKE);
        ColorUtils(context, null);
    }

    private final void ColorUtils(Context context, AttributeSet attributeSet) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        if (attributeSet != null) {
            int i5 = i3 + 41;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatMediaSessionImplApi28, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
            int color = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi21ExtraSession, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            int i7 = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaSessionCompatMediaSessionImplApi22, SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS);
            float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi29, context.getResources().getDimension(R.dimen.ColorUtilsCompanion));
            typedArrayObtainStyledAttributes.recycle();
            setPaintColor(color);
            setPercent(i7);
            setStroke(dimension);
        }
    }

    public final void setStroke(float stroke) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.setStrokeWidth(stroke);
            invalidate();
            throw null;
        }
        this.ColorUtils.setStrokeWidth(stroke);
        invalidate();
        int i3 = Messages_gKt + 35;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 41 / 0;
        }
    }

    public final void setPercent(int percent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion = percent;
            invalidate();
        } else {
            this.IsEnabledMessageCompanion = percent;
            invalidate();
            throw null;
        }
    }

    public final void setPaintColor(int color) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.setColor(color);
            invalidate();
        } else {
            this.ColorUtils.setColor(color);
            invalidate();
            throw null;
        }
    }

    public final void setPaintColor(String color) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(color, "");
            this.ColorUtils.setColor(Color.parseColor(color));
            invalidate();
        } else {
            Intrinsics.checkNotNullParameter(color, "");
            this.ColorUtils.setColor(Color.parseColor(color));
            invalidate();
            throw null;
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iMin = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), p0), View.getDefaultSize(getSuggestedMinimumHeight(), p1));
        setMeasuredDimension(iMin, iMin);
        float f = iMin;
        this.IsEnabledMessage.set(this.ColorUtils.getStrokeWidth(), this.ColorUtils.getStrokeWidth(), f - this.ColorUtils.getStrokeWidth(), f - this.ColorUtils.getStrokeWidth());
        int i4 = Messages_gKt + 93;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onDraw(p0);
        p0.drawArc(this.IsEnabledMessage, -90.0f, this.IsEnabledMessageCompanion, true, this.ColorUtils);
        int i4 = ToggleMessage + 63;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 27;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
