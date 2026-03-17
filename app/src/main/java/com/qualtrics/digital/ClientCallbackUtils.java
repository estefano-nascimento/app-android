package com.qualtrics.digital;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ClientCallbackUtils {
    private static ClientCallbackUtils j;
    private static final Object k = new Object();
    private static final Object l = new Object();
    private IQualtricsInitializationCallback a;
    private IQualtricsProjectInitializationCallback b;
    private IQualtricsProjectEvaluationCallback c;
    private IQualtricsProjectEvaluationCallback d;
    private IQualtricsCallback e;
    private IQualtricsEmbeddedFeedbackDialogCloseListener f;
    private int g = 0;
    private int h = 0;
    private int i;

    void b(Map map) {
        b(0);
        IQualtricsProjectInitializationCallback iQualtricsProjectInitializationCallback = this.b;
        if (iQualtricsProjectInitializationCallback == null) {
            return;
        }
        iQualtricsProjectInitializationCallback.run(map);
        this.b = null;
    }

    void c() {
        synchronized (l) {
            b(this.g + 1);
        }
    }

    static ClientCallbackUtils d() {
        if (j == null) {
            j = new ClientCallbackUtils();
        }
        return j;
    }

    void a(InitializationResult initializationResult) {
        IQualtricsInitializationCallback iQualtricsInitializationCallback = this.a;
        if (iQualtricsInitializationCallback == null) {
            return;
        }
        iQualtricsInitializationCallback.run(initializationResult);
        this.a = null;
    }

    void d(Map map) {
        b();
        if (this.h == this.i) {
            a(map);
        }
    }

    void a(Map map, Map map2) {
        c();
        if (this.g == this.i) {
            b(map, map2);
        }
    }

    void b(Map map, Map map2) {
        if (map2.isEmpty()) {
            HashMap map3 = new HashMap();
            map3.put("Error", new InitializationResult(Boolean.FALSE, "Qualtrics: No Intercepts loaded, project initialization cancelled"));
            b(map3);
        } else {
            B.b("Initialization Successful");
            b(map);
        }
    }

    void c(Map map) {
        IQualtricsProjectEvaluationCallback iQualtricsProjectEvaluationCallback = this.c;
        if (iQualtricsProjectEvaluationCallback == null) {
            return;
        }
        iQualtricsProjectEvaluationCallback.run(map);
    }

    void a(TargetingResult targetingResult) {
        IQualtricsCallback iQualtricsCallback = this.e;
        if (iQualtricsCallback == null) {
            return;
        }
        iQualtricsCallback.run(targetingResult);
        this.e = null;
        this.c = null;
    }

    void a(Map map) {
        a(0);
        IQualtricsProjectEvaluationCallback iQualtricsProjectEvaluationCallback = this.d;
        if (iQualtricsProjectEvaluationCallback == null) {
            return;
        }
        iQualtricsProjectEvaluationCallback.run(map);
        this.d = null;
        this.c = null;
    }

    void b() {
        synchronized (k) {
            a(this.h + 1);
        }
    }

    void a() {
        IQualtricsEmbeddedFeedbackDialogCloseListener iQualtricsEmbeddedFeedbackDialogCloseListener = this.f;
        if (iQualtricsEmbeddedFeedbackDialogCloseListener != null) {
            iQualtricsEmbeddedFeedbackDialogCloseListener.run();
        }
        this.f = null;
    }

    void c(int i) {
        this.i = i;
    }

    void b(IQualtricsProjectEvaluationCallback iQualtricsProjectEvaluationCallback) {
        this.c = iQualtricsProjectEvaluationCallback;
    }

    void b(int i) {
        this.g = i;
    }

    void a(IQualtricsProjectInitializationCallback iQualtricsProjectInitializationCallback) {
        this.b = iQualtricsProjectInitializationCallback;
    }

    void a(IQualtricsProjectEvaluationCallback iQualtricsProjectEvaluationCallback) {
        this.d = iQualtricsProjectEvaluationCallback;
    }

    void a(IQualtricsInitializationCallback iQualtricsInitializationCallback) {
        this.a = iQualtricsInitializationCallback;
    }

    void a(IQualtricsEmbeddedFeedbackDialogCloseListener iQualtricsEmbeddedFeedbackDialogCloseListener) {
        this.f = iQualtricsEmbeddedFeedbackDialogCloseListener;
    }

    void a(IQualtricsCallback iQualtricsCallback) {
        this.e = iQualtricsCallback;
    }

    void a(int i) {
        this.h = i;
    }
}
