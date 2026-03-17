package androidx.compose.foundation.selection;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.state.ToggleableStateKt;
import com.dynatrace.android.compose.ToggleableDataProvider;
import com.dynatrace.android.compose.TriToggleableComposeCallback;
import com.dynatrace.android.compose.WrappingToggleableComposeCallback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aV\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fø\u0001\u0000¢\u0006\u0002\b\u000e\u001aD\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fø\u0001\u0000¢\u0006\u0002\b\u000f\u001aP\u0010\u0010\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014ø\u0001\u0000¢\u0006\u0002\b\u0015\u001a>\u0010\u0010\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014ø\u0001\u0000¢\u0006\u0002\b\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"toggleable", "Landroidx/compose/ui/Modifier;", "value", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indication", "Landroidx/compose/foundation/Indication;", "enabled", "role", "Landroidx/compose/ui/semantics/Role;", "onValueChange", "Lkotlin/Function1;", "", "toggleable-O2vRcR0", "toggleable-XHw0xAI", "triStateToggleable", "state", "Landroidx/compose/ui/state/ToggleableState;", "onClick", "Lkotlin/Function0;", "triStateToggleable-O2vRcR0", "triStateToggleable-XHw0xAI", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ToggleableKt {
    public static final Modifier FlutterError(Modifier modifier, final boolean z, final MutableInteractionSource mutableInteractionSource, final Indication indication, final boolean z2, final Role role, final Function1<? super Boolean, Unit> function1) {
        Function1<InspectorInfo, Unit> function1IsEnabledMessageCompanion = InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.selection.ToggleableKt$toggleable-O2vRcR0$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                ColorUtilsCompanion(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "toggleable";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("value", Boolean.valueOf(z)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("interactionSource", mutableInteractionSource));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("indication", indication));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("enabled", Boolean.valueOf(z2)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("role", role));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onValueChange", function1));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion();
        Modifier.Companion companion = Modifier.INSTANCE;
        return InspectableValueKt.ColorUtilsCompanion(modifier, function1IsEnabledMessageCompanion, ColorUtilsCompanion(Modifier.INSTANCE, ToggleableStateKt.IsEnabledMessageCompanion(z), mutableInteractionSource, indication, z2, role, new WrappingToggleableComposeCallback(new Function0<Unit>() { // from class: androidx.compose.foundation.selection.ToggleableKt$toggleable$4$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                ColorUtilsCompanion();
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion() {
                function1.invoke(Boolean.valueOf(!z));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }
        }, function1, z)));
    }

    public static final Modifier ColorUtilsCompanion(Modifier modifier, final ToggleableState toggleableState, final MutableInteractionSource mutableInteractionSource, final Indication indication, final boolean z, final Role role, Function0<Unit> function0) {
        Function1<InspectorInfo, Unit> function1IsEnabledMessageCompanion;
        if (!(function0 instanceof ToggleableDataProvider)) {
            function0 = new TriToggleableComposeCallback(function0, toggleableState);
        }
        if (InspectableValueKt.ColorUtils()) {
            final Function0<Unit> function02 = function0;
            function1IsEnabledMessageCompanion = new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.selection.ToggleableKt$triStateToggleable-O2vRcR0$$inlined$debugInspectorInfo$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                    IsEnabledMessageCompanion(inspectorInfo);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(InspectorInfo inspectorInfo) {
                    inspectorInfo.ColorUtilsCompanion = "triStateToggleable";
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("state", toggleableState));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("enabled", Boolean.valueOf(z)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("role", role));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("interactionSource", mutableInteractionSource));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("indication", indication));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onClick", function02));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
        } else {
            function1IsEnabledMessageCompanion = InspectableValueKt.IsEnabledMessageCompanion();
        }
        return InspectableValueKt.ColorUtilsCompanion(modifier, function1IsEnabledMessageCompanion, ClickableKt.IsEnabledMessage(Modifier.INSTANCE, mutableInteractionSource, indication, z, role, function0, 8).FlutterError(new AppendedSemanticsElement(false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.selection.ToggleableKt$triStateToggleable$4$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                ColorUtils(semanticsPropertyReceiver);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver, toggleableState);
            }

            {
                super(1);
            }
        })));
    }
}
