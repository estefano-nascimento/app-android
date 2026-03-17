package com.qualtrics.digital;

import android.app.Fragment;
import android.app.FragmentManager;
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
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.common.base.Ascii;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.Gson;
import com.qualtrics.digital.QualtricsPopOverFragment;
import com.qualtrics.digital.theming.prompt.MobileAppPromptTheme;
import com.qualtrics.digital.ui.EdgeToEdge;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes10.dex */
public class QualtricsPopOverActivity extends AppCompatActivity implements QualtricsPopOverFragment.OnCreativeButtonPressedListener {
    private QualtricsSurveyFragment a;
    private Fragment b;
    private FrameLayout c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private boolean j;
    private PopOverCreative k;
    protected ReviewFactoryHelper l;
    private static final byte[] $$c = {19, -119, -37, -89};
    private static final int $$d = 255;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.SUB, 62, -27, 48, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 31;
    private static int ColorUtilsCompanion = 0;
    private static int ColorUtils = 1;
    private static char[] IsEnabledMessage = {7186, 42479, 28659, 12759, 64468, 48544, 18363, 2499, 54156, 38274, 24361, 57670, 43858, 27978, 14139, 63800, 33598, 17698, 3867, 53482, 39672, 23746, 50796, 32663, 46476, 60335, 8626, 26582, 40385, 54213, 2556, 20458, 34065, 15131, 28984, 46894, 60752, 59564, 20821, 39764, 50545, 3872, 18704, 45835, 64822, 10033, 24938, 44001, 5593, 24557, 39416, 50079, 3461, 22038, 61417, 9726, 31687, 45507, 63404, 3495, 17304, 39335, 57244, 5496, 43889, 57700, 10074, 32039, 45876};
    private static long IsEnabledMessageCompanion = -799358568887383332L;

    public final class CreativeButtonActionKeys {
        public CreativeButtonActionKeys() {
        }
    }

    public final class IntentKeys {
        public IntentKeys() {
        }
    }

    class a implements OnCompleteListener {
        a() {
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(Task task) {
            QualtricsPopOverActivity.this.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, int r7, int r8) {
        /*
            int r8 = r8 * 3
            int r0 = 1 - r8
            byte[] r1 = com.qualtrics.digital.QualtricsPopOverActivity.$$c
            int r7 = r7 * 3
            int r7 = 3 - r7
            int r6 = r6 * 3
            int r6 = 101 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L19
            r3 = r7
            r7 = r8
            r4 = r2
            goto L30
        L19:
            r3 = r2
        L1a:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L27:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L30:
            int r6 = -r6
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsPopOverActivity.$$e(byte, int, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m(short r7, short r8, int r9, java.lang.Object[] r10) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 67
            byte[] r0 = com.qualtrics.digital.QualtricsPopOverActivity.$$a
            int r9 = r9 * 3
            int r9 = r9 + 4
            int r8 = 25 - r8
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r7 = r9
            r4 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L25:
            r3 = r0[r9]
            r6 = r9
            r9 = r7
            r7 = r6
        L2a:
            int r3 = -r3
            int r9 = r9 + r3
            int r7 = r7 + 1
            r3 = r4
            r6 = r9
            r9 = r7
            r7 = r6
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsPopOverActivity.m(short, short, int, java.lang.Object[]):void");
    }

    private /* synthetic */ void a(ReviewManager reviewManager, Task task) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            task.isSuccessful();
            obj.hashCode();
            throw null;
        }
        if (task.isSuccessful()) {
            reviewManager.launchReviewFlow(this, (ReviewInfo) task.getResult()).addOnCompleteListener(new a());
            int i3 = ColorUtilsCompanion + 117;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = ColorUtilsCompanion + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private void b() {
        int i = 2 % 2;
        Buttons buttons = this.k.CreativeDefinition.Options.Buttons;
        if (buttons.ButtonStyle.equals(DynamicLink.Builder.KEY_LINK)) {
            int i2 = ColorUtils + 61;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                String str = buttons.LinkColor;
                buttons.ButtonOne.Color = str;
                buttons.ButtonTwo.Color = str;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str2 = buttons.LinkColor;
            buttons.ButtonOne.Color = str2;
            buttons.ButtonTwo.Color = str2;
        }
        int i3 = ColorUtils + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static void n(int i, int i2, char c, Object[] objArr) throws Throwable {
        int i3 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i4 = $11 + 7;
            $10 = i4 % 128;
            int i5 = i4 % 2;
            int i6 = artificialStackFrames.IsEnabledMessage;
            try {
                Object[] objArr2 = {Integer.valueOf(IsEnabledMessage[i2 + i6])};
                Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (46918 - Gravity.getAbsoluteGravity(0, 0)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1682, 33 - (ViewConfiguration.getScrollBarSize() >> 8), -686210087, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i6), Long.valueOf(IsEnabledMessageCompanion), Integer.valueOf(c)};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                if (objColorUtils2 == null) {
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                    int i7 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 2638;
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 43;
                    byte b3 = (byte) ($$d & 1);
                    byte b4 = (byte) (b3 - 1);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, i7, iLastIndexOf, -1974939032, false, $$e(b3, b4, b4), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i6] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.blue(0), 5125 - (ViewConfiguration.getEdgeSlop() >> 16), 79 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr = new char[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i8 = $11 + 75;
            $10 = i8 % 128;
            int i9 = i8 % 2;
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            try {
                Object[] objArr5 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 5125 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 80 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
                int i10 = $11 + 53;
                $10 = i10 % 128;
                int i11 = i10 % 2;
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        objArr[0] = new String(cArr);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        overridePendingTransition(0, android.R.anim.fade_out);
        int i4 = ColorUtilsCompanion + 87;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            finish();
            overridePendingTransition(1, android.R.anim.fade_out);
        } else {
            finish();
            overridePendingTransition(0, android.R.anim.fade_out);
        }
        int i3 = ColorUtilsCompanion + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    private boolean a() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zPerformRedirectIfNeeded = this.a.performRedirectIfNeeded();
        int i4 = ColorUtilsCompanion + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return zPerformRedirectIfNeeded;
        }
        throw null;
    }

    private void a(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Qualtrics.instance().properties.a(this.e, this.k.CreativeDefinition.CreativeID, str);
        int i4 = ColorUtils + 89;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        if (a() != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (a() != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        r7.a.setWebViewShown(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        getFragmentManager().beginTransaction().setCustomAnimations(android.R.animator.fade_in, 0).replace(r7.c.getId(), r7.a).show(r7.a).commit();
        r7.a.setWebViewShown(true);
        r8 = com.qualtrics.digital.QualtricsPopOverActivity.ColorUtilsCompanion + 23;
        com.qualtrics.digital.QualtricsPopOverActivity.ColorUtils = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007d, code lost:
    
        if ((r8 % 2) != 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007f, code lost:
    
        r8 = 20 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0082, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return;
     */
    @Override // com.qualtrics.digital.QualtricsPopOverFragment.OnCreativeButtonPressedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreativeButtonPressed(java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsPopOverActivity.onCreativeButtonPressed(java.lang.String):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        Object[] objArr;
        MobileAppPromptTheme mobileAppPromptTheme;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
            int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 872;
            int i4 = 36 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
            byte[] bArr = $$a;
            byte b = bArr[18];
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            m(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, keyRepeatDelay, i4, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        n(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.screen_lock_prompt_message).substring(22, 24).codePointAt(1) + PaymentManager.ERROR_SPAY_RESET, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 12090), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        n(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_pane_title).substring(6, 7).length() + 14, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, (char) (Color.blue(0) + 62759), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            int capsMode = 872 - TextUtils.getCapsMode("", 0, 0);
            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 35;
            byte[] bArr2 = $$a;
            byte b3 = bArr2[15];
            byte b4 = bArr2[23];
            Object[] objArr5 = new Object[1];
            m(b3, b4, (byte) (b4 & 56), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), capsMode, absoluteGravity, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 872;
                int deadChar = 35 - KeyEvent.getDeadChar(0, 0);
                byte[] bArr3 = $$a;
                byte b5 = bArr3[11];
                byte b6 = bArr3[7];
                byte b7 = bArr3[34];
                Object[] objArr6 = new Object[1];
                m(b5, b6, b7, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, iCombineMeasuredStates, deadChar, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i7 = ((((-1674738664) + (((~((~iUptimeMillis) | (-8650849))) | (~(1138669311 | iUptimeMillis))) * (-302))) + ((~((-8650849) | iUptimeMillis)) * SpaySdk.ERROR_SPAY_FMM_LOCK)) + (((~(iUptimeMillis | 1130018463)) | 1113097242) * 302)) - 1814786941;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            n((ViewConfiguration.getPressedStateDuration() >> 16) + 16, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_copied_text).substring(0, 4).length() + 33, (char) (Gravity.getAbsoluteGravity(0, 0) + 56296), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            n(17 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 35, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_shift_shortcut_label).substring(0, 6).length() + 25931), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {902772263};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (Color.rgb(0, 0, 0) + 16777216), ExpandableListView.getPackedPositionChild(0L) + 1189, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 32, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1814786941, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cLastIndexOf2 = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
                    int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                    int windowTouchSlop = 35 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    m(bArr4[11], bArr4[7], bArr4[34], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf2, iIndexOf, windowTouchSlop, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.argb(0, 0, 0, 0), 1090 - View.combineMeasuredStates(0, 0), 52 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cLastIndexOf3 = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
                    int i10 = 872 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int i11 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 34;
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    m(bArr5[11], bArr5[7], bArr5[34], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf3, i10, i11, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    n(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_drag_handle_description).substring(4, 5).length() - 1, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_prompt_message).substring(0, 4).codePointAt(3) + 12093), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    n(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.use_fingerprint_label).substring(0, 2).length() + 13, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 62724), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                        int i12 = 873 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        int iIndexOf2 = TextUtils.indexOf("", "", 0, 0) + 35;
                        byte[] bArr6 = $$a;
                        byte b8 = bArr6[15];
                        byte b9 = bArr6[23];
                        Object[] objArr16 = new Object[1];
                        m(b8, b9, (byte) (b9 & 56), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, i12, iIndexOf2, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char mode = (char) View.MeasureSpec.getMode(0);
                        int i13 = 872 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                        int iMakeMeasureSpec = 35 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        byte[] bArr7 = $$a;
                        byte b10 = bArr7[18];
                        byte b11 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        m(b10, b11, b11, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(mode, i13, iMakeMeasureSpec, 573025130, false, (String) objArr17[0], null);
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
            if (strArr2 != null) {
                for (String str : strArr2) {
                    int i14 = ColorUtils + 59;
                    ColorUtilsCompanion = i14 % 128;
                    int i15 = i14 % 2;
                    arrayList.add(str);
                }
            }
            throw null;
        }
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i16 = ((int[]) objArr[0])[0];
        int i17 = ((int[]) objArr[2])[0];
        int i18 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i19 = ~((-46434821) | iIdentityHashCode);
        int i20 = (-1596446284) + ((12615684 | i19) * (-280)) + ((i19 | (~((-1109155713) | iIdentityHashCode))) * 140);
        int i21 = ~((-33819137) | iIdentityHashCode);
        int i22 = ~iIdentityHashCode;
        int i23 = i16 + i20 + (((~(i22 | (-1075336577))) | i21 | (~((-12615685) | i22))) * 140);
        int i24 = (i23 << 13) ^ i23;
        int i25 = i24 ^ (i24 >>> 17);
        ((int[]) objArr18[0])[0] = i25 ^ (i25 << 5);
        try {
            super.onCreate(bundle);
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.IsEnabledMessageCompanion(ContextCompat.getDrawable(this, R.drawable.bottom_border));
                supportActionBar.IsEnabledMessageCompanion(0.0f);
                supportActionBar.IsEnabledMessageCompanion();
            } else {
                B.a("Support action bar is null");
            }
            getWindow().setSoftInputMode(16);
            getWindow().addFlags(getIntent().getIntExtra("layoutFlags", 0));
            setTitle(R.string.qualtrics_dialog_text);
            EdgeToEdge.enableWhenSupportedFor(this);
            this.i = getPackageName();
            this.k = (PopOverCreative) new Gson().fromJson(getIntent().getStringExtra("creative"), PopOverCreative.class);
            this.d = getIntent().getStringExtra("url");
            Intent intent = getIntent();
            int i26 = ((int[]) objArr18[0])[0];
            int i27 = i26 * i26;
            int i28 = -(636349200 * i26);
            int i29 = ((i27 | i28) << 1) - (i27 ^ i28);
            int i30 = -(i26 * (-378389354));
            int i31 = (i29 & i30) + (i30 | i29);
            int i32 = ((i31 | (-844562455)) << 1) - ((-844562455) ^ i31);
            int i33 = i32 >> 27;
            int i34 = ((i33 & (-63)) + (i33 | (-63))) / 32;
            int i35 = (i34 & 1) + (i34 | 1);
            int i36 = ((i32 | i35) << 1) - (i35 ^ i32);
            int i37 = i32 >> 16;
            int i38 = -(i36 ^ ((((i37 & (-131071)) + (i37 | (-131071))) / com.appsamurai.storyly.exoplayer2.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) - (-1)));
            int i39 = (i38 ^ 3) + ((i38 & 3) << 1);
            int i40 = i39 >> 16;
            int i41 = ((i40 & (-131071)) + (i40 | (-131071))) / com.appsamurai.storyly.exoplayer2.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            int i42 = ((i41 | 1) << 1) - (i41 ^ 1);
            this.e = intent.getStringExtra("6|interceptID".substring(10398 / (((-(((i42 | 1) << 1) - (i42 ^ 1))) & i39) * 1733)));
            this.f = getIntent().getStringExtra("creativeID");
            this.g = getIntent().getStringExtra("actionSetID");
            this.j = getIntent().getBooleanExtra("autoCloseAtEndOfSurvey", false);
            StringBuilder sb = new StringBuilder("https://play.google.com/store/apps/details?id=");
            sb.append(this.i);
            this.h = sb.toString();
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            this.c = frameLayout;
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.c.setId(View.generateViewId());
            linearLayout.addView(this.c);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i43 = displayMetrics.widthPixels;
            this.b = QualtricsSurveyFragment.newInstance(this.h, this.e, this.f, this.g, this.i, this.j);
            this.a = QualtricsSurveyFragment.newInstance(this.d, this.e, this.f, this.g, this.i, this.j);
            FragmentManager fragmentManager = getFragmentManager();
            fragmentManager.beginTransaction().add(this.c.getId(), this.a).hide(this.a).commit();
            b();
            E e = new E(new F(getApplicationContext()));
            if (e.a(this.k.CreativeDefinition.Options)) {
                PopOverCreativeDefinition popOverCreativeDefinition = this.k.CreativeDefinition;
                popOverCreativeDefinition.Options = e.a(popOverCreativeDefinition.Options, Qualtrics.instance().b);
                mobileAppPromptTheme = Qualtrics.instance().b.getMobileAppPromptTheme();
                int i44 = ColorUtilsCompanion + 47;
                ColorUtils = i44 % 128;
                int i45 = i44 % 2;
            } else {
                mobileAppPromptTheme = null;
            }
            fragmentManager.beginTransaction().add(this.c.getId(), QualtricsPopOverFragment.newInstance(new Gson().toJson(this.k), i43, new Gson().toJson(mobileAppPromptTheme))).commit();
            setContentView(linearLayout);
            overridePendingTransition(android.R.anim.fade_in, 0);
            this.l = new ReviewFactoryHelper();
        } catch (Throwable th2) {
            AbstractC0374c.a(th2);
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            int mirror = AndroidCharacter.getMirror('0') + 824;
            int defaultSize = View.getDefaultSize(0, 0) + 35;
            byte[] bArr = $$a;
            byte b = bArr[18];
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            m(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, mirror, defaultSize, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        n(AndroidCharacter.getMirror('0') - 26, (-1) - TextUtils.lastIndexOf("", '0', 0, 0), (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 12125), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        n(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_invalid_year_range).substring(11, 12).codePointAt(0) - 17, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_activity_chooser_view_see_all).substring(1, 2).length() + 21, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_copied_text).substring(0, 4).length() + 62755), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
            int iIndexOf = 872 - TextUtils.indexOf("", "", 0);
            int i4 = 36 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
            byte[] bArr2 = $$a;
            byte b3 = bArr2[15];
            byte b4 = bArr2[23];
            Object[] objArr5 = new Object[1];
            m(b3, b4, (byte) (b4 & 56), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, iIndexOf, i4, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = ColorUtilsCompanion + 1;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0));
                int iBlue = Color.blue(0) + 872;
                int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 35;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                m(bArr3[11], bArr3[7], bArr3[34], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iBlue, maximumDrawingCacheSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i9 = ~elapsedCpuTime;
            int i10 = (((1635356016 + ((elapsedCpuTime | 782872937) * 140)) + (((~(782872937 | i9)) | 269879314) * (-280))) + (((~(elapsedCpuTime | (-269879315))) | ((~(372717595 | i9)) | 680034656)) * 140)) - 1311088954;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            n(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_dropdown_menu_collapsed).substring(4, 5).length() + 15, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_function_shortcut_label).substring(0, 9).length() + 28, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_input_invalid_range_input).substring(7, 8).length() + 56295), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            n(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_selected).substring(3, 9).length() + 10, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 53, (char) (TextUtils.lastIndexOf("", '0', 0) + 25938), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-929325042};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), ExpandableListView.getPackedPositionType(0L) + 1188, 33 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1311088954, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c2 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1);
                    int iIndexOf2 = 872 - TextUtils.indexOf("", "", 0);
                    int i13 = 35 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    m(bArr4[11], bArr4[7], bArr4[34], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c2, iIndexOf2, i13, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), TextUtils.indexOf("", "") + 1090, 52 - TextUtils.indexOf("", "")), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                    int i14 = 871 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    m(bArr5[11], bArr5[7], bArr5[34], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, i14, scrollDefaultDelay, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    n(22 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), KeyEvent.normalizeMetaState(0), (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_no_selection_description).substring(0, 1).codePointAt(0) + 12047), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    n(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 21, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).length() + 62755), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                        int keyRepeatDelay2 = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 872;
                        int iRgb = (-16777181) - Color.rgb(0, 0, 0);
                        byte[] bArr6 = $$a;
                        byte b5 = bArr6[15];
                        byte b6 = bArr6[23];
                        Object[] objArr16 = new Object[1];
                        m(b5, b6, (byte) (b6 & 56), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, keyRepeatDelay2, iRgb, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                        int longPressTimeout = 872 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        int iResolveSize = 35 - View.resolveSize(0, 0);
                        byte[] bArr7 = $$a;
                        byte b7 = bArr7[18];
                        byte b8 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        m(b7, b8, b8, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, longPressTimeout, iResolveSize, 573025130, false, (String) objArr17[0], null);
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
        int i15 = ((int[]) objArr[c])[0];
        int i16 = ((int[]) objArr[2])[0];
        if (i16 == i15) {
            int i17 = ColorUtilsCompanion + 21;
            ColorUtils = i17 % 128;
            int i18 = i17 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i19 = ((int[]) objArr[0])[0];
            int i20 = ((int[]) objArr[2])[0];
            int i21 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i22 = i19 + 251074996 + ((~((~iIdentityHashCode) | 1119385599)) * PaymentManager.ERROR_SPAY_RESET) + ((45642231 | iIdentityHashCode) * 116) + (((~(iIdentityHashCode | (-1109948302))) | 36204933) * 116);
            int i23 = (i22 << 13) ^ i22;
            int i24 = i23 ^ (i23 >>> 17);
            ((int[]) objArr18[0])[0] = i24 ^ (i24 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i25 = ColorUtils + 95;
            ColorUtilsCompanion = i25 % 128;
            int i26 = i25 % 2;
            int i27 = 0;
            while (i27 < strArr3.length) {
                arrayList.add(strArr3[i27]);
                i27++;
                int i28 = ColorUtils + 3;
                ColorUtilsCompanion = i28 % 128;
                int i29 = i28 % 2;
            }
        }
        Toast.makeText((Context) null, i16 / (((i16 - 1) * i16) % 2), 0).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i30 = ((int[]) objArr[0])[0];
        int i31 = ((int[]) objArr[2])[0];
        int i32 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i33 = ~iIdentityHashCode2;
        int i34 = 275523380 + (((~((-83952006) | i33)) | (~(667804125 | iIdentityHashCode2))) * 520);
        int i35 = ~((-667804126) | i33);
        int i36 = ~(iIdentityHashCode2 | 487786407);
        int i37 = i30 + i34 + ((i35 | i36) * (-1040)) + ((i36 | (~(i33 | (-487786408))) | 583852120) * 520);
        int i38 = (i37 << 13) ^ i37;
        int i39 = i38 ^ (i38 >>> 17);
        ((int[]) objArr19[0])[0] = i39 ^ (i39 << 5);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ColorUtilsCompanion + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$pZQxDdQT2LXmcW1gDYT1bSp6w8M(QualtricsPopOverActivity qualtricsPopOverActivity, ReviewManager reviewManager, Task task) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        qualtricsPopOverActivity.a(reviewManager, task);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
