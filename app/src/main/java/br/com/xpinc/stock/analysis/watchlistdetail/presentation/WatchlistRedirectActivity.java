package br.com.xpinc.stock.analysis.watchlistdetail.presentation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import dagger.android.support.DaggerAppCompatActivity;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistRedirectActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "remoteConfigRepository", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "getRemoteConfigRepository", "()Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "setRemoteConfigRepository", "(Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistRedirectActivity extends DaggerAppCompatActivity {

    @Inject
    public RemoteConfigRepository remoteConfigRepository;
    private static final byte[] $$c = {Ascii.CAN, -89, -40, -119};
    private static final int $$d = 82;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {104, 10, -30, -64, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 127;
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private static char[] FlutterError = {37052, 36939, 37041, 36943, 36938, 37044, 37003, 36942, 37038, 36932, 36929, 37040, 36936, 37022, 36937, 37054, 37046, 36941, 37039, 37047, 36931, 37042, 37013, 37045};
    private static int ColorUtils = -1799253795;
    private static boolean ColorUtilsCompanion = true;
    private static boolean IsEnabledMessageCompanion = true;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r5, byte r6, byte r7) {
        /*
            byte[] r0 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistRedirectActivity.$$c
            int r5 = r5 * 4
            int r1 = r5 + 1
            int r7 = r7 * 4
            int r7 = 4 - r7
            int r6 = r6 * 4
            int r6 = r6 + 117
            byte[] r1 = new byte[r1]
            r2 = -1
            if (r0 != 0) goto L16
            r3 = r2
            r2 = r7
            goto L2d
        L16:
            r4 = r7
            r7 = r6
            r6 = r4
        L19:
            int r2 = r2 + 1
            byte r3 = (byte) r7
            r1[r2] = r3
            if (r2 != r5) goto L27
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r1, r6)
            return r5
        L27:
            r3 = r0[r6]
            r4 = r2
            r2 = r6
            r6 = r3
            r3 = r4
        L2d:
            int r6 = -r6
            int r7 = r7 + r6
            int r6 = r2 + 1
            r2 = r3
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistRedirectActivity.$$e(byte, byte, byte):java.lang.String");
    }

    private static void a(byte b, short s, byte b2, Object[] objArr) {
        int i = (b2 * 3) + 67;
        int i2 = 36 - (b * 3);
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[25 - s];
        int i3 = 24 - s;
        int i4 = -1;
        if (bArr == null) {
            i = i2 + (-i3);
            i2 = i2;
        }
        while (true) {
            i4++;
            bArr2[i4] = (byte) i;
            if (i4 == i3) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            int i5 = i2 + 1;
            i += -bArr[i5];
            i2 = i5;
        }
    }

    @Inject
    public WatchlistRedirectActivity() {
    }

    public final RemoteConfigRepository getRemoteConfigRepository() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        RemoteConfigRepository remoteConfigRepository = this.remoteConfigRepository;
        if (remoteConfigRepository != null) {
            int i5 = i2 + 53;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            return remoteConfigRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i7 = Messages_gKt + 93;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr2 = FlutterError;
        if (cArr2 != null) {
            int i3 = $10;
            int i4 = i3 + 107;
            $11 = i4 % 128;
            int i5 = i4 % 2;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i6 = i3 + 51;
            $11 = i6 % 128;
            int i7 = i6 % 2;
            for (int i8 = 0; i8 < length; i8++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i8])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (37382 - Color.blue(0)), 2473 - MotionEvent.axisFromString(""), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 42, -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr3[i8] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(ColorUtils)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf("", "") + 1429), 622 - AndroidCharacter.getMirror('0'), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 29, 682327705, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
        if (IsEnabledMessageCompanion) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
            char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ExpandableListView.getPackedPositionChild(0L) + 46849), TextUtils.indexOf("", "", 0) + 74, 31 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (!ColorUtilsCompanion) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            int i9 = $10 + 93;
            $11 = i9 % 128;
            if (i9 % 2 == 0) {
                cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[wakelockPlusApiCompanioncodec2.IsEnabledMessage / wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] << i] - iIntValue);
                Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 46848), TextUtils.indexOf((CharSequence) "", '0', 0) + 75, (ViewConfiguration.getEdgeSlop() >> 16) + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            } else {
                cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                Object[] objArr6 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils5 == null) {
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (46848 - Color.alpha(0)), 74 - View.resolveSize(0, 0), 30 - KeyEvent.getDeadChar(0, 0), -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils5).invoke(null, objArr6);
            }
        }
        objArr[0] = new String(cArr6);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        Object[] objArr;
        char c;
        String str;
        Object[] objArr2;
        String queryParameter;
        String string;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            int iArgb = 872 - Color.argb(0, 0, 0, 0);
            int i2 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a(bArr[34], bArr[15], bArr[18], objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, iArgb, i2, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_period_toggle_description).substring(0, 5).length() + 122, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c2 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
            int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0', 0);
            int offsetBefore = TextUtils.getOffsetBefore("", 0) + 35;
            byte[] bArr2 = $$a;
            Object[] objArr6 = new Object[1];
            a(bArr2[29], bArr2[23], bArr2[15], objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, iIndexOf, offsetBefore, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = Messages_gKt + 113;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c3 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                int offsetBefore2 = TextUtils.getOffsetBefore("", 0) + 872;
                int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 35;
                byte[] bArr3 = $$a;
                Object[] objArr7 = new Object[1];
                a(bArr3[15], bArr3[7], bArr3[11], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c3, offsetBefore2, packedPositionType, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr8[2])[0];
            int i6 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int iNextInt = new Random().nextInt();
            int i7 = (((389693924 + ((((~(967876248 | iNextInt)) | (-1001447165)) | (~(187714284 | iNextInt))) * (-744))) + (((~iNextInt) | 154143368) * 744)) + ((iNextInt | 1001447164) * 744)) - 194296680;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            c = 3;
        } else {
            Object[] objArr9 = new Object[1];
            b(null, 128 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(1) + 13, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr11 = {-914550493};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1188, ImageFormat.getBitsPerPixel(0) + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -194296680, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                    int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 872;
                    int iRed = Color.red(0) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[15], bArr4[7], bArr4[11], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, maximumFlingVelocity, iRed, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TextUtils.indexOf((CharSequence) "", '0') + 1), TextUtils.lastIndexOf("", '0') + 1091, 52 - View.combineMeasuredStates(0, 0)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c4 = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                    int i10 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
                    int packedPositionType2 = 35 - ExpandableListView.getPackedPositionType(0L);
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[15], bArr5[7], bArr5[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c4, i10, packedPositionType2, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr15 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.generic_error_no_keyguard).substring(4, 6).codePointAt(1) + 27, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(10) + 16, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 872;
                        int jumpTapTimeout = 35 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr6[29], bArr6[23], bArr6[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, maxKeyCode, jumpTapTimeout, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char offsetAfter = (char) TextUtils.getOffsetAfter("", 0);
                        int offsetAfter2 = TextUtils.getOffsetAfter("", 0) + 872;
                        int scrollDefaultDelay = 35 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr7[34], bArr7[15], bArr7[18], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(offsetAfter, offsetAfter2, scrollDefaultDelay, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        }
        int i11 = ((int[]) objArr[c])[0];
        int i12 = ((int[]) objArr[2])[0];
        if (i12 == i11) {
            int i13 = Messages_gKt + 63;
            IsEnabledMessage = i13 % 128;
            int i14 = i13 % 2;
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i18 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().heightPixels;
            int i19 = ~i18;
            int i20 = ~(702299097 | i19);
            int i21 = i15 + (-44205676) + ((302023714 | i20) * (-712)) + (((~(i18 | 1004322811)) | (~(i19 | (-302023715)))) * (-712)) + (((-453291436) | i20) * 712);
            int i22 = (i21 << 13) ^ i21;
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr2[0])[0] = i23 ^ (i23 << 5);
            int i24 = IsEnabledMessage + 87;
            Messages_gKt = i24 % 128;
            if (i24 % 2 == 0) {
                int i25 = 5 / 4;
            }
            str = null;
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                int i26 = IsEnabledMessage + 23;
                Messages_gKt = i26 % 128;
                for (int i27 = i26 % 2 == 0 ? 1 : 0; i27 < strArr3.length; i27++) {
                    arrayList.add(strArr3[i27]);
                }
            }
            str = null;
            Toast.makeText((Context) null, i12 / (((i12 - 1) * i12) % 2), 0).show();
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i28 = ((int[]) objArr[0])[0];
            int i29 = ((int[]) objArr[2])[0];
            int i30 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int iNextInt2 = new Random().nextInt();
            int i31 = ~iNextInt2;
            int i32 = i28 + (-772642228) + (((~((-478339252) | i31)) | (~((-677251282) | iNextInt2))) * (-370)) + (((~(iNextInt2 | (-478339252))) | (~(i31 | (-677251282))) | (-1021241588)) * (-370)) + 97734488;
            int i33 = (i32 << 13) ^ i32;
            int i34 = i33 ^ (i33 >>> 17);
            ((int[]) objArr2[0])[0] = i34 ^ (i34 << 5);
            int i35 = IsEnabledMessage + 21;
            Messages_gKt = i35 % 128;
            if (i35 % 2 == 0) {
                int i36 = 3 / 5;
            }
        }
        super.onCreate(p0);
        setContentView(br.com.xpinc.stock.analysis.watchlistdetail.R.layout.IsEnabledMessageCompanion);
        Uri data = getIntent().getData();
        if (data != null) {
            queryParameter = data.getQueryParameter("productName");
        } else {
            int i37 = IsEnabledMessage + 113;
            Messages_gKt = i37 % 128;
            int i38 = i37 % 2;
            queryParameter = str;
        }
        RemoteConfigRepository remoteConfigRepository = getRemoteConfigRepository();
        int i39 = ((int[]) objArr2[0])[0];
        int i40 = i39 * i39;
        int i41 = -(1357903742 * i39);
        int i42 = (i40 & i41) + (i40 | i41);
        int i43 = -(i39 * (-1679894148));
        int i44 = ((i42 ^ i43) + ((i43 & i42) << 1)) - (-2067516681);
        int i45 = i44 >> 15;
        int i46 = ((((-262143) | i45) << 1) - (i45 ^ (-262143))) / 131072;
        int i47 = (i44 - (~(((i46 | 1) << 1) - (i46 ^ 1)))) - 1;
        int i48 = i44 >> 20;
        int i49 = ((i48 ^ (-8191)) + ((i48 & (-8191)) << 1)) / 4096;
        int i50 = ((r2 >> 20) - 8191) / 4096;
        if (remoteConfigRepository.IsEnabledMessage("0,17,29,2,10,is_flutter_asset_details_disabled".substring(53300 / ((((-(i47 ^ ((i49 ^ 1) + ((i49 & 1) << 1)))) + 5) & (-((((i50 | 1) << 1) - (i50 ^ 1)) + 1))) * 820)))) {
            StringBuilder sb = new StringBuilder("appxpinventimentos://stocks/old-watchlist-detail?productName=");
            sb.append(queryParameter);
            string = sb.toString();
        } else {
            StringBuilder sb2 = new StringBuilder("appxpinvestimentos://flutter/stocks/asset_details?symbol=");
            sb2.append(queryParameter);
            sb2.append("&isInternalDeeplink=true");
            string = sb2.toString();
        }
        startActivity(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.FlutterError(this, string)));
        finish();
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
            int i3 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 871;
            int deadChar = KeyEvent.getDeadChar(0, 0) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[34], bArr[15], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, i3, deadChar, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(null, ExpandableListView.getPackedPositionType(0L) + 127, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(null, 127 - TextUtils.getTrimmedLength(""), new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char trimmedLength = (char) TextUtils.getTrimmedLength("");
            int i4 = 871 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 36;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[29], bArr2[23], bArr2[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, i4, packedPositionChild, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c2 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 872;
                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 35;
                byte[] bArr3 = $$a;
                byte b = bArr3[15];
                byte b2 = bArr3[7];
                byte b3 = bArr3[11];
                Object[] objArr6 = new Object[1];
                a(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c2, packedPositionType, iCombineMeasuredStates, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i7 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().mnc;
            int i8 = 1472812020 + (((~((-633723351) | i7)) | (-1071636479)) * AppToAppConstants.ERROR_INVALID_CARD) + ((~((~i7) | (-549769297))) * AppToAppConstants.ERROR_INVALID_CARD) + (((~(i7 | (-521867183))) | (-633723351)) * 502) + 2084313618;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1981209494};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), (Process.myTid() >> 22) + 1188, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 2084313618, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(""));
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 873;
                    int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[15], bArr4[7], bArr4[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, iLastIndexOf, fadingEdgeLength, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.blue(0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1090, TextUtils.getOffsetAfter("", 0) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                    int i11 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 871;
                    int iIndexOf = 35 - TextUtils.indexOf("", "");
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[15], bArr5[7], bArr5[11], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, i11, iIndexOf, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_not_recognized).substring(3, 8).length() + 122, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(null, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 127, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                        int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 873;
                        int iBlue = 35 - Color.blue(0);
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[29], bArr6[23], bArr6[15], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, modifierMetaStateMask, iBlue, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                        int iMyTid = 872 - (Process.myTid() >> 22);
                        int iLastIndexOf2 = TextUtils.lastIndexOf("", '0') + 36;
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[34], bArr7[15], bArr7[18], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, iMyTid, iLastIndexOf2, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        }
        int i12 = ((int[]) objArr[c])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 == i12) {
            int i14 = IsEnabledMessage + 35;
            Messages_gKt = i14 % 128;
            int i15 = i14 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i19 = ~iIdentityHashCode;
            int i20 = i16 + (-577120704) + (((~((-1073895723) | i19)) | 81694810) * 226) + (((~(i19 | (-1073760545))) | (~((-81694811) | iIdentityHashCode)) | 81559632) * PaymentManager.ERROR_ADDRESS_UPDATED_TIME_OUT) + ((~(iIdentityHashCode | (-1073895723))) * 113);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr18[0])[0] = i22 ^ (i22 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i23 = Messages_gKt;
            int i24 = i23 + 43;
            IsEnabledMessage = i24 % 128;
            int i25 = 2;
            int i26 = i24 % 2;
            int i27 = i23 + 97;
            IsEnabledMessage = i27 % 128;
            int i28 = i27 % 2;
            while (i2 < strArr3.length) {
                int i29 = Messages_gKt + 121;
                IsEnabledMessage = i29 % 128;
                if (i29 % i25 != 0) {
                    arrayList.add(strArr3[i2]);
                    i2 += 84;
                } else {
                    arrayList.add(strArr3[i2]);
                    i2++;
                }
                int i30 = IsEnabledMessage + 71;
                Messages_gKt = i30 % 128;
                int i31 = i30 % 2;
                i25 = 2;
            }
        }
        throw new RuntimeException(String.valueOf(i13));
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = IsEnabledMessage + 9;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setRemoteConfigRepository(RemoteConfigRepository remoteConfigRepository) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.remoteConfigRepository = remoteConfigRepository;
        if (i3 != 0) {
            throw null;
        }
        int i4 = Messages_gKt + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 97 / 0;
        }
    }
}
