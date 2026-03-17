package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b \u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\u0010\n\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0018\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001a\u0010\u001a\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u0018\u0010\u001e"}, d2 = {"Landroidx/compose/material3/BaseDatePickerStateImpl;", "", "", "p0", "Lkotlin/ranges/IntRange;", "p1", "Landroidx/compose/material3/SelectableDates;", "p2", "Ljava/util/Locale;", "Landroidx/compose/material3/ColorUtilsCompanion;", "p3", "<init>", "(Ljava/lang/Long;Lkotlin/ranges/IntRange;Landroidx/compose/material3/SelectableDates;Ljava/util/Locale;)V", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/material3/CalendarMonth;", "ColorUtilsCompanion", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/material3/CalendarModel;", "IsEnabledMessage", "Landroidx/compose/material3/CalendarModel;", "l_", "()Landroidx/compose/material3/CalendarModel;", "ColorUtils", "()J", "FlutterError", "(J)V", "IsEnabledMessageCompanion", "Landroidx/compose/material3/SelectableDates;", "()Landroidx/compose/material3/SelectableDates;", "Lkotlin/ranges/IntRange;", "()Lkotlin/ranges/IntRange;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class BaseDatePickerStateImpl {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IntRange IsEnabledMessageCompanion;
    MutableState<CalendarMonth> ColorUtilsCompanion;
    private final CalendarModel IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SelectableDates FlutterError;

    public BaseDatePickerStateImpl(Long l, IntRange intRange, SelectableDates selectableDates, Locale locale) {
        CalendarMonth calendarMonthColorUtils;
        this.IsEnabledMessageCompanion = intRange;
        this.FlutterError = selectableDates;
        CalendarModel calendarModelColorUtilsCompanion = CalendarModel_androidKt.ColorUtilsCompanion(locale);
        this.IsEnabledMessage = calendarModelColorUtilsCompanion;
        if (l != null) {
            calendarMonthColorUtils = calendarModelColorUtilsCompanion.IsEnabledMessageCompanion(l.longValue());
            if (!intRange.contains(calendarMonthColorUtils.getWakelockPlusApi())) {
                StringBuilder sb = new StringBuilder("The initial display month's year (");
                sb.append(calendarMonthColorUtils.getWakelockPlusApi());
                sb.append(") is out of the years range of ");
                sb.append(intRange);
                sb.append('.');
                throw new IllegalArgumentException(sb.toString().toString());
            }
        } else {
            calendarMonthColorUtils = calendarModelColorUtilsCompanion.ColorUtils(calendarModelColorUtilsCompanion.ColorUtils());
        }
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(calendarMonthColorUtils, null, 2, null);
    }

    public final long ColorUtils() {
        return this.ColorUtilsCompanion.getIsEnabledMessage().getIsEnabledMessageCompanion();
    }

    public final void FlutterError(long j) {
        CalendarMonth calendarMonthIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(j);
        if (!this.IsEnabledMessageCompanion.contains(calendarMonthIsEnabledMessageCompanion.getWakelockPlusApi())) {
            StringBuilder sb = new StringBuilder("The display month's year (");
            sb.append(calendarMonthIsEnabledMessageCompanion.getWakelockPlusApi());
            sb.append(") is out of the years range of ");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append('.');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        this.ColorUtilsCompanion.IsEnabledMessage(calendarMonthIsEnabledMessageCompanion);
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final IntRange getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final SelectableDates getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: l_, reason: from getter */
    public final CalendarModel getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
