package br.com.xpinc.stock.home.automatedwallet.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelProvider;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.home.automatedwallet.data.model.AutomatedWallet;
import br.com.xpinc.stock.home.automatedwallet.data.model.AutomatedWalletHeaderLink;
import br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding;
import br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletFragmentBinding;
import br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletLoadingBinding;
import br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.AutomatedWalletViewModel;
import br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.ScreenState;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.view.StateComponent;
import io.grpc.internal.DelayedStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0012\u0010\u0017J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0014\u0010\u0019J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0015\u0010\u001aR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u001b\u0010\u0015\u001a\u00020\u001d8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010\u0013\u001a\u00020!8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/AutomatedWalletFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/OnAutomatedWalletItemClicked;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "IsEnabledMessageCompanion", "ColorUtils", "ColorUtilsCompanion", "FlutterError", "Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWallet;", "(Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWallet;)V", "", "(Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "Lbr/com/xpinc/stock/home/automatedwallet/databinding/AutomatedWalletFragmentBinding;", "Lbr/com/xpinc/stock/home/automatedwallet/databinding/AutomatedWalletFragmentBinding;", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/AutomatedWalletViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "WakelockPlusApi", "()Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/AutomatedWalletViewModel;", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/AutomatedWalletAdapter;", "Lkotlin/Lazy;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/AutomatedWalletAdapter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AutomatedWalletFragment extends BaseMvvmFragment implements OnAutomatedWalletItemClicked {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(AutomatedWalletFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/AutomatedWalletViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private AutomatedWalletFragmentBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment$$ExternalSyntheticLambda1
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 117;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            AutomatedWalletAdapter automatedWalletAdapterColorUtils = AutomatedWalletFragment.ColorUtils(this.ColorUtilsCompanion);
            int i4 = IsEnabledMessageCompanion + 87;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return automatedWalletAdapterColorUtils;
        }
    });

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = (~(i7 | i5)) | (~(i7 | i4)) | (~(i5 | i4));
        int i9 = (~(i3 | i4)) | i5;
        int i10 = (~(i4 | i3 | i5)) | (~(i7 | (~i5) | (~i4)));
        int i11 = i3 + i5 + i6 + (862446602 * i2) + (395103901 * i);
        int i12 = i11 * i11;
        int i13 = (((-1892237052) * i3) - 438566912) + ((-683246085) * i5) + (i8 * 402996989) + ((-805993978) * i9) + (402996989 * i10) + ((-1489240064) * i6) + ((-128450560) * i2) + ((-674496512) * i) + ((-1108934656) * i12);
        int i14 = (i3 * 1384179468) + 550727958 + (i5 * 1384180977) + (i8 * 503) + (i9 * (-1006)) + (i10 * 503) + (i6 * 1384179971) + (i2 * 1640285726) + (i * 120803543) + (i12 * 2025127936);
        int i15 = i13 + (i14 * i14 * (-275709952));
        if (i15 == 1) {
            return FlutterError(objArr);
        }
        if (i15 == 2) {
            AutomatedWalletFragment automatedWalletFragment = (AutomatedWalletFragment) objArr[0];
            ScreenState screenState = (ScreenState) objArr[1];
            int i16 = 2 % 2;
            int i17 = IsEnabledMessage + 25;
            WakelockPlusApi = i17 % 128;
            int i18 = i17 % 2;
            Unit unitColorUtils = ColorUtils(automatedWalletFragment, screenState);
            int i19 = IsEnabledMessage + 93;
            WakelockPlusApi = i19 % 128;
            int i20 = i19 % 2;
            return unitColorUtils;
        }
        if (i15 != 3) {
            return ColorUtils(objArr);
        }
        AutomatedWalletFragment automatedWalletFragment2 = (AutomatedWalletFragment) objArr[0];
        int i21 = 2 % 2;
        int i22 = IsEnabledMessage + 109;
        WakelockPlusApi = i22 % 128;
        int i23 = i22 % 2;
        AutomatedWalletAdapter automatedWalletAdapter = (AutomatedWalletAdapter) automatedWalletFragment2.ColorUtils.getValue();
        int i24 = WakelockPlusApi + 97;
        IsEnabledMessage = i24 % 128;
        int i25 = i24 % 2;
        return automatedWalletAdapter;
    }

    public AutomatedWalletFragment() {
        final AutomatedWalletFragment automatedWalletFragment = this;
        this.FlutterError = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(AutomatedWalletViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 43;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    FlutterError();
                    throw null;
                }
                ViewModelProvider.Factory factoryFlutterError = FlutterError();
                int i3 = ColorUtils + 117;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    return factoryFlutterError;
                }
                throw null;
            }

            private ViewModelProvider.Factory FlutterError() {
                int i = 2 % 2;
                int i2 = FlutterError + 63;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = automatedWalletFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtils + 97;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    static {
        int i = Messages_gKt + 85;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private AutomatedWalletViewModel WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AutomatedWalletViewModel automatedWalletViewModel = (AutomatedWalletViewModel) this.FlutterError.IsEnabledMessage(this, ColorUtils[0]);
        int i4 = WakelockPlusApi + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 28 / 0;
        }
        return automatedWalletViewModel;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        AutomatedWalletFragment automatedWalletFragment = (AutomatedWalletFragment) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(automatedWalletFragment, "");
        AutomatedWalletAdapter automatedWalletAdapter = new AutomatedWalletAdapter(automatedWalletFragment);
        int i2 = WakelockPlusApi + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return automatedWalletAdapter;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AutomatedWalletFragmentBinding automatedWalletFragmentBindingColorUtilsCompanion = AutomatedWalletFragmentBinding.ColorUtilsCompanion(p0, p1);
        this.IsEnabledMessageCompanion = automatedWalletFragmentBindingColorUtilsCompanion;
        ConstraintLayout constraintLayoutColorUtils = automatedWalletFragmentBindingColorUtilsCompanion.ColorUtils();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtils, "");
        ConstraintLayout constraintLayout = constraintLayoutColorUtils;
        int i4 = WakelockPlusApi + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036 A[PHI: r9
      0x0036: PHI (r9v5 com.xpinc.soma.typography.SomaTextView) = (r9v4 com.xpinc.soma.typography.SomaTextView), (r9v6 com.xpinc.soma.typography.SomaTextView) binds: [B:10:0x0034, B:7:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onViewCreated(android.view.View r9, android.os.Bundle r10) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.WakelockPlusApi
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            super.onViewCreated(r9, r10)
            r8.IsEnabledMessageCompanion()
            r8.ColorUtils()
            br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletFragmentBinding r9 = r8.IsEnabledMessageCompanion
            r10 = 0
            if (r9 == 0) goto L41
            int r1 = br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.IsEnabledMessage
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L32
            com.xpinc.soma.typography.SomaTextView r9 = r9.ColorUtilsCompanion
            r1 = 57
            int r1 = r1 / r10
            if (r9 == 0) goto L41
            goto L36
        L32:
            com.xpinc.soma.typography.SomaTextView r9 = r9.ColorUtilsCompanion
            if (r9 == 0) goto L41
        L36:
            int r1 = br.com.xpinc.stock.home.automatedwallet.R.string.ColorUtilsCompanion
            java.lang.String r1 = r8.getString(r1)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r9.setText(r1)
        L41:
            br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletFragmentBinding r9 = r8.IsEnabledMessageCompanion
            if (r9 == 0) goto L78
            androidx.recyclerview.widget.RecyclerView r9 = r9.FlutterError
            if (r9 == 0) goto L78
            int r1 = br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.WakelockPlusApi
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.IsEnabledMessage = r2
            int r1 = r1 % r0
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r1[r10] = r8
            int r5 = io.grpc.internal.DelayedStream.AnonymousClass6.IsEnabledMessageCompanion()
            int r7 = io.grpc.internal.DelayedStream.AnonymousClass6.IsEnabledMessageCompanion()
            int r3 = io.grpc.internal.DelayedStream.AnonymousClass6.IsEnabledMessageCompanion()
            int r2 = io.grpc.internal.DelayedStream.AnonymousClass6.IsEnabledMessageCompanion()
            r4 = 777578069(0x2e58e655, float:4.931729E-11)
            r6 = -777578066(0xffffffffd1a719ae, float:-8.97113E10)
            java.lang.Object r10 = IsEnabledMessageCompanion(r1, r2, r3, r4, r5, r6, r7)
            br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletAdapter r10 = (br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletAdapter) r10
            androidx.recyclerview.widget.RecyclerView$Adapter r10 = (androidx.recyclerview.widget.RecyclerView.Adapter) r10
            r9.setAdapter(r10)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessageCompanion = null;
        if (i3 != 0) {
            int i4 = 62 / 0;
        }
    }

    private final void IsEnabledMessageCompanion() {
        CardView cardView;
        int i = 2 % 2;
        AutomatedWalletFragmentBinding automatedWalletFragmentBinding = this.IsEnabledMessageCompanion;
        if (automatedWalletFragmentBinding != null) {
            int i2 = WakelockPlusApi + 125;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            AutomatedWalletErrorBinding automatedWalletErrorBinding = automatedWalletFragmentBinding.IsEnabledMessageCompanion;
            if (automatedWalletErrorBinding != null && (cardView = automatedWalletErrorBinding.ColorUtilsCompanion) != null) {
                cardView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment$$ExternalSyntheticLambda0
                    private static int ColorUtils = 0;
                    private static int FlutterError = 1;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtils + 111;
                        FlutterError = i5 % 128;
                        int i6 = i5 % 2;
                        AutomatedWalletFragment.ColorUtilsCompanion(this.IsEnabledMessage, view);
                        if (i6 == 0) {
                            throw null;
                        }
                    }
                });
            }
        }
        int i4 = IsEnabledMessage + 13;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessageCompanion(AutomatedWalletFragment automatedWalletFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(automatedWalletFragment, "");
        automatedWalletFragment.WakelockPlusApi().IsEnabledMessage();
        int i4 = WakelockPlusApi + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        WakelockPlusApi().FlutterError().observe(getViewLifecycleOwner(), new AutomatedWalletFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) AutomatedWalletFragment.IsEnabledMessageCompanion(new Object[]{this.IsEnabledMessageCompanion, (ScreenState) obj}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -2105420914, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 2105420916, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
                int i5 = ColorUtilsCompanion + 63;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        int i2 = WakelockPlusApi + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(AutomatedWalletFragment automatedWalletFragment, ScreenState screenState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(automatedWalletFragment, "");
        if (Intrinsics.areEqual(screenState, ScreenState.Error.INSTANCE)) {
            int i2 = WakelockPlusApi + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            automatedWalletFragment.ColorUtilsCompanion();
        } else if (Intrinsics.areEqual(screenState, ScreenState.Loading.INSTANCE)) {
            automatedWalletFragment.FlutterError();
        } else {
            if (!(screenState instanceof ScreenState.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = IsEnabledMessage + 93;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                automatedWalletFragment.IsEnabledMessageCompanion(((ScreenState.Success) screenState).FlutterError());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            automatedWalletFragment.IsEnabledMessageCompanion(((ScreenState.Success) screenState).FlutterError());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039 A[PHI: r2
      0x0039: PHI (r2v12 androidx.recyclerview.widget.RecyclerView) = (r2v11 androidx.recyclerview.widget.RecyclerView), (r2v14 androidx.recyclerview.widget.RecyclerView) binds: [B:20:0x0037, B:17:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c A[PHI: r1
      0x005c: PHI (r1v4 android.widget.LinearLayout) = (r1v3 android.widget.LinearLayout), (r1v7 android.widget.LinearLayout) binds: [B:31:0x005a, B:28:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletFragmentBinding r1 = r4.IsEnabledMessageCompanion
            if (r1 == 0) goto L14
            br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding r2 = r1.IsEnabledMessageCompanion
            if (r2 == 0) goto L14
            androidx.cardview.widget.CardView r2 = r2.ColorUtilsCompanion
            if (r2 == 0) goto L14
            android.view.View r2 = (android.view.View) r2
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r2)
        L14:
            if (r1 == 0) goto L1f
            com.xpinc.soma.typography.SomaTextView r2 = r1.ColorUtilsCompanion
            if (r2 == 0) goto L1f
            android.view.View r2 = (android.view.View) r2
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r2)
        L1f:
            if (r1 == 0) goto L3e
            int r2 = br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.IsEnabledMessage
            int r2 = r2 + 115
            int r3 = r2 % 128
            br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.WakelockPlusApi = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L35
            androidx.recyclerview.widget.RecyclerView r2 = r1.FlutterError
            r3 = 49
            int r3 = r3 / 0
            if (r2 == 0) goto L3e
            goto L39
        L35:
            androidx.recyclerview.widget.RecyclerView r2 = r1.FlutterError
            if (r2 == 0) goto L3e
        L39:
            android.view.View r2 = (android.view.View) r2
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r2)
        L3e:
            if (r1 == 0) goto L77
            br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletLoadingBinding r1 = r1.ColorUtils
            if (r1 == 0) goto L77
            int r2 = br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.IsEnabledMessage
            int r2 = r2 + 27
            int r3 = r2 % 128
            br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.WakelockPlusApi = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L58
            android.widget.LinearLayout r1 = r1.IsEnabledMessageCompanion
            r2 = 8
            int r2 = r2 / 0
            if (r1 == 0) goto L77
            goto L5c
        L58:
            android.widget.LinearLayout r1 = r1.IsEnabledMessageCompanion
            if (r1 == 0) goto L77
        L5c:
            int r2 = br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.WakelockPlusApi
            int r2 = r2 + 123
            int r3 = r2 % 128
            br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.IsEnabledMessage = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L6d
            android.view.View r1 = (android.view.View) r1
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r1)
            goto L77
        L6d:
            android.view.View r1 = (android.view.View) r1
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r1)
            r0 = 0
            r0.hashCode()
            throw r0
        L77:
            br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.AutomatedWalletViewModel r0 = r4.WakelockPlusApi()
            r0.ColorUtilsCompanion()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment.ColorUtilsCompanion():void");
    }

    private final void FlutterError() {
        AutomatedWalletLoadingBinding automatedWalletLoadingBinding;
        RecyclerView recyclerView;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AutomatedWalletFragmentBinding automatedWalletFragmentBinding = this.IsEnabledMessageCompanion;
        if (automatedWalletFragmentBinding == null || (automatedWalletLoadingBinding = automatedWalletFragmentBinding.ColorUtils) == null) {
            return;
        }
        LinearLayout linearLayout = automatedWalletLoadingBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        KotlinExtensionsKt.ColorUtilsCompanion(linearLayout);
        automatedWalletLoadingBinding.IsEnabledMessage.setCurrentState(StateComponent.State.WakelockPlusApi);
        automatedWalletLoadingBinding.FlutterError.setCurrentState(StateComponent.State.WakelockPlusApi);
        automatedWalletLoadingBinding.ColorUtilsCompanion.setCurrentState(StateComponent.State.WakelockPlusApi);
        WakelockPlusApi().ColorUtils();
        AutomatedWalletFragmentBinding automatedWalletFragmentBinding2 = this.IsEnabledMessageCompanion;
        if (automatedWalletFragmentBinding2 != null) {
            int i3 = WakelockPlusApi + 97;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            SomaTextView somaTextView = automatedWalletFragmentBinding2.ColorUtilsCompanion;
            if (somaTextView != null) {
                int i5 = WakelockPlusApi + 95;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                KotlinExtensionsKt.IsEnabledMessageCompanion((View) somaTextView);
            }
        }
        if (automatedWalletFragmentBinding2 != null && (recyclerView = automatedWalletFragmentBinding2.FlutterError) != null) {
            KotlinExtensionsKt.IsEnabledMessageCompanion((View) recyclerView);
        }
        if (automatedWalletFragmentBinding2 != null) {
            int i7 = IsEnabledMessage + 17;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            AutomatedWalletErrorBinding automatedWalletErrorBinding = automatedWalletFragmentBinding2.IsEnabledMessageCompanion;
            if (i8 == 0) {
                int i9 = 13 / 0;
                if (automatedWalletErrorBinding == null) {
                    return;
                }
            } else if (automatedWalletErrorBinding == null) {
                return;
            }
            int i10 = WakelockPlusApi + 57;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            CardView cardView = automatedWalletErrorBinding.ColorUtilsCompanion;
            if (i11 != 0) {
                int i12 = 10 / 0;
                if (cardView == null) {
                    return;
                }
            } else if (cardView == null) {
                return;
            }
            KotlinExtensionsKt.IsEnabledMessageCompanion((View) cardView);
        }
    }

    private static final void ColorUtils(AutomatedWalletFragment automatedWalletFragment, AutomatedWallet automatedWallet) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(automatedWalletFragment, "");
        Intrinsics.checkNotNullParameter(automatedWallet, "");
        AutomatedWalletViewModel automatedWalletViewModelWakelockPlusApi = automatedWalletFragment.WakelockPlusApi();
        AutomatedWalletHeaderLink headerLink = automatedWallet.getHeaderLink();
        AutomatedWalletViewModel.IsEnabledMessageCompanion(new Object[]{automatedWalletViewModelWakelockPlusApi, headerLink != null ? headerLink.getText() : null}, -1762411929, 1762411930, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError());
        AutomatedWalletHeaderLink headerLink2 = automatedWallet.getHeaderLink();
        if (headerLink2 != null) {
            int i2 = WakelockPlusApi + 107;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String url = headerLink2.getUrl();
            if (url != null) {
                int i4 = IsEnabledMessage + 19;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                automatedWalletFragment.FlutterError(url);
            }
        }
    }

    private final void IsEnabledMessageCompanion(final AutomatedWallet p0) {
        LinkText linkText;
        LinkText linkText2;
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        AutomatedWalletErrorBinding automatedWalletErrorBinding;
        CardView cardView;
        LinearLayout linearLayout;
        int i = 2 % 2;
        AutomatedWalletFragmentBinding automatedWalletFragmentBinding = this.IsEnabledMessageCompanion;
        if (automatedWalletFragmentBinding != null) {
            int i2 = WakelockPlusApi + 47;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            RecyclerView recyclerView = automatedWalletFragmentBinding.FlutterError;
            if (recyclerView != null) {
                int i4 = WakelockPlusApi + 49;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                KotlinExtensionsKt.ColorUtilsCompanion(recyclerView);
            }
        }
        if (automatedWalletFragmentBinding != null) {
            int i6 = IsEnabledMessage + 119;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            AutomatedWalletLoadingBinding automatedWalletLoadingBinding = automatedWalletFragmentBinding.ColorUtils;
            if (automatedWalletLoadingBinding != null && (linearLayout = automatedWalletLoadingBinding.IsEnabledMessageCompanion) != null) {
                int i8 = WakelockPlusApi + 45;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                KotlinExtensionsKt.IsEnabledMessageCompanion((View) linearLayout);
            }
        }
        if (automatedWalletFragmentBinding != null && (automatedWalletErrorBinding = automatedWalletFragmentBinding.IsEnabledMessageCompanion) != null && (cardView = automatedWalletErrorBinding.ColorUtilsCompanion) != null) {
            KotlinExtensionsKt.IsEnabledMessageCompanion((View) cardView);
        }
        if (automatedWalletFragmentBinding != null && (somaTextView2 = automatedWalletFragmentBinding.ColorUtilsCompanion) != null) {
            KotlinExtensionsKt.ColorUtilsCompanion(somaTextView2);
        }
        if (automatedWalletFragmentBinding != null && (somaTextView = automatedWalletFragmentBinding.ColorUtilsCompanion) != null) {
            somaTextView.setText(p0.getTitle());
            int i10 = IsEnabledMessage + 71;
            WakelockPlusApi = i10 % 128;
            int i11 = i10 % 2;
        }
        if (automatedWalletFragmentBinding != null && (linkText2 = automatedWalletFragmentBinding.IsEnabledMessage) != null) {
            AutomatedWalletHeaderLink headerLink = p0.getHeaderLink();
            linkText2.setText(headerLink != null ? headerLink.getText() : null);
        }
        WakelockPlusApi().IsEnabledMessageCompanion();
        if (automatedWalletFragmentBinding != null && (linkText = automatedWalletFragmentBinding.IsEnabledMessage) != null) {
            linkText.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment$$ExternalSyntheticLambda3
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i12 = 2 % 2;
                    int i13 = ColorUtilsCompanion + 21;
                    ColorUtils = i13 % 128;
                    int i14 = i13 % 2;
                    AutomatedWalletFragment automatedWalletFragment = this.IsEnabledMessageCompanion;
                    if (i14 == 0) {
                        AutomatedWalletFragment.FlutterError(automatedWalletFragment, p0, view);
                    } else {
                        AutomatedWalletFragment.FlutterError(automatedWalletFragment, p0, view);
                        throw null;
                    }
                }
            });
        }
        ((AutomatedWalletAdapter) IsEnabledMessageCompanion(new Object[]{this}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 777578069, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -777578066, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion())).ColorUtilsCompanion(p0.getItems());
    }

    @Override // br.com.xpinc.stock.home.automatedwallet.presentation.view.OnAutomatedWalletItemClicked
    public final void ColorUtilsCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            AutomatedWalletViewModel.IsEnabledMessageCompanion(new Object[]{WakelockPlusApi(), p1}, -1762411929, 1762411930, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError());
            FlutterError(p0);
            int i3 = 57 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            AutomatedWalletViewModel.IsEnabledMessageCompanion(new Object[]{WakelockPlusApi(), p1}, -1762411929, 1762411930, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError());
            FlutterError(p0);
        }
        int i4 = WakelockPlusApi + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
        int i4 = IsEnabledMessage + 59;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/AutomatedWalletFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/AutomatedWalletFragment;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/AutomatedWalletFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        public static AutomatedWalletFragment IsEnabledMessage() {
            int i = 2 % 2;
            AutomatedWalletFragment automatedWalletFragment = new AutomatedWalletFragment();
            int i2 = ColorUtils + 47;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 53 / 0;
            }
            return automatedWalletFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        AutomatedWalletFragment automatedWalletFragment = (AutomatedWalletFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(automatedWalletFragment);
                throw null;
            }
            IsEnabledMessageCompanion(automatedWalletFragment);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 3;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private static /* synthetic */ void ColorUtils(AutomatedWalletFragment automatedWalletFragment, AutomatedWallet automatedWallet, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(automatedWalletFragment, automatedWallet);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 45;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final AutomatedWalletAdapter IsEnabledMessage() {
        return (AutomatedWalletAdapter) IsEnabledMessageCompanion(new Object[]{this}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 777578069, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -777578066, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    private static final AutomatedWalletAdapter FlutterError(AutomatedWalletFragment automatedWalletFragment) {
        return (AutomatedWalletAdapter) IsEnabledMessageCompanion(new Object[]{automatedWalletFragment}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1815848837, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1815848836, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void ColorUtilsCompanion(AutomatedWalletFragment automatedWalletFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(new Object[]{automatedWalletFragment, view}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 2001423390, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -2001423390, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
        } else {
            IsEnabledMessageCompanion(new Object[]{automatedWalletFragment, view}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 2001423390, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -2001423390, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(AutomatedWalletFragment automatedWalletFragment, AutomatedWallet automatedWallet, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(automatedWalletFragment, automatedWallet, view);
        int i4 = IsEnabledMessage + 81;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AutomatedWalletAdapter ColorUtils(AutomatedWalletFragment automatedWalletFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AutomatedWalletAdapter automatedWalletAdapter = (AutomatedWalletAdapter) IsEnabledMessageCompanion(new Object[]{automatedWalletFragment}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1815848837, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1815848836, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
        int i4 = WakelockPlusApi + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return automatedWalletAdapter;
    }

    public static /* synthetic */ Unit IsEnabledMessage(AutomatedWalletFragment automatedWalletFragment, ScreenState screenState) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{automatedWalletFragment, screenState}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -2105420914, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 2105420916, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }
}
