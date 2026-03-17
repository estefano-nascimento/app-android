package com.facetec.sdk;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.facetec.sdk.au;

/* JADX INFO: loaded from: classes4.dex */
public final class dh extends au {
    Handler c;
    c d;
    ImageView e;
    private View f;
    private RelativeLayout g;
    private TextView h;
    private Animatable2Compat.AnimationCallback i;
    private ImageView j;
    boolean a = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f169o = false;
    final au.b b = new au.b(new Runnable() { // from class: com.facetec.sdk.dh$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.d();
        }
    });

    public interface c {
        void r();
    }

    @Override // com.facetec.sdk.au, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.facetec_securing_camera_fragment, viewGroup, false);
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.g = (RelativeLayout) view.findViewById(R.id.mainContainer);
        this.f = view.findViewById(R.id.mainBackgroundView);
        this.h = (TextView) view.findViewById(R.id.messageTextView);
        this.j = (ImageView) view.findViewById(R.id.animationBackgroundImageView);
        this.e = (ImageView) view.findViewById(R.id.animationForegroundImageView);
        dm.i(this.f);
        this.f.getBackground().setAlpha(dm.aW());
        float fA = dm.a() * dm.b();
        float fBp = dm.bp();
        int iD = dm.d();
        int iRound = Math.round(ay.d(40) * fBp * fA);
        this.g.setTranslationY(Math.round(ay.d(-55) * fA));
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.animationFrameLayout);
        frameLayout.getLayoutParams().height = iRound;
        frameLayout.getLayoutParams().width = iRound;
        int iAM = dm.aM();
        final int iAQ = dm.aQ();
        Drawable drawable = iAM != 0 ? ContextCompat.getDrawable(getActivity(), iAM) : null;
        if (iAQ != 0) {
            this.j.setVisibility(8);
            e(new Runnable() { // from class: com.facetec.sdk.dh$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.e(iAQ);
                }
            });
        } else if (iAM != 0) {
            this.j.setVisibility(8);
            this.e.setImageDrawable(drawable);
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setDuration(FaceTecSDK.a.m.customAnimationImageRotationInterval);
            rotateAnimation.setRepeatCount(-1);
            this.e.startAnimation(rotateAnimation);
        } else {
            this.j.setColorFilter(dm.q(getActivity()), PorterDuff.Mode.SRC_IN);
            this.e.setColorFilter(dm.p(getActivity()), PorterDuff.Mode.SRC_IN);
            RotateAnimation rotateAnimation2 = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation2.setDuration(1000L);
            rotateAnimation2.setInterpolator(new LinearInterpolator());
            rotateAnimation2.setRepeatCount(-1);
            this.e.startAnimation(rotateAnimation2);
        }
        dp.e(this.h, dm.p(getActivity()));
        this.h.setTypeface(FaceTecSDK.a.m.messageFont);
        dl.d(this.h, R.string.FaceTec_initializing_camera);
        this.h.setTextSize(2, fA * 16.0f);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.h.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iD;
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = iD;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = iD;
        this.h.setLayoutParams(layoutParams);
        t.c(de.SECURING_CAMERA);
    }

    /* JADX INFO: renamed from: com.facetec.sdk.dh$2, reason: invalid class name */
    final class AnonymousClass2 extends Animatable2Compat.AnimationCallback {
        AnonymousClass2() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        public final void onAnimationEnd(Drawable drawable) {
            dh.this.e(new Runnable() { // from class: com.facetec.sdk.dh$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            dp.a(dh.this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(int i) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        this.i = anonymousClass2;
        dp.d(this.e, i, anonymousClass2, true);
    }

    final void a() {
        if (this.a && this.f169o) {
            final au.b bVar = new au.b(new Runnable() { // from class: com.facetec.sdk.dh$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b();
                }
            });
            e(new Runnable() { // from class: com.facetec.sdk.dh$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(bVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(final au.b bVar) {
        this.g.animate().alpha(0.0f).setDuration(500L).setStartDelay(0L).setListener(null).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.dh$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(bVar);
            }
        })).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(final au.b bVar) {
        e(new Runnable() { // from class: com.facetec.sdk.dh$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(au.b bVar) {
        RelativeLayout relativeLayout = this.g;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        if (bVar != null) {
            bVar.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        c cVar = this.d;
        if (cVar != null) {
            cVar.r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f169o = true;
        a();
    }
}
