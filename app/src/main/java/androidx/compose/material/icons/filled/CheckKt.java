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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0006\u001a\u00020\u0000*\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/ImageVector;", "FlutterError", "Landroidx/compose/ui/graphics/vector/ImageVector;", "IsEnabledMessageCompanion", "Landroidx/compose/material/icons/Icons$Filled;", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "ColorUtils"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CheckKt {
    private static ImageVector FlutterError;

    public static final ImageVector FlutterError() {
        ImageVector imageVector = FlutterError;
        if (imageVector != null) {
            Intrinsics.checkNotNull(imageVector);
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Filled.Check", Dp.FlutterError(24.0f), Dp.FlutterError(24.0f), 24.0f, 24.0f, 0L, 0, false, 96, null);
        int iColorUtils = VectorKt.ColorUtils();
        Color.Companion companion = Color.INSTANCE;
        SolidColor solidColor = new SolidColor(Color.Companion.IsEnabledMessageCompanion(), null);
        StrokeCap.Companion companion2 = StrokeCap.INSTANCE;
        int iIsEnabledMessageCompanion = StrokeCap.Companion.IsEnabledMessageCompanion();
        StrokeJoin.Companion companion3 = StrokeJoin.INSTANCE;
        int iFlutterError = StrokeJoin.Companion.FlutterError();
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.MoveTo(9.0f, 16.17f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.LineTo(4.83f, 12.0f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeLineTo(-1.42f, 1.41f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.LineTo(9.0f, 19.0f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.LineTo(21.0f, 7.0f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeLineTo(-1.41f, -1.41f));
        pathBuilder.IsEnabledMessageCompanion.add(PathNode.Close.INSTANCE);
        ImageVector imageVectorIsEnabledMessageCompanion = builder.IsEnabledMessage(pathBuilder.IsEnabledMessageCompanion, iColorUtils, "", solidColor, 1.0f, null, 1.0f, 1.0f, iIsEnabledMessageCompanion, iFlutterError, 1.0f, 0.0f, 1.0f, 0.0f).IsEnabledMessageCompanion();
        FlutterError = imageVectorIsEnabledMessageCompanion;
        Intrinsics.checkNotNull(imageVectorIsEnabledMessageCompanion);
        return imageVectorIsEnabledMessageCompanion;
    }
}
