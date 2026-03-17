package androidx.compose.ui.text;

import android.graphics.RectF;
import android.text.TextUtils;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.android.HorizontalPositionCache;
import androidx.compose.ui.text.android.LayoutHelper;
import androidx.compose.ui.text.android.TextAndroidCanvas;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.android.TextLayoutKt;
import androidx.compose.ui.text.android.selection.WordBoundary;
import androidx.compose.ui.text.android.selection.WordIterator;
import androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJQ\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u0012\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u001eJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\u0017\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\"J\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010#J\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010$J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u001a\u0010%J\u0017\u0010&\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\"J\u0017\u0010'\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\"J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010$J\u0017\u0010)\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010\"J\u001a\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020*H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010+J\u0017\u0010,\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010\u001bJ\u001f\u0010\u0012\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010.J\u001a\u0010/\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b/\u00100J\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u000201H\u0002¢\u0006\u0004\b\u001d\u00102JP\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u0002012\u0006\u0010\u0005\u001a\u0002032\u0006\u0010\u0007\u001a\u00020\u001f2\b\u0010\t\u001a\u0004\u0018\u0001042\b\u0010\r\u001a\u0004\u0018\u0001052\b\u0010\u000e\u001a\u0004\u0018\u0001062\u0006\u0010\u000f\u001a\u000207H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u00108JH\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u0002012\u0006\u0010\u0005\u001a\u0002092\b\u0010\u0007\u001a\u0004\u0018\u0001042\b\u0010\t\u001a\u0004\u0018\u0001052\b\u0010\r\u001a\u0004\u0018\u0001062\u0006\u0010\u000e\u001a\u000207H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010:R\u0014\u0010 \u001a\u00020;8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010<R\u0014\u0010\u0017\u001a\u00020\b8\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010=R\u0014\u0010\u001a\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010>R\u0014\u0010\u001d\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010?R\u0014\u0010\u0012\u001a\u00020\u001f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010@R\u0014\u0010(\u001a\u00020\u001f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010@R\u0014\u0010'\u001a\u00020\u001f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010@R\u0014\u0010,\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010AR\u0014\u0010)\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010BR\u0014\u0010&\u001a\u00020\u001f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010@R\u0014\u0010D\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010CR\u0014\u0010E\u001a\u00020\u001f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010@R\u0014\u0010G\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010FR\"\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0H8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b'\u0010I\u001a\u0004\b(\u0010JR\u0014\u0010/\u001a\u00020\u001f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010@R\u001b\u0010O\u001a\u00020L8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b(\u0010M\u001a\u0004\b,\u0010N\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/AndroidParagraph;", "Landroidx/compose/ui/text/Paragraph;", "Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;", "p0", "", "p1", "", "p2", "Landroidx/compose/ui/unit/Constraints;", "p3", "<init>", "(Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;IZJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/text/TextUtils$TruncateAt;", "p4", "p5", "p6", "p7", "Landroidx/compose/ui/text/android/TextLayout;", "FlutterError", "(IILandroid/text/TextUtils$TruncateAt;IIIII)Landroidx/compose/ui/text/android/TextLayout;", "Landroidx/compose/ui/text/TextRange;", "", "", "ColorUtilsCompanion", "(J[FI)V", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "IsEnabledMessageCompanion", "(I)Landroidx/compose/ui/text/style/ResolvedTextDirection;", "Landroidx/compose/ui/geometry/Rect;", "ColorUtils", "(I)Landroidx/compose/ui/geometry/Rect;", "", "IsEnabledMessage", "(IZ)F", "(I)F", "(IZ)I", "(I)I", "(F)I", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "WakelockPlusApi", "ToggleMessage", "Landroidx/compose/ui/geometry/Offset;", "(J)I", "Messages_gKt", "Landroidx/compose/ui/graphics/Path;", "(II)Landroidx/compose/ui/graphics/Path;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "(I)J", "Landroidx/compose/ui/graphics/Canvas;", "(Landroidx/compose/ui/graphics/Canvas;)V", "Landroidx/compose/ui/graphics/Brush;", "Landroidx/compose/ui/graphics/Shadow;", "Landroidx/compose/ui/text/style/TextDecoration;", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "Landroidx/compose/ui/graphics/BlendMode;", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "", "Ljava/lang/CharSequence;", "J", "()Z", "Z", "()F", "Landroidx/compose/ui/text/android/TextLayout;", "()I", "I", "ArtificialStackFrames", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;", "WakelockPlusApiCodec", "", "Ljava/util/List;", "()Ljava/util/List;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/text/android/selection/WordBoundary;", "Lkotlin/Lazy;", "()Landroidx/compose/ui/text/android/selection/WordBoundary;", "CoroutineDebuggingKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidParagraph implements Paragraph {
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TextLayout Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CharSequence IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final AndroidParagraphIntrinsics WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Lazy CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final List<Rect> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX WARN: Removed duplicated region for block: B:126:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private AndroidParagraph(androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r25, int r26, boolean r27, long r28) {
        /*
            Method dump skipped, instruction units count: 850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.AndroidParagraph.<init>(androidx.compose.ui.text.platform.AndroidParagraphIntrinsics, int, boolean, long):void");
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final float WakelockPlusApiCompanion() {
        return Constraints.WakelockPlusApiCompanion(this.ColorUtilsCompanion);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final float FlutterError() {
        return this.Messages_gKt.FlutterError();
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final float ToggleMessageCompanion() {
        return this.WakelockPlusApiCodec.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final float ToggleMessage() {
        return this.WakelockPlusApiCodec.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final float IsEnabledMessage() {
        return this.Messages_gKt.IsEnabledMessageCompanion(0);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final float ColorUtilsCompanion() {
        return this.Messages_gKt.IsEnabledMessageCompanion(this.Messages_gKt.getArtificialStackFrames() - 1);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final boolean IsEnabledMessageCompanion() {
        return this.Messages_gKt.getColorUtils();
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final int ColorUtils() {
        return this.Messages_gKt.getArtificialStackFrames();
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final int IsEnabledMessageCompanion(float p0) {
        TextLayout textLayout = this.Messages_gKt;
        return textLayout.WakelockPlusApiCompanion.getLineForVertical(((int) p0) - textLayout.CoroutineDebuggingKt);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final int IsEnabledMessageCompanion(long p0) {
        TextLayout textLayout = this.Messages_gKt;
        int lineForVertical = textLayout.WakelockPlusApiCompanion.getLineForVertical(((int) Offset.Messages_gKt(p0)) - textLayout.CoroutineDebuggingKt);
        TextLayout textLayout2 = this.Messages_gKt;
        return textLayout2.WakelockPlusApiCompanion.getOffsetForHorizontal(lineForVertical, Offset.ToggleMessage(p0) + ((lineForVertical == textLayout2.ArtificialStackFrames + (-1) ? textLayout2.WakelockPlusApiCompanioncodec2 + textLayout2.ICustomTabsCallbackDefault : 0.0f) * (-1.0f)));
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final Rect ColorUtils(int p0) {
        float fIsEnabledMessageCompanion;
        float fIsEnabledMessageCompanion2;
        float f;
        float f2;
        float fIsEnabledMessageCompanion3;
        float fIsEnabledMessageCompanion4;
        float f3;
        float f4;
        float f5;
        if (p0 < 0 || p0 >= this.IsEnabledMessage.length()) {
            StringBuilder sb = new StringBuilder("offset(");
            sb.append(p0);
            sb.append(") is out of bounds [0,");
            sb.append(this.IsEnabledMessage.length());
            sb.append(')');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        TextLayout textLayout = this.Messages_gKt;
        int lineForOffset = textLayout.WakelockPlusApiCompanion.getLineForOffset(p0);
        float lineTop = textLayout.WakelockPlusApiCompanion.getLineTop(lineForOffset) + (lineForOffset == 0 ? 0 : textLayout.CoroutineDebuggingKt);
        float fColorUtils = textLayout.ColorUtils(lineForOffset);
        boolean z = textLayout.WakelockPlusApiCompanion.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = textLayout.WakelockPlusApiCompanion.isRtlCharAt(p0);
        float f6 = 0.0f;
        if (z && !zIsRtlCharAt) {
            fIsEnabledMessageCompanion = textLayout.ColorUtils().IsEnabledMessageCompanion(p0, true, false) + (textLayout.WakelockPlusApiCompanion.getLineForOffset(p0) == textLayout.ArtificialStackFrames - 1 ? textLayout.WakelockPlusApiCompanioncodec2 + textLayout.ICustomTabsCallbackDefault : 0.0f);
            int i = p0 + 1;
            fIsEnabledMessageCompanion2 = textLayout.ColorUtils().IsEnabledMessageCompanion(i, true, true);
            if (textLayout.WakelockPlusApiCompanion.getLineForOffset(i) == textLayout.ArtificialStackFrames - 1) {
                f = textLayout.WakelockPlusApiCompanioncodec2;
                f2 = textLayout.ICustomTabsCallbackDefault;
                f6 = f + f2;
            }
            f5 = fIsEnabledMessageCompanion2 + f6;
        } else if (z && zIsRtlCharAt) {
            fIsEnabledMessageCompanion3 = textLayout.ColorUtils().IsEnabledMessageCompanion(p0, false, false) + (textLayout.WakelockPlusApiCompanion.getLineForOffset(p0) == textLayout.ArtificialStackFrames - 1 ? textLayout.WakelockPlusApiCompanioncodec2 + textLayout.ICustomTabsCallbackDefault : 0.0f);
            int i2 = p0 + 1;
            fIsEnabledMessageCompanion4 = textLayout.ColorUtils().IsEnabledMessageCompanion(i2, false, true);
            if (textLayout.WakelockPlusApiCompanion.getLineForOffset(i2) == textLayout.ArtificialStackFrames - 1) {
                f3 = textLayout.WakelockPlusApiCompanioncodec2;
                f4 = textLayout.ICustomTabsCallbackDefault;
                f6 = f3 + f4;
            }
            float f7 = fIsEnabledMessageCompanion4 + f6;
            f5 = fIsEnabledMessageCompanion3;
            fIsEnabledMessageCompanion = f7;
        } else if (zIsRtlCharAt) {
            fIsEnabledMessageCompanion3 = textLayout.ColorUtils().IsEnabledMessageCompanion(p0, true, false) + (textLayout.WakelockPlusApiCompanion.getLineForOffset(p0) == textLayout.ArtificialStackFrames - 1 ? textLayout.WakelockPlusApiCompanioncodec2 + textLayout.ICustomTabsCallbackDefault : 0.0f);
            int i3 = p0 + 1;
            fIsEnabledMessageCompanion4 = textLayout.ColorUtils().IsEnabledMessageCompanion(i3, true, true);
            if (textLayout.WakelockPlusApiCompanion.getLineForOffset(i3) == textLayout.ArtificialStackFrames - 1) {
                f3 = textLayout.WakelockPlusApiCompanioncodec2;
                f4 = textLayout.ICustomTabsCallbackDefault;
                f6 = f3 + f4;
            }
            float f72 = fIsEnabledMessageCompanion4 + f6;
            f5 = fIsEnabledMessageCompanion3;
            fIsEnabledMessageCompanion = f72;
        } else {
            fIsEnabledMessageCompanion = textLayout.ColorUtils().IsEnabledMessageCompanion(p0, false, false) + (textLayout.WakelockPlusApiCompanion.getLineForOffset(p0) == textLayout.ArtificialStackFrames - 1 ? textLayout.WakelockPlusApiCompanioncodec2 + textLayout.ICustomTabsCallbackDefault : 0.0f);
            int i4 = p0 + 1;
            fIsEnabledMessageCompanion2 = textLayout.ColorUtils().IsEnabledMessageCompanion(i4, false, true);
            if (textLayout.WakelockPlusApiCompanion.getLineForOffset(i4) == textLayout.ArtificialStackFrames - 1) {
                f = textLayout.WakelockPlusApiCompanioncodec2;
                f2 = textLayout.ICustomTabsCallbackDefault;
                f6 = f + f2;
            }
            f5 = fIsEnabledMessageCompanion2 + f6;
        }
        RectF rectF = new RectF(fIsEnabledMessageCompanion, lineTop, f5, fColorUtils);
        return new Rect(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final void ColorUtilsCompanion(long p0, float[] p1, int p2) {
        TextLayout textLayout;
        float fIsEnabledMessage;
        float fIsEnabledMessage2;
        TextLayout textLayout2 = this.Messages_gKt;
        int iToggleMessageCompanion = TextRange.ToggleMessageCompanion(p0);
        int iToggleMessage = TextRange.ToggleMessage(p0);
        int length = textLayout2.WakelockPlusApiCompanion.getText().length();
        if (iToggleMessageCompanion < 0) {
            throw new IllegalArgumentException("startOffset must be > 0".toString());
        }
        if (iToggleMessageCompanion >= length) {
            throw new IllegalArgumentException("startOffset must be less than text length".toString());
        }
        if (iToggleMessage <= iToggleMessageCompanion) {
            throw new IllegalArgumentException("endOffset must be greater than startOffset".toString());
        }
        if (iToggleMessage > length) {
            throw new IllegalArgumentException("endOffset must be smaller or equal to text length".toString());
        }
        if (p1.length - p2 < (iToggleMessage - iToggleMessageCompanion) * 4) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4".toString());
        }
        int lineForOffset = textLayout2.WakelockPlusApiCompanion.getLineForOffset(iToggleMessageCompanion);
        int lineForOffset2 = textLayout2.WakelockPlusApiCompanion.getLineForOffset(iToggleMessage - 1);
        HorizontalPositionCache horizontalPositionCache = new HorizontalPositionCache(textLayout2);
        if (lineForOffset > lineForOffset2) {
            return;
        }
        int i = lineForOffset;
        int i2 = p2;
        while (true) {
            int lineStart = textLayout2.WakelockPlusApiCompanion.getLineStart(i);
            int iIsEnabledMessage = textLayout2.IsEnabledMessage(i);
            int iMax = Math.max(iToggleMessageCompanion, lineStart);
            int iMin = Math.min(iToggleMessage, iIsEnabledMessage);
            float lineTop = textLayout2.WakelockPlusApiCompanion.getLineTop(i) + (i == 0 ? 0 : textLayout2.CoroutineDebuggingKt);
            float fColorUtils = textLayout2.ColorUtils(i);
            boolean z = textLayout2.WakelockPlusApiCompanion.getParagraphDirection(i) == 1;
            while (iMax < iMin) {
                boolean zIsRtlCharAt = textLayout2.WakelockPlusApiCompanion.isRtlCharAt(iMax);
                if (z && !zIsRtlCharAt) {
                    fIsEnabledMessage = horizontalPositionCache.IsEnabledMessage(iMax, false, false, true);
                    textLayout = textLayout2;
                    fIsEnabledMessage2 = horizontalPositionCache.IsEnabledMessage(iMax + 1, true, true, true);
                } else if (z && zIsRtlCharAt) {
                    float fIsEnabledMessage3 = horizontalPositionCache.IsEnabledMessage(iMax, false, false, false);
                    textLayout = textLayout2;
                    fIsEnabledMessage = horizontalPositionCache.IsEnabledMessage(iMax + 1, true, true, false);
                    fIsEnabledMessage2 = fIsEnabledMessage3;
                } else {
                    textLayout = textLayout2;
                    if ((!z) && zIsRtlCharAt) {
                        fIsEnabledMessage2 = horizontalPositionCache.IsEnabledMessage(iMax, false, false, true);
                        fIsEnabledMessage = horizontalPositionCache.IsEnabledMessage(iMax + 1, true, true, true);
                    } else {
                        fIsEnabledMessage = horizontalPositionCache.IsEnabledMessage(iMax, false, false, false);
                        fIsEnabledMessage2 = horizontalPositionCache.IsEnabledMessage(iMax + 1, true, true, false);
                    }
                }
                p1[i2] = fIsEnabledMessage;
                p1[i2 + 1] = lineTop;
                p1[i2 + 2] = fIsEnabledMessage2;
                p1[i2 + 3] = fColorUtils;
                i2 += 4;
                iMax++;
                textLayout2 = textLayout;
            }
            TextLayout textLayout3 = textLayout2;
            if (i == lineForOffset2) {
                return;
            }
            i++;
            textLayout2 = textLayout3;
        }
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final Path FlutterError(int p0, int p1) {
        if (p0 < 0 || p0 > p1 || p1 > this.IsEnabledMessage.length()) {
            StringBuilder sb = new StringBuilder("start(");
            sb.append(p0);
            sb.append(") or end(");
            sb.append(p1);
            sb.append(") is out of range [0..");
            sb.append(this.IsEnabledMessage.length());
            sb.append("], or start > end!");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        android.graphics.Path path = new android.graphics.Path();
        TextLayout textLayout = this.Messages_gKt;
        textLayout.WakelockPlusApiCompanion.getSelectionPath(p0, p1, path);
        if (textLayout.CoroutineDebuggingKt != 0 && !path.isEmpty()) {
            path.offset(0.0f, textLayout.CoroutineDebuggingKt);
        }
        return AndroidPath_androidKt.ColorUtilsCompanion(path);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final Rect FlutterError(int p0) {
        if (p0 < 0 || p0 > this.IsEnabledMessage.length()) {
            StringBuilder sb = new StringBuilder("offset(");
            sb.append(p0);
            sb.append(") is out of bounds [0,");
            sb.append(this.IsEnabledMessage.length());
            sb.append(']');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        float fIsEnabledMessageCompanion = TextLayout.IsEnabledMessageCompanion(this.Messages_gKt, p0);
        int lineForOffset = this.Messages_gKt.WakelockPlusApiCompanion.getLineForOffset(p0);
        TextLayout textLayout = this.Messages_gKt;
        return new Rect(fIsEnabledMessageCompanion, textLayout.WakelockPlusApiCompanion.getLineTop(lineForOffset) + (lineForOffset == 0 ? 0 : textLayout.CoroutineDebuggingKt), fIsEnabledMessageCompanion, this.Messages_gKt.ColorUtils(lineForOffset));
    }

    private final WordBoundary Messages_gKt() {
        return (WordBoundary) this.CoroutineDebuggingKt.getValue();
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final long WakelockPlusApiCompanionExternalSyntheticLambda0(int p0) {
        int iPreceding;
        int iFollowing;
        WordBoundary wordBoundaryMessages_gKt = Messages_gKt();
        WordIterator wordIterator = wordBoundaryMessages_gKt.IsEnabledMessageCompanion;
        wordIterator.IsEnabledMessage(p0);
        int iPreceding2 = wordIterator.IsEnabledMessage.preceding(p0);
        WordIterator wordIterator2 = wordBoundaryMessages_gKt.IsEnabledMessageCompanion;
        int i = wordIterator2.FlutterError;
        if (iPreceding2 < wordIterator2.ColorUtilsCompanion && i <= iPreceding2 && WordIterator.Companion.IsEnabledMessage(Character.codePointAt(wordIterator2.IsEnabledMessageCompanion, iPreceding2))) {
            WordIterator wordIterator3 = wordBoundaryMessages_gKt.IsEnabledMessageCompanion;
            wordIterator3.IsEnabledMessage(p0);
            iPreceding = p0;
            while (iPreceding != -1) {
                int i2 = wordIterator3.FlutterError;
                if (iPreceding < wordIterator3.ColorUtilsCompanion && i2 <= iPreceding && WordIterator.Companion.IsEnabledMessage(Character.codePointAt(wordIterator3.IsEnabledMessageCompanion, iPreceding)) && !wordIterator3.ColorUtils(iPreceding)) {
                    break;
                }
                wordIterator3.IsEnabledMessage(iPreceding);
                iPreceding = wordIterator3.IsEnabledMessage.preceding(iPreceding);
            }
        } else {
            WordIterator wordIterator4 = wordBoundaryMessages_gKt.IsEnabledMessageCompanion;
            wordIterator4.IsEnabledMessage(p0);
            if (wordIterator4.ColorUtilsCompanion(p0)) {
                iPreceding = (!wordIterator4.IsEnabledMessage.isBoundary(p0) || wordIterator4.FlutterError(p0)) ? wordIterator4.IsEnabledMessage.preceding(p0) : p0;
            } else {
                iPreceding = wordIterator4.FlutterError(p0) ? wordIterator4.IsEnabledMessage.preceding(p0) : -1;
            }
        }
        if (iPreceding == -1) {
            iPreceding = p0;
        }
        WordBoundary wordBoundaryMessages_gKt2 = Messages_gKt();
        WordIterator wordIterator5 = wordBoundaryMessages_gKt2.IsEnabledMessageCompanion;
        wordIterator5.IsEnabledMessage(p0);
        if (!wordBoundaryMessages_gKt2.IsEnabledMessageCompanion.ColorUtils(wordIterator5.IsEnabledMessage.following(p0))) {
            WordIterator wordIterator6 = wordBoundaryMessages_gKt2.IsEnabledMessageCompanion;
            wordIterator6.IsEnabledMessage(p0);
            if (wordIterator6.FlutterError(p0)) {
                iFollowing = (!wordIterator6.IsEnabledMessage.isBoundary(p0) || wordIterator6.ColorUtilsCompanion(p0)) ? wordIterator6.IsEnabledMessage.following(p0) : p0;
            } else {
                iFollowing = wordIterator6.ColorUtilsCompanion(p0) ? wordIterator6.IsEnabledMessage.following(p0) : -1;
            }
        } else {
            WordIterator wordIterator7 = wordBoundaryMessages_gKt2.IsEnabledMessageCompanion;
            wordIterator7.IsEnabledMessage(p0);
            iFollowing = p0;
            while (iFollowing != -1) {
                int i3 = wordIterator7.FlutterError;
                if ((iFollowing >= wordIterator7.ColorUtilsCompanion || i3 > iFollowing || !WordIterator.Companion.IsEnabledMessage(Character.codePointAt(wordIterator7.IsEnabledMessageCompanion, iFollowing))) && wordIterator7.ColorUtils(iFollowing)) {
                    break;
                }
                wordIterator7.IsEnabledMessage(iFollowing);
                iFollowing = wordIterator7.IsEnabledMessage.following(iFollowing);
            }
        }
        if (iFollowing != -1) {
            p0 = iFollowing;
        }
        return TextRangeKt.FlutterError(iPreceding, p0);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final float ToggleMessageCompanion(int p0) {
        TextLayout textLayout = this.Messages_gKt;
        return textLayout.WakelockPlusApiCompanion.getLineLeft(p0) + (p0 == textLayout.ArtificialStackFrames + (-1) ? textLayout.WakelockPlusApiCompanioncodec2 : 0.0f);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final float WakelockPlusApiCompanion(int p0) {
        TextLayout textLayout = this.Messages_gKt;
        return textLayout.WakelockPlusApiCompanion.getLineRight(p0) + (p0 == textLayout.ArtificialStackFrames + (-1) ? textLayout.ICustomTabsCallbackDefault : 0.0f);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final float ToggleMessage(int p0) {
        TextLayout textLayout = this.Messages_gKt;
        return textLayout.WakelockPlusApiCompanion.getLineTop(p0) + (p0 == 0 ? 0 : textLayout.CoroutineDebuggingKt);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final float ColorUtilsCompanion(int p0) {
        return this.Messages_gKt.ColorUtils(p0);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final int WakelockPlusApi(int p0) {
        return this.Messages_gKt.WakelockPlusApiCompanion.getLineStart(p0);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final int IsEnabledMessageCompanion(int p0, boolean p1) {
        if (!p1) {
            return this.Messages_gKt.IsEnabledMessage(p0);
        }
        TextLayout textLayout = this.Messages_gKt;
        if (textLayout.WakelockPlusApiCompanion.getEllipsisStart(p0) == 0) {
            LayoutHelper layoutHelperColorUtils = textLayout.ColorUtils();
            return layoutHelperColorUtils.IsEnabledMessage(layoutHelperColorUtils.ColorUtilsCompanion.getLineEnd(p0), layoutHelperColorUtils.ColorUtilsCompanion.getLineStart(p0));
        }
        return textLayout.WakelockPlusApiCompanion.getEllipsisStart(p0) + textLayout.WakelockPlusApiCompanion.getLineStart(p0);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final int IsEnabledMessage(int p0) {
        return this.Messages_gKt.WakelockPlusApiCompanion.getLineForOffset(p0);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final float IsEnabledMessage(int p0, boolean p1) {
        if (p1) {
            return TextLayout.IsEnabledMessageCompanion(this.Messages_gKt, p0);
        }
        return TextLayout.IsEnabledMessage(this.Messages_gKt, p0);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final ResolvedTextDirection Messages_gKt(int p0) {
        return this.Messages_gKt.WakelockPlusApiCompanion.getParagraphDirection(this.Messages_gKt.WakelockPlusApiCompanion.getLineForOffset(p0)) == 1 ? ResolvedTextDirection.Ltr : ResolvedTextDirection.Rtl;
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final ResolvedTextDirection IsEnabledMessageCompanion(int p0) {
        if (this.Messages_gKt.WakelockPlusApiCompanion.isRtlCharAt(p0)) {
            return ResolvedTextDirection.Rtl;
        }
        return ResolvedTextDirection.Ltr;
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final void ColorUtilsCompanion(Canvas p0, long p1, Shadow p2, TextDecoration p3, DrawStyle p4, int p5) {
        int colorUtilsCompanion = this.WakelockPlusApiCodec.getWakelockPlusApiCompanionExternalSyntheticLambda1().IsEnabledMessageCompanion.getColorUtilsCompanion();
        AndroidTextPaint wakelockPlusApiCompanionExternalSyntheticLambda1 = this.WakelockPlusApiCodec.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        wakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(p1);
        wakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(p2);
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(p3);
        wakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(p4);
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion.IsEnabledMessage(p5);
        ColorUtils(p0);
        this.WakelockPlusApiCodec.getWakelockPlusApiCompanionExternalSyntheticLambda1().IsEnabledMessageCompanion.IsEnabledMessage(colorUtilsCompanion);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final void IsEnabledMessageCompanion(Canvas p0, Brush p1, float p2, Shadow p3, TextDecoration p4, DrawStyle p5, int p6) {
        int colorUtilsCompanion = this.WakelockPlusApiCodec.getWakelockPlusApiCompanionExternalSyntheticLambda1().IsEnabledMessageCompanion.getColorUtilsCompanion();
        AndroidTextPaint wakelockPlusApiCompanionExternalSyntheticLambda1 = this.WakelockPlusApiCodec.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(p1, SizeKt.ColorUtils(Constraints.WakelockPlusApiCompanion(this.ColorUtilsCompanion), this.Messages_gKt.FlutterError()), p2);
        wakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(p3);
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(p4);
        wakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(p5);
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion.IsEnabledMessage(p6);
        ColorUtils(p0);
        this.WakelockPlusApiCodec.getWakelockPlusApiCompanionExternalSyntheticLambda1().IsEnabledMessageCompanion.IsEnabledMessage(colorUtilsCompanion);
    }

    private final void ColorUtils(Canvas p0) {
        android.graphics.Canvas canvasColorUtilsCompanion = AndroidCanvas_androidKt.ColorUtilsCompanion(p0);
        if (this.Messages_gKt.getColorUtils()) {
            canvasColorUtilsCompanion.save();
            canvasColorUtilsCompanion.clipRect(0.0f, 0.0f, Constraints.WakelockPlusApiCompanion(this.ColorUtilsCompanion), this.Messages_gKt.FlutterError());
        }
        TextLayout textLayout = this.Messages_gKt;
        if (canvasColorUtilsCompanion.getClipBounds(textLayout.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
            int i = textLayout.CoroutineDebuggingKt;
            if (i != 0) {
                canvasColorUtilsCompanion.translate(0.0f, i);
            }
            TextAndroidCanvas textAndroidCanvas = TextLayoutKt.ColorUtils;
            textAndroidCanvas.ColorUtilsCompanion = canvasColorUtilsCompanion;
            textLayout.WakelockPlusApiCompanion.draw(textAndroidCanvas);
            int i2 = textLayout.CoroutineDebuggingKt;
            if (i2 != 0) {
                canvasColorUtilsCompanion.translate(0.0f, i2 * (-1.0f));
            }
        }
        if (this.Messages_gKt.getColorUtils()) {
            canvasColorUtilsCompanion.restore();
        }
    }

    private final TextLayout FlutterError(int p0, int p1, TextUtils.TruncateAt p2, int p3, int p4, int p5, int p6, int p7) {
        return new TextLayout(this.IsEnabledMessage, Constraints.WakelockPlusApiCompanion(this.ColorUtilsCompanion), this.WakelockPlusApiCodec.getWakelockPlusApiCompanionExternalSyntheticLambda1(), p0, p2, this.WakelockPlusApiCodec.getWakelockPlusApiCompanioncodec2(), 1.0f, 0.0f, AndroidParagraphHelper_androidKt.ColorUtilsCompanion(this.WakelockPlusApiCodec.getWakelockPlusApiCodec()), true, p3, p5, p6, p7, p4, p1, null, null, this.WakelockPlusApiCodec.getMessages_gKt(), 196736, null);
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResolvedTextDirection.values().length];
            try {
                iArr[ResolvedTextDirection.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResolvedTextDirection.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // androidx.compose.ui.text.Paragraph
    public final List<Rect> WakelockPlusApi() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public /* synthetic */ AndroidParagraph(AndroidParagraphIntrinsics androidParagraphIntrinsics, int i, boolean z, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(androidParagraphIntrinsics, i, z, j);
    }
}
