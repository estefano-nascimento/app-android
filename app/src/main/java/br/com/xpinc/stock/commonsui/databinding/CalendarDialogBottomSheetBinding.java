package br.com.xpinc.stock.commonsui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.commonsui.R;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.XPCalendarView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class CalendarDialogBottomSheetBinding implements ViewBinding {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public final CoordinatorLayout ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final XPCalendarView FlutterError;
    public final SomaButton IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    private final CoordinatorLayout ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        CoordinatorLayout coordinatorLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return coordinatorLayoutIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CalendarDialogBottomSheetBinding(CoordinatorLayout coordinatorLayout, ConstraintLayout constraintLayout, SomaButton somaButton, SomaButton somaButton2, XPCalendarView xPCalendarView, CoordinatorLayout coordinatorLayout2, SomaTextView somaTextView) {
        this.ToggleMessage = coordinatorLayout;
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = somaButton;
        this.IsEnabledMessage = somaButton2;
        this.FlutterError = xPCalendarView;
        this.ColorUtils = coordinatorLayout2;
        this.ToggleMessageCompanion = somaTextView;
    }

    public static CalendarDialogBottomSheetBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        CalendarDialogBottomSheetBinding calendarDialogBottomSheetBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false));
        int i4 = WakelockPlusApi + 11;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return calendarDialogBottomSheetBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static CalendarDialogBottomSheetBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ColorUtilsCompanion;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i4);
        if (constraintLayout != null) {
            i4 = R.id.IsEnabledMessageCompanion;
            SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i4);
            if (somaButton != null) {
                int i5 = WakelockPlusApi + 45;
                WakelockPlusApiCompanion = i5 % 128;
                int i6 = i5 % 2;
                i4 = R.id.IsEnabledMessage;
                SomaButton somaButton2 = (SomaButton) ViewBindings.findChildViewById(view, i4);
                if (somaButton2 != null) {
                    int i7 = WakelockPlusApi + 1;
                    WakelockPlusApiCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    i4 = R.id.ToggleMessageCompanion;
                    XPCalendarView xPCalendarView = (XPCalendarView) ViewBindings.findChildViewById(view, i4);
                    if (xPCalendarView != null) {
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                        i4 = R.id.ICustomTabsCallbackStubProxy;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                        if (somaTextView != null) {
                            CalendarDialogBottomSheetBinding calendarDialogBottomSheetBinding = new CalendarDialogBottomSheetBinding(coordinatorLayout, constraintLayout, somaButton, somaButton2, xPCalendarView, coordinatorLayout, somaTextView);
                            int i9 = WakelockPlusApiCompanion + 17;
                            WakelockPlusApi = i9 % 128;
                            if (i9 % 2 != 0) {
                                return calendarDialogBottomSheetBinding;
                            }
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final CoordinatorLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 11;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        CoordinatorLayout coordinatorLayout = this.ToggleMessage;
        int i5 = i2 + 107;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return coordinatorLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
