package br.com.xp.productoperations.flow.dateSelector.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import br.com.xp.components.DateSelectedListener;
import br.com.xp.components.XPOrderDatePickerView;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.acquisition.domain.model.FooterInfo;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowDatePickerBinding;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.snackbar.Snackbar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 '2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001'B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u0018\u0010\u001dJ'\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u001eR\u001b\u0010\u0018\u001a\u00020\u001f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b\u0015\u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u0017\u001a\u00020%8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0018\u0010&"}, d2 = {"Lbr/com/xp/productoperations/flow/dateSelector/presentation/DatePickerFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/HasHeader;", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "", "FlutterError", "(ZLjava/lang/String;)V", "ColorUtilsCompanion", "ColorUtils", "", "IsEnabledMessageCompanion", "(I)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FooterInfo;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FooterInfo;)V", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DatePickerInvestmentFlowViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xp/productoperations/flow/dateSelector/presentation/DatePickerInvestmentFlowViewModel;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowDatePickerBinding;", "IsEnabledMessage", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowDatePickerBinding;", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DatePickerCallback;", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DatePickerCallback;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DatePickerFragment extends BaseMvvmFragment implements HasHeader, DateValidatorCallback {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(DatePickerFragment.class, "viewModel", "getViewModel()Lbr/com/xp/productoperations/flow/dateSelector/presentation/DatePickerInvestmentFlowViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private DatePickerCallback ColorUtilsCompanion;
    private FragmentInvestmentFlowDatePickerBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = ~i4;
        int i11 = i9 | (~(i10 | i3));
        int i12 = i8 | i2;
        int i13 = ~(i12 | i4);
        int i14 = (~(i3 | i7)) | (~(i8 | i10)) | (~i12);
        int i15 = i2 + i4 + i5 + (1650861130 * i) + ((-924421097) * i6);
        int i16 = i15 * i15;
        int i17 = (i2 * (-405912681)) + 1474035712 + ((-405912681) * i4) + (i11 * (-1619411862)) + (1619411862 * i13) + ((-1619411862) * i14) + ((-2025324544) * i5) + (986710016 * i) + ((-948436992) * i6) + ((-1864630272) * i16);
        int i18 = ((i2 * (-959335331)) - 587927435) + (i4 * (-959335331)) + (i11 * 462) + (i13 * (-462)) + (i14 * 462) + (i5 * (-959334869)) + (i * 22983790) + (i6 * 637852125) + (i16 * (-1124859904));
        return i17 + ((i18 * i18) * (-1807482880)) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    public DatePickerFragment() {
        final DatePickerFragment datePickerFragment = this;
        this.ColorUtils = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(DatePickerInvestmentFlowViewModel.class), datePickerFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtils + 95;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = datePickerFragment.getFactory();
                int i4 = ColorUtils + 29;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 21;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return FlutterError();
                }
                FlutterError();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    public static final /* synthetic */ DatePickerCallback access$getDatePickerCallback$p(DatePickerFragment datePickerFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DatePickerCallback datePickerCallback = datePickerFragment.ColorUtilsCompanion;
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
        return datePickerCallback;
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u000f\u001a\u00020\u000e2\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xp/productoperations/flow/dateSelector/presentation/DatePickerFragment$Companion;", "", "<init>", "()V", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ColorUtilsCompanion;", "p0", "Lbr/com/xp/productoperations/acquisition/domain/model/FooterInfo;", "p1", "", "p2", "p3", "p4", "Landroidx/fragment/app/Fragment;", "FlutterError", "(Ljava/util/ArrayList;Lbr/com/xp/productoperations/acquisition/domain/model/FooterInfo;ILjava/lang/String;Ljava/lang/String;)Landroidx/fragment/app/Fragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static Fragment FlutterError(ArrayList<String> p0, FooterInfo p1, int p2, String p3, String p4) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            DatePickerFragment datePickerFragment = new DatePickerFragment();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("header_value", p0);
            bundle.putParcelable("footer_values", p1);
            bundle.putInt("picker_view_type", p2);
            bundle.putString("scheduled_date", p3);
            bundle.putString("summary_title", p4);
            datePickerFragment.setArguments(bundle);
            DatePickerFragment datePickerFragment2 = datePickerFragment;
            int i2 = FlutterError + 73;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return datePickerFragment2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = Messages_gKt + 81;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private final DatePickerInvestmentFlowViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DatePickerInvestmentFlowViewModel datePickerInvestmentFlowViewModel = (DatePickerInvestmentFlowViewModel) this.ColorUtils.FlutterError(this, ColorUtilsCompanion[0]);
        int i4 = FlutterError + 123;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return datePickerInvestmentFlowViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        try {
            this.ColorUtilsCompanion = (DatePickerCallback) p0;
            int i4 = ToggleMessageCompanion + 9;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 68 / 0;
            }
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" must implement LogoutUser");
            throw new ClassCastException(sb.toString());
        }
    }

    private static final void IsEnabledMessageCompanion(DatePickerFragment datePickerFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(datePickerFragment, "");
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding = datePickerFragment.IsEnabledMessage;
        DatePickerCallback datePickerCallback = null;
        if (fragmentInvestmentFlowDatePickerBinding == null) {
            int i2 = ToggleMessageCompanion + 31;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                datePickerCallback.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowDatePickerBinding = null;
        }
        XPOrderDatePickerView xPOrderDatePickerView = fragmentInvestmentFlowDatePickerBinding.IsEnabledMessageCompanion;
        datePickerFragment.FlutterError().ColorUtilsCompanion(xPOrderDatePickerView.FlutterError());
        DatePickerCallback datePickerCallback2 = datePickerFragment.ColorUtilsCompanion;
        if (datePickerCallback2 == null) {
            int i3 = ToggleMessageCompanion + 31;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i4 != 0) {
                throw null;
            }
        } else {
            datePickerCallback = datePickerCallback2;
        }
        datePickerCallback.IsEnabledMessage(xPOrderDatePickerView.IsEnabledMessage(), xPOrderDatePickerView.FlutterError());
        int i5 = FlutterError + 123;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 61 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        ArrayList<String> stringArrayList;
        Integer numValueOf;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding = (FragmentInvestmentFlowDatePickerBinding) DataBindingUtil.inflate(getLayoutInflater(), R.layout.WakelockPlusApi, p1, false);
        this.IsEnabledMessage = fragmentInvestmentFlowDatePickerBinding;
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding2 = null;
        if (fragmentInvestmentFlowDatePickerBinding == null) {
            int i2 = ToggleMessageCompanion + 115;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 41 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            fragmentInvestmentFlowDatePickerBinding = null;
        }
        fragmentInvestmentFlowDatePickerBinding.setLifecycleOwner(this);
        fragmentInvestmentFlowDatePickerBinding.FlutterError(FlutterError());
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i4 = ToggleMessageCompanion + 15;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                arguments.getStringArrayList("header_value");
                throw null;
            }
            stringArrayList = arguments.getStringArrayList("header_value");
        } else {
            stringArrayList = null;
        }
        FooterInfo footerInfo = arguments != null ? (FooterInfo) arguments.getParcelable("footer_values") : null;
        if (arguments != null) {
            int i5 = ToggleMessageCompanion + 33;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                Integer.valueOf(arguments.getInt("picker_view_type"));
                fragmentInvestmentFlowDatePickerBinding2.hashCode();
                throw null;
            }
            numValueOf = Integer.valueOf(arguments.getInt("picker_view_type"));
        } else {
            numValueOf = null;
        }
        String string = arguments != null ? arguments.getString("scheduled_date") : null;
        String string2 = arguments != null ? arguments.getString("summary_title") : null;
        if (numValueOf != null) {
            IsEnabledMessageCompanion(numValueOf.intValue());
        }
        if (string != null) {
            int i6 = FlutterError + 111;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            if (!(!StringsKt.isBlank(string))) {
                string = null;
            }
            if (string != null) {
                FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding3 = this.IsEnabledMessage;
                if (fragmentInvestmentFlowDatePickerBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentInvestmentFlowDatePickerBinding3 = null;
                }
                fragmentInvestmentFlowDatePickerBinding3.IsEnabledMessageCompanion.setScheduled(KotlinExtensionsKt.ColorUtils(string));
            }
        }
        if (stringArrayList != null) {
            int i8 = FlutterError + 35;
            ToggleMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                throw null;
            }
            FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding4 = this.IsEnabledMessage;
            if (fragmentInvestmentFlowDatePickerBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowDatePickerBinding4 = null;
            }
            View root = fragmentInvestmentFlowDatePickerBinding4.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "");
            String str = stringArrayList.get(0);
            Intrinsics.checkNotNullExpressionValue(str, "");
            String str2 = stringArrayList.get(1);
            Intrinsics.checkNotNullExpressionValue(str2, "");
            ColorUtils(root, str, str2);
            int i9 = ToggleMessageCompanion + 21;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        }
        if (footerInfo != null) {
            ColorUtils(footerInfo);
        }
        if (string2 != null) {
            FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding5 = this.IsEnabledMessage;
            if (fragmentInvestmentFlowDatePickerBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowDatePickerBinding5 = null;
            }
            fragmentInvestmentFlowDatePickerBinding5.FlutterError.setText(string2);
        }
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding6 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowDatePickerBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowDatePickerBinding6 = null;
        }
        fragmentInvestmentFlowDatePickerBinding6.Messages_gKt.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = 2 % 2;
                int i12 = IsEnabledMessageCompanion + 13;
                FlutterError = i12 % 128;
                int i13 = i12 % 2;
                DatePickerFragment.$r8$lambda$Ht6_p27BwEglQQFGUv_SnDHVgB8(this.ColorUtilsCompanion, view);
                int i14 = IsEnabledMessageCompanion + 103;
                FlutterError = i14 % 128;
                int i15 = i14 % 2;
            }
        });
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding7 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowDatePickerBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowDatePickerBinding7 = null;
        }
        fragmentInvestmentFlowDatePickerBinding7.IsEnabledMessageCompanion.FlutterError(new DateSelectedListener() { // from class: br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerFragment.onCreateView.9
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // br.com.xp.components.DateSelectedListener
            public final void ColorUtilsCompanion(String p02) {
                int i11 = 2 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                DatePickerCallback datePickerCallbackAccess$getDatePickerCallback$p = DatePickerFragment.access$getDatePickerCallback$p(DatePickerFragment.this);
                if (datePickerCallbackAccess$getDatePickerCallback$p == null) {
                    int i12 = IsEnabledMessageCompanion + 69;
                    FlutterError = i12 % 128;
                    int i13 = i12 % 2;
                    Object obj = null;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    if (i13 != 0) {
                        obj.hashCode();
                        throw null;
                    }
                    datePickerCallbackAccess$getDatePickerCallback$p = null;
                }
                datePickerCallbackAccess$getDatePickerCallback$p.ColorUtils(p02, DatePickerFragment.this);
                int i14 = FlutterError + 51;
                IsEnabledMessageCompanion = i14 % 128;
                int i15 = i14 % 2;
            }
        });
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding8 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowDatePickerBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowDatePickerBinding8 = null;
        }
        fragmentInvestmentFlowDatePickerBinding8.WakelockPlusApi.FlutterError();
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding9 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowDatePickerBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentInvestmentFlowDatePickerBinding2 = fragmentInvestmentFlowDatePickerBinding9;
        }
        return fragmentInvestmentFlowDatePickerBinding2.getRoot();
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DatePickerFragment datePickerFragment = (DatePickerFragment) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        String str = (String) objArr[2];
        int i = 2 % 2;
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding = datePickerFragment.IsEnabledMessage;
        Object obj = null;
        if (fragmentInvestmentFlowDatePickerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowDatePickerBinding = null;
        }
        fragmentInvestmentFlowDatePickerBinding.Messages_gKt.setEnabled(true);
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding2 = datePickerFragment.IsEnabledMessage;
        if (fragmentInvestmentFlowDatePickerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ToggleMessageCompanion + 11;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            fragmentInvestmentFlowDatePickerBinding2 = null;
        }
        fragmentInvestmentFlowDatePickerBinding2.Messages_gKt.setLoading(false);
        if (zBooleanValue) {
            FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding3 = datePickerFragment.IsEnabledMessage;
            if (fragmentInvestmentFlowDatePickerBinding3 == null) {
                int i4 = ToggleMessageCompanion + 27;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    obj.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowDatePickerBinding3 = null;
            }
            fragmentInvestmentFlowDatePickerBinding3.WakelockPlusApi.FlutterError();
        } else {
            FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding4 = datePickerFragment.IsEnabledMessage;
            if (fragmentInvestmentFlowDatePickerBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowDatePickerBinding4 = null;
            }
            fragmentInvestmentFlowDatePickerBinding4.WakelockPlusApi.setText("A data de agendamento foi alterada para o próximo dia útil após a data selecionada");
            FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding5 = datePickerFragment.IsEnabledMessage;
            if (fragmentInvestmentFlowDatePickerBinding5 == null) {
                int i5 = FlutterError + 59;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowDatePickerBinding5 = null;
            }
            fragmentInvestmentFlowDatePickerBinding5.WakelockPlusApi.IsEnabledMessageCompanion();
        }
        if (str != null) {
            int i7 = ToggleMessageCompanion + 65;
            int i8 = i7 % 128;
            FlutterError = i8;
            if (i7 % 2 != 0) {
                FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding6 = datePickerFragment.IsEnabledMessage;
                throw null;
            }
            FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding7 = datePickerFragment.IsEnabledMessage;
            if (fragmentInvestmentFlowDatePickerBinding7 == null) {
                int i9 = i8 + 13;
                ToggleMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowDatePickerBinding7 = null;
            }
            fragmentInvestmentFlowDatePickerBinding7.IsEnabledMessageCompanion.setScheduledDate(KotlinExtensionsKt.ColorUtils(str));
        }
        return null;
    }

    @Override // br.com.xp.productoperations.flow.dateSelector.presentation.DateValidatorCallback
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ToggleMessageCompanion = i2 % 128;
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding = null;
        if (i2 % 2 == 0) {
            fragmentInvestmentFlowDatePickerBinding.hashCode();
            throw null;
        }
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding2 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowDatePickerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = FlutterError + 71;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            fragmentInvestmentFlowDatePickerBinding2 = null;
        }
        fragmentInvestmentFlowDatePickerBinding2.Messages_gKt.setEnabled(false);
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding3 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowDatePickerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowDatePickerBinding3 = null;
        }
        fragmentInvestmentFlowDatePickerBinding3.Messages_gKt.setLoading(false);
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding4 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowDatePickerBinding4 == null) {
            int i5 = ToggleMessageCompanion + 125;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentInvestmentFlowDatePickerBinding = fragmentInvestmentFlowDatePickerBinding4;
        }
        Snackbar.make(fragmentInvestmentFlowDatePickerBinding.getRoot(), "Erro ao processar a data selecionada", -1);
    }

    @Override // br.com.xp.productoperations.flow.dateSelector.presentation.DateValidatorCallback
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        FlutterError = i2 % 128;
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding2 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowDatePickerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowDatePickerBinding2 = null;
        }
        fragmentInvestmentFlowDatePickerBinding2.Messages_gKt.setEnabled(false);
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding3 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowDatePickerBinding3 == null) {
            int i3 = FlutterError + 121;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i4 == 0) {
                int i5 = 99 / 0;
            }
            int i6 = ToggleMessageCompanion + 125;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        } else {
            fragmentInvestmentFlowDatePickerBinding = fragmentInvestmentFlowDatePickerBinding3;
        }
        fragmentInvestmentFlowDatePickerBinding.Messages_gKt.setLoading(true);
    }

    private final void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding = this.IsEnabledMessage;
        if (fragmentInvestmentFlowDatePickerBinding == null) {
            int i2 = ToggleMessageCompanion + 57;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowDatePickerBinding = null;
        }
        fragmentInvestmentFlowDatePickerBinding.IsEnabledMessageCompanion.setViewType(p0);
        int i4 = ToggleMessageCompanion + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtils(FooterInfo p0) {
        int i = 2 % 2;
        Iterator<T> it = p0.getItems().iterator();
        int i2 = ToggleMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = FlutterError + 67;
            ToggleMessageCompanion = i4 % 128;
            FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding = null;
            if (i4 % 2 == 0) {
                getActivity();
                fragmentInvestmentFlowDatePickerBinding.hashCode();
                throw null;
            }
            List list = (List) it.next();
            FragmentActivity activity = getActivity();
            Object systemService = activity != null ? activity.getSystemService("layout_inflater") : null;
            Intrinsics.checkNotNull(systemService, "");
            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.ICustomTabsService, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase2);
            if (textView != null) {
                int i5 = ToggleMessageCompanion + 5;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    textView.setText((CharSequence) list.get(1));
                } else {
                    textView.setText((CharSequence) list.get(0));
                }
            }
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase3);
            if (textView2 != null) {
                textView2.setText((CharSequence) list.get(1));
                int i6 = ToggleMessageCompanion + 63;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
            FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding2 = this.IsEnabledMessage;
            if (fragmentInvestmentFlowDatePickerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentInvestmentFlowDatePickerBinding = fragmentInvestmentFlowDatePickerBinding2;
            }
            fragmentInvestmentFlowDatePickerBinding.ColorUtilsCompanion.addView(viewInflate);
        }
    }

    private void ColorUtils(View p0, String p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding = this.IsEnabledMessage;
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding2 = null;
        if (fragmentInvestmentFlowDatePickerBinding == null) {
            int i2 = FlutterError + 97;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowDatePickerBinding = null;
        }
        fragmentInvestmentFlowDatePickerBinding.IsEnabledMessage.setLabelText(p1);
        FragmentInvestmentFlowDatePickerBinding fragmentInvestmentFlowDatePickerBinding3 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowDatePickerBinding3 == null) {
            int i4 = FlutterError + 15;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentInvestmentFlowDatePickerBinding2 = fragmentInvestmentFlowDatePickerBinding3;
        }
        fragmentInvestmentFlowDatePickerBinding2.IsEnabledMessage.setValueText(p2);
        int i6 = FlutterError + 39;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DatePickerFragment datePickerFragment = (DatePickerFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(datePickerFragment);
                Callback.onClick_exit();
                int i4 = 90 / 0;
            } else {
                IsEnabledMessageCompanion(datePickerFragment);
                Callback.onClick_exit();
            }
            int i5 = FlutterError + 79;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return null;
            }
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    @Override // br.com.xp.productoperations.flow.dateSelector.presentation.DateValidatorCallback
    public final void FlutterError(boolean p0, String p1) {
        IsEnabledMessage(PresentationObserver.Companion.IsEnabledMessageCompanion(), 1793652731, new Object[]{this, Boolean.valueOf(p0), p1}, PresentationObserver.Companion.IsEnabledMessageCompanion(), -1793652730, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void $r8$lambda$Ht6_p27BwEglQQFGUv_SnDHVgB8(DatePickerFragment datePickerFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(PresentationObserver.Companion.IsEnabledMessageCompanion(), 558367229, new Object[]{datePickerFragment, view}, PresentationObserver.Companion.IsEnabledMessageCompanion(), -558367229, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion());
        int i4 = ToggleMessageCompanion + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 90 / 0;
        }
    }
}
