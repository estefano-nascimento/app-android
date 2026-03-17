package androidx.compose.foundation;

import androidx.compose.ui.draw.CacheDrawModifierNode;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u000b\u001a\u00020\u00048\u0007@GX\u0086\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0016\u0010\u000e\u001a\u00020\u00068\u0007@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0013\u001a\u00020\u00028\u0007@GX\u0086\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/BorderModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/unit/Dp;", "p0", "Landroidx/compose/ui/graphics/Brush;", "p1", "Landroidx/compose/ui/graphics/Shape;", "p2", "<init>", "(FLandroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/BorderCache;", "IsEnabledMessage", "Landroidx/compose/foundation/BorderCache;", "ColorUtils", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/Brush;", "Landroidx/compose/ui/draw/CacheDrawModifierNode;", "Landroidx/compose/ui/draw/CacheDrawModifierNode;", "IsEnabledMessageCompanion", "FlutterError", "Landroidx/compose/ui/graphics/Shape;", CoreConstants.Wrapper.Type.FLUTTER}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BorderModifierNode extends DelegatingNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final CacheDrawModifierNode IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Brush IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Shape ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private BorderCache ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    float FlutterError;

    private BorderModifierNode(float f, Brush brush, Shape shape) {
        this.FlutterError = f;
        this.IsEnabledMessage = brush;
        this.ColorUtilsCompanion = shape;
        this.IsEnabledMessageCompanion = (CacheDrawModifierNode) ColorUtils(DrawModifierKt.ColorUtils(new Function1<CacheDrawScope, DrawResult>() { // from class: androidx.compose.foundation.BorderModifierNode$drawWithCacheModifierNode$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final DrawResult invoke(CacheDrawScope cacheDrawScope) {
                if (Density.CC.IsEnabledMessageCompanion(cacheDrawScope, this.FlutterError.FlutterError) < 0.0f || Size.ColorUtilsCompanion(cacheDrawScope.IsEnabledMessage.WakelockPlusApiCompanioncodec2()) <= 0.0f) {
                    return BorderKt.FlutterError(cacheDrawScope);
                }
                float f2 = this.FlutterError.FlutterError;
                Dp.Companion companion = Dp.INSTANCE;
                float fMin = Math.min(Dp.ColorUtils(f2, Dp.Companion.FlutterError()) ? 1.0f : (float) Math.ceil(Density.CC.IsEnabledMessageCompanion(cacheDrawScope, this.FlutterError.FlutterError)), (float) Math.ceil(Size.ColorUtilsCompanion(cacheDrawScope.IsEnabledMessage.WakelockPlusApiCompanioncodec2()) / 2.0f));
                float f3 = fMin / 2.0f;
                long jColorUtils = OffsetKt.ColorUtils(f3, f3);
                long jColorUtils2 = SizeKt.ColorUtils(Size.IsEnabledMessage(cacheDrawScope.IsEnabledMessage.WakelockPlusApiCompanioncodec2()) - fMin, Size.FlutterError(cacheDrawScope.IsEnabledMessage.WakelockPlusApiCompanioncodec2()) - fMin);
                boolean z = 2.0f * fMin > Size.ColorUtilsCompanion(cacheDrawScope.IsEnabledMessage.WakelockPlusApiCompanioncodec2());
                Outline outlineIsEnabledMessageCompanion = this.FlutterError.ColorUtilsCompanion.IsEnabledMessageCompanion(cacheDrawScope.IsEnabledMessage.WakelockPlusApiCompanioncodec2(), cacheDrawScope.IsEnabledMessage.ArtificialStackFrames(), cacheDrawScope);
                if (outlineIsEnabledMessageCompanion instanceof Outline.Generic) {
                    BorderModifierNode borderModifierNode = this.FlutterError;
                    return BorderModifierNode.IsEnabledMessageCompanion(borderModifierNode, cacheDrawScope, borderModifierNode.IsEnabledMessage, (Outline.Generic) outlineIsEnabledMessageCompanion, z, fMin);
                }
                if (outlineIsEnabledMessageCompanion instanceof Outline.Rounded) {
                    BorderModifierNode borderModifierNode2 = this.FlutterError;
                    return BorderModifierNode.IsEnabledMessage(borderModifierNode2, cacheDrawScope, borderModifierNode2.IsEnabledMessage, (Outline.Rounded) outlineIsEnabledMessageCompanion, jColorUtils, jColorUtils2, z, fMin);
                }
                if (outlineIsEnabledMessageCompanion instanceof Outline.Rectangle) {
                    return BorderKt.ColorUtils(cacheDrawScope, this.FlutterError.IsEnabledMessage, jColorUtils, jColorUtils2, z, fMin);
                }
                throw new NoWhenBranchMatchedException();
            }

            {
                super(1);
            }
        }));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d9  */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, androidx.compose.ui.graphics.ImageBitmap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ androidx.compose.ui.draw.DrawResult IsEnabledMessageCompanion(androidx.compose.foundation.BorderModifierNode r33, androidx.compose.ui.draw.CacheDrawScope r34, final androidx.compose.ui.graphics.Brush r35, final androidx.compose.ui.graphics.Outline.Generic r36, boolean r37, float r38) {
        /*
            Method dump skipped, instruction units count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.BorderModifierNode.IsEnabledMessageCompanion(androidx.compose.foundation.BorderModifierNode, androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.graphics.Brush, androidx.compose.ui.graphics.Outline$Generic, boolean, float):androidx.compose.ui.draw.DrawResult");
    }

    public static final /* synthetic */ DrawResult IsEnabledMessage(BorderModifierNode borderModifierNode, CacheDrawScope cacheDrawScope, final Brush brush, Outline.Rounded rounded, final long j, final long j2, final boolean z, final float f) {
        if (RoundRectKt.ColorUtilsCompanion(rounded.getFlutterError())) {
            final long wakelockPlusApi = rounded.getFlutterError().getWakelockPlusApi();
            final float f2 = f / 2.0f;
            final Stroke stroke = new Stroke(f, 0.0f, 0, 0, null, 30, null);
            DrawResult drawResult = new DrawResult(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                    IsEnabledMessage(contentDrawScope);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(ContentDrawScope contentDrawScope) {
                    contentDrawScope.FlutterError();
                    if (z) {
                        DrawScope.CC.ColorUtils(contentDrawScope, brush, 0L, 0L, wakelockPlusApi, 0.0f, (DrawStyle) null, 0, 246);
                        return;
                    }
                    float fColorUtils = CornerRadius.ColorUtils(wakelockPlusApi);
                    float f3 = f2;
                    if (fColorUtils < f3) {
                        ContentDrawScope contentDrawScope2 = contentDrawScope;
                        float f4 = f;
                        float fIsEnabledMessage = Size.IsEnabledMessage(contentDrawScope.ToggleMessageCompanion());
                        float f5 = f;
                        float fFlutterError = Size.FlutterError(contentDrawScope.ToggleMessageCompanion());
                        float f6 = f;
                        ClipOp.Companion companion = ClipOp.INSTANCE;
                        int iIsEnabledMessage = ClipOp.Companion.IsEnabledMessage();
                        Brush brush2 = brush;
                        long j3 = wakelockPlusApi;
                        DrawContext flutterError = contentDrawScope2.getFlutterError();
                        long jColorUtils = flutterError.ColorUtils();
                        flutterError.IsEnabledMessageCompanion().IsEnabledMessage();
                        flutterError.getColorUtils().IsEnabledMessageCompanion(f4, f4, fIsEnabledMessage - f5, fFlutterError - f6, iIsEnabledMessage);
                        DrawScope.CC.ColorUtils(contentDrawScope2, brush2, 0L, 0L, j3, 0.0f, (DrawStyle) null, 0, 246);
                        flutterError.IsEnabledMessageCompanion().ColorUtilsCompanion();
                        flutterError.FlutterError(jColorUtils);
                        return;
                    }
                    Brush brush3 = brush;
                    long j4 = j;
                    long j5 = j2;
                    long j6 = wakelockPlusApi;
                    DrawScope.CC.ColorUtils(contentDrawScope, brush3, j4, j5, CornerRadiusKt.IsEnabledMessage(Math.max(0.0f, CornerRadius.ColorUtils(j6) - f3), Math.max(0.0f, CornerRadius.IsEnabledMessage(j6) - f3)), 0.0f, stroke, 0, 208);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
            cacheDrawScope.FlutterError = drawResult;
            return drawResult;
        }
        if (borderModifierNode.ColorUtils == null) {
            borderModifierNode.ColorUtils = new BorderCache(null, null, null, null, 15, null);
        }
        BorderCache borderCache = borderModifierNode.ColorUtils;
        Intrinsics.checkNotNull(borderCache);
        Path pathColorUtilsCompanion = borderCache.IsEnabledMessage;
        if (pathColorUtilsCompanion == null) {
            pathColorUtilsCompanion = AndroidPath_androidKt.ColorUtilsCompanion();
            borderCache.IsEnabledMessage = pathColorUtilsCompanion;
        }
        final Path pathIsEnabledMessage = BorderKt.IsEnabledMessage(pathColorUtilsCompanion, rounded.getFlutterError(), f, z);
        DrawResult drawResult2 = new DrawResult(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                ColorUtilsCompanion(contentDrawScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(ContentDrawScope contentDrawScope) {
                contentDrawScope.FlutterError();
                DrawScope.CC.IsEnabledMessageCompanion(contentDrawScope, pathIsEnabledMessage, brush, 0.0f, null, 0, 60);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        cacheDrawScope.FlutterError = drawResult2;
        return drawResult2;
    }

    public /* synthetic */ BorderModifierNode(float f, Brush brush, Shape shape, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, brush, shape);
    }
}
