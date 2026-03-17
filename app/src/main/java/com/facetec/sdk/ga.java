package com.facetec.sdk;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ga<T extends Date> extends fd<T> {
    private final c<T> b;
    private final List<DateFormat> d;

    /* synthetic */ ga(c cVar, int i, int i2, byte b) {
        this(cVar, i, i2);
    }

    /* synthetic */ ga(c cVar, String str, byte b) {
        this(cVar, str);
    }

    @Override // com.facetec.sdk.fd
    public final /* synthetic */ void a(gu guVar, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            guVar.g();
            return;
        }
        DateFormat dateFormat = this.d.get(0);
        synchronized (this.d) {
            str = dateFormat.format(date);
        }
        guVar.d(str);
    }

    public static abstract class c<T extends Date> {
        public static final c<Date> a = new c<Date>(Date.class) { // from class: com.facetec.sdk.ga.c.1
            @Override // com.facetec.sdk.ga.c
            protected final Date b(Date date) {
                return date;
            }
        };
        private final Class<T> c;

        protected abstract T b(Date date);

        public c(Class<T> cls) {
            this.c = cls;
        }

        private final fb b(ga<T> gaVar) {
            return gj.d(this.c, gaVar);
        }

        public final fb b(String str) {
            return b(new ga<>((c) this, str, (byte) 0));
        }

        public final fb b(int i, int i2) {
            return b(new ga<>(this, i, i2, (byte) 0));
        }
    }

    private ga(c<T> cVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (c) Objects.requireNonNull(cVar);
        arrayList.add(new SimpleDateFormat(str, Locale.US));
        if (Locale.getDefault().equals(Locale.US)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    private ga(c<T> cVar, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (c) Objects.requireNonNull(cVar);
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (fj.c()) {
            arrayList.add(fq.b(i, i2));
        }
    }

    private Date a(gt gtVar) throws Throwable {
        String strG = gtVar.g();
        synchronized (this.d) {
            Iterator<DateFormat> it = this.d.iterator();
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

    public final String toString() {
        DateFormat dateFormat = this.d.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            StringBuilder sb = new StringBuilder("DefaultDateTypeAdapter(");
            sb.append(((SimpleDateFormat) dateFormat).toPattern());
            sb.append(')');
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("DefaultDateTypeAdapter(");
        sb2.append(dateFormat.getClass().getSimpleName());
        sb2.append(')');
        return sb2.toString();
    }

    @Override // com.facetec.sdk.fd
    public final /* synthetic */ Object b(gt gtVar) throws Throwable {
        if (gtVar.f() == gs.NULL) {
            gtVar.k();
            return null;
        }
        return this.b.b(a(gtVar));
    }
}
