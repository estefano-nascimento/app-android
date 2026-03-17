package com.tencent.could.huiyansdk.fragments;

import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import androidx.fragment.app.FragmentActivity;
import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.entity.AuthUiConfig;
import com.tencent.could.huiyansdk.view.LoadingFrontAnimatorView;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;

/* JADX INFO: loaded from: classes10.dex */
public class g implements YtSDKKitFramework.IYTReflectListener {
    public final /* synthetic */ AuthingFragment a;

    public g(AuthingFragment authingFragment) {
        this.a = authingFragment;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTReflectListener
    public void onReflectStart(long j) {
        this.a.runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.g$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        FragmentActivity activity;
        Paint paint;
        LoadingFrontAnimatorView loadingFrontAnimatorView;
        if (this.a.k == -1) {
            return;
        }
        if (j.a.a.b().isAutoScreenBrightness()) {
            this.a.b(255);
        }
        if (j.a.a.b().isOpenLightReflectAnim() && (loadingFrontAnimatorView = this.a.i) != null) {
            loadingFrontAnimatorView.b();
            return;
        }
        AuthingFragment authingFragment = this.a;
        if (authingFragment.i == null || (activity = authingFragment.getActivity()) == null) {
            return;
        }
        this.a.f234x = true;
        AuthUiConfig authUiConfig = j.a.a.c;
        if (authUiConfig != null && authUiConfig.isHideFrontCircleViewOnReflect()) {
            this.a.i.setVisibility(8);
            return;
        }
        this.a.i.setVisibility(0);
        LoadingFrontAnimatorView loadingFrontAnimatorView2 = this.a.i;
        int color = activity.getResources().getColor(R.color.txy_animation_mid_color);
        if (color == loadingFrontAnimatorView2.g || (paint = loadingFrontAnimatorView2.j) == null) {
            return;
        }
        loadingFrontAnimatorView2.g = color;
        paint.setColor(color);
        loadingFrontAnimatorView2.invalidate();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTReflectListener
    public float onGetAppBrightness() {
        return this.a.k;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTReflectListener
    public void onReflectEvent(ColorMatrixColorFilter colorMatrixColorFilter, float f) {
        this.a.b(colorMatrixColorFilter);
    }
}
