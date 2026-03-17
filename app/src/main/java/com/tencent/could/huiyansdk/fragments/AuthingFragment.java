package com.tencent.could.huiyansdk.fragments;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.HandlerThread;
import android.os.Message;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.dynatrace.android.callback.Callback;
import com.google.logging.type.LogSeverity;
import com.samsung.android.sdk.samsungpay.v2.WatchManager;
import com.tencent.could.aicamare.CameraHolder;
import com.tencent.could.aicamare.entity.CameraConfig;
import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.base.HuiYanBaseCallBack;
import com.tencent.could.huiyansdk.entity.AuthUiConfig;
import com.tencent.could.huiyansdk.entity.CompareResult;
import com.tencent.could.huiyansdk.entity.HuiYanSdkConfig;
import com.tencent.could.huiyansdk.entity.TuringResultCacheEntity;
import com.tencent.could.huiyansdk.enums.AuthState;
import com.tencent.could.huiyansdk.enums.HuiYanAuthEvent;
import com.tencent.could.huiyansdk.enums.HuiYanAuthTipsEvent;
import com.tencent.could.huiyansdk.enums.HuiYanLiveMode;
import com.tencent.could.huiyansdk.enums.PackageTest;
import com.tencent.could.huiyansdk.enums.PageColorStyle;
import com.tencent.could.huiyansdk.helper.b;
import com.tencent.could.huiyansdk.manager.b;
import com.tencent.could.huiyansdk.manager.d;
import com.tencent.could.huiyansdk.manager.d.a;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.permission.c;
import com.tencent.could.huiyansdk.turing.f;
import com.tencent.could.huiyansdk.utils.CommonUtils;
import com.tencent.could.huiyansdk.utils.a;
import com.tencent.could.huiyansdk.utils.b;
import com.tencent.could.huiyansdk.utils.i;
import com.tencent.could.huiyansdk.utils.k;
import com.tencent.could.huiyansdk.view.CameraDateBotGatherView;
import com.tencent.could.huiyansdk.view.CameraDateGatherView;
import com.tencent.could.huiyansdk.view.HudView;
import com.tencent.could.huiyansdk.view.HuiYanReflectLayout;
import com.tencent.could.huiyansdk.view.LoadingFrontAnimatorView;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import io.flutter.plugin.platform.PlatformPlugin;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes10.dex */
public class AuthingFragment extends BaseFragment {
    public com.tencent.could.huiyansdk.turing.a a;
    public ImageView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public HudView g;
    public HuiYanReflectLayout h;
    public LoadingFrontAnimatorView i;
    public com.tencent.could.huiyansdk.utils.h p;
    public CameraHolder q;
    public com.tencent.could.huiyansdk.view.b r;
    public AnimationDrawable v;
    public volatile boolean j = false;
    public int k = -1;
    public boolean l = false;
    public volatile boolean m = false;
    public volatile boolean n = false;

    /* JADX INFO: renamed from: o */
    public volatile boolean f233o = false;
    public boolean s = false;
    public volatile boolean t = false;
    public volatile boolean u = false;
    public int w = 0;

    /* JADX INFO: renamed from: x */
    public volatile boolean f234x = false;
    public volatile boolean y = false;

    public void a(long j, boolean z) {
        k.b.a.a(j);
        TextView textView = this.e;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 4);
        }
        AuthUiConfig authUiConfig = j.a.a.c;
        if (authUiConfig == null || authUiConfig.isShowCountdown()) {
            return;
        }
        this.e.setVisibility(4);
    }

    public void d() {
        Object obj = this.a;
        if (obj != null && (obj instanceof View)) {
            ((View) obj).setVisibility(0);
        }
        this.l = true;
    }

    public void g() {
        k kVar = k.b.a;
        if (kVar.b != null) {
            kVar.b = null;
        }
        CountDownTimer countDownTimer = kVar.a;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            kVar.a = null;
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // com.tencent.could.huiyansdk.fragments.BaseFragment
    public void backPopEvent() {
        super.backPopEvent();
        a(false);
    }

    @Override // com.tencent.could.huiyansdk.fragments.BaseFragment
    public void exit() {
        super.exit();
        j.a.a.d = true;
    }

    public final void h() {
        e.a.a.a(1, "AuthingFragment", ">>>start camera preview(get light data ok)");
        runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.AuthingFragment$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d();
            }
        });
    }

    public final void i() {
        e.a.a.a(1, "AuthingFragment", ">>>start auth action");
        runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.AuthingFragment$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e();
            }
        });
    }

    public final void j() {
        e.a.a.a(1, "AuthingFragment", ">>>start auth end.");
        m();
        runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.AuthingFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f();
            }
        });
    }

    public final void k() {
        Sensor defaultSensor;
        com.tencent.could.huiyansdk.manager.d dVar = d.b.a;
        Context contextA = HuiYanBaseApi.a.a.a();
        if (contextA != null && !dVar.c) {
            dVar.c = true;
            SensorManager sensorManager = (SensorManager) contextA.getApplicationContext().getSystemService("sensor");
            dVar.a = sensorManager;
            if (sensorManager == null || (defaultSensor = sensorManager.getDefaultSensor(5)) == null) {
                e.a.a.a(2, "LightSensor", " 光线传感器不可用~");
            } else {
                d.a aVar = dVar.new a();
                dVar.b = aVar;
                dVar.a.registerListener(aVar, defaultSensor, 3);
            }
        }
        com.tencent.could.huiyansdk.manager.d dVar2 = d.b.a;
        d.c cVar = new d.c() { // from class: com.tencent.could.huiyansdk.fragments.AuthingFragment$$ExternalSyntheticLambda3
            @Override // com.tencent.could.huiyansdk.manager.d.c
            public final void a(float f) {
                this.f$0.a(f);
            }
        };
        if (dVar2.b != null) {
            dVar2.d = cVar;
        } else {
            e.a.a.a(2, "LightSensor", "设备无光线传感器或者未调用start()方法");
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            e.a.a.a(2, "AuthingFragment", "can not get activity!");
            return;
        }
        try {
            this.k = Settings.System.getInt(activity.getContentResolver(), "screen_brightness");
        } catch (Settings.SettingNotFoundException unused) {
            e.a.a.a(2, "AuthingFragment", "can not get screen brightness");
        }
    }

    public final void l() {
        e.a.a.a(1, "AuthingFragment", "start prepare auth");
        this.y = true;
        com.tencent.could.huiyansdk.manager.b bVar = b.C0259b.a;
        com.tencent.could.huiyansdk.callback.a aVar = new com.tencent.could.huiyansdk.callback.a() { // from class: com.tencent.could.huiyansdk.fragments.AuthingFragment$$ExternalSyntheticLambda11
            @Override // com.tencent.could.huiyansdk.callback.a
            public final void a(AuthState authState, Object obj) {
                this.f$0.a(authState, obj);
            }
        };
        bVar.s = false;
        Context contextA = HuiYanBaseApi.a.a.a();
        if (contextA != null) {
            Resources resources = contextA.getResources();
            bVar.f235o = resources.getColor(R.color.txy_feedback_txt_red);
            bVar.p = resources.getColor(R.color.txy_black);
            bVar.q = resources.getColor(R.color.txy_auth_bg_red_error);
            bVar.r = resources.getColor(R.color.txy_auth_bg_green_tip);
            AuthUiConfig authUiConfig = j.a.a.c;
            if (authUiConfig != null) {
                if (authUiConfig.getFeedBackErrorColor() != -1) {
                    bVar.f235o = authUiConfig.getFeedBackErrorColor();
                }
                if (authUiConfig.getFeedBackTxtColor() != -1) {
                    bVar.p = authUiConfig.getFeedBackTxtColor();
                }
                if (authUiConfig.getAuthCircleErrorColor() != -1) {
                    bVar.q = authUiConfig.getAuthCircleErrorColor();
                }
                if (authUiConfig.getAuthCircleCorrectColor() != -1) {
                    bVar.r = authUiConfig.getAuthCircleCorrectColor();
                }
            }
        }
        bVar.b = aVar;
        bVar.a(AuthState.PREPARE, (Object) null);
        bVar.i = -1;
        bVar.j = -1;
        bVar.k = 3;
        bVar.a(AuthState.AUTH_ACTION, (Object) null);
    }

    public final void m() {
        runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.AuthingFragment$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.g();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.u = false;
        e.a.a.a(1, "AuthingFragment", "on attach.");
    }

    @Override // com.tencent.could.huiyansdk.fragments.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        if (this.fragmentView == null) {
            int landAuthLayoutResId = R.layout.txy_huiyan_fragment_authing;
            HuiYanSdkConfig huiYanSdkConfigB = j.a.a.b();
            if (huiYanSdkConfigB == null || !huiYanSdkConfigB.isLandMode()) {
                z = false;
            } else {
                landAuthLayoutResId = R.layout.txy_huiyan_fragment_authing_land;
                z = true;
            }
            AuthUiConfig authUiConfig = j.a.a.c;
            if (authUiConfig != null && !z && authUiConfig.getAuthLayoutResId() != -1) {
                landAuthLayoutResId = authUiConfig.getAuthLayoutResId();
            }
            if (j.a.a.c()) {
                landAuthLayoutResId = R.layout.txy_private_huiyan_fragment_authing_720_bot;
                if (authUiConfig != null && authUiConfig.getAuthWithLongCheck720LayoutResId() != -1) {
                    landAuthLayoutResId = authUiConfig.getAuthWithLongCheck720LayoutResId();
                }
            }
            if (authUiConfig != null && z && authUiConfig.getLandAuthLayoutResId() != -1) {
                landAuthLayoutResId = authUiConfig.getLandAuthLayoutResId();
            }
            this.fragmentView = layoutInflater.inflate(landAuthLayoutResId, viewGroup, false);
            b();
            a();
            b.C0259b.a.c = new f(this);
            this.h = (HuiYanReflectLayout) this.fragmentView.findViewById(R.id.txy_auth_layout_bg);
            HuiYanSdkConfig huiYanSdkConfig = j.a.a.b;
            if ((huiYanSdkConfig == null ? PageColorStyle.Light : huiYanSdkConfig.getPageColorStyle()) == PageColorStyle.Light) {
                this.h.setBackgroundColor(getContextResources().getColor(R.color.txy_white));
            } else {
                ((TextView) this.fragmentView.findViewById(R.id.txy_cancel_txt_btn)).setTextColor(getContextResources().getColor(R.color.txy_white));
                this.c.setTextColor(getContextResources().getColor(R.color.txy_white));
                this.e.setTextColor(getContextResources().getColor(R.color.txy_white));
                this.b.setImageResource(R.drawable.txy_prepare_face_head_black);
                this.h.setBackgroundColor(getContextResources().getColor(R.color.txy_black));
            }
            com.tencent.could.huiyansdk.turing.f fVar = f.a.a;
            TuringResultCacheEntity turingResultCacheEntity = fVar.f;
            if (turingResultCacheEntity != null) {
                turingResultCacheEntity.reset();
            }
            if (!fVar.k || fVar.g == null) {
                e.a.a.a(2, "TuringSdkHelper", "init turing sdk logic, turing is not create!");
            } else {
                fVar.b = false;
                com.tencent.could.huiyansdk.turing.d dVar = new com.tencent.could.huiyansdk.turing.d(fVar);
                if (!fVar.k || fVar.g == null) {
                    e.a.a.a(2, "TuringSdkHelper", "set event listener, turing is not create!");
                } else {
                    fVar.g.a = dVar;
                }
                fVar.h = new com.tencent.could.huiyansdk.manager.f();
            }
            b.a.a.a = new i<>(20, "FrameCreatePool");
            a.C0261a.a.a = new i<>(10, "ChangeBytePool");
            if (j.a.a.d()) {
                com.tencent.could.huiyansdk.turing.a aVar = this.a;
                if (aVar instanceof CameraDateGatherView) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ((CameraDateGatherView) aVar).getLayoutParams();
                    layoutParams.height = (int) (((double) layoutParams.height) * 1.3d);
                    ((CameraDateGatherView) this.a).setLayoutParams(layoutParams);
                }
            }
            AuthUiConfig authUiConfig2 = j.a.a.c;
            if (authUiConfig2 != null) {
                if (this.h != null && authUiConfig2.getAuthLayoutBgColor() != -1) {
                    this.h.setBackgroundColor(authUiConfig2.getAuthLayoutBgColor());
                }
                if (this.c != null && authUiConfig2.getFeedBackTxtColor() != -1) {
                    this.c.setTextColor(authUiConfig2.getFeedBackTxtColor());
                }
                if (this.d != null && authUiConfig2.getFeedBackExtraTipColor() != -1) {
                    this.d.setTextColor(authUiConfig2.getFeedBackExtraTipColor());
                }
                if (authUiConfig2.isTransparentStatusBar()) {
                    TextView textView = this.f;
                    if (textView != null) {
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) textView.getLayoutParams();
                        layoutParams2.topMargin += CommonUtils.dpToPx(this.f, authUiConfig2.getTransparentStatusBarMoveHeight());
                        this.f.setLayoutParams(layoutParams2);
                    }
                    TextView textView2 = this.e;
                    if (textView2 != null) {
                        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) textView2.getLayoutParams();
                        layoutParams3.topMargin += CommonUtils.dpToPx(this.e, authUiConfig2.getTransparentStatusBarMoveHeight());
                        this.e.setLayoutParams(layoutParams3);
                    }
                }
                if (this.f != null && authUiConfig2.getCancelTxtColor() != -10) {
                    this.f.setTextColor(authUiConfig2.getCancelTxtColor());
                }
                if (this.e != null && authUiConfig2.getCountDownTxtColor() != -10) {
                    this.e.setTextColor(authUiConfig2.getCountDownTxtColor());
                }
            }
            FragmentActivity activity = getActivity();
            if (activity == null) {
                e.a.a.a(2, "AuthingFragment", "activity is null!");
            } else {
                com.tencent.could.huiyansdk.permission.c cVar = c.a.a;
                String[] strArr = com.tencent.could.huiyansdk.utils.f.a;
                a aVar2 = new a(this);
                cVar.b = aVar2;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < strArr.length; i++) {
                    if (ContextCompat.checkSelfPermission(activity, strArr[i]) != 0) {
                        arrayList.add(strArr[i]);
                    }
                }
                String[] strArr2 = (String[]) arrayList.toArray(new String[arrayList.size()]);
                if (strArr2.length > 0) {
                    ActivityCompat.FlutterError(activity, strArr2, 119);
                } else {
                    aVar2.b();
                }
            }
        }
        if (j.a.a.d()) {
            if (j.a.a.c()) {
                YtSDKKitFramework.getInstance().setDetectRect(new Rect(20, 180, LogSeverity.ALERT_VALUE, 1100));
            } else {
                YtSDKKitFramework.getInstance().setDetectRect(new Rect(20, 280, LogSeverity.ALERT_VALUE, 1000));
            }
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.tencent.could.huiyansdk.fragments.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        int i;
        super.onDestroy();
        e.a.a.a(1, "AuthingFragment", "on destroy.");
        this.u = false;
        this.s = false;
        com.tencent.could.huiyansdk.view.b bVar = this.r;
        if (bVar != null) {
            bVar.dismiss();
            this.r = null;
        }
        if (this.a != null) {
            this.a = null;
        }
        HuiYanBaseApi huiYanBaseApi = HuiYanBaseApi.a.a;
        com.tencent.could.huiyansdk.helper.b bVar2 = b.a.a;
        if (bVar2.b != null) {
            bVar2.b = null;
        }
        YtSDKKitFramework.getInstance().deInit();
        d.b.a.a();
        if (j.a.a.b().isAutoScreenBrightness() && (i = this.k) != -1) {
            b(i);
        }
        CameraHolder cameraHolder = this.q;
        if (cameraHolder != null) {
            cameraHolder.release();
            f.a.a.b();
        }
        com.tencent.could.huiyansdk.manager.b bVar3 = b.C0259b.a;
        if (bVar3.c != null) {
            bVar3.c = null;
        }
        if (bVar3.b != null) {
            bVar3.b = null;
        }
        if (bVar3.l != null) {
            bVar3.l = null;
        }
        bVar3.d = false;
        b(true);
        com.tencent.could.huiyansdk.utils.h hVar = this.p;
        if (hVar != null && hVar.b != null) {
            hVar.b.removeMessages(1);
            hVar.b = null;
            HandlerThread handlerThread = hVar.a;
            if (handlerThread != null && handlerThread.isAlive()) {
                hVar.a.quitSafely();
            }
        }
        com.tencent.could.huiyansdk.turing.f fVar = f.a.a;
        com.tencent.could.huiyansdk.manager.f fVar2 = fVar.h;
        if (fVar2 != null) {
            while (fVar2.a.size() > 0) {
                b.a.a.a(fVar2.a.poll());
            }
            fVar2.j = true;
            fVar2.k = true;
            fVar2.p = false;
            fVar2.q = true;
        }
        fVar.e = false;
        fVar.d = false;
        fVar.b = false;
        fVar.b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Context contextA = HuiYanBaseApi.a.a.a();
        if (contextA == null || !com.tencent.could.huiyansdk.utils.f.a(contextA, com.tencent.could.huiyansdk.utils.f.a)) {
            super.onStop();
            return;
        }
        HuiYanSdkConfig huiYanSdkConfigB = j.a.a.b();
        if (huiYanSdkConfigB == null || !huiYanSdkConfigB.isBackgroundStopAuth()) {
            super.onStop();
            return;
        }
        if (j.a.a.e) {
            super.onStop();
            return;
        }
        if (!this.y) {
            super.onStop();
            return;
        }
        CameraHolder cameraHolder = this.q;
        if (cameraHolder != null) {
            cameraHolder.release();
        }
        if (getContext() != null) {
            String resString = getResString(R.string.txy_do_not_change_app_in_auth);
            com.tencent.could.huiyansdk.api.b bVar = j.a.a.g;
            if (bVar != null) {
                bVar.onBuriedPointCallBack("AuthCheckStage", "AuthLocalFail", resString);
            }
            CompareResult compareResult = new CompareResult();
            compareResult.setErrorMsg(resString);
            compareResult.setErrorCode(214);
            b((Object) compareResult);
        }
        super.onStop();
    }

    public void e() {
        if (this.q == null) {
            this.q = new CameraHolder();
        }
        this.q.setLoggerCallBack(new d(this));
        this.q.setEventListener(new e(this));
        CameraConfig cameraConfig = new CameraConfig();
        cameraConfig.setMainThread(false);
        if (j.a.a.d()) {
            cameraConfig.setPreWidth(PlatformPlugin.DEFAULT_SYSTEM_UI);
            cameraConfig.setPreHeight(720);
            HuiYanBaseApi.a.a.a(720, PlatformPlugin.DEFAULT_SYSTEM_UI);
        } else {
            cameraConfig.setPreWidth(640);
            cameraConfig.setPreHeight(480);
            HuiYanBaseApi.a.a.a(480, 640);
        }
        HuiYanSdkConfig huiYanSdkConfigB = j.a.a.b();
        if (huiYanSdkConfigB != null) {
            PackageTest packageTest = huiYanSdkConfigB.getPackageTest();
            if (packageTest == PackageTest.BIG || packageTest == PackageTest.MEDIUM) {
                cameraConfig.setMinFps(30);
                cameraConfig.setMaxFps(30);
            } else {
                cameraConfig.setMinFps(15);
                cameraConfig.setMaxFps(15);
            }
            cameraConfig.setBackCamera(huiYanSdkConfigB.isUseBackCamera());
            if (huiYanSdkConfigB.isUseBackCamera()) {
                cameraConfig.setZoom(huiYanSdkConfigB.getZoomLevel());
            }
            cameraConfig.setMustDiffMinAndMaxFps(huiYanSdkConfigB.isMustDiffMinAndMaxFps());
        } else {
            cameraConfig.setMinFps(30);
            cameraConfig.setMaxFps(30);
            cameraConfig.setBackCamera(false);
        }
        cameraConfig.setByteDataBuffer(true);
        cameraConfig.setSupportZoom(false);
        if (huiYanSdkConfigB != null) {
            cameraConfig.setLand(huiYanSdkConfigB.isLandMode());
        }
        this.q.initCameraHolder(HuiYanBaseApi.a.a.a(), cameraConfig);
        this.a.setCameraHolder(this.q);
        Context contextA = HuiYanBaseApi.a.a.a();
        CameraHolder cameraHolder = this.q;
        if (cameraHolder == null || contextA == null) {
            return;
        }
        cameraHolder.openCamera(contextA);
        com.tencent.could.huiyansdk.turing.f fVar = f.a.a;
        HandlerThread handlerThread = new HandlerThread("turing");
        fVar.m = handlerThread;
        handlerThread.start();
        fVar.n = new com.tencent.could.huiyansdk.turing.e(fVar, fVar.m.getLooper());
    }

    public void f() {
        int i;
        CameraHolder cameraHolder = this.q;
        if (cameraHolder != null) {
            cameraHolder.release();
            f.a.a.b();
        }
        b(true);
        if (j.a.a.b().isAutoScreenBrightness() && (i = this.k) != -1) {
            b(i);
            this.k = -1;
        }
        d.b.a.a();
        HuiYanSdkConfig huiYanSdkConfig = j.a.a.b;
        if (huiYanSdkConfig == null || !huiYanSdkConfig.isWaitingUserCompare()) {
            CommonUtils.closeCurrentFragment();
            return;
        }
        if (this.b != null) {
            AuthUiConfig authUiConfig = j.a.a.c;
            if (authUiConfig != null) {
                if (this.h != null && authUiConfig.getLoadingStageBgColor() != -1) {
                    this.h.setBackgroundColor(authUiConfig.getLoadingStageBgColor());
                }
                TextView textView = this.c;
                if (textView != null) {
                    textView.setText(getContextResources().getString(R.string.txy_wait_for_result));
                    if (authUiConfig.getLoadingStageTipsColor() != -1) {
                        this.c.setTextColor(authUiConfig.getLoadingStageTipsColor());
                    } else {
                        this.c.setTextColor(getContextResources().getColor(R.color.txy_black));
                    }
                }
            }
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setVisibility(4);
            }
            View view = this.fragmentView;
            if (view != null) {
                view.findViewById(R.id.txy_auth_common_background_views).setVisibility(4);
                this.fragmentView.findViewById(R.id.txy_cancel_txt_btn).setVisibility(4);
            }
            this.b.setVisibility(0);
            com.tencent.could.huiyansdk.api.c cVar = j.a.a.h;
            if (cVar != null) {
                this.v = cVar.getWaitingAnimation();
            }
            if (this.v == null) {
                e.a.a.a(2, "AuthingFragment", "animationDrawable is null!");
                return;
            }
            Object obj = this.a;
            if (obj != null && (obj instanceof View)) {
                ((View) obj).setVisibility(4);
            }
            this.b.setImageDrawable(this.v);
            this.v.start();
        }
    }

    public final void b() {
        HudView hudView;
        this.a = (com.tencent.could.huiyansdk.turing.a) this.fragmentView.findViewById(R.id.txy_camera_gather_view);
        this.fragmentView.findViewById(R.id.txy_cancel_txt_btn).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.could.huiyansdk.fragments.AuthingFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuthingFragment.m1294instrumented$0$b$V(this.f$0, view);
            }
        });
        this.b = (ImageView) this.fragmentView.findViewById(R.id.txy_camera_prepare_img);
        this.c = (TextView) this.fragmentView.findViewById(R.id.txy_auth_feed_back_txt);
        this.d = (TextView) this.fragmentView.findViewById(R.id.txy_auth_feed_back_extra_tip_txt);
        this.i = (LoadingFrontAnimatorView) this.fragmentView.findViewById(R.id.txy_auth_loading_front_animator_view);
        this.e = (TextView) this.fragmentView.findViewById(R.id.txy_count_down_txt_view);
        this.f = (TextView) this.fragmentView.findViewById(R.id.txy_cancel_txt_btn);
        this.g = (HudView) this.fragmentView.findViewById(R.id.txy_hud_view);
        HuiYanSdkConfig huiYanSdkConfigB = j.a.a.b();
        if (huiYanSdkConfigB != null && huiYanSdkConfigB.isShowDebugView() && (hudView = this.g) != null) {
            hudView.setVisibility(0);
        }
        com.tencent.could.huiyansdk.utils.h hVar = new com.tencent.could.huiyansdk.utils.h();
        this.p = hVar;
        TextView textView = this.d;
        hVar.e.clear();
        hVar.c = textView;
        if (hVar.a == null) {
            HandlerThread handlerThread = new HandlerThread("showTips");
            hVar.a = handlerThread;
            handlerThread.start();
            hVar.b = new com.tencent.could.huiyansdk.utils.g(hVar, hVar.a.getLooper());
            hVar.b();
        }
        this.c.setText(R.string.txy_face_preparing3);
        if (this.e != null) {
            k.b.a.b = new c(this);
        }
        this.s = false;
        this.w = 0;
    }

    public final void c() {
        if (this.b == null) {
            return;
        }
        AuthUiConfig authUiConfig = j.a.a.c;
        if (authUiConfig != null && authUiConfig.isHideAvatarGuideFrame()) {
            this.b.setVisibility(8);
            return;
        }
        this.b.setScaleX(0.935f);
        this.b.setScaleY(0.935f);
        this.b.setVisibility(0);
        this.b.setImageResource(R.drawable.txy_huiyan_head_guide_frame);
    }

    public final void a(boolean z) {
        String str;
        e.a.a.a(1, "AuthingFragment", "user cancel the auth check.");
        if (z) {
            str = "PrivacyDialog";
        } else {
            AuthState authState = b.C0259b.a.a;
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("cancelAuthCheckByUser current state is ");
            sb.append(authState);
            eVar.a(1, "AuthingFragment", sb.toString());
            if (authState.compareTo(AuthState.AUTH_FAIL) >= 0) {
                e.a.a.a(2, "AuthingFragment", "user cancel the auth check, but current state is error!");
            } else if (authState.compareTo(AuthState.AUTH_END) >= 0) {
                str = "WaitingPage";
            } else if (authState.compareTo(AuthState.START_CAMERA_PREVIEW) >= 0) {
                str = "AuthCheckPage";
            }
            str = "PreparePage";
        }
        String str2 = str;
        com.tencent.could.huiyansdk.api.b bVar = j.a.a.g;
        if (bVar != null) {
            bVar.onBuriedPointCallBack("AuthCheckStage", "UserCancelAuth", "");
        }
        HuiYanBaseCallBack huiYanBaseCallBack = HuiYanBaseApi.a.a.b;
        if (huiYanBaseCallBack != null) {
            huiYanBaseCallBack.updateOperateInfo("UserCancel", 1, 0L, str2);
        }
        CommonUtils.sendErrorAndExitAuth(212, getResString(R.string.txt_user_cancel_check));
    }

    public void a(Object obj) {
        e.a.a.a(1, "AuthingFragment", ">>>local auth fail");
        m();
        if (obj instanceof CompareResult) {
            final CompareResult compareResult = (CompareResult) obj;
            runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.AuthingFragment$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(compareResult);
                }
            });
        }
    }

    public static void a(AuthingFragment authingFragment) {
        int iA;
        com.tencent.could.huiyansdk.turing.f fVar = f.a.a;
        View turingPreviewView = (View) authingFragment.a;
        CameraHolder cameraHolder = authingFragment.q;
        fVar.l = false;
        if (!fVar.k) {
            e.a.a.a(2, "TuringSdkHelper", "start turing face defender, turing is not create!");
            iA = -701;
        } else if (fVar.g == null) {
            e.a.a.a(2, "TuringSdkHelper", "start turing face defender, turing interface is null");
            iA = WatchManager.SPAY_WATCH_UPDATE_IS_ONGOING;
        } else {
            fVar.j = new WeakReference<>(turingPreviewView);
            try {
                Camera.Size cameraSize = cameraHolder.getCameraSize();
                if (fVar.h != null) {
                    fVar.h.a(cameraSize.width, cameraSize.height, cameraHolder.getCurrentRotate());
                }
                HuiYanSdkConfig huiYanSdkConfigB = j.a.a.b();
                if (huiYanSdkConfigB != null) {
                    fVar.a = huiYanSdkConfigB.getCheckEnvRiskTimeout();
                    com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
                    StringBuilder sb = new StringBuilder("update defaultTuringTimeOut: ");
                    sb.append(fVar.a);
                    eVar.a(1, "TuringSdkHelper", sb.toString());
                }
                if (!HuiYanBaseApi.a.a.c()) {
                    fVar.a = 300L;
                }
                fVar.f237o = System.currentTimeMillis();
                if (fVar.n != null) {
                    Message messageObtainMessage = fVar.n.obtainMessage();
                    messageObtainMessage.what = 5;
                    fVar.n.sendMessageDelayed(messageObtainMessage, fVar.a);
                    HuiYanBaseCallBack huiYanBaseCallBack = HuiYanBaseApi.a.a.b;
                    if (huiYanBaseCallBack != null) {
                        huiYanBaseCallBack.onOperateTimeEvent("GetTuringTokenUseTime", 1, false, "");
                    }
                } else {
                    e.a.a.a(2, "TuringSdkHelper", "start turing face defender, handler == null!");
                }
                com.tencent.could.huiyansdk.api.c cVar = j.a.a.h;
                if (turingPreviewView instanceof CameraDateBotGatherView) {
                    turingPreviewView = ((CameraDateBotGatherView) turingPreviewView).getTuringPreviewView();
                }
                try {
                    if (cVar == null) {
                        iA = fVar.g.a(turingPreviewView, cameraHolder, "");
                    } else {
                        iA = fVar.g.a(turingPreviewView, cameraHolder, cVar.getCurrentToken());
                    }
                } catch (Exception e) {
                    com.tencent.could.huiyansdk.manager.e eVar2 = e.a.a;
                    StringBuilder sb2 = new StringBuilder("start turing face defender, error: ");
                    sb2.append(e.getLocalizedMessage());
                    eVar2.a(2, "TuringSdkHelper", sb2.toString());
                    iA = -706;
                }
            } catch (RuntimeException e2) {
                com.tencent.could.huiyansdk.manager.e eVar3 = e.a.a;
                StringBuilder sb3 = new StringBuilder("camera get parameters with error: ");
                sb3.append(e2.getLocalizedMessage());
                eVar3.a(2, "TuringSdkHelper", sb3.toString());
                iA = WatchManager.ERROR_SPAY_WATCH_CONNECTION;
            }
        }
        if (iA != 0) {
            e.a.a.a(2, "AuthingFragment", "failed to start turing face defender!");
            StringBuilder sb4 = new StringBuilder();
            sb4.append(authingFragment.getResString(R.string.txy_inner_error));
            sb4.append("(startTuring fail: ");
            sb4.append(iA);
            sb4.append(")");
            CommonUtils.sendErrorAndExitAuth(213, sb4.toString());
        }
    }

    public final void b(final long j, final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.AuthingFragment$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(j, z);
            }
        });
    }

    public final void b(Object obj) {
        m();
        if (obj instanceof CompareResult) {
            final CompareResult compareResult = (CompareResult) obj;
            AuthUiConfig authUiConfig = j.a.a.c;
            if (authUiConfig != null && !authUiConfig.isShowErrorDialog()) {
                CommonUtils.sendErrorAndExitAuth(compareResult.getErrorCode(), compareResult.getErrorMsg());
            } else {
                runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.AuthingFragment$$ExternalSyntheticLambda10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(compareResult);
                    }
                });
            }
        }
    }

    public void b(CompareResult compareResult) {
        if (this.s) {
            e.a.a.a(2, "AuthingFragment", "error dialog had showing!");
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            if (this.r == null) {
                this.r = new com.tencent.could.huiyansdk.view.b(activity, 0);
            }
            this.s = true;
            j.a.a.e = true;
            WindowManager windowManager = activity.getWindowManager();
            if (windowManager == null) {
                CommonUtils.sendErrorAndExitAuth(compareResult.getErrorCode(), compareResult.getErrorMsg());
                return;
            }
            com.tencent.could.huiyansdk.view.b bVar = this.r;
            windowManager.getDefaultDisplay().getSize(new Point());
            Window window = bVar.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            HuiYanSdkConfig huiYanSdkConfig = j.a.a.b;
            if (huiYanSdkConfig != null && huiYanSdkConfig.isLandMode()) {
                attributes.height = (int) (r5.x * 0.32f);
                attributes.width = (int) (r5.y * 0.7f);
            } else {
                attributes.width = (int) (r5.x * 0.8f);
                attributes.height = (int) (r5.y * 0.4f);
            }
            window.setAttributes(attributes);
            com.tencent.could.huiyansdk.view.b bVar2 = this.r;
            int errorCode = compareResult.getErrorCode();
            String errorMsg = compareResult.getErrorMsg();
            bVar2.b = errorCode;
            bVar2.c = errorMsg;
            TextView textView = bVar2.a;
            if (textView != null) {
                textView.setText(errorMsg);
            }
            if (j.a.a.d) {
                e.a.a.a(2, "ErrorInfoDialog", "activity has exit, do not need show!");
            } else {
                bVar2.show();
            }
            b(true);
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("showErrorDialog error code:");
            sb.append(compareResult.getErrorCode());
            sb.append(" msg: ");
            sb.append(compareResult.getErrorMsg());
            eVar.a(2, "AuthingFragment", sb.toString());
            return;
        }
        e.a.a.a(2, "AuthingFragment", "activity is null or is finishing by create ErrorInfoDialog");
        CommonUtils.sendErrorAndExitAuth(compareResult.getErrorCode(), compareResult.getErrorMsg());
    }

    private /* synthetic */ void a(View view) {
        a(false);
    }

    public void a(float f) {
        String resString;
        boolean z;
        boolean z2;
        if (f < 4.0f) {
            resString = getResString(R.string.txy_light_low);
            z = true;
        } else {
            resString = null;
            z = false;
        }
        if (f > 235.0f) {
            resString = getResString(R.string.txy_light_strong);
            z2 = true;
            z = true;
        } else {
            z2 = false;
        }
        if (this.d == null) {
            return;
        }
        if (!z) {
            if (this.t) {
                this.t = false;
                this.p.a("");
                return;
            }
            return;
        }
        if (this.t) {
            return;
        }
        this.p.a(resString);
        if (z2) {
            j.a.a.a(HuiYanAuthTipsEvent.LIGHT_TOO_STRONG, true);
        } else {
            j.a.a.a(HuiYanAuthTipsEvent.LIGHT_TOO_LOW, true);
        }
        this.t = true;
    }

    public final void b(final ColorMatrixColorFilter colorMatrixColorFilter) {
        runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.AuthingFragment$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(colorMatrixColorFilter);
            }
        });
    }

    public final void b(final int i) {
        runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.AuthingFragment$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(i);
            }
        });
    }

    public final void a() {
        if (this.a instanceof View) {
            if (this.l) {
                c();
                ((View) this.a).setVisibility(0);
            } else {
                this.b.setVisibility(0);
                ((View) this.a).setVisibility(4);
            }
        }
    }

    public final void b(boolean z) {
        LoadingFrontAnimatorView loadingFrontAnimatorView = this.i;
        if (loadingFrontAnimatorView != null) {
            loadingFrontAnimatorView.l = false;
            if (z) {
                loadingFrontAnimatorView.setVisibility(8);
            }
            ValueAnimator valueAnimator = loadingFrontAnimatorView.b;
            if (valueAnimator != null) {
                if (valueAnimator.isRunning() || loadingFrontAnimatorView.b.isStarted()) {
                    loadingFrontAnimatorView.b.cancel();
                    loadingFrontAnimatorView.invalidate();
                }
            }
        }
    }

    public void a(AuthState authState, Object obj) {
        switch (authState) {
            case PREPARE:
                e.a.a.a(1, "AuthingFragment", ">>>start prepare event");
                if (this.i == null) {
                    e.a.a.a(2, "AuthingFragment", "loadingFrontAnimatorView is null!");
                } else {
                    AuthUiConfig authUiConfig = j.a.a.c;
                    if (authUiConfig != null && authUiConfig.isHideFrontCircleViewOnStart()) {
                        this.i.setVisibility(8);
                    } else {
                        this.i.b();
                    }
                }
                break;
            case START_GET_LIVE_TYPE:
                if (!this.u) {
                    e.a.a.a(1, "AuthingFragment", ">>>start auth and get live info");
                    YtSDKKitFramework.YtSDKPlatformContext platformContext = YtSDKKitFramework.getInstance().getPlatformContext();
                    CameraHolder cameraHolder = this.q;
                    if (cameraHolder != null) {
                        platformContext.currentCamera = cameraHolder.getCurrentCamera();
                        platformContext.currentCameraId = this.q.getCameraId();
                        platformContext.currentRotateState = this.q.getCurrentRotate();
                        platformContext.currentAppContext = HuiYanBaseApi.a.a.a();
                    }
                    platformContext.reflectListener = new g(this);
                    platformContext.baseFunctionListener = new h(this);
                    b.C0259b.a.n = HuiYanAuthTipsEvent.NONE;
                    HuiYanBaseApi huiYanBaseApi = HuiYanBaseApi.a.a;
                    com.tencent.could.huiyansdk.helper.b bVar = b.a.a;
                    HuiYanBaseCallBack huiYanBaseCallBack = HuiYanBaseApi.a.a.b;
                    if (huiYanBaseCallBack != null) {
                        huiYanBaseCallBack.onOperateTimeEvent("GetConfigUseTime", 1, false, "");
                    }
                    int iA = bVar.a(platformContext, bVar.b(), new com.tencent.could.huiyansdk.helper.a(bVar));
                    if (iA != 0) {
                        StringBuilder sb = new StringBuilder("YtSDKKitFramework init error ! code: ");
                        sb.append(iA);
                        CommonUtils.sendErrorAndExitAuth(Primes.SMALL_FACTOR_LIMIT, sb.toString());
                    } else if (HuiYanBaseApi.a.a.b() != HuiYanLiveMode.ACTION_REFLECT_MODE) {
                        j.a.a.a(HuiYanAuthEvent.START_AUTH, true);
                        b.C0259b.a.a(AuthState.START_CAMERA_PREVIEW, (Object) null);
                    }
                    this.u = true;
                } else {
                    e.a.a.a(1, "AuthingFragment", "has started auth and got live info");
                }
                break;
            case START_CAMERA_PREVIEW:
                h();
                break;
            case AUTH_ACTION:
                i();
                break;
            case ON_FIRST_FOUND_FACE:
                e.a.a.a(1, "AuthingFragment", ">>>first found the face. start AuthTimeOutMs");
                break;
            case ON_ENTRY_OTHER_ACTION:
                this.m = true;
                e.a.a.a(1, "AuthingFragment", ">>>enter other action. start AuthTimeOutMs");
                b(j.a.a.b().getAuthTimeOutMs(), j.a.a.b().isShowActionTimeout());
                break;
            case ON_ENTRY_BOT:
                this.n = false;
                this.f233o = true;
                e.a.a.a(1, "AuthingFragment", ">>>entry long check, start LongCheckTimeOutMs");
                b(j.a.a.b().getLongCheckTimeOutMs(), j.a.a.b().isShowLongCheckTimeout());
                break;
            case ON_EXIT_BOT:
                this.n = true;
                this.f233o = false;
                e.a.a.a(1, "AuthingFragment", ">>>first found the face. start AuthTimeOutMs");
                break;
            case AUTH_END:
                j();
                break;
            case AUTH_FAIL:
                a(obj);
                break;
            case AUTH_ERROR_DIALOG:
                b(obj);
                break;
            default:
                e.a.a.a(1, "AuthingFragment", "error state");
                break;
        }
    }

    public void a(CompareResult compareResult) {
        b(true);
        CommonUtils.sendErrorAndExitAuth(compareResult.getErrorCode(), compareResult.getErrorMsg());
        com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("local auth fail! code: ");
        sb.append(compareResult.getErrorCode());
        sb.append(" msg: ");
        sb.append(compareResult.getErrorMsg());
        eVar.a(2, "AuthingFragment", sb.toString());
    }

    public void a(ColorMatrixColorFilter colorMatrixColorFilter) {
        HuiYanReflectLayout huiYanReflectLayout = this.h;
        if (huiYanReflectLayout != null && huiYanReflectLayout.a != null) {
            huiYanReflectLayout.b = colorMatrixColorFilter;
            huiYanReflectLayout.invalidate();
        }
        if (this.j) {
            return;
        }
        this.j = true;
        this.p.a("");
        m();
        j.a.a.a(HuiYanAuthEvent.REFLECT_CHECK, true);
    }

    public void a(int i) {
        try {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            Window window = activity.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (i == -1) {
                attributes.screenBrightness = -1.0f;
            } else {
                if (i <= 0) {
                    i = 1;
                }
                attributes.screenBrightness = i / 255.0f;
            }
            window.setAttributes(attributes);
        } catch (Exception e) {
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("set current screen brightness error: ");
            sb.append(e.getLocalizedMessage());
            eVar.a(2, "AuthingFragment", sb.toString());
        }
    }

    /* JADX INFO: renamed from: instrumented$0$b$--V */
    public static /* synthetic */ void m1294instrumented$0$b$V(AuthingFragment authingFragment, View view) {
        Callback.onClick_enter(view);
        try {
            authingFragment.a(view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
