package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/material3/SheetValue;", "p0", "Landroidx/compose/material3/SheetState;", "ColorUtils", "(Landroidx/compose/material3/SheetValue;)Landroidx/compose/material3/SheetState;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SheetState$Companion$Saver$4 extends Lambda implements Function1<SheetValue, SheetState> {
    final /* synthetic */ boolean $ColorUtilsCompanion;
    final /* synthetic */ Function1<SheetValue, Boolean> $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final SheetState invoke(SheetValue sheetValue) {
        return new SheetState(this.$ColorUtilsCompanion, sheetValue, this.$IsEnabledMessage, false, 8, null);
    }
}
