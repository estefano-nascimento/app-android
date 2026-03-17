package androidx.compose.ui.draw;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.NodeKind;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B(\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0013\u0010\u0013\u001a\u00020\r*\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R'\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t8\u0007@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\u00188WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0013\u001a\u00020\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\u0019\u001a\u00020\u001d8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010#\u001a\u00020 8WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/draw/CacheDrawModifierNodeImpl;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/draw/CacheDrawModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/draw/BuildDrawCacheParams;", "Landroidx/compose/ui/draw/CacheDrawScope;", "p0", "Lkotlin/Function1;", "Landroidx/compose/ui/draw/DrawResult;", "Lkotlin/ExtensionFunctionType;", "p1", "<init>", "(Landroidx/compose/ui/draw/CacheDrawScope;Lkotlin/jvm/functions/Function1;)V", "", "FlutterError", "()V", "ColorUtilsCompanion", "j_", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessage", "Landroidx/compose/ui/draw/CacheDrawScope;", "Landroidx/compose/ui/unit/Density;", "ColorUtils", "()Landroidx/compose/ui/unit/Density;", "", "Z", "Landroidx/compose/ui/unit/LayoutDirection;", "ArtificialStackFrames", "()Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/geometry/Size;", "WakelockPlusApiCompanioncodec2", "()J", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class CacheDrawModifierNodeImpl extends Modifier.Node implements CacheDrawModifierNode, ObserverModifierNode, BuildDrawCacheParams {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Function1<? super CacheDrawScope, DrawResult> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final CacheDrawScope ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean IsEnabledMessageCompanion;

    public CacheDrawModifierNodeImpl(CacheDrawScope cacheDrawScope, Function1<? super CacheDrawScope, DrawResult> function1) {
        this.ColorUtilsCompanion = cacheDrawScope;
        this.IsEnabledMessage = function1;
        cacheDrawScope.IsEnabledMessage = this;
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final Density ColorUtils() {
        return DelegatableNodeKt.ColorUtils(this);
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final LayoutDirection ArtificialStackFrames() {
        return DelegatableNodeKt.ColorUtilsCompanion(this);
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final long WakelockPlusApiCompanioncodec2() {
        return IntSizeKt.IsEnabledMessageCompanion(DelegatableNodeKt.ColorUtils(this, NodeKind.IsEnabledMessageCompanion(128)).ToggleMessageCompanion());
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void ColorUtilsCompanion() {
        this.IsEnabledMessageCompanion = false;
        this.ColorUtilsCompanion.FlutterError = null;
        DrawModifierNodeKt.ColorUtilsCompanion(this);
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void j_() {
        this.IsEnabledMessageCompanion = false;
        this.ColorUtilsCompanion.FlutterError = null;
        DrawModifierNodeKt.ColorUtilsCompanion(this);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void IsEnabledMessageCompanion(ContentDrawScope contentDrawScope) {
        if (!this.IsEnabledMessageCompanion) {
            final CacheDrawScope cacheDrawScope = this.ColorUtilsCompanion;
            cacheDrawScope.FlutterError = null;
            ObserverModifierNodeKt.ColorUtils(this, new Function0<Unit>() { // from class: androidx.compose.ui.draw.CacheDrawModifierNodeImpl$getOrBuildCachedDrawBlock$1$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    FlutterError();
                    return Unit.INSTANCE;
                }

                public final void FlutterError() {
                    this.FlutterError.IsEnabledMessage.invoke(cacheDrawScope);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
            if (cacheDrawScope.FlutterError == null) {
                throw new IllegalStateException("DrawResult not defined, did you forget to call onDraw?".toString());
            }
            this.IsEnabledMessageCompanion = true;
        }
        DrawResult drawResult = this.ColorUtilsCompanion.FlutterError;
        Intrinsics.checkNotNull(drawResult);
        drawResult.FlutterError.invoke(contentDrawScope);
    }

    @Override // androidx.compose.ui.draw.CacheDrawModifierNode
    public final void FlutterError() {
        this.IsEnabledMessageCompanion = false;
        this.ColorUtilsCompanion.FlutterError = null;
        DrawModifierNodeKt.ColorUtilsCompanion(this);
    }
}
