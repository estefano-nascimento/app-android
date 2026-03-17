package br.com.xpinc.mobile.soma.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import io.flutter.plugins.webviewflutter.ResultCompat;
import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 U2\u00020\u0001:\u0002VUB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010%J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000bH\u0002¢\u0006\u0004\b)\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b\u001c\u0010+J\u000f\u0010,\u001a\u00020\u000bH\u0014¢\u0006\u0004\b,\u0010\u001aR\u001b\u0010\u0019\u001a\u00020\u001e8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010-\u001a\u0004\b\u0012\u0010.R\u001b\u0010\u0012\u001a\u00020\u001e8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010-\u001a\u0004\b\u001f\u0010.R\u001b\u0010\u001c\u001a\u00020\u001e8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010-\u001a\u0004\b/\u0010.R\u0016\u0010/\u001a\u0002008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\u001f\u001a\u00020\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b)\u00103R\u0016\u00101\u001a\u00020\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u00105R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u00105R*\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00105\u001a\u0004\b9\u0010:\"\u0004\b;\u0010(R*\u0010<\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u00105\u001a\u0004\b=\u0010:\"\u0004\b>\u0010(R*\u0010?\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u00105\u001a\u0004\b@\u0010:\"\u0004\bA\u0010(R*\u0010B\u001a\u00020\u001e2\u0006\u00107\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010.\"\u0004\bE\u0010#R*\u0010F\u001a\u00020\u001e2\u0006\u00107\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010C\u001a\u0004\bG\u0010.\"\u0004\bH\u0010#R*\u0010I\u001a\u00020\u001e2\u0006\u00107\u001a\u00020\u001e8G@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010C\u001a\u0004\bJ\u0010.\"\u0004\bK\u0010#R\u0014\u0010\u0017\u001a\u00020\u00068CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010:R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010NR\u0016\u0010P\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b6\u0010OR*\u0010Q\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010O\u001a\u0004\bR\u0010\u0018\"\u0004\bS\u0010T"}, d2 = {"Lbr/com/xpinc/mobile/soma/textfield/SomaXpPasswordFieldView;", "Lcom/google/android/material/textfield/TextInputEditText;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "onMeasure", "(II)V", "", "p4", "onLayout", "(ZIIII)V", "IsEnabledMessageCompanion", "(II)I", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "ToggleMessage", "()Z", "ColorUtilsCompanion", "()V", "Landroid/graphics/Paint;", "ColorUtils", "(Z)Landroid/graphics/Paint;", "", "FlutterError", "(Z)F", ContentDisposition.Parameters.Size, "setTextSize", "(F)V", "unit", "(IF)V", TtmlNode.ATTR_TTS_COLOR, "setTextColor", "(I)V", "ToggleMessageCompanion", "Lcom/google/android/material/textfield/TextInputLayout;", "()Lcom/google/android/material/textfield/TextInputLayout;", "onAttachedToWindow", "Lkotlin/Lazy;", "()F", "IsEnabledMessage", "Landroid/text/TextPaint;", "WakelockPlusApiCompanion", "Landroid/text/TextPaint;", "Landroid/graphics/Paint;", "WakelockPlusApi", "I", "Messages_gKt", "value", "passwordFieldLength", "getPasswordFieldLength", "()I", "setPasswordFieldLength", "passwordFieldDotColor", "getPasswordFieldDotColor", "setPasswordFieldDotColor", "passwordFieldDotSelectedColor", "getPasswordFieldDotSelectedColor", "setPasswordFieldDotSelectedColor", "passwordFieldDotSelectedRadius", CoreConstants.Wrapper.Type.FLUTTER, "getPasswordFieldDotSelectedRadius", "setPasswordFieldDotSelectedRadius", "passwordFieldDotRadius", "getPasswordFieldDotRadius", "setPasswordFieldDotRadius", "passwordFieldDotMargin", "getPasswordFieldDotMargin", "setPasswordFieldDotMargin", "", "Lbr/com/xpinc/mobile/soma/textfield/SomaXpPasswordFieldView$ViewHolder;", "Ljava/util/List;", "Z", "WakelockPlusApiCodec", "showPassword", "getShowPassword", "setShowPassword", "(Z)V", "Companion", "ViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpPasswordFieldView extends TextInputEditText {
    private static int ArtificialStackFrames = 1;
    private static final Companion Companion = new Companion(null);
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ToggleMessageCompanion;
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private boolean WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final List<ViewHolder> WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Paint FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Paint WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private TextPaint IsEnabledMessage;
    private int passwordFieldDotColor;
    private float passwordFieldDotMargin;
    private float passwordFieldDotRadius;
    private int passwordFieldDotSelectedColor;
    private float passwordFieldDotSelectedRadius;
    private int passwordFieldLength;
    private boolean showPassword;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i) | i3);
        int i8 = ~((~i5) | i3);
        int i9 = i7 | i8;
        int i10 = i8 | (~((~i3) | i)) | i7;
        int i11 = i3 + i + i2 + ((-1814252664) * i6) + (2073254503 * i4);
        int i12 = i11 * i11;
        int i13 = ((-223937157) * i3) + 1943797760 + (1745420935 * i) + (i9 * 1162804602) + (1162804602 * i7) + ((-1162804602) * i10) + ((-1386741760) * i2) + ((-1631584256) * i6) + ((-1368915968) * i4) + ((-1053032448) * i12);
        int i14 = (i3 * (-1919122223)) + 1408767311 + (i * (-1919121035)) + (i9 * (-594)) + (i7 * (-594)) + (i10 * 594) + (i2 * (-1919121629)) + (i6 * (-390511720)) + (i4 * 1804971285) + (i12 * 255066112);
        int i15 = i13 + (i14 * i14 * 379846656);
        if (i15 == 1) {
            return ColorUtils(objArr);
        }
        if (i15 != 2) {
            return i15 != 3 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
        }
        SomaXpPasswordFieldView somaXpPasswordFieldView = (SomaXpPasswordFieldView) objArr[0];
        int i16 = 2 % 2;
        int i17 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        ArtificialStackFrames = i17 % 128;
        int i18 = i17 % 2;
        float fFloatValue = ((Number) somaXpPasswordFieldView.ColorUtilsCompanion.getValue()).floatValue();
        int i19 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i19 % 128;
        int i20 = i19 % 2;
        return Float.valueOf(fFloatValue);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpPasswordFieldView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i3 & 2) != 0) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = ArtificialStackFrames + 55;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            int i7 = 2 % 2;
            i = android.R.attr.editTextStyle;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpPasswordFieldView(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.soma.textfield.SomaXpPasswordFieldView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 55;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Float fValueOf = Float.valueOf(SomaXpPasswordFieldView.FlutterError(context));
                int i6 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return fValueOf;
            }
        });
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.soma.textfield.SomaXpPasswordFieldView$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 105;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return Float.valueOf(((Float) SomaXpPasswordFieldView.IsEnabledMessageCompanion(-964122128, ResultCompat.Companion.IsEnabledMessage(), new Object[]{context}, 964122128, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage())).floatValue());
                }
                Float.valueOf(((Float) SomaXpPasswordFieldView.IsEnabledMessageCompanion(-964122128, ResultCompat.Companion.IsEnabledMessage(), new Object[]{context}, 964122128, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage())).floatValue());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.soma.textfield.SomaXpPasswordFieldView$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Float fValueOf;
                int i3 = 2 % 2;
                int i4 = ColorUtils + 59;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    fValueOf = Float.valueOf(SomaXpPasswordFieldView.IsEnabledMessageCompanion(context));
                    int i5 = 11 / 0;
                } else {
                    fValueOf = Float.valueOf(SomaXpPasswordFieldView.IsEnabledMessageCompanion(context));
                }
                int i6 = IsEnabledMessageCompanion + 97;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return fValueOf;
            }
        });
        this.IsEnabledMessage = new TextPaint();
        this.FlutterError = new Paint();
        this.WakelockPlusApiCompanion = new Paint();
        this.passwordFieldLength = 4;
        this.passwordFieldDotSelectedRadius = FlutterError();
        int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
        this.passwordFieldDotRadius = ((Float) IsEnabledMessageCompanion(1467770627, ResultCompat.Companion.IsEnabledMessage(), new Object[]{this}, -1467770625, ResultCompat.Companion.IsEnabledMessage(), iIsEnabledMessage, ResultCompat.Companion.IsEnabledMessage())).floatValue();
        this.passwordFieldDotMargin = IsEnabledMessage();
        this.WakelockPlusApi = new ArrayList();
        this.showPassword = true;
        ToggleMessageCompanion();
        setCursorVisible(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ParcelableVolumeInfo, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setPasswordFieldDotMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatApi21Impl, IsEnabledMessage()));
        setPasswordFieldDotColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ParcelableVolumeInfo1, 0));
        int iIsEnabledMessage2 = ResultCompat.Companion.IsEnabledMessage();
        setPasswordFieldDotRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompat1, ((Float) IsEnabledMessageCompanion(1467770627, ResultCompat.Companion.IsEnabledMessage(), new Object[]{this}, -1467770625, ResultCompat.Companion.IsEnabledMessage(), iIsEnabledMessage2, ResultCompat.Companion.IsEnabledMessage())).floatValue()));
        setPasswordFieldDotSelectedRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompat, FlutterError()));
        setPasswordFieldDotSelectedColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatActions, 0));
        setPasswordFieldLength(typedArrayObtainStyledAttributes.getInt(R.styleable.PlaybackStateCompatCustomAction, 4));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u0016R\u001c\u0010\u001d\u001a\u00020\u00078\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b\u001d\u0010 R\u001a\u0010\u001b\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u001c\u0010\"R\u001c\u0010'\u001a\u00020\u000b8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&"}, d2 = {"Lbr/com/xpinc/mobile/soma/textfield/SomaXpPasswordFieldView$ViewHolder;", "", "Landroid/graphics/PointF;", "p0", "p1", "", "p2", "", "p3", "Landroid/graphics/Paint;", "p4", "Landroid/text/TextPaint;", "p5", "<init>", "(Landroid/graphics/PointF;Landroid/graphics/PointF;Ljava/lang/String;FLandroid/graphics/Paint;Landroid/text/TextPaint;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Landroid/graphics/PointF;", "ColorUtils", "()Landroid/graphics/PointF;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage", "Ljava/lang/String;", CoreConstants.Wrapper.Type.FLUTTER, "()F", "Landroid/graphics/Paint;", "()Landroid/graphics/Paint;", "WakelockPlusApiCompanion", "Landroid/text/TextPaint;", "WakelockPlusApi", "()Landroid/text/TextPaint;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final /* data */ class ViewHolder {
        private static int ToggleMessage = 0;
        private static int WakelockPlusApi = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private float IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Paint IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final PointF ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final PointF ColorUtilsCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private TextPaint Messages_gKt;

        public ViewHolder(PointF pointF, PointF pointF2, String str, float f, Paint paint, TextPaint textPaint) {
            Intrinsics.checkNotNullParameter(pointF, "");
            Intrinsics.checkNotNullParameter(pointF2, "");
            Intrinsics.checkNotNullParameter(paint, "");
            Intrinsics.checkNotNullParameter(textPaint, "");
            this.ColorUtils = pointF;
            this.ColorUtilsCompanion = pointF2;
            this.FlutterError = str;
            this.IsEnabledMessage = f;
            this.IsEnabledMessageCompanion = paint;
            this.Messages_gKt = textPaint;
        }

        public final String toString() {
            int i = 2 % 2;
            PointF pointF = this.ColorUtils;
            PointF pointF2 = this.ColorUtilsCompanion;
            String str = this.FlutterError;
            float f = this.IsEnabledMessage;
            Paint paint = this.IsEnabledMessageCompanion;
            TextPaint textPaint = this.Messages_gKt;
            StringBuilder sb = new StringBuilder("ViewHolder(ColorUtils=");
            sb.append(pointF);
            sb.append(", ColorUtilsCompanion=");
            sb.append(pointF2);
            sb.append(", FlutterError=");
            sb.append(str);
            sb.append(", IsEnabledMessage=");
            sb.append(f);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(paint);
            sb.append(", Messages_gKt=");
            sb.append(textPaint);
            sb.append(")");
            String string = sb.toString();
            int i2 = WakelockPlusApi + 53;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = WakelockPlusApi + 53;
            ToggleMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                this.ColorUtils.hashCode();
                this.ColorUtilsCompanion.hashCode();
                obj.hashCode();
                throw null;
            }
            int iHashCode2 = this.ColorUtils.hashCode();
            int iHashCode3 = this.ColorUtilsCompanion.hashCode();
            String str = this.FlutterError;
            if (str == null) {
                int i3 = ToggleMessage + 7;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            int iFloatToIntBits = (((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + Float.floatToIntBits(this.IsEnabledMessage)) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.Messages_gKt.hashCode();
            int i5 = ToggleMessage + 65;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 != 0) {
                return iFloatToIntBits;
            }
            obj.hashCode();
            throw null;
        }

        public final TextPaint WakelockPlusApi() {
            TextPaint textPaint;
            int i = 2 % 2;
            int i2 = WakelockPlusApi;
            int i3 = i2 + 89;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                textPaint = this.Messages_gKt;
                int i4 = 43 / 0;
            } else {
                textPaint = this.Messages_gKt;
            }
            int i5 = i2 + 3;
            ToggleMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 93 / 0;
            }
            return textPaint;
        }

        public final Paint ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessage;
            int i3 = i2 + 5;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            Paint paint = this.IsEnabledMessageCompanion;
            int i4 = i2 + 67;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            return paint;
        }

        public final PointF FlutterError() {
            PointF pointF;
            int i = 2 % 2;
            int i2 = ToggleMessage;
            int i3 = i2 + 117;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                pointF = this.ColorUtilsCompanion;
                int i4 = 78 / 0;
            } else {
                pointF = this.ColorUtilsCompanion;
            }
            int i5 = i2 + 109;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 42 / 0;
            }
            return pointF;
        }

        public final float IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ToggleMessage;
            int i3 = i2 + 79;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            float f = this.IsEnabledMessage;
            int i4 = i2 + 99;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            return f;
        }

        public final PointF ColorUtils() {
            int i = 2 % 2;
            int i2 = WakelockPlusApi;
            int i3 = i2 + 37;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            PointF pointF = this.ColorUtils;
            int i4 = i2 + 117;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return pointF;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApi;
            int i3 = i2 + 57;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.FlutterError;
            int i4 = i2 + 19;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ViewHolder)) {
                int i2 = WakelockPlusApi + 109;
                ToggleMessage = i2 % 128;
                return i2 % 2 != 0;
            }
            ViewHolder viewHolder = (ViewHolder) p0;
            if (!Intrinsics.areEqual(this.ColorUtils, viewHolder.ColorUtils)) {
                int i3 = WakelockPlusApi + 91;
                ToggleMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    return false;
                }
                throw null;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, viewHolder.ColorUtilsCompanion)) {
                return Intrinsics.areEqual(this.FlutterError, viewHolder.FlutterError) && Float.compare(this.IsEnabledMessage, viewHolder.IsEnabledMessage) == 0 && Intrinsics.areEqual(this.IsEnabledMessageCompanion, viewHolder.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.Messages_gKt, viewHolder.Messages_gKt);
            }
            int i4 = WakelockPlusApi + 53;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/textfield/SomaXpPasswordFieldView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final float ColorUtilsCompanion(Context context) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        float fFlutterError = ExtentionsKt.FlutterError(context, R.dimen.IsEnabledMessageCompanion);
        int i4 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return fFlutterError;
    }

    private final float FlutterError() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        float fFloatValue = ((Number) this.IsEnabledMessageCompanion.getValue()).floatValue();
        int i4 = ArtificialStackFrames + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return fFloatValue;
    }

    private static final float WakelockPlusApiCompanion(Context context) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        float fFlutterError = ExtentionsKt.FlutterError(context, R.dimen.IsEnabledMessage);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 47;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return fFlutterError;
    }

    private final float IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        float fFloatValue = ((Number) this.ColorUtils.getValue()).floatValue();
        int i4 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return fFloatValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Context context = (Context) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(context, "");
            ExtentionsKt.FlutterError(context, R.dimen.FlutterError);
            throw null;
        }
        Intrinsics.checkNotNullParameter(context, "");
        float fFlutterError = ExtentionsKt.FlutterError(context, R.dimen.FlutterError);
        int i3 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            return Float.valueOf(fFlutterError);
        }
        int i4 = 66 / 0;
        return Float.valueOf(fFlutterError);
    }

    public final void setPasswordFieldLength(int i) {
        int i2 = 2 % 2;
        this.passwordFieldLength = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        ColorUtilsCompanion();
        invalidate();
        int i3 = ArtificialStackFrames + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setPasswordFieldDotColor(int i) {
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            this.passwordFieldDotColor = i;
            this.FlutterError.setColor(i);
        } else {
            this.passwordFieldDotColor = i;
            this.FlutterError.setColor(i);
            int i4 = 0 / 0;
        }
    }

    public final void setPasswordFieldDotSelectedColor(int i) {
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            this.passwordFieldDotSelectedColor = i;
            this.WakelockPlusApiCompanion.setColor(i);
        } else {
            this.passwordFieldDotSelectedColor = i;
            this.WakelockPlusApiCompanion.setColor(i);
            throw null;
        }
    }

    public final void setPasswordFieldDotMargin(float f) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            this.passwordFieldDotMargin = f;
            ColorUtilsCompanion();
        } else {
            this.passwordFieldDotMargin = f;
            ColorUtilsCompanion();
            int i3 = 62 / 0;
        }
    }

    private final int WakelockPlusApiCompanion() {
        int length;
        int i = 2 % 2;
        Editable text = getText();
        if (text != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            length = text.length();
        } else {
            length = 0;
        }
        int i4 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return length;
        }
        throw null;
    }

    public final void setShowPassword(boolean z) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            this.showPassword = z;
            invalidate();
            throw null;
        }
        this.showPassword = z;
        invalidate();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onMeasure(int p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        super.onMeasure(p0, p1);
        float fMax = Math.max(this.passwordFieldDotSelectedRadius * 2.0f, this.passwordFieldDotRadius * 2.0f);
        float passwordFieldDotMargin = getPasswordFieldDotMargin();
        int iMax = Math.max((int) this.IsEnabledMessage.getTextSize(), ((int) this.passwordFieldDotSelectedRadius) * 4);
        int totalPaddingLeft = getTotalPaddingLeft();
        int totalPaddingRight = getTotalPaddingRight();
        int compoundDrawablePadding = getCompoundDrawablePadding();
        int iMax2 = Math.max(getSuggestedMinimumWidth(), (int) ((fMax + passwordFieldDotMargin) * this.passwordFieldLength));
        int iMax3 = Math.max(getSuggestedMinimumHeight(), iMax);
        int paddingTop = getPaddingTop();
        setMeasuredDimension(((Integer) IsEnabledMessageCompanion(-1411298933, ResultCompat.Companion.IsEnabledMessage(), new Object[]{Integer.valueOf(totalPaddingLeft + totalPaddingRight + compoundDrawablePadding + iMax2), Integer.valueOf(p0)}, 1411298934, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage())).intValue(), ((Integer) IsEnabledMessageCompanion(-1411298933, ResultCompat.Companion.IsEnabledMessage(), new Object[]{Integer.valueOf(iMax3 + paddingTop + getPaddingBottom()), Integer.valueOf(p1)}, 1411298934, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage())).intValue());
        this.ToggleMessageCompanion = (getMeasuredWidth() - getTotalPaddingRight()) - getTotalPaddingLeft();
        this.Messages_gKt = getMeasuredHeight();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            super.onLayout(p0, p1, p2, p3, p4);
            ColorUtilsCompanion();
            int i3 = 48 / 0;
        } else {
            super.onLayout(p0, p1, p2, p3, p4);
            ColorUtilsCompanion();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int iIntValue = ((Number) objArr[0]).intValue();
        int iIntValue2 = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        int mode = View.MeasureSpec.getMode(iIntValue2);
        int size = View.MeasureSpec.getSize(iIntValue2);
        if (mode == 1073741824) {
            int i4 = ArtificialStackFrames + 5;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            iIntValue = size;
        } else if (mode == Integer.MIN_VALUE) {
            int i6 = ArtificialStackFrames + 125;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
            if (i6 % 2 != 0) {
                Math.min(iIntValue, size);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iIntValue = Math.min(iIntValue, size);
        }
        return Integer.valueOf(iIntValue);
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onDraw(Canvas p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.WakelockPlusApi.iterator();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        for (ViewHolder viewHolder : this.WakelockPlusApi) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            if (!ToggleMessage()) {
                String strIsEnabledMessageCompanion = viewHolder.IsEnabledMessageCompanion();
                if (strIsEnabledMessageCompanion != null && !StringsKt.isBlank(strIsEnabledMessageCompanion)) {
                    int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1;
                    int i6 = i5 + 43;
                    ArtificialStackFrames = i6 % 128;
                    int i7 = i6 % 2;
                    if (p0 != null) {
                        int i8 = i5 + 45;
                        ArtificialStackFrames = i8 % 128;
                        if (i8 % 2 == 0) {
                            p0.drawText(viewHolder.IsEnabledMessageCompanion(), viewHolder.FlutterError().x, viewHolder.FlutterError().y, viewHolder.WakelockPlusApi());
                            int i9 = 95 / 0;
                        } else {
                            p0.drawText(viewHolder.IsEnabledMessageCompanion(), viewHolder.FlutterError().x, viewHolder.FlutterError().y, viewHolder.WakelockPlusApi());
                        }
                    }
                } else if (p0 != null) {
                    p0.drawCircle(viewHolder.ColorUtils().x, viewHolder.ColorUtils().y, viewHolder.IsEnabledMessage(), viewHolder.ColorUtilsCompanion());
                }
            } else if (p0 != null) {
                int i10 = ArtificialStackFrames + 49;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i10 % 128;
                int i11 = i10 % 2;
                p0.drawCircle(viewHolder.ColorUtils().x, viewHolder.ColorUtils().y, viewHolder.IsEnabledMessage(), viewHolder.ColorUtilsCompanion());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean ToggleMessage() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r5.WakelockPlusApiCodec
            r2 = 0
            if (r1 == 0) goto L26
            int r1 = br.com.xpinc.mobile.soma.textfield.SomaXpPasswordFieldView.ArtificialStackFrames
            int r1 = r1 + 11
            int r3 = r1 % 128
            br.com.xpinc.mobile.soma.textfield.SomaXpPasswordFieldView.WakelockPlusApiCompanionExternalSyntheticLambda1 = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L1c
            android.text.method.TransformationMethod r1 = r5.getTransformationMethod()
            boolean r1 = r1 instanceof android.text.method.PasswordTransformationMethod
            if (r1 != 0) goto L2e
            goto L26
        L1c:
            android.text.method.TransformationMethod r0 = r5.getTransformationMethod()
            boolean r0 = r0 instanceof android.text.method.PasswordTransformationMethod
            r2.hashCode()
            throw r2
        L26:
            boolean r1 = r5.WakelockPlusApiCodec
            if (r1 != 0) goto L30
            boolean r1 = r5.showPassword
            if (r1 == 0) goto L30
        L2e:
            r1 = 1
            goto L31
        L30:
            r1 = 0
        L31:
            int r3 = br.com.xpinc.mobile.soma.textfield.SomaXpPasswordFieldView.ArtificialStackFrames
            int r3 = r3 + 21
            int r4 = r3 % 128
            br.com.xpinc.mobile.soma.textfield.SomaXpPasswordFieldView.WakelockPlusApiCompanionExternalSyntheticLambda1 = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L3d
            return r1
        L3d:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.textfield.SomaXpPasswordFieldView.ToggleMessage():boolean");
    }

    private final void ColorUtilsCompanion() {
        boolean z;
        float paddingLeft;
        int i = 2 % 2;
        float fMax = Math.max(this.passwordFieldDotSelectedRadius * 2.0f, this.passwordFieldDotRadius * 2.0f);
        float f = this.Messages_gKt / 2;
        float fAscent = (this.IsEnabledMessage.ascent() - this.IsEnabledMessage.descent()) / 3.0f;
        float f2 = this.ToggleMessageCompanion / this.passwordFieldLength;
        float passwordFieldDotMargin = fMax + getPasswordFieldDotMargin();
        float fMin = Math.min(f2, passwordFieldDotMargin);
        float f3 = (this.ToggleMessageCompanion / 2) - ((this.passwordFieldLength * fMin) / 2.0f);
        if (f2 <= passwordFieldDotMargin) {
            int i2 = ArtificialStackFrames + 35;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            f3 = 0.0f;
        }
        this.WakelockPlusApi.clear();
        Iterator<Integer> it = RangesKt.until(1, this.passwordFieldLength + 1).iterator();
        while (it.hasNext()) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 == 0) {
                ((IntIterator) it).nextInt();
                WakelockPlusApiCompanion();
                throw null;
            }
            int iNextInt = ((IntIterator) it).nextInt();
            if (WakelockPlusApiCompanion() >= iNextInt) {
                z = true;
            } else {
                int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
                ArtificialStackFrames = i5 % 128;
                int i6 = i5 % 2;
                z = false;
            }
            float fWidth = ((iNextInt * fMin) + f3) - (fMin / 2.0f);
            if (iNextInt == 1) {
                paddingLeft = getPaddingLeft() + fWidth;
            } else {
                int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 43;
                ArtificialStackFrames = i7 % 128;
                int i8 = i7 % 2;
                paddingLeft = fWidth;
            }
            int i9 = iNextInt - 1;
            String strValueOf = String.valueOf(getText()).length() > i9 ? String.valueOf(String.valueOf(getText()).charAt(i9)) : null;
            if (strValueOf != null) {
                getPaint().getTextBounds(strValueOf, 0, 1, new Rect());
                fWidth -= r9.width() / 2;
            }
            this.WakelockPlusApi.add(new ViewHolder(new PointF(paddingLeft, f), new PointF(fWidth, f - fAscent), strValueOf, FlutterError(z), ColorUtils(z), this.IsEnabledMessage));
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(float size) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        super.setTextSize(size);
        ToggleMessageCompanion();
        int i4 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.widget.TextView
    public final void setTextSize(int unit, float size) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            super.setTextSize(unit, size);
            ToggleMessageCompanion();
        } else {
            super.setTextSize(unit, size);
            ToggleMessageCompanion();
            throw null;
        }
    }

    @Override // android.widget.TextView
    public final void setTextColor(int color) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            super.setTextColor(color);
            ToggleMessageCompanion();
        } else {
            super.setTextColor(color);
            ToggleMessageCompanion();
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.set(getPaint());
        this.IsEnabledMessage.setTextSize(getPaint().getTextSize());
        this.IsEnabledMessage.setColor(getCurrentTextColor());
        int i4 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final TextInputLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Object parent = getParent();
        while (true) {
            Object obj = null;
            if (!(parent instanceof View)) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
                ArtificialStackFrames = i4 % 128;
                if (i4 % 2 != 0) {
                    return null;
                }
                obj.hashCode();
                throw null;
            }
            if (!(!(parent instanceof TextInputLayout))) {
                TextInputLayout textInputLayout = (TextInputLayout) parent;
                int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
                ArtificialStackFrames = i5 % 128;
                if (i5 % 2 != 0) {
                    return textInputLayout;
                }
                obj.hashCode();
                throw null;
            }
            parent = ((View) parent).getParent();
            int i6 = ArtificialStackFrames + 61;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.google.android.material.textfield.TextInputEditText, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onAttachedToWindow() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.textfield.SomaXpPasswordFieldView.ArtificialStackFrames
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.textfield.SomaXpPasswordFieldView.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1c
            super.onAttachedToWindow()
            com.google.android.material.textfield.TextInputLayout r1 = r4.ColorUtils()
            r3 = 52
            int r3 = r3 / r2
            if (r1 == 0) goto L2e
            goto L25
        L1c:
            super.onAttachedToWindow()
            com.google.android.material.textfield.TextInputLayout r1 = r4.ColorUtils()
            if (r1 == 0) goto L2e
        L25:
            int r1 = br.com.xpinc.mobile.soma.textfield.SomaXpPasswordFieldView.WakelockPlusApiCompanionExternalSyntheticLambda1
            r2 = 1
            int r1 = r1 + r2
            int r3 = r1 % 128
            br.com.xpinc.mobile.soma.textfield.SomaXpPasswordFieldView.ArtificialStackFrames = r3
            int r1 = r1 % r0
        L2e:
            r4.WakelockPlusApiCodec = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.textfield.SomaXpPasswordFieldView.onAttachedToWindow():void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Context context = (Context) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        float fWakelockPlusApiCompanion = WakelockPlusApiCompanion(context);
        if (i3 == 0) {
            int i4 = 5 / 0;
        }
        return Float.valueOf(fWakelockPlusApiCompanion);
    }

    public final void setPasswordFieldDotSelectedRadius(float f) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        this.passwordFieldDotSelectedRadius = f;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPasswordFieldDotRadius(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        this.passwordFieldDotRadius = f;
        if (i4 == 0) {
            int i5 = 33 / 0;
        }
        int i6 = i3 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
    }

    public final boolean getShowPassword() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 49;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showPassword;
        int i5 = i2 + 43;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int getPasswordFieldLength() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 15;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        int i5 = this.passwordFieldLength;
        int i6 = i3 + 117;
        ArtificialStackFrames = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final float getPasswordFieldDotSelectedRadius() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return this.passwordFieldDotSelectedRadius;
        }
        throw null;
    }

    public final int getPasswordFieldDotSelectedColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 125;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.passwordFieldDotSelectedColor;
        int i6 = i2 + 81;
        ArtificialStackFrames = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final float getPasswordFieldDotRadius() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        float f = this.passwordFieldDotRadius;
        int i4 = i3 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return f;
        }
        obj.hashCode();
        throw null;
    }

    public final float getPasswordFieldDotMargin() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 89;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        if (this.passwordFieldLength > 1) {
            return this.passwordFieldDotMargin;
        }
        int i5 = i3 + 117;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return 0.0f;
    }

    public final int getPasswordFieldDotColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 85;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.passwordFieldDotColor;
        int i6 = i2 + 81;
        ArtificialStackFrames = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    private static int IsEnabledMessageCompanion(int p0, int p1) {
        return ((Integer) IsEnabledMessageCompanion(-1411298933, ResultCompat.Companion.IsEnabledMessage(), new Object[]{Integer.valueOf(p0), Integer.valueOf(p1)}, 1411298934, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage())).intValue();
    }

    private final float IsEnabledMessageCompanion() {
        return ((Float) IsEnabledMessageCompanion(1467770627, ResultCompat.Companion.IsEnabledMessage(), new Object[]{this}, -1467770625, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage())).floatValue();
    }

    private final float FlutterError(boolean p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 43;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        float f = p0 ? this.passwordFieldDotSelectedRadius : this.passwordFieldDotRadius;
        int i5 = i3 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 95 / 0;
        }
        return f;
    }

    private final Paint ColorUtils(boolean p0) {
        Paint paint;
        int i = 2 % 2;
        if (p0) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            paint = this.WakelockPlusApiCompanion;
        } else {
            paint = this.FlutterError;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
        return paint;
    }

    private static final float ColorUtils(Context context) {
        return ((Float) IsEnabledMessageCompanion(-1362563236, ResultCompat.Companion.IsEnabledMessage(), new Object[]{context}, 1362563239, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage())).floatValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpPasswordFieldView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpPasswordFieldView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpPasswordFieldView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = WakelockPlusApiCodec + 119;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ float FlutterError(Context context) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(context);
        }
        ColorUtilsCompanion(context);
        throw null;
    }

    public static /* synthetic */ float IsEnabledMessageCompanion(Context context) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
        float fFloatValue = ((Float) IsEnabledMessageCompanion(-1362563236, ResultCompat.Companion.IsEnabledMessage(), new Object[]{context}, 1362563239, ResultCompat.Companion.IsEnabledMessage(), iIsEnabledMessage, ResultCompat.Companion.IsEnabledMessage())).floatValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return fFloatValue;
    }
}
