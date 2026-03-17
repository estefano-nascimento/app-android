package br.com.xpinc.stock.commonsui.calendar.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.stock.commonsui.R;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.DayVO;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter;
import br.com.xpinc.stock.commonsui.databinding.CalendarDialogBottomSheetBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.DaggerBottomSheetDialogFragment;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.common.primitives.ImmutableDoubleArray;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00192\b\u0010\b\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001f¢\u0006\u0004\b\u001a\u0010 R\u0018\u0010\u001a\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\u0016\u0010\u0016\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\"R\"\u0010%\u001a\u00020$8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010\u0018\u001a\u00020!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0018\u0010,\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010+R\u0016\u0010#\u001a\u00020-8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b,\u0010."}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/dialog/XPCalendarDialog;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/DaggerBottomSheetDialogFragment;", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$OnDateSelected;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "onCancel", "(Landroid/content/DialogInterface;)V", "", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/DayVO;", "ColorUtilsCompanion", "(Ljava/util/List;)V", "ColorUtils", "Landroidx/fragment/app/FragmentManager;", "IsEnabledMessageCompanion", "(Landroidx/fragment/app/FragmentManager;)V", "", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/commonsui/calendar/dialog/CalendarDialogListener;", "(Lbr/com/xpinc/stock/commonsui/calendar/dialog/CalendarDialogListener;)V", "Ljava/util/Date;", "Ljava/util/Date;", "IsEnabledMessage", "Ljava/text/SimpleDateFormat;", "dateFormat", "Ljava/text/SimpleDateFormat;", "getDateFormat", "()Ljava/text/SimpleDateFormat;", "setDateFormat", "(Ljava/text/SimpleDateFormat;)V", "Lbr/com/xpinc/stock/commonsui/calendar/dialog/CalendarDialogListener;", "FlutterError", "Lbr/com/xpinc/stock/commonsui/databinding/CalendarDialogBottomSheetBinding;", "Lbr/com/xpinc/stock/commonsui/databinding/CalendarDialogBottomSheetBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPCalendarDialog extends DaggerBottomSheetDialogFragment implements CalendarAdapter.OnDateSelected {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private CalendarDialogListener FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private CalendarDialogBottomSheetBinding IsEnabledMessage;
    private Date IsEnabledMessageCompanion;

    @Inject
    public SimpleDateFormat dateFormat;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Date ColorUtilsCompanion = new Date();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Date ColorUtils = new Date();

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~i2;
        int i9 = ~i5;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i8 | i6 | i5);
        int i12 = (~(i5 | i6)) | (~(i7 | i9)) | i8;
        int i13 = i2 + i6 + i3 + (62936680 * i4) + ((-2032430997) * i);
        int i14 = i13 * i13;
        int i15 = ((-476632153) * i2) + 797966336 + (1756943451 * i6) + (i10 * (-1030695846)) + ((-1030695846) * i11) + (1030695846 * i12) + ((-1507328000) * i3) + ((-264241152) * i4) + ((-222822400) * i) + (2040594432 * i14);
        int i16 = ((i2 * 1175661207) - 43826732) + (i6 * 1175659659) + (i10 * (-774)) + (i11 * (-774)) + (i12 * 774) + (i3 * 1175660433) + (i4 * 1188219112) + (i * (-816965221)) + (i14 * 1798373376);
        int i17 = i15 + (i16 * i16 * 914292736);
        return i17 != 1 ? i17 != 2 ? FlutterError(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/dialog/XPCalendarDialog$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final SimpleDateFormat getDateFormat() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 47;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        SimpleDateFormat simpleDateFormat = this.dateFormat;
        if (simpleDateFormat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 55;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return simpleDateFormat;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CalendarDialogBottomSheetBinding calendarDialogBottomSheetBindingColorUtils = CalendarDialogBottomSheetBinding.ColorUtils(p0.cloneInContext(getActivity()), p1);
        this.IsEnabledMessage = calendarDialogBottomSheetBindingColorUtils;
        Object obj = null;
        if (calendarDialogBottomSheetBindingColorUtils == null) {
            int i2 = ToggleMessageCompanion + 99;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                int i4 = 53 / 0;
            }
            calendarDialogBottomSheetBindingColorUtils = null;
        }
        CoordinatorLayout coordinatorLayoutIsEnabledMessageCompanion = calendarDialogBottomSheetBindingColorUtils.IsEnabledMessageCompanion();
        int i5 = WakelockPlusApiCompanion + 35;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return coordinatorLayoutIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(XPCalendarDialog xPCalendarDialog) {
        CoordinatorLayout coordinatorLayout;
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPCalendarDialog, "");
        Dialog dialog = xPCalendarDialog.getDialog();
        if (dialog != null) {
            coordinatorLayout = (CoordinatorLayout) dialog.findViewById(R.id.ToggleMessage);
        } else {
            int i2 = WakelockPlusApiCompanion + 21;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            coordinatorLayout = null;
        }
        if (coordinatorLayout != null) {
            int i4 = ToggleMessageCompanion + 63;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                parent.hashCode();
                throw null;
            }
            constraintLayout = (ConstraintLayout) coordinatorLayout.findViewById(R.id.ColorUtilsCompanion);
            int i5 = ToggleMessageCompanion + 9;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            constraintLayout = null;
        }
        BottomSheetBehavior bottomSheetBehaviorFrom = constraintLayout != null ? BottomSheetBehavior.from(constraintLayout) : null;
        parent = coordinatorLayout != null ? coordinatorLayout.getParent() : null;
        Intrinsics.checkNotNull(parent, "");
        BottomSheetBehavior.from((View) parent).setPeekHeight(coordinatorLayout.getHeight());
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setPeekHeight(coordinatorLayout.getHeight());
        }
        coordinatorLayout.getParent().requestLayout();
    }

    private static final void FlutterError(XPCalendarDialog xPCalendarDialog) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPCalendarDialog, "");
        Dialog dialog = xPCalendarDialog.getDialog();
        if (dialog != null) {
            int i4 = ToggleMessageCompanion + 125;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            dialog.cancel();
            if (i5 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onViewCreated(android.view.View r5, android.os.Bundle r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog.WakelockPlusApiCompanion
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            super.onViewCreated(r5, r6)
            br.com.xpinc.stock.commonsui.databinding.CalendarDialogBottomSheetBinding r5 = r4.IsEnabledMessage
            r6 = 19
            int r6 = r6 / 0
            if (r5 != 0) goto L2e
            goto L2a
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            super.onViewCreated(r5, r6)
            br.com.xpinc.stock.commonsui.databinding.CalendarDialogBottomSheetBinding r5 = r4.IsEnabledMessage
            if (r5 != 0) goto L2e
        L2a:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r5 = r2
        L2e:
            br.com.xpinc.stock.commonsui.calendar.component.presentation.XPCalendarView r5 = r5.FlutterError
            r6 = r4
            br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter$OnDateSelected r6 = (br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.OnDateSelected) r6
            r5.setDateSelectListener(r6)
            br.com.xpinc.stock.commonsui.databinding.CalendarDialogBottomSheetBinding r5 = r4.IsEnabledMessage
            if (r5 != 0) goto L47
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            int r5 = br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog.WakelockPlusApiCompanion
            int r5 = r5 + 75
            int r6 = r5 % 128
            br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog.ToggleMessageCompanion = r6
            int r5 = r5 % r0
            r5 = r2
        L47:
            br.com.xpinc.stock.commonsui.calendar.component.presentation.XPCalendarView r5 = r5.FlutterError
            java.util.Date r6 = r4.ColorUtils
            r5.setRangeSelected(r6, r6)
            r4.ColorUtils()
            br.com.xpinc.stock.commonsui.databinding.CalendarDialogBottomSheetBinding r5 = r4.IsEnabledMessage
            if (r5 != 0) goto L6c
            int r5 = br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog.ToggleMessageCompanion
            int r5 = r5 + 107
            int r6 = r5 % 128
            br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog.WakelockPlusApiCompanion = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L68
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r5 = 11
            int r5 = r5 / 0
            goto L6b
        L68:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
        L6b:
            r5 = r2
        L6c:
            br.com.xpinc.stock.commonsui.calendar.component.presentation.XPCalendarView r5 = r5.FlutterError
            java.util.Date r6 = r4.ColorUtilsCompanion
            java.util.Date r1 = r4.IsEnabledMessageCompanion
            r5.setSelectableRange(r6, r1)
            android.app.Dialog r5 = r4.getDialog()
            if (r5 == 0) goto L83
            br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog$$ExternalSyntheticLambda0 r6 = new br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog$$ExternalSyntheticLambda0
            r6.<init>()
            r5.setOnShowListener(r6)
        L83:
            br.com.xpinc.stock.commonsui.databinding.CalendarDialogBottomSheetBinding r5 = r4.IsEnabledMessage
            if (r5 != 0) goto L9b
            int r5 = br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog.ToggleMessageCompanion
            int r5 = r5 + 33
            int r6 = r5 % 128
            br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog.WakelockPlusApiCompanion = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L97
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r5 = r2
            goto L9b
        L97:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            throw r2
        L9b:
            com.xpinc.soma.buttons.SomaButton r5 = r5.IsEnabledMessageCompanion
            br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog$$ExternalSyntheticLambda1 r6 = new br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog$$ExternalSyntheticLambda1
            r6.<init>()
            r5.setOnClickListener(r6)
            br.com.xpinc.stock.commonsui.databinding.CalendarDialogBottomSheetBinding r5 = r4.IsEnabledMessage
            if (r5 != 0) goto Lb6
            int r5 = br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog.ToggleMessageCompanion
            int r5 = r5 + 117
            int r6 = r5 % 128
            br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog.WakelockPlusApiCompanion = r6
            int r5 = r5 % r0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto Lb7
        Lb6:
            r2 = r5
        Lb7:
            com.xpinc.soma.buttons.SomaButton r5 = r2.IsEnabledMessage
            br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog$$ExternalSyntheticLambda2 r6 = new br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog$$ExternalSyntheticLambda2
            r6.<init>()
            r5.setOnClickListener(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    private static final void IsEnabledMessage(XPCalendarDialog xPCalendarDialog) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPCalendarDialog, "");
            CalendarDialogListener calendarDialogListener = xPCalendarDialog.FlutterError;
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPCalendarDialog, "");
        CalendarDialogListener calendarDialogListener2 = xPCalendarDialog.FlutterError;
        if (calendarDialogListener2 != null) {
            calendarDialogListener2.ColorUtils(xPCalendarDialog.ColorUtils);
            int i3 = WakelockPlusApiCompanion + 103;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        xPCalendarDialog.dismiss();
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPCalendarDialog xPCalendarDialog = (XPCalendarDialog) objArr[0];
        DialogInterface dialogInterface = (DialogInterface) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dialogInterface, "");
        super.onCancel(dialogInterface);
        xPCalendarDialog.ColorUtils = new Date();
        int i2 = ToggleMessageCompanion + 125;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.OnDateSelected
    public final void ColorUtilsCompanion(List<DayVO> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = new Date(((DayVO) CollectionsKt.last((List) p0)).getTime());
        ColorUtils();
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 121;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        CalendarDialogBottomSheetBinding calendarDialogBottomSheetBinding = this.IsEnabledMessage;
        if (calendarDialogBottomSheetBinding == null) {
            int i5 = i2 + 121;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            calendarDialogBottomSheetBinding = null;
        }
        calendarDialogBottomSheetBinding.ToggleMessageCompanion.setText(getDateFormat().format(Long.valueOf(this.ColorUtils.getTime())));
    }

    public final void IsEnabledMessageCompanion(FragmentManager p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        show(p0, "XPCalendarDialog");
        int i4 = WakelockPlusApiCompanion + 21;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(FragmentManager p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            isAdded();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (isAdded()) {
            return;
        }
        super.show(p0, p1);
        int i3 = WakelockPlusApiCompanion + 65;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPCalendarDialog xPCalendarDialog = (XPCalendarDialog) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(xPCalendarDialog);
                Callback.onClick_exit();
                return null;
            }
            IsEnabledMessage(xPCalendarDialog);
            Callback.onClick_exit();
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        XPCalendarDialog xPCalendarDialog = (XPCalendarDialog) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = ImmutableDoubleArray.Builder.IsEnabledMessage();
            IsEnabledMessageCompanion(ImmutableDoubleArray.Builder.IsEnabledMessage(), -2089829824, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage, 2089829825, new Object[]{xPCalendarDialog, view});
            return null;
        }
        int iIsEnabledMessage2 = ImmutableDoubleArray.Builder.IsEnabledMessage();
        IsEnabledMessageCompanion(ImmutableDoubleArray.Builder.IsEnabledMessage(), -2089829824, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage2, 2089829825, new Object[]{xPCalendarDialog, view});
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(CalendarDialogListener p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = p0;
        int i4 = WakelockPlusApiCompanion + 73;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setDateFormat(SimpleDateFormat simpleDateFormat) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simpleDateFormat, "");
        this.dateFormat = simpleDateFormat;
        int i4 = WakelockPlusApiCompanion + 15;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface p0) {
        int iIsEnabledMessage = ImmutableDoubleArray.Builder.IsEnabledMessage();
        IsEnabledMessageCompanion(ImmutableDoubleArray.Builder.IsEnabledMessage(), 1942530561, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage, -1942530559, new Object[]{this, p0});
    }

    private static /* synthetic */ void ColorUtils(XPCalendarDialog xPCalendarDialog, View view) {
        int iIsEnabledMessage = ImmutableDoubleArray.Builder.IsEnabledMessage();
        IsEnabledMessageCompanion(ImmutableDoubleArray.Builder.IsEnabledMessage(), -2089829824, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage, 2089829825, new Object[]{xPCalendarDialog, view});
    }

    private static /* synthetic */ void FlutterError(XPCalendarDialog xPCalendarDialog, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(xPCalendarDialog);
                return;
            }
            FlutterError(xPCalendarDialog);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    static {
        int i = Messages_gKt + 25;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(XPCalendarDialog xPCalendarDialog) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPCalendarDialog);
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(XPCalendarDialog xPCalendarDialog, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPCalendarDialog, view);
        if (i3 == 0) {
            int i4 = 41 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(XPCalendarDialog xPCalendarDialog, View view) {
        int iIsEnabledMessage = ImmutableDoubleArray.Builder.IsEnabledMessage();
        IsEnabledMessageCompanion(ImmutableDoubleArray.Builder.IsEnabledMessage(), -1211477986, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage, 1211477986, new Object[]{xPCalendarDialog, view});
    }
}
