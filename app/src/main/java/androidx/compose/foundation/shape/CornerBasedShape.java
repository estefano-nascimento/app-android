package androidx.compose.foundation.shape;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.ktor.http.ContentDisposition;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003J0\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H&J(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018JB\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/shape/CornerBasedShape;", "Landroidx/compose/ui/graphics/Shape;", "topStart", "Landroidx/compose/foundation/shape/CornerSize;", "topEnd", "bottomEnd", "bottomStart", "(Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;)V", "getBottomEnd", "()Landroidx/compose/foundation/shape/CornerSize;", "getBottomStart", "getTopEnd", "getTopStart", "copy", TtmlNode.COMBINE_ALL, "createOutline", "Landroidx/compose/ui/graphics/Outline;", ContentDisposition.Parameters.Size, "Landroidx/compose/ui/geometry/Size;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "createOutline-Pq9zytI", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Outline;", "", "createOutline-LjSzlW0", "(JFFFFLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/graphics/Outline;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CornerBasedShape implements Shape {
    private final CornerSize ColorUtils;
    private final CornerSize ColorUtilsCompanion;
    private final CornerSize FlutterError;
    private final CornerSize IsEnabledMessageCompanion;

    public abstract CornerBasedShape FlutterError(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4);

    public abstract Outline FlutterError(long j, float f, float f2, float f3, float f4, LayoutDirection layoutDirection);

    public CornerBasedShape(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
        this.ColorUtilsCompanion = cornerSize;
        this.FlutterError = cornerSize2;
        this.ColorUtils = cornerSize3;
        this.IsEnabledMessageCompanion = cornerSize4;
    }

    @Override // androidx.compose.ui.graphics.Shape
    public final Outline IsEnabledMessageCompanion(long j, LayoutDirection layoutDirection, Density density) {
        float fColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(j, density);
        float fColorUtilsCompanion2 = this.FlutterError.ColorUtilsCompanion(j, density);
        float fColorUtilsCompanion3 = this.ColorUtils.ColorUtilsCompanion(j, density);
        float fColorUtilsCompanion4 = this.IsEnabledMessageCompanion.ColorUtilsCompanion(j, density);
        float fColorUtilsCompanion5 = Size.ColorUtilsCompanion(j);
        float f = fColorUtilsCompanion + fColorUtilsCompanion4;
        if (f > fColorUtilsCompanion5) {
            float f2 = fColorUtilsCompanion5 / f;
            fColorUtilsCompanion *= f2;
            fColorUtilsCompanion4 *= f2;
        }
        float f3 = fColorUtilsCompanion4;
        float f4 = fColorUtilsCompanion2 + fColorUtilsCompanion3;
        if (f4 > fColorUtilsCompanion5) {
            float f5 = fColorUtilsCompanion5 / f4;
            fColorUtilsCompanion2 *= f5;
            fColorUtilsCompanion3 *= f5;
        }
        if (fColorUtilsCompanion < 0.0f || fColorUtilsCompanion2 < 0.0f || fColorUtilsCompanion3 < 0.0f || f3 < 0.0f) {
            StringBuilder sb = new StringBuilder("Corner size in Px can't be negative(topStart = ");
            sb.append(fColorUtilsCompanion);
            sb.append(", topEnd = ");
            sb.append(fColorUtilsCompanion2);
            sb.append(", bottomEnd = ");
            sb.append(fColorUtilsCompanion3);
            sb.append(", bottomStart = ");
            sb.append(f3);
            sb.append(")!");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        return FlutterError(j, fColorUtilsCompanion, fColorUtilsCompanion2, fColorUtilsCompanion3, f3, layoutDirection);
    }

    public static /* synthetic */ CornerBasedShape IsEnabledMessage(CornerBasedShape cornerBasedShape, CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4, int i) {
        if ((i & 1) != 0) {
            cornerSize = cornerBasedShape.ColorUtilsCompanion;
        }
        if ((i & 2) != 0) {
            cornerSize2 = cornerBasedShape.FlutterError;
        }
        if ((i & 4) != 0) {
            cornerSize3 = cornerBasedShape.ColorUtils;
        }
        if ((i & 8) != 0) {
            cornerSize4 = cornerBasedShape.IsEnabledMessageCompanion;
        }
        return cornerBasedShape.FlutterError(cornerSize, cornerSize2, cornerSize3, cornerSize4);
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final CornerSize getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final CornerSize getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final CornerSize getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final CornerSize getColorUtils() {
        return this.ColorUtils;
    }
}
