package com.appsamurai.storyly.verticalfeed.group;

import android.widget.SeekBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class f1 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ g1 a;

    public f1(g1 g1Var) {
        this.a = g1Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        Long l;
        if (seekBar != null && z) {
            com.appsamurai.storyly.data.m0 m0VarB = this.a.b();
            long jLongValue = (m0VarB == null || (l = m0VarB.i) == null) ? 0L : (long) (l.longValue() * ((i * 1.0f) / seekBar.getMax()));
            Function1<? super Long, Unit> function1 = this.a.m;
            if (function1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function1 = null;
            }
            function1.invoke(Long.valueOf(jLongValue));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        com.appsamurai.storyly.data.m0 m0VarB;
        if (seekBar == null || (m0VarB = this.a.b()) == null) {
            return;
        }
        Function0<Unit> function0 = this.a.l;
        Function1<? super Long, Unit> function1 = null;
        Function0<Unit> function02 = null;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            function0 = null;
        }
        function0.invoke();
        this.a.g = false;
        if (seekBar.getProgress() != seekBar.getMax()) {
            Function1<? super Long, Unit> function12 = this.a.j;
            if (function12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                function1 = function12;
            }
            function1.invoke(Long.valueOf(m0VarB.i == null ? 0L : (long) (r0.longValue() * ((seekBar.getProgress() * 1.0f) / seekBar.getMax()))));
            return;
        }
        g1 g1Var = this.a;
        g1Var.c();
        Function0<Unit> function03 = g1Var.i;
        if (function03 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            function02 = function03;
        }
        function02.invoke();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        if (seekBar == null) {
            return;
        }
        Function0<Unit> function0 = this.a.k;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            function0 = null;
        }
        function0.invoke();
        this.a.g = true;
    }
}
