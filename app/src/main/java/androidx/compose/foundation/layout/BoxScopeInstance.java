package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0004*\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/foundation/layout/BoxScopeInstance;", "Landroidx/compose/foundation/layout/BoxScope;", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Alignment;", "p0", "ColorUtils", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;)Landroidx/compose/ui/Modifier;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BoxScopeInstance implements BoxScope {
    public static final BoxScopeInstance INSTANCE = new BoxScopeInstance();

    private BoxScopeInstance() {
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    public final Modifier IsEnabledMessageCompanion(Modifier modifier) {
        Alignment.Companion companion = Alignment.INSTANCE;
        return modifier.FlutterError(new BoxChildDataElement(Alignment.Companion.IsEnabledMessageCompanion(), true, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.BoxScopeInstance$matchParentSize$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessage(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "matchParentSize";
            }
        } : InspectableValueKt.IsEnabledMessageCompanion()));
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    public final Modifier ColorUtils(Modifier modifier, final Alignment alignment) {
        return modifier.FlutterError(new BoxChildDataElement(alignment, false, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.BoxScopeInstance$align$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessage(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "align";
                inspectorInfo.IsEnabledMessage = alignment;
            }

            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion()));
    }
}
