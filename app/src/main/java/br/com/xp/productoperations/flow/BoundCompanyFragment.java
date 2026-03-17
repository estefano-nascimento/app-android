package br.com.xp.productoperations.flow;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.acquisition.domain.model.CustomerBoundCompany;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowBoundCompanyBinding;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.InitialValueObservable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.koin.androidx.scope.R;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0014\u0010\u0014\u001a\u00020\u001d8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010 "}, d2 = {"Lbr/com/xp/productoperations/flow/BoundCompanyFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroy", "onDestroyView", "", "ColorUtils", "()Z", "Lbr/com/xp/productoperations/flow/BoundCompanyCallback;", "Lbr/com/xp/productoperations/flow/BoundCompanyCallback;", "IsEnabledMessage", "Lio/reactivex/disposables/CompositeDisposable;", "FlutterError", "Lio/reactivex/disposables/CompositeDisposable;", "IsEnabledMessageCompanion", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowBoundCompanyBinding;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowBoundCompanyBinding;", "ColorUtilsCompanion", "()Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowBoundCompanyBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BoundCompanyFragment extends Fragment {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public BoundCompanyCallback IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public CompositeDisposable IsEnabledMessageCompanion = new CompositeDisposable();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FragmentInvestmentFlowBoundCompanyBinding ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = (~((~i) | i4)) | (~(i4 | i6));
        int i8 = (~i4) | (~i6);
        int i9 = i7 | (~(i8 | i));
        int i10 = (~i8) | i;
        int i11 = ~(i6 | i);
        int i12 = i + i4 + i2 + ((-417414852) * i5) + (1247522396 * i3);
        int i13 = i12 * i12;
        int i14 = (i * (-1219797419)) + 1526988800 + ((-1219797419) * i4) + (825712212 * i9) + ((-1651424424) * i10) + ((-825712212) * i11) + ((-2045509632) * i2) + ((-2135949312) * i5) + ((-953155584) * i3) + ((-430374912) * i13);
        int i15 = ((i * 184508743) - 476012450) + (i4 * 184508743) + (i9 * (-996)) + (i10 * 1992) + (i11 * 996) + (i2 * 184509739) + (i5 * (-953474796)) + (i3 * (-288057996)) + (i13 * (-839712768));
        if (i14 + (i15 * i15 * 1709113344) == 1) {
            return ColorUtils(objArr);
        }
        BoundCompanyFragment boundCompanyFragment = (BoundCompanyFragment) objArr[0];
        int i16 = 2 % 2;
        int i17 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i17 % 128;
        int i18 = i17 % 2;
        Intrinsics.checkNotNullParameter(boundCompanyFragment, "");
        boundCompanyFragment.IsEnabledMessageCompanion().ColorUtils.setEnabled(true);
        Unit unit = Unit.INSTANCE;
        int i19 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i19 % 128;
        int i20 = i19 % 2;
        return unit;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/flow/BoundCompanyFragment$Companion;", "", "<init>", "()V", "Lbr/com/xp/productoperations/acquisition/domain/model/CustomerBoundCompany;", "p0", "Lbr/com/xp/productoperations/flow/BoundCompanyFragment;", "IsEnabledMessageCompanion", "(Lbr/com/xp/productoperations/acquisition/domain/model/CustomerBoundCompany;)Lbr/com/xp/productoperations/flow/BoundCompanyFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static BoundCompanyFragment IsEnabledMessageCompanion(CustomerBoundCompany p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            BoundCompanyFragment boundCompanyFragment = new BoundCompanyFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("customerBoundCompany", p0);
            boundCompanyFragment.setArguments(bundle);
            int i2 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 23 / 0;
            }
            return boundCompanyFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final FragmentInvestmentFlowBoundCompanyBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FragmentInvestmentFlowBoundCompanyBinding fragmentInvestmentFlowBoundCompanyBinding = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(fragmentInvestmentFlowBoundCompanyBinding);
            return fragmentInvestmentFlowBoundCompanyBinding;
        }
        FragmentInvestmentFlowBoundCompanyBinding fragmentInvestmentFlowBoundCompanyBinding2 = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(fragmentInvestmentFlowBoundCompanyBinding2);
        int i3 = 56 / 0;
        return fragmentInvestmentFlowBoundCompanyBinding2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context p0) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        try {
            this.IsEnabledMessage = (BoundCompanyCallback) p0;
            int i4 = ColorUtilsCompanion + 91;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" must implement BoundCompanyCallback");
            throw new ClassCastException(sb.toString());
        } catch (Exception e) {
            throw e;
        }
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        BoundCompanyFragment boundCompanyFragment = (BoundCompanyFragment) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(boundCompanyFragment, "");
        BoundCompanyCallback boundCompanyCallback = boundCompanyFragment.IsEnabledMessage;
        if (boundCompanyCallback != null) {
            int i2 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            boundCompanyCallback.ColorUtilsCompanion(boundCompanyFragment.ColorUtils());
        }
        int i4 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 95 / 0;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion = FragmentInvestmentFlowBoundCompanyBinding.IsEnabledMessageCompanion(p0, p1);
        Bundle arguments = getArguments();
        CustomerBoundCompany customerBoundCompany = null;
        if (arguments != null) {
            int i2 = ColorUtilsCompanion + 29;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            customerBoundCompany = (CustomerBoundCompany) arguments.getParcelable("customerBoundCompany");
        }
        if (customerBoundCompany != null) {
            int i3 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            IsEnabledMessageCompanion().FlutterError.setText(customerBoundCompany.getTerm());
            IsEnabledMessageCompanion().WakelockPlusApi.setText(customerBoundCompany.getTitle());
        }
        CompositeDisposable compositeDisposable = this.IsEnabledMessageCompanion;
        InitialValueObservable.Skipped skipped = new InitialValueObservable.Skipped();
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.flow.BoundCompanyFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 15;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                Unit unit$r8$lambda$CMSKkKKt_ooXtKEZJEInZ2DSfus = BoundCompanyFragment.$r8$lambda$CMSKkKKt_ooXtKEZJEInZ2DSfus(this.ColorUtils, (Integer) obj);
                int i8 = IsEnabledMessage + 97;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    return unit$r8$lambda$CMSKkKKt_ooXtKEZJEInZ2DSfus;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(skipped.subscribe(new Consumer() { // from class: br.com.xp.productoperations.flow.BoundCompanyFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 41;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                BoundCompanyFragment.$r8$lambda$9495CsPbnkTMbdyT7p7D13O5fQQ(function1, obj);
                int i8 = FlutterError + 35;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
            }
        }));
        IsEnabledMessageCompanion().ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.BoundCompanyFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    BoundCompanyFragment.$r8$lambda$7Sv6ZLKLR0NTPsCYXZ4xf8z8SgE(this.FlutterError, view);
                    throw null;
                }
                BoundCompanyFragment.$r8$lambda$7Sv6ZLKLR0NTPsCYXZ4xf8z8SgE(this.FlutterError, view);
                int i7 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 37 / 0;
                }
            }
        });
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessageCompanion().IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessage, "");
        return constraintLayoutIsEnabledMessage;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            super.onDestroy();
            this.IsEnabledMessageCompanion.dispose();
            int i3 = 18 / 0;
        } else {
            super.onDestroy();
            this.IsEnabledMessageCompanion.dispose();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.ColorUtilsCompanion = null;
        if (i3 != 0) {
            throw null;
        }
    }

    private final boolean ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion().IsEnabledMessageCompanion.getCheckedRadioButtonId();
            int i3 = R.id.AudioAttributesImplApi21Parcelizer;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (IsEnabledMessageCompanion().IsEnabledMessageCompanion.getCheckedRadioButtonId() == R.id.AudioAttributesImplApi21Parcelizer) {
            int i4 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = R.id.AudioAttributesImplApi26Parcelizer;
        int i7 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 3 / 2;
        }
        return false;
    }

    private static final void ColorUtilsCompanion(BoundCompanyFragment boundCompanyFragment) {
        FlutterError(new Object[]{boundCompanyFragment}, 1682922729, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), -1682922728, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage());
    }

    private static final Unit ColorUtils(BoundCompanyFragment boundCompanyFragment) {
        return (Unit) FlutterError(new Object[]{boundCompanyFragment}, 1896889859, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), -1896889859, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage());
    }

    private static /* synthetic */ void FlutterError(BoundCompanyFragment boundCompanyFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(new Object[]{boundCompanyFragment}, 1682922729, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), -1682922728, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage());
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessage + 115;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$CMSKkKKt_ooXtKEZJEInZ2DSfus(BoundCompanyFragment boundCompanyFragment, Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 != 0) {
            objArr[0] = boundCompanyFragment;
            int iIsEnabledMessage = R.dimen.IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        objArr[0] = boundCompanyFragment;
        int iIsEnabledMessage2 = R.dimen.IsEnabledMessage();
        Unit unit = (Unit) FlutterError(objArr, 1896889859, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), -1896889859, R.dimen.IsEnabledMessage(), iIsEnabledMessage2);
        int i3 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$9495CsPbnkTMbdyT7p7D13O5fQQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$7Sv6ZLKLR0NTPsCYXZ4xf8z8SgE(BoundCompanyFragment boundCompanyFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        FlutterError(boundCompanyFragment, view);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
