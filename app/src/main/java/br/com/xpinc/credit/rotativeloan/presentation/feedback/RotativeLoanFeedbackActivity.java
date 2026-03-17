package br.com.xpinc.credit.rotativeloan.presentation.feedback;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.rico.mobile.R;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.network.ext.ErrorViewExtKt;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentFeedbackBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.xpinc.soma.feedback.model.SomaFeedbackVO;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.utils.ContextExtensionKt;
import io.ktor.http.ParametersKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda0;
import org.bouncycastle.jcajce.provider.digest.RIPEMD160;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\r\u0010\u0012R\u0016\u0010\r\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u001b\u0010\u0018\u001a\u00020\u00158CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u000f\u0010\u0017"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "", "onResume", "onBackPressed", "Landroid/os/Bundle;", "p0", "onCreate", "(Landroid/os/Bundle;)V", "IsEnabledMessage", "ColorUtils", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackViewState;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackViewState;)V", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanPaymentFeedbackBinding;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanPaymentFeedbackBinding;", "Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackViewModel;", "ColorUtilsCompanion", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanFeedbackActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char FlutterError;
    private static char[] IsEnabledMessage;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ActivityRotativeLoanPaymentFeedbackBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;
    private static final byte[] $$c = {42, -110, ByteSourceJsonBootstrapper.UTF8_BOM_1, -87};
    private static final int $$d = 11;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {7, -41, 6, -73, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 55;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r5, short r6, short r7) {
        /*
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity.$$c
            int r7 = r7 + 119
            int r6 = r6 * 3
            int r6 = 4 - r6
            int r5 = r5 * 2
            int r1 = 1 - r5
            byte[] r1 = new byte[r1]
            r2 = 0
            int r5 = 0 - r5
            if (r0 != 0) goto L17
            r3 = r7
            r4 = r2
            r7 = r5
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L25:
            r3 = r0[r6]
        L27:
            int r7 = r7 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity.$$e(byte, short, short):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i6);
        int i11 = i9 | i10 | (~(i8 | i6));
        int i12 = i10 | i5;
        int i13 = ~i6;
        int i14 = (~(i5 | i13 | i4)) | (~(i7 | i13 | i8)) | (~(i8 | i4 | i6));
        int i15 = i4 + i6 + i3 + ((-1329026341) * i) + ((-1277752516) * i2);
        int i16 = i15 * i15;
        int i17 = ((1212708917 * i4) - 1912602624) + ((-659060787) * i6) + ((-1871769704) * i11) + (i12 * 935884852) + (935884852 * i14) + (276824064 * i3) + (494927872 * i) + (1577058304 * i2) + ((-1783103488) * i16);
        int i18 = (i4 * 595972471) + 129777640 + (i6 * 595971967) + (i11 * (-504)) + (i12 * 252) + (i14 * 252) + (i3 * 595972219) + (i * (-1341978823)) + (i2 * 731850196) + (i16 * 1869086720);
        int i19 = i17 + (i18 * i18 * (-846725120));
        if (i19 == 1) {
            return IsEnabledMessage(objArr);
        }
        if (i19 == 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i19 != 3) {
            return ColorUtilsCompanion(objArr);
        }
        final RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity = (RotativeLoanFeedbackActivity) objArr[0];
        int i20 = 2 % 2;
        rotativeLoanFeedbackActivity.IsEnabledMessageCompanion().ColorUtilsCompanion().observe(rotativeLoanFeedbackActivity, new RotativeLoanFeedbackActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i21 = 2 % 2;
                int i22 = ColorUtils + 91;
                IsEnabledMessage = i22 % 128;
                int i23 = i22 % 2;
                Unit unitIsEnabledMessage = RotativeLoanFeedbackActivity.IsEnabledMessage(this.FlutterError, (RotativeLoanFeedbackViewState) obj);
                int i24 = IsEnabledMessage + 107;
                ColorUtils = i24 % 128;
                if (i24 % 2 == 0) {
                    int i25 = 21 / 0;
                }
                return unitIsEnabledMessage;
            }
        }));
        int i21 = WakelockPlusApi + 75;
        WakelockPlusApiCompanion = i21 % 128;
        int i22 = i21 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, int r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity.$$a
            int r8 = r8 * 3
            int r8 = 73 - r8
            int r7 = r7 * 3
            int r7 = 37 - r7
            int r6 = 25 - r6
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r7
            goto L27
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            r3 = r0[r7]
        L27:
            int r7 = r7 + 1
            int r8 = r8 + r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity.a(int, int, int, java.lang.Object[]):void");
    }

    public RotativeLoanFeedbackActivity() {
        final RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(RotativeLoanFeedbackViewModel.class), rotativeLoanFeedbackActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity$special$$inlined$appViewModel$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 67;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = rotativeLoanFeedbackActivity.getVmFactory();
                int i4 = IsEnabledMessageCompanion + 7;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = IsEnabledMessage + 59;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
    }

    static {
        ToggleMessageCompanion = 0;
        ColorUtilsCompanion();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotativeLoanFeedbackActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = Messages_gKt + 103;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private final RotativeLoanFeedbackViewModel IsEnabledMessageCompanion() {
        ViewModelDelegate viewModelDelegate;
        RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.ColorUtilsCompanion;
            rotativeLoanFeedbackActivity = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            viewModelDelegate = this.ColorUtilsCompanion;
            rotativeLoanFeedbackActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        RotativeLoanFeedbackViewModel rotativeLoanFeedbackViewModel = (RotativeLoanFeedbackViewModel) viewModelDelegate.FlutterError(rotativeLoanFeedbackActivity, kProperty);
        int i3 = WakelockPlusApiCompanion + 17;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanFeedbackViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            super.onResume();
            RotativeLoanFeedbackViewModel rotativeLoanFeedbackViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "");
            rotativeLoanFeedbackViewModelIsEnabledMessageCompanion.FlutterError(simpleName);
            int i3 = 26 / 0;
            return;
        }
        super.onResume();
        RotativeLoanFeedbackViewModel rotativeLoanFeedbackViewModelIsEnabledMessageCompanion2 = IsEnabledMessageCompanion();
        String simpleName2 = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "");
        rotativeLoanFeedbackViewModelIsEnabledMessageCompanion2.FlutterError(simpleName2);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity = (RotativeLoanFeedbackActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        rotativeLoanFeedbackActivity.finishAffinity();
        int i4 = WakelockPlusApi + 19;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        ActivityRotativeLoanPaymentFeedbackBinding activityRotativeLoanPaymentFeedbackBindingFlutterError = ActivityRotativeLoanPaymentFeedbackBinding.FlutterError(getLayoutInflater());
        this.FlutterError = activityRotativeLoanPaymentFeedbackBindingFlutterError;
        if (activityRotativeLoanPaymentFeedbackBindingFlutterError == null) {
            int i2 = WakelockPlusApi + 7;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApiCompanion + 123;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            activityRotativeLoanPaymentFeedbackBindingFlutterError = null;
        }
        setContentView(activityRotativeLoanPaymentFeedbackBindingFlutterError.ColorUtilsCompanion());
        IsEnabledMessage();
        ColorUtilsCompanion(RxAppBarLayout.ColorUtilsCompanion(), RIPEMD160.KeyGenerator.IsEnabledMessage(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this}, 1299780016, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_prompt_message).substring(0, 4).length() + 1660526551, -1299780014);
        ColorUtilsCompanion(RxAppBarLayout.ColorUtilsCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 906685222, RIPEMD160.KeyGenerator.IsEnabledMessage(), new Object[]{this}, -1516203466, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_completed).substring(0, 11).codePointAt(0) - 86757609, 1516203469);
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        ActivityRotativeLoanPaymentFeedbackBinding activityRotativeLoanPaymentFeedbackBinding = this.FlutterError;
        if (activityRotativeLoanPaymentFeedbackBinding == null) {
            int i2 = WakelockPlusApiCompanion + 61;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 24 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            int i4 = WakelockPlusApi + 63;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            activityRotativeLoanPaymentFeedbackBinding = null;
        }
        SomaToolbar somaToolbar = activityRotativeLoanPaymentFeedbackBinding.ColorUtils;
        somaToolbar.setTitle("");
        setSupportActionBar(somaToolbar);
        somaToolbar.setBackEnabled(this, true, ContextCompat.getDrawable(this, br.com.xpinc.credit.rotativeloan.R.drawable.IsEnabledMessage));
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 123;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    RotativeLoanFeedbackActivity.FlutterError(this.IsEnabledMessageCompanion, view);
                    int i8 = 20 / 0;
                } else {
                    RotativeLoanFeedbackActivity.FlutterError(this.IsEnabledMessageCompanion, view);
                }
                int i9 = IsEnabledMessage + 99;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
            }
        });
    }

    private static final void FlutterError(RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanFeedbackActivity, "");
            rotativeLoanFeedbackActivity.finishAffinity();
            int i3 = 3 / 0;
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanFeedbackActivity, "");
            rotativeLoanFeedbackActivity.finishAffinity();
        }
        int i4 = WakelockPlusApiCompanion + 91;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity = (RotativeLoanFeedbackActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            rotativeLoanFeedbackActivity.getIntent().getFlags();
            obj.hashCode();
            throw null;
        }
        if (rotativeLoanFeedbackActivity.getIntent().getFlags() == 33554432) {
            rotativeLoanFeedbackActivity.setResult(-1);
            int i3 = WakelockPlusApi + 11;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        return null;
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity, RotativeLoanFeedbackViewState rotativeLoanFeedbackViewState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanFeedbackActivity, "");
        int i2 = 0;
        if (rotativeLoanFeedbackViewState.Messages_gKt()) {
            int i3 = WakelockPlusApiCompanion + 31;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.checkNotNull(rotativeLoanFeedbackViewState);
            rotativeLoanFeedbackActivity.IsEnabledMessageCompanion(rotativeLoanFeedbackViewState);
        } else if (!(!rotativeLoanFeedbackViewState.IsEnabledMessage())) {
            rotativeLoanFeedbackActivity.FlutterError((NetworkErrorType) RotativeLoanFeedbackViewState.IsEnabledMessageCompanion(ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), 2131520334, ParametersKt.IsEnabledMessage(), new Object[]{rotativeLoanFeedbackViewState}, -2131520334));
        }
        ActivityRotativeLoanPaymentFeedbackBinding activityRotativeLoanPaymentFeedbackBinding = rotativeLoanFeedbackActivity.FlutterError;
        ActivityRotativeLoanPaymentFeedbackBinding activityRotativeLoanPaymentFeedbackBinding2 = null;
        if (activityRotativeLoanPaymentFeedbackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentFeedbackBinding = null;
        }
        ConstraintLayout constraintLayout = activityRotativeLoanPaymentFeedbackBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        constraintLayout.setVisibility(rotativeLoanFeedbackViewState.Messages_gKt() ? 0 : 8);
        ActivityRotativeLoanPaymentFeedbackBinding activityRotativeLoanPaymentFeedbackBinding3 = rotativeLoanFeedbackActivity.FlutterError;
        if (activityRotativeLoanPaymentFeedbackBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanPaymentFeedbackBinding2 = activityRotativeLoanPaymentFeedbackBinding3;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanPaymentFeedbackBinding2.IsEnabledMessageCompanion.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        ConstraintLayout constraintLayout2 = constraintLayoutColorUtilsCompanion;
        if (!rotativeLoanFeedbackViewState.IsEnabledMessage()) {
            int i5 = WakelockPlusApi + 51;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            i2 = 8;
        }
        constraintLayout2.setVisibility(i2);
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion(RotativeLoanFeedbackViewState p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 7;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ActivityRotativeLoanPaymentFeedbackBinding activityRotativeLoanPaymentFeedbackBinding = this.FlutterError;
        if (activityRotativeLoanPaymentFeedbackBinding == null) {
            int i5 = i2 + 61;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = 58 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityRotativeLoanPaymentFeedbackBinding = null;
        }
        activityRotativeLoanPaymentFeedbackBinding.FlutterError.setViewObject(new SomaFeedbackVO(p0.ColorUtilsCompanion(), p0.ColorUtils(), Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(this, p0.IsEnabledMessageCompanion())), null, 8, null));
        activityRotativeLoanPaymentFeedbackBinding.ColorUtilsCompanion.setText(getString(br.com.xpinc.credit.rotativeloan.R.string.ColorUtilsCompanion));
        activityRotativeLoanPaymentFeedbackBinding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 107;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                RotativeLoanFeedbackActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, view);
                if (i9 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i7 = WakelockPlusApiCompanion + 19;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
    }

    private static final void IsEnabledMessage(RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanFeedbackActivity, "");
        rotativeLoanFeedbackActivity.IsEnabledMessageCompanion().IsEnabledMessage();
        rotativeLoanFeedbackActivity.finishAffinity();
        int i4 = WakelockPlusApi + 79;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void FlutterError(NetworkErrorType p0) {
        int i = 2 % 2;
        ActivityRotativeLoanPaymentFeedbackBinding activityRotativeLoanPaymentFeedbackBinding = this.FlutterError;
        if (activityRotativeLoanPaymentFeedbackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = WakelockPlusApiCompanion + 97;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 / 5;
            }
            activityRotativeLoanPaymentFeedbackBinding = null;
        }
        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = activityRotativeLoanPaymentFeedbackBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(creditNetworkCommonErrorViewBinding, "");
        ErrorViewExtKt.ColorUtilsCompanion(creditNetworkCommonErrorViewBinding, p0, new RotativeLoanFeedbackActivity$setupError$1(IsEnabledMessageCompanion()));
        int i4 = WakelockPlusApiCompanion + 117;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackActivity$Companion_;", "", "<init>", "()V", "Landroid/app/Activity;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "p1", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/app/Activity;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static Intent IsEnabledMessageCompanion(Activity p0, RotativeLoanFeedbackVO p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) RotativeLoanFeedbackActivity.class).putExtra("feedbackParam", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = FlutterError + 33;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(byte b, char[] cArr, int i, Object[] objArr) throws Throwable {
        int i2;
        Object obj;
        long j;
        int i3 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0 wakelockPlusApiCompanionExternalSyntheticLambda0 = new WakelockPlusApiCompanionExternalSyntheticLambda0();
        char[] cArr2 = IsEnabledMessage;
        int i4 = 64823;
        int i5 = 115803413;
        Object obj2 = null;
        int i6 = 8;
        if (cArr2 != null) {
            int i7 = $10 + 51;
            $11 = i7 % 128;
            int i8 = i7 % 2;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i9 = 0;
            while (i9 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i9])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(i5);
                    if (objColorUtils == null) {
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getWindowTouchSlop() >> i6) + i4), 1221 - Color.alpha(0), KeyEvent.normalizeMetaState(0) + 26, -44787503, false, $$e(b2, b3, b3), new Class[]{Integer.TYPE});
                    }
                    cArr3[i9] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i9++;
                    i4 = 64823;
                    i5 = 115803413;
                    i6 = 8;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        Object[] objArr3 = {Integer.valueOf(FlutterError)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(115803413);
        long j2 = 0;
        if (objColorUtils2 == null) {
            byte b4 = (byte) 0;
            byte b5 = b4;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (64823 - View.getDefaultSize(0, 0)), (ViewConfiguration.getPressedStateDuration() >> 16) + 1221, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 25, -44787503, false, $$e(b4, b5, b5), new Class[]{Integer.TYPE});
        }
        char cCharValue = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b);
        } else {
            i2 = i;
        }
        if (i2 > 1) {
            wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion < i2) {
                wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion];
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1];
                if (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError == wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage) {
                    cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError - b);
                    cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage - b);
                    j = j2;
                    obj = obj2;
                } else {
                    try {
                        Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(870301042);
                        if (objColorUtils3 == null) {
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.green(0), 132 - KeyEvent.normalizeMetaState(0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 23, -932437834, false, "v", new Class[]{Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class});
                        }
                        if (((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue() == wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion) {
                            Object[] objArr5 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                            Object objColorUtils4 = ICustomTabsService.ColorUtils(-884257853);
                            if (objColorUtils4 == null) {
                                j = 0;
                                byte b6 = (byte) 0;
                                byte b7 = b6;
                                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf("", "", 0) + 19931), (ViewConfiguration.getEdgeSlop() >> 16) + 400, 31 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 821614087, false, $$e(b6, b7, (byte) (b7 + 1)), new Class[]{Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Integer.TYPE, Object.class});
                            } else {
                                j = 0;
                            }
                            obj = null;
                            int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                            int i10 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[iIntValue];
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i10];
                        } else {
                            obj = null;
                            j = 0;
                            if (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion == wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                                int i11 = $11 + 103;
                                $10 = i11 % 128;
                                int i12 = i11 % 2;
                                wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion + cCharValue) - 1) % cCharValue;
                                wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion + cCharValue) - 1) % cCharValue;
                                int i13 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                                int i14 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[i13];
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i14];
                            } else {
                                int i15 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                                int i16 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[i15];
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i16];
                            }
                        }
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 == null) {
                            throw th2;
                        }
                        throw cause2;
                    }
                }
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion += 2;
                obj2 = obj;
                j2 = j;
            }
        }
        for (int i17 = 0; i17 < i; i17++) {
            int i18 = $11 + 57;
            $10 = i18 % 128;
            int i19 = i18 % 2;
            cArr4[i17] = (char) (cArr4[i17] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMyTid = 872 - (Process.myTid() >> 22);
            int i2 = 36 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
            byte[] bArr = $$a;
            byte b = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, (byte) (-bArr[34]), b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, iMyTid, i2, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.generic_error_user_canceled).substring(0, 3).length() + 90), new char[]{'\r', 11, 1, 24, '\r', 3, 0, 2, '\t', 6, 2, 4, 0, 7, 18, 16, '\b', '\f', 5, '\t', '\f', 24}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_text_field).substring(1, 9).length() + 14, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_hour_selection).substring(0, 5).codePointAt(1) - 80), new char[]{19, 5, '\n', 22, '\n', 20, 1, 14, 17, '\n', 7, 19, 22, '\b', 13844}, 15 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            int i3 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
            int touchSlop = 35 - (ViewConfiguration.getTouchSlop() >> 8);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr2[23]), bArr2[22], (byte) (-bArr2[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, i3, touchSlop, -1719256914, false, (String) objArr5[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr6 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 50), new char[]{22, 14, 7, 11, 4, 6, '\r', 11, 16, 3, 4, 3, 7, 15, 17, 5}, 15 - Process.getGidForName(""), objArr6);
            Class<?> cls2 = Class.forName((String) objArr6[0]);
            Object[] objArr7 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_scroll_to_previous_month).substring(6, 8).codePointAt(0) + 78), new char[]{24, 3, 20, 15, 18, 22, 22, 7, 17, 11, '\t', 15, 18, '\r', 0, 19}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2, objArr7);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr7[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr8 = {1285290270};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ImageFormat.getBitsPerPixel(0) + 1), 1188 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 33 - (ViewConfiguration.getWindowTouchSlop() >> 8), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr9 = {Integer.valueOf(iIntValue), 0, -796646200, ((Constructor) objColorUtils3).newInstance(objArr8), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    int iIndexOf = TextUtils.indexOf("", "") + 872;
                    int gidForName = 34 - Process.getGidForName("");
                    byte[] bArr3 = $$a;
                    Object[] objArr10 = new Object[1];
                    a(bArr3[24], bArr3[15], bArr3[8], objArr10);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (AndroidCharacter.getMirror('0') - '0'), iIndexOf, gidForName, -905420359, false, (String) objArr10[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getTapTimeout() >> 16), 1091 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 52 - TextUtils.getOffsetAfter("", 0)), Boolean.TYPE});
                }
                Object[] objArr11 = (Object[]) ((Method) objColorUtils4).invoke(null, objArr9);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    char touchSlop2 = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    int i4 = 873 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    int deadChar = KeyEvent.getDeadChar(0, 0) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[24], bArr4[15], bArr4[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop2, i4, deadChar, 1224434860, false, (String) objArr12[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr11);
                try {
                    Object[] objArr13 = new Object[1];
                    b((byte) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 93), new char[]{'\r', 11, 1, 24, '\r', 3, 0, 2, '\t', 6, 2, 4, 0, 7, 18, 16, '\b', '\f', 5, '\t', '\f', 24}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_selection).substring(0, 5).codePointAt(1) - 79, objArr13);
                    Class<?> cls3 = Class.forName((String) objArr13[0]);
                    Object[] objArr14 = new Object[1];
                    b((byte) (Color.rgb(0, 0, 0) + 16777237), new char[]{19, 5, '\n', 22, '\n', 20, 1, 14, 17, '\n', 7, 19, 22, '\b', 13844}, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 15, objArr14);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr14[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char scrollBarFadeDuration2 = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 872;
                        int iBlue = Color.blue(0) + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr15 = new Object[1];
                        a((byte) (-bArr5[23]), bArr5[22], (byte) (-bArr5[18]), objArr15);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration2, packedPositionGroup, iBlue, -1719256914, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        int packedPositionGroup2 = 872 - ExpandableListView.getPackedPositionGroup(0L);
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 35;
                        byte[] bArr6 = $$a;
                        byte b2 = bArr6[15];
                        Object[] objArr16 = new Object[1];
                        a(b2, (byte) (-bArr6[34]), b2, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), packedPositionGroup2, iNormalizeMetaState, 573025130, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
                    objArr = objArr11;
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
        } else {
            int i5 = WakelockPlusApi + 57;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0));
                int offsetBefore = 872 - TextUtils.getOffsetBefore("", 0);
                int touchSlop3 = (ViewConfiguration.getTouchSlop() >> 8) + 35;
                byte[] bArr7 = $$a;
                Object[] objArr17 = new Object[1];
                a(bArr7[24], bArr7[15], bArr7[8], objArr17);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, offsetBefore, touchSlop3, 1224434860, false, (String) objArr17[0], null);
            }
            Object[] objArr18 = (Object[]) ((Field) objColorUtils8).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr18[2])[0];
            int i8 = ((int[]) objArr18[3])[0];
            String[] strArr = (String[]) objArr18[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i9 = (((-1376438745) + (((~(iIdentityHashCode | 1020901712)) | 134688820) * 191)) + (((~((~iIdentityHashCode) | 1020901712)) | 393252) * 191)) - 796646200;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
        }
        int i12 = ((int[]) objArr[3])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 == i12) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i14 = ((int[]) objArr[0])[0];
            int i15 = ((int[]) objArr[2])[0];
            int i16 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i17 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().widthPixels;
            int i18 = i14 + 152284050 + (((-983433323) | i17) * (-381)) + (((~((~i17) | 86108309)) | (-983492731)) * 381) + 1025940930;
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr19[0])[0] = i20 ^ (i20 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i21 = WakelockPlusApiCompanion + 41;
            WakelockPlusApi = i21 % 128;
            if (i21 % 2 == 0) {
                int i22 = 3 / 2;
            }
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        Toast.makeText((Context) null, i13 / (((i13 - 1) * i13) % 2), 0).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i23 = ((int[]) objArr[0])[0];
        int i24 = ((int[]) objArr[2])[0];
        int i25 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i26 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 521495192;
        int i27 = i23 + 152897372 + (((~((~i26) | (-33562677))) | (~(598796284 | i26))) * (-302)) + ((~((-33562677) | i26)) * SpaySdk.ERROR_SPAY_FMM_LOCK) + (((~(i26 | 565233608)) | 8439360) * 302);
        int i28 = (i27 << 13) ^ i27;
        int i29 = i28 ^ (i28 >>> 17);
        ((int[]) objArr20[0])[0] = i29 ^ (i29 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity = (RotativeLoanFeedbackActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(rotativeLoanFeedbackActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 97;
            WakelockPlusApiCompanion = i4 % 128;
            Object obj = null;
            if (i4 % 2 == 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static void ColorUtilsCompanion() {
        IsEnabledMessage = new char[]{25787, 20750, 20825, 20851, 20804, 20819, 20822, 20813, 20815, 20812, 20814, 20850, 20801, 20835, 20803, 20805, 20840, 20820, 20807, 20808, 20816, 20818, 20811, 20809, 20810};
        FlutterError = (char) 25791;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApiCompanion + 11;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int iIsEnabledMessage = RIPEMD160.KeyGenerator.IsEnabledMessage();
        ColorUtilsCompanion(RxAppBarLayout.ColorUtilsCompanion(), RIPEMD160.KeyGenerator.IsEnabledMessage(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this}, 253720833, iIsEnabledMessage, -253720833);
    }

    private final void ColorUtils() {
        int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_prompt_message).substring(0, 4).length() + 1660526551;
        ColorUtilsCompanion(RxAppBarLayout.ColorUtilsCompanion(), RIPEMD160.KeyGenerator.IsEnabledMessage(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this}, 1299780016, length, -1299780014);
    }

    private final void FlutterError() {
        int iCodePointAt = (-86757609) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_completed).substring(0, 11).codePointAt(0);
        ColorUtilsCompanion(RxAppBarLayout.ColorUtilsCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 906685222, RIPEMD160.KeyGenerator.IsEnabledMessage(), new Object[]{this}, -1516203466, iCodePointAt, 1516203469);
    }

    private static /* synthetic */ void ColorUtilsCompanion(RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity, View view) {
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ColorUtilsCompanion(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{rotativeLoanFeedbackActivity, view}, 988797288, iColorUtilsCompanion, -988797287);
    }

    private static /* synthetic */ void ColorUtils(RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(rotativeLoanFeedbackActivity);
                Callback.onClick_exit();
                int i4 = 44 / 0;
            } else {
                IsEnabledMessage(rotativeLoanFeedbackActivity);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void FlutterError(RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ColorUtilsCompanion(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{rotativeLoanFeedbackActivity, view}, 988797288, iColorUtilsCompanion, -988797287);
        int i4 = WakelockPlusApi + 65;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(rotativeLoanFeedbackActivity, view);
        int i4 = WakelockPlusApiCompanion + 91;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 14 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity, RotativeLoanFeedbackViewState rotativeLoanFeedbackViewState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanFeedbackActivity, rotativeLoanFeedbackViewState);
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 101;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtilsCompanion;
    }
}
