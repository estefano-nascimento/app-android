package androidx.compose.material3;

import androidx.compose.runtime.saveable.SaverScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/saveable/SaverScope;", "Landroidx/compose/material3/DateRangePickerStateImpl;", "p0", "", "", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/material3/DateRangePickerStateImpl;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class DateRangePickerStateImpl$Companion$Saver$1 extends Lambda implements Function2<SaverScope, DateRangePickerStateImpl, List<? extends Object>> {
    public static final DateRangePickerStateImpl$Companion$Saver$1 IsEnabledMessage = new DateRangePickerStateImpl$Companion$Saver$1();

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public final List<Object> invoke(SaverScope saverScope, DateRangePickerStateImpl dateRangePickerStateImpl) {
        Object[] objArr = new Object[6];
        CalendarDate isEnabledMessage = dateRangePickerStateImpl.FlutterError.getIsEnabledMessage();
        objArr[0] = isEnabledMessage != null ? Long.valueOf(isEnabledMessage.getColorUtilsCompanion()) : null;
        CalendarDate isEnabledMessage2 = dateRangePickerStateImpl.ColorUtils.getIsEnabledMessage();
        objArr[1] = isEnabledMessage2 != null ? Long.valueOf(isEnabledMessage2.getColorUtilsCompanion()) : null;
        objArr[2] = Long.valueOf(dateRangePickerStateImpl.ColorUtilsCompanion.getIsEnabledMessage().getIsEnabledMessageCompanion());
        objArr[3] = Integer.valueOf(dateRangePickerStateImpl.getIsEnabledMessageCompanion().getFirst());
        objArr[4] = Integer.valueOf(dateRangePickerStateImpl.getIsEnabledMessageCompanion().getLast());
        objArr[5] = Integer.valueOf(dateRangePickerStateImpl.ColorUtilsCompanion.getIsEnabledMessage().ColorUtils);
        return CollectionsKt.listOf(objArr);
    }

    DateRangePickerStateImpl$Companion$Saver$1() {
        super(2);
    }
}
