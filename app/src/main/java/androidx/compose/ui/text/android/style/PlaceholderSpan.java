package androidx.compose.ui.text.android.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJY\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00158\u0007@BX\u0086.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048G@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010\u001d\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010#R\u0014\u0010%\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0017\u0010\u001b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b\u001d\u0010&R\u0014\u0010'\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001cR\u001e\u0010 \u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048G@BX\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u0014\u0010$\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001e"}, d2 = {"Landroidx/compose/ui/text/android/style/PlaceholderSpan;", "Landroid/text/style/ReplacementSpan;", "", "p0", "", "p1", "p2", "p3", "p4", "p5", "<init>", "(FIFIFI)V", "Landroid/graphics/Canvas;", "", "p6", "p7", "Landroid/graphics/Paint;", "p8", "", "draw", "(Landroid/graphics/Canvas;Ljava/lang/CharSequence;IIFIIILandroid/graphics/Paint;)V", "Landroid/graphics/Paint$FontMetricsInt;", "getSize", "(Landroid/graphics/Paint;Ljava/lang/CharSequence;IILandroid/graphics/Paint$FontMetricsInt;)I", "IsEnabledMessage", "Landroid/graphics/Paint$FontMetricsInt;", "FlutterError", "ToggleMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "ColorUtils", "", "Z", "Messages_gKt", "ToggleMessage", "()I", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PlaceholderSpan extends ReplacementSpan {
    public static final int IsEnabledMessageCompanion = 8;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public Paint.FontMetricsInt FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final float ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessage;
    private final float WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final int Messages_gKt;

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas p0, CharSequence p1, int p2, int p3, float p4, int p5, int p6, int p7, Paint p8) {
    }

    public PlaceholderSpan(float f, int i, float f2, int i2, float f3, int i3) {
        this.WakelockPlusApi = f;
        this.Messages_gKt = i;
        this.IsEnabledMessage = f2;
        this.ColorUtils = i2;
        this.ToggleMessage = f3;
        this.ToggleMessageCompanion = i3;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint p0, CharSequence p1, int p2, int p3, Paint.FontMetricsInt p4) {
        float f;
        int iIsEnabledMessage;
        this.ColorUtilsCompanion = true;
        float textSize = p0.getTextSize();
        Paint.FontMetricsInt fontMetricsInt = p0.getFontMetricsInt();
        this.FlutterError = fontMetricsInt;
        Paint.FontMetricsInt fontMetricsInt2 = null;
        if (fontMetricsInt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fontMetricsInt = null;
        }
        int i = fontMetricsInt.descent;
        Paint.FontMetricsInt fontMetricsInt3 = this.FlutterError;
        if (fontMetricsInt3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fontMetricsInt3 = null;
        }
        if (i <= fontMetricsInt3.ascent) {
            throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.".toString());
        }
        int i2 = this.Messages_gKt;
        if (i2 == 0) {
            f = this.WakelockPlusApi * this.ToggleMessage;
        } else {
            if (i2 != 1) {
                throw new IllegalArgumentException("Unsupported unit.");
            }
            f = this.WakelockPlusApi * textSize;
        }
        this.WakelockPlusApiCompanion = PlaceholderSpanKt.IsEnabledMessage(f);
        int i3 = this.ColorUtils;
        if (i3 == 0) {
            iIsEnabledMessage = PlaceholderSpanKt.IsEnabledMessage(this.IsEnabledMessage * this.ToggleMessage);
        } else {
            if (i3 != 1) {
                throw new IllegalArgumentException("Unsupported unit.");
            }
            iIsEnabledMessage = PlaceholderSpanKt.IsEnabledMessage(this.IsEnabledMessage * textSize);
        }
        this.IsEnabledMessageCompanion = iIsEnabledMessage;
        if (p4 != null) {
            Paint.FontMetricsInt fontMetricsInt4 = this.FlutterError;
            if (fontMetricsInt4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fontMetricsInt4 = null;
            }
            p4.ascent = fontMetricsInt4.ascent;
            Paint.FontMetricsInt fontMetricsInt5 = this.FlutterError;
            if (fontMetricsInt5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fontMetricsInt5 = null;
            }
            p4.descent = fontMetricsInt5.descent;
            Paint.FontMetricsInt fontMetricsInt6 = this.FlutterError;
            if (fontMetricsInt6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fontMetricsInt6 = null;
            }
            p4.leading = fontMetricsInt6.leading;
            switch (this.ToggleMessageCompanion) {
                case 0:
                    int i4 = p4.ascent;
                    boolean z = this.ColorUtilsCompanion;
                    if (!z) {
                        throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
                    }
                    int i5 = this.IsEnabledMessageCompanion;
                    if (i4 > (-i5)) {
                        if (!z) {
                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
                        }
                        p4.ascent = -i5;
                    }
                    break;
                    break;
                case 1:
                case 4:
                    int i6 = p4.ascent;
                    if (!this.ColorUtilsCompanion) {
                        throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
                    }
                    if (i6 + this.IsEnabledMessageCompanion > p4.descent) {
                        int i7 = p4.ascent;
                        if (!this.ColorUtilsCompanion) {
                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
                        }
                        p4.descent = i7 + this.IsEnabledMessageCompanion;
                    }
                    break;
                    break;
                case 2:
                case 5:
                    int i8 = p4.ascent;
                    int i9 = p4.descent;
                    if (!this.ColorUtilsCompanion) {
                        throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
                    }
                    if (i8 > i9 - this.IsEnabledMessageCompanion) {
                        int i10 = p4.descent;
                        if (!this.ColorUtilsCompanion) {
                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
                        }
                        p4.ascent = i10 - this.IsEnabledMessageCompanion;
                    }
                    break;
                    break;
                case 3:
                case 6:
                    int i11 = p4.descent - p4.ascent;
                    if (!this.ColorUtilsCompanion) {
                        throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
                    }
                    if (i11 < this.IsEnabledMessageCompanion) {
                        int i12 = p4.ascent;
                        if (!this.ColorUtilsCompanion) {
                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
                        }
                        p4.ascent = i12 - ((this.IsEnabledMessageCompanion - (p4.descent - p4.ascent)) / 2);
                        int i13 = p4.ascent;
                        if (!this.ColorUtilsCompanion) {
                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
                        }
                        p4.descent = i13 + this.IsEnabledMessageCompanion;
                    }
                    break;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown verticalAlign.");
            }
            Paint.FontMetricsInt fontMetricsInt7 = this.FlutterError;
            if (fontMetricsInt7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fontMetricsInt7 = null;
            }
            p4.top = Math.min(fontMetricsInt7.top, p4.ascent);
            Paint.FontMetricsInt fontMetricsInt8 = this.FlutterError;
            if (fontMetricsInt8 != null) {
                fontMetricsInt2 = fontMetricsInt8;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            p4.bottom = Math.max(fontMetricsInt2.bottom, p4.descent);
        }
        if (this.ColorUtilsCompanion) {
            return this.WakelockPlusApiCompanion;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }
}
