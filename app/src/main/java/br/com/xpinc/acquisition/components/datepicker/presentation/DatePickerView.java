package br.com.xpinc.acquisition.components.datepicker.presentation;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.widget.DatePicker;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import java.util.Calendar;
import java.util.GregorianCalendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001cB#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/acquisition/components/datepicker/presentation/DatePickerView;", "Landroidx/fragment/app/DialogFragment;", "Landroid/app/DatePickerDialog$OnDateSetListener;", "Landroidx/fragment/app/FragmentManager;", "p0", "Lkotlin/Function1;", "", "", "p1", "<init>", "(Landroidx/fragment/app/FragmentManager;Lkotlin/jvm/functions/Function1;)V", "Landroid/os/Bundle;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/widget/DatePicker;", "", "p2", "p3", "onDateSet", "(Landroid/widget/DatePicker;III)V", "IsEnabledMessage", "()V", "ColorUtilsCompanion", "Landroidx/fragment/app/FragmentManager;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DatePickerView extends DialogFragment implements DatePickerDialog.OnDateSetListener {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private final FragmentManager ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function1<Long, Unit> ColorUtils;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/components/datepicker/presentation/DatePickerView$Companion;", "", "<init>", "()V", "Landroidx/fragment/app/FragmentManager;", "p0", "Lkotlin/Function1;", "", "", "p1", "Lbr/com/xpinc/acquisition/components/datepicker/presentation/DatePickerView;", "IsEnabledMessage", "(Landroidx/fragment/app/FragmentManager;Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/acquisition/components/datepicker/presentation/DatePickerView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static DatePickerView IsEnabledMessage(FragmentManager p0, Function1<? super Long, Unit> p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            DatePickerView datePickerView = new DatePickerView(p0, p1);
            int i2 = ColorUtils + 111;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 19 / 0;
            }
            return datePickerView;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DatePickerView(FragmentManager fragmentManager, Function1<? super Long, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = fragmentManager;
        this.ColorUtils = function1;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(requireContext(), this, calendar.get(1), calendar.get(2), calendar.get(5));
        int i2 = ToggleMessage + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return datePickerDialog;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public final void onDateSet(DatePicker p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.invoke(Long.valueOf(new GregorianCalendar(p1, p2, p3).getTimeInMillis()));
        int i2 = IsEnabledMessage + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            super.show(this.ColorUtilsCompanion, (String) null);
        } else {
            super.show(this.ColorUtilsCompanion, (String) null);
            throw null;
        }
    }

    static {
        int i = ColorUtils + 77;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
