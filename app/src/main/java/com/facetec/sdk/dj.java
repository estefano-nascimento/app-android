package com.facetec.sdk;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.callback.Callback;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.gj;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
final class dj {
    final WeakReference<bf> d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$e$--V, reason: not valid java name */
    public static /* synthetic */ void m885instrumented$0$e$V(FaceTecSessionActivity faceTecSessionActivity, View view) {
        Callback.onClick_enter(view);
        try {
            a(faceTecSessionActivity, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    dj(Activity activity) {
        this.d = new WeakReference<>((bf) activity);
    }

    final void e() {
        final FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.d.get();
        faceTecSessionActivity.f141x = (ImageView) faceTecSessionActivity.findViewById(R.id.customLocationBackButton);
        if (FaceTecSDK.a.f123o.d != FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM || FaceTecSDK.a.f123o.b == null) {
            return;
        }
        faceTecSessionActivity.f141x.setAlpha(0.0f);
        faceTecSessionActivity.f141x.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart((int) ay.d(FaceTecSDK.a.f123o.b.left));
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) ay.d(FaceTecSDK.a.f123o.b.top);
        ((ViewGroup.LayoutParams) layoutParams).width = (int) ay.d(FaceTecSDK.a.f123o.b.right);
        ((ViewGroup.LayoutParams) layoutParams).height = (int) ay.d(FaceTecSDK.a.f123o.b.bottom);
        faceTecSessionActivity.f141x.setLayoutParams(layoutParams);
        if (FaceTecSDK.a.f123o.customImage != 0) {
            faceTecSessionActivity.f141x.setImageDrawable(ContextCompat.getDrawable(faceTecSessionActivity, ((Integer) dm.b(gj.AnonymousClass19.a(), 958631300, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -958631287)).intValue()));
        }
        faceTecSessionActivity.f141x.setOnClickListener(new View.OnClickListener() { // from class: com.facetec.sdk.dj$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dj.m885instrumented$0$e$V(faceTecSessionActivity, view);
            }
        });
        faceTecSessionActivity.f141x.setOnTouchListener(new View.OnTouchListener() { // from class: com.facetec.sdk.dj$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return dj.a(faceTecSessionActivity, view, motionEvent);
            }
        });
    }

    private static /* synthetic */ void a(FaceTecSessionActivity faceTecSessionActivity, View view) {
        faceTecSessionActivity.f141x.setAlpha(1.0f);
        faceTecSessionActivity.onBackPressed();
        faceTecSessionActivity.f141x.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(FaceTecSessionActivity faceTecSessionActivity, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            faceTecSessionActivity.f141x.setAlpha(0.4f);
        } else if (motionEvent.getAction() == 3 || motionEvent.getX() < 0.0f || motionEvent.getX() > faceTecSessionActivity.f141x.getWidth() + faceTecSessionActivity.f141x.getLeft() + 10 || motionEvent.getY() < 0.0f || motionEvent.getY() > faceTecSessionActivity.f141x.getHeight() + faceTecSessionActivity.f141x.getTop() + 10) {
            faceTecSessionActivity.f141x.setAlpha(1.0f);
        } else if (motionEvent.getAction() == 1) {
            faceTecSessionActivity.f141x.performClick();
        }
        return true;
    }
}
