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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Be\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u001c\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u001c\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u0016\u0010$\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0019\u0010'\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b%\u0010&\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/CombinedClickableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/CombinedClickableNodeImpl;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p0", "", "p1", "", "p2", "Landroidx/compose/ui/semantics/Role;", "p3", "Lkotlin/Function0;", "", "p4", "p5", "p6", "p7", "<init>", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessage", "Z", "IsEnabledMessageCompanion", "FlutterError", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "ColorUtils", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/String;", "WakelockPlusApi", "ToggleMessage", "Messages_gKt", "ToggleMessageCompanion", "Landroidx/compose/ui/semantics/Role;", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class CombinedClickableElement extends ModifierNodeElement<CombinedClickableNodeImpl> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function0<Unit> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function0<Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableInteractionSource ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Role WakelockPlusApiCompanion;
    private final Function0<Unit> WakelockPlusApi;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        ((CombinedClickableNodeImpl) node).IsEnabledMessageCompanion(this.IsEnabledMessage, this.Messages_gKt, this.WakelockPlusApi, this.FlutterError, this.ColorUtils, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.WakelockPlusApiCompanion);
    }

    private CombinedClickableElement(MutableInteractionSource mutableInteractionSource, boolean z, String str, Role role, Function0<Unit> function0, String str2, Function0<Unit> function02, Function0<Unit> function03) {
        this.ColorUtils = mutableInteractionSource;
        this.IsEnabledMessageCompanion = z;
        this.ColorUtilsCompanion = str;
        this.WakelockPlusApiCompanion = role;
        this.IsEnabledMessage = function0;
        this.Messages_gKt = str2;
        this.WakelockPlusApi = function02;
        this.FlutterError = function03;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || getClass() != p0.getClass()) {
            return false;
        }
        CombinedClickableElement combinedClickableElement = (CombinedClickableElement) p0;
        return Intrinsics.areEqual(this.ColorUtils, combinedClickableElement.ColorUtils) && this.IsEnabledMessageCompanion == combinedClickableElement.IsEnabledMessageCompanion && Intrinsics.areEqual(this.ColorUtilsCompanion, combinedClickableElement.ColorUtilsCompanion) && Intrinsics.areEqual(this.WakelockPlusApiCompanion, combinedClickableElement.WakelockPlusApiCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, combinedClickableElement.IsEnabledMessage) && Intrinsics.areEqual(this.Messages_gKt, combinedClickableElement.Messages_gKt) && Intrinsics.areEqual(this.WakelockPlusApi, combinedClickableElement.WakelockPlusApi) && Intrinsics.areEqual(this.FlutterError, combinedClickableElement.FlutterError);
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtils.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
        String str = this.ColorUtilsCompanion;
        int iHashCode2 = str != null ? str.hashCode() : 0;
        Role role = this.WakelockPlusApiCompanion;
        int iFlutterError = role != null ? Role.FlutterError(role.ColorUtilsCompanion) : 0;
        int iHashCode3 = this.IsEnabledMessage.hashCode();
        String str2 = this.Messages_gKt;
        int iHashCode4 = str2 != null ? str2.hashCode() : 0;
        Function0<Unit> function0 = this.WakelockPlusApi;
        int iHashCode5 = function0 != null ? function0.hashCode() : 0;
        Function0<Unit> function02 = this.FlutterError;
        return (((((((((((((iHashCode * 31) + iM) * 31) + iHashCode2) * 31) + iFlutterError) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (function02 != null ? function02.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new CombinedClickableNodeImpl(this.IsEnabledMessage, this.Messages_gKt, this.WakelockPlusApi, this.FlutterError, this.ColorUtils, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.WakelockPlusApiCompanion, null);
    }

    public /* synthetic */ CombinedClickableElement(MutableInteractionSource mutableInteractionSource, boolean z, String str, Role role, Function0 function0, String str2, Function0 function02, Function0 function03, DefaultConstructorMarker defaultConstructorMarker) {
        this(mutableInteractionSource, z, str, role, function0, str2, function02, function03);
    }
}
