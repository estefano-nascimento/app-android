package com.facetec.sdk;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.facetec.sdk.au;
import com.facetec.sdk.gj;

/* JADX INFO: loaded from: classes4.dex */
public final class bt extends au {
    private FrameLayout a;
    private View c;
    private View d;
    private View e;
    private TextView f;
    private ImageView h;
    private ImageView i;
    private RelativeLayout j;
    private ObjectAnimator g = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ObjectAnimator f143o = null;
    boolean b = false;
    private boolean m = false;
    private boolean n = false;

    @Override // com.facetec.sdk.au, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.facetec_id_feedback_fragment, viewGroup, false);
        this.e = viewInflate;
        return viewInflate;
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Activity activity = getActivity();
        this.c = view.findViewById(R.id.backgroundView);
        this.d = view.findViewById(R.id.contentLayout);
        this.a = (FrameLayout) view.findViewById(R.id.iconFrameLayout);
        this.j = (RelativeLayout) view.findViewById(R.id.iconImageContainer);
        this.i = (ImageView) view.findViewById(R.id.frontIconImageView);
        this.h = (ImageView) view.findViewById(R.id.backIconImageView);
        this.f = (TextView) view.findViewById(R.id.messageTextView);
        float fA = dm.a() * dm.b();
        int iD = dm.d();
        int iRound = Math.round(ay.d(80) * dm.bp() * fA);
        int iRound2 = Math.round(ay.d(-55) * fA);
        int iRound3 = Math.round(fA * 24.0f);
        Typeface typeface = FaceTecSDK.a.h.messageFont;
        int iE = dp.e(activity, ((Integer) dm.b(gj.AnonymousClass19.a(), -2099501144, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 2099501158)).intValue());
        int iAX = dm.aX();
        int iIntValue = ((Integer) dm.b(gj.AnonymousClass19.a(), 210173370, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -210173350)).intValue();
        int iBe = dm.be();
        if (iBe != 0) {
            dp.d(this.i, iBe, null, false);
            this.h.setVisibility(8);
            this.m = true;
        } else if (iAX != 0 && iIntValue != 0) {
            Drawable drawable = ContextCompat.getDrawable(activity, R.drawable.facetec_internal_id_card_front);
            Drawable drawable2 = ContextCompat.getDrawable(activity, iAX);
            Drawable drawable3 = ContextCompat.getDrawable(activity, iIntValue);
            if (drawable != null && drawable2 != null && drawable3 != null && ay.e(drawable, drawable2)) {
                drawable2.setColorFilter(iE, PorterDuff.Mode.SRC_IN);
                drawable3.setColorFilter(iE, PorterDuff.Mode.SRC_IN);
            }
            this.i.setImageDrawable(ContextCompat.getDrawable(activity, iAX));
            this.h.setImageDrawable(ContextCompat.getDrawable(activity, iIntValue));
            this.n = true;
        } else {
            this.j.setVisibility(8);
        }
        this.d.setTranslationY(iRound2);
        this.a.getLayoutParams().height = iRound;
        this.a.getLayoutParams().width = iRound;
        ((RelativeLayout.LayoutParams) this.a.getLayoutParams()).setMargins(0, iD, 0, 0);
        if (!dl.d(getActivity(), R.string.FaceTec_idscan_feedback_flip_id_to_back_message)) {
            this.f.setVisibility(8);
        } else {
            dl.d(this.f, R.string.FaceTec_idscan_feedback_flip_id_to_back_message);
            this.f.setTextColor(iE);
            this.f.setTypeface(typeface);
            this.f.setTextSize(iRound3);
            ((RelativeLayout.LayoutParams) this.f.getLayoutParams()).setMargins(0, iD, 0, iD);
        }
        dm.b(gj.AnonymousClass19.a(), -1818774409, gj.AnonymousClass19.a(), new Object[]{this.c, Integer.valueOf(dm.Q())}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1818774431);
        this.c.getBackground().setAlpha(dm.aW());
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.g != null) {
            return;
        }
        e(new Runnable() { // from class: com.facetec.sdk.bt$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.g();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        a(new Runnable() { // from class: com.facetec.sdk.bt$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d();
            }
        }, 700L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.g != null) {
            return;
        }
        if (this.j.getVisibility() == 8 && this.f.getVisibility() == 8) {
            e();
            return;
        }
        if (this.m) {
            dp.a(this.i);
        } else if (this.n) {
            d(new Runnable() { // from class: com.facetec.sdk.bt$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b();
                }
            }, 1000L);
        }
        this.g = dp.d(this.d, 1.0f, new au.b(new Runnable() { // from class: com.facetec.sdk.bt$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a();
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        a(new au.b(new Runnable() { // from class: com.facetec.sdk.bt$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.h();
            }
        }), dm.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        Activity activity = getActivity();
        if (activity == null || !activity.hasWindowFocus()) {
            return;
        }
        a(new au.b(new Runnable() { // from class: com.facetec.sdk.bt$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e();
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(getActivity(), R.animator.facetec_front_id_flip_animator);
        AnimatorSet animatorSet2 = (AnimatorSet) AnimatorInflater.loadAnimator(getActivity(), R.animator.facetec_back_id_flip_animator);
        animatorSet.setTarget(this.i);
        animatorSet2.setTarget(this.h);
        animatorSet.start();
        animatorSet2.start();
    }

    final void a(final Runnable runnable) {
        e(new Runnable() { // from class: com.facetec.sdk.bt$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(final Runnable runnable) {
        if (this.f143o != null && runnable != null) {
            runnable.run();
        } else {
            this.f143o = dp.d(this.d, 0.0f, new au.b(new Runnable() { // from class: com.facetec.sdk.bt$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.d(runnable);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Runnable runnable) {
        this.b = true;
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.b = true;
        bl blVar = (bl) getActivity();
        if (blVar == null || !blVar.hasWindowFocus()) {
            return;
        }
        blVar.z();
    }
}
