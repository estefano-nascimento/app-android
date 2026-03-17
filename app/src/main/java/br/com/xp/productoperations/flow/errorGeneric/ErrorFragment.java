package br.com.xp.productoperations.flow.errorGeneric;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.view.result.ActivityResultCaller;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowBlockBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\u00168CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0019"}, d2 = {"Lbr/com/xp/productoperations/flow/errorGeneric/ErrorFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "Lbr/com/xp/productoperations/flow/errorGeneric/ErrorViewCallback;", "FlutterError", "Lbr/com/xp/productoperations/flow/errorGeneric/ErrorViewCallback;", "IsEnabledMessage", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowBlockBinding;", "IsEnabledMessageCompanion", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowBlockBinding;", "()Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowBlockBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ErrorFragment extends Fragment {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ErrorViewCallback IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FragmentInvestmentFlowBlockBinding FlutterError;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/productoperations/flow/errorGeneric/ErrorFragment$Companion;", "", "<init>", "()V", "", "p0", "p1", "Lbr/com/xp/productoperations/flow/errorGeneric/ErrorFragment;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/productoperations/flow/errorGeneric/ErrorFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static ErrorFragment ColorUtils(String p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ErrorFragment errorFragment = new ErrorFragment();
            Bundle bundle = new Bundle();
            bundle.putString("title_value", p0);
            bundle.putString("text_value", p1);
            errorFragment.setArguments(bundle);
            int i2 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 34 / 0;
            }
            return errorFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final FragmentInvestmentFlowBlockBinding IsEnabledMessage() {
        FragmentInvestmentFlowBlockBinding fragmentInvestmentFlowBlockBinding;
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentInvestmentFlowBlockBinding = this.FlutterError;
            Intrinsics.checkNotNull(fragmentInvestmentFlowBlockBinding);
            int i3 = 26 / 0;
        } else {
            fragmentInvestmentFlowBlockBinding = this.FlutterError;
            Intrinsics.checkNotNull(fragmentInvestmentFlowBlockBinding);
        }
        int i4 = ColorUtilsCompanion + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return fragmentInvestmentFlowBlockBinding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context p0) throws Exception {
        ErrorViewCallback errorViewCallback;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        try {
            try {
                if (getParentFragment() instanceof ErrorViewCallback) {
                    int i2 = ColorUtils + 27;
                    ColorUtilsCompanion = i2 % 128;
                    if (i2 % 2 == 0) {
                        ActivityResultCaller parentFragment = getParentFragment();
                        Intrinsics.checkNotNull(parentFragment, "");
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    ActivityResultCaller parentFragment2 = getParentFragment();
                    Intrinsics.checkNotNull(parentFragment2, "");
                    errorViewCallback = (ErrorViewCallback) parentFragment2;
                } else {
                    errorViewCallback = (ErrorViewCallback) p0;
                }
                this.IsEnabledMessage = errorViewCallback;
                int i3 = ColorUtilsCompanion + 5;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            } catch (Exception e) {
                throw e;
            }
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" must implement LogoutUser");
            throw new ClassCastException(sb.toString());
        }
    }

    private static final void FlutterError(ErrorFragment errorFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(errorFragment, "");
        ErrorViewCallback errorViewCallback = errorFragment.IsEnabledMessage;
        if (errorViewCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ColorUtilsCompanion + 109;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            errorViewCallback = null;
        }
        errorViewCallback.ICustomTabsCallback();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        String string;
        String string2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = FragmentInvestmentFlowBlockBinding.ColorUtils(p0, p1);
        Bundle arguments = getArguments();
        Object obj = null;
        if (arguments != null) {
            int i2 = ColorUtils + 109;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            string = arguments.getString("title_value");
        } else {
            string = null;
        }
        if (arguments != null) {
            int i4 = ColorUtils + 35;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                arguments.getString("text_value");
                obj.hashCode();
                throw null;
            }
            string2 = arguments.getString("text_value");
        } else {
            string2 = null;
        }
        if (string != null) {
            IsEnabledMessage().FlutterError.setText(string);
        }
        if (string2 != null) {
            int i5 = ColorUtilsCompanion + 69;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                IsEnabledMessage().ColorUtilsCompanion.setText(string2);
                obj.hashCode();
                throw null;
            }
            IsEnabledMessage().ColorUtilsCompanion.setText(string2);
            int i6 = ColorUtilsCompanion + 101;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        IsEnabledMessage().IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.errorGeneric.ErrorFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 71;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                ErrorFragment.$r8$lambda$snYuLyqLEKFV8hZaSYeOFmtjMfE(this.ColorUtilsCompanion, view);
                if (i10 == 0) {
                    int i11 = 30 / 0;
                }
            }
        });
        RelativeLayout relativeLayoutIsEnabledMessage = IsEnabledMessage().IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(relativeLayoutIsEnabledMessage, "");
        return relativeLayoutIsEnabledMessage;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.FlutterError = null;
        int i4 = ColorUtils + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ void ColorUtils(ErrorFragment errorFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(errorFragment);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 43;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = IsEnabledMessage + 31;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$snYuLyqLEKFV8hZaSYeOFmtjMfE(ErrorFragment errorFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(errorFragment, view);
        int i4 = ColorUtils + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 38 / 0;
        }
    }
}
