package org.slf4j.impl;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes5.dex */
class OutputChoice {
    final OutputChoiceType FlutterError;
    final PrintStream IsEnabledMessage;

    enum OutputChoiceType {
        SYS_OUT,
        CACHED_SYS_OUT,
        SYS_ERR,
        CACHED_SYS_ERR,
        FILE
    }

    OutputChoice(OutputChoiceType outputChoiceType) {
        if (outputChoiceType == OutputChoiceType.FILE) {
            throw new IllegalArgumentException();
        }
        this.FlutterError = outputChoiceType;
        if (outputChoiceType == OutputChoiceType.CACHED_SYS_OUT) {
            this.IsEnabledMessage = System.out;
        } else if (outputChoiceType == OutputChoiceType.CACHED_SYS_ERR) {
            this.IsEnabledMessage = System.err;
        } else {
            this.IsEnabledMessage = null;
        }
    }

    OutputChoice(PrintStream printStream) {
        this.FlutterError = OutputChoiceType.FILE;
        this.IsEnabledMessage = printStream;
    }

    /* JADX INFO: renamed from: org.slf4j.impl.OutputChoice$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtils;

        static {
            int[] iArr = new int[OutputChoiceType.values().length];
            ColorUtils = iArr;
            try {
                iArr[OutputChoiceType.SYS_OUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtils[OutputChoiceType.SYS_ERR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtils[OutputChoiceType.CACHED_SYS_ERR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtils[OutputChoiceType.CACHED_SYS_OUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ColorUtils[OutputChoiceType.FILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    final PrintStream FlutterError() {
        int i = AnonymousClass1.ColorUtils[this.FlutterError.ordinal()];
        if (i == 1) {
            return System.out;
        }
        if (i == 2) {
            return System.err;
        }
        if (i == 3 || i == 4 || i == 5) {
            return this.IsEnabledMessage;
        }
        throw new IllegalArgumentException();
    }
}
