package br.com.xpinc.termspolicy.ui.lgpd.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.Observer;
import androidx.view.result.ActivityResultCaller;
import br.com.xpinc.termspolicy.ui.TermsPolicyUI;
import br.com.xpinc.termspolicy.ui.TermsPolicyUISettings;
import br.com.xpinc.termspolicy.ui.base.LoadingStateButton;
import br.com.xpinc.termspolicy.ui.base.NavigationStateEvent;
import br.com.xpinc.termspolicy.ui.base.TermsPolicyPrimaryButton;
import br.com.xpinc.termspolicy.ui.databinding.FragmentLgpdDialogBinding;
import br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity;
import br.com.xpinc.termspolicy.ui.di.CustomKoinComponent;
import br.com.xpinc.termspolicy.ui.extensions.ViewExtensionsKt;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogNavigationState;
import br.com.xpinc.termspolicy.ui.listener.LgpdListener;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.internal.NavigationMenuPresenter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.viewmodel.ext.android.ViewModelStoreOwnerExtKt;
import org.koin.core.Koin;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 82\u00020\u00012\u00020\u0002:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u0018\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010!\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u001f2\b\u0010\n\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\u0016\u0010#J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000eH\u0002¢\u0006\u0004\b'\u0010\u0004J!\u0010*\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020(2\b\u0010\b\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+R\u0018\u0010\u0018\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u0010\u001d\u001a\u00020/8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u00100\u001a\u0004\b\u001d\u00101R\u0014\u0010-\u001a\u0002028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u00103R\u0014\u0010\u0016\u001a\u0002048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u00105R\u0016\u0010'\u001a\u0002068\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0016\u00107"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Lbr/com/xpinc/termspolicy/ui/di/CustomKoinComponent;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "onAttach", "(Landroid/content/Context;)V", "onStart", "onDestroy", "ColorUtils", "", "FlutterError", "(Landroid/view/View;Z)V", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogNavigationState;", "(Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogNavigationState;)V", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState;)V", "", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "(Landroid/content/Intent;)V", "Landroid/content/DialogInterface;", "onCancel", "(Landroid/content/DialogInterface;)V", "IsEnabledMessage", "Landroidx/fragment/app/FragmentManager;", "", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Lbr/com/xpinc/termspolicy/ui/listener/LgpdListener;", "ColorUtilsCompanion", "Lbr/com/xpinc/termspolicy/ui/listener/LgpdListener;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogViewModel;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogViewModel;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$LgpdDialog;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$LgpdDialog;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction;", "Lbr/com/xpinc/termspolicy/ui/databinding/FragmentLgpdDialogBinding;", "Lbr/com/xpinc/termspolicy/ui/databinding/FragmentLgpdDialogBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LgpdDialogFragment extends DialogFragment implements CustomKoinComponent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FragmentLgpdDialogBinding IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private LgpdListener FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TermsPolicyUISettings.LgpdDialog ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final TermsPolicyUISettings.ErrorAction ColorUtils;
    private final Lazy IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = ~i4;
        int i11 = ~(i10 | i8);
        int i12 = i9 | i11 | (~(i6 | i4 | i3));
        int i13 = i7 | i10;
        int i14 = i9 | (~i13) | i11;
        int i15 = (~(i3 | i4)) | (~(i13 | i8)) | (~(i6 | i3));
        int i16 = i6 + i4 + i2 + ((-298151579) * i) + ((-427515960) * i5);
        int i17 = i16 * i16;
        int i18 = (i6 * (-431502880)) + 875560960 + ((-431502880) * i4) + ((-1881159201) * i12) + ((-532648894) * i14) + (1881159201 * i15) + (1449656320 * i2) + ((-16252928) * i) + (423624704 * i5) + (1109590016 * i17);
        int i19 = ((i6 * (-2003555040)) - 1632655964) + (i4 * (-2003555040)) + (i12 * (-423)) + (i14 * 846) + (i15 * 423) + (i2 * (-2003554617)) + (i * 1812671363) + (i5 * (-1519508360)) + (i17 * (-1288372224));
        switch (i18 + (i19 * i19 * (-1796407296))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                LgpdDialogFragment lgpdDialogFragment = (LgpdDialogFragment) objArr[0];
                String str = (String) objArr[1];
                int i20 = 2 % 2;
                int i21 = ToggleMessage + 57;
                WakelockPlusApiCompanion = i21 % 128;
                int i22 = i21 % 2;
                Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
                Intrinsics.checkNotNullParameter(str, "");
                FragmentLgpdDialogBinding fragmentLgpdDialogBinding = lgpdDialogFragment.IsEnabledMessage;
                if (fragmentLgpdDialogBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i23 = WakelockPlusApiCompanion + 99;
                    ToggleMessage = i23 % 128;
                    int i24 = i23 % 2;
                    fragmentLgpdDialogBinding = null;
                }
                fragmentLgpdDialogBinding.Messages_gKt.setText(str);
                return Unit.INSTANCE;
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return ColorUtils(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return ToggleMessage(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    public static final /* synthetic */ FragmentLgpdDialogBinding ColorUtilsCompanion(LgpdDialogFragment lgpdDialogFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        FragmentLgpdDialogBinding fragmentLgpdDialogBinding = lgpdDialogFragment.IsEnabledMessage;
        int i5 = i3 + 97;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return fragmentLgpdDialogBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.termspolicy.ui.di.CustomKoinComponent, org.koin.core.KoinComponent
    public final Koin FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Koin koinColorUtilsCompanion = CustomKoinComponent.DefaultImpls.ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 121;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return koinColorUtilsCompanion;
    }

    public LgpdDialogFragment() {
        final LgpdDialogFragment lgpdDialogFragment = this;
        this.IsEnabledMessageCompanion = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<LgpdDialogViewModel>() { // from class: br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment$special$$inlined$viewModel$default$1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;
            final /* synthetic */ Qualifier ColorUtilsCompanion = null;
            final /* synthetic */ Function0 FlutterError = null;

            /* JADX WARN: Type inference failed for: r1v5, types: [androidx.lifecycle.ViewModel, br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogViewModel] */
            private LgpdDialogViewModel FlutterError() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 121;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                ?? IsEnabledMessage2 = ViewModelStoreOwnerExtKt.IsEnabledMessage(lgpdDialogFragment, Reflection.getOrCreateKotlinClass(LgpdDialogViewModel.class), this.ColorUtilsCompanion, this.FlutterError);
                int i4 = IsEnabledMessage + 57;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return IsEnabledMessage2;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.ViewModel, br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ LgpdDialogViewModel invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 107;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return FlutterError();
                }
                FlutterError();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            {
                super(0);
            }
        });
        TermsPolicyUI.Companion companion = TermsPolicyUI.INSTANCE;
        this.ColorUtilsCompanion = TermsPolicyUI.Companion.ColorUtils().IsEnabledMessage();
        TermsPolicyUI.Companion companion2 = TermsPolicyUI.INSTANCE;
        this.ColorUtils = TermsPolicyUI.Companion.IsEnabledMessage().ColorUtils();
    }

    private final LgpdDialogViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        LgpdDialogViewModel lgpdDialogViewModel = (LgpdDialogViewModel) this.IsEnabledMessageCompanion.getValue();
        int i4 = WakelockPlusApiCompanion + 85;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return lgpdDialogViewModel;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        LgpdDialogFragment lgpdDialogFragment = (LgpdDialogFragment) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        ViewGroup viewGroup = (ViewGroup) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        FragmentLgpdDialogBinding fragmentLgpdDialogBindingIsEnabledMessage = FragmentLgpdDialogBinding.IsEnabledMessage(layoutInflater, viewGroup);
        lgpdDialogFragment.IsEnabledMessage = fragmentLgpdDialogBindingIsEnabledMessage;
        if (fragmentLgpdDialogBindingIsEnabledMessage == null) {
            int i4 = WakelockPlusApiCompanion + 55;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            fragmentLgpdDialogBindingIsEnabledMessage = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                fragmentLgpdDialogBindingIsEnabledMessage.hashCode();
                throw null;
            }
        }
        FrameLayout frameLayoutFlutterError = fragmentLgpdDialogBindingIsEnabledMessage.FlutterError();
        Intrinsics.checkNotNullExpressionValue(frameLayoutFlutterError, "");
        return frameLayoutFlutterError;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r5
      0x0029: PHI (r5v2 android.app.Dialog) = (r5v1 android.app.Dialog), (r5v10 android.app.Dialog) binds: [B:8:0x0027, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onActivityCreated(android.os.Bundle r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment.ToggleMessage
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L1d
            super.onActivityCreated(r5)
            r4.setStyle(r3, r2)
            android.app.Dialog r5 = r4.getDialog()
            if (r5 == 0) goto L3d
            goto L29
        L1d:
            super.onActivityCreated(r5)
            r4.setStyle(r3, r2)
            android.app.Dialog r5 = r4.getDialog()
            if (r5 == 0) goto L3d
        L29:
            android.view.Window r5 = r5.getWindow()
            if (r5 == 0) goto L3d
            int r1 = br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment.WakelockPlusApiCompanion
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment.ToggleMessage = r2
            int r1 = r1 % r0
            r1 = -1
            r2 = -2
            r5.setLayout(r1, r2)
        L3d:
            android.app.Dialog r5 = r4.getDialog()
            if (r5 == 0) goto L57
            int r1 = br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment.ToggleMessage
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            android.view.Window r5 = r5.getWindow()
            if (r5 == 0) goto L57
            r1 = 17
            r5.setGravity(r1)
        L57:
            r4.ColorUtils()
            int r5 = br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment.WakelockPlusApiCompanion
            int r5 = r5 + 77
            int r1 = r5 % 128
            br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment.ToggleMessage = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L66
            return
        L66:
            r5 = 0
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment.onActivityCreated(android.os.Bundle):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context p0) {
        LgpdListener lgpdListener;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        if (this.FlutterError == null) {
            ActivityResultCaller parentFragment = getParentFragment();
            LgpdListener lgpdListener2 = null;
            if (!(!(parentFragment instanceof LgpdListener))) {
                int i2 = ToggleMessage + 33;
                WakelockPlusApiCompanion = i2 % 128;
                int i3 = i2 % 2;
                lgpdListener = (LgpdListener) parentFragment;
            } else {
                lgpdListener = null;
            }
            if (lgpdListener != null) {
                lgpdListener2 = lgpdListener;
            } else if (p0 instanceof LgpdListener) {
                lgpdListener2 = (LgpdListener) p0;
            }
            this.FlutterError = lgpdListener2;
            int i4 = ToggleMessage + 53;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            super.onStart();
            int i3 = WakelockPlusApiCompanion + 87;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 47 / 0;
                return;
            }
            return;
        }
        super.onStart();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyUI.Companion companion = TermsPolicyUI.INSTANCE;
        TermsPolicyUI.Companion.ColorUtilsCompanion();
        super.onDestroy();
        int i4 = WakelockPlusApiCompanion + 109;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessage(LgpdDialogFragment lgpdDialogFragment, LgpdDialogState lgpdDialogState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
            Intrinsics.checkNotNull(lgpdDialogState);
            lgpdDialogFragment.IsEnabledMessageCompanion(lgpdDialogState);
        } else {
            Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
            Intrinsics.checkNotNull(lgpdDialogState);
            lgpdDialogFragment.IsEnabledMessageCompanion(lgpdDialogState);
            int i3 = 62 / 0;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        LgpdDialogFragment lgpdDialogFragment = this;
        IsEnabledMessageCompanion().FlutterError().observe(lgpdDialogFragment, new Observer() { // from class: br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 95;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.FlutterError, (LgpdDialogState) obj};
                    LgpdDialogFragment.IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 913005533, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -913005529, objArr);
                } else {
                    Object[] objArr2 = {this.FlutterError, (LgpdDialogState) obj};
                    LgpdDialogFragment.IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 913005533, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -913005529, objArr2);
                    int i4 = 57 / 0;
                }
            }
        });
        IsEnabledMessageCompanion().ColorUtils().observe(lgpdDialogFragment, new Observer() { // from class: br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 31;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                LgpdDialogFragment.ColorUtils(this.IsEnabledMessageCompanion, (NavigationStateEvent) obj);
                int i5 = FlutterError + 115;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = WakelockPlusApiCompanion + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        LgpdDialogFragment lgpdDialogFragment = (LgpdDialogFragment) objArr[0];
        NavigationStateEvent navigationStateEvent = (NavigationStateEvent) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
        LgpdDialogNavigationState lgpdDialogNavigationState = (LgpdDialogNavigationState) navigationStateEvent.ColorUtilsCompanion();
        if (lgpdDialogNavigationState == null) {
            return null;
        }
        int i4 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        lgpdDialogFragment.FlutterError(lgpdDialogNavigationState);
        return null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        LgpdDialogFragment lgpdDialogFragment = (LgpdDialogFragment) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        ToggleMessage = i2 % 128;
        FragmentLgpdDialogBinding fragmentLgpdDialogBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
            Intrinsics.checkNotNullParameter(str, "");
            FragmentLgpdDialogBinding fragmentLgpdDialogBinding2 = lgpdDialogFragment.IsEnabledMessage;
            throw null;
        }
        Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        FragmentLgpdDialogBinding fragmentLgpdDialogBinding3 = lgpdDialogFragment.IsEnabledMessage;
        if (fragmentLgpdDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ToggleMessage + 55;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            fragmentLgpdDialogBinding = fragmentLgpdDialogBinding3;
        }
        fragmentLgpdDialogBinding.FlutterError.setText(str);
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        LgpdDialogFragment lgpdDialogFragment = (LgpdDialogFragment) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        FragmentLgpdDialogBinding fragmentLgpdDialogBinding = lgpdDialogFragment.IsEnabledMessage;
        if (fragmentLgpdDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentLgpdDialogBinding = null;
        }
        TermsPolicyPrimaryButton termsPolicyPrimaryButton = fragmentLgpdDialogBinding.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(termsPolicyPrimaryButton, "");
        LoadingStateButton loadingStateButtonIsEnabledMessageCompanion = ViewExtensionsKt.IsEnabledMessageCompanion(termsPolicyPrimaryButton);
        if (loadingStateButtonIsEnabledMessageCompanion != null) {
            int i2 = ToggleMessage + 1;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            loadingStateButtonIsEnabledMessageCompanion.setButtonLabel(str);
            int i4 = ToggleMessage + 87;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessageCompanion(LgpdDialogFragment lgpdDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
        LgpdListener lgpdListener = lgpdDialogFragment.FlutterError;
        lgpdDialogFragment.IsEnabledMessageCompanion().ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApiCompanion(LgpdDialogFragment lgpdDialogFragment, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        WakelockPlusApiCompanion = i2 % 128;
        FragmentLgpdDialogBinding fragmentLgpdDialogBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
            Intrinsics.checkNotNullParameter(str, "");
            FragmentLgpdDialogBinding fragmentLgpdDialogBinding2 = lgpdDialogFragment.IsEnabledMessage;
            fragmentLgpdDialogBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        FragmentLgpdDialogBinding fragmentLgpdDialogBinding3 = lgpdDialogFragment.IsEnabledMessage;
        if (fragmentLgpdDialogBinding3 == null) {
            int i3 = ToggleMessage + 49;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentLgpdDialogBinding = fragmentLgpdDialogBinding3;
        }
        Button button = fragmentLgpdDialogBinding.ToggleMessage;
        button.setText(str);
        button.setVisibility(0);
        return Unit.INSTANCE;
    }

    private static final void FlutterError(LgpdDialogFragment lgpdDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
        LgpdListener lgpdListener = lgpdDialogFragment.FlutterError;
        Dialog dialog = lgpdDialogFragment.getDialog();
        if (dialog != null) {
            dialog.cancel();
            int i4 = ToggleMessage + 13;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r14) {
        /*
            Method dump skipped, instruction units count: 679
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    private final void FlutterError(LgpdDialogNavigationState p0) {
        int i = 2 % 2;
        if (!(p0 instanceof LgpdDialogNavigationState.ShowTerm)) {
            if (!Intrinsics.areEqual(p0, LgpdDialogNavigationState.Dismiss.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.cancel();
                return;
            }
            return;
        }
        int i2 = ToggleMessage + 83;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyDetailActivity.Companion companion = TermsPolicyDetailActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        startActivityForResult(TermsPolicyDetailActivity.Companion.ColorUtilsCompanion(contextRequireContext, ((LgpdDialogNavigationState.ShowTerm) p0).IsEnabledMessage()), 1234);
        if (this.FlutterError != null) {
            int i4 = ToggleMessage + 51;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogState r18) {
        /*
            Method dump skipped, instruction units count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment.IsEnabledMessageCompanion(br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogState):void");
    }

    private static final Unit IsEnabledMessage(AlertDialog.Builder builder, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(builder, "");
            Intrinsics.checkNotNullParameter(str, "");
            builder.setTitle(str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(builder, "");
        Intrinsics.checkNotNullParameter(str, "");
        builder.setTitle(str);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        AlertDialog.Builder builder = (AlertDialog.Builder) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(builder, "");
        Intrinsics.checkNotNullParameter(str, "");
        builder.setMessage(str);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 3;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ColorUtils(LgpdDialogFragment lgpdDialogFragment, DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
            dialogInterface.dismiss();
            lgpdDialogFragment.IsEnabledMessage();
        } else {
            Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
            dialogInterface.dismiss();
            lgpdDialogFragment.IsEnabledMessage();
            int i3 = 33 / 0;
        }
    }

    private static final Unit FlutterError(AlertDialog.Builder builder, final LgpdDialogFragment lgpdDialogFragment, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(builder, "");
        Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        builder.setPositiveButton(str, new DialogInterface.OnClickListener() { // from class: br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 61;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    LgpdDialogFragment.ColorUtilsCompanion(this.IsEnabledMessage, dialogInterface);
                    throw null;
                }
                LgpdDialogFragment.ColorUtilsCompanion(this.IsEnabledMessage, dialogInterface);
                int i5 = ColorUtilsCompanion + 51;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 37;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(LgpdDialogFragment lgpdDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
            lgpdDialogFragment.IsEnabledMessage();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(lgpdDialogFragment, "");
        lgpdDialogFragment.IsEnabledMessage();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 25;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        if (p0 == 1234) {
            int i2 = ToggleMessage + 59;
            int i3 = i2 % 128;
            WakelockPlusApiCompanion = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (p1 == -1) {
                int i4 = i3 + 95;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                ColorUtils(p2);
                int i6 = WakelockPlusApiCompanion + 87;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
            }
        }
    }

    private final void ColorUtils(Intent p0) {
        int i = 2 % 2;
        if (p0 != null) {
            int i2 = WakelockPlusApiCompanion + 11;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            if (p0.getBooleanExtra("BACK_CLICK", false)) {
                int i4 = ToggleMessage + 19;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            p0.getBooleanExtra("PRIMARY_CLICK", false);
            p0.getBooleanExtra("TERMS_SIGNED", false);
        }
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = WakelockPlusApiCompanion + 97;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        dismiss();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(FragmentManager p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.ICustomTabsCallbackStub) {
            return;
        }
        int i2 = WakelockPlusApiCompanion + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        if (p0.ICustomTabsCallbackStubProxy) {
            return;
        }
        int i4 = ToggleMessage + 115;
        int i5 = i4 % 128;
        WakelockPlusApiCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 77;
        ToggleMessage = i7 % 128;
        int i8 = i7 % 2;
        super.show(p0, p1);
        if (i8 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        LgpdDialogFragment lgpdDialogFragment = (LgpdDialogFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(lgpdDialogFragment);
        }
        IsEnabledMessage(lgpdDialogFragment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        LgpdDialogFragment lgpdDialogFragment = (LgpdDialogFragment) objArr[0];
        LgpdDialogState lgpdDialogState = (LgpdDialogState) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessage(lgpdDialogFragment, lgpdDialogState);
        if (i3 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        Object[] objArr = {this, p0, p1, p2};
        return (View) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1266643266, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1266643265, objArr);
    }

    private static final void ColorUtilsCompanion(LgpdDialogFragment lgpdDialogFragment, NavigationStateEvent navigationStateEvent) {
        int iColorUtils = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
        IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), iColorUtils, 1286222489, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1286222482, new Object[]{lgpdDialogFragment, navigationStateEvent});
    }

    private static /* synthetic */ void FlutterError(LgpdDialogFragment lgpdDialogFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(lgpdDialogFragment);
                Callback.onClick_exit();
                int i4 = 53 / 0;
            } else {
                FlutterError(lgpdDialogFragment);
                Callback.onClick_exit();
            }
            int i5 = ToggleMessage + 111;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(LgpdDialogFragment lgpdDialogFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(lgpdDialogFragment);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 37;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final Unit WakelockPlusApi(LgpdDialogFragment lgpdDialogFragment, String str) {
        Object[] objArr = {lgpdDialogFragment, str};
        return (Unit) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 463241086, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -463241086, objArr);
    }

    private static final Unit ToggleMessage(LgpdDialogFragment lgpdDialogFragment, String str) {
        Object[] objArr = {lgpdDialogFragment, str};
        return (Unit) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1217923684, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1217923692, objArr);
    }

    private static final Unit ColorUtils(LgpdDialogFragment lgpdDialogFragment, String str) {
        Object[] objArr = {lgpdDialogFragment, str};
        return (Unit) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1720253619, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1720253616, objArr);
    }

    private final void FlutterError(View p0, boolean p1) {
        Object[] objArr = {this, p0, Boolean.valueOf(p1)};
        IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -845056835, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 845056837, objArr);
    }

    private static final Unit FlutterError(AlertDialog.Builder builder, String str) {
        Object[] objArr = {builder, str};
        return (Unit) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -2133729743, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 2133729749, objArr);
    }

    static {
        int i = WakelockPlusApi + 123;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            int i2 = 69 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(LgpdDialogFragment lgpdDialogFragment, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
        Unit unit = (Unit) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), iColorUtils, -1217923684, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1217923692, new Object[]{lgpdDialogFragment, str});
        int i4 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(LgpdDialogFragment lgpdDialogFragment, DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(lgpdDialogFragment, dialogInterface);
        int i4 = WakelockPlusApiCompanion + 45;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(LgpdDialogFragment lgpdDialogFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(lgpdDialogFragment, view);
        int i4 = WakelockPlusApiCompanion + 7;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(AlertDialog.Builder builder, LgpdDialogFragment lgpdDialogFragment, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(builder, lgpdDialogFragment, str);
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 85;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(LgpdDialogFragment lgpdDialogFragment, LgpdDialogState lgpdDialogState) {
        int iColorUtils = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
        IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), iColorUtils, 913005533, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -913005529, new Object[]{lgpdDialogFragment, lgpdDialogState});
    }

    public static /* synthetic */ Unit IsEnabledMessage(LgpdDialogFragment lgpdDialogFragment, String str) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtils = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
            unit = (Unit) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), iColorUtils, 1720253619, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1720253616, new Object[]{lgpdDialogFragment, str});
            int i3 = 80 / 0;
        } else {
            int iColorUtils2 = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
            unit = (Unit) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), iColorUtils2, 1720253619, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1720253616, new Object[]{lgpdDialogFragment, str});
        }
        int i4 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtils(LgpdDialogFragment lgpdDialogFragment) {
        Object[] objArr = {lgpdDialogFragment};
        return (Unit) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 565510035, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -565510030, objArr);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(AlertDialog.Builder builder, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtils = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iColorUtils2 = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
        Unit unit = (Unit) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), iColorUtils2, -2133729743, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 2133729749, new Object[]{builder, str});
        int i3 = ToggleMessage + 49;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ Unit FlutterError(LgpdDialogFragment lgpdDialogFragment, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(lgpdDialogFragment, str);
        if (i3 != 0) {
            int i4 = 9 / 0;
        }
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(LgpdDialogFragment lgpdDialogFragment, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 == 0) {
            objArr[0] = lgpdDialogFragment;
            objArr[1] = str;
            int iColorUtils = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
            obj.hashCode();
            throw null;
        }
        objArr[0] = lgpdDialogFragment;
        objArr[1] = str;
        int iColorUtils2 = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
        Unit unit = (Unit) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), iColorUtils2, 463241086, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -463241086, objArr);
        int i3 = WakelockPlusApiCompanion + 69;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(LgpdDialogFragment lgpdDialogFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(lgpdDialogFragment, view);
        int i4 = ToggleMessage + 111;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(LgpdDialogFragment lgpdDialogFragment, NavigationStateEvent navigationStateEvent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
        IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), iColorUtils, 1286222489, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1286222482, new Object[]{lgpdDialogFragment, navigationStateEvent});
        int i4 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(AlertDialog.Builder builder, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(builder, str);
        int i4 = WakelockPlusApiCompanion + 19;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }
}
