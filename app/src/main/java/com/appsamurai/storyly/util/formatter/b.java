package com.appsamurai.storyly.util.formatter;

/* JADX INFO: loaded from: classes4.dex */
public enum b {
    DAY("{DD}"),
    HOUR("{HH}"),
    MINUTE("{MM}"),
    SECOND("{SS}"),
    HOUR_MINUTE_SECOND("{HH:MM:SS}"),
    HOUR_MINUTE("{HH:MM}"),
    MINUTE_SECOND("{MM:SS}");

    public final String a;

    b(String str) {
        this.a = str;
    }
}
