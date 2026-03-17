package br.com.xpinc.financecomponenents.calendar;

import androidx.fragment.app.FragmentManager;
import br.com.xpinc.financecomponenents.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.CompositeDateValidator;
import com.google.android.material.datepicker.DateValidatorPointBackward;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005J.\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0019R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001d"}, d2 = {"Lbr/com/xpinc/financecomponenents/calendar/XPCalendarDialog;", "", "<init>", "()V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbr/com/xpinc/financecomponenents/calendar/CalendarDialogListener;", "oneYearForward", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "Ljava/util/Calendar;", "setDateSelectListener", "", "builder", "Lcom/google/android/material/datepicker/MaterialDatePicker$Builder;", "", "getBuilder", "()Lcom/google/android/material/datepicker/MaterialDatePicker$Builder;", "constraintsBuilder", "Lcom/google/android/material/datepicker/CalendarConstraints$Builder;", "getConstraintsBuilder", "()Lcom/google/android/material/datepicker/CalendarConstraints$Builder;", "show", "supportFragmentManager", "Landroidx/fragment/app/FragmentManager;", "minDate", "Ljava/util/Date;", "maxDate", "actualSelectedDate", "Companion", "financecomponents_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPCalendarDialog {
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private final Calendar ColorUtils;
    private CalendarDialogListener ColorUtilsCompanion;
    private final CalendarConstraints.Builder FlutterError;
    private final MaterialDatePicker.Builder<Long> IsEnabledMessage;

    public XPCalendarDialog() {
        Calendar calendar = Calendar.getInstance();
        this.ColorUtils = calendar;
        MaterialDatePicker.Builder<Long> builderDatePicker = MaterialDatePicker.Builder.datePicker();
        Intrinsics.checkNotNullExpressionValue(builderDatePicker, "");
        this.IsEnabledMessage = builderDatePicker;
        this.FlutterError = new CalendarConstraints.Builder();
        builderDatePicker.setTheme(R.style.WakelockPlusApiCompanionExternalSyntheticLambda1);
        builderDatePicker.setTitleText("Agendar para");
        calendar.roll(1, 1);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/calendar/XPCalendarDialog$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ void IsEnabledMessage(XPCalendarDialog xPCalendarDialog, FragmentManager fragmentManager, Date date, Date date2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        xPCalendarDialog.ColorUtilsCompanion(fragmentManager, date, null, date2);
        int i4 = Messages_gKt + 63;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 43;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(XPCalendarDialog xPCalendarDialog, Long l) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPCalendarDialog, "");
            CalendarDialogListener calendarDialogListener = xPCalendarDialog.ColorUtilsCompanion;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPCalendarDialog, "");
        CalendarDialogListener calendarDialogListener2 = xPCalendarDialog.ColorUtilsCompanion;
        if (calendarDialogListener2 != null) {
            Intrinsics.checkNotNull(l);
            calendarDialogListener2.ColorUtils(new Date(l.longValue()));
            int i3 = Messages_gKt + 21;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
        }
        return Unit.INSTANCE;
    }

    private void ColorUtilsCompanion(FragmentManager fragmentManager, Date date, Date date2, Date date3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(date3, "");
        this.IsEnabledMessage.setSelection(Long.valueOf(date3.getTime()));
        Date date4 = new Date(this.ColorUtils.getTimeInMillis());
        if (date.after(new Date(this.ColorUtils.getTimeInMillis()))) {
            date4 = new Date(this.ColorUtils.getTimeInMillis());
            int i2 = Messages_gKt + 125;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        }
        this.FlutterError.setStart(date.getTime());
        this.FlutterError.setEnd(date4.getTime());
        DateValidatorPointForward dateValidatorPointForwardFrom = DateValidatorPointForward.from(date.getTime());
        Intrinsics.checkNotNullExpressionValue(dateValidatorPointForwardFrom, "");
        DateValidatorPointBackward dateValidatorPointBackwardBefore = DateValidatorPointBackward.before(date4.getTime());
        Intrinsics.checkNotNullExpressionValue(dateValidatorPointBackwardBefore, "");
        this.FlutterError.setValidator(CompositeDateValidator.allOf(CollectionsKt.listOf((Object[]) new CalendarConstraints.DateValidator[]{dateValidatorPointForwardFrom, dateValidatorPointBackwardBefore})));
        this.IsEnabledMessage.setCalendarConstraints(this.FlutterError.build());
        MaterialDatePicker<Long> materialDatePickerBuild = this.IsEnabledMessage.build();
        Intrinsics.checkNotNullExpressionValue(materialDatePickerBuild, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.calendar.XPCalendarDialog$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 117;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Unit unitIsEnabledMessageCompanion = XPCalendarDialog.IsEnabledMessageCompanion(this.ColorUtils, (Long) obj);
                int i7 = IsEnabledMessageCompanion + 37;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        materialDatePickerBuild.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener() { // from class: br.com.xpinc.financecomponenents.calendar.XPCalendarDialog$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener
            public final void onPositiveButtonClick(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 73;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    XPCalendarDialog.IsEnabledMessage(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                XPCalendarDialog.IsEnabledMessage(function1, obj);
                int i6 = IsEnabledMessageCompanion + 3;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
        });
        materialDatePickerBuild.show(fragmentManager, "XPCalendarDialog");
    }

    public final void ColorUtilsCompanion(CalendarDialogListener calendarDialogListener) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(calendarDialogListener, "");
        this.ColorUtilsCompanion = calendarDialogListener;
        int i4 = Messages_gKt + 81;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
    }

    static {
        int i = ToggleMessage + 29;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(XPCalendarDialog xPCalendarDialog, Long l) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(xPCalendarDialog, l);
        int i4 = Messages_gKt + 61;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = Messages_gKt + 51;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
    }
}
