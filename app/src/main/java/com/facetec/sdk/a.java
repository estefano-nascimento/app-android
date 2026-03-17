package com.facetec.sdk;

import android.app.Activity;
import android.graphics.Typeface;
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
public final class a extends au {
    private View a;
    private View b;
    private FrameLayout c;
    private ImageView d;
    private View e;
    private TextView g;

    @Override // com.facetec.sdk.au, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.facetec_additional_review_fragment, viewGroup, false);
        this.e = viewInflate;
        return viewInflate;
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Activity activity = getActivity();
        this.a = view.findViewById(R.id.backgroundView);
        this.b = view.findViewById(R.id.contentLayout);
        this.c = (FrameLayout) view.findViewById(R.id.iconFrameLayout);
        this.d = (ImageView) view.findViewById(R.id.iconImageView);
        this.g = (TextView) view.findViewById(R.id.messageTextView);
        float fA = dm.a() * dm.b();
        int iD = dm.d();
        int iRound = Math.round(ay.d(80) * dm.bp() * fA);
        int iRound2 = Math.round(ay.d(-55) * fA);
        int iRound3 = Math.round(fA * 24.0f);
        Typeface typeface = FaceTecSDK.a.h.messageFont;
        int iE = dp.e(activity, dm.O());
        getActivity();
        int iIntValue = ((Integer) dm.b(gj.AnonymousClass19.a(), -122880092, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 122880123)).intValue();
        int iBd = dm.bd();
        if (iBd != 0) {
            dp.d(this.d, iBd, null, false);
        } else if (iIntValue != 0) {
            this.d.setImageDrawable(ContextCompat.getDrawable(activity, iIntValue));
        } else {
            this.d.setVisibility(8);
        }
        this.b.setTranslationY(iRound2);
        this.c.getLayoutParams().height = iRound;
        this.c.getLayoutParams().width = iRound;
        ((RelativeLayout.LayoutParams) this.c.getLayoutParams()).setMargins(0, iD, 0, 0);
        dl.d(this.g, R.string.FaceTec_idscan_additional_review_message);
        this.g.setTextColor(iE);
        this.g.setTypeface(typeface);
        this.g.setTextSize(iRound3);
        ((RelativeLayout.LayoutParams) this.g.getLayoutParams()).setMargins(0, iD, 0, iD);
        dm.a(this.a);
        this.a.getBackground().setAlpha(dm.aW());
        e(new Runnable() { // from class: com.facetec.sdk.a$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        a(new Runnable() { // from class: com.facetec.sdk.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        dp.a(this.d);
        this.b.animate().alpha(1.0f).setDuration(500L).setListener(null).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.a$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b();
            }
        })).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        a(new Runnable() { // from class: com.facetec.sdk.a$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e();
            }
        }, dm.m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.b.animate().alpha(0.0f).setDuration(500L).setListener(null).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.a$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.i();
            }
        })).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        bl blVar = (bl) getActivity();
        if (blVar != null) {
            t.c(blVar, c.ADDITIONAL_REVIEW_BUTTON_PRESSED, (String) null, (Throwable) null);
            blVar.A();
        }
    }
}
