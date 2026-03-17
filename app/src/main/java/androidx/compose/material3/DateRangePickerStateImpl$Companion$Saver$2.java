package androidx.compose.material3;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "p0", "Landroidx/compose/material3/DateRangePickerStateImpl;", "FlutterError", "(Ljava/util/List;)Landroidx/compose/material3/DateRangePickerStateImpl;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class DateRangePickerStateImpl$Companion$Saver$2 extends Lambda implements Function1<List, DateRangePickerStateImpl> {
    final /* synthetic */ SelectableDates $ColorUtils;
    final /* synthetic */ Locale $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public final DateRangePickerStateImpl invoke(List<? extends Object> list) {
        Long l = (Long) list.get(0);
        Long l2 = (Long) list.get(1);
        Long l3 = (Long) list.get(2);
        Object obj = list.get(3);
        Intrinsics.checkNotNull(obj, "");
        int iIntValue = ((Integer) obj).intValue();
        Object obj2 = list.get(4);
        Intrinsics.checkNotNull(obj2, "");
        IntRange intRange = new IntRange(iIntValue, ((Integer) obj2).intValue());
        Object obj3 = list.get(5);
        Intrinsics.checkNotNull(obj3, "");
        return new DateRangePickerStateImpl(l, l2, l3, intRange, DisplayMode.FlutterError(((Integer) obj3).intValue()), this.$ColorUtils, this.$IsEnabledMessage, null);
    }
}
