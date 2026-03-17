package br.com.topaz.m;

import br.com.topaz.f1.e;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class c extends br.com.topaz.d1.a {
    private b b;
    private PreferenceStorage c;
    private OFDException d;
    private e e;
    private g0 f;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            List<String> listB = this.f.l().l().b();
            this.b.a(this.c.Z());
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < listB.size(); i++) {
                try {
                    Calendar calendarA = this.e.a(listB.get(i));
                    if (this.e.a(calendarA)) {
                        calendarA.add(5, 1);
                    }
                    this.b.a(calendarA, i);
                    arrayList.add(Integer.valueOf(i));
                } catch (ParseException e) {
                    this.d.b(e, "022");
                }
            }
            this.c.a(arrayList);
        } catch (IOException | JSONException e2) {
            this.d.b(e2, "020");
        }
    }

    public c(br.com.topaz.x.a aVar, b bVar, g0 g0Var, PreferenceStorage preferenceStorage, OFDException oFDException, e eVar) {
        super(aVar);
        this.b = bVar;
        this.c = preferenceStorage;
        this.d = oFDException;
        this.e = eVar;
        this.f = g0Var;
    }
}
