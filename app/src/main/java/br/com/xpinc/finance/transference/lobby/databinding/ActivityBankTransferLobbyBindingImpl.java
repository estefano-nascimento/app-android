package br.com.xpinc.finance.transference.lobby.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.lobby.BR;
import br.com.xpinc.finance.transference.lobby.R;
import br.com.xpinc.finance.transference.lobby.generated.callback.OnClickListener;
import br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel;
import br.com.xpinc.financecomponenents.cell.FinanceCellBetweenMyXpAccountsView;
import com.xpinc.soma.cells.SomaCellItemView;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityBankTransferLobbyBindingImpl extends ActivityBankTransferLobbyBinding implements OnClickListener.Listener {
    private static int CoroutineDebuggingKt = 0;
    private static final SparseIntArray Messages_gKt;
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 0;
    private static int _BOUNDARY = 1;
    private long ArtificialStackFrames;
    private final View.OnClickListener ToggleMessage;
    private final View.OnClickListener WakelockPlusApi;
    private final LinearLayout WakelockPlusApiCodec;
    private final View.OnClickListener WakelockPlusApiCompanion;
    private final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessage, 5);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public ActivityBankTransferLobbyBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, ToggleMessageCompanion, Messages_gKt));
    }

    private ActivityBankTransferLobbyBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (FinanceCellBetweenMyXpAccountsView) objArr[4], (SomaCellItemView) objArr[3], (SomaCellItemView) objArr[2], (SomaToolbar) objArr[5]);
        this.ArtificialStackFrames = -1L;
        this.IsEnabledMessage.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.WakelockPlusApiCodec = linearLayout;
        linearLayout.setTag(null);
        SomaTextView somaTextView = (SomaTextView) objArr[1];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaTextView;
        somaTextView.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
        setRootTag(view);
        this.ToggleMessage = new OnClickListener(this, 3);
        this.WakelockPlusApiCompanion = new OnClickListener(this, 1);
        this.WakelockPlusApi = new OnClickListener(this, 2);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ArtificialStackFrames = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ArtificialStackFrames != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 11;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            if (BR.FlutterError != i) {
                return false;
            }
            int i4 = _BOUNDARY + 61;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
            FlutterError((BankTransferLobbyViewModel) obj);
            return true;
        }
        int i6 = BR.FlutterError;
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.lobby.databinding.ActivityBankTransferLobbyBinding
    public final void FlutterError(BankTransferLobbyViewModel bankTransferLobbyViewModel) {
        this.FlutterError = bankTransferLobbyViewModel;
        synchronized (this) {
            this.ArtificialStackFrames |= 32;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return IsEnabledMessageCompanion(i2);
        }
        if (i == 1) {
            boolean zColorUtils = ColorUtils(i2);
            int i4 = _BOUNDARY + 53;
            CoroutineDebuggingKt = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 77 / 0;
            }
            return zColorUtils;
        }
        if (i == 2) {
            return FlutterError(i2);
        }
        if (i == 3) {
            return IsEnabledMessage(i2);
        }
        if (i == 4) {
            return ToggleMessageCompanion(i2);
        }
        int i6 = _BOUNDARY + 107;
        CoroutineDebuggingKt = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.ArtificialStackFrames |= 1;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.ArtificialStackFrames |= 2;
        }
        return true;
    }

    private boolean FlutterError(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.ArtificialStackFrames |= 4;
        }
        return true;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.ArtificialStackFrames |= 8;
        }
        return true;
    }

    private boolean ToggleMessageCompanion(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.ArtificialStackFrames |= 16;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c6  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.lobby.databinding.ActivityBankTransferLobbyBindingImpl.executeBindings():void");
    }

    @Override // br.com.xpinc.finance.transference.lobby.generated.callback.OnClickListener.Listener
    public final void ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 67;
        int i4 = i3 % 128;
        _BOUNDARY = i4;
        Object obj = null;
        if (i3 % 2 != 0 ? i == 1 : i == 1) {
            BankTransferLobbyViewModel bankTransferLobbyViewModel = this.FlutterError;
            if (bankTransferLobbyViewModel != null) {
                int i5 = _BOUNDARY + 99;
                CoroutineDebuggingKt = i5 % 128;
                int i6 = i5 % 2;
                bankTransferLobbyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0();
                if (i6 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
            return;
        }
        if (i == 2) {
            BankTransferLobbyViewModel bankTransferLobbyViewModel2 = this.FlutterError;
            if (bankTransferLobbyViewModel2 != null) {
                bankTransferLobbyViewModel2.WakelockPlusApiCompanionExternalSyntheticLambda1();
                return;
            }
            return;
        }
        if (i == 3) {
            int i7 = i4 + 67;
            CoroutineDebuggingKt = i7 % 128;
            if (i7 % 2 == 0) {
                BankTransferLobbyViewModel bankTransferLobbyViewModel3 = this.FlutterError;
                if (bankTransferLobbyViewModel3 != null) {
                    bankTransferLobbyViewModel3.ArtificialStackFrames();
                    return;
                }
                return;
            }
            BankTransferLobbyViewModel bankTransferLobbyViewModel4 = this.FlutterError;
            throw null;
        }
    }
}
