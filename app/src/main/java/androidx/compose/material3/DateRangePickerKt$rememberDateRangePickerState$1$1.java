package androidx.compose.material3;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/material3/DateRangePickerStateImpl;", "ColorUtils", "()Landroidx/compose/material3/DateRangePickerStateImpl;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class DateRangePickerKt$rememberDateRangePickerState$1$1 extends Lambda implements Function0<DateRangePickerStateImpl> {
    final /* synthetic */ Long $ColorUtils;
    final /* synthetic */ Locale $ColorUtilsCompanion;
    final /* synthetic */ Long $FlutterError;
    final /* synthetic */ int $IsEnabledMessage;
    final /* synthetic */ Long $IsEnabledMessageCompanion;
    final /* synthetic */ IntRange $Messages_gKt;
    final /* synthetic */ SelectableDates $ToggleMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final DateRangePickerStateImpl invoke() {
        return new DateRangePickerStateImpl(this.$IsEnabledMessageCompanion, this.$FlutterError, this.$ColorUtils, this.$Messages_gKt, this.$IsEnabledMessage, this.$ToggleMessageCompanion, this.$ColorUtilsCompanion, null);
    }
}
