package com.qualtrics.digital;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.qualtrics.digital.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes10.dex */
class C0377f extends m {
    private String d;
    private String e;
    private final String f;

    C0377f(String str, String str2, String str3, String str4, String str5) {
        super(str, str2, str3);
        this.f = "EEE";
        this.d = str4;
        this.e = str5;
    }

    @Override // com.qualtrics.digital.p
    public boolean evaluate() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE");
        Calendar calendar = Calendar.getInstance();
        String str = this.e;
        if (str != null) {
            calendar.setTimeZone(TimeZone.getTimeZone(str));
            calendar.setTime(new Date());
        }
        boolean zEquals = simpleDateFormat.format(calendar.getTime()).equals(this.d);
        if (a().equalsIgnoreCase("is")) {
            return zEquals;
        }
        if (a().equalsIgnoreCase("isnot")) {
            return !zEquals;
        }
        a();
        return false;
    }
}
