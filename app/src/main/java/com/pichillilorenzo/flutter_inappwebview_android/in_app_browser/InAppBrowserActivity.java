package com.pichillilorenzo.flutter_inappwebview_android.in_app_browser;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SearchView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.MenuBuilder;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin;
import com.pichillilorenzo.flutter_inappwebview_android.R;
import com.pichillilorenzo.flutter_inappwebview_android.Util;
import com.pichillilorenzo.flutter_inappwebview_android.find_interaction.FindInteractionController;
import com.pichillilorenzo.flutter_inappwebview_android.pull_to_refresh.PullToRefreshChannelDelegate;
import com.pichillilorenzo.flutter_inappwebview_android.pull_to_refresh.PullToRefreshLayout;
import com.pichillilorenzo.flutter_inappwebview_android.pull_to_refresh.PullToRefreshSettings;
import com.pichillilorenzo.flutter_inappwebview_android.types.AndroidResource;
import com.pichillilorenzo.flutter_inappwebview_android.types.Disposable;
import com.pichillilorenzo.flutter_inappwebview_android.types.InAppBrowserMenuItem;
import com.pichillilorenzo.flutter_inappwebview_android.types.URLRequest;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserScript;
import com.pichillilorenzo.flutter_inappwebview_android.webview.InAppWebViewManager;
import com.pichillilorenzo.flutter_inappwebview_android.webview.WebViewChannelDelegate;
import com.pichillilorenzo.flutter_inappwebview_android.webview.in_app_webview.InAppWebView;
import com.pichillilorenzo.flutter_inappwebview_android.webview.in_app_webview.InAppWebViewChromeClient;
import com.pichillilorenzo.flutter_inappwebview_android.webview.in_app_webview.InAppWebViewSettings;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes5.dex */
public class InAppBrowserActivity extends AppCompatActivity implements InAppBrowserDelegate, Disposable {
    protected static final String LOG_TAG = "InAppBrowserActivity";
    public static final String METHOD_CHANNEL_NAME_PREFIX = "com.pichillilorenzo/flutter_inappbrowser_";
    public ActionBar actionBar;
    public InAppBrowserChannelDelegate channelDelegate;
    public String fromActivity;
    public String id;
    public InAppBrowserManager manager;
    public Menu menu;
    public ProgressBar progressBar;
    public PullToRefreshLayout pullToRefreshLayout;
    public SearchView searchView;
    public InAppWebView webView;
    public Integer windowId;
    private static final byte[] $$c = {1, -118, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.DC4};
    private static final int $$d = 161;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {118, 16, -114, Ascii.SO, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 147;
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static char[] FlutterError = {37029, 37040, 37030, 37044, 37043, 37053, 37104, 37047, 37015, 36941, 37046, 37049, 37041, 36999, 37054, 37031, 37055, 37042, 37012, 37052, 36936, 37051, 37018, 37050};
    private static int IsEnabledMessageCompanion = -1799253822;
    private static boolean IsEnabledMessage = true;
    private static boolean ColorUtils = true;
    public InAppBrowserSettings customSettings = new InAppBrowserSettings();
    public boolean isHidden = false;
    private List<ActivityResultListener> activityResultListeners = new ArrayList();
    public List<InAppBrowserMenuItem> menuItems = new ArrayList();

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, int r7, byte r8) {
        /*
            int r8 = r8 * 3
            int r0 = 1 - r8
            int r7 = r7 * 4
            int r7 = r7 + 117
            byte[] r1 = com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity.$$c
            int r6 = r6 * 2
            int r6 = r6 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L19
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2e
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity.$$e(int, int, byte):java.lang.String");
    }

    private static void a(byte b, int i, byte b2, Object[] objArr) {
        byte[] bArr = $$a;
        int i2 = 36 - (i * 3);
        int i3 = 73 - (b2 * 3);
        byte[] bArr2 = new byte[25 - b];
        int i4 = 24 - b;
        int i5 = -1;
        if (bArr == null) {
            i5 = -1;
            i3 = (-i2) + i4;
            i2 = i2;
        }
        while (true) {
            int i6 = i5 + 1;
            int i7 = i2 + 1;
            bArr2[i6] = (byte) i3;
            if (i6 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i5 = i6;
            i3 = (-bArr[i7]) + i3;
            i2 = i7;
        }
    }

    private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr2 = FlutterError;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i3 = 0;
            while (i3 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i3])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (37382 - KeyEvent.normalizeMetaState(0)), 2474 - KeyEvent.keyCodeFromString(""), 42 - Gravity.getAbsoluteGravity(0, 0), -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr3[i3] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i3++;
                    int i4 = $11 + 9;
                    $10 = i4 % 128;
                    int i5 = i4 % 2;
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
            char fadingEdgeLength = (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 1429);
            int i6 = 574 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
            int keyRepeatDelay = 29 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
            byte b = (byte) ($$c[0] - 1);
            byte b2 = b;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, i6, keyRepeatDelay, 682327705, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
        int i7 = 46848;
        if (ColorUtils) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
            char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                int i8 = $10 + 91;
                $11 = i8 % 128;
                int i9 = i8 % 2;
                cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getTapTimeout() >> 16) + 46848), ExpandableListView.getPackedPositionChild(0L) + 75, View.combineMeasuredStates(0, 0) + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (IsEnabledMessage) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (i7 - (Process.myTid() >> 22)), ((byte) KeyEvent.getModifierMetaStateMask()) + 75, TextUtils.indexOf("", "", 0) + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
                i7 = 46848;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            int i10 = $11 + 83;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage >> 1) + wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] / i] % iIntValue);
            } else {
                cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
            }
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
        }
        String str = new String(cArr6);
        int i11 = $11 + 125;
        $10 = i11 % 128;
        int i12 = i11 % 2;
        objArr[0] = str;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        Object[] objArr;
        char c;
        InAppWebViewFlutterPlugin inAppWebViewFlutterPlugin;
        URLRequest uRLRequestFromMap;
        InAppWebViewManager inAppWebViewManager;
        Message message;
        int i = 2 % 2;
        super.onCreate(bundle);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
            int iResolveSize = 872 - View.resolveSize(0, 0);
            int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, r2[34], b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, iResolveSize, iIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(null, 127 - Gravity.getAbsoluteGravity(0, 0), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
            int iGreen = 872 - Color.green(0);
            int iIndexOf2 = TextUtils.indexOf("", "", 0, 0) + 35;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr[23], bArr[29], bArr[18], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, iGreen, iIndexOf2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = ColorUtilsCompanion + 43;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(""));
                int iIndexOf3 = TextUtils.indexOf("", "", 0) + 872;
                int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[7], bArr2[15], bArr2[11], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, iIndexOf3, scrollBarSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i7 = (((((~((-34603537) | r9)) | (~(1002233854 | elapsedCpuTime))) * 988) - 1795903808) + ((((~(elapsedCpuTime | (-187960215))) | 153356678) | (~((~elapsedCpuTime) | 1002233854))) * 988)) - 1872074119;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) + 16, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-2146634133};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.normalizeMetaState(0), 1188 - (ViewConfiguration.getLongPressTimeout() >> 16), 33 - (ViewConfiguration.getWindowTouchSlop() >> 8), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1872074119, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c2 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int packedPositionGroup = 872 - ExpandableListView.getPackedPositionGroup(0L);
                    int i10 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[7], bArr3[15], bArr3[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c2, packedPositionGroup, i10, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getCapsMode("", 0, 0), (ViewConfiguration.getScrollBarSize() >> 8) + 1090, TextUtils.indexOf("", "", 0, 0) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                    int iIndexOf4 = 871 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                    int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[7], bArr4[15], bArr4[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, iIndexOf4, maxKeyCode, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) + 16, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cRed = (char) Color.red(0);
                        int i11 = 873 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                        int gidForName = 34 - Process.getGidForName("");
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr5[23], bArr5[29], bArr5[18], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cRed, i11, gidForName, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c3 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1);
                        int i12 = 873 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                        int trimmedLength = 35 - TextUtils.getTrimmedLength("");
                        byte b2 = $$a[15];
                        Object[] objArr18 = new Object[1];
                        a(b2, r3[34], b2, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c3, i12, trimmedLength, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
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
        int i13 = ((int[]) objArr[c])[0];
        int i14 = ((int[]) objArr[2])[0];
        if (i14 != i13) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                while (i2 < strArr2.length) {
                    int i15 = ColorUtilsCompanion + 55;
                    WakelockPlusApiCompanion = i15 % 128;
                    if (i15 % 2 == 0) {
                        arrayList.add(strArr2[i2]);
                        i2 += 8;
                    } else {
                        arrayList.add(strArr2[i2]);
                        i2++;
                    }
                }
            }
            throw new RuntimeException(String.valueOf(i14));
        }
        int i16 = WakelockPlusApiCompanion + 15;
        ColorUtilsCompanion = i16 % 128;
        int i17 = i16 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i18 = ((int[]) objArr[0])[0];
        int i19 = ((int[]) objArr[2])[0];
        int i20 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i21 = i18 + 251074996 + ((~((~iIdentityHashCode) | 1054662526)) * PaymentManager.ERROR_SPAY_RESET) + ((109334142 | iIdentityHashCode) * 116) + (((~(iIdentityHashCode | (-1046256391))) | 100928006) * 116);
        int i22 = (i21 << 13) ^ i21;
        int i23 = i22 ^ (i22 >>> 17);
        ((int[]) objArr19[0])[0] = i23 ^ (i23 << 5);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        this.id = extras.getString("id");
        InAppBrowserManager inAppBrowserManager = InAppBrowserManager.shared.get(extras.getString("managerId"));
        this.manager = inAppBrowserManager;
        if (inAppBrowserManager == null || (inAppWebViewFlutterPlugin = inAppBrowserManager.plugin) == null || inAppWebViewFlutterPlugin.messenger == null) {
            return;
        }
        Map<String, Object> map = (Map) extras.getSerializable("settings");
        this.customSettings.parse2(map);
        this.windowId = Integer.valueOf(extras.getInt("windowId"));
        setContentView(R.layout.activity_web_view);
        Map<String, Object> map2 = (Map) extras.getSerializable("pullToRefreshInitialSettings");
        BinaryMessenger binaryMessenger = this.manager.plugin.messenger;
        StringBuilder sb = new StringBuilder(PullToRefreshLayout.METHOD_CHANNEL_NAME_PREFIX);
        sb.append(this.id);
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, sb.toString());
        PullToRefreshSettings pullToRefreshSettings = new PullToRefreshSettings();
        pullToRefreshSettings.parse2(map2);
        PullToRefreshLayout pullToRefreshLayout = (PullToRefreshLayout) findViewById(R.id.pullToRefresh);
        this.pullToRefreshLayout = pullToRefreshLayout;
        pullToRefreshLayout.channelDelegate = new PullToRefreshChannelDelegate(pullToRefreshLayout, methodChannel);
        PullToRefreshLayout pullToRefreshLayout2 = this.pullToRefreshLayout;
        pullToRefreshLayout2.settings = pullToRefreshSettings;
        pullToRefreshLayout2.prepare();
        InAppWebView inAppWebView = (InAppWebView) findViewById(R.id.webView);
        this.webView = inAppWebView;
        String str = this.id;
        inAppWebView.id = str;
        inAppWebView.windowId = this.windowId;
        inAppWebView.inAppBrowserDelegate = this;
        InAppWebViewFlutterPlugin inAppWebViewFlutterPlugin2 = this.manager.plugin;
        inAppWebView.plugin = inAppWebViewFlutterPlugin2;
        FindInteractionController findInteractionController = new FindInteractionController(inAppWebView, inAppWebViewFlutterPlugin2, str, null);
        this.webView.findInteractionController = findInteractionController;
        findInteractionController.prepare();
        BinaryMessenger binaryMessenger2 = this.manager.plugin.messenger;
        StringBuilder sb2 = new StringBuilder(METHOD_CHANNEL_NAME_PREFIX);
        sb2.append(this.id);
        MethodChannel methodChannel2 = new MethodChannel(binaryMessenger2, sb2.toString());
        this.channelDelegate = new InAppBrowserChannelDelegate(methodChannel2);
        InAppWebView inAppWebView2 = this.webView;
        inAppWebView2.channelDelegate = new WebViewChannelDelegate(inAppWebView2, methodChannel2);
        this.fromActivity = extras.getString("fromActivity");
        Map<String, Object> map3 = (Map) extras.getSerializable("contextMenu");
        List list = (List) extras.getSerializable("initialUserScripts");
        Iterator it = ((List) extras.getSerializable("menuItems")).iterator();
        int i24 = WakelockPlusApiCompanion + 107;
        ColorUtilsCompanion = i24 % 128;
        while (true) {
            int i25 = i24 % 2;
            if (!it.hasNext()) {
                break;
            }
            this.menuItems.add(InAppBrowserMenuItem.fromMap((Map) it.next()));
            i24 = WakelockPlusApiCompanion + 111;
            ColorUtilsCompanion = i24 % 128;
        }
        InAppWebViewSettings inAppWebViewSettings = new InAppWebViewSettings();
        inAppWebViewSettings.parse2(map);
        InAppWebView inAppWebView3 = this.webView;
        inAppWebView3.customSettings = inAppWebViewSettings;
        inAppWebView3.contextMenu = map3;
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(UserScript.fromMap((Map) it2.next()));
            }
        }
        this.webView.userContentController.addUserOnlyScripts(arrayList2);
        this.actionBar = getSupportActionBar();
        prepareView();
        if (this.windowId.intValue() != -1) {
            InAppWebViewFlutterPlugin inAppWebViewFlutterPlugin3 = this.webView.plugin;
            if (inAppWebViewFlutterPlugin3 != null && (inAppWebViewManager = inAppWebViewFlutterPlugin3.inAppWebViewManager) != null && (message = inAppWebViewManager.windowWebViewMessages.get(this.windowId)) != null) {
                ((WebView.WebViewTransport) message.obj).setWebView(this.webView);
                message.sendToTarget();
            }
        } else {
            String string = extras.getString("initialFile");
            int i26 = ((int[]) objArr19[0])[0];
            int i27 = i26 * i26;
            int i28 = -(1119174886 * i26);
            int i29 = (i27 & i28) + (i27 | i28);
            int i30 = -(i26 * 210907246);
            int i31 = ((i29 ^ i30) + ((i30 & i29) << 1)) - (-2041630948);
            int i32 = i31 >> 27;
            int i33 = (((i32 | (-63)) << 1) - (i32 ^ (-63))) / 32;
            int i34 = (i33 & 1) + (i33 | 1);
            int i35 = ((i31 | i34) << 1) - (i34 ^ i31);
            int i36 = i31 >> 29;
            int i37 = ((i36 ^ (-15)) + ((i36 & (-15)) << 1)) / 8;
            int i38 = -((((i37 | 1) << 1) - (i37 ^ 1)) ^ i35);
            int i39 = (i38 ^ 2) + ((i38 & 2) << 1);
            int i40 = i39 >> 16;
            int i41 = (((-131071) & i40) + (i40 | (-131071))) / C.DEFAULT_BUFFER_SEGMENT_SIZE;
            int i42 = ((i41 | 1) << 1) - (i41 ^ 1);
            Map map4 = (Map) extras.getSerializable("9/30/initialUrlRequest".substring(16600 / (((-(((i42 | 1) << 1) - (i42 ^ 1))) & i39) * 1660)));
            String string2 = extras.getString("initialData");
            if (string != null) {
                try {
                    this.webView.loadFile(string);
                } catch (IOException unused2) {
                    return;
                }
            } else if (string2 != null) {
                this.webView.loadDataWithBaseURL(extras.getString("initialBaseUrl"), string2, extras.getString("initialMimeType"), extras.getString("initialEncoding"), extras.getString("initialHistoryUrl"));
            } else if (map4 != null && (uRLRequestFromMap = URLRequest.fromMap(map4)) != null) {
                this.webView.loadUrl(uRLRequestFromMap);
            }
        }
        InAppBrowserChannelDelegate inAppBrowserChannelDelegate = this.channelDelegate;
        if (inAppBrowserChannelDelegate != null) {
            int i43 = WakelockPlusApiCompanion + 75;
            ColorUtilsCompanion = i43 % 128;
            if (i43 % 2 == 0) {
                inAppBrowserChannelDelegate.onBrowserCreated();
            } else {
                inAppBrowserChannelDelegate.onBrowserCreated();
                throw null;
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char c2 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
            int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 873;
            int offsetAfter = 35 - TextUtils.getOffsetAfter("", 0);
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, r1[34], b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, bitsPerPixel, offsetAfter, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(null, 127 - (ViewConfiguration.getLongPressTimeout() >> 16), new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cAlpha = (char) Color.alpha(0);
            int trimmedLength = TextUtils.getTrimmedLength("") + 872;
            int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 35;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr[23], bArr[29], bArr[18], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, trimmedLength, keyRepeatDelay, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
                int i3 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 35;
                byte[] bArr2 = $$a;
                byte b2 = bArr2[7];
                byte b3 = bArr2[15];
                byte b4 = bArr2[11];
                Object[] objArr6 = new Object[1];
                a(b2, b3, b4, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, scrollBarSize, i3, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int layoutDirection = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().getLayoutDirection();
            int i6 = (((289909476 + (((~((-977678209) | layoutDirection)) | 167913984) * 336)) + (((~(layoutDirection | 177912324)) | (-987676549)) * (-168))) + (((~((~layoutDirection) | 177912324)) | (-977678209)) * 168)) - 646768004;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(null, 127 - (ViewConfiguration.getTapTimeout() >> 16), new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.preference_copied).substring(0, 11).length() + 116, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {874241663};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (ViewConfiguration.getTapTimeout() >> 16) + 1188, 33 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -646768004, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int i9 = 872 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int iGreen = 35 - Color.green(0);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[7], bArr3[15], bArr3[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, i9, iGreen, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.red(0), 1089 - TextUtils.indexOf((CharSequence) "", '0'), 52 - View.MeasureSpec.makeMeasureSpec(0, 0)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c3 = (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                    int i10 = 873 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                    int scrollBarSize2 = 35 - (ViewConfiguration.getScrollBarSize() >> 8);
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[7], bArr4[15], bArr4[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c3, i10, scrollBarSize2, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.generic_error_no_keyguard).substring(4, 6).length() + 125, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                        int size = 872 - View.MeasureSpec.getSize(0);
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 36;
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr5[23], bArr5[29], bArr5[18], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, size, iLastIndexOf, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                        int modifierMetaStateMask2 = ((byte) KeyEvent.getModifierMetaStateMask()) + 873;
                        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 35;
                        byte b5 = $$a[15];
                        Object[] objArr18 = new Object[1];
                        a(b5, r2[34], b5, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, modifierMetaStateMask2, packedPositionGroup, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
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
            int i13 = WakelockPlusApiCompanion + 79;
            ColorUtilsCompanion = i13 % 128;
            int i14 = i13 % 2;
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i18 = i15 + ((((~((-527428864) | r1)) | 437190778) * (-566)) - 502532288) + ((~(System.identityHashCode(this) | (-90238086))) * 566);
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr19[0])[0] = i20 ^ (i20 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i21 = WakelockPlusApiCompanion + 113;
            ColorUtilsCompanion = i21 % 128;
            int i22 = i21 % 2;
            while (i2 < strArr3.length) {
                int i23 = ColorUtilsCompanion + 1;
                WakelockPlusApiCompanion = i23 % 128;
                if (i23 % 2 == 0) {
                    arrayList.add(strArr3[i2]);
                    i2 += 114;
                } else {
                    arrayList.add(strArr3[i2]);
                    i2++;
                }
            }
        }
        throw new RuntimeException(String.valueOf(i12));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ColorUtilsCompanion + 77;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            int i4 = 96 / 0;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onStart();
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 65;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public void show() {
        int i = 2 % 2;
        this.isHidden = false;
        Intent intent = new Intent(this, (Class<?>) InAppBrowserActivity.class);
        intent.setFlags(131072);
        startActivityIfNeeded(intent, 0);
        int i2 = WakelockPlusApiCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public void shareButtonClicked(MenuItem menuItem) {
        String url;
        int i = 2 % 2;
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        InAppWebView inAppWebView = this.webView;
        if (inAppWebView != null) {
            int i2 = WakelockPlusApiCompanion + 121;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            url = inAppWebView.getUrl();
            int i4 = ColorUtilsCompanion + 49;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            url = "";
        }
        intent.putExtra("android.intent.extra.TEXT", url);
        startActivity(Intent.createChooser(intent, "Share"));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setSettings(com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserSettings r6, java.util.HashMap<java.lang.String, java.lang.Object> r7) {
        /*
            Method dump skipped, instruction units count: 551
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity.setSettings(com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserSettings, java.util.HashMap):void");
    }

    public void reloadButtonClicked(MenuItem menuItem) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        reload();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public void reload() {
        int i = 2 % 2;
        InAppWebView inAppWebView = this.webView;
        if (inAppWebView != null) {
            int i2 = ColorUtilsCompanion + 121;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            inAppWebView.reload();
            if (i3 == 0) {
                throw null;
            }
        }
        int i4 = WakelockPlusApiCompanion + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        int i2;
        int i3 = 2 % 2;
        if (i == 4) {
            if (this.customSettings.shouldCloseOnBackButtonPressed.booleanValue()) {
                close(null);
                return true;
            }
            if (!(!this.customSettings.allowGoBackWithBackButton.booleanValue())) {
                int i4 = WakelockPlusApiCompanion + 15;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    canGoBack();
                    throw null;
                }
                if (!(!canGoBack())) {
                    int i5 = ColorUtilsCompanion + 17;
                    WakelockPlusApiCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    goBack();
                    if (i6 == 0) {
                        i2 = 88;
                        int i7 = i2 / 0;
                    }
                } else if (this.customSettings.closeOnCannotGoBack.booleanValue()) {
                    int i8 = WakelockPlusApiCompanion + 23;
                    ColorUtilsCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    close(null);
                    if (i9 != 0) {
                        i2 = 26;
                        int i72 = i2 / 0;
                    }
                }
                return true;
            }
            if (!this.customSettings.shouldCloseOnBackButtonPressed.booleanValue()) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        dispose();
        super.onDestroy();
        int i4 = ColorUtilsCompanion + 119;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        String str;
        String title;
        int i = 2 % 2;
        this.menu = menu;
        String url = "";
        if (this.actionBar != null && ((str = this.customSettings.toolbarTopFixedTitle) == null || str.isEmpty())) {
            ActionBar actionBar = this.actionBar;
            InAppWebView inAppWebView = this.webView;
            if (inAppWebView != null) {
                int i2 = ColorUtilsCompanion + 79;
                WakelockPlusApiCompanion = i2 % 128;
                int i3 = i2 % 2;
                title = inAppWebView.getTitle();
            } else {
                title = "";
            }
            actionBar.IsEnabledMessage(title);
        }
        Menu menu2 = this.menu;
        if (menu2 == null) {
            return super.onCreateOptionsMenu(menu);
        }
        if (menu2 instanceof MenuBuilder) {
            ((MenuBuilder) menu2).setOptionalIconsVisible(true);
        }
        getMenuInflater().inflate(R.menu.menu_main, this.menu);
        MenuItem menuItemFindItem = this.menu.findItem(R.id.menu_search);
        if (menuItemFindItem != null) {
            int i4 = WakelockPlusApiCompanion + 109;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (this.customSettings.hideUrlBar.booleanValue()) {
                int i6 = WakelockPlusApiCompanion + 3;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                menuItemFindItem.setVisible(false);
            }
            SearchView searchView = (SearchView) menuItemFindItem.getActionView();
            this.searchView = searchView;
            if (searchView != null) {
                searchView.setFocusable(true);
                SearchView searchView2 = this.searchView;
                InAppWebView inAppWebView2 = this.webView;
                if (inAppWebView2 != null) {
                    url = inAppWebView2.getUrl();
                    int i8 = ColorUtilsCompanion + 115;
                    WakelockPlusApiCompanion = i8 % 128;
                    int i9 = i8 % 2;
                }
                searchView2.setQuery(url, false);
                this.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity.1
                    @Override // android.widget.SearchView.OnQueryTextListener
                    public boolean onQueryTextChange(String str2) {
                        return false;
                    }

                    @Override // android.widget.SearchView.OnQueryTextListener
                    public boolean onQueryTextSubmit(String str2) {
                        if (str2.isEmpty()) {
                            return false;
                        }
                        InAppWebView inAppWebView3 = InAppBrowserActivity.this.webView;
                        if (inAppWebView3 != null) {
                            inAppWebView3.loadUrl(str2);
                        }
                        SearchView searchView3 = InAppBrowserActivity.this.searchView;
                        if (searchView3 != null) {
                            searchView3.setQuery("", false);
                            InAppBrowserActivity.this.searchView.setIconified(true);
                        }
                        return true;
                    }
                });
                this.searchView.setOnCloseListener(new SearchView.OnCloseListener() { // from class: com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity.2
                    @Override // android.widget.SearchView.OnCloseListener
                    public boolean onClose() {
                        SearchView searchView3 = InAppBrowserActivity.this.searchView;
                        if (searchView3 != null && searchView3.getQuery().toString().isEmpty()) {
                            InAppBrowserActivity inAppBrowserActivity = InAppBrowserActivity.this;
                            SearchView searchView4 = inAppBrowserActivity.searchView;
                            InAppWebView inAppWebView3 = inAppBrowserActivity.webView;
                            searchView4.setQuery(inAppWebView3 != null ? inAppWebView3.getUrl() : "", false);
                        }
                        return false;
                    }
                });
                this.searchView.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity.3
                    @Override // android.view.View.OnFocusChangeListener
                    public void onFocusChange(View view, boolean z) {
                        SearchView searchView3;
                        if (z || (searchView3 = InAppBrowserActivity.this.searchView) == null) {
                            return;
                        }
                        searchView3.setQuery("", false);
                        InAppBrowserActivity.this.searchView.setIconified(true);
                    }
                });
                int i10 = WakelockPlusApiCompanion + 71;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
            }
        }
        if (this.customSettings.hideDefaultMenuItems.booleanValue()) {
            MenuItem menuItemFindItem2 = this.menu.findItem(R.id.action_close);
            if (menuItemFindItem2 != null) {
                menuItemFindItem2.setVisible(false);
            }
            MenuItem menuItemFindItem3 = this.menu.findItem(R.id.action_go_back);
            if (menuItemFindItem3 != null) {
                int i12 = ColorUtilsCompanion + 115;
                WakelockPlusApiCompanion = i12 % 128;
                int i13 = i12 % 2;
                menuItemFindItem3.setVisible(false);
                int i14 = WakelockPlusApiCompanion + 55;
                ColorUtilsCompanion = i14 % 128;
                int i15 = i14 % 2;
            }
            MenuItem menuItemFindItem4 = this.menu.findItem(R.id.action_reload);
            if (menuItemFindItem4 != null) {
                menuItemFindItem4.setVisible(false);
            }
            MenuItem menuItemFindItem5 = this.menu.findItem(R.id.action_go_forward);
            if (menuItemFindItem5 != null) {
                menuItemFindItem5.setVisible(false);
            }
            MenuItem menuItemFindItem6 = this.menu.findItem(R.id.action_share);
            if (menuItemFindItem6 != null) {
                int i16 = ColorUtilsCompanion + 123;
                WakelockPlusApiCompanion = i16 % 128;
                int i17 = i16 % 2;
                menuItemFindItem6.setVisible(false);
            }
        }
        for (final InAppBrowserMenuItem inAppBrowserMenuItem : this.menuItems) {
            MenuItem menuItemAdd = this.menu.add(0, inAppBrowserMenuItem.getId(), inAppBrowserMenuItem.getOrder() != null ? inAppBrowserMenuItem.getOrder().intValue() : 0, inAppBrowserMenuItem.getTitle());
            if (inAppBrowserMenuItem.isShowAsAction()) {
                menuItemAdd.setShowAsAction(2);
            }
            Object icon = inAppBrowserMenuItem.getIcon();
            if (icon != null) {
                if (icon instanceof AndroidResource) {
                    menuItemAdd.setIcon(((AndroidResource) icon).getIdentifier(this));
                } else {
                    menuItemAdd.setIcon(Util.drawableFromBytes(this, (byte[]) icon));
                }
                String iconColor = inAppBrowserMenuItem.getIconColor();
                if (iconColor != null) {
                    int i18 = ColorUtilsCompanion + 5;
                    WakelockPlusApiCompanion = i18 % 128;
                    if (i18 % 2 == 0) {
                        iconColor.isEmpty();
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    if (!iconColor.isEmpty()) {
                        menuItemAdd.getIcon().setTint(Color.parseColor(iconColor));
                    }
                } else {
                    continue;
                }
            }
            menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity.4
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public boolean onMenuItemClick(MenuItem menuItem) {
                    Callback.onMenuItemClick_enter(menuItem);
                    try {
                        InAppBrowserChannelDelegate inAppBrowserChannelDelegate = InAppBrowserActivity.this.channelDelegate;
                        if (inAppBrowserChannelDelegate != null) {
                            inAppBrowserChannelDelegate.onMenuItemClicked(inAppBrowserMenuItem);
                        }
                        return true;
                    } finally {
                        Callback.onMenuItemClick_exit();
                    }
                }
            });
        }
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 43;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            this.activityResultListeners.iterator();
            throw null;
        }
        Iterator<ActivityResultListener> it = this.activityResultListeners.iterator();
        while (!(!it.hasNext())) {
            int i5 = ColorUtilsCompanion + 31;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (it.next().onActivityResult(i, i2, intent)) {
                return;
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    public void hide() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 89 / 0;
            if (this.fromActivity == null) {
                return;
            }
        } else if (this.fromActivity == null) {
            return;
        }
        try {
            this.isHidden = true;
            Intent intent = new Intent(this, Class.forName(this.fromActivity));
            intent.setFlags(131072);
            startActivityIfNeeded(intent, 0);
            int i4 = WakelockPlusApiCompanion + 71;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (ClassNotFoundException unused) {
        }
    }

    public void goForwardButtonClicked(MenuItem menuItem) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        goForward();
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
    }

    public void goForward() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this.webView == null || !canGoForward()) {
            return;
        }
        int i3 = WakelockPlusApiCompanion + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.webView.goForward();
        if (i4 != 0) {
            int i5 = 35 / 0;
        }
    }

    public void goBackButtonClicked(MenuItem menuItem) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        goBack();
        if (i3 != 0) {
            int i4 = 13 / 0;
        }
    }

    public void goBack() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this.webView == null || (!canGoBack())) {
            return;
        }
        int i4 = WakelockPlusApiCompanion + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        this.webView.goBack();
    }

    public Map<String, Object> getCustomSettings() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        InAppWebView inAppWebView = this.webView;
        Map<String, Object> customSettings = inAppWebView != null ? inAppWebView.getCustomSettings() : null;
        InAppBrowserSettings inAppBrowserSettings = this.customSettings;
        if (inAppBrowserSettings == null) {
            return null;
        }
        if (customSettings != null) {
            Map<String, Object> realSettings = inAppBrowserSettings.getRealSettings(this);
            realSettings.putAll(customSettings);
            return realSettings;
        }
        int i3 = ColorUtilsCompanion + 21;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserDelegate
    public List<ActivityResultListener> getActivityResultListeners() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<ActivityResultListener> list = this.activityResultListeners;
        int i5 = i2 + 15;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserDelegate
    public Activity getActivity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 121;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return this;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        InAppWebViewFlutterPlugin inAppWebViewFlutterPlugin;
        InAppWebViewChromeClient inAppWebViewChromeClient;
        int i = 2 % 2;
        InAppBrowserChannelDelegate inAppBrowserChannelDelegate = this.channelDelegate;
        if (inAppBrowserChannelDelegate != null) {
            int i2 = WakelockPlusApiCompanion + 93;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            inAppBrowserChannelDelegate.dispose();
            this.channelDelegate = null;
        }
        this.activityResultListeners.clear();
        InAppWebView inAppWebView = this.webView;
        if (inAppWebView != null) {
            int i4 = WakelockPlusApiCompanion + 3;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            InAppBrowserManager inAppBrowserManager = this.manager;
            if (inAppBrowserManager != null && (inAppWebViewFlutterPlugin = inAppBrowserManager.plugin) != null) {
                int i6 = ColorUtilsCompanion + 53;
                WakelockPlusApiCompanion = i6 % 128;
                int i7 = i6 % 2;
                ActivityPluginBinding activityPluginBinding = inAppWebViewFlutterPlugin.activityPluginBinding;
                if (activityPluginBinding != null && (inAppWebViewChromeClient = inAppWebView.inAppWebViewChromeClient) != null) {
                    activityPluginBinding.removeActivityResultListener(inAppWebViewChromeClient);
                }
            }
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.container);
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
            this.webView.dispose();
            this.webView = null;
            finish();
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserDelegate
    public void didUpdateVisitedHistory(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SearchView searchView = this.searchView;
        if (searchView != null) {
            searchView.setQuery(str, false);
        }
        int i4 = WakelockPlusApiCompanion + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserDelegate
    public void didStartNavigation(String str) {
        int i = 2 % 2;
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            int i2 = ColorUtilsCompanion + 93;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            progressBar.setProgress(0);
            int i4 = ColorUtilsCompanion + 3;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        SearchView searchView = this.searchView;
        if (searchView != null) {
            int i6 = WakelockPlusApiCompanion + 19;
            ColorUtilsCompanion = i6 % 128;
            searchView.setQuery(str, i6 % 2 != 0);
        }
        int i7 = WakelockPlusApiCompanion + 37;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserDelegate
    public void didFinishNavigation(String str) {
        int i = 2 % 2;
        SearchView searchView = this.searchView;
        if (searchView != null) {
            searchView.setQuery(str, false);
            int i2 = ColorUtilsCompanion + 21;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
        int i4 = ColorUtilsCompanion + 81;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserDelegate
    public void didFailNavigation(String str, int i, String str2) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 101;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            int i6 = i4 + 85;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            progressBar.setProgress(0);
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserDelegate
    public void didChangeTitle(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.actionBar != null) {
            String str2 = this.customSettings.toolbarTopFixedTitle;
            if (str2 != null) {
                int i3 = ColorUtilsCompanion + 89;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                if (!str2.isEmpty()) {
                    return;
                }
            }
            this.actionBar.IsEnabledMessage(str);
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserDelegate
    public void didChangeProgress(int i) {
        int i2 = 2 % 2;
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            int i3 = ColorUtilsCompanion + 55;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            progressBar.setVisibility(0);
            if (Build.VERSION.SDK_INT >= 24) {
                int i5 = WakelockPlusApiCompanion + 65;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                this.progressBar.setProgress(i, true);
            } else {
                this.progressBar.setProgress(i);
            }
            if (i == 100) {
                int i7 = WakelockPlusApiCompanion + 5;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                this.progressBar.setVisibility(8);
            }
        }
    }

    public void closeButtonClicked(MenuItem menuItem) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        close(null);
        int i4 = WakelockPlusApiCompanion + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public void close(MethodChannel.Result result) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        InAppBrowserChannelDelegate inAppBrowserChannelDelegate = this.channelDelegate;
        if (inAppBrowserChannelDelegate != null) {
            int i5 = i3 + 105;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            inAppBrowserChannelDelegate.onExit();
            if (i6 == 0) {
                int i7 = 43 / 0;
            }
        }
        dispose();
        if (result != null) {
            int i8 = ColorUtilsCompanion + 53;
            WakelockPlusApiCompanion = i8 % 128;
            int i9 = i8 % 2;
            result.success(Boolean.TRUE);
        }
        int i10 = ColorUtilsCompanion + 39;
        WakelockPlusApiCompanion = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    public boolean canGoForward() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        int i4 = i3 % 128;
        WakelockPlusApiCompanion = i4;
        int i5 = i3 % 2;
        InAppWebView inAppWebView = this.webView;
        if (inAppWebView != null) {
            int i6 = i4 + 95;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return inAppWebView.canGoForward();
        }
        int i8 = i2 + 27;
        WakelockPlusApiCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 23 / 0;
        }
        return false;
    }

    public boolean canGoBack() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        InAppWebView inAppWebView = this.webView;
        if (inAppWebView == null) {
            return false;
        }
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        boolean zCanGoBack = inAppWebView.canGoBack();
        if (i6 != 0) {
            int i7 = 43 / 0;
        }
        return zCanGoBack;
    }

    private void prepareView() {
        ProgressBar progressBar;
        int i;
        int i2 = 2 % 2;
        InAppWebView inAppWebView = this.webView;
        if (inAppWebView != null) {
            inAppWebView.prepare();
        }
        if (this.customSettings.hidden.booleanValue()) {
            hide();
        } else {
            show();
        }
        ProgressBar progressBar2 = (ProgressBar) findViewById(R.id.progressBar);
        this.progressBar = progressBar2;
        if (progressBar2 != null) {
            int i3 = WakelockPlusApiCompanion + 33;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (!this.customSettings.hideProgressBar.booleanValue()) {
                progressBar = this.progressBar;
                i = 100;
            } else {
                int i5 = WakelockPlusApiCompanion + 29;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                progressBar = this.progressBar;
                i = 0;
            }
            progressBar.setMax(i);
        }
        ActionBar actionBar = this.actionBar;
        if (actionBar != null) {
            actionBar.FlutterError(true ^ this.customSettings.hideTitleBar.booleanValue());
            if (this.customSettings.hideToolbarTop.booleanValue()) {
                int i7 = ColorUtilsCompanion + 97;
                WakelockPlusApiCompanion = i7 % 128;
                int i8 = i7 % 2;
                this.actionBar.IsEnabledMessageCompanion();
            }
            String str = this.customSettings.toolbarTopBackgroundColor;
            if (str != null && !str.isEmpty()) {
                this.actionBar.IsEnabledMessageCompanion(new ColorDrawable(Color.parseColor(this.customSettings.toolbarTopBackgroundColor)));
            }
            String str2 = this.customSettings.toolbarTopFixedTitle;
            if (str2 != null) {
                int i9 = WakelockPlusApiCompanion + 63;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                if (str2.isEmpty()) {
                    return;
                }
                int i11 = ColorUtilsCompanion + 97;
                WakelockPlusApiCompanion = i11 % 128;
                int i12 = i11 % 2;
                this.actionBar.IsEnabledMessage(this.customSettings.toolbarTopFixedTitle);
            }
        }
    }
}
