package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001dB?\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\u0010\u000e\u001a\u00060\fj\u0002`\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R'\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\b8W@WX\u0096\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0017\u0010\u0019R(\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u001b\"\u0004\b\u001a\u0010\u001c\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/DatePickerStateImpl;", "Landroidx/compose/material3/BaseDatePickerStateImpl;", "Landroidx/compose/material3/DatePickerState;", "", "p0", "p1", "Lkotlin/ranges/IntRange;", "p2", "Landroidx/compose/material3/DisplayMode;", "p3", "Landroidx/compose/material3/SelectableDates;", "p4", "Ljava/util/Locale;", "Landroidx/compose/material3/ColorUtilsCompanion;", "p5", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;Ljava/util/Locale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/runtime/MutableState;", "FlutterError", "Landroidx/compose/runtime/MutableState;", "IsEnabledMessage", "Landroidx/compose/material3/CalendarDate;", "ColorUtils", "ColorUtilsCompanion", "()I", "(I)V", "IsEnabledMessageCompanion", "()Ljava/lang/Long;", "(Ljava/lang/Long;)V", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DatePickerStateImpl extends BaseDatePickerStateImpl implements DatePickerState {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    MutableState<CalendarDate> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    MutableState<DisplayMode> IsEnabledMessage;

    private DatePickerStateImpl(Long l, Long l2, IntRange intRange, int i, SelectableDates selectableDates, Locale locale) {
        CalendarDate calendarDateColorUtils;
        super(l2, intRange, selectableDates, locale);
        if (l != null) {
            calendarDateColorUtils = getIsEnabledMessage().ColorUtils(l.longValue());
            if (!intRange.contains(calendarDateColorUtils.getFlutterError())) {
                StringBuilder sb = new StringBuilder("The provided initial date's year (");
                sb.append(calendarDateColorUtils.getFlutterError());
                sb.append(") is out of the years range of ");
                sb.append(intRange);
                sb.append('.');
                throw new IllegalArgumentException(sb.toString().toString());
            }
        } else {
            calendarDateColorUtils = null;
        }
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(calendarDateColorUtils, null, 2, null);
        this.IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(DisplayMode.ColorUtilsCompanion(i), null, 2, null);
    }

    @Override // androidx.compose.material3.DatePickerState
    public final Long IsEnabledMessage() {
        CalendarDate isEnabledMessage = this.ColorUtilsCompanion.getIsEnabledMessage();
        if (isEnabledMessage != null) {
            return Long.valueOf(isEnabledMessage.getColorUtilsCompanion());
        }
        return null;
    }

    @Override // androidx.compose.material3.DatePickerState
    public final void IsEnabledMessageCompanion(Long l) {
        if (l != null) {
            CalendarDate calendarDateColorUtils = getIsEnabledMessage().ColorUtils(l.longValue());
            if (!getIsEnabledMessageCompanion().contains(calendarDateColorUtils.getFlutterError())) {
                StringBuilder sb = new StringBuilder("The provided date's year (");
                sb.append(calendarDateColorUtils.getFlutterError());
                sb.append(") is out of the years range of ");
                sb.append(getIsEnabledMessageCompanion());
                sb.append('.');
                throw new IllegalArgumentException(sb.toString().toString());
            }
            this.ColorUtilsCompanion.IsEnabledMessage(calendarDateColorUtils);
            return;
        }
        this.ColorUtilsCompanion.IsEnabledMessage(null);
    }

    @Override // androidx.compose.material3.DatePickerState
    public final int ColorUtilsCompanion() {
        return this.IsEnabledMessage.getIsEnabledMessage().ColorUtils;
    }

    @Override // androidx.compose.material3.DatePickerState
    public final void ColorUtilsCompanion(int i) {
        CalendarDate isEnabledMessage = this.ColorUtilsCompanion.getIsEnabledMessage();
        Long lValueOf = isEnabledMessage != null ? Long.valueOf(isEnabledMessage.getColorUtilsCompanion()) : null;
        if (lValueOf != null) {
            FlutterError(getIsEnabledMessage().IsEnabledMessageCompanion(lValueOf.longValue()).getIsEnabledMessageCompanion());
        }
        this.IsEnabledMessage.IsEnabledMessage(DisplayMode.ColorUtilsCompanion(i));
    }

    public /* synthetic */ DatePickerStateImpl(Long l, Long l2, IntRange intRange, int i, SelectableDates selectableDates, Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(l, l2, intRange, i, selectableDates, locale);
    }
}
