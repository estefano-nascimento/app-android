package androidx.compose.ui.platform;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a4\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\"(\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00048\u0007¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u001c\u0010\u0011\u001a\u00020\r8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "p0", "p1", "ColorUtilsCompanion", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion", "()Lkotlin/jvm/functions/Function1;", "FlutterError", "", "ColorUtils", "Z", "()Z", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class InspectableValueKt {
    private static boolean ColorUtils;
    private static final Function1<InspectorInfo, Unit> ColorUtilsCompanion = new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.ui.platform.InspectableValueKt$NoInspectorInfo$1
        public final void ColorUtilsCompanion(InspectorInfo inspectorInfo) {
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
            ColorUtilsCompanion(inspectorInfo);
            return Unit.INSTANCE;
        }
    };

    public static final Modifier ColorUtilsCompanion(Modifier modifier, Function1<? super InspectorInfo, Unit> function1, Modifier modifier2) {
        InspectableModifier inspectableModifier = new InspectableModifier(function1);
        return modifier.FlutterError(inspectableModifier).FlutterError(modifier2).FlutterError(inspectableModifier.getColorUtils());
    }

    public static final boolean ColorUtils() {
        return ColorUtils;
    }

    public static final Function1<InspectorInfo, Unit> IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }
}
