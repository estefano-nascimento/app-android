package br.com.xp.productoperations.flow;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowDuplicateOrderBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00168CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0019"}, d2 = {"Lbr/com/xp/productoperations/flow/DuplicateOrderFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "Lbr/com/xp/productoperations/flow/DuplicateOrderCallback;", "ColorUtils", "Lbr/com/xp/productoperations/flow/DuplicateOrderCallback;", "IsEnabledMessage", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowDuplicateOrderBinding;", "ColorUtilsCompanion", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowDuplicateOrderBinding;", "()Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowDuplicateOrderBinding;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DuplicateOrderFragment extends Fragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private DuplicateOrderCallback IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private FragmentInvestmentFlowDuplicateOrderBinding ColorUtils;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/flow/DuplicateOrderFragment$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xp/productoperations/flow/DuplicateOrderFragment;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xp/productoperations/flow/DuplicateOrderFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static DuplicateOrderFragment ColorUtilsCompanion(String p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            DuplicateOrderFragment duplicateOrderFragment = new DuplicateOrderFragment();
            Bundle bundle = new Bundle();
            bundle.putString("message", p0);
            duplicateOrderFragment.setArguments(bundle);
            int i2 = IsEnabledMessageCompanion + 25;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return duplicateOrderFragment;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final FragmentInvestmentFlowDuplicateOrderBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNull(this.ColorUtils);
            throw null;
        }
        FragmentInvestmentFlowDuplicateOrderBinding fragmentInvestmentFlowDuplicateOrderBinding = this.ColorUtils;
        Intrinsics.checkNotNull(fragmentInvestmentFlowDuplicateOrderBinding);
        int i3 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return fragmentInvestmentFlowDuplicateOrderBinding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        try {
            this.IsEnabledMessage = (DuplicateOrderCallback) p0;
            int i4 = IsEnabledMessage + 49;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" must implement LogoutUser");
            throw new ClassCastException(sb.toString());
        }
    }

    private static final void ColorUtilsCompanion(DuplicateOrderFragment duplicateOrderFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(duplicateOrderFragment, "");
        DuplicateOrderCallback duplicateOrderCallback = duplicateOrderFragment.IsEnabledMessage;
        if (duplicateOrderCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            duplicateOrderCallback = null;
        }
        duplicateOrderCallback.CoroutineDebuggingKt();
        int i4 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils = FragmentInvestmentFlowDuplicateOrderBinding.ColorUtilsCompanion(p0, p1);
            getArguments();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = FragmentInvestmentFlowDuplicateOrderBinding.ColorUtilsCompanion(p0, p1);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("message") : null;
        IsEnabledMessage().IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.DuplicateOrderFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 19;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                DuplicateOrderFragment.$r8$lambda$n_KYi87hI_Lue_ZJNb_nil_jb0c(this.ColorUtilsCompanion, view);
                int i6 = IsEnabledMessageCompanion + 71;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    throw null;
                }
            }
        });
        if (string != null) {
            int i3 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                IsEnabledMessage().ColorUtilsCompanion.setText(string);
                int i4 = 76 / 0;
            } else {
                IsEnabledMessage().ColorUtilsCompanion.setText(string);
            }
        }
        ConstraintLayout constraintLayoutFlutterError = IsEnabledMessage().FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        return constraintLayoutFlutterError;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onDestroyView();
        this.ColorUtils = null;
        if (i3 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void ColorUtils(DuplicateOrderFragment duplicateOrderFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtilsCompanion(duplicateOrderFragment);
                Callback.onClick_exit();
                int i4 = 17 / 0;
            } else {
                ColorUtilsCompanion(duplicateOrderFragment);
                Callback.onClick_exit();
            }
            int i5 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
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

    static {
        int i = FlutterError + 97;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$n_KYi87hI_Lue_ZJNb_nil_jb0c(DuplicateOrderFragment duplicateOrderFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(duplicateOrderFragment, view);
        if (i3 != 0) {
            throw null;
        }
    }
}
