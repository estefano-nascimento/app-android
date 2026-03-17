package br.com.xp.productoperations.flow.modality;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.radio.RadioAdapter;
import br.com.xp.components.radio.model.RadioItem;
import br.com.xp.productoperations.acquisition.domain.model.ModalityValidation;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowModalitySelectorBinding;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001c\u001a\u00020\u001e8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u0018\u0010\u001a\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010!R\u0014\u0010#\u001a\u00020 8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\""}, d2 = {"Lbr/com/xp/productoperations/flow/modality/ModalityFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lbr/com/xp/productoperations/flow/modality/ModalityCallback;", "ColorUtils", "Lbr/com/xp/productoperations/flow/modality/ModalityCallback;", "ColorUtilsCompanion", "Ljava/util/ArrayList;", "Lbr/com/xp/productoperations/acquisition/domain/model/ModalityValidation;", "FlutterError", "Lkotlin/Lazy;", "IsEnabledMessageCompanion", "()Ljava/util/ArrayList;", "Lbr/com/xp/components/radio/RadioAdapter;", "Lbr/com/xp/components/radio/RadioAdapter;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowModalitySelectorBinding;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowModalitySelectorBinding;", "()Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowModalitySelectorBinding;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ModalityFragment extends Fragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ModalityCallback ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private RadioAdapter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xp.productoperations.flow.modality.ModalityFragment$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 55;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ModalityFragment modalityFragment = this.IsEnabledMessageCompanion;
            if (i3 != 0) {
                return ModalityFragment.$r8$lambda$5kHOlDsBt2rqZYxkQAvuHCIGTvU(modalityFragment);
            }
            ModalityFragment.$r8$lambda$5kHOlDsBt2rqZYxkQAvuHCIGTvU(modalityFragment);
            throw null;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FragmentInvestmentFlowModalitySelectorBinding FlutterError;

    private final ArrayList<ModalityValidation> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        ArrayList<ModalityValidation> arrayList = (ArrayList) this.ColorUtils.getValue();
        int i3 = ToggleMessageCompanion + 11;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    private final FragmentInvestmentFlowModalitySelectorBinding ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentInvestmentFlowModalitySelectorBinding fragmentInvestmentFlowModalitySelectorBinding = this.FlutterError;
        Intrinsics.checkNotNull(fragmentInvestmentFlowModalitySelectorBinding);
        int i4 = IsEnabledMessage + 77;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentInvestmentFlowModalitySelectorBinding;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/productoperations/flow/modality/ModalityFragment$Companion;", "", "<init>", "()V", "", "Lbr/com/xp/productoperations/acquisition/domain/model/ModalityValidation;", "p0", "Landroidx/fragment/app/Fragment;", "IsEnabledMessageCompanion", "(Ljava/util/List;)Landroidx/fragment/app/Fragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static Fragment IsEnabledMessageCompanion(List<ModalityValidation> p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ModalityFragment modalityFragment = new ModalityFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("modality", new ArrayList<>(p0));
            modalityFragment.setArguments(bundle);
            ModalityFragment modalityFragment2 = modalityFragment;
            int i2 = ColorUtils + 73;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return modalityFragment2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        if (!(!(p0 instanceof ModalityCallback))) {
            int i2 = ToggleMessageCompanion + 3;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            this.ColorUtilsCompanion = (ModalityCallback) p0;
            if (i4 != 0) {
                throw null;
            }
            int i5 = i3 + 11;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        int i7 = ToggleMessageCompanion + 43;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError = FragmentInvestmentFlowModalitySelectorBinding.IsEnabledMessageCompanion(p0, p1);
            Intrinsics.checkNotNullExpressionValue(ColorUtils().ColorUtilsCompanion(), "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = FragmentInvestmentFlowModalitySelectorBinding.IsEnabledMessageCompanion(p0, p1);
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtils().ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        ConstraintLayout constraintLayout = constraintLayoutColorUtilsCompanion;
        int i3 = IsEnabledMessage + 111;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 43 / 0;
        }
        return constraintLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        Object obj = null;
        this.FlutterError = null;
        int i4 = IsEnabledMessage + 41;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtils(br.com.xp.productoperations.flow.modality.ModalityFragment r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.flow.modality.ModalityFragment.IsEnabledMessage
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xp.productoperations.flow.modality.ModalityFragment.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xp.productoperations.flow.modality.ModalityCallback r1 = r5.ColorUtilsCompanion
            r4 = 73
            int r4 = r4 / 0
            if (r1 != 0) goto L31
            goto L24
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xp.productoperations.flow.modality.ModalityCallback r1 = r5.ColorUtilsCompanion
            if (r1 != 0) goto L31
        L24:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            int r1 = br.com.xp.productoperations.flow.modality.ModalityFragment.IsEnabledMessage
            int r1 = r1 + 33
            int r4 = r1 % 128
            br.com.xp.productoperations.flow.modality.ModalityFragment.ToggleMessageCompanion = r4
            int r1 = r1 % r0
            r1 = r2
        L31:
            br.com.xp.components.radio.RadioAdapter r5 = r5.IsEnabledMessageCompanion
            if (r5 != 0) goto L42
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            int r5 = br.com.xp.productoperations.flow.modality.ModalityFragment.IsEnabledMessage
            int r5 = r5 + 81
            int r3 = r5 % 128
            br.com.xp.productoperations.flow.modality.ModalityFragment.ToggleMessageCompanion = r3
            int r5 = r5 % r0
            goto L43
        L42:
            r2 = r5
        L43:
            int r5 = r2.IsEnabledMessageCompanion()
            r1.FlutterError(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.flow.modality.ModalityFragment.ColorUtils(br.com.xp.productoperations.flow.modality.ModalityFragment):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ArrayList<ModalityValidation> arrayListIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayListIsEnabledMessageCompanion, 10));
        for (ModalityValidation modalityValidation : arrayListIsEnabledMessageCompanion) {
            arrayList.add(new RadioItem(modalityValidation.getTitle(), modalityValidation.getId(), modalityValidation.getSelected()));
        }
        RadioAdapter radioAdapter = null;
        this.IsEnabledMessageCompanion = new RadioAdapter(arrayList, null, 2, null);
        ColorUtils().ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.modality.ModalityFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 95;
                FlutterError = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    ModalityFragment.$r8$lambda$YktkKe20pZLsNPbMAzktuGSUACs(this.ColorUtils, view);
                    throw null;
                }
                ModalityFragment.$r8$lambda$YktkKe20pZLsNPbMAzktuGSUACs(this.ColorUtils, view);
                int i4 = FlutterError + 123;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        ColorUtils().ColorUtilsCompanion.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView = ColorUtils().ColorUtilsCompanion;
        RadioAdapter radioAdapter2 = this.IsEnabledMessageCompanion;
        if (radioAdapter2 == null) {
            int i2 = IsEnabledMessage + 25;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                throw null;
            }
        } else {
            int i4 = ToggleMessageCompanion + 83;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            radioAdapter = radioAdapter2;
        }
        recyclerView.setAdapter(radioAdapter);
    }

    private static final ArrayList ColorUtilsCompanion(ModalityFragment modalityFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(modalityFragment, "");
            Bundle bundleRequireArguments = modalityFragment.requireArguments();
            Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "");
            ArrayList parcelableArrayList = bundleRequireArguments.getParcelableArrayList("modality");
            Intrinsics.checkNotNull(parcelableArrayList);
            return parcelableArrayList;
        }
        Intrinsics.checkNotNullParameter(modalityFragment, "");
        Bundle bundleRequireArguments2 = modalityFragment.requireArguments();
        Intrinsics.checkNotNullExpressionValue(bundleRequireArguments2, "");
        ArrayList parcelableArrayList2 = bundleRequireArguments2.getParcelableArrayList("modality");
        Intrinsics.checkNotNull(parcelableArrayList2);
        int i3 = 72 / 0;
        return parcelableArrayList2;
    }

    private static /* synthetic */ void ColorUtils(ModalityFragment modalityFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtils(modalityFragment);
                throw null;
            }
            ColorUtils(modalityFragment);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 15;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    static {
        int i = ToggleMessage + 89;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$YktkKe20pZLsNPbMAzktuGSUACs(ModalityFragment modalityFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(modalityFragment, view);
        int i4 = ToggleMessageCompanion + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ ArrayList $r8$lambda$5kHOlDsBt2rqZYxkQAvuHCIGTvU(ModalityFragment modalityFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ArrayList arrayListColorUtilsCompanion = ColorUtilsCompanion(modalityFragment);
        int i4 = ToggleMessageCompanion + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return arrayListColorUtilsCompanion;
    }
}
