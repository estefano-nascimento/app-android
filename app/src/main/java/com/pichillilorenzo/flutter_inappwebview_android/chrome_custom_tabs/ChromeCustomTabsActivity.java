package com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.RemoteViews;
import android.widget.Toast;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.browser.customtabs.EngagementSignalsCallback;
import br.com.rico.mobile.R;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.CustomTabActivityHelper;
import com.pichillilorenzo.flutter_inappwebview_android.types.AndroidResource;
import com.pichillilorenzo.flutter_inappwebview_android.types.CustomTabsActionButton;
import com.pichillilorenzo.flutter_inappwebview_android.types.CustomTabsMenuItem;
import com.pichillilorenzo.flutter_inappwebview_android.types.CustomTabsSecondaryToolbar;
import com.pichillilorenzo.flutter_inappwebview_android.types.Disposable;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.io.encoding.Base64;
import o.ICustomTabsService;
import o.WakelockPlusApiCodec;

/* JADX INFO: loaded from: classes5.dex */
public class ChromeCustomTabsActivity extends Activity implements Disposable {
    public static final int CHROME_CUSTOM_TAB_REQUEST_CODE = 100;
    private static short[] ColorUtils = null;
    protected static final String LOG_TAG = "CustomTabsActivity";
    public static final String METHOD_CHANNEL_NAME_PREFIX = "com.pichillilorenzo/flutter_chromesafaribrowser_";
    public static final int NO_HISTORY_CHROME_CUSTOM_TAB_REQUEST_CODE = 101;
    public CustomTabsActionButton actionButton;
    public CustomTabsIntent.Builder builder;
    public ChromeCustomTabsChannelDelegate channelDelegate;
    public CustomTabsSession customTabsSession;
    public String id;
    public Map<String, String> initialHeaders;
    public List<String> initialOtherLikelyURLs;
    public String initialReferrer;
    public String initialUrl;
    public ChromeSafariBrowserManager manager;
    public CustomTabsSecondaryToolbar secondaryToolbar;
    private static final byte[] $$c = {81, -48, -90, 59};
    private static final int $$f = 222;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {4, 32, -127, -11, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 235;
    private static int WakelockPlusApiCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private static int IsEnabledMessageCompanion = 1384276008;
    private static int IsEnabledMessage = 486320520;
    private static int ColorUtilsCompanion = 1511117238;
    private static byte[] FlutterError = {-49, 51, -60, -18, 17, -49, 54, -58, Base64.padSymbol, -31, -30, 124, -61, -122, Ascii.CR, 60, Base64.padSymbol, 58, -55, 49, -54, 119, -117, 122, -121, -124, 115, -100, 97, 112, 125, -116, -128, 122, -120, 103, -98, 110, -107, 73, 74, -88, -106, 98, -102, 81, -94, -124, 122, -104, -64, 52, -19, Ascii.SUB, 52, -45, -40, Ascii.SO, -60, -54, 52, -57, -56, -64, 58, -72, -72, -72, -72};
    public ChromeCustomTabsSettings customSettings = new ChromeCustomTabsSettings();
    public CustomTabActivityHelper customTabActivityHelper = new CustomTabActivityHelper();
    protected boolean onOpened = false;
    protected boolean onCompletedInitialLoad = false;
    protected boolean isBindSuccess = false;
    public List<CustomTabsMenuItem> menuItems = new ArrayList();

    /* JADX WARN: Removed duplicated region for block: B:20:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0021 -> B:23:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$i(byte r6, int r7, byte r8) {
        /*
            int r7 = r7 + 114
            byte[] r0 = com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity.$$c
            int r8 = r8 * 2
            int r8 = r8 + 4
            int r6 = r6 * 3
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r6
            r7 = r8
            r3 = r2
            goto L28
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L21:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r8
            r8 = r7
            r7 = r5
        L28:
            int r8 = r8 + r4
            int r7 = r7 + 1
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity.$$i(byte, int, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 3
            int r7 = 37 - r7
            byte[] r0 = com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity.$$a
            int r8 = r8 * 3
            int r8 = 73 - r8
            int r6 = 25 - r6
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r6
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
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity.a(byte, short, int, java.lang.Object[]):void");
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) throws Throwable {
        Object[] objArr;
        InAppWebViewFlutterPlugin inAppWebViewFlutterPlugin;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char defaultSize = (char) View.getDefaultSize(0, 0);
            int i3 = 873 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
            int i4 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 34;
            byte[] bArr = $$a;
            byte b = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, (byte) (-bArr[3]), b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, i3, i4, 573025130, false, (String) objArr2[0], null);
        }
        Object obj = null;
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((short) (Process.myTid() >> 22), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_promo_code_tooltip_copied_text).substring(0, 4).codePointAt(1) - 1189967900, (byte) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 127), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_not_recognized).substring(3, 8).codePointAt(3) - 125, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1316932019, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_headline).substring(2, 3).length() - 1), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.zxing_msg_default_status).substring(1, 2).codePointAt(0) - 1189967893, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 20), (-34) - MotionEvent.axisFromString(""), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1316931964, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(0L) + 1);
            int i5 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 871;
            int defaultSize2 = View.getDefaultSize(0, 0) + 35;
            byte[] bArr2 = $$a;
            byte b2 = (byte) (-bArr2[23]);
            byte b3 = bArr2[22];
            byte b4 = (byte) (-bArr2[18]);
            Object[] objArr5 = new Object[1];
            a(b2, b3, b4, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, i5, defaultSize2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 872;
                int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 36;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[24], bArr3[15], bArr3[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, absoluteGravity, bitsPerPixel, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i8 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().keyboard;
            int i9 = 1255374980 + (((~((-744813753) | i8)) | 140571784) * 576) + (((~((~i8) | (-604241969))) | 270204996) * 576) + 1700106529;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            int i12 = WakelockPlusApiCompanion + 91;
            ToggleMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
        } else {
            Object[] objArr8 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_drag_handle_description).substring(4, 5).codePointAt(0) - 32), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1189967815, (byte) (View.resolveSize(0, 0) - 41), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 33, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_video_backward_forward_info).substring(0, 7).length() - 1316931956, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((short) (ExpandableListView.getPackedPositionChild(0L) + 1), (-1189967782) - TextUtils.lastIndexOf("", '0', 0), (byte) (120 - ExpandableListView.getPackedPositionChild(0L)), (-33) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_screen_lock_label).substring(0, 2).codePointAt(0) - 1316932019, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1450216532};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.green(0), MotionEvent.axisFromString("") + 1189, 32 - MotionEvent.axisFromString(""), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1959829727, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                    int iResolveOpacity = 872 - Drawable.resolveOpacity(0, 0);
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 36;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[24], bArr4[15], bArr4[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, iResolveOpacity, iLastIndexOf, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1091, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
                    int iIndexOf = TextUtils.indexOf("", "", 0) + 872;
                    int touchSlop = 35 - (ViewConfiguration.getTouchSlop() >> 8);
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[24], bArr5[15], bArr5[8], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iIndexOf, touchSlop, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_error_hw_not_available).substring(11, 12).length() - 1189967790, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_prompt_message).substring(0, 4).length() + 123), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_selection).substring(0, 5).length() - 31, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 1316931984, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((short) Color.green(0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.days_text).substring(0, 1).length() - 1189967786, (byte) ((Process.myTid() >> 22) + 55), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 68, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1316931998, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cIndexOf = (char) TextUtils.indexOf("", "");
                        int size = 872 - View.MeasureSpec.getSize(0);
                        int defaultSize3 = View.getDefaultSize(0, 0) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a((byte) (-bArr6[23]), bArr6[22], (byte) (-bArr6[18]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, size, defaultSize3, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char size2 = (char) View.MeasureSpec.getSize(0);
                        int iRed = Color.red(0) + 872;
                        int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 35;
                        byte[] bArr7 = $$a;
                        byte b5 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        a(b5, (byte) (-bArr7[3]), b5, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(size2, iRed, scrollBarFadeDuration, 573025130, false, (String) objArr17[0], null);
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
        if (((int[]) objArr[2])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            while (i2 < strArr2.length) {
                arrayList.add(strArr2[i2]);
                i2++;
                int i14 = WakelockPlusApiCompanion + 15;
                ToggleMessageCompanion = i14 % 128;
                int i15 = i14 % 2;
            }
            throw null;
        }
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i16 = ((int[]) objArr[0])[0];
        int i17 = ((int[]) objArr[2])[0];
        int i18 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_invalid_for_pattern).substring(26, 27).codePointAt(0) - 1872117274;
        int i19 = ~iCodePointAt;
        int i20 = i16 + (-1928232760) + ((1054858996 | i19) * (-369)) + (((~((-906747601) | i19)) | 248842932) * (-369)) + (((~(iCodePointAt | 906747600)) | 148111396 | (~(i19 | (-806016065)))) * 369);
        int i21 = (i20 << 13) ^ i20;
        int i22 = i21 ^ (i21 >>> 17);
        ((int[]) objArr18[0])[0] = i22 ^ (i22 << 5);
        super.onCreate(bundle);
        setContentView(com.pichillilorenzo.flutter_inappwebview_android.R.layout.chrome_custom_tabs_layout);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            int i23 = ToggleMessageCompanion + 119;
            WakelockPlusApiCompanion = i23 % 128;
            int i24 = i23 % 2;
            return;
        }
        this.id = extras.getString("id");
        int i25 = ((int[]) objArr18[0])[0];
        int i26 = i25 * i25;
        int i27 = -(2055736732 * i25);
        int i28 = (i26 & i27) + (i26 | i27);
        int i29 = -(i25 * 243610958);
        int i30 = (i28 ^ i29) + ((i29 & i28) << 1);
        int i31 = ((i30 | (-1806672007)) << 1) - ((-1806672007) ^ i30);
        int i32 = i31 >> 23;
        int i33 = ((i32 & (-1023)) + (i32 | (-1023))) / 512;
        int i34 = (i33 & 1) + (i33 | 1);
        int i35 = (i31 ^ i34) + ((i34 & i31) << 1);
        int i36 = i31 >> 28;
        int i37 = (-(i35 ^ ((((i36 & (-31)) + (i36 | (-31))) / 16) + 1))) + 1;
        int i38 = i37 >> 20;
        int i39 = ((i38 & (-8191)) + (i38 | (-8191))) / 4096;
        ChromeSafariBrowserManager chromeSafariBrowserManager = ChromeSafariBrowserManager.shared.get(extras.getString("11,29,managerId".substring(8118 / ((i37 & (-(((i39 & 1) + (i39 | 1)) + 1))) * 1353))));
        this.manager = chromeSafariBrowserManager;
        if (chromeSafariBrowserManager != null && (inAppWebViewFlutterPlugin = chromeSafariBrowserManager.plugin) != null) {
            int i40 = WakelockPlusApiCompanion + 5;
            ToggleMessageCompanion = i40 % 128;
            int i41 = i40 % 2;
            if (inAppWebViewFlutterPlugin.messenger != null) {
                chromeSafariBrowserManager.browsers.put(this.id, this);
                BinaryMessenger binaryMessenger = this.manager.plugin.messenger;
                StringBuilder sb = new StringBuilder(METHOD_CHANNEL_NAME_PREFIX);
                sb.append(this.id);
                this.channelDelegate = new ChromeCustomTabsChannelDelegate(this, new MethodChannel(binaryMessenger, sb.toString()));
                this.initialUrl = extras.getString("url");
                this.initialHeaders = (Map) extras.getSerializable("headers");
                this.initialReferrer = extras.getString("referrer");
                this.initialOtherLikelyURLs = extras.getStringArrayList("otherLikelyURLs");
                ChromeCustomTabsSettings chromeCustomTabsSettings = new ChromeCustomTabsSettings();
                this.customSettings = chromeCustomTabsSettings;
                chromeCustomTabsSettings.parse2((Map<String, Object>) extras.getSerializable("settings"));
                this.actionButton = CustomTabsActionButton.fromMap((Map) extras.getSerializable("actionButton"));
                this.secondaryToolbar = CustomTabsSecondaryToolbar.fromMap((Map) extras.getSerializable("secondaryToolbar"));
                Iterator it = ((List) extras.getSerializable("menuItemList")).iterator();
                while (it.hasNext()) {
                    this.menuItems.add(CustomTabsMenuItem.fromMap((Map) it.next()));
                }
                if (this.customSettings.noHistory.booleanValue()) {
                    int i42 = ToggleMessageCompanion + 33;
                    WakelockPlusApiCompanion = i42 % 128;
                    if (i42 % 2 != 0) {
                        NoHistoryCustomTabsActivityCallbacks noHistoryCustomTabsActivityCallbacks = this.manager.plugin.noHistoryCustomTabsActivityCallbacks;
                        throw null;
                    }
                    NoHistoryCustomTabsActivityCallbacks noHistoryCustomTabsActivityCallbacks2 = this.manager.plugin.noHistoryCustomTabsActivityCallbacks;
                    if (noHistoryCustomTabsActivityCallbacks2 != null) {
                        Map<String, String> map = noHistoryCustomTabsActivityCallbacks2.noHistoryBrowserIDs;
                        String str = this.id;
                        map.put(str, str);
                    }
                }
                this.customTabActivityHelper.setConnectionCallback(new CustomTabActivityHelper.ConnectionCallback() { // from class: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity.1
                    final /* synthetic */ ChromeCustomTabsActivity val$chromeCustomTabsActivity;

                    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.CustomTabActivityHelper.ConnectionCallback
                    public void onCustomTabsDisconnected() {
                        chromeCustomTabsActivity.close();
                        ChromeCustomTabsActivity.this.dispose();
                    }

                    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.CustomTabActivityHelper.ConnectionCallback
                    public void onCustomTabsConnected() {
                        ChromeCustomTabsActivity.this.customTabsConnected();
                        ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
                        if (chromeCustomTabsChannelDelegate != null) {
                            chromeCustomTabsChannelDelegate.onServiceConnected();
                        }
                    }

                    AnonymousClass1(ChromeCustomTabsActivity this) {
                        chromeCustomTabsActivity = this;
                    }
                });
                this.customTabActivityHelper.setCustomTabsCallback(new CustomTabsCallback() { // from class: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity.2
                    @Override // androidx.browser.customtabs.CustomTabsCallback
                    public void extraCallback(String str2, Bundle bundle2) {
                    }

                    @Override // androidx.browser.customtabs.CustomTabsCallback
                    public void onRelationshipValidationResult(int i43, Uri uri, boolean z, Bundle bundle2) {
                        ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
                        if (chromeCustomTabsChannelDelegate != null) {
                            chromeCustomTabsChannelDelegate.onRelationshipValidationResult(i43, uri, z);
                        }
                    }

                    @Override // androidx.browser.customtabs.CustomTabsCallback
                    public void onPostMessage(String str2, Bundle bundle2) {
                        ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
                        if (chromeCustomTabsChannelDelegate != null) {
                            chromeCustomTabsChannelDelegate.onPostMessage(str2);
                        }
                    }

                    @Override // androidx.browser.customtabs.CustomTabsCallback
                    public void onNavigationEvent(int i43, Bundle bundle2) {
                        if (i43 == 5) {
                            ChromeCustomTabsActivity chromeCustomTabsActivity = ChromeCustomTabsActivity.this;
                            if (!chromeCustomTabsActivity.onOpened) {
                                chromeCustomTabsActivity.onOpened = true;
                                ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = chromeCustomTabsActivity.channelDelegate;
                                if (chromeCustomTabsChannelDelegate != null) {
                                    chromeCustomTabsChannelDelegate.onOpened();
                                }
                            }
                        }
                        if (i43 == 2) {
                            ChromeCustomTabsActivity chromeCustomTabsActivity2 = ChromeCustomTabsActivity.this;
                            if (!chromeCustomTabsActivity2.onCompletedInitialLoad) {
                                chromeCustomTabsActivity2.onCompletedInitialLoad = true;
                                ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate2 = chromeCustomTabsActivity2.channelDelegate;
                                if (chromeCustomTabsChannelDelegate2 != null) {
                                    chromeCustomTabsChannelDelegate2.onCompletedInitialLoad();
                                }
                            }
                        }
                        ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate3 = ChromeCustomTabsActivity.this.channelDelegate;
                        if (chromeCustomTabsChannelDelegate3 != null) {
                            chromeCustomTabsChannelDelegate3.onNavigationEvent(i43);
                        }
                    }

                    @Override // androidx.browser.customtabs.CustomTabsCallback
                    public void onMessageChannelReady(Bundle bundle2) {
                        ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
                        if (chromeCustomTabsChannelDelegate != null) {
                            chromeCustomTabsChannelDelegate.onMessageChannelReady();
                        }
                    }

                    AnonymousClass2() {
                    }
                });
            }
        }
        int i43 = WakelockPlusApiCompanion + 51;
        ToggleMessageCompanion = i43 % 128;
        if (i43 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static void b(short s, int i, byte b, int i2, int i3, Object[] objArr) throws Throwable {
        long j;
        int i4 = 2 % 2;
        WakelockPlusApiCodec wakelockPlusApiCodec = new WakelockPlusApiCodec();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(IsEnabledMessage)};
            Object objColorUtils = ICustomTabsService.ColorUtils(-61397787);
            if (objColorUtils == null) {
                byte b2 = (byte) 0;
                byte b3 = (byte) (b2 + 2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (35024 - TextUtils.indexOf("", "", 0, 0)), 945 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), ((Process.getThreadPriority(0) + 20) >> 6) + 37, 132430113, false, $$i(b2, b3, (byte) (b3 - 2)), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
            int i5 = iIntValue == -1 ? 1 : 0;
            if (i5 != 0) {
                int i6 = $10 + 113;
                $11 = i6 % 128;
                int i7 = i6 % 2;
                byte[] bArr = FlutterError;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i8 = 0;
                    while (i8 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i8])};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1960703134);
                        if (objColorUtils2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = (byte) (b4 + 1);
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetBefore("", 0), 3296 - (ViewConfiguration.getEdgeSlop() >> 16), 35 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), -1888589478, false, $$i(b4, b5, (byte) (b5 - 1)), new Class[]{Integer.TYPE});
                        }
                        bArr2[i8] = ((Byte) ((Method) objColorUtils2).invoke(null, objArr3)).byteValue();
                        i8++;
                        int i9 = $11 + 35;
                        $10 = i9 % 128;
                        int i10 = i9 % 2;
                    }
                    bArr = bArr2;
                }
                if (bArr != null) {
                    byte[] bArr3 = FlutterError;
                    Object[] objArr4 = {Integer.valueOf(i3), Integer.valueOf(IsEnabledMessageCompanion)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(-61397787);
                    if (objColorUtils3 == null) {
                        byte b6 = (byte) 0;
                        byte b7 = (byte) (b6 + 2);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (35025 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 943 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 37 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 132430113, false, $$i(b6, b7, (byte) (b7 - 2)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue()]) ^ (-5252869659652478536L))) + ((int) (((long) IsEnabledMessage) ^ (-5252869659652478536L))));
                    j = -5252869659652478536L;
                } else {
                    j = -5252869659652478536L;
                    iIntValue = (short) (((short) (((long) ColorUtils[i3 + ((int) (((long) IsEnabledMessageCompanion) ^ (-5252869659652478536L)))]) ^ (-5252869659652478536L))) + ((int) (((long) IsEnabledMessage) ^ (-5252869659652478536L))));
                }
            } else {
                j = -5252869659652478536L;
            }
            if (iIntValue > 0) {
                wakelockPlusApiCodec.IsEnabledMessage = ((i3 + iIntValue) - 2) + ((int) (((long) IsEnabledMessageCompanion) ^ j)) + i5;
                Object[] objArr5 = {wakelockPlusApiCodec, Integer.valueOf(i), Integer.valueOf(ColorUtilsCompanion), sb};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(232379972);
                if (objColorUtils4 == null) {
                    byte b8 = (byte) 0;
                    byte b9 = b8;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), Drawable.resolveOpacity(0, 0) + 907, (ViewConfiguration.getTapTimeout() >> 16) + 37, -160806016, false, $$i(b8, b9, b9), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objColorUtils4).invoke(null, objArr5)).append(wakelockPlusApiCodec.FlutterError);
                wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                byte[] bArr4 = FlutterError;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i11 = 0; i11 < length2; i11++) {
                        int i12 = $10 + 47;
                        $11 = i12 % 128;
                        int i13 = i12 % 2;
                        bArr5[i11] = (byte) (((long) bArr4[i11]) ^ (-5252869659652478536L));
                    }
                    bArr4 = bArr5;
                }
                boolean z = bArr4 != null;
                wakelockPlusApiCodec.ColorUtils = 1;
                while (wakelockPlusApiCodec.ColorUtils < iIntValue) {
                    if (!(!z)) {
                        byte[] bArr6 = FlutterError;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((byte) (((byte) (((long) bArr6[r7]) ^ (-5252869659652478536L))) + s)) ^ b));
                    } else {
                        short[] sArr = ColorUtils;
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

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i;
        int i2 = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char defaultSize = (char) View.getDefaultSize(0, 0);
            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 872;
            int i3 = 34 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
            byte[] bArr = $$a;
            byte b = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, (byte) (-bArr[3]), b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, tapTimeout, i3, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ExpandableListView.getPackedPositionGroup(0L) - 1189967789, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.screen_lock_prompt_message).substring(22, 24).codePointAt(0) + 95), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 44, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.biometric_or_screen_lock_prompt_message).substring(0, 4).codePointAt(1) - 1316932099, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_share_sheet_copy_text).substring(4, 5).codePointAt(0) - 32), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(9) - 1189967884, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(15) - 50), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_no_input_description).substring(0, 1).codePointAt(0) + PaymentManager.ERROR_TRANSACTION_TIMED_OUT, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_share_sheet_screenshot_via).substring(13, 14).codePointAt(0) - 1316932068, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            int iIndexOf = TextUtils.indexOf("", "", 0, 0) + 872;
            int packedPositionChild = 34 - ExpandableListView.getPackedPositionChild(0L);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr2[23]), bArr2[22], (byte) (-bArr2[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), iIndexOf, packedPositionChild, -1719256914, false, (String) objArr5[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr6 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1189967781, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(0) - 124), (ViewConfiguration.getFadingEdgeLength() >> 16) - 32, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).codePointAt(0) - 1316932060, objArr6);
            Class<?> cls2 = Class.forName((String) objArr6[0]);
            Object[] objArr7 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_quiz_before).substring(0, 10).codePointAt(7) - 50), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1189967816, (byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 121), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_hour).substring(0, 2).codePointAt(0) + SpaySdk.ERROR_REGISTRATION_FAIL, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_screen_lock_label).substring(0, 2).length() - 1316931936, objArr7);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr7[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr8 = {-1489164561};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getJumpTapTimeout() >> 16), 1188 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), Drawable.resolveOpacity(0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr9 = {Integer.valueOf(iIntValue), 0, 593189921, ((Constructor) objColorUtils3).newInstance(objArr8), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    int i4 = 871 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    int i5 = 36 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                    byte[] bArr3 = $$a;
                    Object[] objArr10 = new Object[1];
                    a(bArr3[24], bArr3[15], bArr3[8], objArr10);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, i4, i5, -905420359, false, (String) objArr10[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.indexOf("", "", 0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1089, Color.rgb(0, 0, 0) + 16777268), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils4).invoke(null, objArr9);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
                    int gidForName = Process.getGidForName("") + 873;
                    int i6 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 34;
                    byte[] bArr4 = $$a;
                    Object[] objArr11 = new Object[1];
                    a(bArr4[24], bArr4[15], bArr4[8], objArr11);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, gidForName, i6, 1224434860, false, (String) objArr11[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr);
                try {
                    Object[] objArr12 = new Object[1];
                    b((short) View.MeasureSpec.getMode(0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(12) - 1189967898, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_title_text).substring(5, 7).length() - 28, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1316932019, objArr12);
                    Class<?> cls3 = Class.forName((String) objArr12[0]);
                    Object[] objArr13 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_dropdown_menu_collapsed).substring(4, 5).codePointAt(0) - 1189967882, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fallback_menu_item_share_link).substring(7, 8).length() + 54), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_paused_for_wifi).substring(0, 10).codePointAt(8) - 148, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.not_set).substring(0, 1).codePointAt(0) - 1316932041, objArr13);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr13[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int longPressTimeout = 872 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        int iMyTid = 35 - (Process.myTid() >> 22);
                        byte[] bArr5 = $$a;
                        Object[] objArr14 = new Object[1];
                        a((byte) (-bArr5[23]), bArr5[22], (byte) (-bArr5[18]), objArr14);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, longPressTimeout, iMyTid, -1719256914, false, (String) objArr14[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                        int minimumFlingVelocity = 872 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 36;
                        byte[] bArr6 = $$a;
                        byte b2 = bArr6[15];
                        Object[] objArr15 = new Object[1];
                        a(b2, (byte) (-bArr6[3]), b2, objArr15);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, minimumFlingVelocity, modifierMetaStateMask, 573025130, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
                    int i7 = WakelockPlusApiCompanion + 59;
                    ToggleMessageCompanion = i7 % 128;
                    c = 2;
                    if (i7 % 2 == 0) {
                        i = 4;
                        int i8 = 4 / 5;
                    } else {
                        i = 4;
                    }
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
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 872;
                int edgeSlop2 = (ViewConfiguration.getEdgeSlop() >> 16) + 35;
                byte[] bArr7 = $$a;
                byte b3 = bArr7[24];
                byte b4 = bArr7[15];
                byte b5 = bArr7[8];
                Object[] objArr16 = new Object[1];
                a(b3, b4, b5, objArr16);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, edgeSlop, edgeSlop2, 1224434860, false, (String) objArr16[0], null);
            }
            Object[] objArr17 = (Object[]) ((Field) objColorUtils8).get(null);
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i9 = ((int[]) objArr17[2])[0];
            int i10 = ((int[]) objArr17[3])[0];
            String[] strArr = (String[]) objArr17[1];
            int i11 = (~System.identityHashCode(this)) | 993203446;
            int i12 = (-1645593511) + (i11 * 495) + (((~i11) | 153162886) * 495) + 593189921;
            int i13 = (i12 << 13) ^ i12;
            int i14 = i13 ^ (i13 >>> 17);
            ((int[]) objArr18[0])[0] = i14 ^ (i14 << 5);
            int i15 = ToggleMessageCompanion + 117;
            WakelockPlusApiCompanion = i15 % 128;
            int i16 = i15 % 2;
            objArr = objArr18;
            i = 4;
            c = 2;
        }
        int i17 = ((int[]) objArr[3])[0];
        int i18 = ((int[]) objArr[c])[0];
        if (i18 == i17) {
            Object[] objArr19 = new Object[i];
            objArr19[0] = new int[1];
            objArr19[c] = new int[]{i};
            objArr19[3] = new int[]{i};
            int i19 = ((int[]) objArr[0])[0];
            int i20 = ((int[]) objArr[c])[0];
            int i21 = ((int[]) objArr[3])[0];
            objArr19[1] = (String[]) objArr[1];
            int i22 = ~((int) SystemClock.uptimeMillis());
            int i23 = i19 + ((((-1019669852) + (((~(i22 | (-406900859))) | (~((-580780033) | i22))) * (-184))) + (((83954821 | (~((-664734854) | i22))) | (~((-490855680) | i22))) * 184)) - 387524792);
            int i24 = (i23 << 13) ^ i23;
            int i25 = i24 ^ (i24 >>> 17);
            ((int[]) objArr19[0])[0] = i25 ^ (i25 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr[1];
        if (strArr2 != null) {
            for (String str : strArr2) {
                arrayList.add(str);
            }
        }
        int[] iArr = new int[i18];
        int i26 = i18 - 1;
        iArr[i26] = 1;
        Toast.makeText((Context) null, iArr[((i18 * i26) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i27 = ((int[]) objArr[0])[0];
        int i28 = ((int[]) objArr[2])[0];
        int i29 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i30 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().keyboard;
        int i31 = ~i30;
        int i32 = i27 + 401016420 + (((~((-16491822) | i31)) | 14746629 | (~((-1139098712) | i31))) * (-1136)) + (((~((-16491822) | i30)) | (~((-1139098712) | i30)) | (~(1140843903 | i31))) * (-568)) + (((~(i30 | (-14746630))) | (~(i31 | 1139098711)) | (~(16491821 | i31))) * 568);
        int i33 = (i32 << 13) ^ i32;
        int i34 = i33 ^ (i33 >>> 17);
        ((int[]) objArr20[0])[0] = i34 ^ (i34 << 5);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01d4 A[PHI: r3 r6 r7
      0x01d4: PHI (r3v20 android.app.PendingIntent) = (r3v17 android.app.PendingIntent), (r3v24 android.app.PendingIntent) binds: [B:124:0x01d2, B:121:0x01b9] A[DONT_GENERATE, DONT_INLINE]
      0x01d4: PHI (r6v8 androidx.browser.customtabs.CustomTabsIntent$Builder) = 
      (r6v6 androidx.browser.customtabs.CustomTabsIntent$Builder)
      (r6v9 androidx.browser.customtabs.CustomTabsIntent$Builder)
     binds: [B:124:0x01d2, B:121:0x01b9] A[DONT_GENERATE, DONT_INLINE]
      0x01d4: PHI (r7v5 java.lang.String) = (r7v3 java.lang.String), (r7v6 java.lang.String) binds: [B:124:0x01d2, B:121:0x01b9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void prepareCustomTabs() {
        /*
            Method dump skipped, instruction units count: 683
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity.prepareCustomTabs():void");
    }

    @Override // android.app.Activity
    protected void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        int i5 = ToggleMessageCompanion + 71;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 40 / 0;
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 123;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public void updateSecondaryToolbar(CustomTabsSecondaryToolbar customTabsSecondaryToolbar) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = 0;
        if (i2 % 2 == 0) {
            int i4 = 5 / 0;
            if (this.customTabsSession == null) {
                return;
            }
        } else if (this.customTabsSession == null) {
            return;
        }
        AndroidResource layout = customTabsSecondaryToolbar.getLayout();
        RemoteViews remoteViews = new RemoteViews(layout.getDefPackage(), layout.getIdentifier(this));
        int[] iArr = new int[customTabsSecondaryToolbar.getClickableIDs().size()];
        int size = customTabsSecondaryToolbar.getClickableIDs().size();
        while (i3 < size) {
            iArr[i3] = customTabsSecondaryToolbar.getClickableIDs().get(i3).getIdentifier(this);
            i3++;
            int i5 = ToggleMessageCompanion + 95;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        this.customTabsSession.IsEnabledMessage(remoteViews, iArr, getSecondaryToolbarOnClickPendingIntent());
        this.secondaryToolbar = customTabsSecondaryToolbar;
    }

    public void updateActionButton(byte[] bArr, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        if (this.customTabsSession != null) {
            int i5 = i3 + 97;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (this.actionButton != null) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inMutable = true;
                this.customTabsSession.ColorUtilsCompanion(BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options), str);
                this.actionButton.setIcon(bArr);
                this.actionButton.setDescription(str);
            }
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStop();
        this.customTabActivityHelper.unbindCustomTabsService(this);
        this.isBindSuccess = false;
    }

    @Override // android.app.Activity
    protected void onStart() {
        int i = 2 % 2;
        super.onStart();
        boolean zBindCustomTabsService = this.customTabActivityHelper.bindCustomTabsService(this);
        this.isBindSuccess = zBindCustomTabsService;
        if (zBindCustomTabsService) {
            return;
        }
        int i2 = WakelockPlusApiCompanion + 59;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.initialUrl;
        if (str != null) {
            launchUrlWithSession(null, str, this.initialHeaders, this.initialReferrer, this.initialOtherLikelyURLs);
            int i3 = ToggleMessageCompanion + 45;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        int i4 = WakelockPlusApiCompanion + 85;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 33;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            if (i != 122) {
                return;
            }
        } else if (i != 100) {
            return;
        }
        close();
        dispose();
        int i5 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public boolean mayLaunchUrl(String str, List<String> list) {
        Uri uri;
        int i = 2 % 2;
        if (str != null) {
            int i2 = WakelockPlusApiCompanion + 69;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            uri = Uri.parse(str);
            if (i3 == 0) {
                int i4 = 77 / 0;
            }
        } else {
            int i5 = ToggleMessageCompanion + 105;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            uri = null;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Bundle bundle = new Bundle();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                bundle.putString("android.support.customtabs.otherurls.URL", it.next());
                int i7 = ToggleMessageCompanion + 67;
                WakelockPlusApiCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        }
        return this.customTabActivityHelper.mayLaunchUrl(uri, null, arrayList);
    }

    public void launchUrlWithSession(CustomTabsSession customTabsSession, String str, Map<String, String> map, String str2, List<String> list) {
        Uri uri;
        int i = 2 % 2;
        mayLaunchUrl(str, list);
        this.builder = new CustomTabsIntent.Builder(customTabsSession);
        prepareCustomTabs();
        CustomTabsIntent customTabsIntentColorUtilsCompanion = this.builder.ColorUtilsCompanion();
        prepareCustomTabsIntent(customTabsIntentColorUtilsCompanion);
        Uri uri2 = Uri.parse(str);
        if (str2 != null) {
            uri = Uri.parse(str2);
            int i2 = ToggleMessageCompanion + 1;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
        } else {
            uri = null;
        }
        CustomTabActivityHelper.openCustomTab(this, customTabsIntentColorUtilsCompanion, uri2, map, uri, 100);
        int i4 = WakelockPlusApiCompanion + 71;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public void launchUrl(String str, Map<String, String> map, String str2, List<String> list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        launchUrlWithSession(this.customTabsSession, str, map, str2, list);
        int i4 = WakelockPlusApiCompanion + 87;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
    }

    /* JADX INFO: renamed from: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity$2 */
    class AnonymousClass2 extends CustomTabsCallback {
        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void extraCallback(String str2, Bundle bundle2) {
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void onRelationshipValidationResult(int i43, Uri uri, boolean z, Bundle bundle2) {
            ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
            if (chromeCustomTabsChannelDelegate != null) {
                chromeCustomTabsChannelDelegate.onRelationshipValidationResult(i43, uri, z);
            }
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void onPostMessage(String str2, Bundle bundle2) {
            ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
            if (chromeCustomTabsChannelDelegate != null) {
                chromeCustomTabsChannelDelegate.onPostMessage(str2);
            }
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void onNavigationEvent(int i43, Bundle bundle2) {
            if (i43 == 5) {
                ChromeCustomTabsActivity chromeCustomTabsActivity = ChromeCustomTabsActivity.this;
                if (!chromeCustomTabsActivity.onOpened) {
                    chromeCustomTabsActivity.onOpened = true;
                    ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = chromeCustomTabsActivity.channelDelegate;
                    if (chromeCustomTabsChannelDelegate != null) {
                        chromeCustomTabsChannelDelegate.onOpened();
                    }
                }
            }
            if (i43 == 2) {
                ChromeCustomTabsActivity chromeCustomTabsActivity2 = ChromeCustomTabsActivity.this;
                if (!chromeCustomTabsActivity2.onCompletedInitialLoad) {
                    chromeCustomTabsActivity2.onCompletedInitialLoad = true;
                    ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate2 = chromeCustomTabsActivity2.channelDelegate;
                    if (chromeCustomTabsChannelDelegate2 != null) {
                        chromeCustomTabsChannelDelegate2.onCompletedInitialLoad();
                    }
                }
            }
            ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate3 = ChromeCustomTabsActivity.this.channelDelegate;
            if (chromeCustomTabsChannelDelegate3 != null) {
                chromeCustomTabsChannelDelegate3.onNavigationEvent(i43);
            }
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void onMessageChannelReady(Bundle bundle2) {
            ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
            if (chromeCustomTabsChannelDelegate != null) {
                chromeCustomTabsChannelDelegate.onMessageChannelReady();
            }
        }

        AnonymousClass2() {
        }
    }

    public PendingIntent getSecondaryToolbarOnClickPendingIntent() {
        String str;
        int i;
        int i2 = 2 % 2;
        Intent intent = new Intent(this, (Class<?>) ActionBroadcastReceiver.class);
        Bundle bundle = new Bundle();
        bundle.putString(ActionBroadcastReceiver.KEY_ACTION_VIEW_ID, this.id);
        ChromeSafariBrowserManager chromeSafariBrowserManager = this.manager;
        if (chromeSafariBrowserManager != null) {
            str = chromeSafariBrowserManager.id;
        } else {
            int i3 = ToggleMessageCompanion + 93;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = null;
        }
        bundle.putString(ActionBroadcastReceiver.KEY_ACTION_MANAGER_ID, str);
        intent.putExtras(bundle);
        if (Build.VERSION.SDK_INT >= 31) {
            int i5 = WakelockPlusApiCompanion + 11;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = 167772160;
        } else {
            i = C.BUFFER_FLAG_FIRST_SAMPLE;
        }
        return PendingIntent.getBroadcast(this, 0, intent, i);
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        onStop();
        onDestroy();
        ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = this.channelDelegate;
        if (chromeCustomTabsChannelDelegate != null) {
            int i4 = WakelockPlusApiCompanion + 87;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            chromeCustomTabsChannelDelegate.dispose();
            this.channelDelegate = null;
        }
        ChromeSafariBrowserManager chromeSafariBrowserManager = this.manager;
        if (chromeSafariBrowserManager != null) {
            int i6 = WakelockPlusApiCompanion + 103;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Map<String, ChromeCustomTabsActivity> map = chromeSafariBrowserManager.browsers;
            String str = this.id;
            if (i7 == 0) {
                map.containsKey(str);
                throw null;
            }
            if (map.containsKey(str)) {
                this.manager.browsers.put(this.id, null);
            }
        }
        this.manager = null;
    }

    /* JADX INFO: renamed from: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity$3 */
    class AnonymousClass3 implements EngagementSignalsCallback {
        @Override // androidx.browser.customtabs.EngagementSignalsCallback
        public void onVerticalScrollEvent(boolean z, Bundle bundle) {
            ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
            if (chromeCustomTabsChannelDelegate != null) {
                chromeCustomTabsChannelDelegate.onVerticalScrollEvent(z);
            }
        }

        @Override // androidx.browser.customtabs.EngagementSignalsCallback
        public void onSessionEnded(boolean z, Bundle bundle) {
            ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
            if (chromeCustomTabsChannelDelegate != null) {
                chromeCustomTabsChannelDelegate.onSessionEnded(z);
            }
        }

        @Override // androidx.browser.customtabs.EngagementSignalsCallback
        public void onGreatestScrollPercentageIncreased(int i, Bundle bundle) {
            ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
            if (chromeCustomTabsChannelDelegate != null) {
                chromeCustomTabsChannelDelegate.onGreatestScrollPercentageIncreased(i);
            }
        }

        AnonymousClass3() {
        }
    }

    public void customTabsConnected() {
        String str;
        int i = 2 % 2;
        CustomTabsSession session = this.customTabActivityHelper.getSession();
        this.customTabsSession = session;
        if (session != null) {
            try {
                Bundle bundle = new Bundle();
                if (this.customTabsSession.IsEnabledMessageCompanion(bundle)) {
                    this.customTabsSession.IsEnabledMessage(new EngagementSignalsCallback() { // from class: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity.3
                        @Override // androidx.browser.customtabs.EngagementSignalsCallback
                        public void onVerticalScrollEvent(boolean z, Bundle bundle2) {
                            ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
                            if (chromeCustomTabsChannelDelegate != null) {
                                chromeCustomTabsChannelDelegate.onVerticalScrollEvent(z);
                            }
                        }

                        @Override // androidx.browser.customtabs.EngagementSignalsCallback
                        public void onSessionEnded(boolean z, Bundle bundle2) {
                            ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
                            if (chromeCustomTabsChannelDelegate != null) {
                                chromeCustomTabsChannelDelegate.onSessionEnded(z);
                            }
                        }

                        @Override // androidx.browser.customtabs.EngagementSignalsCallback
                        public void onGreatestScrollPercentageIncreased(int i2, Bundle bundle2) {
                            ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
                            if (chromeCustomTabsChannelDelegate != null) {
                                chromeCustomTabsChannelDelegate.onGreatestScrollPercentageIncreased(i2);
                            }
                        }

                        AnonymousClass3() {
                        }
                    }, bundle);
                }
            } catch (Throwable unused) {
            }
        }
        if (this.isBindSuccess) {
            int i2 = WakelockPlusApiCompanion + 19;
            int i3 = i2 % 128;
            ToggleMessageCompanion = i3;
            if (i2 % 2 == 0) {
                str = this.initialUrl;
                int i4 = 50 / 0;
                if (str == null) {
                    return;
                }
            } else {
                str = this.initialUrl;
                if (str == null) {
                    return;
                }
            }
            int i5 = i3 + 45;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            launchUrl(str, this.initialHeaders, this.initialReferrer, this.initialOtherLikelyURLs);
        }
    }

    /* JADX INFO: renamed from: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity$1 */
    class AnonymousClass1 implements CustomTabActivityHelper.ConnectionCallback {
        final /* synthetic */ ChromeCustomTabsActivity val$chromeCustomTabsActivity;

        @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.CustomTabActivityHelper.ConnectionCallback
        public void onCustomTabsDisconnected() {
            chromeCustomTabsActivity.close();
            ChromeCustomTabsActivity.this.dispose();
        }

        @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.CustomTabActivityHelper.ConnectionCallback
        public void onCustomTabsConnected() {
            ChromeCustomTabsActivity.this.customTabsConnected();
            ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = ChromeCustomTabsActivity.this.channelDelegate;
            if (chromeCustomTabsChannelDelegate != null) {
                chromeCustomTabsChannelDelegate.onServiceConnected();
            }
        }

        AnonymousClass1(ChromeCustomTabsActivity this) {
            chromeCustomTabsActivity = this;
        }
    }

    public void close() {
        int i = 2 % 2;
        onStop();
        onDestroy();
        this.customTabsSession = null;
        finish();
        ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate = this.channelDelegate;
        if (chromeCustomTabsChannelDelegate != null) {
            int i2 = ToggleMessageCompanion + 77;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            chromeCustomTabsChannelDelegate.onClosed();
            if (i3 != 0) {
                int i4 = 38 / 0;
            }
        }
        int i5 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private void prepareCustomTabsIntent(CustomTabsIntent customTabsIntent) {
        int i = 2 % 2;
        String str = this.customSettings.packageName;
        if (str != null) {
            int i2 = ToggleMessageCompanion + 51;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            customTabsIntent.IsEnabledMessage.setPackage(str);
        } else {
            customTabsIntent.IsEnabledMessage.setPackage(CustomTabsHelper.getPackageNameToUse(this));
        }
        if (this.customSettings.keepAliveEnabled.booleanValue()) {
            int i4 = ToggleMessageCompanion + 87;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                CustomTabsHelper.addKeepAliveExtra(this, customTabsIntent.IsEnabledMessage);
                throw null;
            }
            CustomTabsHelper.addKeepAliveExtra(this, customTabsIntent.IsEnabledMessage);
        }
        if (this.customSettings.alwaysUseBrowserUI.booleanValue()) {
            CustomTabsIntent.IsEnabledMessage(customTabsIntent.IsEnabledMessage);
            int i5 = WakelockPlusApiCompanion + 125;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    private PendingIntent createPendingIntent(int i) {
        int i2;
        int i3 = 2 % 2;
        Intent intent = new Intent(this, (Class<?>) ActionBroadcastReceiver.class);
        Bundle bundle = new Bundle();
        bundle.putInt(ActionBroadcastReceiver.KEY_ACTION_ID, i);
        bundle.putString(ActionBroadcastReceiver.KEY_ACTION_VIEW_ID, this.id);
        ChromeSafariBrowserManager chromeSafariBrowserManager = this.manager;
        String str = null;
        if (chromeSafariBrowserManager != null) {
            int i4 = ToggleMessageCompanion + 105;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                String str2 = chromeSafariBrowserManager.id;
                str.hashCode();
                throw null;
            }
            str = chromeSafariBrowserManager.id;
        }
        bundle.putString(ActionBroadcastReceiver.KEY_ACTION_MANAGER_ID, str);
        intent.putExtras(bundle);
        if (Build.VERSION.SDK_INT >= 31) {
            int i5 = ToggleMessageCompanion + 63;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            i2 = 167772160;
        } else {
            int i7 = ToggleMessageCompanion + 69;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
            i2 = C.BUFFER_FLAG_FIRST_SAMPLE;
        }
        return PendingIntent.getBroadcast(this, i, intent, i2);
    }
}
