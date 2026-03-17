package com.qualtrics.digital;

import com.dynatrace.android.agent.Global;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes10.dex */
class G extends m {
    private String d;
    private String e;

    G(String str, String str2, String str3, String str4, String str5) {
        super(str, str2, str3);
        this.d = str4;
        this.e = str5;
    }

    @Override // com.qualtrics.digital.p
    public boolean evaluate() {
        try {
            String[] strArrSplit = this.d.split(Global.COLON);
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(11, Integer.parseInt(strArrSplit[0]));
            calendar2.set(12, Integer.parseInt(strArrSplit[1]));
            String str = this.e;
            if (str != null) {
                calendar2.setTimeZone(TimeZone.getTimeZone(str));
            }
            long timeInMillis = calendar2.getTimeInMillis() - calendar.getTimeInMillis();
            if (a().equalsIgnoreCase("isbefore")) {
                return timeInMillis > 1000;
            }
            if (a().equalsIgnoreCase("isafter")) {
                return timeInMillis < -1000;
            }
            a();
        } catch (NumberFormatException unused) {
        }
        return false;
    }
}
