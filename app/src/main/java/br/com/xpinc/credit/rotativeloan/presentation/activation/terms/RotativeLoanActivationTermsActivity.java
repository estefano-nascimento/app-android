package br.com.xpinc.credit.rotativeloan.presentation.activation.terms;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import br.com.rico.mobile.R;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.network.ext.ErrorViewExtKt;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanActivationTermsBinding;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationTermsBenefitsItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationTermsModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewState;
import br.com.xpinc.credit.rotativeloan.presentation.activation.terms.adapter.RotativeLoanActivationTermsCheckboxAdapter;
import br.com.xpinc.credit.rotativeloan.presentation.activation.terms.termsofuse.RotativeLoanActivationTermsTermsOfUseActivity;
import br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda47;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import o.ICustomTabsService;
import o.WakelockPlusApiCodec;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\f\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u000f\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\f\u0010\u0015J\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0012\u0010\u0017J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0013\u0010\u0017J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0012\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u000f\u0010\u001eR\u001b\u0010\f\u001a\u00020\u001f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b\u0012\u0010!R\u0016\u0010\u000f\u001a\u00020\"8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\f\u0010#R\u001b\u0010\u0013\u001a\u00020$8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b\u0013\u0010&"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "ToggleMessage", "Messages_gKt", "ColorUtils", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewState;", "(Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewState;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel;)V", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Info;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Info;)V", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;)V", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "", "(Z)V", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewModel;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanActivationTermsBinding;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanActivationTermsBinding;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/adapter/RotativeLoanActivationTermsCheckboxAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/adapter/RotativeLoanActivationTermsCheckboxAdapter;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationTermsActivity extends BaseMvvmActivity {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private static int Messages_gKt;
    private static byte[] ToggleMessage;
    private static int ToggleMessageCompanion;
    private static int WakelockPlusApiCodec;
    private static short[] WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ActivityRotativeLoanActivationTermsBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity$$ExternalSyntheticLambda3
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 1;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                RotativeLoanActivationTermsActivity.ColorUtils(this.IsEnabledMessage);
                throw null;
            }
            RotativeLoanActivationTermsCheckboxAdapter rotativeLoanActivationTermsCheckboxAdapterColorUtils = RotativeLoanActivationTermsActivity.ColorUtils(this.IsEnabledMessage);
            int i3 = IsEnabledMessageCompanion + 101;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return rotativeLoanActivationTermsCheckboxAdapterColorUtils;
            }
            throw null;
        }
    });
    private static final byte[] $$c = {19, 95, -43, 115};
    private static final int $$d = 166;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.CR, 46, 70, -7, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 26;
    private static int WakelockPlusApiCompanioncodec2 = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, int r7, short r8) {
        /*
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity.$$c
            int r7 = r7 * 2
            int r1 = r7 + 1
            int r8 = r8 + 114
            int r6 = r6 + 4
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r8
            r4 = r2
            r8 = r6
            goto L28
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r8
            int r6 = r6 + 1
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r3 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L28:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity.$$e(byte, int, short):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~(i | i6);
        int i11 = i9 | i10 | (~(i | i2));
        int i12 = i8 | i;
        int i13 = (~((~i2) | i)) | i10;
        int i14 = i + i6 + i4 + (111814883 * i3) + (1975835455 * i5);
        int i15 = i14 * i14;
        int i16 = (((-1960851331) * i) - 1583611904) + (47848387 * i6) + (i11 * (-2101222338)) + ((-92522620) * i12) + ((-2101222338) * i13) + ((-2053373952) * i4) + ((-648806400) * i3) + (1432616960 * i5) + (442957824 * i15);
        int i17 = ((i * 961080817) - 60187382) + (i6 * 961079119) + (i11 * 566) + (i12 * (-1132)) + (i13 * 566) + (i4 * 961079685) + (i3 * 1618335983) + (i5 * 193609403) + (i15 * 1988296704);
        switch (i16 + (i17 * i17 * 176226304)) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return ToggleMessage(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    private static void a(int i, int i2, short s, Object[] objArr) {
        int i3 = 73 - (s * 3);
        byte[] bArr = $$a;
        int i4 = i + 4;
        byte[] bArr2 = new byte[25 - i2];
        int i5 = 24 - i2;
        int i6 = -1;
        if (bArr == null) {
            i3 = i4 + i3;
            i4 = i4;
        }
        while (true) {
            i6++;
            bArr2[i6] = (byte) i3;
            if (i6 == i5) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                int i7 = i4 + 1;
                i3 += bArr[i7];
                i4 = i7;
            }
        }
    }

    public RotativeLoanActivationTermsActivity() {
        final RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(RotativeLoanActivationTermsViewModel.class), rotativeLoanActivationTermsActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory ColorUtils() {
                DaggerViewModelFactory vmFactory;
                int i = 2 % 2;
                int i2 = ColorUtils + 49;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    vmFactory = rotativeLoanActivationTermsActivity.getVmFactory();
                    int i3 = 90 / 0;
                } else {
                    vmFactory = rotativeLoanActivationTermsActivity.getVmFactory();
                }
                int i4 = IsEnabledMessageCompanion + 27;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 79;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                if (i3 == 0) {
                    int i4 = 83 / 0;
                }
                return daggerViewModelFactoryColorUtils;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/Intent;", "FlutterError", "(Landroid/content/Context;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static Intent FlutterError(Context p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) RotativeLoanActivationTermsActivity.class);
            int i2 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return intent;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        WakelockPlusApiCodec = 1;
        IsEnabledMessage();
        IsEnabledMessage = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotativeLoanActivationTermsActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 == 0) {
            int i2 = 5 / 0;
        }
    }

    private final RotativeLoanActivationTermsViewModel IsEnabledMessageCompanion() {
        ViewModelDelegate viewModelDelegate;
        RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.ColorUtils;
            rotativeLoanActivationTermsActivity = this;
            kProperty = IsEnabledMessage[0];
        } else {
            viewModelDelegate = this.ColorUtils;
            rotativeLoanActivationTermsActivity = this;
            kProperty = IsEnabledMessage[0];
        }
        RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel = (RotativeLoanActivationTermsViewModel) viewModelDelegate.FlutterError(rotativeLoanActivationTermsActivity, kProperty);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanActivationTermsViewModel;
    }

    private final RotativeLoanActivationTermsCheckboxAdapter FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        RotativeLoanActivationTermsCheckboxAdapter rotativeLoanActivationTermsCheckboxAdapter = (RotativeLoanActivationTermsCheckboxAdapter) this.FlutterError.getValue();
        int i3 = WakelockPlusApi + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 65 / 0;
        }
        return rotativeLoanActivationTermsCheckboxAdapter;
    }

    private static final RotativeLoanActivationTermsCheckboxAdapter IsEnabledMessage(final RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsActivity, "");
        RotativeLoanActivationTermsCheckboxAdapter rotativeLoanActivationTermsCheckboxAdapter = new RotativeLoanActivationTermsCheckboxAdapter(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 65;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    throw null;
                }
                Unit unit = (Unit) RotativeLoanActivationTermsActivity.IsEnabledMessageCompanion(1541474702, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion, (String) obj}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1541474696);
                int i4 = ColorUtils + 35;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return unit;
                }
                obj2.hashCode();
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 27;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = RotativeLoanActivationTermsActivity.IsEnabledMessage(this.IsEnabledMessageCompanion, ((Boolean) obj).booleanValue());
                int i5 = IsEnabledMessage + 23;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        });
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanActivationTermsCheckboxAdapter;
    }

    private static final Unit IsEnabledMessageCompanion(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsActivity, "");
            Intrinsics.checkNotNullParameter(str, "");
            rotativeLoanActivationTermsActivity.IsEnabledMessage(str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsActivity, "");
        Intrinsics.checkNotNullParameter(str, "");
        rotativeLoanActivationTermsActivity.IsEnabledMessage(str);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsActivity, "");
            rotativeLoanActivationTermsActivity.ColorUtilsCompanion(z);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsActivity, "");
        rotativeLoanActivationTermsActivity.ColorUtilsCompanion(z);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity = (RotativeLoanActivationTermsActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBindingColorUtils = ActivityRotativeLoanActivationTermsBinding.ColorUtils(rotativeLoanActivationTermsActivity.getLayoutInflater());
        rotativeLoanActivationTermsActivity.ColorUtilsCompanion = activityRotativeLoanActivationTermsBindingColorUtils;
        if (activityRotativeLoanActivationTermsBindingColorUtils == null) {
            int i4 = WakelockPlusApi + 19;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanActivationTermsBindingColorUtils = null;
        }
        rotativeLoanActivationTermsActivity.setContentView(activityRotativeLoanActivationTermsBindingColorUtils.ColorUtils());
        rotativeLoanActivationTermsActivity.ToggleMessage();
        IsEnabledMessageCompanion(1363187053, InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda47.FlutterError(), InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda47.FlutterError(), new Object[]{rotativeLoanActivationTermsActivity}, ErrorTypeConstructor.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.confirm_device_credential_password).substring(0, 2).length() - 1723626340, -1363187048);
        rotativeLoanActivationTermsActivity.ColorUtils();
        return null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            super.onResume();
            RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "");
            rotativeLoanActivationTermsViewModelIsEnabledMessageCompanion.FlutterError(simpleName);
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onResume();
        RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModelIsEnabledMessageCompanion2 = IsEnabledMessageCompanion();
        String simpleName2 = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "");
        rotativeLoanActivationTermsViewModelIsEnabledMessageCompanion2.FlutterError(simpleName2);
        throw null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        WakelockPlusApi = i2 % 128;
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding = null;
        if (i2 % 2 != 0) {
            activityRotativeLoanActivationTermsBinding.hashCode();
            throw null;
        }
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding2 = this.ColorUtilsCompanion;
        if (activityRotativeLoanActivationTermsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanActivationTermsBinding = activityRotativeLoanActivationTermsBinding2;
        }
        SomaToolbar somaToolbar = activityRotativeLoanActivationTermsBinding.ArtificialStackFrames;
        somaToolbar.setTitle("");
        setSupportActionBar(somaToolbar);
        somaToolbar.setBackEnabled(this, true, ContextCompat.getDrawable(this, br.com.xpinc.credit.rotativeloan.R.drawable.IsEnabledMessage));
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity$$ExternalSyntheticLambda7
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                RotativeLoanActivationTermsActivity.FlutterError(this.ColorUtilsCompanion, view);
                int i6 = IsEnabledMessageCompanion + 59;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 23 / 0;
                }
            }
        });
        int i3 = WakelockPlusApi + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void FlutterError(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsActivity, "");
            rotativeLoanActivationTermsActivity.onBackPressed();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsActivity, "");
        rotativeLoanActivationTermsActivity.onBackPressed();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtils(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity, RotativeLoanActivationTermsViewState rotativeLoanActivationTermsViewState) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsActivity, "");
            Intrinsics.checkNotNull(rotativeLoanActivationTermsViewState);
            rotativeLoanActivationTermsActivity.ColorUtils(rotativeLoanActivationTermsViewState);
            unit = Unit.INSTANCE;
            int i3 = 44 / 0;
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsActivity, "");
            Intrinsics.checkNotNull(rotativeLoanActivationTermsViewState);
            rotativeLoanActivationTermsActivity.ColorUtils(rotativeLoanActivationTermsViewState);
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        final RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity = (RotativeLoanActivationTermsActivity) objArr[0];
        int i = 2 % 2;
        RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModelIsEnabledMessageCompanion = rotativeLoanActivationTermsActivity.IsEnabledMessageCompanion();
        RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity2 = rotativeLoanActivationTermsActivity;
        rotativeLoanActivationTermsViewModelIsEnabledMessageCompanion.IsEnabledMessageCompanion().observe(rotativeLoanActivationTermsActivity2, new RotativeLoanActivationTermsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = RotativeLoanActivationTermsActivity.FlutterError(this.ColorUtilsCompanion, (RotativeLoanActivationTermsViewState) obj);
                int i5 = IsEnabledMessageCompanion + 85;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }));
        rotativeLoanActivationTermsViewModelIsEnabledMessageCompanion.ColorUtilsCompanion().observe(rotativeLoanActivationTermsActivity2, new RotativeLoanActivationTermsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) RotativeLoanActivationTermsActivity.IsEnabledMessageCompanion(428780825, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion, (RotativeLoanActivationTermsViewAction) obj}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -428780821);
                int i5 = IsEnabledMessage + 37;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046 A[PHI: r2
      0x0046: PHI (r2v14 br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanActivationTermsBinding) = 
      (r2v10 br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanActivationTermsBinding)
      (r2v15 br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanActivationTermsBinding)
     binds: [B:18:0x004a, B:14:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity r13, br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewAction r14) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity.ColorUtils(br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity, br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewAction):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity.WakelockPlusApi
            int r2 = r1 + 55
            int r3 = r2 % 128
            br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity.WakelockPlusApiCompanionExternalSyntheticLambda1 = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L17
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanActivationTermsBinding r2 = r4.ColorUtilsCompanion
            r3 = 55
            int r3 = r3 / 0
            if (r2 != 0) goto L32
            goto L1b
        L17:
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanActivationTermsBinding r2 = r4.ColorUtilsCompanion
            if (r2 != 0) goto L32
        L1b:
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L2f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = 50
            int r1 = r1 / 0
            goto L32
        L2f:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
        L32:
            com.xpinc.soma.buttons.SomaButton r1 = r2.ColorUtilsCompanion
            br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity$$ExternalSyntheticLambda0 r3 = new br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity$$ExternalSyntheticLambda0
            r3.<init>()
            r1.setOnClickListener(r3)
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity.WakelockPlusApi = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity.ColorUtils():void");
    }

    private static final void IsEnabledMessage(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity, ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsActivity, "");
            Intrinsics.checkNotNullParameter(activityRotativeLoanActivationTermsBinding, "");
            rotativeLoanActivationTermsActivity.IsEnabledMessageCompanion().IsEnabledMessageCompanion(activityRotativeLoanActivationTermsBinding.ColorUtilsCompanion.getText().toString());
            int i3 = 28 / 0;
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsActivity, "");
            Intrinsics.checkNotNullParameter(activityRotativeLoanActivationTermsBinding, "");
            rotativeLoanActivationTermsActivity.IsEnabledMessageCompanion().IsEnabledMessageCompanion(activityRotativeLoanActivationTermsBinding.ColorUtilsCompanion.getText().toString());
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(RotativeLoanActivationTermsViewState p0) {
        int i = 2 % 2;
        if (!(!(p0 instanceof RotativeLoanActivationTermsViewState.Loading))) {
            int i2 = WakelockPlusApi + 3;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            ColorUtilsCompanion();
            return;
        }
        if (p0 instanceof RotativeLoanActivationTermsViewState.Success) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                ColorUtilsCompanion(((RotativeLoanActivationTermsViewState.Success) p0).IsEnabledMessageCompanion());
                return;
            } else {
                ColorUtilsCompanion(((RotativeLoanActivationTermsViewState.Success) p0).IsEnabledMessageCompanion());
                throw null;
            }
        }
        if (!(p0 instanceof RotativeLoanActivationTermsViewState.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        IsEnabledMessageCompanion(((RotativeLoanActivationTermsViewState.Error) p0).FlutterError());
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding2 = this.ColorUtilsCompanion;
        if (activityRotativeLoanActivationTermsBinding2 == null) {
            int i4 = i2 + 95;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityRotativeLoanActivationTermsBinding.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanActivationTermsBinding = activityRotativeLoanActivationTermsBinding2;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanActivationTermsBinding.ColorUtils.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        ExtentionsKt.IsEnabledMessage(constraintLayoutColorUtilsCompanion);
        NestedScrollView nestedScrollView = activityRotativeLoanActivationTermsBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "");
        ExtentionsKt.IsEnabledMessage(nestedScrollView);
        SomaProgressView somaProgressView = activityRotativeLoanActivationTermsBinding.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaProgressView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void ColorUtilsCompanion(RotativeLoanActivationTermsModel p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding = this.ColorUtilsCompanion;
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding2 = null;
        if (activityRotativeLoanActivationTermsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanActivationTermsBinding = null;
        }
        SomaProgressView somaProgressView = activityRotativeLoanActivationTermsBinding.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        ExtentionsKt.IsEnabledMessage(somaProgressView);
        NestedScrollView nestedScrollView = activityRotativeLoanActivationTermsBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "");
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{nestedScrollView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        SomaButton somaButton = activityRotativeLoanActivationTermsBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaButton}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding3 = this.ColorUtilsCompanion;
        if (activityRotativeLoanActivationTermsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            int i4 = WakelockPlusApi + 113;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            activityRotativeLoanActivationTermsBinding2 = activityRotativeLoanActivationTermsBinding3;
        }
        activityRotativeLoanActivationTermsBinding2.WakelockPlusApiCompanionExternalSyntheticLambda1.setAdapter(FlutterError());
        FlutterError().ColorUtils.IsEnabledMessage((List<T>) p0.getTerms());
        IsEnabledMessageCompanion(p0);
        FlutterError(p0);
        ColorUtils(p0.getInfo());
        activityRotativeLoanActivationTermsBinding.ColorUtilsCompanion.setText(p0.getButtonTitle());
    }

    private final void IsEnabledMessageCompanion(RotativeLoanActivationTermsModel p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding = this.ColorUtilsCompanion;
        if (activityRotativeLoanActivationTermsBinding == null) {
            int i5 = i3 + 85;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            activityRotativeLoanActivationTermsBinding = null;
        }
        activityRotativeLoanActivationTermsBinding.ToggleMessage.setText(p0.getTitle());
        SomaTextView somaTextView = activityRotativeLoanActivationTermsBinding.WakelockPlusApi;
        somaTextView.setText(p0.getSubtitle());
        Intrinsics.checkNotNull(somaTextView);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, true, false, null, 6);
        activityRotativeLoanActivationTermsBinding.WakelockPlusApiCompanion.setText(p0.getDescription());
    }

    private final void ColorUtils(RotativeLoanActivationTermsModel.Info p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding = this.ColorUtilsCompanion;
        if (activityRotativeLoanActivationTermsBinding == null) {
            int i5 = i3 + 95;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            activityRotativeLoanActivationTermsBinding = null;
        }
        SomaDialog somaDialog = activityRotativeLoanActivationTermsBinding.Messages_gKt;
        somaDialog.setTitle(p0.getTitle());
        somaDialog.setMessage(p0.getDescription());
        somaDialog.setInfoIcon(ContextExtensionKt.IsEnabledMessageCompanion(this, p0.getIcon()));
    }

    private final void IsEnabledMessageCompanion(NetworkErrorType p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApi = i2 % 128;
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding2 = this.ColorUtilsCompanion;
        if (activityRotativeLoanActivationTermsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApi + 103;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
        } else {
            activityRotativeLoanActivationTermsBinding = activityRotativeLoanActivationTermsBinding2;
        }
        SomaProgressView somaProgressView = activityRotativeLoanActivationTermsBinding.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        ExtentionsKt.IsEnabledMessage(somaProgressView);
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanActivationTermsBinding.ColorUtils.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{constraintLayoutColorUtilsCompanion}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = activityRotativeLoanActivationTermsBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(creditNetworkCommonErrorViewBinding, "");
        ErrorViewExtKt.ColorUtilsCompanion(creditNetworkCommonErrorViewBinding, p0, new RotativeLoanActivationTermsActivity$handleError$1$1(IsEnabledMessageCompanion()));
    }

    private final void FlutterError(NetworkErrorType p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding = this.ColorUtilsCompanion;
        if (activityRotativeLoanActivationTermsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanActivationTermsBinding = null;
        }
        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = activityRotativeLoanActivationTermsBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(creditNetworkCommonErrorViewBinding, "");
        ErrorViewExtKt.ColorUtilsCompanion(creditNetworkCommonErrorViewBinding, p0, new Function0() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 23;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return (Unit) RotativeLoanActivationTermsActivity.IsEnabledMessageCompanion(316939887, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this.IsEnabledMessage}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -316939884);
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity = (RotativeLoanActivationTermsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsActivity, "");
            rotativeLoanActivationTermsActivity.IsEnabledMessageCompanion();
            ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding2 = rotativeLoanActivationTermsActivity.ColorUtilsCompanion;
            activityRotativeLoanActivationTermsBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsActivity, "");
        RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModelIsEnabledMessageCompanion = rotativeLoanActivationTermsActivity.IsEnabledMessageCompanion();
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding3 = rotativeLoanActivationTermsActivity.ColorUtilsCompanion;
        if (activityRotativeLoanActivationTermsBinding3 == null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = 5 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            activityRotativeLoanActivationTermsBinding = activityRotativeLoanActivationTermsBinding3;
        }
        rotativeLoanActivationTermsViewModelIsEnabledMessageCompanion.IsEnabledMessageCompanion(activityRotativeLoanActivationTermsBinding.ColorUtilsCompanion.getText().toString());
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion(RotativeLoanFeedbackVO p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanFeedbackActivity.Companion companion = RotativeLoanFeedbackActivity.INSTANCE;
        startActivity(RotativeLoanFeedbackActivity.Companion.IsEnabledMessageCompanion(this, p0));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            RotativeLoanActivationTermsTermsOfUseActivity.Companion companion_ = RotativeLoanActivationTermsTermsOfUseActivity.INSTANCE;
            startActivity(RotativeLoanActivationTermsTermsOfUseActivity.Companion.IsEnabledMessage(this, p0));
            int i3 = 63 / 0;
        } else {
            RotativeLoanActivationTermsTermsOfUseActivity.Companion companion_2 = RotativeLoanActivationTermsTermsOfUseActivity.INSTANCE;
            startActivity(RotativeLoanActivationTermsTermsOfUseActivity.Companion.IsEnabledMessage(this, p0));
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding = null;
        if (i2 % 2 == 0) {
            activityRotativeLoanActivationTermsBinding.hashCode();
            throw null;
        }
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding2 = this.ColorUtilsCompanion;
        if (activityRotativeLoanActivationTermsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanActivationTermsBinding = activityRotativeLoanActivationTermsBinding2;
        }
        activityRotativeLoanActivationTermsBinding.ColorUtilsCompanion.setEnabled(p0);
        int i3 = WakelockPlusApi + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void FlutterError(RotativeLoanActivationTermsModel p0) {
        int i = 2 % 2;
        ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding = this.ColorUtilsCompanion;
        if (activityRotativeLoanActivationTermsBinding == null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            activityRotativeLoanActivationTermsBinding = null;
        }
        List<String> benefits = p0.getBenefits();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(benefits, 10));
        for (String str : benefits) {
            RotativeLoanActivationTermsBenefitsItemBinding rotativeLoanActivationTermsBenefitsItemBindingFlutterError = RotativeLoanActivationTermsBenefitsItemBinding.FlutterError(LayoutInflater.from(activityRotativeLoanActivationTermsBinding.IsEnabledMessageCompanion.getContext()));
            Intrinsics.checkNotNullExpressionValue(rotativeLoanActivationTermsBenefitsItemBindingFlutterError, "");
            rotativeLoanActivationTermsBenefitsItemBindingFlutterError.IsEnabledMessageCompanion.setText(StyleTextExtensionKt.IsEnabledMessage(str, new Style[0]));
            activityRotativeLoanActivationTermsBinding.IsEnabledMessageCompanion.addView(rotativeLoanActivationTermsBenefitsItemBindingFlutterError.ColorUtilsCompanion());
            arrayList.add(Unit.INSTANCE);
        }
    }

    private static void b(short s, int i, byte b, int i2, int i3, Object[] objArr) throws Throwable {
        int i4;
        int length;
        byte[] bArr;
        int length2;
        byte[] bArr2;
        int i5;
        int i6 = 2 % 2;
        WakelockPlusApiCodec wakelockPlusApiCodec = new WakelockPlusApiCodec();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(ToggleMessageCompanion)};
            Object objColorUtils = ICustomTabsService.ColorUtils(-61397787);
            int i7 = -1;
            if (objColorUtils == null) {
                byte b2 = (byte) (-1);
                byte b3 = (byte) (b2 + 1);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (((Process.getThreadPriority(0) + 20) >> 6) + 35024), View.resolveSize(0, 0) + 944, 37 - (Process.myTid() >> 22), 132430113, false, $$e(b2, b3, (byte) (b3 + 2)), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
            int i8 = iIntValue == -1 ? 1 : 0;
            if ((i8 ^ 1) != 1) {
                int i9 = $10;
                int i10 = i9 + 17;
                $11 = i10 % 128;
                int i11 = i10 % 2;
                byte[] bArr3 = ToggleMessage;
                if (bArr3 != null) {
                    int i12 = i9 + 37;
                    $11 = i12 % 128;
                    if (i12 % 2 == 0) {
                        length2 = bArr3.length;
                        bArr2 = new byte[length2];
                        i5 = 1;
                    } else {
                        length2 = bArr3.length;
                        bArr2 = new byte[length2];
                        i5 = 0;
                    }
                    while (i5 < length2) {
                        Object[] objArr3 = {Integer.valueOf(bArr3[i5])};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1960703134);
                        if (objColorUtils2 == null) {
                            byte b4 = (byte) i7;
                            byte b5 = (byte) (b4 + 1);
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getJumpTapTimeout() >> 16), 3296 - TextUtils.indexOf("", ""), View.MeasureSpec.makeMeasureSpec(0, 0) + 34, -1888589478, false, $$e(b4, b5, (byte) (b5 + 1)), new Class[]{Integer.TYPE});
                        }
                        bArr2[i5] = ((Byte) ((Method) objColorUtils2).invoke(null, objArr3)).byteValue();
                        i5++;
                        i7 = -1;
                    }
                    bArr3 = bArr2;
                }
                if (bArr3 != null) {
                    byte[] bArr4 = ToggleMessage;
                    Object[] objArr4 = {Integer.valueOf(i3), Integer.valueOf(IsEnabledMessageCompanion)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(-61397787);
                    if (objColorUtils3 == null) {
                        byte b6 = (byte) (-1);
                        byte b7 = (byte) (b6 + 1);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (35024 - TextUtils.getTrimmedLength("")), 944 - View.MeasureSpec.getMode(0), (ViewConfiguration.getLongPressTimeout() >> 16) + 37, 132430113, false, $$e(b6, b7, (byte) (b7 + 2)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr4[((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue()]) ^ (-5252869659652478536L))) + ((int) (((long) ToggleMessageCompanion) ^ (-5252869659652478536L))));
                    i4 = 2;
                } else {
                    iIntValue = (short) (((short) (((long) WakelockPlusApiCompanion[i3 + ((int) (((long) IsEnabledMessageCompanion) ^ (-5252869659652478536L)))]) ^ (-5252869659652478536L))) + ((int) (((long) ToggleMessageCompanion) ^ (-5252869659652478536L))));
                    int i13 = $11 + 71;
                    $10 = i13 % 128;
                    i4 = 2;
                    int i14 = i13 % 2;
                }
            } else {
                i4 = 2;
            }
            if (iIntValue > 0) {
                wakelockPlusApiCodec.IsEnabledMessage = ((i3 + iIntValue) - i4) + ((int) (((long) IsEnabledMessageCompanion) ^ (-5252869659652478536L))) + i8;
                Object[] objArr5 = {wakelockPlusApiCodec, Integer.valueOf(i), Integer.valueOf(Messages_gKt), sb};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(232379972);
                if (objColorUtils4 == null) {
                    byte b8 = (byte) (-1);
                    byte b9 = (byte) (b8 + 1);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 907, 37 - Color.alpha(0), -160806016, false, $$e(b8, b9, b9), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objColorUtils4).invoke(null, objArr5)).append(wakelockPlusApiCodec.FlutterError);
                wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                byte[] bArr5 = ToggleMessage;
                if (bArr5 != null) {
                    int i15 = $10 + 21;
                    $11 = i15 % 128;
                    if (i15 % 2 == 0) {
                        length = bArr5.length;
                        bArr = new byte[length];
                    } else {
                        length = bArr5.length;
                        bArr = new byte[length];
                    }
                    for (int i16 = 0; i16 < length; i16++) {
                        bArr[i16] = (byte) (((long) bArr5[i16]) ^ (-5252869659652478536L));
                    }
                    bArr5 = bArr;
                }
                boolean z = bArr5 != null;
                wakelockPlusApiCodec.ColorUtils = 1;
                while (wakelockPlusApiCodec.ColorUtils < iIntValue) {
                    if (z) {
                        byte[] bArr6 = ToggleMessage;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((byte) (((byte) (((long) bArr6[r7]) ^ (-5252869659652478536L))) + s)) ^ b));
                    } else {
                        short[] sArr = WakelockPlusApiCompanion;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((short) (((short) (((long) sArr[r7]) ^ (-5252869659652478536L))) + s)) ^ b));
                    }
                    sb.append(wakelockPlusApiCodec.FlutterError);
                    wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                    wakelockPlusApiCodec.ColorUtils++;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        char c;
        Object[] objArr;
        char c2;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i4 = 0;
        if (objColorUtils == null) {
            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0));
            int iIndexOf = TextUtils.indexOf("", "", 0, 0) + 872;
            int i5 = 36 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
            byte[] bArr = $$a;
            byte b = bArr[11];
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iIndexOf, i5, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.generic_error_user_canceled).substring(0, 3).length() - 3), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.copy_toast_msg).substring(0, 9).codePointAt(6) - 1145023760, (byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), (-48) - (ViewConfiguration.getKeyRepeatTimeout() >> 16), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 912986664, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_video_backward_forward_info).substring(0, 7).codePointAt(4) - 32), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_drag_handle_description).substring(4, 5).codePointAt(0) - 1145023677, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_hour_selection).substring(0, 5).codePointAt(2) + PaymentManager.ERROR_NOT_READY_PAYMENT), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 90, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) + 912986609, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
            int mode = View.MeasureSpec.getMode(0) + 872;
            int i6 = 35 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr2[12]), (byte) (-bArr2[23]), (byte) (-bArr2[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, mode, i6, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                int iIndexOf2 = 872 - TextUtils.indexOf("", "", 0, 0);
                int tapTimeout = 35 - (ViewConfiguration.getTapTimeout() >> 16);
                byte[] bArr3 = $$a;
                byte b3 = (byte) (bArr3[33] + 1);
                byte b4 = bArr3[0];
                byte b5 = bArr3[8];
                Object[] objArr6 = new Object[1];
                a(b3, b4, b5, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, iIndexOf2, tapTimeout, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigation;
            int i10 = ~i9;
            int i11 = 1443735164 + (((~(1048564987 | i10)) | 107025545) * 220) + (((~(i10 | 645469417)) | 510121115) * (-440)) + ((i9 | 1048564987) * 220) + 234410643;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
            c2 = 3;
            c = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_sym_shortcut_label).substring(0, 4).codePointAt(1) - 121), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_delete_shortcut_label).substring(0, 6).length() - 1145023646, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 89, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 912986699, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((short) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_share_sheet_link_via).substring(7, 8).length() - 1145023642, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.nav_app_bar_open_drawer_description).substring(15, 16).codePointAt(0) - 86, Drawable.resolveOpacity(0, 0) + 912986749, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1583146717};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", "", 0, 0), 1188 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 33 - TextUtils.getCapsMode("", 0, 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 234410643, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    int maxKeyCode = 872 - (KeyEvent.getMaxKeyCode() >> 16);
                    int mirror = 'S' - AndroidCharacter.getMirror('0');
                    Object[] objArr12 = new Object[1];
                    a((byte) ($$a[33] + 1), r6[0], r6[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, maxKeyCode, mirror, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ExpandableListView.getPackedPositionChild(0L) + 1), 1089 - ExpandableListView.getPackedPositionChild(0L), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c3 = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                    int defaultSize = 872 - View.getDefaultSize(0, 0);
                    int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 35;
                    Object[] objArr14 = new Object[1];
                    a((byte) ($$a[33] + 1), r10[0], r10[8], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c3, defaultSize, edgeSlop, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_period_toggle_description).substring(0, 5).codePointAt(3) - 101), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_dialog_touch_sensor).substring(0, 2).codePointAt(1) - 1145023760, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.indeterminate).substring(0, 3).length() - 3), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(6) - 94, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 912986664, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((short) Color.blue(0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1145023680, (byte) (ViewConfiguration.getKeyRepeatDelay() >> 16), (-55) - View.combineMeasuredStates(0, 0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.days_text).substring(0, 1).codePointAt(0) + 912986620, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char maximumDrawingCacheSize2 = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int packedPositionChild = 871 - ExpandableListView.getPackedPositionChild(0L);
                        int iIndexOf3 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 36;
                        byte[] bArr4 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr4[12]), (byte) (-bArr4[23]), (byte) (-bArr4[18]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize2, packedPositionChild, iIndexOf3, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 872;
                        int bitsPerPixel = 34 - ImageFormat.getBitsPerPixel(0);
                        byte[] bArr5 = $$a;
                        byte b6 = bArr5[11];
                        byte b7 = bArr5[15];
                        Object[] objArr18 = new Object[1];
                        a(b6, b7, b7, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, scrollBarFadeDuration, bitsPerPixel, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i14 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
                    WakelockPlusApi = i14 % 128;
                    c = 2;
                    int i15 = i14 % 2;
                    objArr = objArr13;
                    c2 = 3;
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
        int i16 = ((int[]) objArr[c2])[0];
        int i17 = ((int[]) objArr[c])[0];
        if (i17 == i16) {
            Object[] objArr19 = new Object[4];
            objArr19[0] = new int[1];
            objArr19[c] = new int[]{i};
            objArr19[3] = new int[]{i};
            int i18 = ((int[]) objArr[0])[0];
            int i19 = ((int[]) objArr[c])[0];
            int i20 = ((int[]) objArr[3])[0];
            objArr19[1] = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i21 = 1607143236 + (((~(125094314 | iIdentityHashCode)) | 1030496218) * 672);
            int i22 = ~iIdentityHashCode;
            int i23 = i18 + i21 + (((~(iIdentityHashCode | 1030496218)) | (~((-125094315) | i22))) * (-672)) + (((~((-1030496219) | i22)) | 940054096) * 672);
            int i24 = (i23 << 13) ^ i23;
            int i25 = i24 ^ (i24 >>> 17);
            ((int[]) objArr19[0])[0] = i25 ^ (i25 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr[1];
        if (strArr2 != null) {
            while (i4 < strArr2.length) {
                int i26 = WakelockPlusApi + 95;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i26 % 128;
                if (i26 % 2 == 0) {
                    arrayList.add(strArr2[i4]);
                    i4 += 94;
                } else {
                    arrayList.add(strArr2[i4]);
                    i4++;
                }
            }
        }
        throw new RuntimeException(String.valueOf(i17));
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity = (RotativeLoanActivationTermsActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanActivationTermsActivity, str);
        int i4 = WakelockPlusApi + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity = (RotativeLoanActivationTermsActivity) objArr[0];
        RotativeLoanActivationTermsViewAction rotativeLoanActivationTermsViewAction = (RotativeLoanActivationTermsViewAction) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(rotativeLoanActivationTermsActivity, rotativeLoanActivationTermsViewAction);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Unit unit;
        RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity = (RotativeLoanActivationTermsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            unit = (Unit) IsEnabledMessageCompanion(120412120, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{rotativeLoanActivationTermsActivity}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -120412118);
            int i3 = 94 / 0;
        } else {
            unit = (Unit) IsEnabledMessageCompanion(120412120, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{rotativeLoanActivationTermsActivity}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -120412118);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity = (RotativeLoanActivationTermsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApi + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return null;
    }

    static void IsEnabledMessage() {
        IsEnabledMessageCompanion = -714587123;
        ToggleMessageCompanion = 486320638;
        Messages_gKt = 1489175738;
        ToggleMessage = new byte[]{-80, 76, ByteSourceJsonBootstrapper.UTF8_BOM_2, -111, 110, -80, 73, -71, 66, -98, -99, 3, PSSSigner.TRAILER_IMPLICIT, -7, 114, 67, 66, 69, -74, 78, -75, SignedBytes.MAX_POWER_OF_TWO, PSSSigner.TRAILER_IMPLICIT, 77, -80, -77, 68, -85, 86, 71, 74, ByteSourceJsonBootstrapper.UTF8_BOM_2, -73, 77, ByteSourceJsonBootstrapper.UTF8_BOM_3, -80, 73, -71, 66, -98, -99, 127, 65, -75, 77, -122, 117, 83, -83, 79, -71, 77, -108, 99, 77, -86, -95, 119, -67, -77, 77, -66, -79, -71, 67, -72, -72, -72, -72};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        IsEnabledMessageCompanion(-1126672020, ErrorTypeConstructor.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_headline).substring(2, 3).length() - 234676957, new Object[]{this}, InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda47.FlutterError(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_error_hw_not_available).substring(11, 12).length() - 84835060, 1126672021);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        IsEnabledMessageCompanion(1810788931, ErrorTypeConstructor.ColorUtils(), InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda47.FlutterError(), new Object[]{this, p0}, InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda47.FlutterError(), ErrorTypeConstructor.ColorUtils(), -1810788931);
    }

    private final void Messages_gKt() {
        IsEnabledMessageCompanion(1363187053, InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda47.FlutterError(), InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda47.FlutterError(), new Object[]{this}, ErrorTypeConstructor.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.confirm_device_credential_password).substring(0, 2).length() - 1723626340, -1363187048);
    }

    private static /* synthetic */ void ColorUtils(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(rotativeLoanActivationTermsActivity);
                Callback.onClick_exit();
            } else {
                FlutterError(rotativeLoanActivationTermsActivity);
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

    private static /* synthetic */ void ColorUtilsCompanion(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity, ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(rotativeLoanActivationTermsActivity, activityRotativeLoanActivationTermsBinding);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 101;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity) {
        return (Unit) IsEnabledMessageCompanion(120412120, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{rotativeLoanActivationTermsActivity}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -120412118);
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity, RotativeLoanActivationTermsViewState rotativeLoanActivationTermsViewState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(rotativeLoanActivationTermsActivity, rotativeLoanActivationTermsViewState);
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        int i5 = WakelockPlusApi + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity, RotativeLoanActivationTermsViewAction rotativeLoanActivationTermsViewAction) {
        return (Unit) IsEnabledMessageCompanion(428780825, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{rotativeLoanActivationTermsActivity, rotativeLoanActivationTermsViewAction}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -428780821);
    }

    public static /* synthetic */ Unit IsEnabledMessage(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(rotativeLoanActivationTermsActivity, z);
        int i4 = WakelockPlusApi + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity, String str) {
        return (Unit) IsEnabledMessageCompanion(1541474702, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{rotativeLoanActivationTermsActivity, str}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1541474696);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity) {
        return (Unit) IsEnabledMessageCompanion(316939887, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{rotativeLoanActivationTermsActivity}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -316939884);
    }

    public static /* synthetic */ RotativeLoanActivationTermsCheckboxAdapter ColorUtils(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(rotativeLoanActivationTermsActivity);
        }
        IsEnabledMessage(rotativeLoanActivationTermsActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(rotativeLoanActivationTermsActivity, view);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(RotativeLoanActivationTermsActivity rotativeLoanActivationTermsActivity, ActivityRotativeLoanActivationTermsBinding activityRotativeLoanActivationTermsBinding, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(rotativeLoanActivationTermsActivity, activityRotativeLoanActivationTermsBinding, view);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }
}
