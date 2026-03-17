package androidx.compose.ui.text.platform.style;

import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/text/platform/style/DrawStyleSpan;", "Landroid/text/style/CharacterStyle;", "Landroid/text/style/UpdateAppearance;", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "p0", "<init>", "(Landroidx/compose/ui/graphics/drawscope/DrawStyle;)V", "Landroid/text/TextPaint;", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DrawStyleSpan extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DrawStyle IsEnabledMessageCompanion;

    public DrawStyleSpan(DrawStyle drawStyle) {
        this.IsEnabledMessageCompanion = drawStyle;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009a  */
    @Override // android.text.style.CharacterStyle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateDrawState(android.text.TextPaint r3) {
        /*
            r2 = this;
            if (r3 == 0) goto Lb2
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r2.IsEnabledMessageCompanion
            androidx.compose.ui.graphics.drawscope.Fill r1 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L12
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.FILL
            r3.setStyle(r0)
            return
        L12:
            boolean r0 = r0 instanceof androidx.compose.ui.graphics.drawscope.Stroke
            if (r0 == 0) goto Lb2
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.STROKE
            r3.setStyle(r0)
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r2.IsEnabledMessageCompanion
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            float r0 = r0.getColorUtilsCompanion()
            r3.setStrokeWidth(r0)
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r2.IsEnabledMessageCompanion
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            float r0 = r0.getColorUtils()
            r3.setStrokeMiter(r0)
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r2.IsEnabledMessageCompanion
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            int r0 = r0.getFlutterError()
            androidx.compose.ui.graphics.StrokeJoin$Companion r1 = androidx.compose.ui.graphics.StrokeJoin.INSTANCE
            int r1 = androidx.compose.ui.graphics.StrokeJoin.Companion.IsEnabledMessage()
            boolean r1 = androidx.compose.ui.graphics.StrokeJoin.ColorUtils(r0, r1)
            if (r1 != 0) goto L63
            androidx.compose.ui.graphics.StrokeJoin$Companion r1 = androidx.compose.ui.graphics.StrokeJoin.INSTANCE
            int r1 = androidx.compose.ui.graphics.StrokeJoin.Companion.ColorUtilsCompanion()
            boolean r1 = androidx.compose.ui.graphics.StrokeJoin.ColorUtils(r0, r1)
            if (r1 == 0) goto L54
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.ROUND
            goto L65
        L54:
            androidx.compose.ui.graphics.StrokeJoin$Companion r1 = androidx.compose.ui.graphics.StrokeJoin.INSTANCE
            int r1 = androidx.compose.ui.graphics.StrokeJoin.Companion.FlutterError()
            boolean r0 = androidx.compose.ui.graphics.StrokeJoin.ColorUtils(r0, r1)
            if (r0 == 0) goto L63
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.BEVEL
            goto L65
        L63:
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.MITER
        L65:
            r3.setStrokeJoin(r0)
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r2.IsEnabledMessageCompanion
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            int r0 = r0.getIsEnabledMessageCompanion()
            androidx.compose.ui.graphics.StrokeCap$Companion r1 = androidx.compose.ui.graphics.StrokeCap.INSTANCE
            int r1 = androidx.compose.ui.graphics.StrokeCap.Companion.IsEnabledMessageCompanion()
            boolean r1 = androidx.compose.ui.graphics.StrokeCap.FlutterError(r0, r1)
            if (r1 != 0) goto L9a
            androidx.compose.ui.graphics.StrokeCap$Companion r1 = androidx.compose.ui.graphics.StrokeCap.INSTANCE
            int r1 = androidx.compose.ui.graphics.StrokeCap.Companion.FlutterError()
            boolean r1 = androidx.compose.ui.graphics.StrokeCap.FlutterError(r0, r1)
            if (r1 == 0) goto L8b
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.ROUND
            goto L9c
        L8b:
            androidx.compose.ui.graphics.StrokeCap$Companion r1 = androidx.compose.ui.graphics.StrokeCap.INSTANCE
            int r1 = androidx.compose.ui.graphics.StrokeCap.Companion.ColorUtils()
            boolean r0 = androidx.compose.ui.graphics.StrokeCap.FlutterError(r0, r1)
            if (r0 == 0) goto L9a
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.SQUARE
            goto L9c
        L9a:
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.BUTT
        L9c:
            r3.setStrokeCap(r0)
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r2.IsEnabledMessageCompanion
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            androidx.compose.ui.graphics.PathEffect r0 = r0.getIsEnabledMessage()
            if (r0 == 0) goto Lae
            android.graphics.PathEffect r0 = androidx.compose.ui.graphics.AndroidPathEffect_androidKt.IsEnabledMessageCompanion(r0)
            goto Laf
        Lae:
            r0 = 0
        Laf:
            r3.setPathEffect(r0)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.style.DrawStyleSpan.updateDrawState(android.text.TextPaint):void");
    }
}
