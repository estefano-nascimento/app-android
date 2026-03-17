package br.com.xp.productoperations.flow;

import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowPrivateCreditTermBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\u0013\u001a\u00020\u00168CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0019"}, d2 = {"Lbr/com/xp/productoperations/flow/PrivateCreditTermFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onDestroyView", "Landroid/content/Context;", "onAttach", "(Landroid/content/Context;)V", "Lbr/com/xp/productoperations/flow/PrivateCreditTermCallback;", "IsEnabledMessage", "Lbr/com/xp/productoperations/flow/PrivateCreditTermCallback;", "ColorUtils", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowPrivateCreditTermBinding;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowPrivateCreditTermBinding;", "ColorUtilsCompanion", "()Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowPrivateCreditTermBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PrivateCreditTermFragment extends Fragment {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FragmentInvestmentFlowPrivateCreditTermBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private PrivateCreditTermCallback ColorUtils;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/productoperations/flow/PrivateCreditTermFragment$Companion;", "", "<init>", "()V", "", "p0", "p1", "Lbr/com/xp/productoperations/flow/PrivateCreditTermFragment;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/productoperations/flow/PrivateCreditTermFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        public static PrivateCreditTermFragment ColorUtilsCompanion(String p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            PrivateCreditTermFragment privateCreditTermFragment = new PrivateCreditTermFragment();
            Bundle bundle = new Bundle();
            bundle.putString("title_value", p0);
            bundle.putString("subtitle_title", p1);
            privateCreditTermFragment.setArguments(bundle);
            int i2 = ColorUtilsCompanion + 123;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return privateCreditTermFragment;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final FragmentInvestmentFlowPrivateCreditTermBinding IsEnabledMessage() {
        FragmentInvestmentFlowPrivateCreditTermBinding fragmentInvestmentFlowPrivateCreditTermBinding;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentInvestmentFlowPrivateCreditTermBinding = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(fragmentInvestmentFlowPrivateCreditTermBinding);
            int i3 = 65 / 0;
        } else {
            fragmentInvestmentFlowPrivateCreditTermBinding = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(fragmentInvestmentFlowPrivateCreditTermBinding);
        }
        int i4 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fragmentInvestmentFlowPrivateCreditTermBinding;
    }

    private static final void ColorUtils(PrivateCreditTermFragment privateCreditTermFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(privateCreditTermFragment, "");
        PrivateCreditTermCallback privateCreditTermCallback = privateCreditTermFragment.ColorUtils;
        if (privateCreditTermCallback == null) {
            int i2 = ColorUtilsCompanion + 13;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            privateCreditTermCallback = null;
        }
        privateCreditTermCallback.WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        String string;
        String string2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion = FragmentInvestmentFlowPrivateCreditTermBinding.FlutterError(p0, p1);
        Bundle arguments = getArguments();
        Object obj = null;
        if (arguments != null) {
            int i2 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                arguments.getString("title_value");
                throw null;
            }
            string = arguments.getString("title_value");
        } else {
            string = null;
        }
        if (arguments != null) {
            int i3 = IsEnabledMessageCompanion + 19;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                arguments.getString("subtitle_title");
                obj.hashCode();
                throw null;
            }
            string2 = arguments.getString("subtitle_title");
        } else {
            string2 = null;
        }
        if (string != null) {
            int i4 = IsEnabledMessageCompanion + 99;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            IsEnabledMessage().IsEnabledMessage.setText(string);
        }
        if (string2 != null) {
            IsEnabledMessage().ColorUtils.setText(Html.fromHtml(string2));
        }
        IsEnabledMessage().IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.PrivateCreditTermFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 5;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    PrivateCreditTermFragment.$r8$lambda$3akK0neMjAexvNLniOpdbBGMJOI(this.FlutterError, view);
                    int i8 = 78 / 0;
                } else {
                    PrivateCreditTermFragment.$r8$lambda$3akK0neMjAexvNLniOpdbBGMJOI(this.FlutterError, view);
                }
                int i9 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 != 0) {
                    throw null;
                }
            }
        });
        ConstraintLayout constraintLayoutColorUtils = IsEnabledMessage().ColorUtils();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtils, "");
        ConstraintLayout constraintLayout = constraintLayoutColorUtils;
        int i6 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return constraintLayout;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        Object obj = null;
        this.ColorUtilsCompanion = null;
        int i4 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        try {
            this.ColorUtils = (PrivateCreditTermCallback) p0;
            int i4 = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 28 / 0;
            }
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" must implement PrivateCreditTermCallback");
            throw new ClassCastException(sb.toString());
        }
    }

    private static /* synthetic */ void IsEnabledMessage(PrivateCreditTermFragment privateCreditTermFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(privateCreditTermFragment);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = FlutterError + 23;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$3akK0neMjAexvNLniOpdbBGMJOI(PrivateCreditTermFragment privateCreditTermFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(privateCreditTermFragment, view);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
