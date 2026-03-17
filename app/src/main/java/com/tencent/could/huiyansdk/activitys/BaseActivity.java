package com.tencent.could.huiyansdk.activitys;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentManager.PopBackStackState;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.tencent.could.aicamare.CameraHolder;
import com.tencent.could.component.common.ai.utils.TwoTuple;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.entity.CompareResult;
import com.tencent.could.huiyansdk.enums.AuthState;
import com.tencent.could.huiyansdk.fragments.AuthingFragment;
import com.tencent.could.huiyansdk.fragments.BaseFragment;
import com.tencent.could.huiyansdk.helper.b;
import com.tencent.could.huiyansdk.manager.a;
import com.tencent.could.huiyansdk.manager.b;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.permission.c;
import com.tencent.could.huiyansdk.utils.CommonUtils;
import com.tencent.could.huiyansdk.utils.k;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanion;

/* JADX INFO: loaded from: classes10.dex */
public class BaseActivity extends AppCompatActivity {
    public volatile boolean a = false;
    public TwoTuple<Integer, Integer> b;
    private static final byte[] $$c = {36, 90, -97, -112};
    private static final int $$f = 160;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {107, -28, -105, 108, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 151;
    private static int IsEnabledMessageCompanion = 0;
    private static int FlutterError = 1;
    private static long IsEnabledMessage = -518285210670477778L;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseActivity.a(BaseActivity.this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(int r6, byte r7, int r8) {
        /*
            byte[] r0 = com.tencent.could.huiyansdk.activitys.BaseActivity.$$c
            int r7 = r7 * 3
            int r7 = 4 - r7
            int r6 = r6 * 2
            int r6 = 99 - r6
            int r8 = r8 * 4
            int r1 = 1 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L19
            r3 = r7
            r6 = r8
            r4 = r2
            goto L2c
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L27:
            r3 = r0[r7]
            r5 = r3
            r3 = r7
            r7 = r5
        L2c:
            int r6 = r6 + r7
            int r7 = r3 + 1
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.activitys.BaseActivity.$$g(int, byte, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void f(short r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.tencent.could.huiyansdk.activitys.BaseActivity.$$a
            int r7 = r7 + 4
            int r1 = 25 - r6
            int r8 = r8 * 3
            int r8 = r8 + 67
            byte[] r1 = new byte[r1]
            int r6 = 24 - r6
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r6
            r4 = r2
            goto L2c
        L14:
            r3 = r2
        L15:
            int r7 = r7 + 1
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r3
            r3 = r8
            r8 = r4
            r4 = r5
        L2c:
            int r8 = -r8
            int r8 = r8 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.activitys.BaseActivity.f(short, byte, byte, java.lang.Object[]):void");
    }

    public final void a() {
        BaseFragment baseFragment;
        View childAt;
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        a.C0258a.a.b = getSupportFragmentManager();
        com.tencent.could.huiyansdk.manager.a aVar = a.C0258a.a;
        if (!(!TextUtils.isEmpty(aVar.a))) {
            baseFragment = null;
        } else {
            try {
                baseFragment = (BaseFragment) Class.forName(aVar.a).newInstance();
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
                e.a.a.a(2, "AuthFragmentManager", "");
                baseFragment = null;
            }
        }
        if (baseFragment != null) {
            a.C0258a.a.a(baseFragment);
            int i4 = IsEnabledMessageCompanion + 57;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            a.C0258a.a.a(new AuthingFragment());
        }
        new WeakReference(this);
        if (Build.VERSION.SDK_INT >= 35) {
            View viewFindViewById = getWindow().getDecorView().findViewById(R.id.content);
            if (viewFindViewById instanceof ViewGroup) {
                int i6 = FlutterError + 55;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0 ? (childAt = ((ViewGroup) viewFindViewById).getChildAt(0)) != null : (childAt = ((ViewGroup) viewFindViewById).getChildAt(0)) != null) {
                    childAt.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.tencent.could.huiyansdk.activitys.BaseActivity$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnApplyWindowInsetsListener
                        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                            return BaseActivity.$r8$lambda$G0i2s6H4oHePGitPTwzQ4a0O1Gw(this.f$0, view, windowInsets);
                        }
                    });
                }
            }
            WindowInsetsController insetsController = getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.setSystemBarsAppearance(8, 8);
                int i7 = IsEnabledMessageCompanion + 17;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
            }
        }
    }

    private static void g(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanion wakelockPlusApiCompanion = new WakelockPlusApiCompanion();
        char[] cArrIsEnabledMessage = WakelockPlusApiCompanion.IsEnabledMessage(IsEnabledMessage ^ (-1117065236237390306L), cArr, i);
        wakelockPlusApiCompanion.IsEnabledMessageCompanion = 4;
        int i3 = $10 + 21;
        $11 = i3 % 128;
        int i4 = i3 % 2;
        while (wakelockPlusApiCompanion.IsEnabledMessageCompanion < cArrIsEnabledMessage.length) {
            int i5 = $10 + 85;
            $11 = i5 % 128;
            int i6 = i5 % 2;
            wakelockPlusApiCompanion.FlutterError = wakelockPlusApiCompanion.IsEnabledMessageCompanion - 4;
            int i7 = wakelockPlusApiCompanion.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Long.valueOf(cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion] ^ cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion % 4]), Long.valueOf(wakelockPlusApiCompanion.FlutterError), Long.valueOf(IsEnabledMessage)};
                Object objColorUtils = ICustomTabsService.ColorUtils(557098457);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (54901 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1))), 602 - Process.getGidForName(""), (ViewConfiguration.getTapTimeout() >> 16) + 36, -628672483, false, $$g(b, b2, b2), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE});
                }
                cArrIsEnabledMessage[i7] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                try {
                    Object[] objArr3 = {wakelockPlusApiCompanion, wakelockPlusApiCompanion};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1617390644);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 1;
                        byte b4 = (byte) (b3 - 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (38273 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), (ViewConfiguration.getWindowTouchSlop() >> 8) + 2762, (Process.myPid() >> 22) + 41, -1680543248, false, $$g(b3, b4, b4), new Class[]{Object.class, Object.class});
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

    public void d() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // android.app.Activity
    public void finish() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        j.a.a.d = true;
        super.finish();
        int i4 = IsEnabledMessageCompanion + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final TwoTuple<Integer, Integer> b() {
        int i = 2 % 2;
        Display defaultDisplay = ((WindowManager) getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        TwoTuple<Integer, Integer> twoTuple = new TwoTuple<>(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 79 / 0;
        }
        return twoTuple;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        int i;
        int i2 = 2 % 2;
        com.tencent.could.huiyansdk.manager.a aVar = a.C0258a.a;
        if (aVar.b == null) {
            finish();
            return;
        }
        BaseFragment baseFragmentA = aVar.a();
        if (baseFragmentA != null) {
            baseFragmentA.backPopEvent();
            int i3 = IsEnabledMessageCompanion + 15;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        FragmentManager fragmentManager = aVar.b;
        if (fragmentManager != null) {
            int i5 = FlutterError + 85;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int size = fragmentManager.IsEnabledMessage.size();
            if (fragmentManager.IEngagementSignalsCallback != null) {
                int i7 = IsEnabledMessageCompanion + 97;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                i = 1;
            } else {
                i = 0;
            }
            if (size + i > 1) {
                FragmentManager fragmentManager2 = aVar.b;
                fragmentManager2.IsEnabledMessageCompanion((FragmentManager.OpGenerator) fragmentManager2.new PopBackStackState(null, -1, 0), false);
                return;
            }
            finish();
            int i9 = FlutterError + 61;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void attachBaseContext(android.content.Context r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1747
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.activitys.BaseActivity.attachBaseContext(android.content.Context):void");
    }

    public final void c() {
        int i = 2 % 2;
        Context context = CommonUtils.getContext();
        if (context == null) {
            int i2 = IsEnabledMessageCompanion + 15;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            e.a.a.a(2, "BaseActivity", "context is null");
            return;
        }
        BaseFragment baseFragmentA = a.C0258a.a.a();
        if (baseFragmentA instanceof AuthingFragment) {
            int i4 = FlutterError + 11;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            CameraHolder cameraHolder = ((AuthingFragment) baseFragmentA).q;
            if (cameraHolder != null) {
                cameraHolder.release();
            }
        }
        HuiYanBaseApi huiYanBaseApi = HuiYanBaseApi.a.a;
        b bVar = b.a.a;
        if (bVar.b != null) {
            bVar.b = null;
        }
        YtSDKKitFramework.getInstance().deInit();
        com.tencent.could.huiyansdk.manager.b bVar2 = b.C0259b.a;
        String string = context.getString(com.tencent.could.huiyansdk.R.string.txy_do_not_change_fold_statue_error);
        CompareResult compareResult = new CompareResult();
        compareResult.setErrorCode(232);
        compareResult.setErrorMsg(string);
        bVar2.a(AuthState.AUTH_ERROR_DIALOG, compareResult);
        int i6 = FlutterError + 43;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        int i = 2 % 2;
        super.onConfigurationChanged(configuration);
        if (this.b == null) {
            e.a.a.a(1, "BaseActivity", "createScreenSize is null do not check change screen size");
            int i2 = FlutterError + 15;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        if (j.a.a.b() == null) {
            e.a.a.a(2, "BaseActivity", "sdkConfig is null");
        }
        TwoTuple<Integer, Integer> twoTupleB = b();
        e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("onConfigurationChanged onCreate screenSize: ");
        sb.append(this.b.getFirst());
        sb.append(",");
        sb.append(this.b.getSecond());
        eVar.a(1, "BaseActivity", sb.toString());
        e eVar2 = e.a.a;
        StringBuilder sb2 = new StringBuilder("onConfigurationChanged screenSize: ");
        sb2.append(twoTupleB.getFirst());
        sb2.append(",");
        sb2.append(twoTupleB.getSecond());
        eVar2.a(1, "BaseActivity", sb2.toString());
        if (this.b.getFirst().intValue() - twoTupleB.getSecond().intValue() == 0 || this.b.getSecond().intValue() - twoTupleB.getFirst().intValue() == 0) {
            e.a.a.a(1, "BaseActivity", "screen size is same, just rotation, do not check change screen size");
            this.b = twoTupleB;
            return;
        }
        int i4 = FlutterError + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            boolean z = b.C0259b.a.s;
            throw null;
        }
        if (b.C0259b.a.s) {
            if (Math.abs(this.b.getFirst().intValue() - twoTupleB.getFirst().intValue()) / this.b.getFirst().intValue() > 0.2f) {
                int i5 = IsEnabledMessageCompanion + 21;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                e.a.a.a(1, "BaseActivity", "screen width size change!");
                c();
                return;
            }
            if (Math.abs(this.b.getSecond().intValue() - twoTupleB.getSecond().intValue()) / this.b.getSecond().intValue() > 0.2f) {
                e.a.a.a(1, "BaseActivity", "screen height size change!");
                c();
                return;
            }
        }
        this.b = twoTupleB;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.tencent.could.huiyansdk.activitys.BaseActivity.IsEnabledMessageCompanion
            int r1 = r1 + 85
            int r2 = r1 % 128
            com.tencent.could.huiyansdk.activitys.BaseActivity.FlutterError = r2
            int r1 = r1 % r0
            r1 = 16842840(0x1010058, float:2.3693805E-38)
            r2 = 16842839(0x1010057, float:2.3693802E-38)
            int[] r1 = new int[]{r1, r2}
            android.content.res.Resources$Theme r2 = r7.getTheme()
            android.content.res.TypedArray r1 = r2.obtainStyledAttributes(r1)
            r2 = 0
            boolean r3 = r1.getBoolean(r2, r2)     // Catch: java.lang.Throwable -> L3c
            r4 = 1
            boolean r5 = r1.getBoolean(r4, r2)     // Catch: java.lang.Throwable -> L3c
            if (r3 != 0) goto L37
            int r3 = com.tencent.could.huiyansdk.activitys.BaseActivity.IsEnabledMessageCompanion
            int r3 = r3 + 7
            int r6 = r3 % 128
            com.tencent.could.huiyansdk.activitys.BaseActivity.FlutterError = r6
            int r3 = r3 % r0
            r0 = r5 ^ 1
            if (r0 == r4) goto L38
        L37:
            r2 = r4
        L38:
            r1.recycle()
            return r2
        L3c:
            r0 = move-exception
            r1.recycle()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.activitys.BaseActivity.e():boolean");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        int i = 2 % 2;
        super.onDestroy();
        k kVar = k.b.a;
        if (kVar.b != null) {
            int i2 = FlutterError + 101;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            kVar.b = null;
            int i4 = FlutterError + 87;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        CountDownTimer countDownTimer = kVar.a;
        if (countDownTimer != null) {
            int i6 = IsEnabledMessageCompanion + 65;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            countDownTimer.cancel();
            kVar.a = null;
        }
        j.a.a.d = true;
        com.tencent.could.huiyansdk.manager.a aVar = a.C0258a.a;
        if (aVar.c != null) {
            int i8 = IsEnabledMessageCompanion + 7;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            aVar.c = null;
        }
        if (aVar.b != null) {
            aVar.b = null;
        }
        new WeakReference(null);
        new WeakReference(null);
    }

    public static /* synthetic */ void a(BaseActivity baseActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        baseActivity.a();
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[PHI: r2
      0x0026: PHI (r2v6 com.tencent.could.huiyansdk.entity.AuthUiConfig) = (r2v5 com.tencent.could.huiyansdk.entity.AuthUiConfig), (r2v97 com.tencent.could.huiyansdk.entity.AuthUiConfig) binds: [B:8:0x0024, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1967
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.activitys.BaseActivity.onCreate(android.os.Bundle):void");
    }

    private /* synthetic */ WindowInsets a(View view, WindowInsets windowInsets) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (!this.a) {
            int i3 = FlutterError + 101;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = windowInsets.getInsets(WindowInsets.Type.statusBars()).top;
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + i5, view.getPaddingRight(), view.getPaddingBottom());
            this.a = true;
        }
        return windowInsets;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        super.onRequestPermissionsResult(i, strArr, iArr);
        c cVar = c.a.a;
        if (i == 119) {
            int i5 = FlutterError + 3;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            boolean z = false;
            for (int i7 : iArr) {
                if (i7 == -1) {
                    z = true;
                }
            }
            if (!z) {
                com.tencent.could.huiyansdk.permission.a aVar = cVar.b;
                if (aVar != null) {
                    ((com.tencent.could.huiyansdk.fragments.a) aVar).b();
                    cVar.a();
                    cVar.b();
                    int i8 = FlutterError + 13;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    return;
                }
                return;
            }
            int i10 = IsEnabledMessageCompanion + 3;
            FlutterError = i10 % 128;
            if (i10 % 2 == 0) {
                isFinishing();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (isFinishing() || isDestroyed()) {
                e.a.a.a(2, "PermissionUtils", "activity is not running, skip dialog");
                com.tencent.could.huiyansdk.permission.a aVar2 = cVar.b;
                if (aVar2 != null) {
                    ((com.tencent.could.huiyansdk.fragments.a) aVar2).a();
                    cVar.b();
                    return;
                }
                return;
            }
            if (cVar.a == null) {
                AlertDialog.Builder cancelable = new AlertDialog.Builder(this).setMessage(getString(com.tencent.could.huiyansdk.R.string.txy_permission_info_log)).setPositiveButton(getString(com.tencent.could.huiyansdk.R.string.txy_ok), new com.tencent.could.huiyansdk.permission.b(cVar)).setCancelable(true);
                cVar.c = new WeakReference<>(this);
                AlertDialog alertDialogCreate = cancelable.create();
                cVar.a = alertDialogCreate;
                alertDialogCreate.setCanceledOnTouchOutside(false);
            }
            cVar.a.show();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = FlutterError + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = FlutterError + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ WindowInsets $r8$lambda$G0i2s6H4oHePGitPTwzQ4a0O1Gw(BaseActivity baseActivity, View view, WindowInsets windowInsets) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WindowInsets windowInsetsA = baseActivity.a(view, windowInsets);
        int i4 = IsEnabledMessageCompanion + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 84 / 0;
        }
        return windowInsetsA;
    }
}
