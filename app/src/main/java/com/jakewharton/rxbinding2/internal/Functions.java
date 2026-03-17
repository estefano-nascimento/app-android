package com.jakewharton.rxbinding2.internal;

import io.reactivex.functions.Predicate;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes10.dex */
public final class Functions {
    public static final Predicate<Object> ColorUtilsCompanion;
    public static final Callable<Boolean> FlutterError;
    private static final Always IsEnabledMessage;

    static {
        Always always = new Always(Boolean.TRUE);
        IsEnabledMessage = always;
        FlutterError = always;
        ColorUtilsCompanion = always;
    }

    static final class Always implements Callable<Boolean>, Predicate<Object> {
        private final Boolean ColorUtilsCompanion;

        Always(Boolean bool) {
            this.ColorUtilsCompanion = bool;
        }

        @Override // io.reactivex.functions.Predicate
        public final boolean test(Object obj) {
            return this.ColorUtilsCompanion.booleanValue();
        }

        @Override // java.util.concurrent.Callable
        public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
            return this.ColorUtilsCompanion;
        }
    }

    private Functions() {
        throw new AssertionError("No instances.");
    }
}
