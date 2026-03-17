package androidx.compose.animation;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "FlutterError", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class AnimatedVisibilityScope$animateEnterExit$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    final /* synthetic */ String $ColorUtils;
    final /* synthetic */ ExitTransition $ColorUtilsCompanion;
    final /* synthetic */ EnterTransition $FlutterError;
    final /* synthetic */ AnimatedVisibilityScope IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
        return FlutterError(modifier, composer, num.intValue());
    }

    public final Modifier FlutterError(Modifier modifier, Composer composer, int i) {
        composer.IsEnabledMessage(1840112047);
        Modifier modifierFlutterError = modifier.FlutterError(EnterExitTransitionKt.ColorUtils(this.IsEnabledMessageCompanion.ColorUtils(), this.$FlutterError, this.$ColorUtilsCompanion, this.$ColorUtils, composer, 0));
        composer.Messages_gKt();
        return modifierFlutterError;
    }
}
