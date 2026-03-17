package com.appsamurai.storyly.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends Handler {
    public final /* synthetic */ q a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, Looper looper) {
        super(looper);
        this.a = qVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "");
        q qVar = this.a;
        synchronized (qVar) {
            if (!qVar.i) {
                long jElapsedRealtime = qVar.f - SystemClock.elapsedRealtime();
                if (jElapsedRealtime <= 0) {
                    Function0<Unit> function0 = qVar.e;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else if (jElapsedRealtime < qVar.c) {
                    sendMessageDelayed(obtainMessage(1), jElapsedRealtime);
                } else {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    Function1<? super Long, Unit> function1 = qVar.d;
                    if (function1 != null) {
                        function1.invoke(Long.valueOf(qVar.b - jElapsedRealtime));
                    }
                    long jElapsedRealtime3 = jElapsedRealtime2 - SystemClock.elapsedRealtime();
                    long j = qVar.c;
                    while (true) {
                        jElapsedRealtime3 += j;
                        if (jElapsedRealtime3 >= 0) {
                            break;
                        } else {
                            j = qVar.c;
                        }
                    }
                    if (!qVar.h) {
                        sendMessageDelayed(obtainMessage(1), jElapsedRealtime3);
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
