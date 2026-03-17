package androidx.compose.ui.text.platform;

import android.graphics.Shader;
import android.text.TextPaint;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.text.platform.extensions.TextPaintExtensions_androidKt;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0018\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0016\u0010\u0012\u001a\u00020\u00148\u0000@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0016\u0010\u000f\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/platform/AndroidTextPaint;", "Landroid/text/TextPaint;", "", "p0", "", "p1", "<init>", "(F)V", "Landroidx/compose/ui/graphics/Brush;", "Landroidx/compose/ui/geometry/Size;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/ui/graphics/Brush;JF)V", "Landroidx/compose/ui/graphics/Color;", "ColorUtils", "(J)V", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "ColorUtilsCompanion", "(Landroidx/compose/ui/graphics/drawscope/DrawStyle;)V", "Landroidx/compose/ui/graphics/Shadow;", "FlutterError", "(Landroidx/compose/ui/graphics/Shadow;)V", "Landroidx/compose/ui/text/style/TextDecoration;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/text/style/TextDecoration;)V", "Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "Landroidx/compose/ui/graphics/Shadow;", "Landroidx/compose/ui/text/style/TextDecoration;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidTextPaint extends TextPaint {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public Shadow ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final Paint IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private DrawStyle IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private TextDecoration ColorUtils;

    public AndroidTextPaint(float f) {
        super(1);
        this.density = f;
        this.IsEnabledMessageCompanion = AndroidPaint_androidKt.ColorUtils(this);
        TextDecoration.Companion companion = TextDecoration.INSTANCE;
        this.ColorUtils = TextDecoration.Companion.ColorUtils();
        Shadow.Companion companion2 = Shadow.INSTANCE;
        this.ColorUtilsCompanion = Shadow.Companion.IsEnabledMessage();
    }

    public final void IsEnabledMessageCompanion(TextDecoration p0) {
        if (p0 == null || Intrinsics.areEqual(this.ColorUtils, p0)) {
            return;
        }
        this.ColorUtils = p0;
        TextDecoration.Companion companion = TextDecoration.INSTANCE;
        TextDecoration textDecorationFlutterError = TextDecoration.Companion.FlutterError();
        int i = p0.IsEnabledMessageCompanion;
        setUnderlineText((textDecorationFlutterError.IsEnabledMessageCompanion | i) == i);
        TextDecoration textDecoration = this.ColorUtils;
        TextDecoration.Companion companion2 = TextDecoration.INSTANCE;
        TextDecoration textDecorationIsEnabledMessageCompanion = TextDecoration.Companion.IsEnabledMessageCompanion();
        int i2 = textDecoration.IsEnabledMessageCompanion;
        setStrikeThruText((textDecorationIsEnabledMessageCompanion.IsEnabledMessageCompanion | i2) == i2);
    }

    public final void FlutterError(Shadow p0) {
        if (p0 == null || Intrinsics.areEqual(this.ColorUtilsCompanion, p0)) {
            return;
        }
        this.ColorUtilsCompanion = p0;
        Shadow.Companion companion = Shadow.INSTANCE;
        if (Intrinsics.areEqual(p0, Shadow.Companion.IsEnabledMessage())) {
            clearShadowLayer();
        } else {
            setShadowLayer(TextPaintExtensions_androidKt.ColorUtils(this.ColorUtilsCompanion.getIsEnabledMessageCompanion()), Offset.ToggleMessage(this.ColorUtilsCompanion.getIsEnabledMessage()), Offset.Messages_gKt(this.ColorUtilsCompanion.getIsEnabledMessage()), ColorKt.FlutterError(this.ColorUtilsCompanion.getColorUtilsCompanion()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0021, code lost:
    
        if (r6 != androidx.compose.ui.geometry.Size.Companion.IsEnabledMessage()) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(androidx.compose.ui.graphics.Brush r5, long r6, float r8) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.ui.graphics.SolidColor
            if (r0 == 0) goto L15
            r0 = r5
            androidx.compose.ui.graphics.SolidColor r0 = (androidx.compose.ui.graphics.SolidColor) r0
            long r0 = r0.getIsEnabledMessage()
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.INSTANCE
            long r2 = androidx.compose.ui.graphics.Color.Companion.FlutterError()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L23
        L15:
            boolean r0 = r5 instanceof androidx.compose.ui.graphics.ShaderBrush
            if (r0 == 0) goto L3d
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.INSTANCE
            long r0 = androidx.compose.ui.geometry.Size.Companion.IsEnabledMessage()
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 == 0) goto L3d
        L23:
            androidx.compose.ui.graphics.Paint r0 = r4.IsEnabledMessageCompanion
            boolean r1 = java.lang.Float.isNaN(r8)
            if (r1 == 0) goto L32
            androidx.compose.ui.graphics.Paint r8 = r4.IsEnabledMessageCompanion
            float r8 = r8.IsEnabledMessage()
            goto L39
        L32:
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            float r8 = kotlin.ranges.RangesKt.coerceIn(r8, r1, r2)
        L39:
            r5.ColorUtils(r6, r0, r8)
            return
        L3d:
            if (r5 != 0) goto L45
            androidx.compose.ui.graphics.Paint r5 = r4.IsEnabledMessageCompanion
            r6 = 0
            r5.IsEnabledMessageCompanion(r6)
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.AndroidTextPaint.IsEnabledMessage(androidx.compose.ui.graphics.Brush, long, float):void");
    }

    public final void ColorUtilsCompanion(DrawStyle p0) {
        if (p0 == null || Intrinsics.areEqual(this.IsEnabledMessage, p0)) {
            return;
        }
        this.IsEnabledMessage = p0;
        if (Intrinsics.areEqual(p0, Fill.INSTANCE)) {
            Paint paint = this.IsEnabledMessageCompanion;
            PaintingStyle.Companion companion = PaintingStyle.INSTANCE;
            paint.ColorUtils(PaintingStyle.Companion.FlutterError());
        } else if (p0 instanceof Stroke) {
            Paint paint2 = this.IsEnabledMessageCompanion;
            PaintingStyle.Companion companion2 = PaintingStyle.INSTANCE;
            paint2.ColorUtils(PaintingStyle.Companion.ColorUtilsCompanion());
            Stroke stroke = (Stroke) p0;
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(stroke.getColorUtilsCompanion());
            this.IsEnabledMessageCompanion.FlutterError(stroke.getColorUtils());
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(stroke.getFlutterError());
            this.IsEnabledMessageCompanion.FlutterError(stroke.getIsEnabledMessageCompanion());
            this.IsEnabledMessageCompanion.IsEnabledMessage(stroke.getIsEnabledMessage());
        }
    }

    public final void ColorUtils(long p0) {
        Color.Companion companion = Color.INSTANCE;
        if (p0 != Color.Companion.FlutterError()) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion((Shader) null);
        }
    }
}
