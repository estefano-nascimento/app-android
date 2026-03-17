package com.facetec.sdk;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes4.dex */
final class i extends LinearLayout {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$setOnClickRunnable$-Ljava-lang-Runnable--V, reason: not valid java name */
    public static /* synthetic */ void m893instrumented$0$setOnClickRunnable$LjavalangRunnableV(i iVar, Runnable runnable, View view) {
        Callback.onClick_enter(view);
        try {
            iVar.d(runnable, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    public i(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setEnabled(false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        if (!isEnabled()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            setAlpha(0.4f);
            postInvalidate();
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getX() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() > getHeight()) {
            setAlpha(1.0f);
            postInvalidate();
        }
        return true;
    }

    public final void setOnClickRunnable(final Runnable runnable) {
        setEnabled(true);
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.facetec.sdk.i$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.m893instrumented$0$setOnClickRunnable$LjavalangRunnableV(this.f$0, runnable, view);
            }
        });
    }

    private /* synthetic */ void d(Runnable runnable, View view) {
        if (isEnabled()) {
            setEnabled(false);
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
