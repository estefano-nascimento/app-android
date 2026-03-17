package androidx.compose.ui.text.android.style;

import android.graphics.Paint;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0016\u0010\u001a\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u001e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0013R\u001e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u0014\u0010!\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010#\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u0018\u0010\""}, d2 = {"Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "Landroid/text/style/LineHeightSpan;", "", "p0", "", "p1", "p2", "", "p3", "p4", "p5", "<init>", "(FIIZZF)V", "", "Landroid/graphics/Paint$FontMetricsInt;", "", "chooseHeight", "(Ljava/lang/CharSequence;IIIILandroid/graphics/Paint$FontMetricsInt;)V", "ToggleMessage", "I", "ColorUtilsCompanion", "ToggleMessageCompanion", "ColorUtils", "Messages_gKt", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "IsEnabledMessage", "FlutterError", "WakelockPlusApi", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "Z", "ArtificialStackFrames", "()Z", "WakelockPlusApiCodec"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LineHeightStyleSpan implements android.text.style.LineHeightSpan {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final boolean WakelockPlusApiCodec;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final float ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final boolean ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final int ToggleMessageCompanion = 0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int ColorUtilsCompanion = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int ColorUtils = Integer.MIN_VALUE;
    private int WakelockPlusApi = Integer.MIN_VALUE;

    public LineHeightStyleSpan(float f, int i, int i2, boolean z, boolean z2, float f2) {
        this.ToggleMessage = f;
        this.IsEnabledMessageCompanion = i2;
        this.ArtificialStackFrames = z;
        this.WakelockPlusApiCodec = z2;
        this.WakelockPlusApiCompanion = f2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1".toString());
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence p0, int p1, int p2, int p3, int p4, Paint.FontMetricsInt p5) {
        double dCeil;
        if (LineHeightStyleSpanKt.ColorUtilsCompanion(p5) <= 0) {
            return;
        }
        boolean z = p1 == this.ToggleMessageCompanion;
        boolean z2 = p2 == this.IsEnabledMessageCompanion;
        if (z && z2 && this.ArtificialStackFrames && this.WakelockPlusApiCodec) {
            return;
        }
        if (this.IsEnabledMessage == Integer.MIN_VALUE) {
            int iCeil = (int) Math.ceil(this.ToggleMessage);
            int iColorUtilsCompanion = iCeil - LineHeightStyleSpanKt.ColorUtilsCompanion(p5);
            float fAbs = this.WakelockPlusApiCompanion;
            if (fAbs == -1.0f) {
                fAbs = Math.abs(p5.ascent) / LineHeightStyleSpanKt.ColorUtilsCompanion(p5);
            }
            if (iColorUtilsCompanion <= 0) {
                dCeil = Math.ceil(iColorUtilsCompanion * fAbs);
            } else {
                dCeil = Math.ceil(iColorUtilsCompanion * (1.0f - fAbs));
            }
            int i = p5.descent + ((int) dCeil);
            this.ColorUtils = i;
            int i2 = i - iCeil;
            this.ColorUtilsCompanion = i2;
            if (this.ArtificialStackFrames) {
                i2 = p5.ascent;
            }
            this.IsEnabledMessage = i2;
            this.WakelockPlusApi = this.WakelockPlusApiCodec ? p5.descent : this.ColorUtils;
            this.FlutterError = p5.ascent - this.IsEnabledMessage;
            this.Messages_gKt = this.WakelockPlusApi - p5.descent;
        }
        p5.ascent = z ? this.IsEnabledMessage : this.ColorUtilsCompanion;
        p5.descent = z2 ? this.WakelockPlusApi : this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }
}
