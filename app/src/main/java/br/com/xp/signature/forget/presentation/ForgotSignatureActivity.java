package br.com.xp.signature.forget.presentation;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.TextView;
import android.widget.Toast;
import br.com.xp.base.BaseActivity;
import br.com.xp.components.XPSnackBar;
import br.com.xp.signature.R;
import br.com.xp.signature.databinding.ActivityForgotSignatureBinding;
import br.com.xp.signature.forget.domain.ForgotSignatureContract;
import br.com.xp.signature.modal.data.SignatureAnalytics;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda5;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.google.common.base.Ascii;
import com.jakewharton.rxbinding2.widget.RxToolbar$$ExternalSyntheticLambda1;
import com.samsung.android.sdk.samsungpay.v2.payment.MstManager;
import com.xpinc.soma.buttons.SomaLoadingButton;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0004R\"\u0010\u000f\u001a\u00020\u000e8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001b\u0010%\u001a\u00020#8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b%\u0010&"}, d2 = {"Lbr/com/xp/signature/forget/presentation/ForgotSignatureActivity;", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IView;", "Lbr/com/xp/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "showLoading", "hideLoading", "ColorUtils", "FlutterError", "Lbr/com/xp/signature/forget/presentation/ForgotSignaturePresenter;", "presenter", "Lbr/com/xp/signature/forget/presentation/ForgotSignaturePresenter;", "getPresenter", "()Lbr/com/xp/signature/forget/presentation/ForgotSignaturePresenter;", "setPresenter", "(Lbr/com/xp/signature/forget/presentation/ForgotSignaturePresenter;)V", "Lbr/com/xp/signature/modal/data/SignatureAnalytics;", "analytics", "Lbr/com/xp/signature/modal/data/SignatureAnalytics;", "getAnalytics", "()Lbr/com/xp/signature/modal/data/SignatureAnalytics;", "setAnalytics", "(Lbr/com/xp/signature/modal/data/SignatureAnalytics;)V", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "brandsRepository", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "getBrandsRepository", "()Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "setBrandsRepository", "(Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "Lbr/com/xp/signature/databinding/ActivityForgotSignatureBinding;", "Lkotlin/Lazy;", "IsEnabledMessageCompanion", "()Lbr/com/xp/signature/databinding/ActivityForgotSignatureBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ForgotSignatureActivity extends BaseActivity implements ForgotSignatureContract.IView {
    private static char ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char FlutterError;
    private static char IsEnabledMessage;
    private static char IsEnabledMessageCompanion;
    private static int Messages_gKt;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    @Inject
    public SignatureAnalytics analytics;

    @Inject
    public XpIncBrandsRepository brandsRepository;

    @Inject
    public ForgotSignaturePresenter presenter;
    private static final byte[] $$c = {19, -119, -37, -89};
    private static final int $$d = 163;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {44, ByteSourceJsonBootstrapper.UTF8_BOM_1, -39, -107, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 72;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r5, int r6, int r7) {
        /*
            int r5 = r5 * 2
            int r0 = 1 - r5
            int r7 = r7 * 4
            int r7 = r7 + 107
            int r6 = r6 * 3
            int r6 = 3 - r6
            byte[] r1 = br.com.xp.signature.forget.presentation.ForgotSignatureActivity.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            int r5 = 0 - r5
            if (r1 != 0) goto L18
            r4 = r5
            r3 = r2
            goto L2a
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r6 = r6 + 1
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L26:
            int r3 = r3 + 1
            r4 = r1[r6]
        L2a:
            int r4 = -r4
            int r7 = r7 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.signature.forget.presentation.ForgotSignatureActivity.$$e(short, int, int):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~((~i2) | i7);
        int i9 = i4 | i8 | (~(i3 | i2));
        int i10 = (~(i2 | i4)) | (~(i7 | i2)) | (~(i7 | i4));
        int i11 = i4 + i3 + i5 + (1351532378 * i6) + (1237199896 * i);
        int i12 = i11 * i11;
        int i13 = ((-211156802) * i4) + 1314914304 + ((-491389116) * i3) + (2007367491 * i9) + (i10 * (-2007367491)) + ((-2007367491) * i8) + (1796210688 * i5) + ((-1818230784) * i6) + ((-914358272) * i) + ((-2051670016) * i12);
        int i14 = ((i4 * 406040238) - 634933780) + (i3 * 406038884) + (i9 * (-677)) + (i10 * 677) + (i8 * 677) + (i5 * 406039561) + (i6 * 1283666474) + (i * 1712827608) + (i12 * (-77201408));
        return i13 + ((i14 * i14) * 1831469056) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = 73 - r7
            byte[] r0 = br.com.xp.signature.forget.presentation.ForgotSignatureActivity.$$a
            int r1 = r6 + 10
            int r5 = r5 * 3
            int r5 = 37 - r5
            byte[] r1 = new byte[r1]
            int r6 = r6 + 9
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r5
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L26:
            r3 = r0[r5]
        L28:
            int r5 = r5 + 1
            int r7 = r7 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.signature.forget.presentation.ForgotSignatureActivity.a(byte, short, byte, java.lang.Object[]):void");
    }

    public ForgotSignatureActivity() {
        final ForgotSignatureActivity forgotSignatureActivity = this;
        this.IsEnabledMessageCompanion = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ActivityForgotSignatureBinding>() { // from class: br.com.xp.signature.forget.presentation.ForgotSignatureActivity$special$$inlined$viewBinding$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.viewbinding.ViewBinding, br.com.xp.signature.databinding.ActivityForgotSignatureBinding] */
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ActivityForgotSignatureBinding invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 43;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                ?? IsEnabledMessage2 = IsEnabledMessage();
                if (i3 == 0) {
                    int i4 = 56 / 0;
                }
                return IsEnabledMessage2;
            }

            private ActivityForgotSignatureBinding IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 63;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    LayoutInflater layoutInflater = forgotSignatureActivity.getLayoutInflater();
                    Intrinsics.checkNotNullExpressionValue(layoutInflater, "");
                    ActivityForgotSignatureBinding.FlutterError(layoutInflater);
                    throw null;
                }
                LayoutInflater layoutInflater2 = forgotSignatureActivity.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater2, "");
                ActivityForgotSignatureBinding activityForgotSignatureBindingFlutterError = ActivityForgotSignatureBinding.FlutterError(layoutInflater2);
                int i3 = ColorUtilsCompanion + 63;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 47 / 0;
                }
                return activityForgotSignatureBindingFlutterError;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xp.signature.forget.presentation.ForgotSignatureActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/signature/forget/presentation/ForgotSignatureActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static Intent IsEnabledMessageCompanion(Context p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) ForgotSignatureActivity.class);
            int i2 = FlutterError + 43;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final ForgotSignaturePresenter getPresenter() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        ForgotSignaturePresenter forgotSignaturePresenter = this.presenter;
        Object obj = null;
        if (forgotSignaturePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = ToggleMessageCompanion + 35;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            return null;
        }
        int i7 = i3 + 15;
        ToggleMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return forgotSignaturePresenter;
        }
        obj.hashCode();
        throw null;
    }

    public final SignatureAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        SignatureAnalytics signatureAnalytics = this.analytics;
        if (signatureAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 89;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return signatureAnalytics;
    }

    public final XpIncBrandsRepository getBrandsRepository() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 11;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        XpIncBrandsRepository xpIncBrandsRepository = this.brandsRepository;
        if (xpIncBrandsRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 7;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return xpIncBrandsRepository;
        }
        throw null;
    }

    private final ActivityForgotSignatureBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        ActivityForgotSignatureBinding activityForgotSignatureBinding = (ActivityForgotSignatureBinding) this.IsEnabledMessageCompanion.getValue();
        int i3 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return activityForgotSignatureBinding;
        }
        throw null;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        int i4 = 0;
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        int i5 = $10 + 25;
        $11 = i5 % 128;
        int i6 = i5 % 2;
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            int i7 = $11 + 83;
            $10 = i7 % 128;
            int i8 = 58224;
            if (i7 % 2 != 0) {
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                i2 = 1;
            } else {
                cArr3[i4] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
                i2 = i4;
            }
            while (i2 < 16) {
                char c = cArr3[1];
                char c2 = cArr3[i4];
                char[] cArr4 = cArr3;
                try {
                    Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf((c2 + i8) ^ ((c2 << 4) + ((char) (((long) IsEnabledMessage) ^ 4302155562274205189L)))), Integer.valueOf(c2 >>> 5), Integer.valueOf(IsEnabledMessageCompanion)};
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) Color.blue(0), View.combineMeasuredStates(0, 0) + 907, (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 36, 418503545, false, $$e(b, b2, b2), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr4[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr4[0]), Integer.valueOf((cCharValue + i8) ^ ((cCharValue << 4) + ((char) (((long) ColorUtilsCompanion) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(FlutterError)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 907, 37 - (ViewConfiguration.getLongPressTimeout() >> 16), 418503545, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i8 -= 40503;
                    i2++;
                    cArr3 = cArr4;
                    i4 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char[] cArr5 = cArr3;
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr5[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr5[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getTrimmedLength(""), 47 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (ViewConfiguration.getTapTimeout() >> 16) + 27, -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            cArr3 = cArr5;
            i4 = 0;
        }
        String str = new String(cArr2, 0, i);
        int i9 = $10 + 87;
        $11 = i9 % 128;
        if (i9 % 2 == 0) {
            throw null;
        }
        objArr[0] = str;
    }

    private static final void ColorUtilsCompanion(ForgotSignatureActivity forgotSignatureActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(forgotSignatureActivity, "");
        forgotSignatureActivity.getAnalytics().IsEnabledMessage();
        ForgotSignaturePresenter.IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{forgotSignatureActivity.getPresenter()}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 854221141, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -854221140);
        int i4 = WakelockPlusApi + 87;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessage(ForgotSignatureActivity forgotSignatureActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(forgotSignatureActivity, "");
        forgotSignatureActivity.finish();
        int i4 = WakelockPlusApi + 73;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        TextView textView;
        Object[] objArr;
        Object[] objArr2;
        int i = 2 % 2;
        super.onCreate(p0);
        setContentView(IsEnabledMessageCompanion().IsEnabledMessageCompanion());
        IsEnabledMessageCompanion().IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.signature.forget.presentation.ForgotSignatureActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 43;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ForgotSignatureActivity.m429$r8$lambda$tHmg9h5jgKP9i4mY6o_jLamdNQ(this.IsEnabledMessageCompanion, view);
                if (i4 != 0) {
                    throw null;
                }
            }
        });
        IsEnabledMessageCompanion().IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.signature.forget.presentation.ForgotSignatureActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 49;
                IsEnabledMessage = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    ForgotSignatureActivity.$r8$lambda$LkT0Zt0_Loc_3HR7acW9s_jW6cE(this.IsEnabledMessageCompanion, view);
                    obj.hashCode();
                    throw null;
                }
                ForgotSignatureActivity.$r8$lambda$LkT0Zt0_Loc_3HR7acW9s_jW6cE(this.IsEnabledMessageCompanion, view);
                int i4 = IsEnabledMessage + 3;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        TextView textView2 = IsEnabledMessageCompanion().ColorUtilsCompanion;
        Resources resources = getResources();
        int i2 = R.string.ColorUtilsCompanion;
        Object[] objArr3 = {getBrandsRepository().FlutterError()};
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
            int i3 = 873 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
            int i4 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 34;
            byte[] bArr = $$a;
            Object[] objArr4 = new Object[1];
            a((byte) (-bArr[34]), (byte) (-bArr[23]), bArr[15], objArr4);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, i3, i4, 573025130, false, (String) objArr4[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr5 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_alt_shortcut_label).substring(0, 4).length() + 18, new char[]{37428, 23132, 4186, 33572, 26700, 37093, 29505, 57251, 46715, 5664, 57788, 4982, 41042, 63155, 2243, 39463, 48314, 65119, 30911, 56929, 42133, 43563}, objArr5);
        Class<?> cls = Class.forName((String) objArr5[0]);
        Object[] objArr6 = new Object[1];
        b(TextUtils.getOffsetBefore("", 0) + 15, new char[]{16658, 27779, 57061, 26416, 37054, 30262, 55026, 26413, 14285, 38583, 17961, 36470, 24044, 41791, 33660, 852}, objArr6);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr6[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cArgb = (char) Color.argb(0, 0, 0, 0);
            int deadChar = 872 - KeyEvent.getDeadChar(0, 0);
            int iResolveSizeAndState = 35 - View.resolveSizeAndState(0, 0, 0);
            textView = textView2;
            Object[] objArr7 = new Object[1];
            a(r12[22], r12[15], (byte) (-$$a[18]), objArr7);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, deadChar, iResolveSizeAndState, -1719256914, false, (String) objArr7[0], null);
        } else {
            textView = textView2;
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = ToggleMessageCompanion + 99;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(""));
                int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 872;
                int iCombineMeasuredStates = 35 - View.combineMeasuredStates(0, 0);
                Object[] objArr8 = new Object[1];
                a(r0[15], (byte) (-$$a[18]), r0[8], objArr8);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, minimumFlingVelocity, iCombineMeasuredStates, 1224434860, false, (String) objArr8[0], null);
            }
            Object[] objArr9 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr9[2])[0];
            int i8 = ((int[]) objArr9[3])[0];
            String[] strArr = (String[]) objArr9[1];
            int ringerMode = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getRingerMode();
            int i9 = ~ringerMode;
            int i10 = 1617556920 + (((~((-916809197) | i9)) | 238781336) * (-90)) + (((~((-916809197) | ringerMode)) | (-1052764157)) * (-45)) + (((~(ringerMode | (-238781337))) | (-916809197) | (~(i9 | 238781336))) * 45) + 647664909;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr2[0])[0] = i12 ^ (i12 << 5);
        } else {
            Object[] objArr10 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_set).substring(0, 1).codePointAt(0) - 62, new char[]{64984, 44348, 58091, 879, 46081, 39072, 37428, 23132, 11686, 18038, 15331, 55560, 36905, 44046, 7605, 54839}, objArr10);
            Class<?> cls2 = Class.forName((String) objArr10[0]);
            Object[] objArr11 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_paused).substring(0, 14).length() + 2, new char[]{61437, 23447, 26204, 36507, 7504, 10743, 10076, 9470, 17296, 44037, 3595, 40281, 26437, 23750, 13098, 44690}, objArr11);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr11[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr12 = {988739537};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", ""), TextUtils.getTrimmedLength("") + 1188, (KeyEvent.getMaxKeyCode() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr13 = {Integer.valueOf(iIntValue), 0, 647664909, ((Constructor) objColorUtils4).newInstance(objArr12), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    int i13 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
                    int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 35;
                    Object[] objArr14 = new Object[1];
                    a(r10[15], (byte) (-$$a[18]), r10[8], objArr14);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, i13, fadingEdgeLength, -905420359, false, (String) objArr14[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.getDefaultSize(0, 0), KeyEvent.keyCodeFromString("") + 1090, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 51), Boolean.TYPE});
                }
                Object[] objArr15 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr13);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    int defaultSize = 872 - View.getDefaultSize(0, 0);
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 35;
                    Object[] objArr16 = new Object[1];
                    a(r8[15], (byte) (-$$a[18]), r8[8], objArr16);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, defaultSize, scrollDefaultDelay, 1224434860, false, (String) objArr16[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr15);
                try {
                    Object[] objArr17 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_invalid_not_allowed).substring(0, 3).codePointAt(0) - 46, new char[]{37428, 23132, 4186, 33572, 26700, 37093, 29505, 57251, 46715, 5664, 57788, 4982, 41042, 63155, 2243, 39463, 48314, 65119, 30911, 56929, 42133, 43563}, objArr17);
                    Class<?> cls3 = Class.forName((String) objArr17[0]);
                    Object[] objArr18 = new Object[1];
                    b(15 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), new char[]{16658, 27779, 57061, 26416, 37054, 30262, 55026, 26413, 14285, 38583, 17961, 36470, 24044, 41791, 33660, 852}, objArr18);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr18[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                        int iBlue = Color.blue(0) + 872;
                        int i14 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 35;
                        objArr = objArr15;
                        Object[] objArr19 = new Object[1];
                        a(r11[22], r11[15], (byte) (-$$a[18]), objArr19);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, iBlue, i14, -1719256914, false, (String) objArr19[0], null);
                    } else {
                        objArr = objArr15;
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char defaultSize2 = (char) View.getDefaultSize(0, 0);
                        int iRed = Color.red(0) + 872;
                        int i15 = 34 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                        byte[] bArr2 = $$a;
                        Object[] objArr20 = new Object[1];
                        a((byte) (-bArr2[34]), (byte) (-bArr2[23]), bArr2[15], objArr20);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(defaultSize2, iRed, i15, 573025130, false, (String) objArr20[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr2 = objArr;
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
        int i16 = ((int[]) objArr2[3])[0];
        int i17 = ((int[]) objArr2[2])[0];
        if (i17 == i16) {
            Object[] objArr21 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i18 = ((int[]) objArr2[0])[0];
            int i19 = ((int[]) objArr2[2])[0];
            int i20 = ((int[]) objArr2[3])[0];
            String[] strArr2 = (String[]) objArr2[1];
            int i21 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenWidthDp;
            int i22 = ~i21;
            int i23 = i18 + 739198432 + (((~((-272098237) | i22)) | 883492296) * MstManager.ERROR_SPAY_MST_NOT_PREPARED) + (((~(i21 | (-272098237))) | 270598536 | (~(884991996 | i22))) * (-301)) + ((~(i22 | 883492296)) * 301);
            int i24 = (i23 << 13) ^ i23;
            int i25 = i24 ^ (i24 >>> 17);
            ((int[]) objArr21[0])[0] = i25 ^ (i25 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr2[1];
            if (strArr3 != null) {
                int i26 = WakelockPlusApi + 71;
                ToggleMessageCompanion = i26 % 128;
                int i27 = 2;
                int i28 = i26 % 2;
                int i29 = 0;
                while (i29 < strArr3.length) {
                    int i30 = WakelockPlusApi + 95;
                    ToggleMessageCompanion = i30 % 128;
                    if (i30 % i27 != 0) {
                        arrayList.add(strArr3[i29]);
                        i29 += 79;
                    } else {
                        arrayList.add(strArr3[i29]);
                        i29++;
                    }
                    i27 = 2;
                }
            }
            int[] iArr = new int[i17];
            int i31 = i17 - 1;
            iArr[i31] = 1;
            Toast.makeText((Context) null, iArr[((i17 * i31) % 2) - 1], 1).show();
            Object[] objArr22 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i32 = ((int[]) objArr2[0])[0];
            int i33 = ((int[]) objArr2[2])[0];
            int i34 = ((int[]) objArr2[3])[0];
            String[] strArr4 = (String[]) objArr2[1];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i35 = i32 + 1908815520 + (((~((-977035760) | iFreeMemory)) | 170131845) * 345) + (((~((-977035760) | (~iFreeMemory))) | 8422928) * 345) + ((~(iFreeMemory | (-170131846))) * 345);
            int i36 = (i35 << 13) ^ i35;
            int i37 = i36 ^ (i36 >>> 17);
            ((int[]) objArr22[0])[0] = i37 ^ (i37 << 5);
        }
        textView.setText(resources.getString(i2, objArr3));
        getAnalytics().IsEnabledMessage(this);
    }

    @Override // br.com.xp.base.BaseActivity, br.com.xp.base.BaseMvpView
    public final void showLoading() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion().IsEnabledMessageCompanion.setLoading(true);
        int i4 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, br.com.xp.base.BaseMvpView
    public final void hideLoading() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion().IsEnabledMessageCompanion.setLoading(false);
        int i4 = ToggleMessageCompanion + 53;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.signature.forget.domain.ForgotSignatureContract.IView
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
        SomaLoadingButton somaLoadingButton = IsEnabledMessageCompanion().IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        String string = getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string, "");
        XPSnackBar.IsEnabledMessage(somaLoadingButton, string, 0, 1).show();
        int i4 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
    }

    @Override // br.com.xp.signature.forget.domain.ForgotSignatureContract.IView
    public final void FlutterError() {
        SomaLoadingButton somaLoadingButton;
        String string;
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 75;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
            SomaLoadingButton somaLoadingButton2 = IsEnabledMessageCompanion().IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaLoadingButton2, "");
            somaLoadingButton = somaLoadingButton2;
            string = getString(R.string.IsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(string, "");
            i = 1;
        } else {
            XPSnackBar xPSnackBar2 = XPSnackBar.INSTANCE;
            SomaLoadingButton somaLoadingButton3 = IsEnabledMessageCompanion().IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaLoadingButton3, "");
            somaLoadingButton = somaLoadingButton3;
            string = getString(R.string.IsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(string, "");
            i = 0;
        }
        XPSnackBar.IsEnabledMessage(somaLoadingButton, string, i, i).show();
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
            int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 873;
            int i4 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[34]), (byte) (-bArr[23]), bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, iLastIndexOf, i4, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(22 - TextUtils.getCapsMode("", 0, 0), new char[]{37428, 23132, 4186, 33572, 26700, 37093, 29505, 57251, 46715, 5664, 57788, 4982, 41042, 63155, 2243, 39463, 48314, 65119, 30911, 56929, 42133, 43563}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, new char[]{16658, 27779, 57061, 26416, 37054, 30262, 55026, 26413, 14285, 38583, 17961, 36470, 24044, 41791, 33660, 852}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
            int trimmedLength = TextUtils.getTrimmedLength("") + 872;
            int offsetAfter = 35 - TextUtils.getOffsetAfter("", 0);
            Object[] objArr5 = new Object[1];
            a(r18[22], r18[15], (byte) (-$$a[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, trimmedLength, offsetAfter, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                int offsetAfter2 = TextUtils.getOffsetAfter("", 0) + 872;
                int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35;
                Object[] objArr6 = new Object[1];
                a(r6[15], (byte) (-$$a[18]), r6[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, offsetAfter2, minimumFlingVelocity, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_link_via).substring(7, 8).codePointAt(0) - 1695408180;
            int i7 = 723328228 + ((987684976 | iCodePointAt) * 614);
            int i8 = ~iCodePointAt;
            int i9 = ((i7 + ((((~((-927196299) | i8)) | 843243520) | (~(228394234 | i8))) * (-1228))) + (((~(i8 | 1071637754)) | (~((-83952779) | i8))) * 614)) - 1137141087;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2, new char[]{64984, 44348, 58091, 879, 46081, 39072, 37428, 23132, 11686, 18038, 15331, 55560, 36905, 44046, 7605, 54839}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(6) - 30, new char[]{61437, 23447, 26204, 36507, 7504, 10743, 10076, 9470, 17296, 44037, 3595, 40281, 26437, 23750, 13098, 44690}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-523999580};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.getGidForName("") + 1), 1189 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 32 - TextUtils.lastIndexOf("", '0'), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1137141087, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int jumpTapTimeout = 872 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                    int iIndexOf = 35 - TextUtils.indexOf("", "", 0, 0);
                    Object[] objArr12 = new Object[1];
                    a(r11[15], (byte) (-$$a[18]), r11[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, jumpTapTimeout, iIndexOf, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.MeasureSpec.makeMeasureSpec(0, 0), 1090 - Color.alpha(0), 52 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    int iMakeMeasureSpec = 872 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    int iMyPid = 35 - (Process.myPid() >> 22);
                    byte[] bArr2 = $$a;
                    byte b = bArr2[15];
                    byte b2 = (byte) (-bArr2[18]);
                    byte b3 = bArr2[8];
                    Object[] objArr13 = new Object[1];
                    a(b, b2, b3, objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c, iMakeMeasureSpec, iMyPid, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, new char[]{37428, 23132, 4186, 33572, 26700, 37093, 29505, 57251, 46715, 5664, 57788, 4982, 41042, 63155, 2243, 39463, 48314, 65119, 30911, 56929, 42133, 43563}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, new char[]{16658, 27779, 57061, 26416, 37054, 30262, 55026, 26413, 14285, 38583, 17961, 36470, 24044, 41791, 33660, 852}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c2 = (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                        int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 872;
                        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 35;
                        Object[] objArr16 = new Object[1];
                        a(r9[22], r9[15], (byte) (-$$a[18]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c2, longPressTimeout, packedPositionGroup, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char size = (char) View.MeasureSpec.getSize(0);
                        int iResolveSizeAndState = 872 - View.resolveSizeAndState(0, 0, 0);
                        int offsetAfter3 = TextUtils.getOffsetAfter("", 0) + 35;
                        byte[] bArr3 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr3[34]), (byte) (-bArr3[23]), bArr3[15], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(size, iResolveSizeAndState, offsetAfter3, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        int i12 = ((int[]) objArr[3])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 == i12) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i14 = ((int[]) objArr[0])[0];
            int i15 = ((int[]) objArr[2])[0];
            int i16 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i17 = (-49394408) + (((~((-123443390) | iIdentityHashCode)) | (-1032147144)) * (-318));
            int i18 = ~((-1032147144) | iIdentityHashCode);
            int i19 = ~iIdentityHashCode;
            int i20 = i14 + i17 + ((i18 | (~(1071634687 | i19))) * 318) + (((~(iIdentityHashCode | 1071634687)) | (~((-948191299) | i19))) * 318);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr18[0])[0] = i22 ^ (i22 << 5);
            int i23 = ToggleMessageCompanion + 103;
            WakelockPlusApi = i23 % 128;
            int i24 = i23 % 2;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        throw new RuntimeException(String.valueOf(i13));
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ForgotSignatureActivity forgotSignatureActivity = (ForgotSignatureActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        int i5 = WakelockPlusApi + 65;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 20 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ForgotSignatureActivity forgotSignatureActivity = (ForgotSignatureActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onStart();
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 1;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 70 / 0;
        }
        return null;
    }

    static void IsEnabledMessage() {
        ColorUtilsCompanion = (char) 53611;
        FlutterError = (char) 63091;
        IsEnabledMessage = (char) 46417;
        IsEnabledMessageCompanion = (char) 19490;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        IsEnabledMessage(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), StockMarketManagerImp$$ExternalSyntheticLambda5.IsEnabledMessage(), -1142111505, 1142111506, StockMarketManagerImp$$ExternalSyntheticLambda5.IsEnabledMessage(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{this});
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        IsEnabledMessage((-1560489922) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour_24h_suffix).substring(0, 7).length(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -724392558, 724392558, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{this});
    }

    public final void setPresenter(ForgotSignaturePresenter forgotSignaturePresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(forgotSignaturePresenter, "");
        this.presenter = forgotSignaturePresenter;
        int i4 = WakelockPlusApi + 89;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setBrandsRepository(XpIncBrandsRepository xpIncBrandsRepository) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.brandsRepository = xpIncBrandsRepository;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 85;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAnalytics(SignatureAnalytics signatureAnalytics) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signatureAnalytics, "");
        this.analytics = signatureAnalytics;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 9;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ void IsEnabledMessage(ForgotSignatureActivity forgotSignatureActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(forgotSignatureActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 69;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(ForgotSignatureActivity forgotSignatureActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(forgotSignatureActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 41;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 63 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        Messages_gKt = 0;
        IsEnabledMessage();
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 121;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$tHmg9h5jgKP9i4-mY6o_jLamdNQ, reason: not valid java name */
    public static /* synthetic */ void m429$r8$lambda$tHmg9h5jgKP9i4mY6o_jLamdNQ(ForgotSignatureActivity forgotSignatureActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(forgotSignatureActivity, view);
        int i4 = ToggleMessageCompanion + 99;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$LkT0Zt0_Loc_3HR7acW9s_jW6cE(ForgotSignatureActivity forgotSignatureActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(forgotSignatureActivity, view);
        int i4 = WakelockPlusApi + 7;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 44 / 0;
        }
    }
}
