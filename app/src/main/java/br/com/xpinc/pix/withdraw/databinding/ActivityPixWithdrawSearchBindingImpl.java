package br.com.xpinc.pix.withdraw.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.pix.withdraw.BR;
import br.com.xpinc.pix.withdraw.R;
import br.com.xpinc.pix.withdraw.generated.callback.OnCheckedChangeListener;
import br.com.xpinc.pix.withdraw.generated.callback.OnClickListener;
import br.com.xpinc.pix.withdraw.generated.callback.OnItemClickListener;
import br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.textfield.SomaAutoCompleteTextView;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputDropdown;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityPixWithdrawSearchBindingImpl extends ActivityPixWithdrawSearchBinding implements OnCheckedChangeListener.Listener, OnItemClickListener.Listener, OnClickListener.Listener {
    private static final SparseIntArray ArtificialStackFrames;
    private static int ICustomTabsCallbackStub = 0;
    private static int ICustomTabsCallbackStubProxy = 0;
    private static int ICustomTabsCallback_Parcel = 1;
    private static int ICustomTabsServiceDefault = 1;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
    private final ConstraintLayout CoroutineDebuggingKt;
    private long ICustomTabsCallback;
    private final CompoundButton.OnCheckedChangeListener ICustomTabsCallbackDefault;
    private final AdapterView.OnItemClickListener WakelockPlusApiCodec;
    private final AdapterView.OnItemClickListener WakelockPlusApiCompanioncodec2;
    private final View.OnClickListener _BOUNDARY;
    private final CompoundButton.OnCheckedChangeListener _CREATION;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ArtificialStackFrames = sparseIntArray;
        sparseIntArray.put(R.id.Messages_gKt, 7);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 8);
        sparseIntArray.put(R.id.ToggleMessage, 9);
        sparseIntArray.put(R.id.IsEnabledMessage, 10);
        int i = ICustomTabsCallback_Parcel + 43;
        ICustomTabsCallbackStubProxy = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ActivityPixWithdrawSearchBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, WakelockPlusApiCompanionExternalSyntheticLambda0, ArtificialStackFrames));
    }

    private ActivityPixWithdrawSearchBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaAutoCompleteTextView) objArr[3], (SomaAutoCompleteTextView) objArr[1], (SomaButton) objArr[6], (SomaCheckBox) objArr[5], (SomaCheckBox) objArr[4], (SomaEditText) objArr[10], (SomaInputDropdown) objArr[2], (SomaInputDropdown) objArr[8], (SomaToolbar) objArr[7], (SomaInputLayout) objArr[9]);
        this.ICustomTabsCallback = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.CoroutineDebuggingKt = constraintLayout;
        constraintLayout.setTag(null);
        this.ColorUtils.setTag(null);
        this.FlutterError.setTag(null);
        this.IsEnabledMessage.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        this.WakelockPlusApi.setTag(null);
        setRootTag(view);
        this.ICustomTabsCallbackDefault = new OnCheckedChangeListener(this, 4);
        this.WakelockPlusApiCompanioncodec2 = new OnItemClickListener(this, 2);
        this._BOUNDARY = new OnClickListener(this);
        this._CREATION = new OnCheckedChangeListener(this, 3);
        this.WakelockPlusApiCodec = new OnItemClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsCallback = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsCallback != 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        r5 = br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBindingImpl.ICustomTabsCallbackStub + 113;
        br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBindingImpl.ICustomTabsServiceDefault = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if ((r5 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        r5 = 4 / 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (br.com.xpinc.pix.withdraw.BR.IsEnabledMessage == r5) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (br.com.xpinc.pix.withdraw.BR.IsEnabledMessage == r5) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        IsEnabledMessageCompanion((br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel) r6);
     */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean setVariable(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBindingImpl.ICustomTabsServiceDefault
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBindingImpl.ICustomTabsCallbackStub = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L17
            int r1 = br.com.xpinc.pix.withdraw.BR.IsEnabledMessage
            r3 = 59
            int r3 = r3 / r2
            if (r1 != r5) goto L22
            goto L1b
        L17:
            int r1 = br.com.xpinc.pix.withdraw.BR.IsEnabledMessage
            if (r1 != r5) goto L22
        L1b:
            br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel r6 = (br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel) r6
            r4.IsEnabledMessageCompanion(r6)
            r2 = 1
            goto L30
        L22:
            int r5 = br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBindingImpl.ICustomTabsCallbackStub
            int r5 = r5 + 113
            int r6 = r5 % 128
            br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBindingImpl.ICustomTabsServiceDefault = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L30
            r5 = 4
            int r5 = r5 / 3
        L30:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBindingImpl.setVariable(int, java.lang.Object):boolean");
    }

    @Override // br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBinding
    public final void IsEnabledMessageCompanion(PixWithdrawSearchViewModel pixWithdrawSearchViewModel) {
        this.ColorUtilsCompanion = pixWithdrawSearchViewModel;
        synchronized (this) {
            this.ICustomTabsCallback |= 8;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return FlutterError(i2);
        }
        int i4 = ICustomTabsServiceDefault;
        int i5 = i4 + 111;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        if (i == 1) {
            return ColorUtilsCompanion(i2);
        }
        if (i == 2) {
            return IsEnabledMessageCompanion(i2);
        }
        int i7 = i4 + 19;
        ICustomTabsCallbackStub = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    private boolean FlutterError(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallback |= 1;
        }
        return true;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallback |= 2;
        }
        return true;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallback |= 4;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBindingImpl.executeBindings():void");
    }

    @Override // br.com.xpinc.pix.withdraw.generated.callback.OnCheckedChangeListener.Listener
    public final void ColorUtils(int i, boolean z) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceDefault + 115;
        int i4 = i3 % 128;
        ICustomTabsCallbackStub = i4;
        if (i3 % 2 == 0 ? i == 3 : i == 5) {
            PixWithdrawSearchViewModel pixWithdrawSearchViewModel = this.ColorUtilsCompanion;
            if (pixWithdrawSearchViewModel != null) {
                pixWithdrawSearchViewModel.FlutterError(z);
                return;
            }
            return;
        }
        if (i == 4) {
            int i5 = i4 + 89;
            ICustomTabsServiceDefault = i5 % 128;
            if (i5 % 2 != 0) {
                PixWithdrawSearchViewModel pixWithdrawSearchViewModel2 = this.ColorUtilsCompanion;
                if (pixWithdrawSearchViewModel2 != null) {
                    Object[] objArr = {pixWithdrawSearchViewModel2, Boolean.valueOf(z)};
                    PixWithdrawSearchViewModel.ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -1519711900, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), objArr, 1519711901, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
                    return;
                }
                return;
            }
            PixWithdrawSearchViewModel pixWithdrawSearchViewModel3 = this.ColorUtilsCompanion;
            throw null;
        }
    }

    @Override // br.com.xpinc.pix.withdraw.generated.callback.OnItemClickListener.Listener
    public final void ColorUtils(int i, AdapterView adapterView, int i2) {
        PixWithdrawSearchViewModel pixWithdrawSearchViewModel;
        int i3 = 2 % 2;
        if (i == 1) {
            PixWithdrawSearchViewModel pixWithdrawSearchViewModel2 = this.ColorUtilsCompanion;
            if (pixWithdrawSearchViewModel2 != null) {
                int i4 = ICustomTabsServiceDefault + 69;
                ICustomTabsCallbackStub = i4 % 128;
                int i5 = i4 % 2;
                if (adapterView != null) {
                    adapterView.getItemAtPosition(i2);
                    pixWithdrawSearchViewModel2.FlutterError(adapterView.getItemAtPosition(i2));
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2 || (pixWithdrawSearchViewModel = this.ColorUtilsCompanion) == null) {
            return;
        }
        int i6 = ICustomTabsServiceDefault + 19;
        ICustomTabsCallbackStub = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 4 / 0;
            if (adapterView == null) {
                return;
            }
        } else if (adapterView == null) {
            return;
        }
        adapterView.getItemAtPosition(i2);
        pixWithdrawSearchViewModel.ColorUtils(adapterView.getItemAtPosition(i2));
    }

    @Override // br.com.xpinc.pix.withdraw.generated.callback.OnClickListener.Listener
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 93;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawSearchViewModel pixWithdrawSearchViewModel = this.ColorUtilsCompanion;
        if (pixWithdrawSearchViewModel != null) {
            int i4 = ICustomTabsServiceDefault + 73;
            ICustomTabsCallbackStub = i4 % 128;
            int i5 = i4 % 2;
            pixWithdrawSearchViewModel.ArtificialStackFrames();
            int i6 = ICustomTabsServiceDefault + 63;
            ICustomTabsCallbackStub = i6 % 128;
            int i7 = i6 % 2;
        }
    }
}
