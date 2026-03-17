package androidx.compose.ui.graphics;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.platform.InspectableValueKt;
import com.appsamurai.storyly.exoplayer2.common.C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a*\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", "p0", "IsEnabledMessage", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class GraphicsLayerModifierKt {
    public static /* synthetic */ Modifier FlutterError(Modifier modifier, float f, float f2, float f3, float f4, float f5, float f6, float f7, long j, Shape shape, boolean z, long j2, long j3, int i, int i2) {
        long jColorUtils;
        int iColorUtilsCompanion;
        float f8 = (i2 & 1) != 0 ? 1.0f : f;
        float f9 = (i2 & 2) != 0 ? 1.0f : f2;
        float f10 = (i2 & 4) != 0 ? 1.0f : f3;
        float f11 = (i2 & 16) != 0 ? 0.0f : f4;
        float f12 = (i2 & 32) != 0 ? 0.0f : f5;
        float f13 = (i2 & 256) != 0 ? 0.0f : f6;
        float f14 = (i2 & 512) != 0 ? 8.0f : f7;
        if ((i2 & 1024) != 0) {
            TransformOrigin.Companion companion = TransformOrigin.INSTANCE;
            jColorUtils = TransformOrigin.Companion.ColorUtils();
        } else {
            jColorUtils = j;
        }
        Shape shapeColorUtilsCompanion = (i2 & 2048) != 0 ? RectangleShapeKt.ColorUtilsCompanion() : shape;
        boolean z2 = (i2 & 4096) != 0 ? false : z;
        long jFlutterError = (i2 & 16384) != 0 ? GraphicsLayerScopeKt.FlutterError() : j2;
        long jFlutterError2 = (32768 & i2) != 0 ? GraphicsLayerScopeKt.FlutterError() : j3;
        if ((i2 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            CompositingStrategy.Companion companion2 = CompositingStrategy.INSTANCE;
            iColorUtilsCompanion = CompositingStrategy.Companion.ColorUtilsCompanion();
        } else {
            iColorUtilsCompanion = i;
        }
        return modifier.FlutterError(new GraphicsLayerElement(f8, f9, f10, 0.0f, f11, f12, 0.0f, 0.0f, f13, f14, jColorUtils, shapeColorUtilsCompanion, z2, null, jFlutterError, jFlutterError2, iColorUtilsCompanion, null));
    }

    public static final Modifier IsEnabledMessage(Modifier modifier, Function1<? super GraphicsLayerScope, Unit> function1) {
        return modifier.FlutterError(new BlockGraphicsLayerElement(function1));
    }

    public static final Modifier IsEnabledMessageCompanion(Modifier modifier) {
        return InspectableValueKt.ColorUtils() ? modifier.FlutterError(FlutterError(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, 0L, 0L, 0, 131071)) : modifier;
    }
}
