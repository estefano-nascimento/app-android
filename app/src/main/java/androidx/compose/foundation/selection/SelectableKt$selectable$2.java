package androidx.compose.foundation.selection;

import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.Role;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "FlutterError", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SelectableKt$selectable$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    final /* synthetic */ Role $ColorUtils;
    final /* synthetic */ boolean $FlutterError;
    final /* synthetic */ boolean $IsEnabledMessage;
    final /* synthetic */ Function0<Unit> $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
        return FlutterError(modifier, composer, num.intValue());
    }

    public final Modifier FlutterError(Modifier modifier, Composer composer, int i) {
        composer.IsEnabledMessage(-2124609672);
        Modifier.Companion companion = Modifier.INSTANCE;
        composer.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = InteractionSourceKt.FlutterError();
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        Modifier modifierFlutterError = SelectableKt.FlutterError(companion, this.$FlutterError, (MutableInteractionSource) objICustomTabsCallback_Parcel, (Indication) composer.IsEnabledMessage((CompositionLocal) IndicationKt.IsEnabledMessageCompanion()), this.$IsEnabledMessage, this.$ColorUtils, this.$IsEnabledMessageCompanion);
        composer.Messages_gKt();
        return modifierFlutterError;
    }
}
