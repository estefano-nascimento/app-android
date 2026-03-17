package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.semantics.Role;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001d\u0010\u001f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/ClickableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/ClickableNode;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p0", "", "p1", "", "p2", "Landroidx/compose/ui/semantics/Role;", "p3", "Lkotlin/Function0;", "", "p4", "<init>", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessageCompanion", "Z", "IsEnabledMessage", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "FlutterError", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function0;", "ColorUtils", "Ljava/lang/String;", "Landroidx/compose/ui/semantics/Role;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ClickableElement extends ModifierNodeElement<ClickableNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Role IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function0<Unit> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableInteractionSource FlutterError;
    private final boolean IsEnabledMessageCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        ((ClickableNode) node).ColorUtilsCompanion(this.FlutterError, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils);
    }

    private ClickableElement(MutableInteractionSource mutableInteractionSource, boolean z, String str, Role role, Function0<Unit> function0) {
        this.FlutterError = mutableInteractionSource;
        this.IsEnabledMessageCompanion = z;
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessage = role;
        this.ColorUtils = function0;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || getClass() != p0.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) p0;
        return Intrinsics.areEqual(this.FlutterError, clickableElement.FlutterError) && this.IsEnabledMessageCompanion == clickableElement.IsEnabledMessageCompanion && Intrinsics.areEqual(this.ColorUtilsCompanion, clickableElement.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, clickableElement.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtils, clickableElement.ColorUtils);
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
        String str = this.ColorUtilsCompanion;
        int iHashCode2 = str != null ? str.hashCode() : 0;
        Role role = this.IsEnabledMessage;
        return (((((((iHashCode * 31) + iM) * 31) + iHashCode2) * 31) + (role != null ? Role.FlutterError(role.ColorUtilsCompanion) : 0)) * 31) + this.ColorUtils.hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new ClickableNode(this.FlutterError, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils, null);
    }

    public /* synthetic */ ClickableElement(MutableInteractionSource mutableInteractionSource, boolean z, String str, Role role, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(mutableInteractionSource, z, str, role, function0);
    }
}
