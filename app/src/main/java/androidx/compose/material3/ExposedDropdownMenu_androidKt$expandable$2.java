package androidx.compose.material3;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "", "FlutterError", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class ExposedDropdownMenu_androidKt$expandable$2 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
    final /* synthetic */ String $ColorUtils;
    final /* synthetic */ Function0<Unit> $FlutterError;
    final /* synthetic */ String $IsEnabledMessage;
    final /* synthetic */ boolean $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        FlutterError(semanticsPropertyReceiver);
        return Unit.INSTANCE;
    }

    public final void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver, this.$IsEnabledMessageCompanion ? this.$IsEnabledMessage : this.$ColorUtils);
        Role.Companion companion = Role.INSTANCE;
        SemanticsPropertiesKt.FlutterError(semanticsPropertyReceiver, Role.Companion.ColorUtils());
        final Function0<Unit> function0 = this.$FlutterError;
        SemanticsPropertiesKt.ToggleMessageCompanion(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$2.1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                function0.invoke();
                return Boolean.TRUE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
    }
}
