package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ObserverNodeOwnerScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0006\u001a\u00020\u0004\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00028\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/ObserverModifierNode;", "T", "Lkotlin/Function0;", "", "p0", "ColorUtils", "(Landroidx/compose/ui/Modifier$Node;Lkotlin/jvm/functions/Function0;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ObserverModifierNodeKt {
    public static final <T extends Modifier.Node & ObserverModifierNode> void ColorUtils(T t, Function0<Unit> function0) {
        ObserverNodeOwnerScope wakelockPlusApiCompanionExternalSyntheticLambda1 = t.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        if (wakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
            wakelockPlusApiCompanionExternalSyntheticLambda1 = new ObserverNodeOwnerScope(t);
            t.ColorUtils(wakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        OwnerSnapshotObserver write = DelegatableNodeKt.FlutterError((DelegatableNode) t).getWrite();
        ObserverNodeOwnerScope.Companion companion = ObserverNodeOwnerScope.INSTANCE;
        Function1<ObserverNodeOwnerScope, Unit> function1IsEnabledMessage = ObserverNodeOwnerScope.Companion.IsEnabledMessage();
        write.ColorUtilsCompanion.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda1, function1IsEnabledMessage, function0);
    }
}
