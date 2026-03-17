package androidx.compose.material3;

import androidx.compose.runtime.saveable.SaverScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/saveable/SaverScope;", "Landroidx/compose/material3/TimePickerState;", "p0", "", "", "ColorUtils", "(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/material3/TimePickerState;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class TimePickerState$Companion$Saver$1 extends Lambda implements Function2<SaverScope, TimePickerState, List<? extends Object>> {
    public static final TimePickerState$Companion$Saver$1 ColorUtilsCompanion = new TimePickerState$Companion$Saver$1();

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final List<Object> invoke(SaverScope saverScope, TimePickerState timePickerState) {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf((((int) ((((double) timePickerState.ColorUtilsCompanion()) + 1.8325957218792777d) / 0.5235987901687622d)) % 12) + (timePickerState.IsEnabledMessage() ? 12 : 0));
        objArr[1] = Integer.valueOf(((int) ((((double) timePickerState.ColorUtils()) + 1.6231562058117728d) / 0.10471975803375244d)) % 60);
        objArr[2] = Boolean.valueOf(timePickerState.getColorUtils());
        return CollectionsKt.listOf(objArr);
    }

    TimePickerState$Companion$Saver$1() {
        super(2);
    }
}
