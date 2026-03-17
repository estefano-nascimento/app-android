package br.com.xpinc.credit.rotativeloan.presentation.payment.resume;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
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
import androidx.fragment.app.FragmentManager;
import br.com.rico.mobile.R;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.network.ext.ErrorViewExtKt;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentResumeBinding;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanPaymentResumeItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentResumeModel;
import br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewAction;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.adapter.RotativeLoanResumeAdapter;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.transactionauth.otp.OtpDialog;
import br.com.xpinc.termspolicy.core.TermsPolicyCore$$ExternalSyntheticLambda5;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.measurement.internal.zzga;
import com.google.common.base.Ascii;
import com.xpinc.soma.buttons.SomaLoadingButton;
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
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u000b\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\n\u0010\u0014J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003R\u0016\u0010\r\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u001b\u0010\u0013\u001a\u00020\u00178CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0010\u0010\u0019"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "", "onResume", "Landroid/os/Bundle;", "p0", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewAction;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewAction;)V", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewState;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewState;)V", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "FlutterError", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanPaymentResumeBinding;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanPaymentResumeBinding;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentResumeActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtils;
    private static char[] FlutterError;
    private static int IsEnabledMessageCompanion;
    private static boolean Messages_gKt;
    private static boolean ToggleMessage;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ActivityRotativeLoanPaymentResumeBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate FlutterError;
    private static final byte[] $$c = {36, -45, -118, 119};
    private static final int $$d = 37;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {96, 93, 69, 125, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 43;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanion = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r7, int r8, byte r9) {
        /*
            int r7 = r7 * 2
            int r7 = 3 - r7
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity.$$c
            int r8 = r8 * 3
            int r8 = r8 + 117
            int r9 = r9 * 3
            int r9 = 1 - r9
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L17
            r8 = r7
            r3 = r9
            r4 = r2
            goto L2d
        L17:
            r3 = r2
        L18:
            int r7 = r7 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L27
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L27:
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r6
        L2d:
            int r7 = r7 + r3
            r3 = r4
            r6 = r8
            r8 = r7
            r7 = r6
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity.$$e(byte, int, byte):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i4);
        int i9 = (~(i7 | (~i4) | i3)) | (~(i3 | i2 | i4));
        int i10 = ~i3;
        int i11 = (~(i4 | i2)) | (~(i10 | i4)) | (~(i10 | i2));
        int i12 = i3 + i2 + i + (1698977638 * i6) + (1466394737 * i5);
        int i13 = i12 * i12;
        int i14 = (((-1250291696) * i3) - 490274816) + ((-1116082190) * i2) + (i8 * (-67104753)) + ((-67104753) * i9) + (67104753 * i11) + ((-1183186944) * i) + (1553727488 * i6) + (1859780608 * i5) + (925827072 * i13);
        int i15 = ((i3 * (-1787956080)) - 1478154965) + (i2 * (-1787955198)) + (i8 * (-441)) + (i9 * (-441)) + (i11 * 441) + (i * (-1787955639)) + (i6 * 552005654) + (i5 * (-2013897159)) + (i13 * (-429457408));
        int i16 = i14 + (i15 * i15 * (-402587648));
        if (i16 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i16 == 2) {
            return ColorUtils(objArr);
        }
        if (i16 == 3) {
            return IsEnabledMessage(objArr);
        }
        if (i16 == 4) {
            return IsEnabledMessageCompanion(objArr);
        }
        RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity = (RotativeLoanPaymentResumeActivity) objArr[0];
        RotativeLoanPaymentResumeViewAction rotativeLoanPaymentResumeViewAction = (RotativeLoanPaymentResumeViewAction) objArr[1];
        int i17 = 2 % 2;
        int i18 = WakelockPlusApiCompanion + 55;
        ToggleMessageCompanion = i18 % 128;
        int i19 = i18 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeActivity, "");
        Intrinsics.checkNotNull(rotativeLoanPaymentResumeViewAction);
        rotativeLoanPaymentResumeActivity.IsEnabledMessage(rotativeLoanPaymentResumeViewAction);
        Unit unit = Unit.INSTANCE;
        int i20 = ToggleMessageCompanion + 79;
        WakelockPlusApiCompanion = i20 % 128;
        int i21 = i20 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity.$$a
            int r6 = r6 * 3
            int r6 = r6 + 67
            int r1 = 25 - r7
            int r8 = r8 * 3
            int r8 = 37 - r8
            byte[] r1 = new byte[r1]
            int r7 = 24 - r7
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r8
            r4 = r2
            goto L2d
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2d:
            int r6 = -r6
            int r6 = r6 + r8
            int r8 = r3 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity.a(int, byte, byte, java.lang.Object[]):void");
    }

    public RotativeLoanPaymentResumeActivity() {
        final RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(RotativeLoanPaymentResumeViewModel.class), rotativeLoanPaymentResumeActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = FlutterError + 83;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = rotativeLoanPaymentResumeActivity.getVmFactory();
                int i4 = FlutterError + 79;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return vmFactory;
                }
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 43;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                if (i3 != 0) {
                    int i4 = 3 / 0;
                }
                return daggerViewModelFactoryFlutterError;
            }
        });
    }

    public static final /* synthetic */ void ColorUtils(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        rotativeLoanPaymentResumeActivity.FlutterError();
        int i4 = WakelockPlusApiCompanion + 9;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        WakelockPlusApi = 0;
        IsEnabledMessage();
        ColorUtils = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotativeLoanPaymentResumeActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewModel;", 0))};
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity = (RotativeLoanPaymentResumeActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel = (RotativeLoanPaymentResumeViewModel) rotativeLoanPaymentResumeActivity.FlutterError.FlutterError(rotativeLoanPaymentResumeActivity, ColorUtils[0]);
        int i4 = ToggleMessageCompanion + 85;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentResumeViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel = (RotativeLoanPaymentResumeViewModel) ColorUtilsCompanion(new Object[]{this}, TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils(), 1606413105, -1606413104, zzga.ColorUtils(), TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils(), zzga.ColorUtils());
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "");
        rotativeLoanPaymentResumeViewModel.ColorUtils(simpleName);
        int i4 = ToggleMessageCompanion + 15;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBindingColorUtilsCompanion = ActivityRotativeLoanPaymentResumeBinding.ColorUtilsCompanion(getLayoutInflater());
        this.IsEnabledMessage = activityRotativeLoanPaymentResumeBindingColorUtilsCompanion;
        if (activityRotativeLoanPaymentResumeBindingColorUtilsCompanion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentResumeBindingColorUtilsCompanion = null;
        }
        setContentView(activityRotativeLoanPaymentResumeBindingColorUtilsCompanion.ColorUtilsCompanion());
        ColorUtilsCompanion(new Object[]{this}, zzga.ColorUtils(), 2032576467, -2032576465, 1317871084 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_no_selection_description).substring(0, 1).codePointAt(0) - 1828402630, TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils());
        ColorUtils();
        int i4 = WakelockPlusApiCompanion + 61;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity = (RotativeLoanPaymentResumeActivity) objArr[0];
        int i = 2 % 2;
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding = rotativeLoanPaymentResumeActivity.IsEnabledMessage;
        if (activityRotativeLoanPaymentResumeBinding == null) {
            int i2 = WakelockPlusApiCompanion + 65;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessageCompanion + 101;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 3 % 4;
            }
            activityRotativeLoanPaymentResumeBinding = null;
        }
        SomaToolbar somaToolbar = activityRotativeLoanPaymentResumeBinding.ToggleMessageCompanion;
        somaToolbar.setTitle("");
        rotativeLoanPaymentResumeActivity.setSupportActionBar(somaToolbar);
        somaToolbar.setBackEnabled(rotativeLoanPaymentResumeActivity, true, ContextCompat.getDrawable(rotativeLoanPaymentResumeActivity, br.com.xpinc.credit.rotativeloan.R.drawable.IsEnabledMessage));
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 33;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                RotativeLoanPaymentResumeActivity.ColorUtilsCompanion(this.ColorUtilsCompanion, view);
                if (i8 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        return null;
    }

    private static final void IsEnabledMessageCompanion(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeActivity, "");
            rotativeLoanPaymentResumeActivity.onBackPressed();
            int i3 = 5 / 0;
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeActivity, "");
            rotativeLoanPaymentResumeActivity.onBackPressed();
        }
        int i4 = WakelockPlusApiCompanion + 21;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel = (RotativeLoanPaymentResumeViewModel) ColorUtilsCompanion(new Object[]{this}, TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils(), 1606413105, -1606413104, zzga.ColorUtils(), TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils(), zzga.ColorUtils());
        RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity = this;
        rotativeLoanPaymentResumeViewModel.FlutterError().observe(rotativeLoanPaymentResumeActivity, new RotativeLoanPaymentResumeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 73;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity2 = this.ColorUtils;
                RotativeLoanPaymentResumeViewAction rotativeLoanPaymentResumeViewAction = (RotativeLoanPaymentResumeViewAction) obj;
                if (i4 == 0) {
                    return RotativeLoanPaymentResumeActivity.IsEnabledMessageCompanion(rotativeLoanPaymentResumeActivity2, rotativeLoanPaymentResumeViewAction);
                }
                RotativeLoanPaymentResumeActivity.IsEnabledMessageCompanion(rotativeLoanPaymentResumeActivity2, rotativeLoanPaymentResumeViewAction);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        rotativeLoanPaymentResumeViewModel.ColorUtilsCompanion().observe(rotativeLoanPaymentResumeActivity, new RotativeLoanPaymentResumeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 57;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    RotativeLoanPaymentResumeActivity.ColorUtilsCompanion(this.FlutterError, (RotativeLoanPaymentResumeViewState) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = RotativeLoanPaymentResumeActivity.ColorUtilsCompanion(this.FlutterError, (RotativeLoanPaymentResumeViewState) obj);
                int i4 = ColorUtils + 37;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 67;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity, RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeActivity, "");
            Intrinsics.checkNotNull(rotativeLoanPaymentResumeViewState);
            rotativeLoanPaymentResumeActivity.IsEnabledMessageCompanion(rotativeLoanPaymentResumeViewState);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeActivity, "");
        Intrinsics.checkNotNull(rotativeLoanPaymentResumeViewState);
        rotativeLoanPaymentResumeActivity.IsEnabledMessageCompanion(rotativeLoanPaymentResumeViewState);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanion + 21;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void IsEnabledMessage(RotativeLoanPaymentResumeViewAction p0) {
        int i = 2 % 2;
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding = null;
        if (p0 instanceof RotativeLoanPaymentResumeViewAction.FeedbackSuccess) {
            int i2 = ToggleMessageCompanion + 25;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                RotativeLoanFeedbackActivity.Companion companion = RotativeLoanFeedbackActivity.INSTANCE;
                startActivity(RotativeLoanFeedbackActivity.Companion.IsEnabledMessageCompanion(this, ((RotativeLoanPaymentResumeViewAction.FeedbackSuccess) p0).IsEnabledMessage()));
                return;
            } else {
                RotativeLoanFeedbackActivity.Companion companion2 = RotativeLoanFeedbackActivity.INSTANCE;
                startActivity(RotativeLoanFeedbackActivity.Companion.IsEnabledMessageCompanion(this, ((RotativeLoanPaymentResumeViewAction.FeedbackSuccess) p0).IsEnabledMessage()));
                throw null;
            }
        }
        if (!(p0 instanceof RotativeLoanPaymentResumeViewAction.FeedbackError)) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = WakelockPlusApiCompanion + 95;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding2 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentResumeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentResumeBinding2 = null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanPaymentResumeBinding2.IsEnabledMessage.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        constraintLayoutColorUtilsCompanion.setVisibility(0);
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding3 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentResumeBinding3 == null) {
            int i5 = WakelockPlusApiCompanion + 89;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentResumeBinding3 = null;
        }
        NestedScrollView nestedScrollView = activityRotativeLoanPaymentResumeBinding3.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "");
        nestedScrollView.setVisibility(8);
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding4 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentResumeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanPaymentResumeBinding = activityRotativeLoanPaymentResumeBinding4;
        }
        SomaLoadingButton somaLoadingButton = activityRotativeLoanPaymentResumeBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        somaLoadingButton.setVisibility(8);
        ColorUtilsCompanion(((RotativeLoanPaymentResumeViewAction.FeedbackError) p0).IsEnabledMessageCompanion());
        int i6 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity = (RotativeLoanPaymentResumeActivity) objArr[0];
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewState = (RotativeLoanPaymentResumeViewState) objArr[1];
        int i = 2 % 2;
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding = rotativeLoanPaymentResumeActivity.IsEnabledMessage;
        if (activityRotativeLoanPaymentResumeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentResumeBinding = null;
        }
        activityRotativeLoanPaymentResumeBinding.ToggleMessageCompanion.setTitle(StyleTextExtensionKt.IsEnabledMessage(rotativeLoanPaymentResumeViewState.ColorUtilsCompanion(), new Style[0]));
        SomaTextView somaTextView = activityRotativeLoanPaymentResumeBinding.Messages_gKt;
        somaTextView.setText(StyleTextExtensionKt.IsEnabledMessage(rotativeLoanPaymentResumeViewState.FlutterError(), new Style[0]));
        Intrinsics.checkNotNull(somaTextView);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, true, false, null, 6);
        Iterator<T> it = rotativeLoanPaymentResumeViewState.ColorUtils().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = WakelockPlusApiCompanion + 67;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                it.next();
                throw null;
            }
            Object next = it.next();
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RotativeLoanPaymentResumeModel.Detail detail = (RotativeLoanPaymentResumeModel.Detail) next;
            ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding2 = rotativeLoanPaymentResumeActivity.IsEnabledMessage;
            if (activityRotativeLoanPaymentResumeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = ToggleMessageCompanion + 97;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                activityRotativeLoanPaymentResumeBinding2 = null;
            }
            RotativeLoanPaymentResumeItemBinding rotativeLoanPaymentResumeItemBindingColorUtilsCompanion = RotativeLoanPaymentResumeItemBinding.ColorUtilsCompanion(LayoutInflater.from(activityRotativeLoanPaymentResumeBinding2.ColorUtilsCompanion().getContext()));
            Intrinsics.checkNotNullExpressionValue(rotativeLoanPaymentResumeItemBindingColorUtilsCompanion, "");
            RotativeLoanResumeAdapter rotativeLoanResumeAdapter = new RotativeLoanResumeAdapter();
            SomaTextView somaTextView2 = rotativeLoanPaymentResumeItemBindingColorUtilsCompanion.IsEnabledMessage;
            somaTextView2.setText(StyleTextExtensionKt.IsEnabledMessage(detail.getTitle(), new Style[0]));
            Intrinsics.checkNotNull(somaTextView2);
            AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView2, true, false, null, 6);
            rotativeLoanPaymentResumeItemBindingColorUtilsCompanion.ColorUtilsCompanion.setAdapter(rotativeLoanResumeAdapter);
            View view = rotativeLoanPaymentResumeItemBindingColorUtilsCompanion.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(view, "");
            view.setVisibility(i2 != CollectionsKt.getLastIndex(rotativeLoanPaymentResumeViewState.ColorUtils()) ? 0 : 8);
            rotativeLoanResumeAdapter.ColorUtils.IsEnabledMessage((List<T>) detail.getDataList());
            ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding3 = rotativeLoanPaymentResumeActivity.IsEnabledMessage;
            if (activityRotativeLoanPaymentResumeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityRotativeLoanPaymentResumeBinding3 = null;
            }
            activityRotativeLoanPaymentResumeBinding3.IsEnabledMessageCompanion.addView(rotativeLoanPaymentResumeItemBindingColorUtilsCompanion.IsEnabledMessageCompanion());
            i2++;
            int i6 = ToggleMessageCompanion + 69;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding4 = rotativeLoanPaymentResumeActivity.IsEnabledMessage;
        if (activityRotativeLoanPaymentResumeBinding4 == null) {
            int i8 = WakelockPlusApiCompanion + 25;
            ToggleMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i9 == 0) {
                int i10 = 8 / 0;
            }
            activityRotativeLoanPaymentResumeBinding4 = null;
        }
        activityRotativeLoanPaymentResumeBinding4.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i11 = 2 % 2;
                int i12 = IsEnabledMessageCompanion + 113;
                ColorUtilsCompanion = i12 % 128;
                int i13 = i12 % 2;
                RotativeLoanPaymentResumeActivity.FlutterError(this.FlutterError, view2);
                if (i13 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        return null;
    }

    private static final void FlutterError(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeActivity, "");
            rotativeLoanPaymentResumeActivity.FlutterError();
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeActivity, "");
            rotativeLoanPaymentResumeActivity.FlutterError();
            int i3 = 12 / 0;
        }
    }

    private final void FlutterError(NetworkErrorType p0) {
        int i = 2 % 2;
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentResumeBinding == null) {
            int i2 = WakelockPlusApiCompanion + 7;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                int i4 = 63 / 0;
            }
            activityRotativeLoanPaymentResumeBinding = null;
        }
        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = activityRotativeLoanPaymentResumeBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(creditNetworkCommonErrorViewBinding, "");
        ErrorViewExtKt.ColorUtilsCompanion(creditNetworkCommonErrorViewBinding, p0, new RotativeLoanPaymentResumeActivity$handleError$1(IsEnabledMessageCompanion()));
        int i5 = WakelockPlusApiCompanion + 125;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(br.com.xpinc.credit.network.model.NetworkErrorType r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity.WakelockPlusApiCompanion
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L19
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentResumeBinding r1 = r4.IsEnabledMessage
            r3 = 28
            int r3 = r3 / 0
            if (r1 != 0) goto L2a
            goto L1d
        L19:
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentResumeBinding r1 = r4.IsEnabledMessage
            if (r1 != 0) goto L2a
        L1d:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity.WakelockPlusApiCompanion
            int r1 = r1 + 75
            int r3 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity.ToggleMessageCompanion = r3
            int r1 = r1 % r0
            r1 = 0
        L2a:
            br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding r0 = r1.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity$handleFeedbackError$1 r1 = new br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity$handleFeedbackError$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            br.com.xpinc.credit.network.ext.ErrorViewExtKt.ColorUtilsCompanion(r0, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity.ColorUtilsCompanion(br.com.xpinc.credit.network.model.NetworkErrorType):void");
    }

    private final void FlutterError() {
        int i = 2 % 2;
        OtpDialog otpDialog = new OtpDialog(this, 0L, 2, null);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        Object[] objArr = {otpDialog, supportFragmentManager, new RotativeLoanPaymentResumeActivity$startOtpDialog$1(IsEnabledMessageCompanion())};
        int iColorUtils = ErrorTypeConstructor.ColorUtils();
        OtpDialog.ColorUtils(740591608, -740591608, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), objArr, ErrorTypeConstructor.ColorUtils(), iColorUtils);
        int i2 = ToggleMessageCompanion + 89;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(RotativeLoanPaymentResumeViewState p0) {
        int i;
        int i2;
        int i3 = 2 % 2;
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding = null;
        int i4 = 0;
        if (p0.Messages_gKt()) {
            ColorUtilsCompanion(new Object[]{this, p0}, TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils(), -827529410, 827529413, TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils(), TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils(), TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils());
        } else if (p0.ToggleMessage()) {
            int i5 = ToggleMessageCompanion + 79;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                FlutterError(p0.IsEnabledMessageCompanion());
                throw null;
            }
            FlutterError(p0.IsEnabledMessageCompanion());
        }
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding2 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentResumeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = WakelockPlusApiCompanion + 117;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            activityRotativeLoanPaymentResumeBinding2 = null;
        }
        NestedScrollView nestedScrollView = activityRotativeLoanPaymentResumeBinding2.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "");
        NestedScrollView nestedScrollView2 = nestedScrollView;
        if (p0.Messages_gKt()) {
            int i8 = ToggleMessageCompanion + 105;
            WakelockPlusApiCompanion = i8 % 128;
            int i9 = i8 % 2;
            i = 0;
        } else {
            i = 8;
        }
        nestedScrollView2.setVisibility(i);
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding3 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentResumeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentResumeBinding3 = null;
        }
        SomaLoadingButton somaLoadingButton = activityRotativeLoanPaymentResumeBinding3.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        SomaLoadingButton somaLoadingButton2 = somaLoadingButton;
        if (p0.Messages_gKt()) {
            int i10 = ToggleMessageCompanion + 17;
            WakelockPlusApiCompanion = i10 % 128;
            i2 = i10 % 2 != 0 ? 1 : 0;
        } else {
            i2 = 8;
        }
        somaLoadingButton2.setVisibility(i2);
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding4 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentResumeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentResumeBinding4 = null;
        }
        activityRotativeLoanPaymentResumeBinding4.FlutterError.setLoading(p0.IsEnabledMessage());
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding5 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentResumeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentResumeBinding5 = null;
        }
        activityRotativeLoanPaymentResumeBinding5.FlutterError.setEnabled(true ^ p0.IsEnabledMessage());
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding6 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentResumeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentResumeBinding6 = null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanPaymentResumeBinding6.IsEnabledMessage.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        constraintLayoutColorUtilsCompanion.setVisibility(p0.ToggleMessage() ? 0 : 8);
        ActivityRotativeLoanPaymentResumeBinding activityRotativeLoanPaymentResumeBinding7 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentResumeBinding7 == null) {
            int i11 = ToggleMessageCompanion + 123;
            WakelockPlusApiCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i12 = 23 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            activityRotativeLoanPaymentResumeBinding = activityRotativeLoanPaymentResumeBinding7;
        }
        SomaProgressView somaProgressView = activityRotativeLoanPaymentResumeBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        SomaProgressView somaProgressView2 = somaProgressView;
        if (p0.ToggleMessageCompanion()) {
            int i13 = WakelockPlusApiCompanion + 117;
            ToggleMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
        } else {
            i4 = 8;
        }
        somaProgressView2.setVisibility(i4);
    }

    private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int i2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr2 = FlutterError;
        long j = 0;
        int i4 = 1;
        if (cArr2 != null) {
            int i5 = $11 + 55;
            $10 = i5 % 128;
            int i6 = i5 % 2;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i7 = 0;
            while (i7 < length) {
                try {
                    Object[] objArr2 = new Object[i4];
                    objArr2[0] = Integer.valueOf(cArr2[i7]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (37381 - TextUtils.lastIndexOf("", '0')), 2474 - (ExpandableListView.getPackedPositionForGroup(0) > j ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j ? 0 : -1)), 41 - TextUtils.indexOf((CharSequence) "", '0', 0), -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr3[i7] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i7++;
                    j = 0;
                    i4 = 1;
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
        Object[] objArr3 = {Integer.valueOf(IsEnabledMessageCompanion)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (KeyEvent.getDeadChar(0, 0) + 1429), 574 - View.MeasureSpec.makeMeasureSpec(0, 0), ((Process.getThreadPriority(0) + 20) >> 6) + 29, 682327705, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
        if (!(!ToggleMessage)) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
            char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            int i8 = $10 + 11;
            $11 = i8 % 128;
            int i9 = i8 % 2;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (46848 - TextUtils.indexOf("", "")), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 74, Color.blue(0) + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                int i10 = $11 + 9;
                $10 = i10 % 128;
                int i11 = i10 % 2;
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (Messages_gKt) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (46848 - KeyEvent.keyCodeFromString("")), 74 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 31 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
            objArr[0] = new String(cArr5);
            return;
        }
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            int i12 = $11 + 9;
            $10 = i12 % 128;
            if (i12 % 2 != 0) {
                cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage << 1) >>> wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] * i] >>> iIntValue);
                i2 = wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion % 1;
            } else {
                cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                i2 = wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion + 1;
            }
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = i2;
        }
        String str = new String(cArr6);
        int i13 = $10 + 121;
        $11 = i13 % 128;
        if (i13 % 2 != 0) {
            objArr[0] = str;
        } else {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c2 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
            int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 872;
            int i4 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[18], bArr[15], bArr[34], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, iResolveSizeAndState, i4, 573025130, false, (String) objArr2[0], null);
        }
        Object obj = null;
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(null, 126 - TextUtils.indexOf((CharSequence) "", '0'), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            int iRed = 872 - Color.red(0);
            int edgeSlop = 35 - (ViewConfiguration.getEdgeSlop() >> 16);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[15], bArr2[23], bArr2[29], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), iRed, edgeSlop, -1719256914, false, (String) objArr5[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr6 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr6);
            Class<?> cls2 = Class.forName((String) objArr6[0]);
            Object[] objArr7 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_quiz_after_poll).substring(0, 12).length() + 115, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr7);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr7[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr8 = {1195065647};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.getMode(0), 1188 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), Color.alpha(0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr9 = {Integer.valueOf(iIntValue), 0, 2072204541, ((Constructor) objColorUtils3).newInstance(objArr8), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0));
                    int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                    int iResolveSizeAndState2 = View.resolveSizeAndState(0, 0, 0) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr10 = new Object[1];
                    a(bArr3[11], bArr3[7], bArr3[15], objArr10);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iIndexOf, iResolveSizeAndState2, -905420359, false, (String) objArr10[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ExpandableListView.getPackedPositionType(0L), 1090 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 53 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils4).invoke(null, objArr9);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    int i5 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 871;
                    int jumpTapTimeout = 35 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                    byte[] bArr4 = $$a;
                    Object[] objArr11 = new Object[1];
                    a(bArr4[11], bArr4[7], bArr4[15], objArr11);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, i5, jumpTapTimeout, 1224434860, false, (String) objArr11[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr);
                try {
                    Object[] objArr12 = new Object[1];
                    b(null, TextUtils.indexOf("", "", 0) + 127, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr12);
                    Class<?> cls3 = Class.forName((String) objArr12[0]);
                    Object[] objArr13 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_quiz_without_title).substring(2, 3).codePointAt(0) + 22, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr13);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr13[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char cResolveSize = (char) View.resolveSize(0, 0);
                        int packedPositionGroup = 872 - ExpandableListView.getPackedPositionGroup(0L);
                        int i6 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34;
                        byte[] bArr5 = $$a;
                        Object[] objArr14 = new Object[1];
                        a(bArr5[15], bArr5[23], bArr5[29], objArr14);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, packedPositionGroup, i6, -1719256914, false, (String) objArr14[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int threadPriority = 872 - ((Process.getThreadPriority(0) + 20) >> 6);
                        int i7 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 34;
                        byte[] bArr6 = $$a;
                        Object[] objArr15 = new Object[1];
                        a(bArr6[18], bArr6[15], bArr6[34], objArr15);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, threadPriority, i7, 573025130, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
                    c = 3;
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
            int i8 = ToggleMessageCompanion + 109;
            WakelockPlusApiCompanion = i8 % 128;
            int i9 = i8 % 2;
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                char cAlpha = (char) Color.alpha(0);
                int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 872;
                int packedPositionType = 35 - ExpandableListView.getPackedPositionType(0L);
                byte[] bArr7 = $$a;
                Object[] objArr16 = new Object[1];
                a(bArr7[11], bArr7[7], bArr7[15], objArr16);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, doubleTapTimeout, packedPositionType, 1224434860, false, (String) objArr16[0], null);
            }
            Object[] objArr17 = (Object[]) ((Field) objColorUtils8).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i10 = ((int[]) objArr17[2])[0];
            int i11 = ((int[]) objArr17[3])[0];
            String[] strArr = (String[]) objArr17[1];
            int i12 = (int) Runtime.getRuntime().totalMemory();
            int i13 = (-1707293858) + ((~((-270434395) | i12)) * 623) + (((~i12) | 679479584) * (-623)) + (((~(i12 | 782317861)) | (~((-373272672) | i12)) | 270434394) * 623) + 2072204541;
            int i14 = (i13 << 13) ^ i13;
            int i15 = i14 ^ (i14 >>> 17);
            ((int[]) objArr[0])[0] = i15 ^ (i15 << 5);
            c = 3;
        }
        int i16 = ((int[]) objArr[c])[0];
        int i17 = ((int[]) objArr[2])[0];
        if (i17 == i16) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i18 = ((int[]) objArr[0])[0];
            int i19 = ((int[]) objArr[2])[0];
            int i20 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iNextInt = new Random().nextInt(1757606787);
            int i21 = i18 + (((1063817836 + (((-153160081) | (~iNextInt)) * (-490))) + (((~(iNextInt | (-967942065))) | 814781984) * 490)) - 1753436594);
            int i22 = (i21 << 13) ^ i21;
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr18[0])[0] = i23 ^ (i23 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i24 = WakelockPlusApiCompanion + 71;
            ToggleMessageCompanion = i24 % 128;
            int i25 = i24 % 2;
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        int[] iArr = new int[i17];
        int i26 = i17 - 1;
        iArr[i26] = 1;
        Toast.makeText((Context) null, iArr[((i17 * i26) % 2) - 1], 1).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i27 = ((int[]) objArr[0])[0];
        int i28 = ((int[]) objArr[2])[0];
        int i29 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int i30 = ~iMaxMemory;
        int i31 = (~((-902391180) | i30)) | 83952009;
        int i32 = ~(iMaxMemory | 1071638523);
        int i33 = i27 + ((i31 | i32) * (-252)) + 836660320 + ((i32 | (~(i30 | (-818439171)))) * 252);
        int i34 = (i33 << 13) ^ i33;
        int i35 = i34 ^ (i34 >>> 17);
        ((int[]) objArr19[0])[0] = i35 ^ (i35 << 5);
        int i36 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanion = i36 % 128;
        if (i36 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity = (RotativeLoanPaymentResumeActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            return null;
        }
        throw null;
    }

    static void IsEnabledMessage() {
        FlutterError = new char[]{37363, 37262, 37364, 37250, 37249, 37259, 37326, 37253, 37349, 37275, 37252, 37367, 37263, 37333, 37260, 37365, 37261, 37248, 37346, 37258, 37254, 37257, 37352, 37256};
        IsEnabledMessageCompanion = -1799254000;
        Messages_gKt = true;
        ToggleMessage = true;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        ColorUtilsCompanion(new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_quiz_with_title).substring(2, 3).length() + 39778156, -2095230205, 2095230209, 1863093235 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion, zzga.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.close_drawer).substring(15, 16).length() + 579811672);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ToggleMessageCompanion + 77;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion() {
        ColorUtilsCompanion(new Object[]{this}, zzga.ColorUtils(), 2032576467, -2032576465, 1317871084 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_no_selection_description).substring(0, 1).codePointAt(0) - 1828402630, TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils());
    }

    private static final Unit FlutterError(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity, RotativeLoanPaymentResumeViewAction rotativeLoanPaymentResumeViewAction) {
        return (Unit) ColorUtilsCompanion(new Object[]{rotativeLoanPaymentResumeActivity, rotativeLoanPaymentResumeViewAction}, zzga.ColorUtils(), 1149318465, -1149318465, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
    }

    private static /* synthetic */ void ColorUtils(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(rotativeLoanPaymentResumeActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 21;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(rotativeLoanPaymentResumeActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 31;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final void ColorUtils(RotativeLoanPaymentResumeViewState p0) {
        ColorUtilsCompanion(new Object[]{this, p0}, TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils(), -827529410, 827529413, TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils(), TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils(), TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils());
    }

    private final RotativeLoanPaymentResumeViewModel IsEnabledMessageCompanion() {
        return (RotativeLoanPaymentResumeViewModel) ColorUtilsCompanion(new Object[]{this}, TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils(), 1606413105, -1606413104, zzga.ColorUtils(), TermsPolicyCore$$ExternalSyntheticLambda5.ColorUtils(), zzga.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity, RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(rotativeLoanPaymentResumeActivity, rotativeLoanPaymentResumeViewState);
        int i4 = WakelockPlusApiCompanion + 79;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity, RotativeLoanPaymentResumeViewAction rotativeLoanPaymentResumeViewAction) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(new Object[]{rotativeLoanPaymentResumeActivity, rotativeLoanPaymentResumeViewAction}, zzga.ColorUtils(), 1149318465, -1149318465, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
        int i4 = WakelockPlusApiCompanion + 15;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void FlutterError(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(rotativeLoanPaymentResumeActivity, view);
        int i4 = WakelockPlusApiCompanion + 99;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtils(rotativeLoanPaymentResumeActivity, view);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 51;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
