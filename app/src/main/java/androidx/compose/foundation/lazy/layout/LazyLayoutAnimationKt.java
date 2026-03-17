package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\"+\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u00038\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "ColorUtilsCompanion", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/animation/core/SpringSpec;", "Landroidx/compose/ui/unit/IntOffset;", "ColorUtils", "Landroidx/compose/animation/core/SpringSpec;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutAnimationKt {
    private static final SpringSpec<IntOffset> ColorUtils;
    private static final Function1<GraphicsLayerScope, Unit> IsEnabledMessageCompanion;

    static {
        IntOffset.Companion companion = IntOffset.INSTANCE;
        ColorUtils = AnimationSpecKt.ColorUtils(0.0f, 400.0f, IntOffset.IsEnabledMessage(VisibilityThresholdsKt.FlutterError()), 1);
        IsEnabledMessageCompanion = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutAnimationKt$DefaultLayerBlock$1
            public final void IsEnabledMessage(GraphicsLayerScope graphicsLayerScope) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(GraphicsLayerScope graphicsLayerScope) {
                IsEnabledMessage(graphicsLayerScope);
                return Unit.INSTANCE;
            }
        };
    }

    public static final Function1<GraphicsLayerScope, Unit> ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }
}
