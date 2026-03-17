package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!BI\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u00122\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u001e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R'\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t8W@WX\u0096\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b\u0018\u0010\u001c\"\u0004\b\u0013\u0010\u001dR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u001eR\u0016\u0010 \u001a\u0004\u0018\u00010\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001e\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/DateRangePickerStateImpl;", "Landroidx/compose/material3/BaseDatePickerStateImpl;", "Landroidx/compose/material3/DateRangePickerState;", "", "p0", "p1", "p2", "Lkotlin/ranges/IntRange;", "p3", "Landroidx/compose/material3/DisplayMode;", "p4", "Landroidx/compose/material3/SelectableDates;", "p5", "Ljava/util/Locale;", "Landroidx/compose/material3/ColorUtilsCompanion;", "p6", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;Ljava/util/Locale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "IsEnabledMessage", "(Ljava/lang/Long;Ljava/lang/Long;)V", "Landroidx/compose/runtime/MutableState;", "ColorUtils", "Landroidx/compose/runtime/MutableState;", "ColorUtilsCompanion", "Landroidx/compose/material3/CalendarDate;", "IsEnabledMessageCompanion", "FlutterError", "()I", "(I)V", "()Ljava/lang/Long;", "WakelockPlusApiCompanion", "Messages_gKt", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DateRangePickerStateImpl extends BaseDatePickerStateImpl implements DateRangePickerState {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    MutableState<DisplayMode> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    MutableState<CalendarDate> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    MutableState<CalendarDate> FlutterError;

    private DateRangePickerStateImpl(Long l, Long l2, Long l3, IntRange intRange, int i, SelectableDates selectableDates, Locale locale) {
        super(l3, intRange, selectableDates, locale);
        this.FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        IsEnabledMessage(l, l2);
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(DisplayMode.ColorUtilsCompanion(i), null, 2, null);
    }

    @Override // androidx.compose.material3.DateRangePickerState
    public final Long WakelockPlusApiCompanion() {
        CalendarDate isEnabledMessage = this.FlutterError.getIsEnabledMessage();
        if (isEnabledMessage != null) {
            return Long.valueOf(isEnabledMessage.getColorUtilsCompanion());
        }
        return null;
    }

    @Override // androidx.compose.material3.DateRangePickerState
    public final Long IsEnabledMessage() {
        CalendarDate isEnabledMessage = this.ColorUtils.getIsEnabledMessage();
        if (isEnabledMessage != null) {
            return Long.valueOf(isEnabledMessage.getColorUtilsCompanion());
        }
        return null;
    }

    @Override // androidx.compose.material3.DateRangePickerState
    public final int ColorUtilsCompanion() {
        return this.ColorUtilsCompanion.getIsEnabledMessage().ColorUtils;
    }

    @Override // androidx.compose.material3.DateRangePickerState
    public final void IsEnabledMessage(int i) {
        CalendarDate isEnabledMessage = this.FlutterError.getIsEnabledMessage();
        Long lValueOf = isEnabledMessage != null ? Long.valueOf(isEnabledMessage.getColorUtilsCompanion()) : null;
        if (lValueOf != null) {
            FlutterError(getIsEnabledMessage().IsEnabledMessageCompanion(lValueOf.longValue()).getIsEnabledMessageCompanion());
        }
        this.ColorUtilsCompanion.IsEnabledMessage(DisplayMode.ColorUtilsCompanion(i));
    }

    @Override // androidx.compose.material3.DateRangePickerState
    public final void IsEnabledMessage(Long p0, Long p1) {
        CalendarDate calendarDateColorUtils = p0 != null ? getIsEnabledMessage().ColorUtils(p0.longValue()) : null;
        CalendarDate calendarDateColorUtils2 = p1 != null ? getIsEnabledMessage().ColorUtils(p1.longValue()) : null;
        if (calendarDateColorUtils != null && !getIsEnabledMessageCompanion().contains(calendarDateColorUtils.getFlutterError())) {
            StringBuilder sb = new StringBuilder("The provided start date year (");
            sb.append(calendarDateColorUtils.getFlutterError());
            sb.append(") is out of the years range of ");
            sb.append(getIsEnabledMessageCompanion());
            sb.append('.');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (calendarDateColorUtils2 != null && !getIsEnabledMessageCompanion().contains(calendarDateColorUtils2.getFlutterError())) {
            StringBuilder sb2 = new StringBuilder("The provided end date year (");
            sb2.append(calendarDateColorUtils2.getFlutterError());
            sb2.append(") is out of the years range of ");
            sb2.append(getIsEnabledMessageCompanion());
            sb2.append('.');
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        if (calendarDateColorUtils2 != null) {
            if (calendarDateColorUtils == null) {
                throw new IllegalArgumentException("An end date was provided without a start date.".toString());
            }
            if (calendarDateColorUtils.getColorUtilsCompanion() > calendarDateColorUtils2.getColorUtilsCompanion()) {
                throw new IllegalArgumentException("The provided end date appears before the start date.".toString());
            }
        }
        this.FlutterError.IsEnabledMessage(calendarDateColorUtils);
        this.ColorUtils.IsEnabledMessage(calendarDateColorUtils2);
    }

    public /* synthetic */ DateRangePickerStateImpl(Long l, Long l2, Long l3, IntRange intRange, int i, SelectableDates selectableDates, Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(l, l2, l3, intRange, i, selectableDates, locale);
    }
}
