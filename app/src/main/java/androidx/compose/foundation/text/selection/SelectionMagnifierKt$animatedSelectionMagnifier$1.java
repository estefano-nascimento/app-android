package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "ColorUtils", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SelectionMagnifierKt$animatedSelectionMagnifier$1 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    final /* synthetic */ Function1<Function0<Offset>, Modifier> $ColorUtilsCompanion;
    final /* synthetic */ Function0<Offset> $FlutterError;

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
        return ColorUtils(modifier, composer, num.intValue());
    }

    public final Modifier ColorUtils(Modifier modifier, Composer composer, int i) {
        composer.IsEnabledMessage(759876635);
        final State stateColorUtils = SelectionMagnifierKt.ColorUtils(this.$FlutterError, composer);
        Function1<Function0<Offset>, Modifier> function1 = this.$ColorUtilsCompanion;
        composer.IsEnabledMessage(1227294510);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(stateColorUtils);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = (Function0) new Function0<Offset>() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1$1$1
                public final long ColorUtilsCompanion() {
                    return ((Offset) stateColorUtils.getIsEnabledMessage()).ColorUtils;
                }

                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Offset invoke() {
                    return Offset.ColorUtilsCompanion(ColorUtilsCompanion());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        Modifier modifierInvoke = function1.invoke((Function0) objICustomTabsCallback_Parcel);
        composer.Messages_gKt();
        return modifierInvoke;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SelectionMagnifierKt$animatedSelectionMagnifier$1(Function0<Offset> function0, Function1<? super Function0<Offset>, ? extends Modifier> function1) {
        super(3);
        this.$FlutterError = function0;
        this.$ColorUtilsCompanion = function1;
    }
}
