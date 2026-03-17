package br.com.xp.signature.screen.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.rico.mobile.R;
import br.com.xp.base.BaseActivity;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.components.keyboard.view.KeyboardListener;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.signature.databinding.ActivityElectronicSignatureBinding;
import br.com.xp.signature.screen.data.ElectronicSignatureAnalytics;
import br.com.xp.signature.screen.domain.ElectronicSignatureContract;
import br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockLabelValueSkeletonBinding;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.android.gms.internal.measurement.zzee;
import com.google.android.material.snackbar.Snackbar;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.textfield.SomaEditText;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 /2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001/B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\u0005J\u001d\u0010\u000e\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0005J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u0005R\"\u0010\u001e\u001a\u00020\u001d8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001b\u0010\u000e\u001a\u00020+8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010."}, d2 = {"Lbr/com/xp/signature/screen/presentation/ElectronicSignatureActivity;", "Lbr/com/xp/base/BaseActivity;", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IView;", "Lbr/com/xp/components/keyboard/view/KeyboardListener;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "", "Lbr/com/xp/components/keyboard/model/Key;", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "ColorUtils", "", "FlutterError", "(Ljava/lang/String;)V", "IsEnabledMessage", "showLoading", "ColorUtilsCompanion", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "hideLoadingNow", "Lbr/com/xp/signature/screen/presentation/ElectronicSignaturePresenter;", "presenter", "Lbr/com/xp/signature/screen/presentation/ElectronicSignaturePresenter;", "getPresenter", "()Lbr/com/xp/signature/screen/presentation/ElectronicSignaturePresenter;", "setPresenter", "(Lbr/com/xp/signature/screen/presentation/ElectronicSignaturePresenter;)V", "Lbr/com/xp/signature/screen/data/ElectronicSignatureAnalytics;", "analytics", "Lbr/com/xp/signature/screen/data/ElectronicSignatureAnalytics;", "getAnalytics", "()Lbr/com/xp/signature/screen/data/ElectronicSignatureAnalytics;", "setAnalytics", "(Lbr/com/xp/signature/screen/data/ElectronicSignatureAnalytics;)V", "Lbr/com/xp/signature/databinding/ActivityElectronicSignatureBinding;", "Lkotlin/Lazy;", "ToggleMessage", "()Lbr/com/xp/signature/databinding/ActivityElectronicSignatureBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ElectronicSignatureActivity extends BaseActivity implements ElectronicSignatureContract.IView, KeyboardListener {
    private static char[] ColorUtils;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static boolean IsEnabledMessage;
    private static boolean IsEnabledMessageCompanion;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    @Inject
    public ElectronicSignatureAnalytics analytics;

    @Inject
    public ElectronicSignaturePresenter presenter;
    private static final byte[] $$c = {49, Ascii.NAK, Ascii.ETB, -6};
    private static final int $$d = 26;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {1, -118, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.DC4, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 73;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int ToggleMessage = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, int r7, byte r8) {
        /*
            byte[] r0 = br.com.xp.signature.screen.presentation.ElectronicSignatureActivity.$$c
            int r6 = r6 * 3
            int r6 = r6 + 117
            int r7 = r7 * 3
            int r7 = 4 - r7
            int r8 = r8 * 2
            int r8 = 1 - r8
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r7
            r6 = r8
            r4 = r2
            goto L2b
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r7]
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2b:
            int r6 = r6 + r7
            int r7 = r3 + 1
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.signature.screen.presentation.ElectronicSignatureActivity.$$e(byte, int, byte):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = i7 | i4;
        int i11 = (~i10) | i9;
        int i12 = ~i4;
        int i13 = (~(i6 | i10)) | (~(i8 | i12)) | (~(i12 | i3));
        int i14 = i3 + i4 + i5 + ((-1017789379) * i2) + (461141949 * i);
        int i15 = i14 * i14;
        int i16 = ((-551480932) * i3) + 431816704 + ((-1613042074) * i4) + ((-1061561142) * i11) + (i13 * (-1616703077)) + ((-1616703077) * i9) + (1065222144 * i5) + ((-1727660032) * i2) + (1912995840 * i) + ((-1005256704) * i15);
        int i17 = ((i3 * (-1063000396)) - 360994079) + (i4 * (-1063001374)) + (i11 * (-978)) + (i13 * 489) + (i9 * 489) + (i5 * (-1063000885)) + (i2 * (-90181537)) + (i * (-1548859681)) + (i15 * 816250880);
        int i18 = i16 + (i17 * i17 * 1493368832);
        return i18 != 1 ? i18 != 2 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    private static void a(int i, short s, byte b, Object[] objArr) {
        int i2 = s + 4;
        byte[] bArr = $$a;
        int i3 = (b * 3) + 67;
        byte[] bArr2 = new byte[i + 10];
        int i4 = i + 9;
        int i5 = -1;
        if (bArr == null) {
            i3 = i2 + i3;
            i2 = i2;
        }
        while (true) {
            int i6 = i2 + 1;
            i5++;
            bArr2[i5] = (byte) i3;
            if (i5 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i3 += bArr[i6];
                i2 = i6;
            }
        }
    }

    public ElectronicSignatureActivity() {
        final ElectronicSignatureActivity electronicSignatureActivity = this;
        this.IsEnabledMessageCompanion = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ActivityElectronicSignatureBinding>() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignatureActivity$special$$inlined$viewBinding$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.viewbinding.ViewBinding, br.com.xp.signature.databinding.ActivityElectronicSignatureBinding] */
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ActivityElectronicSignatureBinding invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 73;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                ?? ColorUtils2 = ColorUtils();
                if (i3 != 0) {
                    int i4 = 62 / 0;
                }
                return ColorUtils2;
            }

            private ActivityElectronicSignatureBinding ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    LayoutInflater layoutInflater = electronicSignatureActivity.getLayoutInflater();
                    Intrinsics.checkNotNullExpressionValue(layoutInflater, "");
                    ActivityElectronicSignatureBinding.ColorUtilsCompanion(layoutInflater);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                LayoutInflater layoutInflater2 = electronicSignatureActivity.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater2, "");
                ActivityElectronicSignatureBinding activityElectronicSignatureBindingColorUtilsCompanion = ActivityElectronicSignatureBinding.ColorUtilsCompanion(layoutInflater2);
                int i3 = IsEnabledMessageCompanion + 31;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 84 / 0;
                }
                return activityElectronicSignatureBindingColorUtilsCompanion;
            }
        });
    }

    public static final /* synthetic */ ActivityElectronicSignatureBinding access$getBinding(ElectronicSignatureActivity electronicSignatureActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzee.ColorUtils();
        Object obj = null;
        ActivityElectronicSignatureBinding activityElectronicSignatureBinding = (ActivityElectronicSignatureBinding) ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 704336199, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils, new Object[]{electronicSignatureActivity});
        int i4 = WakelockPlusApi + 99;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return activityElectronicSignatureBinding;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xp.signature.screen.presentation.ElectronicSignatureActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lbr/com/xp/signature/screen/presentation/ElectronicSignatureActivity$Companion;", "", "<init>", "()V", "BUNDLE_RETURN_VALUE", "", "BUNDLE_SCREEN_NAME", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "fromScreenName", "signature_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static /* synthetic */ Intent newInstance$default(Companion companion, Context context, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 35;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0 ? (i & 2) != 0 : (i & 5) != 0) {
                str = null;
            }
            Intent intentIsEnabledMessage = IsEnabledMessage(context, str);
            int i4 = IsEnabledMessage + 31;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return intentIsEnabledMessage;
            }
            throw null;
        }

        public static Intent IsEnabledMessage(Context context, String str) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            Intent intentPutExtra = new Intent(context, (Class<?>) ElectronicSignatureActivity.class).putExtra("screenValue", str);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return intentPutExtra;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final ElectronicSignaturePresenter getPresenter() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 63;
        WakelockPlusApi = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        ElectronicSignaturePresenter electronicSignaturePresenter = this.presenter;
        if (electronicSignaturePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 37;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return electronicSignaturePresenter;
        }
        obj.hashCode();
        throw null;
    }

    public final ElectronicSignatureAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 27;
        WakelockPlusApi = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        ElectronicSignatureAnalytics electronicSignatureAnalytics = this.analytics;
        if (electronicSignatureAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 87;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return electronicSignatureAnalytics;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ElectronicSignatureActivity electronicSignatureActivity = (ElectronicSignatureActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityElectronicSignatureBinding activityElectronicSignatureBinding = (ActivityElectronicSignatureBinding) electronicSignatureActivity.IsEnabledMessageCompanion.getValue();
        int i4 = ToggleMessage + 93;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
        return activityElectronicSignatureBinding;
    }

    private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr2 = ColorUtils;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i3 = $11 + 63;
            $10 = i3 % 128;
            int i4 = i3 % 2;
            for (int i5 = 0; i5 < length; i5++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i5])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (37382 - ((Process.getThreadPriority(0) + 20) >> 6)), 2474 - TextUtils.getOffsetAfter("", 0), 42 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr3[i5] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(ColorUtilsCompanion)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.myPid() >> 22) + 1429), 574 - (ViewConfiguration.getWindowTouchSlop() >> 8), TextUtils.lastIndexOf("", '0') + 30, 682327705, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
        int i6 = 278207165;
        if (IsEnabledMessage) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
            char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                try {
                    Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(i6);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf("", "", 0, 0) + 46848), TextUtils.getCapsMode("", 0, 0) + 74, 29 - MotionEvent.axisFromString(""), -349796487, false, "y", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils3).invoke(null, objArr4);
                    i6 = 278207165;
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (IsEnabledMessageCompanion) {
            int i7 = $11 + 79;
            $10 = i7 % 128;
            int i8 = i7 % 2;
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (46847 - ((byte) KeyEvent.getModifierMetaStateMask())), 75 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 29 - TextUtils.lastIndexOf("", '0', 0), -349796487, false, "y", new Class[]{Object.class, Object.class});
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
            cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
        }
        String str = new String(cArr6);
        int i9 = $10 + 53;
        $11 = i9 % 128;
        if (i9 % 2 != 0) {
            objArr[0] = str;
        } else {
            int i10 = 92 / 0;
            objArr[0] = str;
        }
    }

    private static final void ColorUtils(ElectronicSignatureActivity electronicSignatureActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(electronicSignatureActivity, "");
        Intent intent = new Intent();
        int iColorUtils = zzee.ColorUtils();
        intent.putParcelableArrayListExtra("returnValue", new ArrayList<>(((ActivityElectronicSignatureBinding) ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 704336199, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils, new Object[]{electronicSignatureActivity})).ColorUtilsCompanion.IsEnabledMessage()));
        electronicSignatureActivity.setResult(-1, intent);
        electronicSignatureActivity.finish();
        int i2 = ToggleMessage + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        Object[] objArr;
        char c;
        char c2;
        int i = 2 % 2;
        super.onCreate(p0);
        int iColorUtils = zzee.ColorUtils();
        setContentView(((ActivityElectronicSignatureBinding) ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 704336199, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils, new Object[]{this})).FlutterError());
        ColorUtils();
        int iColorUtils2 = zzee.ColorUtils();
        ((ActivityElectronicSignatureBinding) ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 704336199, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils2, new Object[]{this})).ColorUtilsCompanion.setListener(this);
        int iColorUtils3 = zzee.ColorUtils();
        setSupportActionBar(((ActivityElectronicSignatureBinding) ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 704336199, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils3, new Object[]{this})).ToggleMessageCompanion);
        setToolbarTitle("Assinatura eletrônica");
        getPresenter().attachView();
        int iColorUtils4 = zzee.ColorUtils();
        ((ActivityElectronicSignatureBinding) ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 704336199, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils4, new Object[]{this})).FlutterError.setEnabled(false);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
            int edgeSlop = 872 - (ViewConfiguration.getEdgeSlop() >> 16);
            int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 36;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[23]), bArr[11], (byte) (-bArr[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, edgeSlop, iLastIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(null, ExpandableListView.getPackedPositionType(0L) + 127, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            int i2 = 871 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
            int i3 = 35 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
            byte[] bArr2 = $$a;
            byte b = bArr2[15];
            Object[] objArr5 = new Object[1];
            a(b, (byte) (-bArr2[12]), b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), i2, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = WakelockPlusApi + 47;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char size = (char) View.MeasureSpec.getSize(0);
                int i6 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 871;
                int iCombineMeasuredStates = 35 - View.combineMeasuredStates(0, 0);
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a((byte) (-bArr3[18]), (byte) (bArr3[33] + 1), bArr3[0], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(size, i6, iCombineMeasuredStates, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i9 = ((((537661792 | r4) | (~(313748498 | iIdentityHashCode))) * (-338)) - 1798317500) + (((~(iIdentityHashCode | 851410290)) | (~((-313748499) | (~iIdentityHashCode)))) * 338) + 1760458681;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            c2 = 3;
            c = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1080176586};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getFadingEdgeLength() >> 16), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1189, 33 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1760458681, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                    int i12 = 873 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                    int touchSlop = 35 - (ViewConfiguration.getTouchSlop() >> 8);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) (-bArr4[18]), (byte) (bArr4[33] + 1), bArr4[0], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, i12, touchSlop, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), View.MeasureSpec.getMode(0) + 1090, (-16777164) - Color.rgb(0, 0, 0)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0') + 1);
                    int deadChar = 872 - KeyEvent.getDeadChar(0, 0);
                    int i13 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34;
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-bArr5[18]), (byte) (bArr5[33] + 1), bArr5[0], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, deadChar, i13, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_share_sheet_copied_text).substring(0, 4).codePointAt(0) + 60, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_shareactionprovider_share_with).substring(7, 8).length() + 126, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c3 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 872;
                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 35;
                        byte[] bArr6 = $$a;
                        byte b2 = bArr6[15];
                        Object[] objArr16 = new Object[1];
                        a(b2, (byte) (-bArr6[12]), b2, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c3, jumpTapTimeout, absoluteGravity, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cRgb = (char) ((-16777216) - Color.rgb(0, 0, 0));
                        int jumpTapTimeout2 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 872;
                        int i14 = 36 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr7[23]), bArr7[11], (byte) (-bArr7[18]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, jumpTapTimeout2, i14, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i15 = WakelockPlusApi + 65;
                    ToggleMessage = i15 % 128;
                    c = 2;
                    int i16 = i15 % 2;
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
        int i17 = ((int[]) objArr[c2])[0];
        int i18 = ((int[]) objArr[c])[0];
        if (i18 == i17) {
            Object[] objArr18 = new Object[4];
            objArr18[0] = new int[1];
            objArr18[c] = new int[]{i};
            objArr18[3] = new int[]{i};
            int i19 = ((int[]) objArr[0])[0];
            int i20 = ((int[]) objArr[c])[0];
            int i21 = ((int[]) objArr[3])[0];
            objArr18[1] = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i22 = i19 + 1423385130 + (((~(iIdentityHashCode2 | 481814530)) | (-1019210115)) * 305) + (((~((~iIdentityHashCode2) | 481814530)) | (-673776003)) * 305);
            int i23 = (i22 << 13) ^ i22;
            int i24 = i23 ^ (i23 >>> 17);
            ((int[]) objArr18[0])[0] = i24 ^ (i24 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i25 = 0;
                while (i25 < strArr2.length) {
                    int i26 = ToggleMessage + 7;
                    WakelockPlusApi = i26 % 128;
                    if (i26 % 2 != 0) {
                        arrayList.add(strArr2[i25]);
                        i25 += 12;
                    } else {
                        arrayList.add(strArr2[i25]);
                        i25++;
                    }
                }
            }
            Toast.makeText((Context) null, i18 / (((i18 - 1) * i18) % 2), 0).show();
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i27 = ((int[]) objArr[0])[0];
            int i28 = ((int[]) objArr[2])[0];
            int i29 = ((int[]) objArr[3])[0];
            String[] strArr3 = (String[]) objArr[1];
            int i30 = (~System.identityHashCode(this)) | 1014296692;
            int i31 = i27 + 292600963 + (i30 * 495) + (((~i30) | 140570640) * 495);
            int i32 = (i31 << 13) ^ i31;
            int i33 = i32 ^ (i32 >>> 17);
            ((int[]) objArr19[0])[0] = i33 ^ (i33 << 5);
        }
        int iColorUtils5 = zzee.ColorUtils();
        ((ActivityElectronicSignatureBinding) ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 704336199, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils5, new Object[]{this})).FlutterError.addTextChangedListener(new TextWatcher() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignatureActivity.onCreate.1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p02, int p1, int p2, int p3) {
                boolean zFlutterError;
                int i34 = 2 % 2;
                int i35 = ColorUtils + 67;
                ColorUtilsCompanion = i35 % 128;
                int i36 = i35 % 2;
                SomaButton somaButton = ElectronicSignatureActivity.access$getBinding(ElectronicSignatureActivity.this).IsEnabledMessageCompanion;
                if (p02 != null) {
                    zFlutterError = KotlinExtensionsKt.FlutterError(p02);
                    int i37 = ColorUtilsCompanion + 101;
                    ColorUtils = i37 % 128;
                    int i38 = i37 % 2;
                } else {
                    zFlutterError = false;
                }
                somaButton.setEnabled(zFlutterError);
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p02, int p1, int p2, int p3) {
                int i34 = 2 % 2;
                int i35 = ColorUtils + 101;
                ColorUtilsCompanion = i35 % 128;
                int i36 = i35 % 2;
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p02) {
                int i34 = 2 % 2;
                int i35 = ColorUtils + 39;
                ColorUtilsCompanion = i35 % 128;
                if (i35 % 2 != 0) {
                    int i36 = 85 / 0;
                }
            }
        });
        int iColorUtils6 = zzee.ColorUtils();
        ((ActivityElectronicSignatureBinding) ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 704336199, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils6, new Object[]{this})).IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignatureActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i34 = 2 % 2;
                int i35 = IsEnabledMessageCompanion + 107;
                ColorUtils = i35 % 128;
                int i36 = i35 % 2;
                ElectronicSignatureActivity.m440$r8$lambda$q394mgXCGYET2DQ4VVavwPeXM8(this.ColorUtilsCompanion, view);
                if (i36 == 0) {
                    int i37 = 4 / 0;
                }
            }
        });
        int iColorUtils7 = zzee.ColorUtils();
        ((ActivityElectronicSignatureBinding) ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 704336199, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils7, new Object[]{this})).IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignatureActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i34 = 2 % 2;
                int i35 = IsEnabledMessageCompanion + 41;
                ColorUtilsCompanion = i35 % 128;
                int i36 = i35 % 2;
                ElectronicSignatureActivity.m441$r8$lambda$rScLXcT6lcraqdgePWPMqVXz0w(this.ColorUtils, view);
                if (i36 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final void ColorUtilsCompanion(ElectronicSignatureActivity electronicSignatureActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(electronicSignatureActivity, "");
        electronicSignatureActivity.getPresenter().ColorUtilsCompanion();
        int i4 = ToggleMessage + 1;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        String string;
        Bundle extras;
        ElectronicSignatureActivity electronicSignatureActivity = (ElectronicSignatureActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        ElectronicSignatureAnalytics analytics = electronicSignatureActivity.getAnalytics();
        ElectronicSignatureActivity electronicSignatureActivity2 = electronicSignatureActivity;
        Intent intent = electronicSignatureActivity.getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            int i4 = WakelockPlusApi + 83;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            string = null;
        } else {
            string = extras.getString("screenValue");
        }
        if (string == null) {
            int i6 = ToggleMessage + 97;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            string = "";
        }
        analytics.ColorUtilsCompanion(electronicSignatureActivity2, string);
        return null;
    }

    @Override // br.com.xp.signature.screen.domain.ElectronicSignatureContract.IView
    public final void IsEnabledMessageCompanion(List<Key> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iColorUtils = zzee.ColorUtils();
        ((ActivityElectronicSignatureBinding) ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 704336199, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils, new Object[]{this})).ColorUtilsCompanion.setKeyList(p0);
        int iColorUtils2 = zzee.ColorUtils();
        ((ActivityElectronicSignatureBinding) ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 704336199, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils2, new Object[]{this})).ColorUtilsCompanion.setStatusAndNotify(1);
        int i4 = ToggleMessage + 47;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.signature.screen.domain.ElectronicSignatureContract.IView
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtils = zzee.ColorUtils();
            ((ActivityElectronicSignatureBinding) ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 704336199, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils, new Object[]{this})).ColorUtilsCompanion.setStatusAndNotify(5);
            return;
        }
        int iColorUtils2 = zzee.ColorUtils();
        ((ActivityElectronicSignatureBinding) ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 704336199, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils2, new Object[]{this})).ColorUtilsCompanion.setStatusAndNotify(3);
    }

    @Override // br.com.xp.signature.screen.domain.ElectronicSignatureContract.IView
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzee.ColorUtils();
        ((ActivityElectronicSignatureBinding) ColorUtilsCompanion(704336199 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils, new Object[]{this})).ColorUtilsCompanion.setStatusAndNotify(0);
        int i4 = WakelockPlusApi + 109;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.components.keyboard.view.KeyboardListener
    public final void FlutterError(String p0) throws IOException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iColorUtils = zzee.ColorUtils();
        SomaEditText somaEditText = ((ActivityElectronicSignatureBinding) ColorUtilsCompanion(704336199 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils, new Object[]{this})).FlutterError;
        String str = p0;
        StringBuilder sb = new StringBuilder();
        int i2 = WakelockPlusApi + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (!CharsKt.isWhitespace(cCharAt)) {
                int i5 = ToggleMessage + 55;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        somaEditText.setText(string);
    }

    @Override // br.com.xp.components.keyboard.view.KeyboardListener
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        getPresenter().attachView();
        int i4 = ToggleMessage + 77;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
    }

    @Override // br.com.xp.signature.screen.domain.ElectronicSignatureContract.IView
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzee.ColorUtils();
        Snackbar.make(((ActivityElectronicSignatureBinding) ColorUtilsCompanion(704336199 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils, new Object[]{this})).ColorUtilsCompanion, getString(br.com.xp.signature.R.string.IsEnabledMessageCompanion), 0).show();
        int i4 = ToggleMessage + 35;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.signature.screen.domain.ElectronicSignatureContract.IView
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzee.ColorUtils();
        Snackbar.make(((ActivityElectronicSignatureBinding) ColorUtilsCompanion(704336199 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), iColorUtils, new Object[]{this})).ColorUtilsCompanion, getString(br.com.xp.signature.R.string.FlutterError), 0).show();
        int i4 = ToggleMessage + 97;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        ToggleMessage = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Callback.onOptionsItemSelected_enter(item);
                Intrinsics.checkNotNullParameter(item, "");
                item.getItemId();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Callback.onOptionsItemSelected_enter(item);
            Intrinsics.checkNotNullParameter(item, "");
            if (item.getItemId() == 16908332) {
                getAnalytics().IsEnabledMessageCompanion("assinatura eletronica", "fechar");
                setResult(0, new Intent());
                finish();
                int i3 = ToggleMessage + 9;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
            }
            return true;
        } finally {
            Callback.onOptionsItemSelected_exit();
        }
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        char c2;
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 872;
            int pressedStateDuration = 35 - (ViewConfiguration.getPressedStateDuration() >> 16);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[23]), bArr[11], (byte) (-bArr[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), packedPositionType, pressedStateDuration, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(null, 127 - (ViewConfiguration.getScrollBarSize() >> 8), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(null, 127 - (ViewConfiguration.getEdgeSlop() >> 16), new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            int iArgb = Color.argb(0, 0, 0, 0) + 872;
            int gidForName = Process.getGidForName("") + 36;
            byte[] bArr2 = $$a;
            byte b = bArr2[15];
            Object[] objArr5 = new Object[1];
            a(b, (byte) (-bArr2[12]), b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, iArgb, gidForName, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0));
                int i4 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 871;
                int iRed = Color.red(0) + 35;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a((byte) (-bArr3[18]), (byte) (bArr3[33] + 1), bArr3[0], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i4, iRed, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i7 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenHeightDp;
            int i8 = (-1926353216) + (((~((~i7) | (-990114389))) | 165476144) * (-235)) + (((~((-990114389) | i7)) | 165476144) * (-470)) + (((~(i7 | (-839057477))) | 14419232) * 235) + 1029666873;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
            c2 = 3;
            c = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(null, 127 - TextUtils.getOffsetAfter("", 0), new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {297811112};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 1188 - (Process.myPid() >> 22), Drawable.resolveOpacity(0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1029666873, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                    int i11 = 872 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    int i12 = 35 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) (-bArr4[18]), (byte) (bArr4[33] + 1), bArr4[0], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, i11, i12, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getPressedStateDuration() >> 16), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1090, 52 - (ViewConfiguration.getPressedStateDuration() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cRgb = (char) ((-16777216) - Color.rgb(0, 0, 0));
                    int iArgb2 = Color.argb(0, 0, 0, 0) + 872;
                    int i13 = 36 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-bArr5[18]), (byte) (bArr5[33] + 1), bArr5[0], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, iArgb2, i13, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_dialog_touch_sensor).substring(0, 2).codePointAt(1) + 16, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(null, 127 - (ViewConfiguration.getScrollBarSize() >> 8), new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 872;
                        int iResolveSizeAndState2 = View.resolveSizeAndState(0, 0, 0) + 35;
                        byte[] bArr6 = $$a;
                        byte b2 = bArr6[15];
                        Object[] objArr16 = new Object[1];
                        a(b2, (byte) (-bArr6[12]), b2, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, iResolveSizeAndState, iResolveSizeAndState2, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
                        int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 872;
                        int i14 = 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr7[23]), bArr7[11], (byte) (-bArr7[18]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, edgeSlop, i14, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i15 = WakelockPlusApi + 9;
                    ToggleMessage = i15 % 128;
                    c = 2;
                    int i16 = i15 % 2;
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
        if (((int[]) objArr[c])[0] != ((int[]) objArr[c2])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            int i17 = ToggleMessage + 43;
            WakelockPlusApi = i17 % 128;
            int i18 = i17 % 2;
            for (String str : strArr2) {
                arrayList.add(str);
            }
            throw null;
        }
        Object[] objArr18 = new Object[4];
        objArr18[0] = new int[1];
        objArr18[c] = new int[]{i};
        objArr18[3] = new int[]{i};
        int i19 = ((int[]) objArr[0])[0];
        int i20 = ((int[]) objArr[c])[0];
        int i21 = ((int[]) objArr[3])[0];
        objArr18[1] = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i22 = ~iIdentityHashCode;
        int i23 = i19 + (-1595441432) + (((~((-292202913) | i22)) | 863387620) * 519) + (((~(i22 | (-557057))) | (~(863944676 | iIdentityHashCode))) * AppToAppConstants.ERROR_AUTH_CODE_MAX_TRY_REACHED) + (((~(iIdentityHashCode | 863387620)) | 292202912) * 519);
        int i24 = (i23 << 13) ^ i23;
        int i25 = i24 ^ (i24 >>> 17);
        ((int[]) objArr18[0])[0] = i25 ^ (i25 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ElectronicSignatureActivity electronicSignatureActivity = (ElectronicSignatureActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(electronicSignatureActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 77;
            WakelockPlusApi = i4 % 128;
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

    static void ToggleMessageCompanion() {
        ColorUtils = new char[]{36984, 36983, 36989, 36875, 36982, 36976, 37047, 36874, 36970, 36864, 36877, 36988, 36980, 36954, 36981, 36986, 36978, 36873, 36971, 36979, 36879, 36990, 36945, 36977};
        ColorUtilsCompanion = -1799253863;
        IsEnabledMessageCompanion = true;
        IsEnabledMessage = true;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        int i5 = WakelockPlusApi + 109;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ToggleMessage + 105;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, br.com.xp.base.BaseMvpView
    public final void showLoading() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setPresenter(ElectronicSignaturePresenter electronicSignaturePresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(electronicSignaturePresenter, "");
        this.presenter = electronicSignaturePresenter;
        int i4 = WakelockPlusApi + 39;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 14 / 0;
        }
    }

    public final void setAnalytics(ElectronicSignatureAnalytics electronicSignatureAnalytics) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(electronicSignatureAnalytics, "");
        this.analytics = electronicSignatureAnalytics;
        int i4 = ToggleMessage + 103;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 65 / 0;
        }
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int iFlutterError = SomaXpCardStockLabelValueSkeletonBinding.FlutterError();
        ColorUtilsCompanion(SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), zzee.ColorUtils(), -1692173317, 1692173319, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) - 577863567, iFlutterError, new Object[]{this});
    }

    @Override // br.com.xp.base.BaseActivity, br.com.xp.base.BaseMvpView
    public final void hideLoadingNow() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(ElectronicSignatureActivity electronicSignatureActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtilsCompanion(electronicSignatureActivity);
                Callback.onClick_exit();
                int i4 = 92 / 0;
            } else {
                ColorUtilsCompanion(electronicSignatureActivity);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(ElectronicSignatureActivity electronicSignatureActivity, View view) {
        int iColorUtils = zzee.ColorUtils();
        int iColorUtils2 = zzee.ColorUtils();
        ColorUtilsCompanion(zzee.ColorUtils(), zzee.ColorUtils(), -1236221160, 1236221160, iColorUtils2, iColorUtils, new Object[]{electronicSignatureActivity, view});
    }

    private final ActivityElectronicSignatureBinding ToggleMessage() {
        Object[] objArr = {this};
        return (ActivityElectronicSignatureBinding) ColorUtilsCompanion(704336199 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 1073689574, 1048387796, -1048387795, SomaXpCardStockLabelValueSkeletonBinding.FlutterError(), zzee.ColorUtils(), objArr);
    }

    static {
        ToggleMessageCompanion = 1;
        ToggleMessageCompanion();
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanion + 47;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 97 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$rScLXcT-6lcraqdgePWPMqVXz0w, reason: not valid java name */
    public static /* synthetic */ void m441$r8$lambda$rScLXcT6lcraqdgePWPMqVXz0w(ElectronicSignatureActivity electronicSignatureActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(electronicSignatureActivity, view);
        int i4 = ToggleMessage + 41;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$q39-4mgXCGYET2DQ4VVavwPeXM8, reason: not valid java name */
    public static /* synthetic */ void m440$r8$lambda$q394mgXCGYET2DQ4VVavwPeXM8(ElectronicSignatureActivity electronicSignatureActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzee.ColorUtils();
        int iColorUtils2 = zzee.ColorUtils();
        ColorUtilsCompanion(zzee.ColorUtils(), zzee.ColorUtils(), -1236221160, 1236221160, iColorUtils2, iColorUtils, new Object[]{electronicSignatureActivity, view});
        int i4 = ToggleMessage + 111;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }
}
