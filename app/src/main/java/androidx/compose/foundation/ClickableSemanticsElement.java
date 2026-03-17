package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.semantics.Role;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/ClickableSemanticsElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/ClickableSemanticsNode;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtils", "Z", "Lkotlin/Function0;", "", "IsEnabledMessage", "Lkotlin/jvm/functions/Function0;", "ColorUtilsCompanion", "", "Ljava/lang/String;", "FlutterError", "IsEnabledMessageCompanion", "Landroidx/compose/ui/semantics/Role;", "WakelockPlusApi", "Landroidx/compose/ui/semantics/Role;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ClickableSemanticsElement extends ModifierNodeElement<ClickableSemanticsNode> {
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;
    private final Function0<Unit> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function0<Unit> ColorUtilsCompanion;
    private final String IsEnabledMessageCompanion;
    private final Role WakelockPlusApi;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        ((ClickableSemanticsNode) node).ColorUtils(this.ColorUtils, this.IsEnabledMessage, this.WakelockPlusApi, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new ClickableSemanticsNode(this.ColorUtils, this.IsEnabledMessage, this.WakelockPlusApi, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError, null);
    }

    public final int hashCode() {
        int iM = UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
        Role role = this.WakelockPlusApi;
        int iHashCode = role != null ? role.hashCode() : 0;
        String str = this.IsEnabledMessageCompanion;
        int iHashCode2 = str != null ? str.hashCode() : 0;
        Function0<Unit> function0 = this.FlutterError;
        int iHashCode3 = function0 != null ? function0.hashCode() : 0;
        String str2 = this.IsEnabledMessage;
        return (((((((((iM * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (str2 != null ? str2.hashCode() : 0)) * 31) + this.ColorUtilsCompanion.hashCode();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ClickableSemanticsElement)) {
            return false;
        }
        ClickableSemanticsElement clickableSemanticsElement = (ClickableSemanticsElement) p0;
        return this.ColorUtils == clickableSemanticsElement.ColorUtils && Intrinsics.areEqual(this.WakelockPlusApi, clickableSemanticsElement.WakelockPlusApi) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, clickableSemanticsElement.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.FlutterError, clickableSemanticsElement.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, clickableSemanticsElement.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtilsCompanion, clickableSemanticsElement.ColorUtilsCompanion);
    }
}
