package br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.CompoundButton;
import android.widget.ExpandableListView;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.network.ext.ErrorViewExtKt;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.R;
import br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanDeactivationReasonBinding;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanDeactivationReasonErrorViewBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonErrorModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonComponentState;
import br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewState;
import br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.ContextExtKt;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.feedback.model.SomaFeedbackVO;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import io.ktor.client.statement.DefaultHttpResponse;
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
import o.WakelockPlusApiCompanion;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\f\u0010\u0011J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u000b\u0010\u0013J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u000b\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\f\u0010\u0018J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u0016\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\f\u0010\u001dJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u000b\u0010\u001fR\u0016\u0010\u000b\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u001b\u0010\u001b\u001a\u00020\"8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b\u000e\u0010$"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "WakelockPlusApiCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonComponentState;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonComponentState;)V", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewAction;", "(Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewAction;)V", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState;", "(Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Reason;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Reason;)V", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "ColorUtils", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonErrorModel;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonErrorModel;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;)V", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanDeactivationReasonBinding;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanDeactivationReasonBinding;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanDeactivationReasonActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] FlutterError;
    private static long IsEnabledMessageCompanion;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ActivityRotativeLoanDeactivationReasonBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;
    private static final byte[] $$c = {Ascii.US, 107, -109, -41};
    private static final int $$d = 78;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {51, 59, 75, -124, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 73;
    private static int Messages_gKt = 1;
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, short r7, int r8) {
        /*
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.$$c
            int r8 = r8 * 2
            int r1 = 1 - r8
            int r6 = r6 * 4
            int r6 = 4 - r6
            int r7 = r7 * 2
            int r7 = 99 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L19
            r4 = r7
            r3 = r2
            r7 = r6
            goto L2c
        L19:
            r3 = r2
            r5 = r7
            r7 = r6
            r6 = r5
        L1d:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L28:
            int r3 = r3 + 1
            r4 = r0[r7]
        L2c:
            int r6 = r6 + r4
            int r7 = r7 + 1
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.$$e(byte, short, int):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = i7 | i8;
        int i10 = ~(i9 | i4);
        int i11 = ~i4;
        int i12 = (~(i7 | i5)) | (~(i8 | i11)) | (~(i8 | i3));
        int i13 = ~(i11 | i9);
        int i14 = i3 + i5 + i2 + (1938118820 * i) + ((-1869228383) * i6);
        int i15 = i14 * i14;
        int i16 = (i3 * (-1046486968)) + 2037645312 + ((-1046486968) * i5) + (1604861810 * i10) + (i12 * (-1345052743)) + ((-1345052743) * i13) + (1903427584 * i2) + ((-1907359744) * i) + (1374945280 * i6) + (1516044288 * i15);
        int i17 = ((i3 * 647972376) - 1941852458) + (i5 * 647972376) + (i10 * 1702) + (i12 * 851) + (i13 * 851) + (i2 * 647973227) + (i * (-1260466036)) + (i6 * 1557372491) + (i15 * 1239351296);
        switch (i16 + (i17 * i17 * 490405888)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return Messages_gKt(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r7, short r8, int r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 * 3
            int r8 = 73 - r8
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.$$a
            int r7 = r7 * 3
            int r7 = 37 - r7
            int r9 = r9 + 10
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r8 = r7
            r3 = r9
            r4 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L25:
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r6
        L2a:
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r4
            r6 = r8
            r8 = r7
            r7 = r6
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.a(byte, short, int, java.lang.Object[]):void");
    }

    public RotativeLoanDeactivationReasonActivity() {
        final RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(RotativeLoanDeactivationReasonViewModel.class), rotativeLoanDeactivationReasonActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = FlutterError + 13;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return rotativeLoanDeactivationReasonActivity.getVmFactory();
                }
                int i3 = 63 / 0;
                return rotativeLoanDeactivationReasonActivity.getVmFactory();
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 21;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = IsEnabledMessageCompanion + 47;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryColorUtilsCompanion;
            }
        });
    }

    static {
        ToggleMessage = 0;
        ColorUtils();
        FlutterError = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotativeLoanDeactivationReasonActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewModel;", 0))};
        int i = Messages_gKt + 87;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private final RotativeLoanDeactivationReasonViewModel FlutterError() {
        ViewModelDelegate viewModelDelegate;
        RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.ColorUtils;
            rotativeLoanDeactivationReasonActivity = this;
            kProperty = FlutterError[0];
        } else {
            viewModelDelegate = this.ColorUtils;
            rotativeLoanDeactivationReasonActivity = this;
            kProperty = FlutterError[0];
        }
        return (RotativeLoanDeactivationReasonViewModel) viewModelDelegate.FlutterError(rotativeLoanDeactivationReasonActivity, kProperty);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBindingIsEnabledMessage = ActivityRotativeLoanDeactivationReasonBinding.IsEnabledMessage(getLayoutInflater());
        this.IsEnabledMessage = activityRotativeLoanDeactivationReasonBindingIsEnabledMessage;
        if (activityRotativeLoanDeactivationReasonBindingIsEnabledMessage == null) {
            int i4 = ColorUtilsCompanion + 31;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = ToggleMessageCompanion + 5;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            activityRotativeLoanDeactivationReasonBindingIsEnabledMessage = null;
        }
        setContentView(activityRotativeLoanDeactivationReasonBindingIsEnabledMessage.ColorUtils());
        WakelockPlusApiCompanion();
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            super.onResume();
            RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModelFlutterError = FlutterError();
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "");
            rotativeLoanDeactivationReasonViewModelFlutterError.IsEnabledMessage(simpleName);
            return;
        }
        super.onResume();
        RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModelFlutterError2 = FlutterError();
        String simpleName2 = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "");
        rotativeLoanDeactivationReasonViewModelFlutterError2.IsEnabledMessage(simpleName2);
        throw null;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ToggleMessageCompanion = i2 % 128;
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding2 = this.IsEnabledMessage;
        if (activityRotativeLoanDeactivationReasonBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanDeactivationReasonBinding = activityRotativeLoanDeactivationReasonBinding2;
        }
        SomaToolbar somaToolbar = activityRotativeLoanDeactivationReasonBinding.WakelockPlusApiCompanionExternalSyntheticLambda1;
        somaToolbar.setTitle("");
        setSupportActionBar(somaToolbar);
        somaToolbar.setBackEnabled(this, true, ContextCompat.getDrawable(this, R.drawable.IsEnabledMessage));
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 3;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                RotativeLoanDeactivationReasonActivity.FlutterError(this.FlutterError, view);
                int i6 = IsEnabledMessageCompanion + 19;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    throw null;
                }
            }
        });
        int i3 = ToggleMessageCompanion + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void IsEnabledMessageCompanion(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonActivity, "");
        rotativeLoanDeactivationReasonActivity.onBackPressed();
        int i4 = ToggleMessageCompanion + 99;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanion wakelockPlusApiCompanion = new WakelockPlusApiCompanion();
        char[] cArrIsEnabledMessage = WakelockPlusApiCompanion.IsEnabledMessage(IsEnabledMessageCompanion ^ (-1117065236237390306L), cArr, i);
        wakelockPlusApiCompanion.IsEnabledMessageCompanion = 4;
        while (wakelockPlusApiCompanion.IsEnabledMessageCompanion < cArrIsEnabledMessage.length) {
            int i3 = $10 + 101;
            $11 = i3 % 128;
            int i4 = i3 % 2;
            wakelockPlusApiCompanion.FlutterError = wakelockPlusApiCompanion.IsEnabledMessageCompanion - 4;
            int i5 = wakelockPlusApiCompanion.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Long.valueOf(cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion] ^ cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion % 4]), Long.valueOf(wakelockPlusApiCompanion.FlutterError), Long.valueOf(IsEnabledMessageCompanion)};
                Object objColorUtils = ICustomTabsService.ColorUtils(557098457);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 54900), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 603, 36 - (ViewConfiguration.getScrollDefaultDelay() >> 16), -628672483, false, $$e(b, b2, b2), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE});
                }
                cArrIsEnabledMessage[i5] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {wakelockPlusApiCompanion, wakelockPlusApiCompanion};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1617390644);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 + 1);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf("", "", 0) + 38272), 2762 - (Process.myPid() >> 22), TextUtils.getOffsetAfter("", 0) + 41, -1680543248, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils2).invoke(null, objArr3);
                int i6 = $10 + 85;
                $11 = i6 % 128;
                int i7 = i6 % 2;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArrIsEnabledMessage, 4, cArrIsEnabledMessage.length - 4);
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        ToggleMessageCompanion = i3 % 128;
        final ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding2 = this.IsEnabledMessage;
        if (activityRotativeLoanDeactivationReasonBinding2 == null) {
            int i4 = i2 + 53;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanDeactivationReasonBinding = activityRotativeLoanDeactivationReasonBinding2;
        }
        activityRotativeLoanDeactivationReasonBinding.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 109;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                RotativeLoanDeactivationReasonActivity.FlutterError(activityRotativeLoanDeactivationReasonBinding, this, view);
                int i9 = ColorUtilsCompanion + 73;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
            }
        });
        int i6 = ToggleMessageCompanion + 111;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final void IsEnabledMessageCompanion(ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding, RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity) {
        int i;
        int i2;
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 59;
        ToggleMessageCompanion = i4 % 128;
        String strValueOf = null;
        if (i4 % 2 == 0) {
            Intrinsics.checkNotNullParameter(activityRotativeLoanDeactivationReasonBinding, "");
            Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonActivity, "");
            SomaInputLayout somaInputLayout = activityRotativeLoanDeactivationReasonBinding.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaInputLayout, "");
            somaInputLayout.getVisibility();
            throw null;
        }
        Intrinsics.checkNotNullParameter(activityRotativeLoanDeactivationReasonBinding, "");
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonActivity, "");
        SomaInputLayout somaInputLayout2 = activityRotativeLoanDeactivationReasonBinding.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaInputLayout2, "");
        if (somaInputLayout2.getVisibility() == 0) {
            strValueOf = String.valueOf(activityRotativeLoanDeactivationReasonBinding.ToggleMessageCompanion.getText());
            i = ToggleMessageCompanion + 27;
            i2 = i % 128;
        } else {
            i = ToggleMessageCompanion + 85;
            i2 = i % 128;
        }
        ColorUtilsCompanion = i2;
        int i5 = i % 2;
        rotativeLoanDeactivationReasonActivity.FlutterError().FlutterError(activityRotativeLoanDeactivationReasonBinding.FlutterError.getText().toString(), strValueOf);
        int i6 = ColorUtilsCompanion + 37;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity = (RotativeLoanDeactivationReasonActivity) objArr[0];
        RotativeLoanDeactivationReasonViewState rotativeLoanDeactivationReasonViewState = (RotativeLoanDeactivationReasonViewState) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonActivity, "");
        Intrinsics.checkNotNull(rotativeLoanDeactivationReasonViewState);
        rotativeLoanDeactivationReasonActivity.IsEnabledMessage(rotativeLoanDeactivationReasonViewState);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 11;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit FlutterError(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, RotativeLoanDeactivationReasonViewAction rotativeLoanDeactivationReasonViewAction) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonActivity, "");
            Intrinsics.checkNotNull(rotativeLoanDeactivationReasonViewAction);
            rotativeLoanDeactivationReasonActivity.IsEnabledMessageCompanion(rotativeLoanDeactivationReasonViewAction);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonActivity, "");
        Intrinsics.checkNotNull(rotativeLoanDeactivationReasonViewAction);
        rotativeLoanDeactivationReasonActivity.IsEnabledMessageCompanion(rotativeLoanDeactivationReasonViewAction);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 123;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 93 / 0;
        }
        return unit2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModelFlutterError = FlutterError();
        RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity = this;
        rotativeLoanDeactivationReasonViewModelFlutterError.ColorUtilsCompanion().observe(rotativeLoanDeactivationReasonActivity, new RotativeLoanDeactivationReasonActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtils;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 65;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitColorUtils = RotativeLoanDeactivationReasonActivity.ColorUtils(this.FlutterError, (RotativeLoanDeactivationReasonViewState) obj);
                    int i4 = 67 / 0;
                } else {
                    unitColorUtils = RotativeLoanDeactivationReasonActivity.ColorUtils(this.FlutterError, (RotativeLoanDeactivationReasonViewState) obj);
                }
                int i5 = ColorUtils + 101;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }));
        rotativeLoanDeactivationReasonViewModelFlutterError.IsEnabledMessageCompanion().observe(rotativeLoanDeactivationReasonActivity, new RotativeLoanDeactivationReasonActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = RotativeLoanDeactivationReasonActivity.IsEnabledMessage(this.IsEnabledMessageCompanion, (RotativeLoanDeactivationReasonViewAction) obj);
                int i5 = ColorUtilsCompanion + 103;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        rotativeLoanDeactivationReasonViewModelFlutterError.IsEnabledMessage().observe(rotativeLoanDeactivationReasonActivity, new RotativeLoanDeactivationReasonActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 115;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.ColorUtilsCompanion, (RotativeLoanDeactivationReasonComponentState) obj};
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Object[] objArr2 = {this.ColorUtilsCompanion, (RotativeLoanDeactivationReasonComponentState) obj};
                Unit unit = (Unit) RotativeLoanDeactivationReasonActivity.ColorUtilsCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1721560071, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1721560067, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), objArr2);
                int i4 = FlutterError + 113;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        }));
        int i2 = ColorUtilsCompanion + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, RotativeLoanDeactivationReasonComponentState rotativeLoanDeactivationReasonComponentState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonActivity, "");
        int iIsEnabledMessage = DefaultHttpResponse.IsEnabledMessage();
        ColorUtilsCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1605272007, iIsEnabledMessage, -1605272004, DefaultHttpResponse.IsEnabledMessage(), new Object[]{rotativeLoanDeactivationReasonActivity, rotativeLoanDeactivationReasonComponentState});
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding = rotativeLoanDeactivationReasonActivity.IsEnabledMessage;
        if (activityRotativeLoanDeactivationReasonBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ColorUtilsCompanion + 105;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            activityRotativeLoanDeactivationReasonBinding = null;
        }
        activityRotativeLoanDeactivationReasonBinding.FlutterError.setEnabled(true);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity = (RotativeLoanDeactivationReasonActivity) objArr[0];
        RotativeLoanDeactivationReasonComponentState rotativeLoanDeactivationReasonComponentState = (RotativeLoanDeactivationReasonComponentState) objArr[1];
        int i = 2 % 2;
        if (!(rotativeLoanDeactivationReasonComponentState instanceof RotativeLoanDeactivationReasonComponentState.HideTextField)) {
            if (rotativeLoanDeactivationReasonComponentState instanceof RotativeLoanDeactivationReasonComponentState.ShowTextField) {
                ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding = rotativeLoanDeactivationReasonActivity.IsEnabledMessage;
                if (activityRotativeLoanDeactivationReasonBinding == null) {
                    int i2 = ColorUtilsCompanion + 123;
                    ToggleMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    activityRotativeLoanDeactivationReasonBinding = null;
                }
                SomaInputLayout somaInputLayout = activityRotativeLoanDeactivationReasonBinding.WakelockPlusApi;
                Intrinsics.checkNotNull(somaInputLayout);
                ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaInputLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
                somaInputLayout.setHint(((RotativeLoanDeactivationReasonComponentState.ShowTextField) rotativeLoanDeactivationReasonComponentState).IsEnabledMessage());
            }
            return null;
        }
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding2 = rotativeLoanDeactivationReasonActivity.IsEnabledMessage;
        if (activityRotativeLoanDeactivationReasonBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanDeactivationReasonBinding2 = null;
        }
        SomaInputLayout somaInputLayout2 = activityRotativeLoanDeactivationReasonBinding2.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaInputLayout2, "");
        ExtentionsKt.IsEnabledMessage(somaInputLayout2);
        Editable text = activityRotativeLoanDeactivationReasonBinding2.ToggleMessageCompanion.getText();
        if (text != null) {
            int i4 = ColorUtilsCompanion + 13;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            text.clear();
        }
        RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity2 = rotativeLoanDeactivationReasonActivity;
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding3 = rotativeLoanDeactivationReasonActivity.IsEnabledMessage;
        if (activityRotativeLoanDeactivationReasonBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanDeactivationReasonBinding3 = null;
        }
        ConstraintLayout constraintLayoutColorUtils = activityRotativeLoanDeactivationReasonBinding3.ColorUtils();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtils, "");
        ContextExtKt.IsEnabledMessageCompanion(rotativeLoanDeactivationReasonActivity2, constraintLayoutColorUtils);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if ((r7 instanceof br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction.FeedbackSuccess) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        r1 = r1 + 41;
        br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.ColorUtilsCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if ((r1 % 2) != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        r0 = r6.IsEnabledMessage;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if (r0 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        r5 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        r0 = r5.IsEnabledMessageCompanion;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.IsEnabledMessage(r0);
        IsEnabledMessage(((br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction.FeedbackSuccess) r7).IsEnabledMessageCompanion());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        r5.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if ((r7 instanceof br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction.FeedbackError) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        r1 = r6.IsEnabledMessage;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        if (r1 != null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
    
        r3 = r3 + 47;
        br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.ToggleMessageCompanion = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        if ((r3 % 2) == 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0066, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r5.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006c, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006d, code lost:
    
        r1 = r1.IsEnabledMessageCompanion;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.IsEnabledMessage(r1);
        ColorUtils(((br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction.FeedbackError) r7).IsEnabledMessageCompanion());
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0080, code lost:
    
        r7 = br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.ColorUtilsCompanion + 71;
        br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.ToggleMessageCompanion = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0089, code lost:
    
        if ((r7 % 2) == 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008c, code lost:
    
        r5.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if ((r7 instanceof br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction.FeedbackLoading) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if ((r7 instanceof br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction.FeedbackLoading) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        ColorUtilsCompanion();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.ToggleMessageCompanion
            int r2 = r1 + 69
            int r3 = r2 % 128
            br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L17
            boolean r2 = r7 instanceof br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction.FeedbackLoading
            r4 = 89
            int r4 = r4 / 0
            if (r2 == 0) goto L1f
            goto L1b
        L17:
            boolean r2 = r7 instanceof br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction.FeedbackLoading
            if (r2 == 0) goto L1f
        L1b:
            r6.ColorUtilsCompanion()
            return
        L1f:
            boolean r2 = r7 instanceof br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction.FeedbackSuccess
            java.lang.String r4 = ""
            r5 = 0
            if (r2 == 0) goto L50
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L4c
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanDeactivationReasonBinding r0 = r6.IsEnabledMessage
            if (r0 != 0) goto L37
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            goto L38
        L37:
            r5 = r0
        L38:
            com.xpinc.soma.progress.SomaProgressView r0 = r5.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            android.view.View r0 = (android.view.View) r0
            br.com.xpinc.mobile.soma.ExtentionsKt.IsEnabledMessage(r0)
            br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction$FeedbackSuccess r7 = (br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction.FeedbackSuccess) r7
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO r7 = r7.IsEnabledMessageCompanion()
            r6.IsEnabledMessage(r7)
            return
        L4c:
            r5.hashCode()
            throw r5
        L50:
            boolean r1 = r7 instanceof br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction.FeedbackError
            if (r1 == 0) goto L80
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanDeactivationReasonBinding r1 = r6.IsEnabledMessage
            if (r1 != 0) goto L6d
            int r3 = r3 + 47
            int r1 = r3 % 128
            br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.ToggleMessageCompanion = r1
            int r3 = r3 % r0
            if (r3 == 0) goto L66
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r1 = r5
            goto L6d
        L66:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r5.hashCode()
            throw r5
        L6d:
            com.xpinc.soma.progress.SomaProgressView r1 = r1.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            android.view.View r1 = (android.view.View) r1
            br.com.xpinc.mobile.soma.ExtentionsKt.IsEnabledMessage(r1)
            br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction$FeedbackError r7 = (br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction.FeedbackError) r7
            br.com.xpinc.credit.network.model.NetworkErrorType r7 = r7.IsEnabledMessageCompanion()
            r6.ColorUtils(r7)
        L80:
            int r7 = br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.ColorUtilsCompanion
            int r7 = r7 + 71
            int r1 = r7 % 128
            br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.ToggleMessageCompanion = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L8c
            return
        L8c:
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity.IsEnabledMessageCompanion(br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction):void");
    }

    private final void IsEnabledMessage(RotativeLoanDeactivationReasonViewState p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            if (p0 instanceof RotativeLoanDeactivationReasonViewState.Loading) {
                ColorUtilsCompanion();
                return;
            }
            if (p0 instanceof RotativeLoanDeactivationReasonViewState.Success) {
                IsEnabledMessage(((RotativeLoanDeactivationReasonViewState.Success) p0).IsEnabledMessage());
                return;
            }
            if (p0 instanceof RotativeLoanDeactivationReasonViewState.Error) {
                ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1353333596, DefaultHttpResponse.IsEnabledMessage(), 2127940838, DefaultHttpResponse.IsEnabledMessage(), -2127940838, DefaultHttpResponse.IsEnabledMessage(), new Object[]{this, ((RotativeLoanDeactivationReasonViewState.Error) p0).ColorUtils()});
                return;
            }
            if (!(p0 instanceof RotativeLoanDeactivationReasonViewState.DeactivationError)) {
                return;
            }
            int i4 = i3 + 25;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            IsEnabledMessageCompanion(((RotativeLoanDeactivationReasonViewState.DeactivationError) p0).ColorUtils());
            return;
        }
        boolean z = p0 instanceof RotativeLoanDeactivationReasonViewState.Loading;
        throw null;
    }

    private final void IsEnabledMessage(RotativeLoanDeactivationReasonModel p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding = this.IsEnabledMessage;
        if (activityRotativeLoanDeactivationReasonBinding == null) {
            int i5 = i3 + 73;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = ColorUtilsCompanion + 121;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            activityRotativeLoanDeactivationReasonBinding = null;
        }
        SomaProgressView somaProgressView = activityRotativeLoanDeactivationReasonBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        ExtentionsKt.IsEnabledMessage(somaProgressView);
        NestedScrollView nestedScrollView = activityRotativeLoanDeactivationReasonBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{nestedScrollView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        SomaButton somaButton = activityRotativeLoanDeactivationReasonBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        int iColorUtils2 = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaButton}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils2);
        activityRotativeLoanDeactivationReasonBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.setTitle(p0.getNavigationTitle());
        ColorUtilsCompanion(p0);
        IsEnabledMessageCompanion(p0.getReason());
        activityRotativeLoanDeactivationReasonBinding.FlutterError.setText(p0.getButtonName());
    }

    private final void ColorUtilsCompanion(RotativeLoanDeactivationReasonModel p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding = this.IsEnabledMessage;
        if (activityRotativeLoanDeactivationReasonBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ToggleMessageCompanion + 75;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            activityRotativeLoanDeactivationReasonBinding = null;
        }
        SomaTextView somaTextView = activityRotativeLoanDeactivationReasonBinding.Messages_gKt;
        somaTextView.setText(p0.getTitle());
        Intrinsics.checkNotNull(somaTextView);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, true, false, null, 6);
        activityRotativeLoanDeactivationReasonBinding.WakelockPlusApiCompanion.setText(p0.getDescription());
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity = (RotativeLoanDeactivationReasonActivity) objArr[0];
        RotativeLoanDeactivationReasonModel.Option option = (RotativeLoanDeactivationReasonModel.Option) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonActivity, "");
        Intrinsics.checkNotNullParameter(option, "");
        if (zBooleanValue) {
            rotativeLoanDeactivationReasonActivity.FlutterError().IsEnabledMessage(option);
        }
        int i4 = ColorUtilsCompanion + 113;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 9 / 0;
        }
        return null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ToggleMessageCompanion = i2 % 128;
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding = null;
        if (i2 % 2 == 0) {
            activityRotativeLoanDeactivationReasonBinding.hashCode();
            throw null;
        }
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding2 = this.IsEnabledMessage;
        if (activityRotativeLoanDeactivationReasonBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ToggleMessageCompanion + 53;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            activityRotativeLoanDeactivationReasonBinding = activityRotativeLoanDeactivationReasonBinding2;
        }
        SomaProgressView somaProgressView = activityRotativeLoanDeactivationReasonBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaProgressView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanDeactivationReasonBinding.ColorUtilsCompanion.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        ExtentionsKt.IsEnabledMessage(constraintLayoutColorUtilsCompanion);
        NestedScrollView nestedScrollView = activityRotativeLoanDeactivationReasonBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "");
        ExtentionsKt.IsEnabledMessage(nestedScrollView);
        SomaButton somaButton = activityRotativeLoanDeactivationReasonBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        ExtentionsKt.IsEnabledMessage(somaButton);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity = (RotativeLoanDeactivationReasonActivity) objArr[0];
        NetworkErrorType networkErrorType = (NetworkErrorType) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding = rotativeLoanDeactivationReasonActivity.IsEnabledMessage;
            obj.hashCode();
            throw null;
        }
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding2 = rotativeLoanDeactivationReasonActivity.IsEnabledMessage;
        if (activityRotativeLoanDeactivationReasonBinding2 == null) {
            int i4 = i3 + 117;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanDeactivationReasonBinding2 = null;
        }
        SomaProgressView somaProgressView = activityRotativeLoanDeactivationReasonBinding2.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        ExtentionsKt.IsEnabledMessage(somaProgressView);
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanDeactivationReasonBinding2.ColorUtilsCompanion.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{constraintLayoutColorUtilsCompanion}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = activityRotativeLoanDeactivationReasonBinding2.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(creditNetworkCommonErrorViewBinding, "");
        ErrorViewExtKt.ColorUtilsCompanion(creditNetworkCommonErrorViewBinding, networkErrorType, new RotativeLoanDeactivationReasonActivity$handleError$1$1(rotativeLoanDeactivationReasonActivity.FlutterError()));
        return null;
    }

    private final void ColorUtils(NetworkErrorType p0) {
        int i = 2 % 2;
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding = this.IsEnabledMessage;
        if (activityRotativeLoanDeactivationReasonBinding == null) {
            int i2 = ToggleMessageCompanion + 65;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanDeactivationReasonBinding = null;
        }
        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = activityRotativeLoanDeactivationReasonBinding.ColorUtilsCompanion;
        ConstraintLayout constraintLayoutColorUtilsCompanion = creditNetworkCommonErrorViewBinding.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{constraintLayoutColorUtilsCompanion}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        Intrinsics.checkNotNull(creditNetworkCommonErrorViewBinding);
        ErrorViewExtKt.ColorUtilsCompanion(creditNetworkCommonErrorViewBinding, p0, new Function0() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 119;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Unit unitColorUtilsCompanion = RotativeLoanDeactivationReasonActivity.ColorUtilsCompanion(this.ColorUtilsCompanion);
                if (i6 == 0) {
                    int i7 = 16 / 0;
                }
                return unitColorUtilsCompanion;
            }
        });
        int i4 = ToggleMessageCompanion + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonActivity, "");
        RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModelFlutterError = rotativeLoanDeactivationReasonActivity.FlutterError();
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding = rotativeLoanDeactivationReasonActivity.IsEnabledMessage;
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding2 = null;
        if (activityRotativeLoanDeactivationReasonBinding == null) {
            int i2 = ColorUtilsCompanion + 121;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ColorUtilsCompanion + 29;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            activityRotativeLoanDeactivationReasonBinding = null;
        }
        String string = activityRotativeLoanDeactivationReasonBinding.FlutterError.getText().toString();
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding3 = rotativeLoanDeactivationReasonActivity.IsEnabledMessage;
        if (activityRotativeLoanDeactivationReasonBinding3 == null) {
            int i6 = ColorUtilsCompanion + 35;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanDeactivationReasonBinding2 = activityRotativeLoanDeactivationReasonBinding3;
        }
        rotativeLoanDeactivationReasonViewModelFlutterError.FlutterError(string, String.valueOf(activityRotativeLoanDeactivationReasonBinding2.ToggleMessageCompanion.getText()));
        Unit unit = Unit.INSTANCE;
        int i8 = ColorUtilsCompanion + 91;
        ToggleMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 47 / 0;
        }
        return unit;
    }

    private final void IsEnabledMessageCompanion(RotativeLoanDeactivationReasonErrorModel p0) {
        int i = 2 % 2;
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding = this.IsEnabledMessage;
        Object obj = null;
        if (activityRotativeLoanDeactivationReasonBinding == null) {
            int i2 = ColorUtilsCompanion + 27;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanDeactivationReasonBinding = null;
        }
        SomaProgressView somaProgressView = activityRotativeLoanDeactivationReasonBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        ExtentionsKt.IsEnabledMessage(somaProgressView);
        RotativeLoanDeactivationReasonErrorViewBinding rotativeLoanDeactivationReasonErrorViewBinding = activityRotativeLoanDeactivationReasonBinding.ColorUtils;
        ConstraintLayout constraintLayoutFlutterError = rotativeLoanDeactivationReasonErrorViewBinding.FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{constraintLayoutFlutterError}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        rotativeLoanDeactivationReasonErrorViewBinding.IsEnabledMessageCompanion.setViewObject(new SomaFeedbackVO(p0.getTitle(), p0.getDescription(), Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(this, p0.getImage())), null, 8, null));
        SomaButton somaButton = rotativeLoanDeactivationReasonErrorViewBinding.ColorUtilsCompanion;
        somaButton.setText(getString(R.string.ICustomTabsCallback));
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 35;
                IsEnabledMessage = i4 % 128;
                Object obj2 = null;
                if (i4 % 2 != 0) {
                    RotativeLoanDeactivationReasonActivity.ColorUtilsCompanion(this.ColorUtils, view);
                    throw null;
                }
                RotativeLoanDeactivationReasonActivity.ColorUtilsCompanion(this.ColorUtils, view);
                int i5 = ColorUtilsCompanion + 27;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i3 = ColorUtilsCompanion + 1;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonActivity, "");
            rotativeLoanDeactivationReasonActivity.onBackPressed();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonActivity, "");
        rotativeLoanDeactivationReasonActivity.onBackPressed();
        int i3 = ColorUtilsCompanion + 19;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(RotativeLoanFeedbackVO p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            RotativeLoanFeedbackActivity.Companion companion = RotativeLoanFeedbackActivity.INSTANCE;
            startActivity(RotativeLoanFeedbackActivity.Companion.IsEnabledMessageCompanion(this, p0));
        } else {
            RotativeLoanFeedbackActivity.Companion companion2 = RotativeLoanFeedbackActivity.INSTANCE;
            startActivity(RotativeLoanFeedbackActivity.Companion.IsEnabledMessageCompanion(this, p0));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(RotativeLoanDeactivationReasonModel.Reason p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding = this.IsEnabledMessage;
        Object obj = null;
        if (activityRotativeLoanDeactivationReasonBinding == null) {
            int i5 = i2 + 57;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanDeactivationReasonBinding = null;
        }
        SomaTextView somaTextView = activityRotativeLoanDeactivationReasonBinding.ArtificialStackFrames;
        somaTextView.setText(p0.getTitle());
        Intrinsics.checkNotNull(somaTextView);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, true, false, null, 6);
        List<RotativeLoanDeactivationReasonModel.Option> options = p0.getOptions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(options, 10));
        for (final RotativeLoanDeactivationReasonModel.Option option : options) {
            SomaRadioButton somaRadioButton = new SomaRadioButton(this, null, 0, 0, 14, null);
            somaRadioButton.setText(option.getText());
            RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, 0, ExtentionsKt.IsEnabledMessageCompanion(8.0f));
            somaRadioButton.setCirclePadding(somaRadioButton.getContext().getResources().getDimension(R.dimen.FlutterError));
            somaRadioButton.setLayoutParams(layoutParams);
            somaRadioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$$ExternalSyntheticLambda7
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i6 = 2 % 2;
                    int i7 = IsEnabledMessage + 89;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    RotativeLoanDeactivationReasonActivity.ColorUtilsCompanion(this.FlutterError, option, z);
                    int i9 = IsEnabledMessage + 93;
                    IsEnabledMessageCompanion = i9 % 128;
                    if (i9 % 2 != 0) {
                        int i10 = 27 / 0;
                    }
                }
            });
            activityRotativeLoanDeactivationReasonBinding.ToggleMessage.addView(somaRadioButton);
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cAlpha = (char) Color.alpha(0);
            int maximumFlingVelocity = 872 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
            int iIndexOf = 35 - TextUtils.indexOf("", "", 0);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[34]), bArr[15], (byte) (-bArr[23]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, maximumFlingVelocity, iIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_not_recognized).substring(3, 8).length() - 4, new char[]{3058, 2963, 48951, 49872, 40120, 62505, 64953, 26574, 36032, 45332, 38556, 57937, 59349, 43890, 32954, 59504, 59879, 40278, 47812, 55202, 54031, 38026, 46080, 56708, 50469, 36486}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_notification_channel_name).substring(0, 9).length() - 8, new char[]{56827, 56734, 22747, 9534, 26253, 21529, 11180, 40446, 11506, 22262, 27820, 16927, 12758, 19598, 31432, 18533, 16382, 31398, 16613}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1);
            int i2 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 871;
            int i3 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 34;
            Object[] objArr5 = new Object[1];
            a(r18[22], (byte) (-$$a[18]), r18[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c, i2, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 872;
                int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0');
                Object[] objArr6 = new Object[1];
                a(r0[15], r0[8], (byte) (-$$a[18]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), packedPositionGroup, iLastIndexOf, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i6 = (-1746273470) + (((~((~elapsedCpuTime) | (-824859983))) | 330730550) * (-235)) + (((~((-824859983) | elapsedCpuTime)) | 330730550) * (-470)) + (((~(elapsedCpuTime | (-537416009))) | 43286576) * 235) + 959372199;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) - 45, new char[]{23484, 23510, 63942, 33838, 36478, 32356, 44470, 29978, 1694, 63471, 33869, 26703, 46995, 60881, 37395, 25092, 47523, 56239, 43009, 24052}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((ViewConfiguration.getJumpTapTimeout() >> 16) + 1, new char[]{53000, 53089, 46711, 52122, 26495, 53661, 14680, 39944, 43368, 47198, 27978, 51118, 8968, 41514, 31521, 52707, 11559, 37888, 16658, 61962}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-39733097};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", "", 0), View.getDefaultSize(0, 0) + 1188, 33 - KeyEvent.keyCodeFromString(""), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 959372199, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                    int i9 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 871;
                    int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 35;
                    Object[] objArr12 = new Object[1];
                    a(r10[15], r10[8], (byte) (-$$a[18]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, i9, longPressTimeout, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getLongPressTimeout() >> 16), 1090 - (ViewConfiguration.getScrollBarSize() >> 8), 52 - KeyEvent.getDeadChar(0, 0)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    int longPressTimeout2 = 872 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    int mode = View.MeasureSpec.getMode(0) + 35;
                    Object[] objArr14 = new Object[1];
                    a(r10[15], r10[8], (byte) (-$$a[18]), objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, longPressTimeout2, mode, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.search_menu_title).substring(1, 2).length(), new char[]{3058, 2963, 48951, 49872, 40120, 62505, 64953, 26574, 36032, 45332, 38556, 57937, 59349, 43890, 32954, 59504, 59879, 40278, 47812, 55202, 54031, 38026, 46080, 56708, 50469, 36486}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.generic_error_no_keyguard).substring(4, 6).codePointAt(0) - 31, new char[]{56827, 56734, 22747, 9534, 26253, 21529, 11180, 40446, 11506, 22262, 27820, 16927, 12758, 19598, 31432, 18533, 16382, 31398, 16613}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        int iResolveSize = 872 - View.resolveSize(0, 0);
                        int packedPositionType = 35 - ExpandableListView.getPackedPositionType(0L);
                        Object[] objArr17 = new Object[1];
                        a(r12[22], (byte) (-$$a[18]), r12[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), iResolveSize, packedPositionType, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        int keyRepeatDelay = 872 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        int capsMode = TextUtils.getCapsMode("", 0, 0) + 35;
                        byte[] bArr2 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr2[34]), bArr2[15], (byte) (-bArr2[23]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), keyRepeatDelay, capsMode, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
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
        int i10 = ((int[]) objArr[3])[0];
        int i11 = ((int[]) objArr[2])[0];
        if (i11 == i10) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i12 = ((int[]) objArr[0])[0];
            int i13 = ((int[]) objArr[2])[0];
            int i14 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i15 = (int) Runtime.getRuntime().totalMemory();
            int i16 = ~i15;
            int i17 = i12 + 105534294 + (((~((-293043030) | i16)) | (~((-862547504) | i15))) * 210) + (((~(i15 | (-1446225))) | (~(i16 | (-570950699)))) * 210);
            int i18 = (i17 << 13) ^ i17;
            int i19 = i18 ^ (i18 >>> 17);
            ((int[]) objArr19[0])[0] = i19 ^ (i19 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i20 = ToggleMessageCompanion + 121;
            ColorUtilsCompanion = i20 % 128;
            int i21 = i20 % 2 == 0 ? 0 : 1;
            while (i21 < strArr3.length) {
                int i22 = ColorUtilsCompanion + 111;
                ToggleMessageCompanion = i22 % 128;
                if (i22 % 2 == 0) {
                    arrayList.add(strArr3[i21]);
                    i21 += 4;
                } else {
                    arrayList.add(strArr3[i21]);
                    i21++;
                }
                int i23 = ColorUtilsCompanion + 67;
                ToggleMessageCompanion = i23 % 128;
                if (i23 % 2 == 0) {
                    int i24 = 3 / 5;
                }
            }
        }
        throw new RuntimeException(String.valueOf(i11));
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity = (RotativeLoanDeactivationReasonActivity) objArr[0];
        RotativeLoanDeactivationReasonComponentState rotativeLoanDeactivationReasonComponentState = (RotativeLoanDeactivationReasonComponentState) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanDeactivationReasonActivity, rotativeLoanDeactivationReasonComponentState);
        int i4 = ColorUtilsCompanion + 39;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity = (RotativeLoanDeactivationReasonActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity = (RotativeLoanDeactivationReasonActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(rotativeLoanDeactivationReasonActivity);
                Callback.onClick_exit();
                return null;
            }
            IsEnabledMessageCompanion(rotativeLoanDeactivationReasonActivity);
            Callback.onClick_exit();
            int i4 = 22 / 0;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static void ColorUtils() {
        IsEnabledMessageCompanion = 6054328495210664855L;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int iIsEnabledMessage = DefaultHttpResponse.IsEnabledMessage();
        ColorUtilsCompanion(DefaultHttpResponse.IsEnabledMessage(), DefaultHttpResponse.IsEnabledMessage(), -160923062, iIsEnabledMessage, 160923064, DefaultHttpResponse.IsEnabledMessage(), new Object[]{this});
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, RotativeLoanDeactivationReasonViewState rotativeLoanDeactivationReasonViewState) {
        Object[] objArr = {rotativeLoanDeactivationReasonActivity, rotativeLoanDeactivationReasonViewState};
        return (Unit) ColorUtilsCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -2100611140, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 2100611145, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), objArr);
    }

    private static final void FlutterError(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, RotativeLoanDeactivationReasonModel.Option option, boolean z) {
        Object[] objArr = {rotativeLoanDeactivationReasonActivity, option, Boolean.valueOf(z)};
        ColorUtilsCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 917457107, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -917457101, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), objArr);
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, View view) {
        int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        ColorUtilsCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -473811183, iFlutterError, 473811184, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{rotativeLoanDeactivationReasonActivity, view});
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtils(ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding, RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(activityRotativeLoanDeactivationReasonBinding, rotativeLoanDeactivationReasonActivity);
                Callback.onClick_exit();
                throw null;
            }
            IsEnabledMessageCompanion(activityRotativeLoanDeactivationReasonBinding, rotativeLoanDeactivationReasonActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 37;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 97 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(rotativeLoanDeactivationReasonActivity);
                Callback.onClick_exit();
            } else {
                FlutterError(rotativeLoanDeactivationReasonActivity);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final void ColorUtilsCompanion(NetworkErrorType p0) {
        ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1353333596, DefaultHttpResponse.IsEnabledMessage(), 2127940838, DefaultHttpResponse.IsEnabledMessage(), -2127940838, DefaultHttpResponse.IsEnabledMessage(), new Object[]{this, p0});
    }

    private final void FlutterError(RotativeLoanDeactivationReasonComponentState p0) {
        int iIsEnabledMessage = DefaultHttpResponse.IsEnabledMessage();
        ColorUtilsCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1605272007, iIsEnabledMessage, -1605272004, DefaultHttpResponse.IsEnabledMessage(), new Object[]{this, p0});
    }

    public static /* synthetic */ void ColorUtilsCompanion(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, RotativeLoanDeactivationReasonModel.Option option, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = {rotativeLoanDeactivationReasonActivity, option, Boolean.valueOf(z)};
        ColorUtilsCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 917457107, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -917457101, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), objArr);
        int i4 = ToggleMessageCompanion + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(rotativeLoanDeactivationReasonActivity, view);
        if (i3 != 0) {
            int i4 = 71 / 0;
        }
    }

    public static /* synthetic */ void FlutterError(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
            ColorUtilsCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -473811183, iFlutterError, 473811184, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{rotativeLoanDeactivationReasonActivity, view});
            throw null;
        }
        int iFlutterError2 = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        ColorUtilsCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -473811183, iFlutterError2, 473811184, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{rotativeLoanDeactivationReasonActivity, view});
        int i3 = ColorUtilsCompanion + 3;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, RotativeLoanDeactivationReasonComponentState rotativeLoanDeactivationReasonComponentState) {
        Object[] objArr = {rotativeLoanDeactivationReasonActivity, rotativeLoanDeactivationReasonComponentState};
        return (Unit) ColorUtilsCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1721560071, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1721560067, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), objArr);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanDeactivationReasonActivity);
        int i4 = ColorUtilsCompanion + 69;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void FlutterError(ActivityRotativeLoanDeactivationReasonBinding activityRotativeLoanDeactivationReasonBinding, RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(activityRotativeLoanDeactivationReasonBinding, rotativeLoanDeactivationReasonActivity, view);
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        int i5 = ColorUtilsCompanion + 43;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, RotativeLoanDeactivationReasonViewState rotativeLoanDeactivationReasonViewState) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        Unit unit = (Unit) ColorUtilsCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -2100611140, iFlutterError, 2100611145, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{rotativeLoanDeactivationReasonActivity, rotativeLoanDeactivationReasonViewState});
        int i4 = ToggleMessageCompanion + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessage(RotativeLoanDeactivationReasonActivity rotativeLoanDeactivationReasonActivity, RotativeLoanDeactivationReasonViewAction rotativeLoanDeactivationReasonViewAction) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(rotativeLoanDeactivationReasonActivity, rotativeLoanDeactivationReasonViewAction);
        int i4 = ColorUtilsCompanion + 63;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }
}
