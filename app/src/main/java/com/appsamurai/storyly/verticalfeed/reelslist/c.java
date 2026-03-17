package com.appsamurai.storyly.verticalfeed.reelslist;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.appsamurai.storyly.StoryGroupBadgeStyle;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends RelativeLayout {
    public final g a;
    public StoryGroupBadgeStyle b;
    public CountDownTimer c;
    public com.appsamurai.storyly.util.formatter.c d;
    public float e;
    public final Lazy f;

    public static final class a extends CountDownTimer {
        public a(long j) {
            super(j, 1000L);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            String strA;
            TextView badgeTextView = c.this.getBadgeTextView();
            com.appsamurai.storyly.util.formatter.c cVar = c.this.d;
            if (cVar == null || (strA = cVar.a()) == null) {
                strA = "";
            }
            badgeTextView.setText(strA);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            String strA;
            TextView badgeTextView = c.this.getBadgeTextView();
            com.appsamurai.storyly.util.formatter.c cVar = c.this.d;
            if (cVar == null || (strA = cVar.a()) == null) {
                strA = "";
            }
            badgeTextView.setText(strA);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, g gVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(gVar, "");
        this.a = gVar;
        this.e = 12.0f;
        this.f = LazyKt.lazy(new b(context, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getBadgeTextView() {
        return (TextView) this.f.getValue();
    }

    private final float getFontLineHeight() {
        return getBadgeTextView().getPaint().getFontMetrics().descent - getBadgeTextView().getPaint().getFontMetrics().ascent;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(this.b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    public final void a(StoryGroupBadgeStyle storyGroupBadgeStyle) {
        CharSequence charSequenceA;
        a();
        this.b = storyGroupBadgeStyle;
        if (storyGroupBadgeStyle == null) {
            return;
        }
        Integer textColor = storyGroupBadgeStyle.getTextColor();
        int iIntValue = textColor == null ? -1 : textColor.intValue();
        Long endTime = storyGroupBadgeStyle.getEndTime();
        if (endTime == null) {
            charSequenceA = null;
        } else {
            long jLongValue = endTime.longValue();
            this.d = new com.appsamurai.storyly.util.formatter.c(storyGroupBadgeStyle.getTemplate(), jLongValue);
            this.c = new a((jLongValue * 1000) - new Date().getTime()).start();
            com.appsamurai.storyly.util.formatter.c cVar = this.d;
            if (cVar == null || (charSequenceA = cVar.a()) == null) {
                charSequenceA = "";
            }
        }
        if (charSequenceA == null && (charSequenceA = storyGroupBadgeStyle.getText()) == null) {
            charSequenceA = "";
        }
        TextView badgeTextView = getBadgeTextView();
        badgeTextView.setTextSize(0, getFontSize$storyly_release());
        badgeTextView.setText(charSequenceA);
        badgeTextView.setTypeface(this.a.c.f.a);
        badgeTextView.setTextColor(iIntValue);
        float fontLineHeight = getFontLineHeight();
        double d = fontLineHeight;
        int i = (int) (0.32d * d);
        int i2 = (int) (d * 0.5d);
        double d2 = ((double) ((int) (fontLineHeight + (i * 2)))) * 0.167d;
        int i3 = (int) d2;
        Integer backgroundColor = storyGroupBadgeStyle.getBackgroundColor();
        setBackground(com.appsamurai.storyly.util.ui.b.a(this, backgroundColor == null ? -16777216 : backgroundColor.intValue(), (float) d2, null, 0, 12));
        setVisibility(0);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = i3;
        layoutParams2.rightMargin = i3;
        setLayoutParams(layoutParams2);
        TextView badgeTextView2 = getBadgeTextView();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
        setPadding(i2, i, i2, i);
        Unit unit = Unit.INSTANCE;
        addView(badgeTextView2, layoutParams3);
    }

    public final void a() {
        CountDownTimer countDownTimer = this.c;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.c = null;
        removeView(getBadgeTextView());
        setVisibility(4);
    }

    public static final class b extends Lambda implements Function0<TextView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ c b;

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            TextView textView = new TextView(this.a);
            c cVar = this.b;
            textView.setGravity(17);
            textView.setTextAlignment(4);
            textView.setMinLines(1);
            textView.setMaxLines(1);
            textView.setSingleLine(true);
            cVar.setClipToPadding(false);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            return textView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, c cVar) {
            super(0);
            this.a = context;
            this.b = cVar;
        }
    }

    public final void setFontSize$storyly_release(float f) {
        this.e = f;
    }

    public final float getFontSize$storyly_release() {
        return this.e;
    }
}
