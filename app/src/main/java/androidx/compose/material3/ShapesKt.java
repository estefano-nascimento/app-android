package androidx.compose.material3;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0013\u0010\u0005\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0002\" \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\u0001\u0010\t\"\u0018\u0010\u0001\u001a\u00020\u000b*\u00020\n8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/foundation/shape/CornerBasedShape;", "IsEnabledMessage", "(Landroidx/compose/foundation/shape/CornerBasedShape;)Landroidx/compose/foundation/shape/CornerBasedShape;", "FlutterError", "IsEnabledMessageCompanion", "ColorUtils", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material3/Shapes;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "Landroidx/compose/ui/graphics/Shape;", "ColorUtilsCompanion", "(Landroidx/compose/material3/tokens/ShapeKeyTokens;Landroidx/compose/runtime/Composer;)Landroidx/compose/ui/graphics/Shape;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ShapesKt {
    private static final ProvidableCompositionLocal<Shapes> FlutterError = CompositionLocalKt.IsEnabledMessage(new Function0<Shapes>() { // from class: androidx.compose.material3.ShapesKt$LocalShapes$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Shapes invoke() {
            return new Shapes(null, null, null, null, null, 31, null);
        }
    });

    public static final CornerBasedShape ColorUtils(CornerBasedShape cornerBasedShape) {
        return CornerBasedShape.IsEnabledMessage(cornerBasedShape, null, null, CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), 3);
    }

    public static final CornerBasedShape IsEnabledMessage(CornerBasedShape cornerBasedShape) {
        return CornerBasedShape.IsEnabledMessage(cornerBasedShape, CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), null, null, 12);
    }

    public static final CornerBasedShape IsEnabledMessageCompanion(CornerBasedShape cornerBasedShape) {
        return CornerBasedShape.IsEnabledMessage(cornerBasedShape, null, CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), null, 9);
    }

    public static final CornerBasedShape FlutterError(CornerBasedShape cornerBasedShape) {
        return CornerBasedShape.IsEnabledMessage(cornerBasedShape, CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), null, null, CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), 6);
    }

    public static final Shape ColorUtilsCompanion(ShapeKeyTokens shapeKeyTokens, Composer composer) {
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        Shapes shapesColorUtils = MaterialTheme.ColorUtils(composer);
        switch (WhenMappings.$EnumSwitchMapping$0[shapeKeyTokens.ordinal()]) {
            case 1:
                return shapesColorUtils.getFlutterError();
            case 2:
                return CornerBasedShape.IsEnabledMessage(shapesColorUtils.getFlutterError(), null, null, CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), 3);
            case 3:
                return shapesColorUtils.getIsEnabledMessage();
            case 4:
                return CornerBasedShape.IsEnabledMessage(shapesColorUtils.getIsEnabledMessage(), null, null, CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), 3);
            case 5:
                return RoundedCornerShapeKt.ColorUtils();
            case 6:
                return shapesColorUtils.getColorUtilsCompanion();
            case 7:
                return CornerBasedShape.IsEnabledMessage(shapesColorUtils.getColorUtilsCompanion(), CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), null, null, CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), 6);
            case 8:
                return CornerBasedShape.IsEnabledMessage(shapesColorUtils.getColorUtilsCompanion(), null, null, CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), CornerSizeKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), 3);
            case 9:
                return shapesColorUtils.getColorUtils();
            case 10:
                return RectangleShapeKt.ColorUtilsCompanion();
            case 11:
                return shapesColorUtils.getIsEnabledMessageCompanion();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShapeKeyTokens.values().length];
            try {
                iArr[ShapeKeyTokens.CornerExtraLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShapeKeyTokens.CornerExtraLargeTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShapeKeyTokens.CornerExtraSmall.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ShapeKeyTokens.CornerExtraSmallTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ShapeKeyTokens.CornerFull.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ShapeKeyTokens.CornerLarge.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ShapeKeyTokens.CornerLargeEnd.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ShapeKeyTokens.CornerLargeTop.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ShapeKeyTokens.CornerMedium.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ShapeKeyTokens.CornerNone.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ShapeKeyTokens.CornerSmall.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ProvidableCompositionLocal<Shapes> IsEnabledMessage() {
        return FlutterError;
    }
}
