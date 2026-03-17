package org.slf4j.helpers;

/* JADX INFO: loaded from: classes5.dex */
public class FormattingTuple {
    public static FormattingTuple IsEnabledMessage = new FormattingTuple(null);
    public Throwable ColorUtils;
    public String ColorUtilsCompanion;
    private Object[] FlutterError;

    public FormattingTuple(String str) {
        this(str, null, null);
    }

    public FormattingTuple(String str, Object[] objArr, Throwable th) {
        this.ColorUtilsCompanion = str;
        this.ColorUtils = th;
        this.FlutterError = objArr;
    }
}
