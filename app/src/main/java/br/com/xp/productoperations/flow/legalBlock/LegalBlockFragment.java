package br.com.xp.productoperations.flow.legalBlock;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowLegalBlockBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00158CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0019"}, d2 = {"Lbr/com/xp/productoperations/flow/legalBlock/LegalBlockFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "Lbr/com/xp/productoperations/flow/legalBlock/LegalBlockCallback;", "ColorUtilsCompanion", "Lbr/com/xp/productoperations/flow/legalBlock/LegalBlockCallback;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowLegalBlockBinding;", "ColorUtils", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowLegalBlockBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowLegalBlockBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LegalBlockFragment extends Fragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FragmentInvestmentFlowLegalBlockBinding IsEnabledMessageCompanion;
    private LegalBlockCallback ColorUtilsCompanion;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/flow/legalBlock/LegalBlockFragment$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xp/productoperations/flow/legalBlock/LegalBlockFragment;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xp/productoperations/flow/legalBlock/LegalBlockFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static LegalBlockFragment IsEnabledMessageCompanion(String p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            LegalBlockFragment legalBlockFragment = new LegalBlockFragment();
            Bundle bundle = new Bundle();
            bundle.putString("message", p0);
            legalBlockFragment.setArguments(bundle);
            int i2 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return legalBlockFragment;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final FragmentInvestmentFlowLegalBlockBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNull(this.IsEnabledMessageCompanion);
            throw null;
        }
        FragmentInvestmentFlowLegalBlockBinding fragmentInvestmentFlowLegalBlockBinding = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(fragmentInvestmentFlowLegalBlockBinding);
        return fragmentInvestmentFlowLegalBlockBinding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        try {
            this.ColorUtilsCompanion = (LegalBlockCallback) p0;
            int i4 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 46 / 0;
            }
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" must implement LogoutUser");
            throw new ClassCastException(sb.toString());
        }
    }

    private static final void FlutterError(LegalBlockFragment legalBlockFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(legalBlockFragment, "");
        LegalBlockCallback legalBlockCallback = legalBlockFragment.ColorUtilsCompanion;
        if (legalBlockCallback == null) {
            int i4 = IsEnabledMessage + 121;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                int i6 = 96 / 0;
            }
            int i7 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            legalBlockCallback = null;
        }
        legalBlockCallback._BOUNDARY();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        String string;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = FragmentInvestmentFlowLegalBlockBinding.IsEnabledMessage(p0, p1);
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i2 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            string = arguments.getString("message");
        } else {
            string = null;
        }
        ColorUtilsCompanion().FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.legalBlock.LegalBlockFragment$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 37;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                LegalBlockFragment.$r8$lambda$wRaHRPcHQTmz7TUAX0Obd_PwRZw(this.ColorUtils, view);
                int i7 = IsEnabledMessage + 89;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        if (string != null) {
            ColorUtilsCompanion().ColorUtilsCompanion.setText(string);
            int i4 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        ConstraintLayout constraintLayoutFlutterError = ColorUtilsCompanion().FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        ConstraintLayout constraintLayout = constraintLayoutFlutterError;
        int i6 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 32 / 0;
        }
        return constraintLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessageCompanion = null;
        int i4 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void FlutterError(LegalBlockFragment legalBlockFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(legalBlockFragment);
                Callback.onClick_exit();
                throw null;
            }
            FlutterError(legalBlockFragment);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = ToggleMessageCompanion + 17;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 98 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$wRaHRPcHQTmz7TUAX0Obd_PwRZw(LegalBlockFragment legalBlockFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(legalBlockFragment, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
