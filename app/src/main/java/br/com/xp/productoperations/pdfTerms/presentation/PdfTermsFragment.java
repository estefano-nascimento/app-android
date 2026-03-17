package br.com.xp.productoperations.pdfTerms.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import br.com.xp.base.BaseFragment;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowPdfTermBinding;
import br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.widgets.tabbar.R;
import com.dynatrace.android.callback.Callback;
import com.github.barteksc.pdfviewer.listener.OnErrorListener;
import com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener;
import com.google.android.material.snackbar.Snackbar;
import java.io.InputStream;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 42\u00020\u00012\u00020\u0002:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J!\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004R\u0016\u0010\u0016\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001b\u0010\u001d\u001a\u00020-8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u0018\u0010\u0018\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u00102R\u0014\u0010.\u001a\u0002018CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u00103"}, d2 = {"Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsFragment;", "Lbr/com/xp/base/BaseFragment;", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IView;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Ljava/io/InputStream;", "ColorUtilsCompanion", "(Ljava/io/InputStream;)V", "FlutterError", "showLoading", "onDestroy", "hideLoadingNow", "Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermCallback;", "ColorUtils", "Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermCallback;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsPresenter;", "presenter", "Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsPresenter;", "getPresenter", "()Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsPresenter;", "setPresenter", "(Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsPresenter;)V", "", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "()Ljava/lang/String;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowPdfTermBinding;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowPdfTermBinding;", "()Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowPdfTermBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfTermsFragment extends BaseFragment implements PdfTermsContract.IView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private PdfTermCallback ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private FragmentInvestmentFlowPdfTermBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xp.productoperations.pdfTerms.presentation.PdfTermsFragment$$ExternalSyntheticLambda3
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                PdfTermsFragment.m308$r8$lambda$7xfXQEcjAe7KwEWRrWi_eSWHDQ(this.ColorUtils);
                obj.hashCode();
                throw null;
            }
            String strM308$r8$lambda$7xfXQEcjAe7KwEWRrWi_eSWHDQ = PdfTermsFragment.m308$r8$lambda$7xfXQEcjAe7KwEWRrWi_eSWHDQ(this.ColorUtils);
            int i3 = IsEnabledMessageCompanion + 35;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return strM308$r8$lambda$7xfXQEcjAe7KwEWRrWi_eSWHDQ;
            }
            obj.hashCode();
            throw null;
        }
    });

    @Inject
    public PdfTermsPresenter presenter;

    @Inject
    public IReporter reporter;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i2;
        int i9 = (~(i7 | i8)) | (~(i3 | i2)) | (~(i6 | i2));
        int i10 = ~i6;
        int i11 = (~(i10 | i2)) | i3;
        int i12 = (~(i2 | i3 | i6)) | (~(i8 | i10));
        int i13 = i3 + i6 + i4 + ((-373584967) * i) + ((-1711780345) * i5);
        int i14 = i13 * i13;
        int i15 = (i3 * 1075882953) + 1902575616 + (1075882953 * i6) + ((-462509112) * i9) + (925018224 * i11) + (462509112 * i12) + (1538392064 * i4) + ((-375259136) * i) + ((-1109524480) * i5) + (585564160 * i14);
        int i16 = ((i3 * 235012993) - 778813113) + (i6 * 235012993) + (i9 * (-632)) + (i11 * 1264) + (i12 * 632) + (i4 * 235013625) + (i * 915899377) + (i5 * (-1709701169)) + (i14 * 1974403072);
        int i17 = i15 + (i16 * i16 * (-848756736));
        if (i17 == 1) {
            return IsEnabledMessage(objArr);
        }
        if (i17 == 2) {
            return FlutterError(objArr);
        }
        PdfTermsFragment pdfTermsFragment = (PdfTermsFragment) objArr[0];
        int i18 = 2 % 2;
        int i19 = IsEnabledMessage + 117;
        FlutterError = i19 % 128;
        int i20 = i19 % 2;
        FragmentInvestmentFlowPdfTermBinding fragmentInvestmentFlowPdfTermBinding = pdfTermsFragment.FlutterError;
        Intrinsics.checkNotNull(fragmentInvestmentFlowPdfTermBinding);
        int i21 = FlutterError + 97;
        IsEnabledMessage = i21 % 128;
        int i22 = i21 % 2;
        return fragmentInvestmentFlowPdfTermBinding;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsFragment$Companion;", "", "<init>", "()V", "", "p0", "p1", "p2", "Landroidx/fragment/app/Fragment;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroidx/fragment/app/Fragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static Fragment IsEnabledMessageCompanion(String p0, String p1, String p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            PdfTermsFragment pdfTermsFragment = new PdfTermsFragment();
            Bundle bundle = new Bundle();
            bundle.putString("pdf_url", p0);
            bundle.putString("category_value", p1);
            bundle.putString("title_value", p2);
            pdfTermsFragment.setArguments(bundle);
            PdfTermsFragment pdfTermsFragment2 = pdfTermsFragment;
            int i2 = FlutterError + 5;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 20 / 0;
            }
            return pdfTermsFragment2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        IReporter iReporter = this.reporter;
        Object obj = null;
        if (iReporter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = FlutterError + 25;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        int i4 = FlutterError + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iReporter;
        }
        obj.hashCode();
        throw null;
    }

    public final PdfTermsPresenter getPresenter() {
        int i = 2 % 2;
        PdfTermsPresenter pdfTermsPresenter = this.presenter;
        Object obj = null;
        if (pdfTermsPresenter != null) {
            int i2 = IsEnabledMessage + 125;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return pdfTermsPresenter;
            }
            obj.hashCode();
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = IsEnabledMessage + 57;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.ColorUtils.getValue();
        int i4 = IsEnabledMessage + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    private static final String ColorUtils(PdfTermsFragment pdfTermsFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pdfTermsFragment, "");
            pdfTermsFragment.getArguments();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pdfTermsFragment, "");
        Bundle arguments = pdfTermsFragment.getArguments();
        if (arguments != null) {
            int i3 = FlutterError + 107;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                String string = arguments.getString("title_value");
                int i4 = 54 / 0;
                if (string != null) {
                    return string;
                }
            } else {
                String string2 = arguments.getString("title_value");
                if (string2 != null) {
                    return string2;
                }
            }
        }
        String string3 = pdfTermsFragment.getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        return string3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) throws Exception {
        PdfTermsFragment pdfTermsFragment = (PdfTermsFragment) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        super.onAttach(context);
        try {
            pdfTermsFragment.ColorUtilsCompanion = (PdfTermCallback) context;
            int i4 = FlutterError + 17;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(context);
            sb.append(" must implement PdfTermCallback");
            throw new ClassCastException(sb.toString());
        } catch (Exception e) {
            throw e;
        }
    }

    private static final void ColorUtilsCompanion(PdfTermsFragment pdfTermsFragment, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pdfTermsFragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        PdfTermCallback pdfTermCallback = pdfTermsFragment.ColorUtilsCompanion;
        if (pdfTermCallback == null) {
            int i2 = FlutterError + 21;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            pdfTermCallback = null;
        }
        pdfTermCallback.ToggleMessage(str);
        int i4 = FlutterError + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        final String string;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError = FragmentInvestmentFlowPdfTermBinding.ColorUtils(p0, p1);
            getArguments();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = FragmentInvestmentFlowPdfTermBinding.ColorUtils(p0, p1);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("category_value")) == null) {
            int i3 = FlutterError + 111;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            string = "";
        }
        ((FragmentInvestmentFlowPdfTermBinding) ColorUtils(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 81557477, R.string.IsEnabledMessage(), new Object[]{this}, R.string.IsEnabledMessage(), -81557477)).WakelockPlusApi.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.pdfTerms.presentation.PdfTermsFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 103;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                PdfTermsFragment.m307$r8$lambda$7kqHu42kdFVbdaRdIdxCVuvI3Q(this.ColorUtilsCompanion, string, view);
                int i8 = ColorUtils + 73;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    throw null;
                }
            }
        });
        ConstraintLayout constraintLayoutFlutterError = ((FragmentInvestmentFlowPdfTermBinding) ColorUtils(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 81557477, R.string.IsEnabledMessage(), new Object[]{this}, R.string.IsEnabledMessage(), -81557477)).FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        return constraintLayoutFlutterError;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.FlutterError = null;
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        int i5 = FlutterError + 97;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        String string;
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i4 = IsEnabledMessage + 15;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            string = arguments.getString("pdf_url");
        } else {
            string = null;
        }
        ((FragmentInvestmentFlowPdfTermBinding) ColorUtils(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 81557477, R.string.IsEnabledMessage(), new Object[]{this}, R.string.IsEnabledMessage(), -81557477)).ColorUtils.setText(IsEnabledMessageCompanion());
        getPresenter().IsEnabledMessageCompanion(string);
        int i6 = FlutterError + 83;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 5 / 0;
        }
    }

    private static final void IsEnabledMessageCompanion(PdfTermsFragment pdfTermsFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfTermsFragment, "");
        pdfTermsFragment.hideLoadingNow();
        int i4 = FlutterError + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessageCompanion(PdfTermsFragment pdfTermsFragment, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pdfTermsFragment, "");
            pdfTermsFragment.hideLoadingNow();
            pdfTermsFragment.FlutterError();
            IReporter reporter = pdfTermsFragment.getReporter();
            Intrinsics.checkNotNull(th);
            reporter.FlutterError(th);
            return;
        }
        Intrinsics.checkNotNullParameter(pdfTermsFragment, "");
        pdfTermsFragment.hideLoadingNow();
        pdfTermsFragment.FlutterError();
        IReporter reporter2 = pdfTermsFragment.getReporter();
        Intrinsics.checkNotNull(th);
        reporter2.FlutterError(th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract.IView
    public final void ColorUtilsCompanion(InputStream p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ((FragmentInvestmentFlowPdfTermBinding) ColorUtils(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 81557477, R.string.IsEnabledMessage(), new Object[]{this}, R.string.IsEnabledMessage(), -81557477)).FlutterError.fromStream(p0).defaultPage(0).enableSwipe(true).onLoad(new OnLoadCompleteListener() { // from class: br.com.xp.productoperations.pdfTerms.presentation.PdfTermsFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener
            public final void IsEnabledMessage(int i2) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                PdfTermsFragment.m310$r8$lambda$TO6GqaOkEF1FwU1oa1VkGe3TI(this.IsEnabledMessage, i2);
                if (i5 == 0) {
                    int i6 = 30 / 0;
                }
            }
        }).onError(new OnErrorListener() { // from class: br.com.xp.productoperations.pdfTerms.presentation.PdfTermsFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.github.barteksc.pdfviewer.listener.OnErrorListener
            public final void ColorUtilsCompanion(Throwable th) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 29;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                PdfTermsFragment.m309$r8$lambda$8BH1_H0Mm763Uzf1m6YNbIts9c(this.ColorUtilsCompanion, th);
                if (i4 == 0) {
                    int i5 = 75 / 0;
                }
            }
        }).load();
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract.IView
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Snackbar.make(((FragmentInvestmentFlowPdfTermBinding) ColorUtils(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 81557477, R.string.IsEnabledMessage(), new Object[]{this}, R.string.IsEnabledMessage(), -81557477)).FlutterError, "Não foi possível abrir a visualização do arquivo", -1).show();
        } else {
            Snackbar.make(((FragmentInvestmentFlowPdfTermBinding) ColorUtils(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 81557477, R.string.IsEnabledMessage(), new Object[]{this}, R.string.IsEnabledMessage(), -81557477)).FlutterError, "Não foi possível abrir a visualização do arquivo", -1).show();
            throw null;
        }
    }

    @Override // br.com.xp.base.BaseFragment, br.com.xp.base.BaseMvpView
    public final void showLoading() {
        FragmentInvestmentFlowPdfTermBinding fragmentInvestmentFlowPdfTermBinding;
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        Object[] objArr = new Object[1];
        if (i2 % 2 == 0) {
            objArr[0] = this;
            fragmentInvestmentFlowPdfTermBinding = (FragmentInvestmentFlowPdfTermBinding) ColorUtils(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 81557477, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -81557477);
        } else {
            objArr[0] = this;
            fragmentInvestmentFlowPdfTermBinding = (FragmentInvestmentFlowPdfTermBinding) ColorUtils(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 81557477, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -81557477);
        }
        fragmentInvestmentFlowPdfTermBinding.IsEnabledMessage.setVisibility(0);
        int i3 = IsEnabledMessage + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        getPresenter().detachView();
        super.onDestroy();
        int i4 = IsEnabledMessage + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseFragment, br.com.xp.base.BaseMvpView
    public final void hideLoadingNow() {
        ProgressBar progressBar;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 61;
        FlutterError = i3 % 128;
        Object[] objArr = new Object[1];
        if (i3 % 2 != 0) {
            objArr[0] = this;
            progressBar = ((FragmentInvestmentFlowPdfTermBinding) ColorUtils(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 81557477, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -81557477)).IsEnabledMessage;
            i = 47;
        } else {
            objArr[0] = this;
            progressBar = ((FragmentInvestmentFlowPdfTermBinding) ColorUtils(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 81557477, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -81557477)).IsEnabledMessage;
            i = 8;
        }
        progressBar.setVisibility(i);
        int i4 = FlutterError + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PdfTermsFragment pdfTermsFragment = (PdfTermsFragment) objArr[0];
        String str = (String) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtilsCompanion(pdfTermsFragment, str);
                throw null;
            }
            ColorUtilsCompanion(pdfTermsFragment, str);
            Callback.onClick_exit();
            int i4 = FlutterError + 13;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 3 / 0;
            }
            return null;
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
    }

    public final void setPresenter(PdfTermsPresenter pdfTermsPresenter) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfTermsPresenter, "");
        this.presenter = pdfTermsPresenter;
        int i4 = IsEnabledMessage + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseFragment, dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context p0) {
        ColorUtils(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1503644680, R.string.IsEnabledMessage(), new Object[]{this, p0}, R.string.IsEnabledMessage(), 1503644681);
    }

    private final FragmentInvestmentFlowPdfTermBinding ColorUtilsCompanion() {
        return (FragmentInvestmentFlowPdfTermBinding) ColorUtils(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 81557477, R.string.IsEnabledMessage(), new Object[]{this}, R.string.IsEnabledMessage(), -81557477);
    }

    static {
        int i = ToggleMessageCompanion + 121;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            int i2 = 51 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$TO6GqaOkEF1FwU1oa1VkGe3T--I, reason: not valid java name */
    public static /* synthetic */ void m310$r8$lambda$TO6GqaOkEF1FwU1oa1VkGe3TI(PdfTermsFragment pdfTermsFragment, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 91;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion(pdfTermsFragment);
        if (i4 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$8BH1_H0Mm763Uzf1m6YNbIts9-c, reason: not valid java name */
    public static /* synthetic */ void m309$r8$lambda$8BH1_H0Mm763Uzf1m6YNbIts9c(PdfTermsFragment pdfTermsFragment, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(pdfTermsFragment, th);
        if (i3 != 0) {
            int i4 = 55 / 0;
        }
        int i5 = FlutterError + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$7xfXQEcjAe7KwEWRrWi_e-SWHDQ, reason: not valid java name */
    public static /* synthetic */ String m308$r8$lambda$7xfXQEcjAe7KwEWRrWi_eSWHDQ(PdfTermsFragment pdfTermsFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(pdfTermsFragment);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strColorUtils = ColorUtils(pdfTermsFragment);
        int i3 = FlutterError + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtils;
    }

    /* JADX INFO: renamed from: $r8$lambda$7kqHu42kdFVb-daRdIdxCVuvI3Q, reason: not valid java name */
    public static /* synthetic */ void m307$r8$lambda$7kqHu42kdFVbdaRdIdxCVuvI3Q(PdfTermsFragment pdfTermsFragment, String str, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 473999781, R.string.IsEnabledMessage(), new Object[]{pdfTermsFragment, str, view}, R.string.IsEnabledMessage(), -473999779);
        int i4 = FlutterError + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
