package br.com.xpinc.pix.pix_charge.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import br.com.xpinc.pix.pix_charge.BR;
import br.com.xpinc.pix.pix_charge.R;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeViewModel;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class LayoutQrcodeToShareBindingImpl extends LayoutQrcodeToShareBinding {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackDefault = 1;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final SparseIntArray WakelockPlusApiCompanioncodec2;
    private final ImageView ArtificialStackFrames;
    private long WakelockPlusApiCodec;
    private final ScrollView WakelockPlusApiCompanionExternalSyntheticLambda1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanioncodec2 = sparseIntArray;
        sparseIntArray.put(R.id.ICustomTabsCallback_Parcel, 6);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 7);
        sparseIntArray.put(R.id.ICustomTabsCallback, 8);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 9);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        CoroutineDebuggingKt = i % 128;
        int i2 = i % 2;
    }

    public LayoutQrcodeToShareBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 10, WakelockPlusApiCompanion, WakelockPlusApiCompanioncodec2));
    }

    private LayoutQrcodeToShareBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaXpInfoSheetView) objArr[2], (SomaXpInfoSheetView) objArr[3], (SomaXpInfoSheetView) objArr[4], (SomaXpInfoSheetView) objArr[5], (ImageView) objArr[7], (LinearLayout) objArr[9], (SomaTextView) objArr[8], (View) objArr[6]);
        this.WakelockPlusApiCodec = -1L;
        this.IsEnabledMessage.setTag(null);
        this.ColorUtils.setTag(null);
        this.FlutterError.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = scrollView;
        scrollView.setTag(null);
        ImageView imageView = (ImageView) objArr[1];
        this.ArtificialStackFrames = imageView;
        imageView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCodec = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCodec != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackDefault + 69;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = BR.FlutterError;
            throw null;
        }
        if (BR.FlutterError == i) {
            IsEnabledMessage((PixChargeQrCodeViewModel) obj);
            int i5 = ICustomTabsCallbackDefault + 117;
            ICustomTabsCallback = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        int i7 = ICustomTabsCallbackDefault + 53;
        ICustomTabsCallback = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 5 / 5;
        }
        return false;
    }

    @Override // br.com.xpinc.pix.pix_charge.databinding.LayoutQrcodeToShareBinding
    public final void IsEnabledMessage(PixChargeQrCodeViewModel pixChargeQrCodeViewModel) {
        this.ToggleMessageCompanion = pixChargeQrCodeViewModel;
        synchronized (this) {
            this.WakelockPlusApiCodec |= 4;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackDefault;
        int i5 = i4 + 99;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        if (i == 0) {
            return IsEnabledMessageCompanion(i2);
        }
        if (i == 1) {
            return FlutterError(i2);
        }
        int i7 = i4 + 21;
        ICustomTabsCallback = i7 % 128;
        return !(i7 % 2 == 0);
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCodec |= 1;
        }
        return true;
    }

    private boolean FlutterError(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCodec |= 2;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r21 = this;
            r1 = r21
            monitor-enter(r21)
            long r2 = r1.WakelockPlusApiCodec     // Catch: java.lang.Throwable -> Lbb
            r4 = 0
            r1.WakelockPlusApiCodec = r4     // Catch: java.lang.Throwable -> Lbb
            monitor-exit(r21)
            br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeViewModel r0 = r1.ToggleMessageCompanion
            r6 = 15
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 14
            r9 = 13
            r11 = 0
            r12 = 0
            if (r6 == 0) goto L8e
            long r13 = r2 & r9
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r6 == 0) goto L3b
            if (r0 == 0) goto L26
            androidx.lifecycle.MutableLiveData r6 = r0.IsEnabledMessageCompanion()
            goto L27
        L26:
            r6 = r12
        L27:
            r1.updateLiveDataRegistration(r11, r6)
            if (r6 == 0) goto L33
            java.lang.Object r6 = r6.getValue()
            br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData r6 = (br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData) r6
            goto L34
        L33:
            r6 = r12
        L34:
            if (r6 == 0) goto L3b
            java.lang.String r6 = r6.getQrcodeBase64()
            goto L3c
        L3b:
            r6 = r12
        L3c:
            long r13 = r2 & r7
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r13 == 0) goto L8f
            r13 = 1
            if (r0 == 0) goto L69
            java.lang.Object[] r15 = new java.lang.Object[r13]
            r15[r11] = r0
            int r16 = br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion()
            int r14 = br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion()
            int r17 = br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion()
            int r20 = br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion()
            r0 = 819718262(0x30dbe876, float:1.6000417E-9)
            r19 = -819718262(0xffffffffcf24178a, float:-2.753006E9)
            r18 = r15
            r15 = r0
            java.lang.Object r0 = br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeViewModel.ColorUtilsCompanion(r14, r15, r16, r17, r18, r19, r20)
            androidx.lifecycle.MutableLiveData r0 = (androidx.view.MutableLiveData) r0
            goto L6a
        L69:
            r0 = r12
        L6a:
            r1.updateLiveDataRegistration(r13, r0)
            if (r0 == 0) goto L76
            java.lang.Object r0 = r0.getValue()
            br.com.xpinc.pix.pix_charge.qrcode.domain.model.QrCodeToShareVO r0 = (br.com.xpinc.pix.pix_charge.qrcode.domain.model.QrCodeToShareVO) r0
            goto L77
        L76:
            r0 = r12
        L77:
            if (r0 == 0) goto L8f
            boolean r11 = r0.getShowDescription()
            java.lang.String r12 = r0.getReceiverName()
            java.lang.String r13 = r0.getKey()
            java.lang.String r14 = r0.getDescription()
            java.lang.String r0 = r0.getAmountValue()
            goto L92
        L8e:
            r6 = r12
        L8f:
            r0 = r12
            r13 = r0
            r14 = r13
        L92:
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 == 0) goto Lb0
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView r7 = r1.IsEnabledMessage
            r7.setValue(r12)
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView r7 = r1.ColorUtils
            r7.setValue(r0)
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView r0 = r1.FlutterError
            r0.setValue(r13)
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView r0 = r1.ColorUtilsCompanion
            r0.setValue(r14)
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView r0 = r1.ColorUtilsCompanion
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessageCompanion(r0, r11)
        Lb0:
            long r2 = r2 & r9
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lba
            android.widget.ImageView r0 = r1.ArtificialStackFrames
            br.com.xpinc.databinding.BindingAdapters.ColorUtilsCompanion(r0, r6)
        Lba:
            return
        Lbb:
            r0 = move-exception
            monitor-exit(r21)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.databinding.LayoutQrcodeToShareBindingImpl.executeBindings():void");
    }
}
