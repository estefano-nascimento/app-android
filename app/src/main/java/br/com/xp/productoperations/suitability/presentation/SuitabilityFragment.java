package br.com.xp.productoperations.suitability.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xp.base.BaseFragment;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowSuitabilityBinding;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOption;
import br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0014\u0010\u0018J\u0017\u0010\u0017\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0017\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0004R\"\u0010!\u001a\u00020 8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0017\u001a\u00020\u00138\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010'\u001a\u0004\b\u0014\u0010(\"\u0004\b\u0017\u0010\u0015R\u0016\u0010\u001e\u001a\u00020)8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0014\u0010*R\u0018\u0010\u0014\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u0014\u0010-\u001a\u00020+8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010."}, d2 = {"Lbr/com/xp/productoperations/suitability/presentation/SuitabilityFragment;", "Lbr/com/xp/base/BaseFragment;", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IView;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "onDestroyView", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfo;", "IsEnabledMessageCompanion", "(Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfo;)V", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoOption;", "ColorUtils", "(Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoOption;)V", "", "", "(I)Ljava/lang/String;", "IsEnabledMessage", "(Ljava/lang/String;)V", "FlutterError", "onDestroy", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IPresenter;", "presenter", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IPresenter;", "getPresenter", "()Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IPresenter;", "setPresenter", "(Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IPresenter;)V", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfo;", "()Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfo;", "Lbr/com/xp/productoperations/suitability/presentation/SuitabilityStatusCallback;", "Lbr/com/xp/productoperations/suitability/presentation/SuitabilityStatusCallback;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowSuitabilityBinding;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowSuitabilityBinding;", "ColorUtilsCompanion", "()Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowSuitabilityBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuitabilityFragment extends BaseFragment implements SuitabilityChangeContract.IView {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FragmentInvestmentFlowSuitabilityBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public SuitabilityInfo ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private SuitabilityStatusCallback FlutterError;

    @Inject
    public SuitabilityChangeContract.IPresenter presenter;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i5);
        int i9 = ~(i5 | i3);
        int i10 = i7 | (~i5);
        int i11 = i9 | (~(i10 | i2));
        int i12 = (~i2) | i10;
        int i13 = i5 + i3 + i + (1134938392 * i4) + ((-1730424158) * i6);
        int i14 = i13 * i13;
        int i15 = (1345404558 * i5) + 1061748736 + ((-382549644) * i3) + (1727954202 * i8) + ((-1283506547) * i11) + (1283506547 * i12) + ((-1666056192) * i) + (1924136960 * i4) + (748945408 * i6) + (912850944 * i14);
        int i16 = (i5 * 1914917686) + 639827133 + (i3 * 1914918628) + (i8 * (-942)) + (i11 * (-471)) + (i12 * 471) + (i * 1914918157) + (i4 * (-1451741640)) + (i6 * (-1338016710)) + (i14 * (-1605042176));
        int i17 = i15 + (i16 * i16 * (-230752256));
        return i17 != 1 ? i17 != 2 ? IsEnabledMessage(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public final SuitabilityChangeContract.IPresenter getPresenter() {
        int i = 2 % 2;
        SuitabilityChangeContract.IPresenter iPresenter = this.presenter;
        Object obj = null;
        if (iPresenter != null) {
            int i2 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return iPresenter;
            }
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private SuitabilityInfo IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        SuitabilityInfo suitabilityInfo = this.ColorUtils;
        if (suitabilityInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 19 / 0;
        }
        return suitabilityInfo;
    }

    private final FragmentInvestmentFlowSuitabilityBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FragmentInvestmentFlowSuitabilityBinding fragmentInvestmentFlowSuitabilityBinding = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(fragmentInvestmentFlowSuitabilityBinding);
            return fragmentInvestmentFlowSuitabilityBinding;
        }
        FragmentInvestmentFlowSuitabilityBinding fragmentInvestmentFlowSuitabilityBinding2 = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(fragmentInvestmentFlowSuitabilityBinding2);
        int i3 = 59 / 0;
        return fragmentInvestmentFlowSuitabilityBinding2;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/productoperations/suitability/presentation/SuitabilityFragment$Companion;", "", "<init>", "()V", "", "p0", "p1", "", "p2", "p3", "p4", "Lbr/com/xp/productoperations/suitability/presentation/SuitabilityFragment;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)Lbr/com/xp/productoperations/suitability/presentation/SuitabilityFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static SuitabilityFragment IsEnabledMessageCompanion(String p0, String p1, double p2, String p3, String p4) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p3, "");
            SuitabilityFragment suitabilityFragment = new SuitabilityFragment();
            Bundle bundle = new Bundle();
            bundle.putString("bundle_product_type", p0);
            bundle.putString("bundle_product", p1);
            bundle.putDouble("bundle_selected_value", p2);
            bundle.putString("bundle_product_id", p3);
            bundle.putString("bundle_validation_duration", p4);
            suitabilityFragment.setArguments(bundle);
            int i2 = ColorUtils + 51;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return suitabilityFragment;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // br.com.xp.base.BaseFragment, dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        try {
            this.FlutterError = (SuitabilityStatusCallback) p0;
            int i4 = ColorUtilsCompanion + 111;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" must implement SuitabilityStatusCallback");
            throw new ClassCastException(sb.toString());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessageCompanion = null;
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SuitabilityFragment suitabilityFragment = (SuitabilityFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(suitabilityFragment, "");
        suitabilityFragment.getPresenter().ColorUtilsCompanion(suitabilityFragment.ColorUtilsCompanion().ColorUtilsCompanion.isChecked(), suitabilityFragment.ColorUtilsCompanion().ColorUtils.isChecked());
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        String string;
        String string2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = FragmentInvestmentFlowSuitabilityBinding.IsEnabledMessage(p0, p1);
        Bundle arguments = getArguments();
        Object obj = null;
        if (arguments != null) {
            string = arguments.getString("bundle_product_type");
        } else {
            int i2 = ColorUtilsCompanion + 71;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 / 3;
            }
            string = null;
        }
        String string3 = arguments != null ? arguments.getString("bundle_product") : null;
        Double dValueOf = arguments != null ? Double.valueOf(arguments.getDouble("bundle_selected_value")) : null;
        if (arguments != null) {
            string2 = arguments.getString("bundle_product_id");
        } else {
            int i4 = ColorUtilsCompanion + 117;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            string2 = null;
        }
        String string4 = arguments != null ? arguments.getString("bundle_validation_duration") : null;
        if (string != null && string3 != null) {
            int i6 = IsEnabledMessage + 57;
            int i7 = i6 % 128;
            ColorUtilsCompanion = i7;
            if (i6 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            if (dValueOf != null) {
                int i8 = i7 + 27;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 == 0) {
                    throw null;
                }
                if (string2 != null) {
                    getPresenter().ColorUtilsCompanion(string, string3, dValueOf.doubleValue(), string2, string4);
                }
            }
        }
        ColorUtilsCompanion().FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.suitability.presentation.SuitabilityFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = 2 % 2;
                int i10 = ColorUtilsCompanion + 17;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                SuitabilityFragment.$r8$lambda$dy1fr0RVnA3QPJNkyc2vDwbpXAk(this.IsEnabledMessage, view);
                int i12 = ColorUtils + 93;
                ColorUtilsCompanion = i12 % 128;
                int i13 = i12 % 2;
            }
        });
        RelativeLayout relativeLayoutIsEnabledMessage = ColorUtilsCompanion().IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(relativeLayoutIsEnabledMessage, "");
        return relativeLayoutIsEnabledMessage;
    }

    @Override // br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract.IView
    public final void IsEnabledMessageCompanion(SuitabilityInfo p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 762594172, a.IsEnabledMessageCompanion(), new Object[]{this, p0}, -762594171, a.IsEnabledMessageCompanion());
        ColorUtilsCompanion().Messages_gKt.setText(p0.getTitle());
        ColorUtilsCompanion().ToggleMessageCompanion.setText(p0.getSubtitle());
        getPresenter().ColorUtilsCompanion(p0.getOptions());
        int i4 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract.IView
    public final void ColorUtils(SuitabilityInfoOption p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtilsCompanion().IsEnabledMessageCompanion.setVisibility(0);
        ColorUtilsCompanion().WakelockPlusApiCompanion.setText(p0.getTitle());
        ColorUtilsCompanion().ColorUtilsCompanion.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xp.productoperations.suitability.presentation.SuitabilityFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 115;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SuitabilityFragment.$r8$lambda$A9LrFrcsFIlFDxEGaaAKSnLYt7k(this.FlutterError, compoundButton, z);
                int i5 = ColorUtils + 71;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessageCompanion(br.com.xp.productoperations.suitability.presentation.SuitabilityFragment r5, android.widget.CompoundButton r6, boolean r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.suitability.presentation.SuitabilityFragment.IsEnabledMessage
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xp.productoperations.suitability.presentation.SuitabilityFragment.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            java.lang.String r4 = ""
            if (r1 == 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            r6 = 9
            int r6 = r6 / r2
            if (r7 == 0) goto L31
            goto L28
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            r6 = r7 ^ 1
            if (r6 == r3) goto L31
        L28:
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowSuitabilityBinding r6 = r5.ColorUtilsCompanion()
            android.widget.CheckBox r6 = r6.ColorUtils
            r6.setChecked(r2)
        L31:
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowSuitabilityBinding r6 = r5.ColorUtilsCompanion()
            com.xpinc.soma.buttons.SomaButton r6 = r6.FlutterError
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowSuitabilityBinding r7 = r5.ColorUtilsCompanion()
            android.widget.CheckBox r7 = r7.ColorUtilsCompanion
            boolean r7 = r7.isChecked()
            if (r7 != 0) goto L65
            int r7 = br.com.xp.productoperations.suitability.presentation.SuitabilityFragment.IsEnabledMessage
            int r7 = r7 + 17
            int r1 = r7 % 128
            br.com.xp.productoperations.suitability.presentation.SuitabilityFragment.ColorUtilsCompanion = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L59
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowSuitabilityBinding r5 = r5.ColorUtilsCompanion()
            android.widget.CheckBox r5 = r5.ColorUtils
            boolean r5 = r5.isChecked()
            goto L65
        L59:
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowSuitabilityBinding r5 = r5.ColorUtilsCompanion()
            android.widget.CheckBox r5 = r5.ColorUtils
            boolean r5 = r5.isChecked()
            if (r5 == 0) goto L66
        L65:
            r2 = r3
        L66:
            r6.setEnabled(r2)
            int r5 = br.com.xp.productoperations.suitability.presentation.SuitabilityFragment.ColorUtilsCompanion
            int r5 = r5 + 57
            int r6 = r5 % 128
            br.com.xp.productoperations.suitability.presentation.SuitabilityFragment.IsEnabledMessage = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L75
            return
        L75:
            r5 = 0
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.suitability.presentation.SuitabilityFragment.IsEnabledMessageCompanion(br.com.xp.productoperations.suitability.presentation.SuitabilityFragment, android.widget.CompoundButton, boolean):void");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final SuitabilityFragment suitabilityFragment = (SuitabilityFragment) objArr[0];
        SuitabilityInfoOption suitabilityInfoOption = (SuitabilityInfoOption) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(suitabilityInfoOption, "");
        suitabilityFragment.ColorUtilsCompanion().IsEnabledMessage.setVisibility(0);
        suitabilityFragment.ColorUtilsCompanion().WakelockPlusApi.setText(suitabilityInfoOption.getTitle());
        suitabilityFragment.ColorUtilsCompanion().ColorUtils.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xp.productoperations.suitability.presentation.SuitabilityFragment$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    SuitabilityFragment.$r8$lambda$JOgXSrS2oLZDDlUy9WXsJZWls_c(this.IsEnabledMessageCompanion, compoundButton, z);
                    int i4 = 43 / 0;
                } else {
                    SuitabilityFragment.$r8$lambda$JOgXSrS2oLZDDlUy9WXsJZWls_c(this.IsEnabledMessageCompanion, compoundButton, z);
                }
                int i5 = IsEnabledMessage + 65;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static final void FlutterError(SuitabilityFragment suitabilityFragment, CompoundButton compoundButton, boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(suitabilityFragment, "");
        Intrinsics.checkNotNullParameter(compoundButton, "");
        boolean z2 = false;
        if (z) {
            int i2 = ColorUtilsCompanion + 37;
            IsEnabledMessage = i2 % 128;
            (i2 % 2 == 0 ? suitabilityFragment.ColorUtilsCompanion() : suitabilityFragment.ColorUtilsCompanion()).ColorUtilsCompanion.setChecked(false);
        }
        SomaButton somaButton = suitabilityFragment.ColorUtilsCompanion().FlutterError;
        if (suitabilityFragment.ColorUtilsCompanion().ColorUtilsCompanion.isChecked() || suitabilityFragment.ColorUtilsCompanion().ColorUtils.isChecked()) {
            int i3 = IsEnabledMessage + 7;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 5 / 4;
            }
            z2 = true;
        }
        somaButton.setEnabled(z2);
        int i5 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract.IView
    public final String ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String key = IsEnabledMessageCompanion().getOptions().get(p0).getKey();
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return key;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract.IView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.suitability.presentation.SuitabilityFragment.ColorUtilsCompanion
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xp.productoperations.suitability.presentation.SuitabilityFragment.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            br.com.xp.productoperations.suitability.presentation.SuitabilityStatusCallback r1 = r5.FlutterError
            r4 = 53
            int r4 = r4 / 0
            if (r1 != 0) goto L28
            goto L24
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            br.com.xp.productoperations.suitability.presentation.SuitabilityStatusCallback r1 = r5.FlutterError
            if (r1 != 0) goto L28
        L24:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L28:
            r1.WakelockPlusApi(r6)
            int r6 = br.com.xp.productoperations.suitability.presentation.SuitabilityFragment.ColorUtilsCompanion
            int r6 = r6 + 23
            int r1 = r6 % 128
            br.com.xp.productoperations.suitability.presentation.SuitabilityFragment.IsEnabledMessage = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L37
            return
        L37:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.suitability.presentation.SuitabilityFragment.IsEnabledMessage(java.lang.String):void");
    }

    @Override // br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract.IView
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i2 % 128;
        SuitabilityStatusCallback suitabilityStatusCallback = null;
        if (i2 % 2 == 0) {
            suitabilityStatusCallback.hashCode();
            throw null;
        }
        SuitabilityStatusCallback suitabilityStatusCallback2 = this.FlutterError;
        if (suitabilityStatusCallback2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            suitabilityStatusCallback = suitabilityStatusCallback2;
        }
        suitabilityStatusCallback._CREATION();
        int i3 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract.IView
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SuitabilityStatusCallback suitabilityStatusCallback = this.FlutterError;
        if (suitabilityStatusCallback == null) {
            int i5 = i2 + 75;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            suitabilityStatusCallback = null;
        }
        suitabilityStatusCallback.ICustomTabsCallbackDefault();
        int i9 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        getPresenter().detachView();
        hideLoadingNow();
        super.onDestroy();
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SuitabilityFragment suitabilityFragment = (SuitabilityFragment) objArr[0];
        SuitabilityInfo suitabilityInfo = (SuitabilityInfo) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(suitabilityInfo, "");
        suitabilityFragment.ColorUtils = suitabilityInfo;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract.IView
    public final void IsEnabledMessageCompanion(SuitabilityInfoOption p0) {
        ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -724335169, a.IsEnabledMessageCompanion(), new Object[]{this, p0}, 724335171, a.IsEnabledMessageCompanion());
    }

    private void ColorUtils(SuitabilityInfo suitabilityInfo) {
        ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 762594172, a.IsEnabledMessageCompanion(), new Object[]{this, suitabilityInfo}, -762594171, a.IsEnabledMessageCompanion());
    }

    public final void setPresenter(SuitabilityChangeContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPresenter, "");
        this.presenter = iPresenter;
        if (i3 != 0) {
            throw null;
        }
    }

    private static final void FlutterError(SuitabilityFragment suitabilityFragment) {
        ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -113726646, a.IsEnabledMessageCompanion(), new Object[]{suitabilityFragment}, 113726646, a.IsEnabledMessageCompanion());
    }

    private static /* synthetic */ void ColorUtilsCompanion(SuitabilityFragment suitabilityFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -113726646, a.IsEnabledMessageCompanion(), new Object[]{suitabilityFragment}, 113726646, a.IsEnabledMessageCompanion());
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 94 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = Messages_gKt + 51;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$dy1fr0RVnA3QPJNkyc2vDwbpXAk(SuitabilityFragment suitabilityFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(suitabilityFragment, view);
        if (i3 != 0) {
            int i4 = 67 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$JOgXSrS2oLZDDlUy9WXsJZWls_c(SuitabilityFragment suitabilityFragment, CompoundButton compoundButton, boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(suitabilityFragment, compoundButton, z);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$A9LrFrcsFIlFDxEGaaAKSnLYt7k(SuitabilityFragment suitabilityFragment, CompoundButton compoundButton, boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(suitabilityFragment, compoundButton, z);
        int i4 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
