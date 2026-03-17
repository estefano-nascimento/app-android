package br.com.xp.productoperations.flow.bankSelector;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.XPProgressDialog;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.acquisition.domain.model.RedemptionInformative;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowBankBinding;
import br.com.xp.productoperations.flow.bankSelector.domain.IBankSelectorAnalytics;
import br.com.xp.productoperations.redemption.data.model.BankAccount;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.xpinc.soma.dialog.SomaDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 +2\u00020\u0001:\u0003+,-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0016\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0019\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010(\u001a\u00020$8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0016\u0010'R\u0018\u0010%\u001a\u0004\u0018\u00010)8\u0004@\u0004X\u0085\f¢\u0006\u0006\n\u0004\b(\u0010*"}, d2 = {"Lbr/com/xp/productoperations/flow/bankSelector/BankSelectorFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/productoperations/flow/bankSelector/BankAdapter;", "IsEnabledMessageCompanion", "Lbr/com/xp/productoperations/flow/bankSelector/BankAdapter;", "Lbr/com/xp/productoperations/flow/bankSelector/BankSelectorFragment$BankSelectorCallback;", "ColorUtils", "Lbr/com/xp/productoperations/flow/bankSelector/BankSelectorFragment$BankSelectorCallback;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowBankBinding;", "WakelockPlusApi", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowBankBinding;", "Lbr/com/xp/productoperations/flow/bankSelector/domain/IBankSelectorAnalytics;", "IsEnabledMessage", "Lbr/com/xp/productoperations/flow/bankSelector/domain/IBankSelectorAnalytics;", "Lbr/com/xp/productoperations/flow/bankSelector/BankSelectorViewModel;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xp/productoperations/flow/bankSelector/BankSelectorViewModel;", "ColorUtilsCompanion", "Lbr/com/xp/components/XPProgressDialog;", "Lbr/com/xp/components/XPProgressDialog;", "Companion", "BankSelectorCallback", "InvestmentSummary"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankSelectorFragment extends BaseMvvmFragment {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCodec = 1;
    private BankSelectorCallback ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    protected XPProgressDialog WakelockPlusApiCompanion;
    private IBankSelectorAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private BankAdapter FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private FragmentInvestmentFlowBankBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtilsCompanion;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(BankSelectorFragment.class, "vm", "getVm()Lbr/com/xp/productoperations/flow/bankSelector/BankSelectorViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0005\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/flow/bankSelector/BankSelectorFragment$BankSelectorCallback;", "", "Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "p0", "", "FlutterError", "(Lbr/com/xp/productoperations/redemption/data/model/BankAccount;)V", "Lbr/com/xp/productoperations/flow/bankSelector/domain/IBankSelectorAnalytics;", "()Lbr/com/xp/productoperations/flow/bankSelector/domain/IBankSelectorAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface BankSelectorCallback {
        IBankSelectorAnalytics FlutterError();

        void FlutterError(BankAccount p0);
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = i7 | i3;
        int i9 = ~i8;
        int i10 = ~i;
        int i11 = i9 | (~(i10 | i3));
        int i12 = i8 | i10;
        int i13 = (~(i | i3)) | (~(i7 | (~i3)));
        int i14 = i3 + i4 + i2 + ((-1311665080) * i6) + (1761575915 * i5);
        int i15 = i14 * i14;
        int i16 = ((-2073022045) * i3) + 412680192 + (1917570655 * i4) + (i11 * (-1995296350)) + (1995296350 * i12) + ((-1995296350) * i13) + ((-77725696) * i2) + (175112192 * i6) + ((-649461760) * i5) + (1783169024 * i15);
        int i17 = ((i3 * 1226044109) - 1701849991) + (i4 * 1226043089) + (i11 * 510) + (i12 * AppToAppConstants.ERROR_AUTHENTICATION_CLOSED) + (i13 * 510) + (i2 * 1226043599) + (i6 * (-858626504)) + (i5 * 1069087493) + (i15 * 1627848704);
        return i16 + ((i17 * i17) * 739704832) != 1 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public BankSelectorFragment() {
        final BankSelectorFragment bankSelectorFragment = this;
        this.ColorUtilsCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(BankSelectorViewModel.class), bankSelectorFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.productoperations.flow.bankSelector.BankSelectorFragment$special$$inlined$appViewModel$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 111;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = bankSelectorFragment.getFactory();
                int i4 = IsEnabledMessage + 65;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 49;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = IsEnabledMessageCompanion + 21;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/productoperations/flow/bankSelector/BankSelectorFragment$Companion;", "", "<init>", "()V", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ColorUtilsCompanion;", "p0", "Lbr/com/xp/productoperations/flow/bankSelector/BankSelectorFragment;", "IsEnabledMessage", "(Ljava/util/ArrayList;)Lbr/com/xp/productoperations/flow/bankSelector/BankSelectorFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static BankSelectorFragment IsEnabledMessage(ArrayList<String> p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            BankSelectorFragment bankSelectorFragment = new BankSelectorFragment();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("header_value", p0);
            bankSelectorFragment.setArguments(bundle);
            int i2 = FlutterError + 67;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return bankSelectorFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApiCodec + 75;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    private final BankSelectorViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        BankSelectorViewModel bankSelectorViewModel = (BankSelectorViewModel) this.ColorUtilsCompanion.FlutterError(this, FlutterError[0]);
        int i4 = ToggleMessageCompanion + 13;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return bankSelectorViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context p0) throws Exception {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        Messages_gKt = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                super.onAttach(p0);
                this.ColorUtils = (BankSelectorCallback) p0;
                int i3 = ToggleMessageCompanion + 25;
                Messages_gKt = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            super.onAttach(p0);
            try {
                this.ColorUtils = (BankSelectorCallback) p0;
                Object obj = null;
                obj.hashCode();
                throw null;
            } catch (Exception e) {
                throw e;
            }
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" must implement BankSelectorCallback");
            throw new ClassCastException(sb.toString());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        this.WakelockPlusApiCompanion = new XPProgressDialog();
        int i2 = Messages_gKt + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void FlutterError(BankSelectorFragment bankSelectorFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        Messages_gKt = i2 % 128;
        BankAdapter bankAdapter = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankSelectorFragment, "");
            BankSelectorCallback bankSelectorCallback = bankSelectorFragment.ColorUtils;
            throw null;
        }
        Intrinsics.checkNotNullParameter(bankSelectorFragment, "");
        BankSelectorCallback bankSelectorCallback2 = bankSelectorFragment.ColorUtils;
        if (bankSelectorCallback2 == null) {
            int i3 = ToggleMessageCompanion + 13;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            bankSelectorCallback2 = null;
        }
        BankAdapter bankAdapter2 = bankSelectorFragment.FlutterError;
        if (bankAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            bankAdapter = bankAdapter2;
        }
        bankSelectorCallback2.FlutterError(bankAdapter.IsEnabledMessageCompanion());
        int i5 = ToggleMessageCompanion + 77;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 84 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentInvestmentFlowBankBinding fragmentInvestmentFlowBankBinding = (FragmentInvestmentFlowBankBinding) DataBindingUtil.inflate(p0, R.layout.ToggleMessage, p1, false);
        this.IsEnabledMessageCompanion = fragmentInvestmentFlowBankBinding;
        FragmentInvestmentFlowBankBinding fragmentInvestmentFlowBankBinding2 = null;
        if (fragmentInvestmentFlowBankBinding == null) {
            int i2 = ToggleMessageCompanion + 55;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowBankBinding = null;
        }
        fragmentInvestmentFlowBankBinding.ColorUtilsCompanion(FlutterError());
        BankSelectorCallback bankSelectorCallback = this.ColorUtils;
        if (bankSelectorCallback == null) {
            int i4 = Messages_gKt + 77;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 75 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            bankSelectorCallback = null;
        }
        this.IsEnabledMessage = bankSelectorCallback.FlutterError();
        Bundle arguments = getArguments();
        ArrayList<String> stringArrayList = arguments != null ? arguments.getStringArrayList("header_value") : null;
        if (stringArrayList != null) {
            String str = stringArrayList.get(0);
            Intrinsics.checkNotNullExpressionValue(str, "");
            String str2 = stringArrayList.get(1);
            Intrinsics.checkNotNullExpressionValue(str2, "");
            FlutterError(str, str2);
        }
        FragmentInvestmentFlowBankBinding fragmentInvestmentFlowBankBinding3 = this.IsEnabledMessageCompanion;
        if (fragmentInvestmentFlowBankBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowBankBinding3 = null;
        }
        fragmentInvestmentFlowBankBinding3.ToggleMessage.setEnabled(false);
        FragmentInvestmentFlowBankBinding fragmentInvestmentFlowBankBinding4 = this.IsEnabledMessageCompanion;
        if (fragmentInvestmentFlowBankBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowBankBinding4 = null;
        }
        fragmentInvestmentFlowBankBinding4.ToggleMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.bankSelector.BankSelectorFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 109;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                BankSelectorFragment.m290$r8$lambda$Cw_VFFFqndcOhyCBgFvH3kAjqo(this.IsEnabledMessage, view);
                int i9 = FlutterError + 119;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 36 / 0;
                }
            }
        });
        FragmentInvestmentFlowBankBinding fragmentInvestmentFlowBankBinding5 = this.IsEnabledMessageCompanion;
        if (fragmentInvestmentFlowBankBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentInvestmentFlowBankBinding2 = fragmentInvestmentFlowBankBinding5;
        }
        ConstraintLayout constraintLayout = fragmentInvestmentFlowBankBinding2.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        return constraintLayout;
    }

    /* JADX INFO: renamed from: br.com.xp.productoperations.flow.bankSelector.BankSelectorFragment$onViewCreated$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<BankAccount, Unit> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        public final void IsEnabledMessageCompanion(BankAccount bankAccount) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(bankAccount, "");
                ((BankSelectorViewModel) this.receiver).ColorUtils(bankAccount);
            } else {
                Intrinsics.checkNotNullParameter(bankAccount, "");
                ((BankSelectorViewModel) this.receiver).ColorUtils(bankAccount);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(BankAccount bankAccount) {
            Unit unit;
            int i = 2 % 2;
            int i2 = FlutterError + 89;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessageCompanion(bankAccount);
            if (i3 == 0) {
                unit = Unit.INSTANCE;
                int i4 = 8 / 0;
            } else {
                unit = Unit.INSTANCE;
            }
            int i5 = IsEnabledMessageCompanion + 19;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return unit;
            }
            throw null;
        }

        AnonymousClass1(Object obj) {
            super(1, obj, BankSelectorViewModel.class, "onAccountSelected", "onAccountSelected(Lbr/com/xp/productoperations/redemption/data/model/BankAccount;)V", 0);
        }
    }

    private static final Unit FlutterError(BankSelectorFragment bankSelectorFragment, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankSelectorFragment, "");
        BankAdapter bankAdapter = bankSelectorFragment.FlutterError;
        FragmentInvestmentFlowBankBinding fragmentInvestmentFlowBankBinding = null;
        if (bankAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ToggleMessageCompanion + 115;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            bankAdapter = null;
        }
        Intrinsics.checkNotNull(list);
        bankAdapter.IsEnabledMessageCompanion(list);
        FragmentInvestmentFlowBankBinding fragmentInvestmentFlowBankBinding2 = bankSelectorFragment.IsEnabledMessageCompanion;
        if (fragmentInvestmentFlowBankBinding2 == null) {
            int i4 = ToggleMessageCompanion + 59;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowBankBinding.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentInvestmentFlowBankBinding = fragmentInvestmentFlowBankBinding2;
        }
        fragmentInvestmentFlowBankBinding.ToggleMessage.setEnabled(true);
        XPProgressDialog xPProgressDialog = bankSelectorFragment.WakelockPlusApiCompanion;
        if (xPProgressDialog != null) {
            int i5 = ToggleMessageCompanion + 55;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                xPProgressDialog.dismiss();
                int i6 = 57 / 0;
            } else {
                xPProgressDialog.dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        BankSelectorFragment bankSelectorFragment = (BankSelectorFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankSelectorFragment, "");
        XPProgressDialog xPProgressDialog = bankSelectorFragment.WakelockPlusApiCompanion;
        if (xPProgressDialog != null) {
            int i4 = ToggleMessageCompanion + 61;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                xPProgressDialog.dismiss();
                throw null;
            }
            xPProgressDialog.dismiss();
        }
        Toast.makeText(bankSelectorFragment.getContext(), bankSelectorFragment.getString(R.string.ColorUtils), 1).show();
        Unit unit = Unit.INSTANCE;
        int i5 = ToggleMessageCompanion + 71;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 43 / 0;
        }
        return unit;
    }

    private static final Unit ColorUtils(BankSelectorFragment bankSelectorFragment, RedemptionInformative redemptionInformative) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankSelectorFragment, "");
        FragmentInvestmentFlowBankBinding fragmentInvestmentFlowBankBinding = bankSelectorFragment.IsEnabledMessageCompanion;
        if (fragmentInvestmentFlowBankBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = Messages_gKt + 49;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            fragmentInvestmentFlowBankBinding = null;
        }
        SomaDialog somaDialog = fragmentInvestmentFlowBankBinding.IsEnabledMessage;
        somaDialog.setTitle(redemptionInformative.getTitle());
        somaDialog.setMessage(redemptionInformative.getDescription());
        Intrinsics.checkNotNull(somaDialog);
        KotlinExtensionsKt.ToggleMessageCompanion(somaDialog);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        IBankSelectorAnalytics iBankSelectorAnalytics = this.IsEnabledMessage;
        BankAdapter bankAdapter = null;
        if (iBankSelectorAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            iBankSelectorAnalytics = null;
        }
        this.FlutterError = new BankAdapter(iBankSelectorAnalytics, new AnonymousClass1(FlutterError()));
        FragmentInvestmentFlowBankBinding fragmentInvestmentFlowBankBinding = this.IsEnabledMessageCompanion;
        if (fragmentInvestmentFlowBankBinding == null) {
            int i2 = ToggleMessageCompanion + 49;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = Messages_gKt + 117;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            fragmentInvestmentFlowBankBinding = null;
        }
        RecyclerView recyclerView = fragmentInvestmentFlowBankBinding.IsEnabledMessageCompanion;
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        BankAdapter bankAdapter2 = this.FlutterError;
        if (bankAdapter2 == null) {
            int i6 = ToggleMessageCompanion + 111;
            Messages_gKt = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i7 = 80 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            bankAdapter = bankAdapter2;
        }
        recyclerView.setAdapter(bankAdapter);
        FlutterError().ColorUtils().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xp.productoperations.flow.bankSelector.BankSelectorFragment$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = ColorUtilsCompanion + 125;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                Unit unitM289$r8$lambda$5Ic6cO8_XPOvNkeKiM8x7gRBs = BankSelectorFragment.m289$r8$lambda$5Ic6cO8_XPOvNkeKiM8x7gRBs(this.IsEnabledMessageCompanion, (List) obj);
                int i11 = ColorUtilsCompanion + 63;
                IsEnabledMessage = i11 % 128;
                if (i11 % 2 == 0) {
                    return unitM289$r8$lambda$5Ic6cO8_XPOvNkeKiM8x7gRBs;
                }
                throw null;
            }
        }));
        FlutterError().IsEnabledMessage().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xp.productoperations.flow.bankSelector.BankSelectorFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                Unit unit$r8$lambda$FukQJtmvDS9Mdbj0rE2nHHQjIGU = BankSelectorFragment.$r8$lambda$FukQJtmvDS9Mdbj0rE2nHHQjIGU(this.ColorUtils, (Unit) obj);
                int i11 = IsEnabledMessage + 77;
                ColorUtilsCompanion = i11 % 128;
                if (i11 % 2 != 0) {
                    return unit$r8$lambda$FukQJtmvDS9Mdbj0rE2nHHQjIGU;
                }
                throw null;
            }
        }));
        XPProgressDialog xPProgressDialog = this.WakelockPlusApiCompanion;
        if (xPProgressDialog != null) {
            int i8 = ToggleMessageCompanion + 71;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
            xPProgressDialog.ColorUtilsCompanion(getChildFragmentManager(), false, 0L, R.color.FlutterError);
        }
        FlutterError().IsEnabledMessageCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xp.productoperations.flow.bankSelector.BankSelectorFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit$r8$lambda$Ze4qE3w7Eb3OPHnhVb7AC7TPrIU;
                int i10 = 2 % 2;
                int i11 = ColorUtils + 73;
                FlutterError = i11 % 128;
                if (i11 % 2 == 0) {
                    unit$r8$lambda$Ze4qE3w7Eb3OPHnhVb7AC7TPrIU = BankSelectorFragment.$r8$lambda$Ze4qE3w7Eb3OPHnhVb7AC7TPrIU(this.IsEnabledMessage, (RedemptionInformative) obj);
                    int i12 = 34 / 0;
                } else {
                    unit$r8$lambda$Ze4qE3w7Eb3OPHnhVb7AC7TPrIU = BankSelectorFragment.$r8$lambda$Ze4qE3w7Eb3OPHnhVb7AC7TPrIU(this.IsEnabledMessage, (RedemptionInformative) obj);
                }
                int i13 = FlutterError + 77;
                ColorUtils = i13 % 128;
                int i14 = i13 % 2;
                return unit$r8$lambda$Ze4qE3w7Eb3OPHnhVb7AC7TPrIU;
            }
        }));
        FlutterError().FlutterError();
    }

    private final void FlutterError(String p0, String p1) {
        int i = 2 % 2;
        FragmentInvestmentFlowBankBinding fragmentInvestmentFlowBankBinding = this.IsEnabledMessageCompanion;
        FragmentInvestmentFlowBankBinding fragmentInvestmentFlowBankBinding2 = null;
        if (fragmentInvestmentFlowBankBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ToggleMessageCompanion + 117;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            fragmentInvestmentFlowBankBinding = null;
        }
        fragmentInvestmentFlowBankBinding.ColorUtils.setLabelText(p0);
        FragmentInvestmentFlowBankBinding fragmentInvestmentFlowBankBinding3 = this.IsEnabledMessageCompanion;
        if (fragmentInvestmentFlowBankBinding3 == null) {
            int i4 = ToggleMessageCompanion + 27;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentInvestmentFlowBankBinding2 = fragmentInvestmentFlowBankBinding3;
        }
        fragmentInvestmentFlowBankBinding2.ColorUtils.setValueText(p1);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014R#\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/productoperations/flow/bankSelector/BankSelectorFragment$InvestmentSummary;", "Landroid/os/Parcelable;", "", "", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/util/List;)V", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "describeContents", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getItems", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class InvestmentSummary implements Parcelable {
        public static final Parcelable.Creator<InvestmentSummary> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;
        private final List<List<String>> items;

        /* JADX WARN: Multi-variable type inference failed */
        public InvestmentSummary(List<? extends List<String>> list) {
            Intrinsics.checkNotNullParameter(list, "");
            this.items = list;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            if (!(p0 instanceof InvestmentSummary)) {
                boolean zEquals = super.equals(p0);
                int i5 = ColorUtils + 103;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 26 / 0;
                }
                return zEquals;
            }
            int i7 = i3 + 39;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                return Intrinsics.areEqual(this.items, ((InvestmentSummary) p0).items);
            }
            Intrinsics.areEqual(this.items, ((InvestmentSummary) p0).items);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.items.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.items.hashCode();
            int i3 = IsEnabledMessageCompanion + 91;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<InvestmentSummary> {
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ InvestmentSummary[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 107;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    ColorUtilsCompanion(i);
                    throw null;
                }
                InvestmentSummary[] investmentSummaryArrColorUtilsCompanion = ColorUtilsCompanion(i);
                int i4 = IsEnabledMessage + 113;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return investmentSummaryArrColorUtilsCompanion;
            }

            private static InvestmentSummary[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion;
                int i4 = i3 + 1;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                InvestmentSummary[] investmentSummaryArr = new InvestmentSummary[i];
                int i6 = i3 + 113;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return investmentSummaryArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ InvestmentSummary createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                InvestmentSummary investmentSummaryIsEnabledMessage = IsEnabledMessage(parcel);
                int i4 = IsEnabledMessageCompanion + 79;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 32 / 0;
                }
                return investmentSummaryIsEnabledMessage;
            }

            private static InvestmentSummary IsEnabledMessage(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                int i2 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i2);
                int i3 = IsEnabledMessageCompanion + 113;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                for (int i5 = 0; i5 != i2; i5++) {
                    int i6 = IsEnabledMessage + 23;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    arrayList.add(parcel.createStringArrayList());
                }
                return new InvestmentSummary(arrayList);
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 75;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            List<List<String>> list = this.items;
            p0.writeInt(list.size());
            Iterator<List<String>> it = list.iterator();
            while (it.hasNext()) {
                int i4 = IsEnabledMessageCompanion + 111;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                p0.writeStringList(it.next());
                int i6 = IsEnabledMessageCompanion + 43;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            int i8 = IsEnabledMessageCompanion + 117;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        }

        public final List<List<String>> getItems() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 125;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            List<List<String>> list = this.items;
            int i5 = i2 + 33;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return list;
            }
            throw null;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 13;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 103;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = IsEnabledMessage + 115;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 56 / 0;
            }
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        BankSelectorFragment bankSelectorFragment = (BankSelectorFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(bankSelectorFragment);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 109;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final Unit ColorUtils(BankSelectorFragment bankSelectorFragment) {
        return (Unit) IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{bankSelectorFragment}, -1606439920, 1606439920, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    public static /* synthetic */ Unit $r8$lambda$Ze4qE3w7Eb3OPHnhVb7AC7TPrIU(BankSelectorFragment bankSelectorFragment, RedemptionInformative redemptionInformative) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(bankSelectorFragment, redemptionInformative);
        int i4 = Messages_gKt + 33;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit $r8$lambda$FukQJtmvDS9Mdbj0rE2nHHQjIGU(BankSelectorFragment bankSelectorFragment, Unit unit) {
        Unit unit2;
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            unit2 = (Unit) IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{bankSelectorFragment}, -1606439920, 1606439920, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage());
            int i3 = 14 / 0;
        } else {
            unit2 = (Unit) IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{bankSelectorFragment}, -1606439920, 1606439920, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage());
        }
        int i4 = Messages_gKt + 53;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit2;
    }

    /* JADX INFO: renamed from: $r8$lambda$Cw_VFFFqndcOhyCBgFvH-3kAjqo, reason: not valid java name */
    public static /* synthetic */ void m290$r8$lambda$Cw_VFFFqndcOhyCBgFvH3kAjqo(BankSelectorFragment bankSelectorFragment, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{bankSelectorFragment, view}, 1579602425, -1579602424, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage());
            int i3 = 47 / 0;
        } else {
            IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{bankSelectorFragment, view}, 1579602425, -1579602424, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage());
        }
        int i4 = ToggleMessageCompanion + 81;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$5Ic6cO8_XPOv--NkeKiM8x7gRBs, reason: not valid java name */
    public static /* synthetic */ Unit m289$r8$lambda$5Ic6cO8_XPOvNkeKiM8x7gRBs(BankSelectorFragment bankSelectorFragment, List list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(bankSelectorFragment, list);
        int i4 = ToggleMessageCompanion + 95;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }
}
