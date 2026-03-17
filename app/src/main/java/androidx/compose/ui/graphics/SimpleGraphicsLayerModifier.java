package androidx.compose.ui.graphics;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0093\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ&\u0010$\u001a\u00020#*\u00020 2\u0006\u0010\u0004\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b$\u0010&R\u0019\u0010*\u001a\u00020\u00168\u0007@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010$\u001a\u00020\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b'\u0010&R\u0016\u0010(\u001a\u00020\u00128\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b+\u0010,R\u0019\u0010+\u001a\u00020\u00198\u0007@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b*\u0010-R'\u00104\u001a\u0013\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.¢\u0006\u0002\b18\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u00010\u00148\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b7\u0010&R\u0016\u00107\u001a\u00020\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b8\u0010&R\u0016\u00102\u001a\u00020\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b6\u0010&R\u0016\u00109\u001a\u00020\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b9\u0010&R\u0016\u0010;\u001a\u00020\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b:\u0010&R\u0016\u0010:\u001a\u00020\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b<\u0010&R\u0016\u0010=\u001a\u00020\u00108\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010<\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0019\u0010A\u001a\u00020\u00168\u0007@\u0007X\u0087\fø\u0001\u0001¢\u0006\u0006\n\u0004\b;\u0010)R\u0019\u0010C\u001a\u00020\u000e8\u0007@\u0007X\u0087\fø\u0001\u0001¢\u0006\u0006\n\u0004\bB\u0010)R\u0016\u0010D\u001a\u00020\u00038\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\bC\u0010&R\u0016\u0010E\u001a\u00020\u00038\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\bD\u0010&\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/SimpleGraphicsLayerModifier;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "p9", "Landroidx/compose/ui/graphics/TransformOrigin;", "p10", "Landroidx/compose/ui/graphics/Shape;", "p11", "", "p12", "Landroidx/compose/ui/graphics/RenderEffect;", "p13", "Landroidx/compose/ui/graphics/Color;", "p14", "p15", "Landroidx/compose/ui/graphics/CompositingStrategy;", "p16", "<init>", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/Shape;ZLandroidx/compose/ui/graphics/RenderEffect;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "IsEnabledMessageCompanion", "J", "ColorUtils", "FlutterError", "Z", "I", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", "Messages_gKt", "Lkotlin/jvm/functions/Function1;", "ToggleMessage", "Landroidx/compose/ui/graphics/RenderEffect;", "WakelockPlusApi", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/graphics/Shape;", "h_", "()Z", "_BOUNDARY", "ICustomTabsCallback", "CoroutineDebuggingKt", "_CREATION", "ICustomTabsCallbackDefault"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SimpleGraphicsLayerModifier extends Modifier.Node implements LayoutModifierNode {
    float ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    float IsEnabledMessage;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    float _CREATION;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    long CoroutineDebuggingKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    long ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    Function1<? super GraphicsLayerScope, Unit> ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    RenderEffect WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    float Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    long _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    float ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    float WakelockPlusApiCodec;
    Shape WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    float WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    float ICustomTabsCallbackDefault;

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean h_() {
        return false;
    }

    private SimpleGraphicsLayerModifier(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, Shape shape, boolean z, RenderEffect renderEffect, long j2, long j3, int i) {
        this.ArtificialStackFrames = f;
        this.WakelockPlusApiCodec = f2;
        this.ColorUtilsCompanion = f3;
        this._CREATION = f4;
        this.ICustomTabsCallbackDefault = f5;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f6;
        this.ToggleMessageCompanion = f7;
        this.WakelockPlusApiCompanion = f8;
        this.Messages_gKt = f9;
        this.IsEnabledMessage = f10;
        this.CoroutineDebuggingKt = j;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = shape;
        this.IsEnabledMessageCompanion = z;
        this.WakelockPlusApi = renderEffect;
        this.ColorUtils = j2;
        this._BOUNDARY = j3;
        this.FlutterError = i;
        this.ToggleMessage = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$layerBlock$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(GraphicsLayerScope graphicsLayerScope) {
                FlutterError(graphicsLayerScope);
                return Unit.INSTANCE;
            }

            public final void FlutterError(GraphicsLayerScope graphicsLayerScope) {
                graphicsLayerScope.WakelockPlusApiCompanionExternalSyntheticLambda1(this.IsEnabledMessage.ArtificialStackFrames);
                graphicsLayerScope.ArtificialStackFrames(this.IsEnabledMessage.WakelockPlusApiCodec);
                graphicsLayerScope.WakelockPlusApiCompanion(this.IsEnabledMessage.ColorUtilsCompanion);
                graphicsLayerScope.WakelockPlusApiCompanioncodec2(this.IsEnabledMessage._CREATION);
                graphicsLayerScope.WakelockPlusApiCodec(this.IsEnabledMessage.ICustomTabsCallbackDefault);
                graphicsLayerScope.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0);
                graphicsLayerScope.ToggleMessage(this.IsEnabledMessage.ToggleMessageCompanion);
                graphicsLayerScope.WakelockPlusApi(this.IsEnabledMessage.WakelockPlusApiCompanion);
                graphicsLayerScope.ToggleMessageCompanion(this.IsEnabledMessage.Messages_gKt);
                graphicsLayerScope.Messages_gKt(this.IsEnabledMessage.IsEnabledMessage);
                graphicsLayerScope.ToggleMessageCompanion(this.IsEnabledMessage.CoroutineDebuggingKt);
                graphicsLayerScope.IsEnabledMessageCompanion(this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1);
                graphicsLayerScope.IsEnabledMessage(this.IsEnabledMessage.IsEnabledMessageCompanion);
                graphicsLayerScope.IsEnabledMessage(this.IsEnabledMessage.WakelockPlusApi);
                graphicsLayerScope.ToggleMessage(this.IsEnabledMessage.ColorUtils);
                graphicsLayerScope.WakelockPlusApiCompanion(this.IsEnabledMessage._BOUNDARY);
                graphicsLayerScope.IsEnabledMessageCompanion(this.IsEnabledMessage.FlutterError);
            }

            {
                super(1);
            }
        };
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(j);
        return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt, placeableColorUtilsCompanion.IsEnabledMessage, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                IsEnabledMessageCompanion(placementScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, 0, 0, this.ToggleMessage, 4);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.ArtificialStackFrames);
        sb.append(", scaleY=");
        sb.append(this.WakelockPlusApiCodec);
        sb.append(", alpha = ");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", translationX=");
        sb.append(this._CREATION);
        sb.append(", translationY=");
        sb.append(this.ICustomTabsCallbackDefault);
        sb.append(", shadowElevation=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        sb.append(", rotationX=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", rotationY=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", rotationZ=");
        sb.append(this.Messages_gKt);
        sb.append(", cameraDistance=");
        sb.append(this.IsEnabledMessage);
        sb.append(", transformOrigin=");
        sb.append((Object) TransformOrigin.Messages_gKt(this.CoroutineDebuggingKt));
        sb.append(", shape=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb.append(", clip=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", renderEffect=");
        sb.append(this.WakelockPlusApi);
        sb.append(", ambientShadowColor=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(this.ColorUtils));
        sb.append(", spotShadowColor=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(this._BOUNDARY));
        sb.append(", compositingStrategy=");
        sb.append((Object) CompositingStrategy.IsEnabledMessage(this.FlutterError));
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.ColorUtils(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.IsEnabledMessage(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    public /* synthetic */ SimpleGraphicsLayerModifier(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, Shape shape, boolean z, RenderEffect renderEffect, long j2, long j3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, j, shape, z, renderEffect, j2, j3, i);
    }
}
