package androidx.compose.ui.text;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.text.style.TextDecoration;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\t\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\u0016J\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0012H&¢\u0006\u0004\b\f\u0010\u0017J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0018J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0013H&¢\u0006\u0004\b\f\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u001a\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u001b\u0010\u0016J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u001c\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u001d\u0010\u0016J\u001a\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u001eH&ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b \u0010\rJ\u001f\u0010\u0011\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0004\b\u0011\u0010\"J\u001a\u0010#\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0006H&ø\u0001\u0000¢\u0006\u0004\b#\u0010$JP\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020\u00132\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010.\u001a\u00020-H&ø\u0001\u0000¢\u0006\u0004\b\f\u0010/JH\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020%2\u0006\u0010\u0005\u001a\u0002002\b\u0010\u0007\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020-H&ø\u0001\u0000¢\u0006\u0004\b\t\u00101R\u0014\u0010\f\u001a\u00020\u00128'X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u00102R\u0014\u0010\t\u001a\u00020\u00138'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u00103R\u0014\u0010\u0011\u001a\u00020\u00138'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u00103R\u0014\u0010\u000f\u001a\u00020\u00138'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u00103R\u0014\u0010\u0014\u001a\u00020\u00068'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u00104R\u0014\u0010\u001a\u001a\u00020\u00138'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u00103R\u0014\u0010\u001b\u001a\u00020\u00138'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u00103R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e058'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u00106R\u0014\u0010\u001c\u001a\u00020\u00138'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u00103\u0082\u0001\u00017ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/text/Paragraph;", "", "Landroidx/compose/ui/text/TextRange;", "p0", "", "p1", "", "p2", "", "ColorUtilsCompanion", "(J[FI)V", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "IsEnabledMessageCompanion", "(I)Landroidx/compose/ui/text/style/ResolvedTextDirection;", "Landroidx/compose/ui/geometry/Rect;", "ColorUtils", "(I)Landroidx/compose/ui/geometry/Rect;", "FlutterError", "", "", "IsEnabledMessage", "(IZ)F", "(I)F", "(IZ)I", "(I)I", "(F)I", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "WakelockPlusApi", "ToggleMessage", "Landroidx/compose/ui/geometry/Offset;", "(J)I", "Messages_gKt", "Landroidx/compose/ui/graphics/Path;", "(II)Landroidx/compose/ui/graphics/Path;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "(I)J", "Landroidx/compose/ui/graphics/Canvas;", "Landroidx/compose/ui/graphics/Brush;", "Landroidx/compose/ui/graphics/Shadow;", "p3", "Landroidx/compose/ui/text/style/TextDecoration;", "p4", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "p5", "Landroidx/compose/ui/graphics/BlendMode;", "p6", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "()Z", "()F", "()I", "", "()Ljava/util/List;", "Landroidx/compose/ui/text/AndroidParagraph;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Paragraph {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    int ColorUtils();

    Rect ColorUtils(int p0);

    float ColorUtilsCompanion();

    float ColorUtilsCompanion(int p0);

    void ColorUtilsCompanion(long p0, float[] p1, int p2);

    void ColorUtilsCompanion(Canvas p0, long p1, Shadow p2, TextDecoration p3, DrawStyle p4, int p5);

    float FlutterError();

    Rect FlutterError(int p0);

    Path FlutterError(int p0, int p1);

    float IsEnabledMessage();

    float IsEnabledMessage(int p0, boolean p1);

    int IsEnabledMessage(int p0);

    int IsEnabledMessageCompanion(float p0);

    int IsEnabledMessageCompanion(int p0, boolean p1);

    int IsEnabledMessageCompanion(long p0);

    ResolvedTextDirection IsEnabledMessageCompanion(int p0);

    void IsEnabledMessageCompanion(Canvas p0, Brush p1, float p2, Shadow p3, TextDecoration p4, DrawStyle p5, int p6);

    boolean IsEnabledMessageCompanion();

    ResolvedTextDirection Messages_gKt(int p0);

    float ToggleMessage();

    float ToggleMessage(int p0);

    float ToggleMessageCompanion();

    float ToggleMessageCompanion(int p0);

    int WakelockPlusApi(int p0);

    List<Rect> WakelockPlusApi();

    float WakelockPlusApiCompanion();

    float WakelockPlusApiCompanion(int p0);

    long WakelockPlusApiCompanionExternalSyntheticLambda0(int p0);

    /* JADX INFO: renamed from: androidx.compose.ui.text.Paragraph$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ void FlutterError(Paragraph paragraph, Canvas canvas, Brush brush, float f, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
            DrawScope.Companion companion = DrawScope.IsEnabledMessage;
            paragraph.IsEnabledMessageCompanion(canvas, brush, f, shadow, textDecoration, drawStyle, DrawScope.Companion.ColorUtilsCompanion());
        }

        public static /* synthetic */ void IsEnabledMessage(Paragraph paragraph, Canvas canvas, long j, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
            DrawScope.Companion companion = DrawScope.IsEnabledMessage;
            paragraph.ColorUtilsCompanion(canvas, j, shadow, textDecoration, drawStyle, DrawScope.Companion.ColorUtilsCompanion());
        }
    }
}
