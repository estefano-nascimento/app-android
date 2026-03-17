package br.com.xpinc.pix.pix_charge.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.view.LifecycleOwner;
import androidx.view.MutableLiveData;
import br.com.xpinc.databinding.BindingAdapters;
import br.com.xpinc.pix.pix_charge.BR;
import br.com.xpinc.pix.pix_charge.R;
import br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData;
import br.com.xpinc.pix.pix_charge.generated.callback.OnClickListener;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeViewModel;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityPixChargeQrCodeBindingImpl extends ActivityPixChargeQrCodeBinding implements OnClickListener.Listener {
    private static int ArtificialStackFrames = 0;
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback = 0;
    private static final SparseIntArray ToggleMessageCompanion;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion;
    private static int _BOUNDARY = 1;
    private final View.OnClickListener ToggleMessage;
    private final View.OnClickListener WakelockPlusApiCodec;
    private final ImageView WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final ConstraintLayout WakelockPlusApiCompanioncodec2;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(8);
        WakelockPlusApiCompanion = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_qrcode_to_share"}, new int[]{4}, new int[]{R.layout.ToggleMessage});
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtils, 5);
        sparseIntArray.put(R.id.WakelockPlusApi, 6);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 7);
        int i = CoroutineDebuggingKt + 37;
        ArtificialStackFrames = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ActivityPixChargeQrCodeBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, WakelockPlusApiCompanion, ToggleMessageCompanion));
    }

    private ActivityPixChargeQrCodeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[5], (LinearLayout) objArr[6], (LayoutQrcodeToShareBinding) objArr[4], (SomaButton) objArr[3], (SomaButton) objArr[2], (SomaTextView) objArr[7]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        setContainedBinding(this.ColorUtils);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanioncodec2 = constraintLayout;
        constraintLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[1];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = imageView;
        imageView.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        this.Messages_gKt.setTag(null);
        setRootTag(view);
        this.ToggleMessage = new OnClickListener(this, 1);
        this.WakelockPlusApiCodec = new OnClickListener(this, 2);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 8L;
        }
        this.ColorUtils.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != 0) {
                return true;
            }
            return this.ColorUtils.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = _BOUNDARY + 45;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 95 / 0;
            if (BR.FlutterError != i) {
                return false;
            }
        } else if (BR.FlutterError != i) {
            return false;
        }
        int i5 = _BOUNDARY + 31;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        ColorUtilsCompanion((PixChargeQrCodeViewModel) obj);
        return true;
    }

    @Override // br.com.xpinc.pix.pix_charge.databinding.ActivityPixChargeQrCodeBinding
    public final void ColorUtilsCompanion(PixChargeQrCodeViewModel pixChargeQrCodeViewModel) {
        this.FlutterError = pixChargeQrCodeViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 4;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 65;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            super.setLifecycleOwner(lifecycleOwner);
            this.ColorUtils.setLifecycleOwner(lifecycleOwner);
        } else {
            super.setLifecycleOwner(lifecycleOwner);
            this.ColorUtils.setLifecycleOwner(lifecycleOwner);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(i2);
            int i4 = ICustomTabsCallback + 37;
            _BOUNDARY = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 20 / 0;
            }
            return zIsEnabledMessageCompanion;
        }
        int i6 = ICustomTabsCallback + 91;
        _BOUNDARY = i6 % 128;
        if (i6 % 2 != 0 ? i != 1 : i != 1) {
            return false;
        }
        return ColorUtilsCompanion(i2);
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 1;
        }
        return true;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0L;
        }
        PixChargeQrCodeViewModel pixChargeQrCodeViewModel = this.FlutterError;
        long j2 = 14 & j;
        String qrcodeBase64 = null;
        if (j2 != 0) {
            MutableLiveData<QrCodeData> mutableLiveDataIsEnabledMessageCompanion = pixChargeQrCodeViewModel != null ? pixChargeQrCodeViewModel.IsEnabledMessageCompanion() : null;
            updateLiveDataRegistration(1, mutableLiveDataIsEnabledMessageCompanion);
            QrCodeData value = mutableLiveDataIsEnabledMessageCompanion != null ? mutableLiveDataIsEnabledMessageCompanion.getValue() : null;
            if (value != null) {
                qrcodeBase64 = value.getQrcodeBase64();
            }
        }
        if ((12 & j) != 0) {
            this.ColorUtils.IsEnabledMessage(pixChargeQrCodeViewModel);
        }
        if (j2 != 0) {
            BindingAdapters.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, qrcodeBase64);
        }
        if ((j & 8) != 0) {
            this.ColorUtilsCompanion.setOnClickListener(this.WakelockPlusApiCodec);
            this.Messages_gKt.setOnClickListener(this.ToggleMessage);
        }
        executeBindingsOn(this.ColorUtils);
    }

    @Override // br.com.xpinc.pix.pix_charge.generated.callback.OnClickListener.Listener
    public final void ColorUtils(int i) {
        PixChargeQrCodeViewModel pixChargeQrCodeViewModel;
        int i2 = 2 % 2;
        if (i == 1) {
            PixChargeQrCodeViewModel pixChargeQrCodeViewModel2 = this.FlutterError;
            if (pixChargeQrCodeViewModel2 != null) {
                int i3 = ICustomTabsCallback + 95;
                _BOUNDARY = i3 % 128;
                int i4 = i3 % 2;
                pixChargeQrCodeViewModel2.WakelockPlusApiCompanion();
                return;
            }
            return;
        }
        if (i != 2 || (pixChargeQrCodeViewModel = this.FlutterError) == null) {
            return;
        }
        int i5 = _BOUNDARY + 91;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 == 0) {
            PixChargeQrCodeViewModel.ColorUtilsCompanion(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -1539011512, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{pixChargeQrCodeViewModel}, 1539011513, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
            return;
        }
        PixChargeQrCodeViewModel.ColorUtilsCompanion(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -1539011512, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{pixChargeQrCodeViewModel}, 1539011513, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
