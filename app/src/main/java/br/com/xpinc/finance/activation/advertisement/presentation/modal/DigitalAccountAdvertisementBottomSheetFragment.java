package br.com.xpinc.finance.activation.advertisement.presentation.modal;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.finance.activation.advertisement.R;
import br.com.xpinc.finance.activation.advertisement.databinding.FragmentDigitalAccountAdvertisementBottomSheetBinding;
import br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment;
import br.com.xpinc.finance.financecomponents.components.view.MatchParentFrameLayout;
import br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.BaseMvvmRoundedBottomSheetDialogFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J%\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001b8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0015\u0010\u0017\u001a\u00020\"8BX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b\u001f\u0010#"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/DigitalAccountAdvertisementBottomSheetFragment;", "Lbr/com/xpinc/financecomponenents/bottomsheet/roundedbottomsheet/BaseMvvmRoundedBottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "getTheme", "()I", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onDestroyView", "Landroidx/fragment/app/FragmentManager;", "", "IsEnabledMessageCompanion", "(Landroidx/fragment/app/FragmentManager;Z)V", "ColorUtils", "(Landroid/view/View;)V", "Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentDigitalAccountAdvertisementBottomSheetBinding;", "Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentDigitalAccountAdvertisementBottomSheetBinding;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentDigitalAccountAdvertisementBottomSheetBinding;", "FlutterError", "ColorUtilsCompanion", "Z", "Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/DigitalAccountAdvertisementBottomSheetViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountAdvertisementBottomSheetFragment extends BaseMvvmRoundedBottomSheetDialogFragment {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FragmentDigitalAccountAdvertisementBottomSheetBinding IsEnabledMessage;
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtils;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(DigitalAccountAdvertisementBottomSheetFragment.class, "vm", "getVm()Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/DigitalAccountAdvertisementBottomSheetViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public DigitalAccountAdvertisementBottomSheetFragment() {
        final DigitalAccountAdvertisementBottomSheetFragment digitalAccountAdvertisementBottomSheetFragment = this;
        this.IsEnabledMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(DigitalAccountAdvertisementBottomSheetViewModel.class), digitalAccountAdvertisementBottomSheetFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.modal.DigitalAccountAdvertisementBottomSheetFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtils + 117;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = digitalAccountAdvertisementBottomSheetFragment.getFactory();
                int i4 = ColorUtils + 21;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return factory;
                }
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 51;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return ColorUtils();
                }
                ColorUtils();
                throw null;
            }
        });
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/DigitalAccountAdvertisementBottomSheetFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final FragmentDigitalAccountAdvertisementBottomSheetBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentDigitalAccountAdvertisementBottomSheetBinding fragmentDigitalAccountAdvertisementBottomSheetBinding = this.IsEnabledMessage;
        Intrinsics.checkNotNull(fragmentDigitalAccountAdvertisementBottomSheetBinding);
        int i4 = ToggleMessageCompanion + 17;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return fragmentDigitalAccountAdvertisementBottomSheetBinding;
    }

    static {
        int i = ToggleMessage + 87;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.BaseMvvmRoundedBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        WindowManager.LayoutParams attributes;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Dialog dialogOnCreateDialog = super.onCreateDialog(p0);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            int i4 = ToggleMessageCompanion + 125;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            attributes.windowAnimations = R.style.IsEnabledMessage;
            int i6 = ToggleMessageCompanion + 21;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
        }
        Intrinsics.checkNotNull(dialogOnCreateDialog, "");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.getBehavior().setState(3);
        bottomSheetDialog.getBehavior().setHideable(true);
        bottomSheetDialog.getBehavior().setSkipCollapsed(true);
        return dialogOnCreateDialog;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.BaseMvvmRoundedBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final int getTheme() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.style.FlutterError;
        int i5 = ToggleMessageCompanion + 117;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage = FragmentDigitalAccountAdvertisementBottomSheetBinding.ColorUtilsCompanion(p0, p1);
        MatchParentFrameLayout matchParentFrameLayout = IsEnabledMessage().IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(matchParentFrameLayout, "");
        ColorUtils(matchParentFrameLayout);
        MatchParentFrameLayout matchParentFrameLayoutIsEnabledMessage = IsEnabledMessage().IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(matchParentFrameLayoutIsEnabledMessage, "");
        MatchParentFrameLayout matchParentFrameLayout2 = matchParentFrameLayoutIsEnabledMessage;
        int i4 = ToggleMessageCompanion + 111;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return matchParentFrameLayout2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onDestroyView();
        this.IsEnabledMessage = null;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion(FragmentManager fragmentManager, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fragmentManager, "");
            this.ColorUtilsCompanion = true;
            this.ColorUtils = z;
        } else {
            Intrinsics.checkNotNullParameter(fragmentManager, "");
            this.ColorUtilsCompanion = false;
            this.ColorUtils = z;
        }
        super.show(fragmentManager, "DigitalAccountAdvertisementBottomSheetFragment");
    }

    private final void ColorUtils(View p0) {
        int i = 2 % 2;
        DigitalAccountAdvertisementFragment.Companion companion = DigitalAccountAdvertisementFragment.INSTANCE;
        new BackStackRecord(getChildFragmentManager()).IsEnabledMessageCompanion(p0.getId(), DigitalAccountAdvertisementFragment.Companion.ColorUtils(this.ColorUtilsCompanion, this.ColorUtils, new DigitalAccountAdvertisementBottomSheetFragment$inflateAdvertisementFragment$fragment$1(this))).FlutterError();
        int i2 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
