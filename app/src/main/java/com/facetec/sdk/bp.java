package com.facetec.sdk;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facetec.sdk.au;
import com.facetec.sdk.ay;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class bp extends au {
    LinearLayout a;
    TextView b;
    TextView c;
    LinearLayout d;
    ImageView e;
    GradientDrawable f;
    View g;
    GradientDrawable i;
    RelativeLayout j;
    private TextView k;
    private TextView l;
    private TextView m;
    private TextView n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f142o;
    private RelativeLayout p;
    private i q;
    private RelativeLayout r;
    private TextView s;
    boolean h = false;
    private final ViewTreeObserver.OnGlobalLayoutListener t = new AnonymousClass4();

    protected enum b {
        GENERIC,
        READY_OVAL
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.facetec_guidance_center_content_fragment, viewGroup, false);
        this.g = viewInflate;
        return viewInflate;
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.a = (LinearLayout) view.findViewById(R.id.iconLayout);
        this.e = (ImageView) view.findViewById(R.id.iconImageView);
        TextView textView = (TextView) view.findViewById(R.id.genericHeaderView);
        this.b = textView;
        dm.c(textView);
        this.b.setTypeface(bo.b);
        this.b.setLineSpacing(0.0f, 1.1f);
        TextView textView2 = (TextView) view.findViewById(R.id.feedbackIconsHeader);
        this.l = textView2;
        dm.c(textView2);
        this.l.setTypeface(bo.b);
        this.l.setLineSpacing(0.0f, 1.1f);
        this.c = (TextView) view.findViewById(R.id.messageView1);
        this.f142o = (TextView) view.findViewById(R.id.messageView2);
        this.c.setTypeface(bo.c);
        this.f142o.setTypeface(bo.c);
        dm.c(this.c);
        dm.c(this.f142o);
        this.c.setLineSpacing(0.0f, 1.1f);
        this.f142o.setLineSpacing(0.0f, 1.1f);
        this.p = (RelativeLayout) view.findViewById(R.id.readyScreenContent);
        this.k = (TextView) view.findViewById(R.id.readyScreenHeader1);
        this.n = (TextView) view.findViewById(R.id.readyScreenHeader2);
        this.m = (TextView) view.findViewById(R.id.readyScreenSubtext1);
        this.s = (TextView) view.findViewById(R.id.readyScreenSubtext2);
        this.r = (RelativeLayout) view.findViewById(R.id.readyScreenHeaderOuterContainer);
        this.j = (RelativeLayout) view.findViewById(R.id.readyScreenSubtextOuterContainer);
        this.d = (LinearLayout) view.findViewById(R.id.readyScreenHeaderInnerContainer);
        this.q = (i) view.findViewById(R.id.readyScreenSubtextInnerContainer);
        this.d.setImportantForAccessibility(1);
        if (Build.VERSION.SDK_INT >= 28) {
            this.d.setAccessibilityHeading(true);
        }
        this.j.setImportantForAccessibility(1);
        this.r.setImportantForAccessibility(2);
        this.k.setImportantForAccessibility(2);
        this.n.setImportantForAccessibility(2);
        this.m.setImportantForAccessibility(2);
        this.s.setImportantForAccessibility(2);
        this.k.setTypeface(dm.N());
        this.n.setTypeface(dm.N());
        this.m.setTypeface(dm.K());
        this.s.setTypeface(dm.K());
        this.k.setTextColor(dm.h(getActivity()));
        this.n.setTextColor(dm.h(getActivity()));
        this.m.setTextColor(dm.f(getActivity()));
        this.s.setTextColor(dm.f(getActivity()));
        this.k.setLineSpacing(0.0f, 1.1f);
        this.n.setLineSpacing(0.0f, 1.1f);
        this.m.setLineSpacing(0.0f, 1.1f);
        this.s.setLineSpacing(0.0f, 1.1f);
        float fA = dm.a() * dm.b();
        float f = 28.0f * fA;
        this.k.setTextSize(2, f);
        this.n.setTextSize(2, f);
        float f2 = 20.0f * fA;
        this.m.setTextSize(2, f2);
        this.s.setTextSize(2, f2);
        this.b.setTextSize(2, f);
        this.l.setTextSize(2, f);
        this.c.setTextSize(2, f2);
        int iD = dm.d();
        view.setPadding(iD, iD, iD, 0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.r.getLayoutParams();
        layoutParams.setMarginStart(iD);
        layoutParams.setMarginEnd(iD);
        this.r.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.j.getLayoutParams();
        layoutParams2.setMarginStart(iD);
        layoutParams2.setMarginEnd(iD);
        this.j.setLayoutParams(layoutParams2);
        b bVar = (b) getArguments().get("screenType");
        int i = getArguments().getInt("header");
        if (bVar == b.GENERIC) {
            dl.d(this.b, i);
        } else {
            dl.d(this.l, i);
        }
        if (bVar == b.GENERIC) {
            dl.d(this.c, getArguments().getInt("message"));
        } else if (bVar == b.READY_OVAL) {
            this.p.setVisibility(0);
            dp.e(this.k, dm.c(true, false));
            dp.e(this.n, dm.b(true, false));
            dp.e(this.m, dm.a(true, false));
            dp.e(this.s, dm.e(true, false));
            Resources resources = getResources();
            GradientDrawable gradientDrawable = (GradientDrawable) resources.getDrawable(R.drawable.facetec_ready_header_background).mutate();
            this.i = gradientDrawable;
            gradientDrawable.setCornerRadius(ay.d(dm.D()) * dm.b());
            dp.b(getActivity(), this.i, dm.V());
            GradientDrawable gradientDrawable2 = (GradientDrawable) resources.getDrawable(R.drawable.facetec_ready_subtext_background).mutate();
            this.f = gradientDrawable2;
            gradientDrawable2.setCornerRadius(ay.d(dm.D()) * dm.b());
            dp.b(getActivity(), this.f, dm.V());
            this.r.getViewTreeObserver().addOnGlobalLayoutListener(this.t);
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.a.getLayoutParams();
        ((ViewGroup.LayoutParams) layoutParams3).height = Math.round(ay.d(78) * fA);
        ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = iD;
        this.a.setLayoutParams(layoutParams3);
        ((ViewGroup.MarginLayoutParams) ((LinearLayout.LayoutParams) this.b.getLayoutParams())).bottomMargin = iD;
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        if (getArguments().getBoolean("isCameraPermissionsShowing")) {
            this.b.setImportantForAccessibility(1);
            this.b.sendAccessibilityEvent(8);
            this.b.performAccessibilityAction(64, null);
            return;
        }
        this.j.setImportantForAccessibility(1);
        RelativeLayout relativeLayout = this.j;
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.m.getText());
        sb.append(" ");
        sb.append((Object) this.s.getText());
        relativeLayout.setContentDescription(sb.toString());
        this.d.setImportantForAccessibility(1);
        if (Build.VERSION.SDK_INT >= 28) {
            this.d.setScreenReaderFocusable(true);
            this.j.setScreenReaderFocusable(true);
        }
        this.d.sendAccessibilityEvent(8);
        this.d.performAccessibilityAction(64, null);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        b();
    }

    final void b() {
        RelativeLayout relativeLayout = this.r;
        if (relativeLayout != null) {
            relativeLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this.t);
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.bp$4, reason: invalid class name */
    final class AnonymousClass4 implements ViewTreeObserver.OnGlobalLayoutListener {
        AnonymousClass4() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            boolean z;
            boolean z2;
            int i;
            float fA = dm.a();
            int iRound = Math.round(dm.d() * dm.b());
            int iRound2 = Math.round(ay.d(35) * dm.b() * fA);
            int iRound3 = Math.round(ay.d(5) * dm.b() * fA);
            float f = bp.this.getArguments().getFloat("bottomOval");
            int i2 = iRound3 << 1;
            float f2 = i2;
            float f3 = (bp.this.getArguments().getFloat("topOval") - (iRound << 1)) - f2;
            float measuredHeight = (bp.this.g.getMeasuredHeight() - f) - f2;
            int measuredHeight2 = bp.this.d.getMeasuredHeight() - i2;
            int iFloor = (int) Math.floor(f3);
            if (f3 < measuredHeight2) {
                iFloor = (iRound3 << 2) + measuredHeight2;
                z = true;
            } else {
                z = false;
            }
            int measuredHeight3 = bp.this.q.getMeasuredHeight() - i2;
            int iFloor2 = (int) Math.floor(measuredHeight);
            if (measuredHeight < measuredHeight3) {
                iFloor2 = measuredHeight3 + (iRound3 << 2);
                z2 = true;
            } else {
                z2 = false;
            }
            int i3 = (z && dm.bm()) ? iRound2 : 0;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, iFloor);
            layoutParams.setMargins(i3, 0, i3, 0);
            layoutParams.addRule(10);
            bp.this.r.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, iFloor2);
            layoutParams2.setMargins(0, 0, 0, iRound3);
            layoutParams2.addRule(12);
            bp.this.j.setLayoutParams(layoutParams2);
            if (z) {
                bp.this.d.setPadding(iRound3, iRound3, iRound3, iRound3);
                bp.this.d.setBackground(bp.this.i);
                bp.this.d.invalidate();
            }
            if (z2) {
                bp.this.q.setPadding(iRound3, iRound3, iRound3, iRound3);
                bp.this.q.setBackground(bp.this.f);
                bp.this.q.invalidate();
            }
            if (FaceTecSDK.a.a) {
                bp.this.q.setOnClickRunnable(new Runnable() { // from class: com.facetec.sdk.bp$4$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a();
                    }
                });
            }
            int iFloor3 = (int) Math.floor((((double) iFloor) / 2.0d) / 1.3d);
            int iFloor4 = (int) Math.floor((((double) iFloor2) / 2.0d) / 1.3d);
            int width = bp.this.r.getWidth();
            int width2 = bp.this.j.getWidth();
            if (z) {
                iFloor3 = (int) Math.floor(((double) (iFloor - i2)) / 2.0d);
                width -= i2;
                i = width;
            } else {
                if (!dm.bm()) {
                    iRound2 = 0;
                }
                i = width - (iRound2 << 1);
            }
            if (z2) {
                iFloor4 = (int) Math.floor(((double) (iFloor2 - i2)) / 2.0d);
                width2 = bp.this.j.getWidth() - i2;
            }
            ay.d dVar = new ay.d(i, iFloor3);
            ay.d dVar2 = new ay.d(width, iFloor3);
            ay.d dVar3 = new ay.d(width2, iFloor4);
            int iRound4 = Math.round(ay.c(8));
            int iRound5 = Math.round(ay.c(40));
            int iRound6 = Math.round(ay.c(5));
            int iRound7 = Math.round(ay.c(36));
            int iC = ay.c(bp.this.k, dVar, iRound4, iRound5);
            int iC2 = ay.c(bp.this.n, dVar2, iRound4, iRound5);
            int iC3 = ay.c(bp.this.m, dVar3, iRound6, iRound7);
            int iC4 = ay.c(bp.this.s, dVar3, iRound6, iRound7);
            int iMin = Math.min(iC, iC2);
            int iRound8 = (int) Math.round(((double) iMin) * 0.85d);
            if (iC3 >= iRound8) {
                iC3 = iRound8;
            }
            if (iC4 >= iC3) {
                iC4 = iC3;
            }
            float f4 = iMin;
            bp.this.k.setTextSize(0, f4);
            bp.this.n.setTextSize(0, f4);
            float f5 = iC4;
            bp.this.m.setTextSize(0, f5);
            bp.this.s.setTextSize(0, f5);
            StringBuilder sb = new StringBuilder();
            sb.append(String.valueOf(bp.this.k.getText()));
            sb.append((Object) bp.this.n.getText());
            bp.this.d.setContentDescription(sb.toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            bl blVar = (bl) bp.this.getActivity();
            if (blVar != null) {
                blVar.x();
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            bp.this.b();
            if (bp.this.h) {
                return;
            }
            bp.this.h = true;
            bp.this.r.post(new au.b(new Runnable() { // from class: com.facetec.sdk.bp$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.e();
                }
            }));
        }
    }

    static bp e(int i, int i2, b bVar, float f, float f2, int i3) {
        bp bpVar = new bp();
        Bundle bundle = new Bundle();
        bundle.putInt("header", i);
        bundle.putInt("message", i2);
        bundle.putSerializable("screenType", bVar);
        bundle.putFloat("topOval", f);
        bundle.putFloat("bottomOval", f2);
        bundle.putInt("retryActionButtonId", i3);
        bpVar.setArguments(bundle);
        return bpVar;
    }

    final void b(int i) {
        String[] strArrSplit = dl.d(i).split("\n\n");
        if (strArrSplit.length == 2) {
            this.c.setText(strArrSplit[0]);
            this.f142o.setText(strArrSplit[1]);
            this.f142o.setVisibility(0);
        } else {
            dl.d(this.c, i);
            this.f142o.setVisibility(8);
        }
    }

    final void c(boolean z) {
        TextView textView;
        if (!c() || (textView = this.k) == null || this.n == null || this.m == null || this.s == null) {
            return;
        }
        ay.d(new ArrayList(Arrays.asList(this.k, this.n)), Integer.valueOf(textView.getCurrentTextColor()).intValue(), Integer.valueOf(dm.h(getActivity())).intValue()).start();
        ay.d(new ArrayList(Arrays.asList(this.m, this.s)), Integer.valueOf(this.m.getCurrentTextColor()).intValue(), Integer.valueOf(dm.f(getActivity())).intValue()).start();
        if (z) {
            if (this.d.getBackground() == null && this.q.getBackground() == null) {
                return;
            }
            ay.e(new ArrayList(Arrays.asList(this.i, this.f)), new ArrayList(Arrays.asList(this.d, this.q)), Integer.valueOf(dp.e(getActivity(), FaceTecSDK.a.g.readyScreenTextBackgroundColor)).intValue(), Integer.valueOf(dp.e(getActivity(), dm.V())).intValue()).start();
        }
    }

    @Override // com.facetec.sdk.au, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
