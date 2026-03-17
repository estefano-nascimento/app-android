package androidx.compose.ui.text.platform;

import android.graphics.Matrix;
import android.graphics.Shader;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.BrushKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.ParagraphInfo;
import androidx.compose.ui.text.style.TextDecoration;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aT\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aT\u0010\u0012\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/MultiParagraph;", "Landroidx/compose/ui/graphics/Canvas;", "p0", "Landroidx/compose/ui/graphics/Brush;", "p1", "", "p2", "Landroidx/compose/ui/graphics/Shadow;", "p3", "Landroidx/compose/ui/text/style/TextDecoration;", "p4", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "p5", "Landroidx/compose/ui/graphics/BlendMode;", "p6", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/text/MultiParagraph;Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "ColorUtilsCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidMultiParagraphDraw_androidKt {
    public static final void IsEnabledMessageCompanion(MultiParagraph multiParagraph, Canvas canvas, Brush brush, float f, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int i) {
        canvas.IsEnabledMessage();
        if (multiParagraph.IsEnabledMessage().size() <= 1 || (brush instanceof SolidColor)) {
            ColorUtilsCompanion(multiParagraph, canvas, brush, f, shadow, textDecoration, drawStyle, i);
        } else if (brush instanceof ShaderBrush) {
            List<ParagraphInfo> listIsEnabledMessage = multiParagraph.IsEnabledMessage();
            int size = listIsEnabledMessage.size();
            float fMax = 0.0f;
            float fFlutterError = 0.0f;
            for (int i2 = 0; i2 < size; i2++) {
                ParagraphInfo paragraphInfo = listIsEnabledMessage.get(i2);
                fFlutterError += paragraphInfo.getColorUtils().FlutterError();
                fMax = Math.max(fMax, paragraphInfo.getColorUtils().WakelockPlusApiCompanion());
            }
            Shader shaderIsEnabledMessageCompanion = ((ShaderBrush) brush).IsEnabledMessageCompanion(SizeKt.ColorUtils(fMax, fFlutterError));
            Matrix matrix = new Matrix();
            shaderIsEnabledMessageCompanion.getLocalMatrix(matrix);
            List<ParagraphInfo> listIsEnabledMessage2 = multiParagraph.IsEnabledMessage();
            int size2 = listIsEnabledMessage2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ParagraphInfo paragraphInfo2 = listIsEnabledMessage2.get(i3);
                paragraphInfo2.getColorUtils().IsEnabledMessageCompanion(canvas, BrushKt.IsEnabledMessageCompanion(shaderIsEnabledMessageCompanion), f, shadow, textDecoration, drawStyle, i);
                canvas.FlutterError(0.0f, paragraphInfo2.getColorUtils().FlutterError());
                matrix.setTranslate(0.0f, -paragraphInfo2.getColorUtils().FlutterError());
                shaderIsEnabledMessageCompanion.setLocalMatrix(matrix);
            }
        }
        canvas.ColorUtilsCompanion();
    }

    private static final void ColorUtilsCompanion(MultiParagraph multiParagraph, Canvas canvas, Brush brush, float f, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int i) {
        List<ParagraphInfo> listIsEnabledMessage = multiParagraph.IsEnabledMessage();
        int size = listIsEnabledMessage.size();
        for (int i2 = 0; i2 < size; i2++) {
            ParagraphInfo paragraphInfo = listIsEnabledMessage.get(i2);
            paragraphInfo.getColorUtils().IsEnabledMessageCompanion(canvas, brush, f, shadow, textDecoration, drawStyle, i);
            canvas.FlutterError(0.0f, paragraphInfo.getColorUtils().FlutterError());
        }
    }
}
