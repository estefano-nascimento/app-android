package androidx.compose.foundation;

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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "ColorUtilsCompanion", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class ClickableKt$combinedClickable$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    final /* synthetic */ String $ColorUtils;
    final /* synthetic */ Function0<Unit> $ColorUtilsCompanion;
    final /* synthetic */ Function0<Unit> $FlutterError;
    final /* synthetic */ Function0<Unit> $IsEnabledMessage;
    final /* synthetic */ boolean $IsEnabledMessageCompanion;
    final /* synthetic */ Role $WakelockPlusApi;
    final /* synthetic */ String $WakelockPlusApiCompanion;

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
        return ColorUtilsCompanion(modifier, composer, num.intValue());
    }

    public final Modifier ColorUtilsCompanion(Modifier modifier, Composer composer, int i) {
        composer.IsEnabledMessage(1969174843);
        Modifier.Companion companion = Modifier.INSTANCE;
        Indication indication = (Indication) composer.IsEnabledMessage((CompositionLocal) IndicationKt.IsEnabledMessageCompanion());
        composer.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = InteractionSourceKt.FlutterError();
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        Modifier modifierIsEnabledMessage = ClickableKt.IsEnabledMessage(companion, (MutableInteractionSource) objICustomTabsCallback_Parcel, indication, this.$IsEnabledMessageCompanion, this.$ColorUtils, this.$WakelockPlusApi, this.$WakelockPlusApiCompanion, this.$FlutterError, this.$ColorUtilsCompanion, this.$IsEnabledMessage);
        composer.Messages_gKt();
        return modifierIsEnabledMessage;
    }
}
