package com.facetec.sdk;

import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes4.dex */
final class gq extends fd<Date> {
    static final fb d = new fb() { // from class: com.facetec.sdk.gq.3
        @Override // com.facetec.sdk.fb
        public final <T> fd<T> d(eo eoVar, gw<T> gwVar) {
            if (gwVar.a() == Date.class) {
                return new gq((byte) 0);
            }
            return null;
        }
    };
    private final DateFormat a;

    /* synthetic */ gq(byte b) {
        this();
    }

    @Override // com.facetec.sdk.fd
    public final /* synthetic */ void a(gu guVar, Date date) throws IOException {
        String str;
        Date date2 = date;
        if (date2 == null) {
            guVar.g();
            return;
        }
        synchronized (this) {
            str = this.a.format((java.util.Date) date2);
        }
        guVar.d(str);
    }

    private gq() {
        this.a = new SimpleDateFormat("MMM d, yyyy");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facetec.sdk.fd
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Date b(gt gtVar) throws Throwable {
        java.util.Date date;
        if (gtVar.f() == gs.NULL) {
            gtVar.k();
            return null;
        }
        String strG = gtVar.g();
        try {
            synchronized (this) {
                date = this.a.parse(strG);
            }
            return new Date(date.getTime());
        } catch (ParseException e) {
            StringBuilder sb = new StringBuilder("Failed parsing '");
            sb.append(strG);
            sb.append("' as SQL Date; at path ");
            sb.append(gtVar.s());
            throw new ev(sb.toString(), e);
        }
    }
}
