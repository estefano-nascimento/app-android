package br.com.xpinc.termspolicy.ui.lgpd.dialog;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.termspolicy.core.lgpd.LgpdCore;
import br.com.xpinc.termspolicy.ui.TermsPolicyUI;
import br.com.xpinc.termspolicy.ui.TermsPolicyUISettings;
import br.com.xpinc.termspolicy.ui.base.NavigationStateEvent;
import br.com.xpinc.termspolicy.ui.base.TermsPolicyBaseViewModel;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogNavigationState;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogState;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.data.LgpdRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0010R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R&\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00178\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u0011\u0010\u001b"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogViewModel;", "Lbr/com/xpinc/termspolicy/ui/base/TermsPolicyBaseViewModel;", "Lbr/com/xpinc/termspolicy/core/lgpd/LgpdCore;", "p0", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/data/LgpdRepository;", "p1", "<init>", "(Lbr/com/xpinc/termspolicy/core/lgpd/LgpdCore;Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/data/LgpdRepository;)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessage", "Lbr/com/xpinc/termspolicy/core/lgpd/LgpdCore;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/data/LgpdRepository;", "", "()Z", "ColorUtils", "Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState;", "FlutterError", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/termspolicy/ui/base/NavigationStateEvent;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogNavigationState;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LgpdDialogViewModel extends TermsPolicyBaseViewModel {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<NavigationStateEvent<LgpdDialogNavigationState>> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final LiveData<LgpdDialogState> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final LgpdCore IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LgpdRepository ColorUtilsCompanion;

    public static final /* synthetic */ LgpdRepository IsEnabledMessageCompanion(LgpdDialogViewModel lgpdDialogViewModel) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        LgpdRepository lgpdRepository = lgpdDialogViewModel.ColorUtilsCompanion;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return lgpdRepository;
    }

    public static final /* synthetic */ boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApi + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessage;
    }

    public LgpdDialogViewModel(LgpdCore lgpdCore, LgpdRepository lgpdRepository) {
        Intrinsics.checkNotNullParameter(lgpdCore, "");
        Intrinsics.checkNotNullParameter(lgpdRepository, "");
        this.IsEnabledMessageCompanion = lgpdCore;
        this.ColorUtilsCompanion = lgpdRepository;
        this.IsEnabledMessage = TermsPolicyBaseViewModel.IsEnabledMessageCompanion(new LgpdDialogViewModel$state$1(this, null), new LgpdDialogViewModel$state$2(null));
        this.FlutterError = new MutableLiveData<>();
    }

    private static boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            TermsPolicyUI.Companion companion = TermsPolicyUI.INSTANCE;
            Object[] objArr = {TermsPolicyUI.Companion.ColorUtils().IsEnabledMessage()};
            return ((Boolean) TermsPolicyUISettings.LgpdDialog.IsEnabledMessage(-1798444243, 1798444243, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), objArr)).booleanValue();
        }
        TermsPolicyUI.Companion companion2 = TermsPolicyUI.INSTANCE;
        Object[] objArr2 = {TermsPolicyUI.Companion.ColorUtils().IsEnabledMessage()};
        ((Boolean) TermsPolicyUISettings.LgpdDialog.IsEnabledMessage(-1798444243, 1798444243, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), objArr2)).booleanValue();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        if (this.IsEnabledMessage.getValue() instanceof LgpdDialogState.Available) {
            this.FlutterError.setValue(new NavigationStateEvent<>(new LgpdDialogNavigationState.ShowTerm(this.IsEnabledMessageCompanion.FlutterError())));
            return;
        }
        this.FlutterError.setValue(new NavigationStateEvent<>(LgpdDialogNavigationState.Dismiss.INSTANCE));
        int i4 = WakelockPlusApi + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final LiveData<LgpdDialogState> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        LiveData<LgpdDialogState> liveData = this.IsEnabledMessage;
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return liveData;
    }

    public final MutableLiveData<NavigationStateEvent<LgpdDialogNavigationState>> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }
}
