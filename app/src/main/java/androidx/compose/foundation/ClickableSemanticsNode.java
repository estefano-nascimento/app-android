package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002BK\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJT\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\n*\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/ClickableSemanticsNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "", "p0", "", "p1", "Landroidx/compose/ui/semantics/Role;", "p2", "Lkotlin/Function0;", "", "p3", "p4", "p5", "<init>", "(ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "ColorUtils", "(ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "Z", "FlutterError", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/String;", "IsEnabledMessage", "ToggleMessageCompanion", "Landroidx/compose/ui/semantics/Role;", "WakelockPlusApiCompanion", "()Z", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ClickableSemanticsNode extends Modifier.Node implements SemanticsModifierNode {
    private Function0<Unit> ColorUtils;
    private Function0<Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Role WakelockPlusApiCompanion;

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final boolean getFlutterError() {
        return true;
    }

    private ClickableSemanticsNode(boolean z, String str, Role role, Function0<Unit> function0, String str2, Function0<Unit> function02) {
        this.FlutterError = z;
        this.IsEnabledMessage = str;
        this.WakelockPlusApiCompanion = role;
        this.ColorUtilsCompanion = function0;
        this.IsEnabledMessageCompanion = str2;
        this.ColorUtils = function02;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Role role = this.WakelockPlusApiCompanion;
        if (role != null) {
            Intrinsics.checkNotNull(role);
            SemanticsPropertiesKt.FlutterError(semanticsPropertyReceiver, role.ColorUtilsCompanion);
        }
        SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver, this.IsEnabledMessage, new Function0<Boolean>() { // from class: androidx.compose.foundation.ClickableSemanticsNode$applySemantics$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion.invoke();
                return Boolean.TRUE;
            }

            {
                super(0);
            }
        });
        if (this.ColorUtils != null) {
            SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, this.IsEnabledMessageCompanion, new Function0<Boolean>() { // from class: androidx.compose.foundation.ClickableSemanticsNode$applySemantics$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke() {
                    Function0 function0 = this.IsEnabledMessageCompanion.ColorUtils;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    return Boolean.TRUE;
                }

                {
                    super(0);
                }
            });
        }
        if (this.FlutterError) {
            return;
        }
        SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver);
    }

    public final void ColorUtils(boolean p0, String p1, Role p2, Function0<Unit> p3, String p4, Function0<Unit> p5) {
        this.FlutterError = p0;
        this.IsEnabledMessage = p1;
        this.WakelockPlusApiCompanion = p2;
        this.ColorUtilsCompanion = p3;
        this.IsEnabledMessageCompanion = p4;
        this.ColorUtils = p5;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: o_ */
    public final /* synthetic */ boolean getColorUtils() {
        return SemanticsModifierNode.CC.ColorUtilsCompanion();
    }

    public /* synthetic */ ClickableSemanticsNode(boolean z, String str, Role role, Function0 function0, String str2, Function0 function02, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, role, function0, str2, function02);
    }
}
