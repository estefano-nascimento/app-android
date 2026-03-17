package androidx.compose.ui.graphics;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeKind;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00122\b\u0010\u0004\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%R\u0011\u0010(\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020\u00168\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b(\u0010'R\u0011\u0010-\u001a\u00020\u00128\u0006¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010&\u001a\u00020\u00198\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b-\u0010.R\u0013\u00101\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\u0006\n\u0004\b/\u00100R\u0011\u00102\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b1\u0010'R\u0011\u00104\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b3\u0010'R\u0011\u0010/\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b2\u0010'R\u0011\u00103\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b4\u0010'R\u0011\u00106\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b5\u0010'R\u0011\u00108\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b7\u0010'R\u0011\u00105\u001a\u00020\u00108\u0006¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u00107\u001a\u00020\u00168\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b8\u0010*R\u0014\u00109\u001a\u00020\u000e8\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b6\u0010*R\u0011\u0010<\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b;\u0010'R\u0011\u0010;\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b=\u0010'\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/graphics/SimpleGraphicsLayerModifier;", "", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "p9", "Landroidx/compose/ui/graphics/TransformOrigin;", "p10", "Landroidx/compose/ui/graphics/Shape;", "p11", "", "p12", "Landroidx/compose/ui/graphics/RenderEffect;", "p13", "Landroidx/compose/ui/graphics/Color;", "p14", "p15", "Landroidx/compose/ui/graphics/CompositingStrategy;", "p16", "<init>", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/Shape;ZLandroidx/compose/ui/graphics/RenderEffect;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "IsEnabledMessageCompanion", "J", "FlutterError", "Z", "IsEnabledMessage", "I", "WakelockPlusApi", "Landroidx/compose/ui/graphics/RenderEffect;", "WakelockPlusApiCompanion", "ToggleMessage", "Messages_gKt", "ToggleMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "Landroidx/compose/ui/graphics/Shape;", "ICustomTabsCallbackDefault", "_BOUNDARY", "CoroutineDebuggingKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class GraphicsLayerElement extends ModifierNodeElement<SimpleGraphicsLayerModifier> {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final long WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final float ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final float _BOUNDARY;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtils;
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final float ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final float WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final float Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final RenderEffect WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Shape WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final float ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final float WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final float ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        SimpleGraphicsLayerModifier simpleGraphicsLayerModifier = (SimpleGraphicsLayerModifier) node;
        simpleGraphicsLayerModifier.ArtificialStackFrames = this.Messages_gKt;
        simpleGraphicsLayerModifier.WakelockPlusApiCodec = this.ArtificialStackFrames;
        simpleGraphicsLayerModifier.ColorUtilsCompanion = this.ColorUtilsCompanion;
        simpleGraphicsLayerModifier._CREATION = this._BOUNDARY;
        simpleGraphicsLayerModifier.ICustomTabsCallbackDefault = this.ICustomTabsCallbackDefault;
        simpleGraphicsLayerModifier.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.WakelockPlusApiCompanioncodec2;
        simpleGraphicsLayerModifier.ToggleMessageCompanion = this.ToggleMessage;
        simpleGraphicsLayerModifier.WakelockPlusApiCompanion = this.ToggleMessageCompanion;
        simpleGraphicsLayerModifier.Messages_gKt = this.WakelockPlusApi;
        simpleGraphicsLayerModifier.IsEnabledMessage = this.FlutterError;
        simpleGraphicsLayerModifier.CoroutineDebuggingKt = this.WakelockPlusApiCodec;
        simpleGraphicsLayerModifier.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        simpleGraphicsLayerModifier.IsEnabledMessageCompanion = this.IsEnabledMessage;
        simpleGraphicsLayerModifier.WakelockPlusApi = this.WakelockPlusApiCompanion;
        simpleGraphicsLayerModifier.ColorUtils = this.IsEnabledMessageCompanion;
        simpleGraphicsLayerModifier._BOUNDARY = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        simpleGraphicsLayerModifier.FlutterError = this.ColorUtils;
        NodeCoordinator nodeCoordinator = DelegatableNodeKt.ColorUtils(simpleGraphicsLayerModifier, NodeKind.IsEnabledMessageCompanion(2)).WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (nodeCoordinator != null) {
            nodeCoordinator.IsEnabledMessageCompanion(simpleGraphicsLayerModifier.ToggleMessage, true);
        }
    }

    private GraphicsLayerElement(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, Shape shape, boolean z, RenderEffect renderEffect, long j2, long j3, int i) {
        this.Messages_gKt = f;
        this.ArtificialStackFrames = f2;
        this.ColorUtilsCompanion = f3;
        this._BOUNDARY = f4;
        this.ICustomTabsCallbackDefault = f5;
        this.WakelockPlusApiCompanioncodec2 = f6;
        this.ToggleMessage = f7;
        this.ToggleMessageCompanion = f8;
        this.WakelockPlusApi = f9;
        this.FlutterError = f10;
        this.WakelockPlusApiCodec = j;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = shape;
        this.IsEnabledMessage = z;
        this.WakelockPlusApiCompanion = renderEffect;
        this.IsEnabledMessageCompanion = j2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j3;
        this.ColorUtils = i;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new SimpleGraphicsLayerModifier(this.Messages_gKt, this.ArtificialStackFrames, this.ColorUtilsCompanion, this._BOUNDARY, this.ICustomTabsCallbackDefault, this.WakelockPlusApiCompanioncodec2, this.ToggleMessage, this.ToggleMessageCompanion, this.WakelockPlusApi, this.FlutterError, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.IsEnabledMessage, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ColorUtils, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(Messages_gKt=");
        sb.append(this.Messages_gKt);
        sb.append(", ArtificialStackFrames=");
        sb.append(this.ArtificialStackFrames);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", _BOUNDARY=");
        sb.append(this._BOUNDARY);
        sb.append(", ICustomTabsCallbackDefault=");
        sb.append(this.ICustomTabsCallbackDefault);
        sb.append(", WakelockPlusApiCompanioncodec2=");
        sb.append(this.WakelockPlusApiCompanioncodec2);
        sb.append(", ToggleMessage=");
        sb.append(this.ToggleMessage);
        sb.append(", ToggleMessageCompanion=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", WakelockPlusApi=");
        sb.append(this.WakelockPlusApi);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", WakelockPlusApiCodec=");
        sb.append((Object) TransformOrigin.Messages_gKt(this.WakelockPlusApiCodec));
        sb.append(", WakelockPlusApiCompanionExternalSyntheticLambda1=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(this.IsEnabledMessageCompanion));
        sb.append(", WakelockPlusApiCompanionExternalSyntheticLambda0=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(this.WakelockPlusApiCompanionExternalSyntheticLambda0));
        sb.append(", ColorUtils=");
        sb.append((Object) CompositingStrategy.IsEnabledMessage(this.ColorUtils));
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.Messages_gKt);
        int iFloatToIntBits2 = Float.floatToIntBits(this.ArtificialStackFrames);
        int iFloatToIntBits3 = Float.floatToIntBits(this.ColorUtilsCompanion);
        int iFloatToIntBits4 = Float.floatToIntBits(this._BOUNDARY);
        int iFloatToIntBits5 = Float.floatToIntBits(this.ICustomTabsCallbackDefault);
        int iFloatToIntBits6 = Float.floatToIntBits(this.WakelockPlusApiCompanioncodec2);
        int iFloatToIntBits7 = Float.floatToIntBits(this.ToggleMessage);
        int iFloatToIntBits8 = Float.floatToIntBits(this.ToggleMessageCompanion);
        int iFloatToIntBits9 = Float.floatToIntBits(this.WakelockPlusApi);
        int iFloatToIntBits10 = Float.floatToIntBits(this.FlutterError);
        int iColorUtils = TransformOrigin.ColorUtils(this.WakelockPlusApiCodec);
        int iHashCode = this.WakelockPlusApiCompanionExternalSyntheticLambda1.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        RenderEffect renderEffect = this.WakelockPlusApiCompanion;
        return (((((((((((((((((((((((((((((((iFloatToIntBits * 31) + iFloatToIntBits2) * 31) + iFloatToIntBits3) * 31) + iFloatToIntBits4) * 31) + iFloatToIntBits5) * 31) + iFloatToIntBits6) * 31) + iFloatToIntBits7) * 31) + iFloatToIntBits8) * 31) + iFloatToIntBits9) * 31) + iFloatToIntBits10) * 31) + iColorUtils) * 31) + iHashCode) * 31) + iM) * 31) + (renderEffect == null ? 0 : renderEffect.hashCode())) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanionExternalSyntheticLambda0)) * 31) + CompositingStrategy.FlutterError(this.ColorUtils);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) p0;
        return Float.compare(this.Messages_gKt, graphicsLayerElement.Messages_gKt) == 0 && Float.compare(this.ArtificialStackFrames, graphicsLayerElement.ArtificialStackFrames) == 0 && Float.compare(this.ColorUtilsCompanion, graphicsLayerElement.ColorUtilsCompanion) == 0 && Float.compare(this._BOUNDARY, graphicsLayerElement._BOUNDARY) == 0 && Float.compare(this.ICustomTabsCallbackDefault, graphicsLayerElement.ICustomTabsCallbackDefault) == 0 && Float.compare(this.WakelockPlusApiCompanioncodec2, graphicsLayerElement.WakelockPlusApiCompanioncodec2) == 0 && Float.compare(this.ToggleMessage, graphicsLayerElement.ToggleMessage) == 0 && Float.compare(this.ToggleMessageCompanion, graphicsLayerElement.ToggleMessageCompanion) == 0 && Float.compare(this.WakelockPlusApi, graphicsLayerElement.WakelockPlusApi) == 0 && Float.compare(this.FlutterError, graphicsLayerElement.FlutterError) == 0 && TransformOrigin.IsEnabledMessageCompanion(this.WakelockPlusApiCodec, graphicsLayerElement.WakelockPlusApiCodec) && Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda1, graphicsLayerElement.WakelockPlusApiCompanionExternalSyntheticLambda1) && this.IsEnabledMessage == graphicsLayerElement.IsEnabledMessage && Intrinsics.areEqual(this.WakelockPlusApiCompanion, graphicsLayerElement.WakelockPlusApiCompanion) && Color.ColorUtils(this.IsEnabledMessageCompanion, graphicsLayerElement.IsEnabledMessageCompanion) && Color.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, graphicsLayerElement.WakelockPlusApiCompanionExternalSyntheticLambda0) && CompositingStrategy.FlutterError(this.ColorUtils, graphicsLayerElement.ColorUtils);
    }

    public /* synthetic */ GraphicsLayerElement(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, Shape shape, boolean z, RenderEffect renderEffect, long j2, long j3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, j, shape, z, renderEffect, j2, j3, i);
    }
}
