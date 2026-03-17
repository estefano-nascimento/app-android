package br.com.xpinc.mobile.soma.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.util.AttributeSet;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.material.textfield.TextInputEditText;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR*\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001dR*\u0010$\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u001f\"\u0004\b&\u0010!R\u0014\u0010)\u001a\u00020'8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010(R$\u0010\u0014\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020'8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b*\u0010(\"\u0004\b\u0019\u0010+R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001dR$\u0010-\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b,\u0010\u001d\"\u0004\b\u0014\u0010!R\u0016\u0010*\u001a\u00020.8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b1\u0010\u001dR\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001dR\u0016\u0010,\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b2\u0010\u001dR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0016\u00102\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u00104"}, d2 = {"Lbr/com/xpinc/mobile/soma/textfield/SomaXpTokenTextField;", "Lcom/google/android/material/textfield/TextInputEditText;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "onSizeChanged", "(IIII)V", "", "onPreDraw", "()Z", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "IsEnabledMessageCompanion", "(Landroid/graphics/Canvas;III)V", "", "p4", "p5", "IsEnabledMessage", "(IILandroid/graphics/Canvas;I[FI)V", "value", "characterCount", "I", "getCharacterCount", "()I", "setCharacterCount", "(I)V", "ToggleMessage", "FlutterError", "lineSpacing", "getLineSpacing", "setLineSpacing", "", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "WakelockPlusApi", "(F)V", "Messages_gKt", "ColorUtilsCompanion", "Landroid/graphics/Paint;", "WakelockPlusApiCompanion", "Landroid/graphics/Paint;", "ToggleMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCodec", "[F", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpTokenTextField extends TextInputEditText {
    private static int ArtificialStackFrames = 0;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 6;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 0;
    private static int _CREATION = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int FlutterError;
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private float[] WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Paint WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private int Messages_gKt;
    private int characterCount;
    private int lineSpacing;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpTokenTextField(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = WakelockPlusApiCompanioncodec2 + 81;
            int i5 = i4 % 128;
            _CREATION = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 45;
            WakelockPlusApiCompanioncodec2 = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i10 = 2 % 2;
            i = android.R.attr.editTextStyle;
        }
        if ((i3 & 8) != 0) {
            int i11 = WakelockPlusApiCompanioncodec2 + 29;
            _CREATION = i11 % 128;
            int i12 = i11 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpTokenTextField(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.characterCount = FlutterError;
        int iColorUtils = (int) ContextExtensionKt.ColorUtils(context, R.attr.ColorUtilsCompanion);
        this.FlutterError = iColorUtils;
        this.lineSpacing = iColorUtils;
        float fColorUtils = ContextExtensionKt.ColorUtils(context, R.attr.IsEnabledMessageCompanion);
        this.ColorUtils = fColorUtils;
        this.IsEnabledMessageCompanion = fColorUtils;
        int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtils);
        this.IsEnabledMessage = iIsEnabledMessageCompanion;
        this.ColorUtilsCompanion = iIsEnabledMessageCompanion;
        this.WakelockPlusApi = new Paint();
        this.ToggleMessageCompanion = (int) ContextExtensionKt.ColorUtils(context, R.attr.ColorUtilsCompanion);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new float[0];
        setBackground(null);
        this.WakelockPlusApi.set(getPaint());
        setCursorVisible(false);
        setSelection(String.valueOf(getText()).length());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaybackStateCompatApi22Impl, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setCharacterCount(typedArrayObtainStyledAttributes.getInt(R.styleable.PlaybackStateCompatCustomAction1, FlutterError));
        setLineSpacing((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatMediaKeyAction, iColorUtils));
        IsEnabledMessageCompanion(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatBuilder, iIsEnabledMessageCompanion));
        IsEnabledMessage(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatCustomActionBuilder, fColorUtils));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setCharacterCount(int i) {
        int i2 = 2 % 2;
        this.characterCount = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        invalidate();
        int i3 = WakelockPlusApiCompanioncodec2 + 15;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setLineSpacing(int i) {
        int i2 = 2 % 2;
        int i3 = _CREATION + 81;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            this.lineSpacing = i;
            invalidate();
        } else {
            this.lineSpacing = i;
            invalidate();
            int i4 = 67 / 0;
        }
    }

    private final void IsEnabledMessage(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion = f;
            this.WakelockPlusApi.setStrokeWidth(f);
            invalidate();
        } else {
            this.IsEnabledMessageCompanion = f;
            this.WakelockPlusApi.setStrokeWidth(f);
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = _CREATION + 39;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            this.ColorUtilsCompanion = i;
            this.WakelockPlusApi.setColor(i);
            invalidate();
            int i4 = 37 / 0;
        } else {
            this.ColorUtilsCompanion = i;
            this.WakelockPlusApi.setColor(i);
            invalidate();
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 39;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i;
        int i2 = 2 % 2;
        super.onSizeChanged(p0, p1, p2, p3);
        int width = (getWidth() - getPaddingRight()) - getPaddingLeft();
        int i3 = this.lineSpacing;
        if (i3 < 0) {
            int i4 = _CREATION + 13;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            i = i4 % 2 != 0 ? width % ((this.characterCount + 5) >>> 1) : width / ((this.characterCount * 2) - 1);
        } else {
            int i5 = this.characterCount;
            i = (width - (i3 * (i5 - 1))) / i5;
        }
        this.WakelockPlusApiCompanion = i;
        int i6 = _CREATION + 97;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 52 / 0;
        }
    }

    @Override // android.widget.TextView, android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int length;
        int length2;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            super.onPreDraw();
            getText();
            throw null;
        }
        boolean zOnPreDraw = super.onPreDraw();
        Editable text = getText();
        if (text != null) {
            length = text.length();
            int i3 = _CREATION + 73;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
        } else {
            length = 0;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new float[length];
        Editable text2 = getText();
        if (text2 != null) {
            int i5 = WakelockPlusApiCompanioncodec2 + 25;
            _CREATION = i5 % 128;
            if (i5 % 2 == 0) {
                text2.length();
                throw null;
            }
            length2 = text2.length();
        } else {
            length2 = 0;
        }
        this.WakelockPlusApi.getTextWidths(getText(), 0, length2, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        return zOnPreDraw;
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onDraw(Canvas p0) {
        int i;
        int i2 = 2 % 2;
        int i3 = _CREATION + 115;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.Messages_gKt = getPaddingLeft();
        this.ToggleMessage = getHeight() - getPaddingBottom();
        int i5 = this.characterCount;
        for (int i6 = 0; i6 < i5; i6++) {
            IsEnabledMessageCompanion(p0, this.Messages_gKt, this.ToggleMessage, this.WakelockPlusApiCompanion);
            if (length() > i6) {
                IsEnabledMessage(this.Messages_gKt, this.WakelockPlusApiCompanion, p0, i6, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ToggleMessage);
            }
            int i7 = this.Messages_gKt;
            int i8 = this.lineSpacing;
            if (i8 < 0) {
                int i9 = WakelockPlusApiCompanioncodec2 + 49;
                _CREATION = i9 % 128;
                i = i9 % 2 == 0 ? this.WakelockPlusApiCompanion % 3 : this.WakelockPlusApiCompanion * 2;
            } else {
                i = i8 + this.WakelockPlusApiCompanion;
            }
            this.Messages_gKt = i7 + i;
        }
    }

    private final void IsEnabledMessageCompanion(Canvas p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = _CREATION + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != null) {
            float f = p1;
            float f2 = p2;
            p0.drawLine(f, f2, f + p3, f2, this.WakelockPlusApi);
            int i4 = WakelockPlusApiCompanioncodec2 + 89;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final void IsEnabledMessage(int p0, int p1, Canvas p2, int p3, float[] p4, int p5) {
        int i = 2 % 2;
        int i2 = _CREATION + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = p1 / 2;
        TextPaint paint = getPaint();
        if (paint != null && p4.length > 0 && p2 != null) {
            p2.drawText(String.valueOf(getText()), p3, p3 + 1, (i4 + p0) - (p4[0] / 2.0f), p5 - this.ToggleMessageCompanion, (Paint) paint);
        }
        int i5 = _CREATION + 49;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/soma/textfield/SomaXpTokenTextField$Companion;", "", "<init>", "()V", "", "FlutterError", "I", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getLineSpacing() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 45;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return this.lineSpacing;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getCharacterCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 43;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.characterCount;
        int i6 = i2 + 67;
        _CREATION = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpTokenTextField(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpTokenTextField(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpTokenTextField(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }
}
