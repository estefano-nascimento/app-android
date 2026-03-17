package com.appsamurai.storyly.storylylist;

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

/* JADX INFO: loaded from: classes4.dex */
public final class u extends RelativeLayout {
    public final j a;
    public StoryGroupBadgeStyle b;
    public CountDownTimer c;
    public com.appsamurai.storyly.util.formatter.c d;
    public final Lazy e;

    public static final class a extends CountDownTimer {
        public a(long j) {
            super(j, 1000L);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            String strA;
            TextView badgeTextView = u.this.getBadgeTextView();
            com.appsamurai.storyly.util.formatter.c cVar = u.this.d;
            if (cVar == null || (strA = cVar.a()) == null) {
                strA = "";
            }
            badgeTextView.setText(strA);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            String strA;
            TextView badgeTextView = u.this.getBadgeTextView();
            com.appsamurai.storyly.util.formatter.c cVar = u.this.d;
            if (cVar == null || (strA = cVar.a()) == null) {
                strA = "";
            }
            badgeTextView.setText(strA);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, j jVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(jVar, "");
        this.a = jVar;
        this.e = LazyKt.lazy(new b(context, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getBadgeTextView() {
        return (TextView) this.e.getValue();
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
        a();
        this.b = storyGroupBadgeStyle;
        if (storyGroupBadgeStyle == null) {
            return;
        }
        Integer textColor = storyGroupBadgeStyle.getTextColor();
        int iIntValue = textColor == null ? -1 : textColor.intValue();
        Integer backgroundColor = storyGroupBadgeStyle.getBackgroundColor();
        int iIntValue2 = backgroundColor == null ? -16777216 : backgroundColor.intValue();
        float fontLineHeight = getFontLineHeight();
        float f = fontLineHeight * 0.33f;
        float f2 = fontLineHeight + f;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        CharSequence text = null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = null;
        } else {
            layoutParams2.setMargins(0, 0, 0, 0);
            switch (this.a.d.z) {
                case TopLeft:
                case TopCenter:
                case TopRight:
                    layoutParams2.gravity = 48;
                    layoutParams2.topMargin = (int) this.a.d.A.y;
                    break;
                case Left:
                case Center:
                case Right:
                    layoutParams2.gravity = 16;
                    break;
                case BottomLeft:
                case BottomCenter:
                case BottomRight:
                    layoutParams2.gravity = 80;
                    layoutParams2.bottomMargin = (int) this.a.d.A.y;
                    break;
            }
            switch (this.a.d.z) {
                case TopLeft:
                case Left:
                case BottomLeft:
                    layoutParams2.gravity |= 3;
                    layoutParams2.leftMargin = (int) this.a.d.A.x;
                    break;
                case TopCenter:
                case Center:
                case BottomCenter:
                    layoutParams2.gravity |= 1;
                    break;
                case TopRight:
                case Right:
                case BottomRight:
                    layoutParams2.gravity |= 5;
                    layoutParams2.rightMargin = (int) this.a.d.A.x;
                    break;
            }
            Unit unit = Unit.INSTANCE;
        }
        setLayoutParams(layoutParams2);
        setBackground(com.appsamurai.storyly.util.ui.b.a(this, iIntValue2, f2 * 0.25f, null, 0, 12));
        setVisibility(0);
        Long endTime = storyGroupBadgeStyle.getEndTime();
        if (endTime != null) {
            long jLongValue = endTime.longValue();
            this.d = new com.appsamurai.storyly.util.formatter.c(storyGroupBadgeStyle.getTemplate(), jLongValue);
            this.c = new a((jLongValue * 1000) - new Date().getTime()).start();
            com.appsamurai.storyly.util.formatter.c cVar = this.d;
            if (cVar == null || (text = cVar.a()) == null) {
                text = "";
            }
        }
        if (text == null && (text = storyGroupBadgeStyle.getText()) == null) {
            text = "";
        }
        TextView badgeTextView = getBadgeTextView();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, Integer.valueOf((int) f2));
        Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
        int i = (int) (0.5f * f);
        setPadding(i, i, i, i);
        Unit unit2 = Unit.INSTANCE;
        addView(badgeTextView, layoutParams3);
        TextView badgeTextView2 = getBadgeTextView();
        badgeTextView2.setText(text);
        badgeTextView2.setMaxWidth(this.a.d.b - ((int) f));
        badgeTextView2.setTextColor(iIntValue);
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
        public final /* synthetic */ u b;

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            TextView textView = new TextView(this.a);
            u uVar = this.b;
            textView.setGravity(17);
            textView.setTextAlignment(4);
            textView.setMinLines(1);
            textView.setMaxLines(1);
            textView.setSingleLine(true);
            uVar.setClipToPadding(false);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setTypeface(uVar.a.d.y);
            textView.setTextSize(0, uVar.a.d.f62x);
            return textView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, u uVar) {
            super(0);
            this.a = context;
            this.b = uVar;
        }
    }
}
