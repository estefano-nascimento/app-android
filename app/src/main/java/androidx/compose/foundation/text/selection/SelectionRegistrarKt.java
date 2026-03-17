package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\"\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00068\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "", "p0", "", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/text/selection/SelectionRegistrar;J)Z", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "IsEnabledMessage", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "ColorUtilsCompanion", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SelectionRegistrarKt {
    private static final ProvidableCompositionLocal<SelectionRegistrar> IsEnabledMessage = CompositionLocalKt.ColorUtils(new Function0<SelectionRegistrar>() { // from class: androidx.compose.foundation.text.selection.SelectionRegistrarKt$LocalSelectionRegistrar$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final SelectionRegistrar invoke() {
            return null;
        }
    });

    public static final boolean IsEnabledMessageCompanion(SelectionRegistrar selectionRegistrar, long j) {
        Map<Long, Selection> mapIsEnabledMessageCompanion;
        if (selectionRegistrar == null || (mapIsEnabledMessageCompanion = selectionRegistrar.IsEnabledMessageCompanion()) == null) {
            return false;
        }
        return mapIsEnabledMessageCompanion.containsKey(Long.valueOf(j));
    }

    public static final ProvidableCompositionLocal<SelectionRegistrar> ColorUtilsCompanion() {
        return IsEnabledMessage;
    }
}
