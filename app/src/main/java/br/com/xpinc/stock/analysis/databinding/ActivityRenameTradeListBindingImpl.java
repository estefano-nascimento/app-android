package br.com.xpinc.stock.analysis.databinding;

import android.text.Editable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xpinc.stock.analysis.BR;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.generated.callback.AfterTextChanged;
import br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityRenameTradeListBindingImpl extends ActivityRenameTradeListBinding implements AfterTextChanged.Listener {
    private static int ArtificialStackFrames = 1;
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final TextViewBindingAdapter.AfterTextChanged ToggleMessage;
    private final TextViewBindingAdapter.AfterTextChanged WakelockPlusApiCompanion;
    private long WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityService_Parcel, 3);
        sparseIntArray.put(R.id.ColorUtils, 4);
        int i = ArtificialStackFrames + 113;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public ActivityRenameTradeListBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, Messages_gKt, WakelockPlusApi));
    }

    private ActivityRenameTradeListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaLoadingButton) objArr[4], (ConstraintLayout) objArr[0], (TextInputEditText) objArr[2], (TextInputEditText) objArr[1], (SomaToolbar) objArr[3]);
        this.WakelockPlusApiCompanioncodec2 = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        this.FlutterError.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        setRootTag(view);
        this.ToggleMessage = new AfterTextChanged(this, 2);
        this.WakelockPlusApiCompanion = new AfterTextChanged(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 = 8L;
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            if (BR.IsEnabledMessageCompanion != i) {
                return false;
            }
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            ColorUtilsCompanion((RenameWatchlistViewModel) obj);
            return true;
        }
        int i6 = BR.IsEnabledMessageCompanion;
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.databinding.ActivityRenameTradeListBinding
    public final void ColorUtilsCompanion(RenameWatchlistViewModel renameWatchlistViewModel) {
        this.IsEnabledMessage = renameWatchlistViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 4;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = i4 + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        if (i == 0) {
            return IsEnabledMessage(i2);
        }
        int i6 = i4 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
        if (i != 1) {
            int i8 = i4 + 21;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        boolean zFlutterError = FlutterError(i2);
        int i10 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i10 % 128;
        int i11 = i10 % 2;
        return zFlutterError;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 1;
        }
        return true;
    }

    private boolean FlutterError(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.WakelockPlusApiCompanioncodec2     // Catch: java.lang.Throwable -> L7b
            r2 = 0
            r13.WakelockPlusApiCompanioncodec2 = r2     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r13)
            br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel r4 = r13.IsEnabledMessage
            r5 = 15
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r6 = 14
            r8 = 13
            r10 = 0
            if (r5 == 0) goto L4f
            long r11 = r0 & r8
            int r5 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r5 == 0) goto L31
            if (r4 == 0) goto L23
            androidx.lifecycle.MutableLiveData r5 = r4.ColorUtils()
            goto L24
        L23:
            r5 = r10
        L24:
            r11 = 0
            r13.updateLiveDataRegistration(r11, r5)
            if (r5 == 0) goto L31
            java.lang.Object r5 = r5.getValue()
            java.lang.String r5 = (java.lang.String) r5
            goto L32
        L31:
            r5 = r10
        L32:
            long r11 = r0 & r6
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 == 0) goto L4d
            if (r4 == 0) goto L3f
            androidx.lifecycle.MutableLiveData r4 = r4.FlutterError()
            goto L40
        L3f:
            r4 = r10
        L40:
            r11 = 1
            r13.updateLiveDataRegistration(r11, r4)
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = (java.lang.String) r4
            goto L51
        L4d:
            r4 = r10
            goto L51
        L4f:
            r4 = r10
            r5 = r4
        L51:
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L5b
            com.google.android.material.textfield.TextInputEditText r6 = r13.FlutterError
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r6, r4)
        L5b:
            r6 = 8
            long r6 = r6 & r0
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 == 0) goto L70
            com.google.android.material.textfield.TextInputEditText r4 = r13.FlutterError
            androidx.databinding.adapters.TextViewBindingAdapter$AfterTextChanged r6 = r13.ToggleMessage
            androidx.databinding.adapters.TextViewBindingAdapter.setTextWatcher(r4, r10, r10, r6, r10)
            com.google.android.material.textfield.TextInputEditText r4 = r13.ColorUtilsCompanion
            androidx.databinding.adapters.TextViewBindingAdapter$AfterTextChanged r6 = r13.WakelockPlusApiCompanion
            androidx.databinding.adapters.TextViewBindingAdapter.setTextWatcher(r4, r10, r10, r6, r10)
        L70:
            long r0 = r0 & r8
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L7a
            com.google.android.material.textfield.TextInputEditText r0 = r13.ColorUtilsCompanion
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r5)
        L7a:
            return
        L7b:
            r0 = move-exception
            monitor-exit(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.databinding.ActivityRenameTradeListBindingImpl.executeBindings():void");
    }

    @Override // br.com.xpinc.stock.analysis.generated.callback.AfterTextChanged.Listener
    public final void ColorUtils(int i, Editable editable) {
        int i2 = 2 % 2;
        if (i == 1) {
            RenameWatchlistViewModel renameWatchlistViewModel = this.IsEnabledMessage;
            if (renameWatchlistViewModel == null || editable == null) {
                return;
            }
            renameWatchlistViewModel.ColorUtils(editable.toString());
            return;
        }
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i4 = i3 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        if (i == 2) {
            int i6 = i3 + 9;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
            int i7 = i6 % 2;
            RenameWatchlistViewModel renameWatchlistViewModel2 = this.IsEnabledMessage;
            if (renameWatchlistViewModel2 != null) {
                int i8 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 39 / 0;
                    if (editable == null) {
                        return;
                    }
                } else if (editable == null) {
                    return;
                }
                renameWatchlistViewModel2.IsEnabledMessageCompanion(editable.toString());
            }
        }
    }
}
