package androidx.compose.material.icons.filled;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0007\u001a\u00020\u0000*\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/graphics/vector/ImageVector;", "FlutterError", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ColorUtils", "Landroidx/compose/material/icons/Icons$Filled;", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EditKt {
    private static ImageVector FlutterError;

    public static final ImageVector IsEnabledMessageCompanion() {
        ImageVector imageVector = FlutterError;
        if (imageVector != null) {
            Intrinsics.checkNotNull(imageVector);
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Filled.Edit", Dp.FlutterError(24.0f), Dp.FlutterError(24.0f), 24.0f, 24.0f, 0L, 0, false, 96, null);
        int iColorUtils = VectorKt.ColorUtils();
        Color.Companion companion = Color.INSTANCE;
        SolidColor solidColor = new SolidColor(Color.Companion.IsEnabledMessageCompanion(), null);
        StrokeCap.Companion companion2 = StrokeCap.INSTANCE;
        int iIsEnabledMessageCompanion = StrokeCap.Companion.IsEnabledMessageCompanion();
        StrokeJoin.Companion companion3 = StrokeJoin.INSTANCE;
        int iFlutterError = StrokeJoin.Companion.FlutterError();
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.MoveTo(3.0f, 17.25f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.VerticalTo(21.0f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeHorizontalTo(3.75f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.LineTo(17.81f, 9.94f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeLineTo(-3.75f, -3.75f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.LineTo(3.0f, 17.25f));
        pathBuilder.IsEnabledMessageCompanion.add(PathNode.Close.INSTANCE);
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.MoveTo(20.71f, 7.04f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeCurveTo(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeLineTo(-2.34f, -2.34f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeCurveTo(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeLineTo(-1.83f, 1.83f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeLineTo(3.75f, 3.75f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeLineTo(1.83f, -1.83f));
        pathBuilder.IsEnabledMessageCompanion.add(PathNode.Close.INSTANCE);
        ImageVector imageVectorIsEnabledMessageCompanion = builder.IsEnabledMessage(pathBuilder.IsEnabledMessageCompanion, iColorUtils, "", solidColor, 1.0f, null, 1.0f, 1.0f, iIsEnabledMessageCompanion, iFlutterError, 1.0f, 0.0f, 1.0f, 0.0f).IsEnabledMessageCompanion();
        FlutterError = imageVectorIsEnabledMessageCompanion;
        Intrinsics.checkNotNull(imageVectorIsEnabledMessageCompanion);
        return imageVectorIsEnabledMessageCompanion;
    }
}
