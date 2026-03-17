package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0007¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/interaction/InteractionSource;", "p0", "Landroidx/compose/foundation/Indication;", "p1", "ColorUtilsCompanion", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/foundation/Indication;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "ColorUtils"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class IndicationKt {
    private static final ProvidableCompositionLocal<Indication> ColorUtilsCompanion = CompositionLocalKt.IsEnabledMessage(new Function0<Indication>() { // from class: androidx.compose.foundation.IndicationKt$LocalIndication$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final Indication invoke() {
            return DefaultDebugIndication.INSTANCE;
        }
    });

    public static final Modifier ColorUtilsCompanion(Modifier modifier, final InteractionSource interactionSource, final Indication indication) {
        return ComposedModifierKt.ColorUtilsCompanion(modifier, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.IndicationKt$indication$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                ColorUtils(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "indication";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("indication", indication));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("interactionSource", interactionSource));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.IndicationKt$indication$2
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return IsEnabledMessage(modifier2, composer, num.intValue());
            }

            public final Modifier IsEnabledMessage(Modifier modifier2, Composer composer, int i) {
                composer.IsEnabledMessage(-353972293);
                NoIndication noIndication = indication;
                if (noIndication == null) {
                    noIndication = NoIndication.INSTANCE;
                }
                IndicationInstance indicationInstanceColorUtils = noIndication.ColorUtils(interactionSource, composer);
                composer.IsEnabledMessage(1157296644);
                boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(indicationInstanceColorUtils);
                Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel = new IndicationModifier(indicationInstanceColorUtils);
                    composer.FlutterError(objICustomTabsCallback_Parcel);
                }
                composer.Messages_gKt();
                composer.Messages_gKt();
                return (IndicationModifier) objICustomTabsCallback_Parcel;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        });
    }

    public static final ProvidableCompositionLocal<Indication> IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }
}
