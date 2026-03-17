package com.facetec.sdk;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class gc extends fd<Date> {
    public static final fb c = new fb() { // from class: com.facetec.sdk.gc.2
        @Override // com.facetec.sdk.fb
        public final <T> fd<T> d(eo eoVar, gw<T> gwVar) {
            if (gwVar.a() == Date.class) {
                return new gc();
            }
            return null;
        }
    };
    private final List<DateFormat> b;

    @Override // com.facetec.sdk.fd
    public final /* synthetic */ void a(gu guVar, Date date) throws IOException {
        String str;
        Date date2 = date;
        if (date2 == null) {
            guVar.g();
            return;
        }
        DateFormat dateFormat = this.b.get(0);
        synchronized (this.b) {
            str = dateFormat.format(date2);
        }
        guVar.d(str);
    }

    public gc() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (fj.c()) {
            arrayList.add(fq.b(2, 2));
        }
    }

    private Date e(gt gtVar) throws Throwable {
        String strG = gtVar.g();
        synchronized (this.b) {
            Iterator<DateFormat> it = this.b.iterator();
            while (it.hasNext()) {
                try {
                    return it.next().parse(strG);
                } catch (ParseException unused) {
                }
            }
            try {
                return gm.c(strG, new ParsePosition(0));
            } catch (ParseException e) {
                StringBuilder sb = new StringBuilder("Failed parsing '");
                sb.append(strG);
                sb.append("' as Date; at path ");
                sb.append(gtVar.s());
                throw new ev(sb.toString(), e);
            }
        }
    }

    @Override // com.facetec.sdk.fd
    public final /* synthetic */ Date b(gt gtVar) throws IOException {
        if (gtVar.f() == gs.NULL) {
            gtVar.k();
            return null;
        }
        return e(gtVar);
    }
}
