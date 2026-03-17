package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0099\u0001\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012\u001b\b\u0002\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0002\b\u0006\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010\u001f\u001a\u00020\u00118\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010$\u001a\u00020\u00118\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b!\u0010#R'\u0010&\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0002\b\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010)\u001a\u00020\u00158\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0017\u0010'\u001a\u00020\t8\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b*\u0010+R%\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b)\u0010%R\u0014\u0010-\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u0010 R\u0014\u0010*\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b,\u0010#\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/MagnifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/MagnifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ExtensionFunctionType;", "p0", "p1", "Landroidx/compose/ui/unit/DpSize;", "", "p2", "", "p3", "", "p4", "p5", "Landroidx/compose/ui/unit/Dp;", "p6", "p7", "p8", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "p9", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/PlatformMagnifierFactory;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessageCompanion", "Z", "ColorUtilsCompanion", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "Lkotlin/jvm/functions/Function1;", "ColorUtils", "ToggleMessage", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "WakelockPlusApi", "ToggleMessageCompanion", "J", "Messages_gKt", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MagnifierElement extends ModifierNodeElement<MagnifierNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<DpSize, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<Density, Offset> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final float ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final PlatformMagnifierFactory WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final long ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Function1<Density, Offset> Messages_gKt;
    private final boolean WakelockPlusApiCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        MagnifierNode magnifierNode = (MagnifierNode) node;
        Function1<Density, Offset> function1 = this.Messages_gKt;
        Function1<Density, Offset> function12 = this.ColorUtils;
        float f = this.ToggleMessageCompanion;
        boolean z = this.WakelockPlusApiCompanion;
        long j = this.ToggleMessage;
        float f2 = this.IsEnabledMessageCompanion;
        float f3 = this.FlutterError;
        boolean z2 = this.ColorUtilsCompanion;
        Function1<DpSize, Unit> function13 = this.IsEnabledMessage;
        PlatformMagnifierFactory platformMagnifierFactory = this.WakelockPlusApi;
        float f4 = magnifierNode.ICustomTabsCallbackDefault;
        long j2 = magnifierNode.WakelockPlusApiCodec;
        float f5 = magnifierNode.FlutterError;
        float f6 = magnifierNode.IsEnabledMessage;
        boolean z3 = magnifierNode.IsEnabledMessageCompanion;
        PlatformMagnifierFactory platformMagnifierFactory2 = magnifierNode.WakelockPlusApiCompanion;
        magnifierNode.ArtificialStackFrames = function1;
        magnifierNode.ToggleMessage = function12;
        magnifierNode.ICustomTabsCallbackDefault = f;
        magnifierNode.WakelockPlusApiCompanionExternalSyntheticLambda0 = z;
        magnifierNode.WakelockPlusApiCodec = j;
        magnifierNode.FlutterError = f2;
        magnifierNode.IsEnabledMessage = f3;
        magnifierNode.IsEnabledMessageCompanion = z2;
        magnifierNode.ToggleMessageCompanion = function13;
        magnifierNode.WakelockPlusApiCompanion = platformMagnifierFactory;
        if (magnifierNode.Messages_gKt == null || ((f != f4 && !platformMagnifierFactory.ColorUtilsCompanion()) || !DpSize.IsEnabledMessage(j, j2) || !Dp.ColorUtils(f2, f5) || !Dp.ColorUtils(f3, f6) || z2 != z3 || !Intrinsics.areEqual(platformMagnifierFactory, platformMagnifierFactory2))) {
            magnifierNode.ColorUtils();
        }
        magnifierNode.WakelockPlusApiCompanion();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new MagnifierNode(this.Messages_gKt, this.ColorUtils, this.IsEnabledMessage, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.ToggleMessage, this.IsEnabledMessageCompanion, this.FlutterError, this.ColorUtilsCompanion, this.WakelockPlusApi, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private MagnifierElement(Function1<? super Density, Offset> function1, Function1<? super Density, Offset> function12, Function1<? super DpSize, Unit> function13, float f, boolean z, long j, float f2, float f3, boolean z2, PlatformMagnifierFactory platformMagnifierFactory) {
        this.Messages_gKt = function1;
        this.ColorUtils = function12;
        this.IsEnabledMessage = function13;
        this.ToggleMessageCompanion = f;
        this.WakelockPlusApiCompanion = z;
        this.ToggleMessage = j;
        this.IsEnabledMessageCompanion = f2;
        this.FlutterError = f3;
        this.ColorUtilsCompanion = z2;
        this.WakelockPlusApi = platformMagnifierFactory;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof MagnifierElement)) {
            return false;
        }
        MagnifierElement magnifierElement = (MagnifierElement) p0;
        return Intrinsics.areEqual(this.Messages_gKt, magnifierElement.Messages_gKt) && Intrinsics.areEqual(this.ColorUtils, magnifierElement.ColorUtils) && this.ToggleMessageCompanion == magnifierElement.ToggleMessageCompanion && this.WakelockPlusApiCompanion == magnifierElement.WakelockPlusApiCompanion && DpSize.IsEnabledMessage(this.ToggleMessage, magnifierElement.ToggleMessage) && Dp.ColorUtils(this.IsEnabledMessageCompanion, magnifierElement.IsEnabledMessageCompanion) && Dp.ColorUtils(this.FlutterError, magnifierElement.FlutterError) && this.ColorUtilsCompanion == magnifierElement.ColorUtilsCompanion && Intrinsics.areEqual(this.IsEnabledMessage, magnifierElement.IsEnabledMessage) && Intrinsics.areEqual(this.WakelockPlusApi, magnifierElement.WakelockPlusApi);
    }

    public final int hashCode() {
        int iHashCode = this.Messages_gKt.hashCode();
        Function1<Density, Offset> function1 = this.ColorUtils;
        int iHashCode2 = function1 != null ? function1.hashCode() : 0;
        int iFloatToIntBits = Float.floatToIntBits(this.ToggleMessageCompanion);
        int iM = UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApiCompanion);
        int iFlutterError = DpSize.FlutterError(this.ToggleMessage);
        int iIsEnabledMessage = Dp.IsEnabledMessage(this.IsEnabledMessageCompanion);
        int iIsEnabledMessage2 = Dp.IsEnabledMessage(this.FlutterError);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
        Function1<DpSize, Unit> function12 = this.IsEnabledMessage;
        return (((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iFloatToIntBits) * 31) + iM) * 31) + iFlutterError) * 31) + iIsEnabledMessage) * 31) + iIsEnabledMessage2) * 31) + iM2) * 31) + (function12 != null ? function12.hashCode() : 0)) * 31) + this.WakelockPlusApi.hashCode();
    }

    public /* synthetic */ MagnifierElement(Function1 function1, Function1 function12, Function1 function13, float f, boolean z, long j, float f2, float f3, boolean z2, PlatformMagnifierFactory platformMagnifierFactory, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function12, function13, f, z, j, f2, f3, z2, platformMagnifierFactory);
    }
}
