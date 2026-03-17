package com.facetec.sdk;

import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
final class go extends fd<Time> {
    static final fb d = new fb() { // from class: com.facetec.sdk.go.4
        public static int c;
        public static int e;

        @Override // com.facetec.sdk.fb
        public final <T> fd<T> d(eo eoVar, gw<T> gwVar) {
            if (gwVar.a() == Time.class) {
                return new go((byte) 0);
            }
            return null;
        }

        public static int c() {
            int i = e;
            e = i + 1;
            if (i % 7108395 != 0) {
                return c;
            }
            int iNextInt = new Random().nextInt(1838814749);
            c = iNextInt;
            return iNextInt;
        }
    };
    private final DateFormat e;

    /* synthetic */ go(byte b) {
        this();
    }

    @Override // com.facetec.sdk.fd
    public final /* synthetic */ void a(gu guVar, Time time) throws IOException {
        String str;
        Time time2 = time;
        if (time2 == null) {
            guVar.g();
            return;
        }
        synchronized (this) {
            str = this.e.format((Date) time2);
        }
        guVar.d(str);
    }

    private go() {
        this.e = new SimpleDateFormat("hh:mm:ss a");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facetec.sdk.fd
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Time b(gt gtVar) throws Throwable {
        Time time;
        if (gtVar.f() == gs.NULL) {
            gtVar.k();
            return null;
        }
        String strG = gtVar.g();
        try {
            synchronized (this) {
                time = new Time(this.e.parse(strG).getTime());
            }
            return time;
        } catch (ParseException e) {
            StringBuilder sb = new StringBuilder("Failed parsing '");
            sb.append(strG);
            sb.append("' as SQL Time; at path ");
            sb.append(gtVar.s());
            throw new ev(sb.toString(), e);
        }
    }
}
