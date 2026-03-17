package br.com.xpinc.pix.pix_charge.nokeys.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda12;
import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.pix.pix_charge.databinding.ActivityEmptyKeysErrorBinding;
import br.com.xpinc.riskgenius.library.R;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanion;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003R\"\u0010\f\u001a\u00020\u000b8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/nokeys/presentation/PixChargeEmptyKeysErrorActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "ColorUtils", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "handler", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "getHandler", "()Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "setHandler", "(Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;)V", "Lbr/com/xpinc/pix/pix_charge/databinding/ActivityEmptyKeysErrorBinding;", "FlutterError", "Lbr/com/xpinc/pix/pix_charge/databinding/ActivityEmptyKeysErrorBinding;", "IsEnabledMessageCompanion", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeEmptyKeysErrorActivity extends BaseMvvmActivity {
    private static long ColorUtils;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityEmptyKeysErrorBinding IsEnabledMessageCompanion;

    @Inject
    public IPixIntentHandler handler;
    private static final byte[] $$c = {93, 63, -73, Ascii.CR};
    private static final int $$d = 245;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {118, 116, 82, -64, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 151;
    private static int ToggleMessage = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    private static String $$e(short s, int i, byte b) {
        int i2 = b * 4;
        int i3 = 3 - (s * 4);
        byte[] bArr = $$c;
        int i4 = (i * 2) + 97;
        byte[] bArr2 = new byte[i2 + 1];
        int i5 = -1;
        if (bArr == null) {
            i4 = (-i4) + i2;
            i5 = -1;
        }
        while (true) {
            int i6 = i5 + 1;
            i3++;
            bArr2[i6] = (byte) i4;
            if (i6 == i2) {
                return new String(bArr2, 0);
            }
            i4 = (-bArr[i3]) + i4;
            i5 = i6;
        }
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = ~i4;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = (~(i4 | i5)) | (~(i7 | i9));
        int i12 = ~(i9 | i3 | i5);
        int i13 = i3 + i5 + i2 + ((-194346734) * i6) + (9035316 * i);
        int i14 = i13 * i13;
        int i15 = (((-787818500) * i3) - 443744256) + ((-1492047866) * i5) + (352114683 * i10) + (i11 * (-352114683)) + ((-352114683) * i12) + ((-1139933184) * i2) + (1190920192 * i6) + (1456996352 * i) + ((-1774911488) * i14);
        int i16 = (i3 * 1174986172) + 1294669563 + (i5 * 1174986598) + (i10 * (-213)) + (i11 * 213) + (i12 * 213) + (i2 * 1174986385) + (i6 * (-1060063438)) + (i * 107475828) + (i14 * 168099840);
        return i15 + ((i16 * i16) * 40566784) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = 73 - r6
            int r8 = r8 * 3
            int r8 = 37 - r8
            byte[] r0 = br.com.xpinc.pix.pix_charge.nokeys.presentation.PixChargeEmptyKeysErrorActivity.$$a
            int r7 = r7 + 10
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r7
            r4 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            r3 = r0[r8]
        L26:
            int r8 = r8 + 1
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.nokeys.presentation.PixChargeEmptyKeysErrorActivity.a(short, byte, byte, java.lang.Object[]):void");
    }

    public final IPixIntentHandler getHandler() {
        int i = 2 % 2;
        IPixIntentHandler iPixIntentHandler = this.handler;
        if (iPixIntentHandler != null) {
            int i2 = ColorUtilsCompanion + 83;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 30 / 0;
            }
            return iPixIntentHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.pix.pix_charge.nokeys.presentation.PixChargeEmptyKeysErrorActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/nokeys/presentation/PixChargeEmptyKeysErrorActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/Intent;", "IsEnabledMessage", "(Landroid/content/Context;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static Intent IsEnabledMessage(Context p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) PixChargeEmptyKeysErrorActivity.class);
            int i2 = FlutterError + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        ActivityEmptyKeysErrorBinding activityEmptyKeysErrorBindingIsEnabledMessage = ActivityEmptyKeysErrorBinding.IsEnabledMessage(getLayoutInflater());
        this.IsEnabledMessageCompanion = activityEmptyKeysErrorBindingIsEnabledMessage;
        if (activityEmptyKeysErrorBindingIsEnabledMessage == null) {
            int i2 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessageCompanion + 11;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            activityEmptyKeysErrorBindingIsEnabledMessage = null;
        }
        View root = activityEmptyKeysErrorBindingIsEnabledMessage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        setContentView(root);
        ColorUtils(R.drawable.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_switch_to_year_selection).substring(6, 7).length() - 1675264726, -1508138675, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 545377218, new Object[]{this}, 1508138675, CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda12.IsEnabledMessage());
        int i6 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PixChargeEmptyKeysErrorActivity pixChargeEmptyKeysErrorActivity = (PixChargeEmptyKeysErrorActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            super.onBackPressed();
            pixChargeEmptyKeysErrorActivity.finish();
            return null;
        }
        super.onBackPressed();
        pixChargeEmptyKeysErrorActivity.finish();
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(PixChargeEmptyKeysErrorActivity pixChargeEmptyKeysErrorActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixChargeEmptyKeysErrorActivity, "");
        pixChargeEmptyKeysErrorActivity.onBackPressed();
        int i4 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final PixChargeEmptyKeysErrorActivity pixChargeEmptyKeysErrorActivity = (PixChargeEmptyKeysErrorActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            ActivityEmptyKeysErrorBinding activityEmptyKeysErrorBinding = pixChargeEmptyKeysErrorActivity.IsEnabledMessageCompanion;
            throw null;
        }
        ActivityEmptyKeysErrorBinding activityEmptyKeysErrorBinding2 = pixChargeEmptyKeysErrorActivity.IsEnabledMessageCompanion;
        if (activityEmptyKeysErrorBinding2 == null) {
            int i4 = i3 + 89;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityEmptyKeysErrorBinding2 = null;
        }
        activityEmptyKeysErrorBinding2.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.pix.pix_charge.nokeys.presentation.PixChargeEmptyKeysErrorActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 9;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                PixChargeEmptyKeysErrorActivity.ColorUtils(this.IsEnabledMessageCompanion, view);
                if (i7 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        ActivityEmptyKeysErrorBinding activityEmptyKeysErrorBinding3 = pixChargeEmptyKeysErrorActivity.IsEnabledMessageCompanion;
        if (activityEmptyKeysErrorBinding3 == null) {
            int i5 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityEmptyKeysErrorBinding3 = null;
        }
        activityEmptyKeysErrorBinding3.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.pix.pix_charge.nokeys.presentation.PixChargeEmptyKeysErrorActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = 2 % 2;
                int i8 = ColorUtils + 57;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    PixChargeEmptyKeysErrorActivity.IsEnabledMessage(this.IsEnabledMessageCompanion, view);
                    int i9 = 35 / 0;
                } else {
                    PixChargeEmptyKeysErrorActivity.IsEnabledMessage(this.IsEnabledMessageCompanion, view);
                }
                int i10 = ColorUtils + 107;
                IsEnabledMessage = i10 % 128;
                int i11 = i10 % 2;
            }
        });
        int i7 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 22 / 0;
        }
        return null;
    }

    private static final void ColorUtilsCompanion(PixChargeEmptyKeysErrorActivity pixChargeEmptyKeysErrorActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixChargeEmptyKeysErrorActivity, "");
        pixChargeEmptyKeysErrorActivity.getHandler().FlutterError(pixChargeEmptyKeysErrorActivity);
        pixChargeEmptyKeysErrorActivity.finish();
        int i4 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanion wakelockPlusApiCompanion = new WakelockPlusApiCompanion();
        char[] cArrIsEnabledMessage = WakelockPlusApiCompanion.IsEnabledMessage(ColorUtils ^ (-1117065236237390306L), cArr, i);
        wakelockPlusApiCompanion.IsEnabledMessageCompanion = 4;
        int i3 = $11 + 43;
        $10 = i3 % 128;
        int i4 = i3 % 2;
        while (wakelockPlusApiCompanion.IsEnabledMessageCompanion < cArrIsEnabledMessage.length) {
            int i5 = $10 + 67;
            $11 = i5 % 128;
            int i6 = i5 % 2;
            wakelockPlusApiCompanion.FlutterError = wakelockPlusApiCompanion.IsEnabledMessageCompanion - 4;
            int i7 = wakelockPlusApiCompanion.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Long.valueOf(cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion] ^ cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion % 4]), Long.valueOf(wakelockPlusApiCompanion.FlutterError), Long.valueOf(ColorUtils)};
                Object objColorUtils = ICustomTabsService.ColorUtils(557098457);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b + 1);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (54901 - ExpandableListView.getPackedPositionGroup(0L)), 602 - TextUtils.lastIndexOf("", '0'), 36 - View.MeasureSpec.getSize(0), -628672483, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE});
                }
                cArrIsEnabledMessage[i7] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                try {
                    Object[] objArr3 = {wakelockPlusApiCompanion, wakelockPlusApiCompanion};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1617390644);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (38272 - ExpandableListView.getPackedPositionType(0L)), 2762 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 41 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), -1680543248, false, $$e(b3, b4, b4), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils2).invoke(null, objArr3);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        objArr[0] = new String(cArrIsEnabledMessage, 4, cArrIsEnabledMessage.length - 4);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
            int iResolveSize = 872 - View.resolveSize(0, 0);
            int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0');
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], bArr[23], bArr[34], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, iResolveSize, iIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(1 - TextUtils.getOffsetAfter("", 0), new char[]{29071, 29166, 19553, 18230, 63701, 52182, 61123, 59919, 23812, 32578, 48103, 34167, 10280, 8772, 35009, 45302, 63322, 54944, 26047, 25572, 49778, 63932, 12987, 7810, 37272, 44272}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_action_mode_done).substring(1, 3).length() - 1, new char[]{57328, 57237, 2600, 381, 63522, 18608, 60977, 26987, 62311, 14597, 47888, 1645, 34397, 25629, 34932, 13239, 22837, 37109, 25945}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cAlpha = (char) Color.alpha(0);
            int size = View.MeasureSpec.getSize(0) + 872;
            int iIndexOf2 = 35 - TextUtils.indexOf("", "");
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[18], bArr2[15], bArr2[29], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, size, iIndexOf2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 872;
                int defaultSize = 35 - View.getDefaultSize(0, 0);
                byte[] bArr3 = $$a;
                byte b = bArr3[11];
                byte b2 = bArr3[18];
                byte b3 = bArr3[15];
                Object[] objArr6 = new Object[1];
                a(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, absoluteGravity, defaultSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i2 = ((int[]) objArr7[2])[0];
            int i3 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i4 = ~iFreeMemory;
            int i5 = (~((-662181850) | i4)) | 571475536 | (~(493408683 | i4));
            int i6 = (((1947510664 + (((~(iFreeMemory | (-402702371))) | i5) * 590)) + (i5 * (-1180))) + (((~((-493408684) | i4)) | (~(i4 | 662181849))) * 590)) - 66417152;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_quiz_with_title).substring(2, 3).codePointAt(0) + SpaySdk.ERROR_REGISTRATION_FAIL, new char[]{54783, 54677, 11899, 9507, 4376, 37063, 1820, 45325, 63797, 7506, 21039, 56870, 35920, 16396, 24945, 60365, 21280, 46258, 35939, 14589}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_ctrl_shortcut_label).substring(0, 5).codePointAt(0) - 66, new char[]{23057, 23160, 35310, 33459, 58431, 62792, 61992, 54413, 30337, 47815, 42781, 48062, 913, 59347, 38006, 36435, 56574, 4921, 31045, 23930}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1998443539};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getPressedStateDuration() >> 16), 1188 - (ViewConfiguration.getWindowTouchSlop() >> 8), 33 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -66417152, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    int i9 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 871;
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[11], bArr4[18], bArr4[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), i9, iKeyCodeFromString, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1089, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    int iArgb = Color.argb(0, 0, 0, 0) + 872;
                    int i10 = 34 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[11], bArr5[18], bArr5[15], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), iArgb, i10, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 34, new char[]{29071, 29166, 19553, 18230, 63701, 52182, 61123, 59919, 23812, 32578, 48103, 34167, 10280, 8772, 35009, 45302, 63322, 54944, 26047, 25572, 49778, 63932, 12987, 7810, 37272, 44272}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 34, new char[]{57328, 57237, 2600, 381, 63522, 18608, 60977, 26987, 62311, 14597, 47888, 1645, 34397, 25629, 34932, 13239, 22837, 37109, 25945}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char offsetAfter = (char) TextUtils.getOffsetAfter("", 0);
                        int packedPositionType = 872 - ExpandableListView.getPackedPositionType(0L);
                        int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0', 0, 0);
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[18], bArr6[15], bArr6[29], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(offsetAfter, packedPositionType, iLastIndexOf, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c2 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        int iGreen = Color.green(0) + 872;
                        int iLastIndexOf2 = 34 - TextUtils.lastIndexOf("", '0');
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[15], bArr7[23], bArr7[34], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c2, iGreen, iLastIndexOf2, 573025130, false, (String) objArr17[0], null);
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
        int i11 = ((int[]) objArr[3])[0];
        int i12 = ((int[]) objArr[2])[0];
        if (i12 == i11) {
            int i13 = IsEnabledMessageCompanion + 37;
            ColorUtilsCompanion = i13 % 128;
            int i14 = i13 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iNextInt = new Random().nextInt();
            int i18 = i15 + 445247396 + (((-1155437691) | iNextInt) * 376) + (((~((~iNextInt) | 81342183)) | (-1155514112)) * (-376)) + (((~(iNextInt | (-81342184))) | 1074248349) * 376);
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr18[0])[0] = i20 ^ (i20 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i21 = IsEnabledMessageCompanion + 55;
            ColorUtilsCompanion = i21 % 128;
            if (i21 % 2 != 0) {
                int i22 = 2 / 3;
            }
            for (String str : strArr3) {
                int i23 = IsEnabledMessageCompanion + 45;
                ColorUtilsCompanion = i23 % 128;
                int i24 = i23 % 2;
                arrayList.add(str);
            }
        }
        int[] iArr = new int[i12];
        int i25 = i12 - 1;
        iArr[i25] = 1;
        Toast.makeText((Context) null, iArr[((i12 * i25) % 2) - 1], 1).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i26 = ((int[]) objArr[0])[0];
        int i27 = ((int[]) objArr[2])[0];
        int i28 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_action_mode_done).substring(1, 3).length() - 1966930521;
        int i29 = ~length;
        int i30 = i26 + (-191707852) + (((~((-717481873) | i29)) | (-438108661) | (~(717481872 | length))) * (-564)) + ((~(length | (-270270565))) * 1128) + (((~((-438108661) | i29)) | (-987752437)) * 564);
        int i31 = (i30 << 13) ^ i30;
        int i32 = i31 ^ (i31 >>> 17);
        ((int[]) objArr19[0])[0] = i32 ^ (i32 << 5);
    }

    static void IsEnabledMessage() {
        ColorUtils = -6314827431737826009L;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            int i4 = 28 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setHandler(IPixIntentHandler iPixIntentHandler) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPixIntentHandler, "");
        this.handler = iPixIntentHandler;
        if (i3 == 0) {
            int i4 = 62 / 0;
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.biometric_prompt_message).substring(0, 4).codePointAt(2) + 1887487491;
        ColorUtils(R.drawable.ColorUtils(), R.drawable.ColorUtils(), 595868991, iCodePointAt, new Object[]{this}, -595868990, CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda12.IsEnabledMessage());
    }

    private final void ColorUtils() {
        ColorUtils(R.drawable.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_switch_to_year_selection).substring(6, 7).length() - 1675264726, -1508138675, (-545377218) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion, new Object[]{this}, 1508138675, CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda12.IsEnabledMessage());
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(PixChargeEmptyKeysErrorActivity pixChargeEmptyKeysErrorActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(pixChargeEmptyKeysErrorActivity);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 7;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(PixChargeEmptyKeysErrorActivity pixChargeEmptyKeysErrorActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(pixChargeEmptyKeysErrorActivity);
                Callback.onClick_exit();
                int i4 = 68 / 0;
            } else {
                FlutterError(pixChargeEmptyKeysErrorActivity);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        IsEnabledMessage = 0;
        IsEnabledMessage();
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 99;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(PixChargeEmptyKeysErrorActivity pixChargeEmptyKeysErrorActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(pixChargeEmptyKeysErrorActivity, view);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(PixChargeEmptyKeysErrorActivity pixChargeEmptyKeysErrorActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(pixChargeEmptyKeysErrorActivity, view);
        int i4 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
