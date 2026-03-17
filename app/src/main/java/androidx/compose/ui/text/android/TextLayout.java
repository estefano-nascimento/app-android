package androidx.compose.ui.text.android;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.compose.ui.text.android.style.BaselineShiftSpan;
import androidx.compose.ui.text.android.style.IndentationFixSpanKt;
import androidx.compose.ui.text.android.style.LineHeightStyleSpan;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001BÅ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b!\u0010 J\u0015\u0010\"\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u001f\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0017\u0010!\u001a\u00020\u000f8\u0007¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\"\u0010(R\u001a\u0010\"\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010'\u001a\u0004\b)\u0010(R\u0011\u0010*\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b*\u0010+R\u001a\u0010)\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b\u001f\u0010(R\u0014\u0010$\u001a\u00020\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010'R\u0014\u0010&\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u0010%R\u0016\u00101\u001a\u0004\u0018\u00010.8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00105\u001a\u0002028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b*\u00103\u001a\u0004\b1\u00104R\u001b\u0010:\u001a\u0002068CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b!\u00109R\u0014\u0010-\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b)\u0010=R\u001a\u00107\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b5\u0010+R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010;\u001a\u00020B8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b:\u0010CR\u0014\u0010D\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b1\u0010=R\u0014\u0010E\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b5\u0010%"}, d2 = {"Landroidx/compose/ui/text/android/TextLayout;", "", "", "p0", "", "p1", "Landroid/text/TextPaint;", "p2", "", "p3", "Landroid/text/TextUtils$TruncateAt;", "p4", "p5", "p6", "p7", "", "p8", "p9", "p10", "p11", "p12", "p13", "p14", "p15", "", "p16", "p17", "Landroidx/compose/ui/text/android/LayoutIntrinsics;", "p18", "<init>", "(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IFFZZIIIIII[I[ILandroidx/compose/ui/text/android/LayoutIntrinsics;)V", "IsEnabledMessageCompanion", "(I)F", "ColorUtils", "IsEnabledMessage", "(I)I", "WakelockPlusApi", "I", "ToggleMessage", "Z", "()Z", "ColorUtilsCompanion", "FlutterError", "()I", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "Landroid/graphics/Paint$FontMetricsInt;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroid/graphics/Paint$FontMetricsInt;", "Messages_gKt", "Landroid/text/Layout;", "Landroid/text/Layout;", "()Landroid/text/Layout;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/text/android/LayoutHelper;", "ArtificialStackFrames", "Lkotlin/Lazy;", "()Landroidx/compose/ui/text/android/LayoutHelper;", "ToggleMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/text/android/LayoutIntrinsics;", CoreConstants.Wrapper.Type.FLUTTER, "", "Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "_BOUNDARY", "[Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "ICustomTabsCallbackDefault", "CoroutineDebuggingKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextLayout {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final float WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Layout WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final int ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public final float ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public final Rect WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public final int CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final LayoutIntrinsics WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Paint.FontMetricsInt Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final LineHeightStyleSpan[] WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [int] */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    private TextLayout(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, float f2, float f3, boolean z, boolean z2, int i3, int i4, int i5, int i6, int i7, int i8, int[] iArr, int[] iArr2, LayoutIntrinsics layoutIntrinsics) {
        boolean z3;
        boolean z4;
        TextDirectionHeuristic textDirectionHeuristic;
        StaticLayout staticLayoutColorUtilsCompanion;
        ?? ColorUtils;
        this.ColorUtilsCompanion = z;
        this.IsEnabledMessage = z2;
        this.WakelockPlusApiCodec = layoutIntrinsics;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Rect();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicColorUtilsCompanion = TextLayoutKt.ColorUtilsCompanion(i2);
        TextAlignmentAdapter textAlignmentAdapter = TextAlignmentAdapter.INSTANCE;
        Layout.Alignment alignmentColorUtils = TextAlignmentAdapter.ColorUtils(i);
        boolean z5 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, BaselineShiftSpan.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsIsEnabledMessage = layoutIntrinsics.IsEnabledMessage();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            if (metricsIsEnabledMessage != null && layoutIntrinsics.ColorUtilsCompanion() <= f && !z5) {
                this.WakelockPlusApi = true;
                BoringLayoutFactory boringLayoutFactory = BoringLayoutFactory.INSTANCE;
                staticLayoutColorUtilsCompanion = BoringLayoutFactory.IsEnabledMessage(charSequence, textPaint, iCeil, metricsIsEnabledMessage, alignmentColorUtils, z, z2, truncateAt, iCeil);
                z4 = true;
                textDirectionHeuristic = textDirectionHeuristicColorUtilsCompanion;
                z3 = false;
            } else {
                this.WakelockPlusApi = false;
                StaticLayoutFactory staticLayoutFactory = StaticLayoutFactory.ColorUtilsCompanion;
                z3 = false;
                z4 = true;
                textDirectionHeuristic = textDirectionHeuristicColorUtilsCompanion;
                staticLayoutColorUtilsCompanion = StaticLayoutFactory.ColorUtilsCompanion(charSequence, textPaint, iCeil, 0, charSequence.length(), textDirectionHeuristicColorUtilsCompanion, alignmentColorUtils, i3, truncateAt, (int) Math.ceil(d), f2, f3, i8, z, z2, i4, i5, i6, i7, iArr, iArr2);
            }
            this.WakelockPlusApiCompanion = staticLayoutColorUtilsCompanion;
            Trace.endSection();
            int iMin = Math.min(staticLayoutColorUtilsCompanion.getLineCount(), i3);
            this.ArtificialStackFrames = iMin;
            int i9 = iMin - 1;
            this.ColorUtils = (iMin >= i3 && (staticLayoutColorUtilsCompanion.getEllipsisCount(i9) > 0 || staticLayoutColorUtilsCompanion.getLineEnd(i9) != charSequence.length())) ? z4 : z3;
            long jIsEnabledMessage = TextLayoutKt.IsEnabledMessage(this);
            LineHeightStyleSpan[] lineHeightStyleSpanArrFlutterError = TextLayoutKt.FlutterError(this);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = lineHeightStyleSpanArrFlutterError;
            long jIsEnabledMessage2 = TextLayoutKt.IsEnabledMessage(lineHeightStyleSpanArrFlutterError);
            int iMax = Math.max(VerticalPaddings.FlutterError(jIsEnabledMessage), VerticalPaddings.FlutterError(jIsEnabledMessage2));
            this.CoroutineDebuggingKt = iMax;
            this.IsEnabledMessageCompanion = Math.max(VerticalPaddings.IsEnabledMessageCompanion(jIsEnabledMessage), VerticalPaddings.IsEnabledMessageCompanion(jIsEnabledMessage2));
            Paint.FontMetricsInt fontMetricsIntFlutterError = TextLayoutKt.FlutterError(this, textPaint, textDirectionHeuristic, lineHeightStyleSpanArrFlutterError);
            if (fontMetricsIntFlutterError != null) {
                ColorUtils = fontMetricsIntFlutterError.bottom - ((int) (ColorUtils(i9) - (staticLayoutColorUtilsCompanion.getLineTop(i9) + ((float) (i9 == 0 ? z3 : iMax)))));
            } else {
                ColorUtils = z3;
            }
            this.ToggleMessage = ColorUtils;
            this.Messages_gKt = fontMetricsIntFlutterError;
            this.WakelockPlusApiCompanioncodec2 = IndentationFixSpanKt.IsEnabledMessageCompanion(staticLayoutColorUtilsCompanion, i9, staticLayoutColorUtilsCompanion.getPaint());
            this.ICustomTabsCallbackDefault = IndentationFixSpanKt.ColorUtilsCompanion(staticLayoutColorUtilsCompanion, i9, staticLayoutColorUtilsCompanion.getPaint());
            this.ToggleMessageCompanion = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<LayoutHelper>() { // from class: androidx.compose.ui.text.android.TextLayout$layoutHelper$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public final LayoutHelper invoke() {
                    return new LayoutHelper(this.IsEnabledMessage.getWakelockPlusApiCompanion());
                }

                {
                    super(0);
                }
            });
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextLayout(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, float f2, float f3, boolean z, boolean z2, int i3, int i4, int i5, int i6, int i7, int i8, int[] iArr, int[] iArr2, LayoutIntrinsics layoutIntrinsics, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        int i10 = (i9 & 8) != 0 ? 0 : i;
        TextUtils.TruncateAt truncateAt2 = (i9 & 16) != 0 ? null : truncateAt;
        int i11 = (i9 & 32) != 0 ? 2 : i2;
        this(charSequence, f, textPaint, i10, truncateAt2, i11, (i9 & 64) != 0 ? 1.0f : f2, (i9 & 128) != 0 ? 0.0f : f3, (i9 & 256) != 0 ? false : z, (i9 & 512) != 0 ? true : z2, (i9 & 1024) != 0 ? Integer.MAX_VALUE : i3, (i9 & 2048) != 0 ? 0 : i4, (i9 & 4096) != 0 ? 0 : i5, (i9 & 8192) != 0 ? 0 : i6, (i9 & 16384) != 0 ? 0 : i7, (32768 & i9) != 0 ? 0 : i8, (65536 & i9) != 0 ? null : iArr, (131072 & i9) != 0 ? null : iArr2, (i9 & 262144) != 0 ? new LayoutIntrinsics(charSequence, textPaint, i11) : layoutIntrinsics);
    }

    public final LayoutHelper ColorUtils() {
        return (LayoutHelper) this.ToggleMessageCompanion.getValue();
    }

    public final int FlutterError() {
        int height;
        if (this.ColorUtils) {
            height = this.WakelockPlusApiCompanion.getLineBottom(this.ArtificialStackFrames - 1);
        } else {
            height = this.WakelockPlusApiCompanion.getHeight();
        }
        return height + this.CoroutineDebuggingKt + this.IsEnabledMessageCompanion + this.ToggleMessage;
    }

    public final float ColorUtils(int p0) {
        if (p0 != this.ArtificialStackFrames - 1 || this.Messages_gKt == null) {
            return this.CoroutineDebuggingKt + this.WakelockPlusApiCompanion.getLineBottom(p0) + (p0 == this.ArtificialStackFrames + (-1) ? this.IsEnabledMessageCompanion : 0);
        }
        return this.WakelockPlusApiCompanion.getLineBottom(p0 - 1) + this.Messages_gKt.bottom;
    }

    public final float IsEnabledMessageCompanion(int p0) {
        float lineBaseline;
        float f = this.CoroutineDebuggingKt;
        if (p0 == this.ArtificialStackFrames - 1 && this.Messages_gKt != null) {
            lineBaseline = (this.WakelockPlusApiCompanion.getLineTop(p0) + (p0 == 0 ? 0 : this.CoroutineDebuggingKt)) - this.Messages_gKt.ascent;
        } else {
            lineBaseline = this.WakelockPlusApiCompanion.getLineBaseline(p0);
        }
        return f + lineBaseline;
    }

    public final int IsEnabledMessage(int p0) {
        if (this.WakelockPlusApiCompanion.getEllipsisStart(p0) == 0) {
            return this.WakelockPlusApiCompanion.getLineEnd(p0);
        }
        return this.WakelockPlusApiCompanion.getText().length();
    }

    public static /* synthetic */ float IsEnabledMessageCompanion(TextLayout textLayout, int i) {
        return textLayout.ColorUtils().IsEnabledMessageCompanion(i, true, false) + (textLayout.WakelockPlusApiCompanion.getLineForOffset(i) == textLayout.ArtificialStackFrames - 1 ? textLayout.WakelockPlusApiCompanioncodec2 + textLayout.ICustomTabsCallbackDefault : 0.0f);
    }

    public static /* synthetic */ float IsEnabledMessage(TextLayout textLayout, int i) {
        return textLayout.ColorUtils().IsEnabledMessageCompanion(i, false, false) + (textLayout.WakelockPlusApiCompanion.getLineForOffset(i) == textLayout.ArtificialStackFrames + (-1) ? textLayout.WakelockPlusApiCompanioncodec2 + textLayout.ICustomTabsCallbackDefault : 0.0f);
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final int getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final Layout getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final boolean getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final boolean getColorUtils() {
        return this.ColorUtils;
    }
}
