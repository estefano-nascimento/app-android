package com.qualtrics.digital;

/* JADX INFO: loaded from: classes5.dex */
abstract class B {
    static QualtricsLogLevel a = QualtricsLogLevel.NONE;

    static void a(String str) {
    }

    static void a(String str, Throwable th) {
    }

    static void a(Throwable th) {
    }

    static void b(String str) {
        QualtricsLogLevel qualtricsLogLevel = QualtricsLogLevel.INFO;
    }

    static void a(QualtricsLogLevel qualtricsLogLevel) {
        a = qualtricsLogLevel;
    }
}
