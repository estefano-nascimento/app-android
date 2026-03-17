package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusModifierKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectableModifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0001\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0006H\u0007\u001a \u0010\u0007\u001a\u00020\u0006*\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u001a\u001e\u0010\f\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0000\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"FocusableInNonTouchModeElement", "androidx/compose/foundation/FocusableKt$FocusableInNonTouchModeElement$1", "Landroidx/compose/foundation/FocusableKt$FocusableInNonTouchModeElement$1;", "focusGroupInspectorInfo", "Landroidx/compose/ui/platform/InspectableModifier;", "focusGroup", "Landroidx/compose/ui/Modifier;", "focusable", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "focusableInNonTouchMode", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FocusableKt {
    private static final FocusableKt$FocusableInNonTouchModeElement$1 ColorUtils;
    private static final InspectableModifier ColorUtilsCompanion;

    public static final Modifier IsEnabledMessageCompanion(Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource) {
        Modifier.Companion companionFlutterError;
        if (z) {
            companionFlutterError = FocusModifierKt.FlutterError(new FocusableElement(mutableInteractionSource));
        } else {
            companionFlutterError = Modifier.INSTANCE;
        }
        return modifier.FlutterError(companionFlutterError);
    }

    public static final Modifier IsEnabledMessage(Modifier modifier, final boolean z, final MutableInteractionSource mutableInteractionSource) {
        Function1<InspectorInfo, Unit> function1 = new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.FocusableKt$focusableInNonTouchMode$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessageCompanion(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "focusableInNonTouchMode";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("enabled", Boolean.valueOf(z)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("interactionSource", mutableInteractionSource));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        };
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier.Companion companion2 = Modifier.INSTANCE;
        return InspectableValueKt.ColorUtilsCompanion(modifier, function1, IsEnabledMessageCompanion(ColorUtils, z, mutableInteractionSource));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1] */
    static {
        ColorUtilsCompanion = new InspectableModifier(InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.FocusableKt$special$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessageCompanion(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "focusGroup";
            }
        } : InspectableValueKt.IsEnabledMessageCompanion());
        ColorUtils = new ModifierNodeElement<FocusableInNonTouchMode>() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            public final boolean equals(Object p0) {
                return this == p0;
            }

            @Override // androidx.compose.ui.node.ModifierNodeElement
            public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
            }

            public final int hashCode() {
                return System.identityHashCode(this);
            }

            @Override // androidx.compose.ui.node.ModifierNodeElement
            public final /* synthetic */ Modifier.Node IsEnabledMessage() {
                return new FocusableInNonTouchMode();
            }
        };
    }
}
