package androidx.compose.material.icons.automirrored.filled;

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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0006\u001a\u00020\u0000*\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/ImageVector;", "IsEnabledMessage", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ColorUtilsCompanion", "Landroidx/compose/material/icons/Icons$AutoMirrored$Filled;", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "IsEnabledMessageCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KeyboardArrowLeftKt {
    private static ImageVector IsEnabledMessage;

    public static final ImageVector ColorUtilsCompanion() {
        ImageVector imageVector = IsEnabledMessage;
        if (imageVector != null) {
            Intrinsics.checkNotNull(imageVector);
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("AutoMirrored.Filled.KeyboardArrowLeft", Dp.FlutterError(24.0f), Dp.FlutterError(24.0f), 24.0f, 24.0f, 0L, 0, true, 96, null);
        int iColorUtils = VectorKt.ColorUtils();
        Color.Companion companion = Color.INSTANCE;
        SolidColor solidColor = new SolidColor(Color.Companion.IsEnabledMessageCompanion(), null);
        StrokeCap.Companion companion2 = StrokeCap.INSTANCE;
        int iIsEnabledMessageCompanion = StrokeCap.Companion.IsEnabledMessageCompanion();
        StrokeJoin.Companion companion3 = StrokeJoin.INSTANCE;
        int iFlutterError = StrokeJoin.Companion.FlutterError();
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.MoveTo(15.41f, 16.59f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.LineTo(10.83f, 12.0f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeLineTo(4.58f, -4.59f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.LineTo(14.0f, 6.0f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeLineTo(-6.0f, 6.0f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeLineTo(6.0f, 6.0f));
        pathBuilder.IsEnabledMessageCompanion.add(new PathNode.RelativeLineTo(1.41f, -1.41f));
        pathBuilder.IsEnabledMessageCompanion.add(PathNode.Close.INSTANCE);
        ImageVector imageVectorIsEnabledMessageCompanion = builder.IsEnabledMessage(pathBuilder.IsEnabledMessageCompanion, iColorUtils, "", solidColor, 1.0f, null, 1.0f, 1.0f, iIsEnabledMessageCompanion, iFlutterError, 1.0f, 0.0f, 1.0f, 0.0f).IsEnabledMessageCompanion();
        IsEnabledMessage = imageVectorIsEnabledMessageCompanion;
        Intrinsics.checkNotNull(imageVectorIsEnabledMessageCompanion);
        return imageVectorIsEnabledMessageCompanion;
    }
}
