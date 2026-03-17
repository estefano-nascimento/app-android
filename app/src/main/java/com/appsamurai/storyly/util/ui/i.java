package com.appsamurai.storyly.util.ui;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends AppCompatEditText {
    public Function0<Boolean> a;
    public boolean b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.appsamurai.storyly.util.ui.i$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                i.a(this.f$0, view, z);
            }
        });
    }

    public static final void a(final i iVar, View view, boolean z) {
        Intrinsics.checkNotNullParameter(iVar, "");
        iVar.b = z;
        iVar.post(new Runnable() { // from class: com.appsamurai.storyly.util.ui.i$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                i.a(this.f$0);
            }
        });
    }

    private final InputMethodManager getInputMethodManager() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Activity activityA = com.appsamurai.storyly.util.h.a(context);
        Object systemService = activityA == null ? null : activityA.getSystemService("input_method");
        if (systemService instanceof InputMethodManager) {
            return (InputMethodManager) systemService;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        Boolean boolInvoke;
        Intrinsics.checkNotNullParameter(keyEvent, "");
        if (i != 4 || keyEvent.getAction() != 1) {
            return dispatchKeyEvent(keyEvent);
        }
        Function0<Boolean> function0 = this.a;
        if (function0 == null || (boolInvoke = function0.invoke()) == null) {
            return false;
        }
        return boolInvoke.booleanValue();
    }

    public static final void a(i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "");
        if (iVar.getHasFocused()) {
            if (iVar.c) {
                return;
            }
            iVar.c = true;
            InputMethodManager inputMethodManager = iVar.getInputMethodManager();
            if (inputMethodManager != null) {
                inputMethodManager.toggleSoftInput(1, 0);
                return;
            }
            return;
        }
        if (iVar.c) {
            iVar.c = false;
            InputMethodManager inputMethodManager2 = iVar.getInputMethodManager();
            if (inputMethodManager2 != null) {
                inputMethodManager2.toggleSoftInput(0, 1);
            }
        }
    }

    public final void setOnBackPressed(Function0<Boolean> function0) {
        this.a = function0;
    }

    public final Function0<Boolean> getOnBackPressed() {
        return this.a;
    }

    public final boolean getHasFocused() {
        return this.b;
    }
}
