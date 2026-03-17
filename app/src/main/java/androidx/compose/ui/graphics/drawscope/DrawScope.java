package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.ktor.http.ContentDisposition;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@DrawScopeMarker
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\bg\u0018\u0000 n2\u00020\u0001:\u0001nJp\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b\"\u0010#Jp\u0010\u0011\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b&\u0010'JX\u0010(\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010)\u001a\u00020\u00162\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b*\u0010+JX\u0010(\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010)\u001a\u00020\u00162\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b,\u0010-JN\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u0002002\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b1\u00102Jl\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u0002002\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u0002042\b\b\u0002\u00108\u001a\u0002062\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H'ø\u0001\u0000¢\u0006\u0004\b9\u0010:Jv\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u0002002\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u0002042\b\b\u0002\u00108\u001a\u0002062\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010;\u001a\u00020<H\u0016ø\u0001\u0000¢\u0006\u0004\b=\u0010>Jj\u0010?\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u00032\b\b\u0002\u0010B\u001a\u00020\u00162\b\b\u0002\u0010C\u001a\u00020D2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010F2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bG\u0010HJj\u0010?\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%2\u0006\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u00032\b\b\u0002\u0010B\u001a\u00020\u00162\b\b\u0002\u0010C\u001a\u00020D2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010F2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bI\u0010JJX\u0010K\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bL\u0010MJX\u0010K\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bN\u0010OJL\u0010P\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020R2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bS\u0010TJL\u0010P\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020R2\u0006\u0010$\u001a\u00020%2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bU\u0010VJp\u0010W\u001a\u00020\u00122\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00030Y2\u0006\u0010Z\u001a\u00020[2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010B\u001a\u00020\u00162\b\b\u0002\u0010C\u001a\u00020D2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010F2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b\\\u0010]Jp\u0010W\u001a\u00020\u00122\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00030Y2\u0006\u0010Z\u001a\u00020[2\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010B\u001a\u00020\u00162\b\b\u0002\u0010C\u001a\u00020D2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010F2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b^\u0010_JX\u0010`\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\ba\u0010MJX\u0010`\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bb\u0010OJb\u0010c\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010d\u001a\u00020e2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bf\u0010gJb\u0010c\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010d\u001a\u00020e2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bh\u0010iJ\u001e\u0010j\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010k\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\bl\u0010mR\u001a\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0005ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006oÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/unit/Density;", TtmlNode.CENTER, "Landroidx/compose/ui/geometry/Offset;", "getCenter-F1C5BW0", "()J", "drawContext", "Landroidx/compose/ui/graphics/drawscope/DrawContext;", "getDrawContext", "()Landroidx/compose/ui/graphics/drawscope/DrawContext;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", ContentDisposition.Parameters.Size, "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "drawArc", "", "brush", "Landroidx/compose/ui/graphics/Brush;", "startAngle", "", "sweepAngle", "useCenter", "", "topLeft", "alpha", "style", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "drawArc-illE91I", "(Landroidx/compose/ui/graphics/Brush;FFZJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "drawArc-yD3GUKo", "(JFFZJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawCircle", "radius", "drawCircle-V9BoPsw", "(Landroidx/compose/ui/graphics/Brush;FJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawCircle-VaOC9Bg", "(JFJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawImage", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "drawImage-gbVJVH8", "(Landroidx/compose/ui/graphics/ImageBitmap;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "srcOffset", "Landroidx/compose/ui/unit/IntOffset;", "srcSize", "Landroidx/compose/ui/unit/IntSize;", "dstOffset", "dstSize", "drawImage-9jGpkUE", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "filterQuality", "Landroidx/compose/ui/graphics/FilterQuality;", "drawImage-AZ2fEMs", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;II)V", "drawLine", "start", TtmlNode.END, "strokeWidth", "cap", "Landroidx/compose/ui/graphics/StrokeCap;", "pathEffect", "Landroidx/compose/ui/graphics/PathEffect;", "drawLine-1RTmtNc", "(Landroidx/compose/ui/graphics/Brush;JJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawLine-NGM6Ib0", "(JJJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawOval", "drawOval-AsUm42w", "(Landroidx/compose/ui/graphics/Brush;JJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawOval-n-J9OG0", "(JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawPath", "path", "Landroidx/compose/ui/graphics/Path;", "drawPath-GBMwjPU", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawPath-LG529CI", "(Landroidx/compose/ui/graphics/Path;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawPoints", "points", "", "pointMode", "Landroidx/compose/ui/graphics/PointMode;", "drawPoints-Gsft0Ws", "(Ljava/util/List;ILandroidx/compose/ui/graphics/Brush;FILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawPoints-F8ZwMP8", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawRect", "drawRect-AsUm42w", "drawRect-n-J9OG0", "drawRoundRect", "cornerRadius", "Landroidx/compose/ui/geometry/CornerRadius;", "drawRoundRect-ZuiqVtQ", "(Landroidx/compose/ui/graphics/Brush;JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawRoundRect-u-Aw5IA", "(JJJJLandroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "offsetSize", "offset", "offsetSize-PENXr5M", "(JJ)J", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface DrawScope extends Density {
    public static final Companion IsEnabledMessage = Companion.ColorUtilsCompanion;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void ColorUtils(long j, float f, float f2, boolean z, long j2, long j3, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    void ColorUtils(long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    void ColorUtils(Brush brush, long j, long j2, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    void ColorUtils(Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    void ColorUtils(Path path, Brush brush, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    void ColorUtils(List<Offset> list, int i, long j, float f, int i2, PathEffect pathEffect, float f2, ColorFilter colorFilter, int i3);

    void ColorUtilsCompanion(ImageBitmap imageBitmap, long j, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    void FlutterError(Path path, long j, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    long IsEnabledMessage();

    void IsEnabledMessage(ImageBitmap imageBitmap, long j, long j2, long j3, long j4, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    DrawContext getFlutterError();

    void IsEnabledMessageCompanion(long j, float f, long j2, float f2, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    void IsEnabledMessageCompanion(long j, long j2, long j3, float f, int i, PathEffect pathEffect, float f2, ColorFilter colorFilter, int i2);

    void IsEnabledMessageCompanion(long j, long j2, long j3, long j4, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i);

    void IsEnabledMessageCompanion(Brush brush, long j, long j2, float f, int i, PathEffect pathEffect, float f2, ColorFilter colorFilter, int i2);

    LayoutDirection ToggleMessage();

    long ToggleMessageCompanion();

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.drawscope.DrawScope$-CC */
    public final /* synthetic */ class CC {
        public static long ColorUtils(DrawScope drawScope) {
            return SizeKt.IsEnabledMessageCompanion(drawScope.getFlutterError().ColorUtils());
        }

        public static long IsEnabledMessageCompanion(DrawScope drawScope) {
            return drawScope.getFlutterError().ColorUtils();
        }

        public static /* synthetic */ void FlutterError(DrawScope drawScope, Brush brush, long j, long j2, float f, int i, float f2, int i2, int i3) {
            int iColorUtilsCompanion;
            int iColorUtilsCompanion2;
            float f3 = (i3 & 8) != 0 ? 0.0f : f;
            if ((i3 & 16) != 0) {
                Stroke.Companion companion = Stroke.INSTANCE;
                iColorUtilsCompanion = Stroke.Companion.ColorUtilsCompanion();
            } else {
                iColorUtilsCompanion = i;
            }
            float f4 = (i3 & 64) != 0 ? 1.0f : f2;
            if ((i3 & 256) != 0) {
                Companion companion2 = DrawScope.IsEnabledMessage;
                iColorUtilsCompanion2 = Companion.ColorUtilsCompanion();
            } else {
                iColorUtilsCompanion2 = i2;
            }
            drawScope.IsEnabledMessageCompanion(brush, j, j2, f3, iColorUtilsCompanion, (PathEffect) null, f4, (ColorFilter) null, iColorUtilsCompanion2);
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(DrawScope drawScope, long j, long j2, long j3, float f, int i, float f2, int i2, int i3) {
            int iColorUtilsCompanion;
            int iColorUtilsCompanion2;
            float f3 = (i3 & 8) != 0 ? 0.0f : f;
            if ((i3 & 16) != 0) {
                Stroke.Companion companion = Stroke.INSTANCE;
                iColorUtilsCompanion = Stroke.Companion.ColorUtilsCompanion();
            } else {
                iColorUtilsCompanion = i;
            }
            float f4 = (i3 & 64) != 0 ? 1.0f : f2;
            if ((i3 & 256) != 0) {
                Companion companion2 = DrawScope.IsEnabledMessage;
                iColorUtilsCompanion2 = Companion.ColorUtilsCompanion();
            } else {
                iColorUtilsCompanion2 = i2;
            }
            drawScope.IsEnabledMessageCompanion(j, j2, j3, f3, iColorUtilsCompanion, (PathEffect) null, f4, (ColorFilter) null, iColorUtilsCompanion2);
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(DrawScope drawScope, Brush brush, long j, long j2, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2) {
            long jIsEnabledMessageCompanion;
            long jColorUtils;
            int iColorUtilsCompanion;
            if ((i2 & 2) != 0) {
                Offset.Companion companion = Offset.ColorUtilsCompanion;
                jIsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
            } else {
                jIsEnabledMessageCompanion = j;
            }
            if ((i2 & 4) != 0) {
                long jToggleMessageCompanion = drawScope.ToggleMessageCompanion();
                jColorUtils = SizeKt.ColorUtils(Size.IsEnabledMessage(jToggleMessageCompanion) - Offset.ToggleMessage(jIsEnabledMessageCompanion), Size.FlutterError(jToggleMessageCompanion) - Offset.Messages_gKt(jIsEnabledMessageCompanion));
            } else {
                jColorUtils = j2;
            }
            float f2 = (i2 & 8) != 0 ? 1.0f : f;
            DrawStyle drawStyle2 = (i2 & 16) != 0 ? Fill.INSTANCE : drawStyle;
            ColorFilter colorFilter2 = (i2 & 32) != 0 ? null : colorFilter;
            if ((i2 & 64) != 0) {
                Companion companion2 = DrawScope.IsEnabledMessage;
                iColorUtilsCompanion = Companion.ColorUtilsCompanion();
            } else {
                iColorUtilsCompanion = i;
            }
            drawScope.ColorUtils(brush, jIsEnabledMessageCompanion, jColorUtils, f2, drawStyle2, colorFilter2, iColorUtilsCompanion);
        }

        public static /* synthetic */ void FlutterError(DrawScope drawScope, long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2) {
            long jIsEnabledMessageCompanion;
            long jColorUtils;
            int iColorUtilsCompanion;
            if ((i2 & 2) != 0) {
                Offset.Companion companion = Offset.ColorUtilsCompanion;
                jIsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
            } else {
                jIsEnabledMessageCompanion = j2;
            }
            if ((i2 & 4) != 0) {
                long jToggleMessageCompanion = drawScope.ToggleMessageCompanion();
                jColorUtils = SizeKt.ColorUtils(Size.IsEnabledMessage(jToggleMessageCompanion) - Offset.ToggleMessage(jIsEnabledMessageCompanion), Size.FlutterError(jToggleMessageCompanion) - Offset.Messages_gKt(jIsEnabledMessageCompanion));
            } else {
                jColorUtils = j3;
            }
            float f2 = (i2 & 8) != 0 ? 1.0f : f;
            DrawStyle drawStyle2 = (i2 & 16) != 0 ? Fill.INSTANCE : drawStyle;
            ColorFilter colorFilter2 = (i2 & 32) != 0 ? null : colorFilter;
            if ((i2 & 64) != 0) {
                Companion companion2 = DrawScope.IsEnabledMessage;
                iColorUtilsCompanion = Companion.ColorUtilsCompanion();
            } else {
                iColorUtilsCompanion = i;
            }
            drawScope.ColorUtils(j, jIsEnabledMessageCompanion, jColorUtils, f2, drawStyle2, colorFilter2, iColorUtilsCompanion);
        }

        public static /* synthetic */ void FlutterError(DrawScope drawScope, ImageBitmap imageBitmap, ColorFilter colorFilter) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            long jIsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
            Fill fill = Fill.INSTANCE;
            Companion companion2 = DrawScope.IsEnabledMessage;
            drawScope.ColorUtilsCompanion(imageBitmap, jIsEnabledMessageCompanion, 1.0f, fill, colorFilter, Companion.ColorUtilsCompanion());
        }

        public static /* synthetic */ void ColorUtils(DrawScope drawScope, ImageBitmap imageBitmap, long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2, int i3) {
            long jFlutterError;
            long jFlutterError2;
            int iColorUtilsCompanion;
            int iColorUtils;
            if ((i3 & 2) != 0) {
                IntOffset.Companion companion = IntOffset.INSTANCE;
                jFlutterError = IntOffset.Companion.FlutterError();
            } else {
                jFlutterError = j;
            }
            long jFlutterError3 = (i3 & 4) != 0 ? IntSizeKt.FlutterError(imageBitmap.IsEnabledMessageCompanion(), imageBitmap.IsEnabledMessage()) : j2;
            if ((i3 & 8) != 0) {
                IntOffset.Companion companion2 = IntOffset.INSTANCE;
                jFlutterError2 = IntOffset.Companion.FlutterError();
            } else {
                jFlutterError2 = 0;
            }
            long j4 = jFlutterError2;
            long j5 = (i3 & 16) != 0 ? jFlutterError3 : j3;
            float f2 = (i3 & 32) != 0 ? 1.0f : f;
            DrawStyle drawStyle2 = (i3 & 64) != 0 ? Fill.INSTANCE : drawStyle;
            ColorFilter colorFilter2 = (i3 & 128) != 0 ? null : colorFilter;
            if ((i3 & 256) != 0) {
                Companion companion3 = DrawScope.IsEnabledMessage;
                iColorUtilsCompanion = Companion.ColorUtilsCompanion();
            } else {
                iColorUtilsCompanion = i;
            }
            if ((i3 & 512) != 0) {
                Companion companion4 = DrawScope.IsEnabledMessage;
                iColorUtils = Companion.ColorUtils();
            } else {
                iColorUtils = i2;
            }
            drawScope.IsEnabledMessage(imageBitmap, jFlutterError, jFlutterError3, j4, j5, f2, drawStyle2, colorFilter2, iColorUtilsCompanion, iColorUtils);
        }

        public static /* synthetic */ void ColorUtils(DrawScope drawScope, Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle, int i, int i2) {
            long jIsEnabledMessageCompanion;
            long jColorUtils;
            long jIsEnabledMessage;
            int iColorUtilsCompanion;
            if ((i2 & 2) != 0) {
                Offset.Companion companion = Offset.ColorUtilsCompanion;
                jIsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
            } else {
                jIsEnabledMessageCompanion = j;
            }
            if ((i2 & 4) != 0) {
                long jToggleMessageCompanion = drawScope.ToggleMessageCompanion();
                jColorUtils = SizeKt.ColorUtils(Size.IsEnabledMessage(jToggleMessageCompanion) - Offset.ToggleMessage(jIsEnabledMessageCompanion), Size.FlutterError(jToggleMessageCompanion) - Offset.Messages_gKt(jIsEnabledMessageCompanion));
            } else {
                jColorUtils = j2;
            }
            if ((i2 & 8) != 0) {
                CornerRadius.Companion companion2 = CornerRadius.INSTANCE;
                jIsEnabledMessage = CornerRadius.Companion.IsEnabledMessage();
            } else {
                jIsEnabledMessage = j3;
            }
            float f2 = (i2 & 16) != 0 ? 1.0f : f;
            DrawStyle drawStyle2 = (i2 & 32) != 0 ? Fill.INSTANCE : drawStyle;
            if ((i2 & 128) != 0) {
                Companion companion3 = DrawScope.IsEnabledMessage;
                iColorUtilsCompanion = Companion.ColorUtilsCompanion();
            } else {
                iColorUtilsCompanion = i;
            }
            drawScope.ColorUtils(brush, jIsEnabledMessageCompanion, jColorUtils, jIsEnabledMessage, f2, drawStyle2, null, iColorUtilsCompanion);
        }

        public static /* synthetic */ void ColorUtils(DrawScope drawScope, long j, long j2, long j3, long j4, DrawStyle drawStyle, float f, int i, int i2) {
            long jIsEnabledMessageCompanion;
            long jColorUtils;
            long jIsEnabledMessage;
            int iColorUtilsCompanion;
            if ((i2 & 2) != 0) {
                Offset.Companion companion = Offset.ColorUtilsCompanion;
                jIsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
            } else {
                jIsEnabledMessageCompanion = j2;
            }
            if ((i2 & 4) != 0) {
                long jToggleMessageCompanion = drawScope.ToggleMessageCompanion();
                jColorUtils = SizeKt.ColorUtils(Size.IsEnabledMessage(jToggleMessageCompanion) - Offset.ToggleMessage(jIsEnabledMessageCompanion), Size.FlutterError(jToggleMessageCompanion) - Offset.Messages_gKt(jIsEnabledMessageCompanion));
            } else {
                jColorUtils = j3;
            }
            if ((i2 & 8) != 0) {
                CornerRadius.Companion companion2 = CornerRadius.INSTANCE;
                jIsEnabledMessage = CornerRadius.Companion.IsEnabledMessage();
            } else {
                jIsEnabledMessage = j4;
            }
            DrawStyle drawStyle2 = (i2 & 16) != 0 ? Fill.INSTANCE : drawStyle;
            float f2 = (i2 & 32) != 0 ? 1.0f : f;
            if ((i2 & 128) != 0) {
                Companion companion3 = DrawScope.IsEnabledMessage;
                iColorUtilsCompanion = Companion.ColorUtilsCompanion();
            } else {
                iColorUtilsCompanion = i;
            }
            drawScope.IsEnabledMessageCompanion(j, jIsEnabledMessageCompanion, jColorUtils, jIsEnabledMessage, drawStyle2, f2, null, iColorUtilsCompanion);
        }

        public static /* synthetic */ void FlutterError(DrawScope drawScope, long j, float f, long j2, float f2, DrawStyle drawStyle, int i, int i2) {
            int iColorUtilsCompanion;
            float fColorUtilsCompanion = (i2 & 2) != 0 ? Size.ColorUtilsCompanion(drawScope.ToggleMessageCompanion()) / 2.0f : f;
            long jIsEnabledMessage = (i2 & 4) != 0 ? drawScope.IsEnabledMessage() : j2;
            float f3 = (i2 & 8) != 0 ? 1.0f : f2;
            DrawStyle drawStyle2 = (i2 & 16) != 0 ? Fill.INSTANCE : drawStyle;
            if ((i2 & 64) != 0) {
                Companion companion = DrawScope.IsEnabledMessage;
                iColorUtilsCompanion = Companion.ColorUtilsCompanion();
            } else {
                iColorUtilsCompanion = i;
            }
            drawScope.IsEnabledMessageCompanion(j, fColorUtilsCompanion, jIsEnabledMessage, f3, drawStyle2, null, iColorUtilsCompanion);
        }

        public static /* synthetic */ void ColorUtilsCompanion(DrawScope drawScope, long j, float f, float f2, long j2, long j3, float f3, DrawStyle drawStyle, int i, int i2) {
            long jIsEnabledMessageCompanion;
            long jColorUtils;
            int iColorUtilsCompanion;
            if ((i2 & 16) != 0) {
                Offset.Companion companion = Offset.ColorUtilsCompanion;
                jIsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
            } else {
                jIsEnabledMessageCompanion = j2;
            }
            if ((i2 & 32) != 0) {
                long jToggleMessageCompanion = drawScope.ToggleMessageCompanion();
                jColorUtils = SizeKt.ColorUtils(Size.IsEnabledMessage(jToggleMessageCompanion) - Offset.ToggleMessage(jIsEnabledMessageCompanion), Size.FlutterError(jToggleMessageCompanion) - Offset.Messages_gKt(jIsEnabledMessageCompanion));
            } else {
                jColorUtils = j3;
            }
            float f4 = (i2 & 64) != 0 ? 1.0f : f3;
            DrawStyle drawStyle2 = (i2 & 128) != 0 ? Fill.INSTANCE : drawStyle;
            if ((i2 & 512) != 0) {
                Companion companion2 = DrawScope.IsEnabledMessage;
                iColorUtilsCompanion = Companion.ColorUtilsCompanion();
            } else {
                iColorUtilsCompanion = i;
            }
            drawScope.ColorUtils(j, f, f2, false, jIsEnabledMessageCompanion, jColorUtils, f4, drawStyle2, null, iColorUtilsCompanion);
        }

        public static /* synthetic */ void ColorUtils(DrawScope drawScope, Path path, long j, float f, DrawStyle drawStyle, int i, int i2) {
            if ((i2 & 4) != 0) {
                f = 1.0f;
            }
            float f2 = f;
            if ((i2 & 8) != 0) {
                drawStyle = Fill.INSTANCE;
            }
            DrawStyle drawStyle2 = drawStyle;
            if ((i2 & 32) != 0) {
                Companion companion = DrawScope.IsEnabledMessage;
                i = Companion.ColorUtilsCompanion();
            }
            drawScope.FlutterError(path, j, f2, drawStyle2, null, i);
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(DrawScope drawScope, Path path, Brush brush, float f, DrawStyle drawStyle, int i, int i2) {
            if ((i2 & 4) != 0) {
                f = 1.0f;
            }
            float f2 = f;
            if ((i2 & 8) != 0) {
                drawStyle = Fill.INSTANCE;
            }
            DrawStyle drawStyle2 = drawStyle;
            if ((i2 & 32) != 0) {
                Companion companion = DrawScope.IsEnabledMessage;
                i = Companion.ColorUtilsCompanion();
            }
            drawScope.ColorUtils(path, brush, f2, drawStyle2, null, i);
        }

        public static /* synthetic */ void ColorUtilsCompanion(DrawScope drawScope, List list, int i, long j, float f, int i2) {
            Companion companion = DrawScope.IsEnabledMessage;
            drawScope.ColorUtils(list, i, j, f, i2, null, 1.0f, null, Companion.ColorUtilsCompanion());
        }

        static {
            Companion companion = DrawScope.IsEnabledMessage;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\f\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/BlendMode;", "FlutterError", "I", "ColorUtilsCompanion", "()I", "Landroidx/compose/ui/graphics/FilterQuality;", "IsEnabledMessageCompanion", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtilsCompanion = new Companion();
        private static final int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private static final int IsEnabledMessage;

        private Companion() {
        }

        static {
            BlendMode.Companion companion = BlendMode.INSTANCE;
            FlutterError = BlendMode.Companion.ICustomTabsServiceStub();
            FilterQuality.Companion companion2 = FilterQuality.INSTANCE;
            IsEnabledMessage = FilterQuality.Companion.FlutterError();
        }

        public static int ColorUtils() {
            return IsEnabledMessage;
        }

        public static int ColorUtilsCompanion() {
            return FlutterError;
        }
    }
}
