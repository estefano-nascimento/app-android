package androidx.compose.material3;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/material3/DatePickerStateImpl;", "FlutterError", "()Landroidx/compose/material3/DatePickerStateImpl;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class DatePickerKt$rememberDatePickerState$1$1 extends Lambda implements Function0<DatePickerStateImpl> {
    final /* synthetic */ SelectableDates $ColorUtils;
    final /* synthetic */ Long $ColorUtilsCompanion;
    final /* synthetic */ Locale $FlutterError;
    final /* synthetic */ Long $IsEnabledMessage;
    final /* synthetic */ int $IsEnabledMessageCompanion;
    final /* synthetic */ IntRange $Messages_gKt;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public final DatePickerStateImpl invoke() {
        return new DatePickerStateImpl(this.$IsEnabledMessage, this.$ColorUtilsCompanion, this.$Messages_gKt, this.$IsEnabledMessageCompanion, this.$ColorUtils, this.$FlutterError, null);
    }
}
