package br.com.xpinc.credit.rotativeloan.presentation.contracts.details;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xp.components.XPValueSelectorView;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.network.ext.ErrorViewExtKt;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.R;
import br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanContractsDetailsBinding;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsDetailsItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsDetailsModel;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.details.adapter.RotativeLoanContractsDetailsSectionAdapter;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.ToggleMessage;
import okhttp3.internal.tls.BasicTrustRootIndex;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\fH\u0002¢\u0006\u0004\b\n\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\n\u0010\u0010R\u001b\u0010\u000b\u001a\u00020\u00118CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0012\u001a\u00020\u00168\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\n\u0010\u0017"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "", "onResume", "Landroid/os/Bundle;", "p0", "onCreate", "(Landroid/os/Bundle;)V", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsViewState;", "(Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsViewState;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsViewModel;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ColorUtilsCompanion", "()Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsViewModel;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanContractsDetailsBinding;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanContractsDetailsBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanContractsDetailsActivity extends BaseMvvmActivity {
    private static long ColorUtilsCompanion;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage;
    private static int Messages_gKt;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ViewModelDelegate IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityRotativeLoanContractsDetailsBinding ColorUtils;
    private static final byte[] $$c = {63, 82, Ascii.DC2, 66};
    private static final int $$d = 84;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {124, 80, -92, 124, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 122;
    private static int WakelockPlusApiCompanion = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, int r7, int r8) {
        /*
            int r6 = r6 * 4
            int r6 = r6 + 109
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity.$$c
            int r8 = r8 * 4
            int r8 = 1 - r8
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r7
            r6 = r8
            r4 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r7]
        L27:
            int r7 = r7 + 1
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity.$$e(int, int, int):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i3) | i6);
        int i8 = (~((~i6) | (~i5))) | i7;
        int i9 = i6 | i5;
        int i10 = i6 + i5 + i2 + ((-39394691) * i4) + ((-2104995841) * i);
        int i11 = i10 * i10;
        int i12 = (i6 * (-1880913482)) + 198443008 + ((-1880913482) * i5) + ((-1126725195) * i7) + (i8 * 1126725195) + (1126725195 * i9) + ((-754188288) * i2) + ((-1529085952) * i4) + ((-319553536) * i) + ((-289079296) * i11);
        int i13 = ((i6 * 1773844906) - 1404835566) + (i5 * 1773844906) + (i7 * (-613)) + (i8 * 613) + (i9 * 613) + (i2 * 1773845519) + (i4 * 1055723859) + (i * 1996616689) + (i11 * (-1450508288));
        int i14 = i12 + (i13 * i13 * (-778371072));
        return i14 != 1 ? i14 != 2 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r5, int r6, int r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = 37 - r7
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity.$$a
            int r5 = r5 * 3
            int r5 = 73 - r5
            int r1 = 25 - r6
            byte[] r1 = new byte[r1]
            int r6 = 24 - r6
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L24:
            r4 = r0[r7]
            int r3 = r3 + 1
        L28:
            int r5 = r5 + r4
            int r7 = r7 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity.a(byte, int, int, java.lang.Object[]):void");
    }

    public RotativeLoanContractsDetailsActivity() {
        final RotativeLoanContractsDetailsActivity rotativeLoanContractsDetailsActivity = this;
        this.IsEnabledMessage = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(RotativeLoanContractsDetailsViewModel.class), rotativeLoanContractsDetailsActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 123;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = rotativeLoanContractsDetailsActivity.getVmFactory();
                int i4 = IsEnabledMessageCompanion + 9;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 79;
                ColorUtils = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    ColorUtilsCompanion();
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i3 = IsEnabledMessageCompanion + 1;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
    }

    static {
        Messages_gKt = 0;
        ColorUtils();
        IsEnabledMessage = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotativeLoanContractsDetailsActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsViewModel;", 0))};
        int i = WakelockPlusApiCompanion + 89;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final RotativeLoanContractsDetailsViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsDetailsViewModel rotativeLoanContractsDetailsViewModel = (RotativeLoanContractsDetailsViewModel) this.IsEnabledMessage.FlutterError(this, IsEnabledMessage[0]);
        int i4 = ToggleMessageCompanion + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanContractsDetailsViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            super.onResume();
            RotativeLoanContractsDetailsViewModel rotativeLoanContractsDetailsViewModelColorUtilsCompanion = ColorUtilsCompanion();
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "");
            RotativeLoanContractsDetailsViewModel.IsEnabledMessage(-227270431, new Object[]{rotativeLoanContractsDetailsViewModelColorUtilsCompanion, simpleName}, FinanceStringExtKt.IsEnabledMessage(), 227270432, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage());
            int i3 = IsEnabledMessageCompanion + 89;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 4 / 0;
                return;
            }
            return;
        }
        super.onResume();
        RotativeLoanContractsDetailsViewModel rotativeLoanContractsDetailsViewModelColorUtilsCompanion2 = ColorUtilsCompanion();
        String simpleName2 = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "");
        RotativeLoanContractsDetailsViewModel.IsEnabledMessage(-227270431, new Object[]{rotativeLoanContractsDetailsViewModelColorUtilsCompanion2, simpleName2}, FinanceStringExtKt.IsEnabledMessage(), 227270432, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage());
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBindingIsEnabledMessage = ActivityRotativeLoanContractsDetailsBinding.IsEnabledMessage(getLayoutInflater());
        this.ColorUtils = activityRotativeLoanContractsDetailsBindingIsEnabledMessage;
        if (activityRotativeLoanContractsDetailsBindingIsEnabledMessage == null) {
            int i4 = ToggleMessageCompanion + 113;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanContractsDetailsBindingIsEnabledMessage = null;
        }
        setContentView(activityRotativeLoanContractsDetailsBindingIsEnabledMessage.IsEnabledMessage());
        FlutterError();
        IsEnabledMessage();
        int i6 = ToggleMessageCompanion + 19;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        ToggleMessageCompanion = i3 % 128;
        ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBinding = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBinding2 = this.ColorUtils;
        if (activityRotativeLoanContractsDetailsBinding2 == null) {
            int i4 = i2 + 57;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityRotativeLoanContractsDetailsBinding.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanContractsDetailsBinding = activityRotativeLoanContractsDetailsBinding2;
        }
        SomaToolbar somaToolbar = activityRotativeLoanContractsDetailsBinding.WakelockPlusApiCompanion;
        somaToolbar.setTitle("");
        setSupportActionBar(somaToolbar);
        somaToolbar.setBackEnabled(this, true, ContextCompat.getDrawable(this, R.drawable.IsEnabledMessage));
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 55;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                RotativeLoanContractsDetailsActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, view);
                int i8 = ColorUtils + 93;
                FlutterError = i8 % 128;
                if (i8 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final void FlutterError(RotativeLoanContractsDetailsActivity rotativeLoanContractsDetailsActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanContractsDetailsActivity, "");
        rotativeLoanContractsDetailsActivity.onBackPressed();
        int i4 = ToggleMessageCompanion + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        ColorUtilsCompanion().FlutterError().observe(this, new RotativeLoanContractsDetailsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanContractsDetailsActivity.IsEnabledMessage(this.ColorUtils, (RotativeLoanContractsDetailsViewState) obj);
                    throw null;
                }
                Unit unitIsEnabledMessage = RotativeLoanContractsDetailsActivity.IsEnabledMessage(this.ColorUtils, (RotativeLoanContractsDetailsViewState) obj);
                int i4 = IsEnabledMessage + 63;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 83;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanContractsDetailsActivity rotativeLoanContractsDetailsActivity, RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanContractsDetailsActivity, "");
            Intrinsics.checkNotNull(rotativeLoanContractsDetailsViewState);
            rotativeLoanContractsDetailsActivity.FlutterError(rotativeLoanContractsDetailsViewState);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanContractsDetailsActivity, "");
        Intrinsics.checkNotNull(rotativeLoanContractsDetailsViewState);
        rotativeLoanContractsDetailsActivity.FlutterError(rotativeLoanContractsDetailsViewState);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ToggleMessage toggleMessage = new ToggleMessage();
        toggleMessage.IsEnabledMessage = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i3 = toggleMessage.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                Object objColorUtils = ICustomTabsService.ColorUtils(1141310207);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (56294 - Process.getGidForName("")), (-16775736) - Color.rgb(0, 0, 0), 36 - View.MeasureSpec.getMode(0), -1078681797, false, $$e(b, b2, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i3] = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue() ^ (ColorUtilsCompanion ^ (-6171705376137800136L));
                Object[] objArr3 = {toggleMessage, toggleMessage};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 1;
                    byte b4 = (byte) (b3 - 1);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.myPid() >> 22), 704 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 15601263, false, $$e(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils2).invoke(null, objArr3);
                int i4 = $10 + 31;
                $11 = i4 % 128;
                int i5 = i4 % 2;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr2 = new char[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        int i6 = $11 + 95;
        $10 = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 5 / 3;
        }
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
            Object[] objArr4 = {toggleMessage, toggleMessage};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-77753429);
            if (objColorUtils3 == null) {
                byte b5 = (byte) 1;
                byte b6 = (byte) (b5 - 1);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.normalizeMetaState(0), TextUtils.getTrimmedLength("") + 703, 35 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 15601263, false, $$e(b5, b6, b6), new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
        }
        objArr[0] = new String(cArr2);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i;
        RotativeLoanContractsDetailsActivity rotativeLoanContractsDetailsActivity = (RotativeLoanContractsDetailsActivity) objArr[0];
        RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewState = (RotativeLoanContractsDetailsViewState) objArr[1];
        int i2 = 2 % 2;
        ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBinding = rotativeLoanContractsDetailsActivity.ColorUtils;
        Object obj = null;
        if (activityRotativeLoanContractsDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanContractsDetailsBinding = null;
        }
        activityRotativeLoanContractsDetailsBinding.WakelockPlusApi.setText(StyleTextExtensionKt.IsEnabledMessage(rotativeLoanContractsDetailsViewState.FlutterError(), new Style[0]));
        ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBinding2 = rotativeLoanContractsDetailsActivity.ColorUtils;
        if (activityRotativeLoanContractsDetailsBinding2 == null) {
            int i3 = IsEnabledMessageCompanion + 31;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanContractsDetailsBinding2 = null;
        }
        SomaTextView somaTextView = activityRotativeLoanContractsDetailsBinding2.IsEnabledMessageCompanion;
        somaTextView.setText(StyleTextExtensionKt.IsEnabledMessage(rotativeLoanContractsDetailsViewState.IsEnabledMessageCompanion(), new Style[0]));
        Intrinsics.checkNotNull(somaTextView);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, true, false, null, 6);
        int i4 = 0;
        for (Object obj2 : rotativeLoanContractsDetailsViewState.ColorUtilsCompanion()) {
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RotativeLoanContractsDetailsModel.SectionModel sectionModel = (RotativeLoanContractsDetailsModel.SectionModel) obj2;
            ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBinding3 = rotativeLoanContractsDetailsActivity.ColorUtils;
            if (activityRotativeLoanContractsDetailsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityRotativeLoanContractsDetailsBinding3 = null;
            }
            RotativeLoanContractsDetailsItemBinding rotativeLoanContractsDetailsItemBindingColorUtilsCompanion = RotativeLoanContractsDetailsItemBinding.ColorUtilsCompanion(LayoutInflater.from(activityRotativeLoanContractsDetailsBinding3.IsEnabledMessage().getContext()));
            Intrinsics.checkNotNullExpressionValue(rotativeLoanContractsDetailsItemBindingColorUtilsCompanion, "");
            RotativeLoanContractsDetailsSectionAdapter rotativeLoanContractsDetailsSectionAdapter = new RotativeLoanContractsDetailsSectionAdapter();
            SomaTextView somaTextView2 = rotativeLoanContractsDetailsItemBindingColorUtilsCompanion.ColorUtilsCompanion;
            somaTextView2.setText(StyleTextExtensionKt.IsEnabledMessage(sectionModel.getTitle(), new Style[0]));
            Intrinsics.checkNotNull(somaTextView2);
            AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView2, true, false, null, 6);
            rotativeLoanContractsDetailsItemBindingColorUtilsCompanion.IsEnabledMessageCompanion.setAdapter(rotativeLoanContractsDetailsSectionAdapter);
            View view = rotativeLoanContractsDetailsItemBindingColorUtilsCompanion.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(view, "");
            if (i4 != CollectionsKt.getLastIndex(rotativeLoanContractsDetailsViewState.ColorUtilsCompanion())) {
                int i5 = IsEnabledMessageCompanion + 65;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
            rotativeLoanContractsDetailsSectionAdapter.ColorUtils.IsEnabledMessage((List<T>) sectionModel.getItems());
            ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBinding4 = rotativeLoanContractsDetailsActivity.ColorUtils;
            if (activityRotativeLoanContractsDetailsBinding4 == null) {
                int i7 = ToggleMessageCompanion + 75;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityRotativeLoanContractsDetailsBinding4 = null;
            }
            activityRotativeLoanContractsDetailsBinding4.FlutterError.addView(rotativeLoanContractsDetailsItemBindingColorUtilsCompanion.FlutterError());
            i4++;
        }
        return null;
    }

    private final void FlutterError(NetworkErrorType p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ToggleMessageCompanion = i2 % 128;
        ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBinding = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBinding2 = this.ColorUtils;
        if (activityRotativeLoanContractsDetailsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = IsEnabledMessageCompanion + 23;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 3 % 2;
            }
        } else {
            activityRotativeLoanContractsDetailsBinding = activityRotativeLoanContractsDetailsBinding2;
        }
        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = activityRotativeLoanContractsDetailsBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(creditNetworkCommonErrorViewBinding, "");
        ErrorViewExtKt.ColorUtilsCompanion(creditNetworkCommonErrorViewBinding, p0, new RotativeLoanContractsDetailsActivity$handleError$1(ColorUtilsCompanion()));
    }

    private final void FlutterError(RotativeLoanContractsDetailsViewState p0) {
        int i;
        int i2;
        int i3 = 2 % 2;
        int i4 = 0;
        if (p0.Messages_gKt()) {
            FlutterError(BasicTrustRootIndex.IsEnabledMessageCompanion(), new Object[]{this, p0}, BasicTrustRootIndex.IsEnabledMessageCompanion(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -2141883821, 2141883823);
        } else {
            if (((Boolean) RotativeLoanContractsDetailsViewState.IsEnabledMessageCompanion(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{p0}, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 767465965, -767465964, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils())).booleanValue()) {
                FlutterError((NetworkErrorType) RotativeLoanContractsDetailsViewState.IsEnabledMessageCompanion(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{p0}, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 495455731, -495455729, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils()));
            }
        }
        ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBinding = this.ColorUtils;
        ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBinding2 = null;
        if (activityRotativeLoanContractsDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanContractsDetailsBinding = null;
        }
        NestedScrollView nestedScrollView = activityRotativeLoanContractsDetailsBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "");
        NestedScrollView nestedScrollView2 = nestedScrollView;
        if (!p0.Messages_gKt()) {
            i = 8;
        } else {
            int i5 = IsEnabledMessageCompanion + 101;
            ToggleMessageCompanion = i5 % 128;
            i = i5 % 2 == 0 ? 1 : 0;
        }
        nestedScrollView2.setVisibility(i);
        ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBinding3 = this.ColorUtils;
        if (activityRotativeLoanContractsDetailsBinding3 == null) {
            int i6 = IsEnabledMessageCompanion + 17;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanContractsDetailsBinding3 = null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanContractsDetailsBinding3.ColorUtils.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        ConstraintLayout constraintLayout = constraintLayoutColorUtilsCompanion;
        if (((Boolean) RotativeLoanContractsDetailsViewState.IsEnabledMessageCompanion(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{p0}, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 767465965, -767465964, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils())).booleanValue()) {
            int i8 = IsEnabledMessageCompanion;
            int i9 = i8 + 101;
            ToggleMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            int i11 = i8 + 63;
            ToggleMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            i2 = 0;
        } else {
            i2 = 8;
        }
        constraintLayout.setVisibility(i2);
        ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBinding4 = this.ColorUtils;
        if (activityRotativeLoanContractsDetailsBinding4 == null) {
            int i13 = ToggleMessageCompanion + 55;
            IsEnabledMessageCompanion = i13 % 128;
            if (i13 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanContractsDetailsBinding2 = activityRotativeLoanContractsDetailsBinding4;
        }
        SomaProgressView somaProgressView = activityRotativeLoanContractsDetailsBinding2.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        SomaProgressView somaProgressView2 = somaProgressView;
        if (p0.WakelockPlusApiCompanion()) {
            int i14 = IsEnabledMessageCompanion + 11;
            ToggleMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
        } else {
            i4 = 8;
        }
        somaProgressView2.setVisibility(i4);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        int i;
        Object[] objArr;
        int i2;
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
            int i6 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 871;
            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 35;
            byte[] bArr = $$a;
            byte b = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b, (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, i6, longPressTimeout, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_quiz_with_title).substring(2, 3).codePointAt(0) + 37012, new char[]{18964, 56038, 27627, 63728, 2542, 40685, 12287, 48304, 52722, 21219, 58297, 28921, 33232, 5855, 42967, 13507, 17864, 60155, 31699, 35037, 6610, 44767}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(ExpandableListView.getPackedPositionChild(0L) + 1164, new char[]{18960, 20114, 17154, 18340, 22570, 23719, 20819, 21994, 28232, 25335, 26487, 31736, 31896, 28951, 30090}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
            int packedPositionGroup2 = 872 - ExpandableListView.getPackedPositionGroup(0L);
            int fadingEdgeLength = 35 - (ViewConfiguration.getFadingEdgeLength() >> 16);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr2[18]), (byte) (-bArr2[23]), bArr2[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, packedPositionGroup2, fadingEdgeLength, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'));
                int fadingEdgeLength2 = 872 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                int mirror = 'S' - AndroidCharacter.getMirror('0');
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[8], bArr3[24], bArr3[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, fadingEdgeLength2, mirror, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i9 = ((((-2108679328) + (((~(iIdentityHashCode | 366679755)) | (-788910778)) * (-668))) + ((366679755 | (~((-788910778) | iIdentityHashCode))) * 1336)) + ((iIdentityHashCode | (-704954417)) * 668)) - 1701281376;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            i2 = 3;
            i = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(42209 - (ViewConfiguration.getFadingEdgeLength() >> 16), new char[]{18975, 61173, 961, 42167, 55775, 29308, 38738, 51260, 27930, 33202, 15084, 24487, 61578, 5484, 20062, 58167}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 4826, new char[]{18972, 22764, 28650, 29420, 501, 5357, 15343, 52967, 56789, 57585, 63460, 39618, 43498, 48323, 17351, 22211}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1887963061};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1189, 33 - Color.alpha(0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1701281376, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char gidForName = (char) (Process.getGidForName("") + 1);
                    int iAlpha = Color.alpha(0) + 872;
                    int gidForName2 = 34 - Process.getGidForName("");
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[8], bArr4[24], bArr4[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(gidForName, iAlpha, gidForName2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.MeasureSpec.getSize(0), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1089, 52 - (ViewConfiguration.getTapTimeout() >> 16)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    int i12 = 873 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                    int iGreen = 35 - Color.green(0);
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[8], bArr5[24], bArr5[15], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, i12, iGreen, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_image_quiz_alt_text).substring(0, 10).length() + 37107, new char[]{18964, 56038, 27627, 63728, 2542, 40685, 12287, 48304, 52722, 21219, 58297, 28921, 33232, 5855, 42967, 13507, 17864, 60155, 31699, 35037, 6610, 44767}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour_text_field).substring(1, 6).length() + 1158, new char[]{18960, 20114, 17154, 18340, 22570, 23719, 20819, 21994, 28232, 25335, 26487, 31736, 31896, 28951, 30090}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                        int maxKeyCode = 872 - (KeyEvent.getMaxKeyCode() >> 16);
                        int packedPositionType2 = 35 - ExpandableListView.getPackedPositionType(0L);
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr6[18]), (byte) (-bArr6[23]), bArr6[22], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, maxKeyCode, packedPositionType2, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char defaultSize = (char) View.getDefaultSize(0, 0);
                        int i13 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 871;
                        int i14 = 34 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                        byte[] bArr7 = $$a;
                        byte b2 = bArr7[15];
                        Object[] objArr18 = new Object[1];
                        a(b2, b2, (byte) (-bArr7[34]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, i13, i14, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i15 = ToggleMessageCompanion + 69;
                    IsEnabledMessageCompanion = i15 % 128;
                    i = 2;
                    if (i15 % 2 != 0) {
                        int i16 = 2 % 4;
                    }
                    objArr = objArr13;
                    i2 = 3;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i17 = ((int[]) objArr[i2])[0];
        int i18 = ((int[]) objArr[i])[0];
        if (i18 == i17) {
            int i19 = IsEnabledMessageCompanion + i2;
            ToggleMessageCompanion = i19 % 128;
            int i20 = i19 % i;
            Object[] objArr19 = new Object[4];
            objArr19[0] = new int[1];
            objArr19[i] = new int[]{i};
            objArr19[3] = new int[]{i};
            int i21 = ((int[]) objArr[0])[0];
            int i22 = ((int[]) objArr[i])[0];
            int i23 = ((int[]) objArr[3])[0];
            objArr19[1] = (String[]) objArr[1];
            int i24 = (int) Runtime.getRuntime().totalMemory();
            int i25 = ~i24;
            int i26 = i21 + (((~((-107845668) | i25)) | (~((-1047744866) | i24)) | (~(i25 | 1047744865))) * 959) + 1598390692 + (((~(i24 | 1047744865)) | (~(i25 | (-1047744866))) | (~((-107845668) | i24))) * 959);
            int i27 = (i26 << 13) ^ i26;
            int i28 = i27 ^ (i27 >>> 17);
            ((int[]) objArr19[0])[0] = i28 ^ (i28 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr[1];
        if (strArr2 != null) {
            int i29 = IsEnabledMessageCompanion + 15;
            ToggleMessageCompanion = i29 % 128;
            int i30 = 2;
            int i31 = i29 % 2;
            int i32 = 0;
            while (i32 < strArr2.length) {
                int i33 = ToggleMessageCompanion + 23;
                IsEnabledMessageCompanion = i33 % 128;
                int i34 = i33 % i30;
                arrayList.add(strArr2[i32]);
                i32++;
                i30 = 2;
            }
        }
        Toast.makeText((Context) null, i18 / (((i18 - 1) * i18) % 2), 0).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i35 = ((int[]) objArr[0])[0];
        int i36 = ((int[]) objArr[2])[0];
        int i37 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i38 = i35 + (-138618928) + (((-142630923) | iIdentityHashCode2) * (-627)) + (((~((-912295158) | iIdentityHashCode2)) | 243295375) * (-627)) + (((~(iIdentityHashCode2 | 243295375)) | (~((~iIdentityHashCode2) | 912295157))) * 627);
        int i39 = (i38 << 13) ^ i38;
        int i40 = i39 ^ (i39 >>> 17);
        ((int[]) objArr20[0])[0] = i40 ^ (i40 << 5);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanContractsDetailsActivity rotativeLoanContractsDetailsActivity = (RotativeLoanContractsDetailsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            int i4 = 81 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 5;
        ToggleMessageCompanion = i5 % 128;
        Object obj = null;
        if (i5 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanContractsDetailsActivity rotativeLoanContractsDetailsActivity = (RotativeLoanContractsDetailsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        int i5 = ToggleMessageCompanion + 49;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    static void ColorUtils() {
        ColorUtilsCompanion = -5846058757341225907L;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        FlutterError(BasicTrustRootIndex.IsEnabledMessageCompanion(), new Object[]{this}, XPValueSelectorView.FlutterError(), BasicTrustRootIndex.IsEnabledMessageCompanion(), XPValueSelectorView.FlutterError(), 750556960, -750556959);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        FlutterError(BasicTrustRootIndex.IsEnabledMessageCompanion(), new Object[]{this}, BasicTrustRootIndex.IsEnabledMessageCompanion(), BasicTrustRootIndex.IsEnabledMessageCompanion(), BasicTrustRootIndex.IsEnabledMessageCompanion(), -1209045628, 1209045628);
    }

    private static /* synthetic */ void ColorUtilsCompanion(RotativeLoanContractsDetailsActivity rotativeLoanContractsDetailsActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(rotativeLoanContractsDetailsActivity);
                Callback.onClick_exit();
            } else {
                FlutterError(rotativeLoanContractsDetailsActivity);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final void IsEnabledMessageCompanion(RotativeLoanContractsDetailsViewState p0) {
        FlutterError(BasicTrustRootIndex.IsEnabledMessageCompanion(), new Object[]{this, p0}, BasicTrustRootIndex.IsEnabledMessageCompanion(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -2141883821, 2141883823);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(RotativeLoanContractsDetailsActivity rotativeLoanContractsDetailsActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(rotativeLoanContractsDetailsActivity, view);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(RotativeLoanContractsDetailsActivity rotativeLoanContractsDetailsActivity, RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanContractsDetailsActivity, rotativeLoanContractsDetailsViewState);
        int i4 = ToggleMessageCompanion + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
