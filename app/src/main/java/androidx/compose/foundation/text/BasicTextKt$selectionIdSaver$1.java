package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.runtime.saveable.SaverScope;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/runtime/saveable/SaverScope;", "", "p0", "IsEnabledMessage", "(Landroidx/compose/runtime/saveable/SaverScope;J)Ljava/lang/Long;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class BasicTextKt$selectionIdSaver$1 extends Lambda implements Function2<SaverScope, Long, Long> {
    final /* synthetic */ SelectionRegistrar $FlutterError;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Long invoke(SaverScope saverScope, Long l) {
        return IsEnabledMessage(saverScope, l.longValue());
    }

    public final Long IsEnabledMessage(SaverScope saverScope, long j) {
        if (SelectionRegistrarKt.IsEnabledMessageCompanion(this.$FlutterError, j)) {
            return Long.valueOf(j);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BasicTextKt$selectionIdSaver$1(SelectionRegistrar selectionRegistrar) {
        super(2);
        this.$FlutterError = selectionRegistrar;
    }
}
