package br.com.xpinc.stock.commonsui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commonsui.BR;
import br.com.xpinc.stock.commonsui.R;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.DayVO;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.XPCalendarView;
import br.com.xpinc.stock.commonsui.calendar.view.presentation.CalendarViewModel;
import br.com.xpinc.stock.commonsui.generated.callback.OnDateSelected;
import br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityCalendarViewBindingImpl extends ActivityCalendarViewBinding implements OnDateSelected.Listener {
    private static final SparseIntArray ArtificialStackFrames;
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallback = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
    private static int _BOUNDARY = 1;
    private static int _CREATION = 1;
    private final CalendarAdapter.OnDateSelected WakelockPlusApiCodec;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ArtificialStackFrames = sparseIntArray;
        sparseIntArray.put(R.id.ICustomTabsService_Parcel, 5);
        sparseIntArray.put(R.id.IPostMessageServiceDefault, 6);
        sparseIntArray.put(R.id.ICustomTabsServiceStubProxy, 7);
        sparseIntArray.put(R.id._CREATION, 8);
        sparseIntArray.put(R.id.IPostMessageServiceStub, 9);
        int i = _CREATION + 91;
        ICustomTabsCallback = i % 128;
        int i2 = i % 2;
    }

    public ActivityCalendarViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 10, WakelockPlusApiCompanionExternalSyntheticLambda1, ArtificialStackFrames));
    }

    private ActivityCalendarViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPButtonStock) objArr[4], (XPCalendarView) objArr[3], (RecyclerView) objArr[8], (TextView) objArr[2], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[1], (TextView) objArr[6], (View) objArr[9]);
        this.WakelockPlusApiCompanioncodec2 = -1L;
        this.ColorUtilsCompanion.setTag(null);
        this.IsEnabledMessage.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = constraintLayout;
        constraintLayout.setTag(null);
        this.ColorUtils.setTag(null);
        this.WakelockPlusApi.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCodec = new OnDateSelected(this);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanioncodec2 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 87;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApi != i) {
            return false;
        }
        int i5 = CoroutineDebuggingKt + 71;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        FlutterError((CalendarViewModel) obj);
        return true;
    }

    @Override // br.com.xpinc.stock.commonsui.databinding.ActivityCalendarViewBinding
    public final void FlutterError(CalendarViewModel calendarViewModel) {
        this.FlutterError = calendarViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 8;
        }
        notifyPropertyChanged(BR.WakelockPlusApi);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = CoroutineDebuggingKt + 51;
        int i5 = i4 % 128;
        _BOUNDARY = i5;
        int i6 = i4 % 2;
        if (i == 0) {
            return ColorUtilsCompanion(i2);
        }
        if (i == 1) {
            return IsEnabledMessageCompanion(i2);
        }
        int i7 = i5 + 63;
        int i8 = i7 % 128;
        CoroutineDebuggingKt = i8;
        if (i7 % 2 == 0 ? i == 2 : i == 5) {
            return ColorUtils(i2);
        }
        int i9 = i8 + 109;
        _BOUNDARY = i9 % 128;
        return i9 % 2 == 0;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 1;
        }
        return true;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 2;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 4;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r19 = this;
            r1 = r19
            monitor-enter(r19)
            long r2 = r1.WakelockPlusApiCompanioncodec2     // Catch: java.lang.Throwable -> La6
            r4 = 0
            r1.WakelockPlusApiCompanioncodec2 = r4     // Catch: java.lang.Throwable -> La6
            monitor-exit(r19)
            br.com.xpinc.stock.commonsui.calendar.view.presentation.CalendarViewModel r0 = r1.FlutterError
            r6 = 31
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 26
            r9 = 28
            r11 = 0
            r12 = 25
            r14 = 0
            if (r6 == 0) goto L76
            long r15 = r2 & r12
            int r6 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r6 == 0) goto L35
            if (r0 == 0) goto L28
            androidx.lifecycle.MutableLiveData r6 = r0.ColorUtils()
            goto L29
        L28:
            r6 = r14
        L29:
            r1.updateLiveDataRegistration(r11, r6)
            if (r6 == 0) goto L35
            java.lang.Object r6 = r6.getValue()
            java.lang.String r6 = (java.lang.String) r6
            goto L36
        L35:
            r6 = r14
        L36:
            long r15 = r2 & r7
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L51
            if (r0 == 0) goto L43
            androidx.lifecycle.MutableLiveData r15 = r0.IsEnabledMessageCompanion()
            goto L44
        L43:
            r15 = r14
        L44:
            r11 = 1
            r1.updateLiveDataRegistration(r11, r15)
            if (r15 == 0) goto L51
            java.lang.Object r11 = r15.getValue()
            java.lang.String r11 = (java.lang.String) r11
            goto L52
        L51:
            r11 = r14
        L52:
            long r17 = r2 & r9
            int r15 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r15 == 0) goto L74
            if (r0 == 0) goto L5f
            androidx.lifecycle.MutableLiveData r0 = r0.FlutterError()
            goto L60
        L5f:
            r0 = r14
        L60:
            r15 = 2
            r1.updateLiveDataRegistration(r15, r0)
            if (r0 == 0) goto L6d
            java.lang.Object r0 = r0.getValue()
            r14 = r0
            java.lang.Boolean r14 = (java.lang.Boolean) r14
        L6d:
            boolean r0 = androidx.databinding.ViewDataBinding.safeUnbox(r14)
            r14 = r11
            r11 = r0
            goto L78
        L74:
            r14 = r11
            goto L77
        L76:
            r6 = r14
        L77:
            r11 = 0
        L78:
            long r9 = r9 & r2
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 == 0) goto L82
            br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock r0 = r1.ColorUtilsCompanion
            r0.setButtonEnabled(r11)
        L82:
            r9 = 16
            long r9 = r9 & r2
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 == 0) goto L90
            br.com.xpinc.stock.commonsui.calendar.component.presentation.XPCalendarView r0 = r1.IsEnabledMessage
            br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter$OnDateSelected r9 = r1.WakelockPlusApiCodec
            br.com.xpinc.stock.commonsui.calendar.component.presentation.BindingAdapters.IsEnabledMessageCompanion(r0, r9)
        L90:
            long r9 = r2 & r12
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 == 0) goto L9b
            android.widget.TextView r0 = r1.ColorUtils
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r6)
        L9b:
            long r2 = r2 & r7
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto La5
            android.widget.TextView r0 = r1.WakelockPlusApi
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r14)
        La5:
            return
        La6:
            r0 = move-exception
            monitor-exit(r19)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.databinding.ActivityCalendarViewBindingImpl.executeBindings():void");
    }

    @Override // br.com.xpinc.stock.commonsui.generated.callback.OnDateSelected.Listener
    public final void FlutterError(List<DayVO> list) {
        int i = 2 % 2;
        CalendarViewModel calendarViewModel = this.FlutterError;
        if (calendarViewModel != null) {
            int i2 = CoroutineDebuggingKt + 11;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            calendarViewModel.IsEnabledMessageCompanion(list);
            int i4 = _BOUNDARY + 115;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = CoroutineDebuggingKt + 3;
        _BOUNDARY = i6 % 128;
        int i7 = i6 % 2;
    }
}
