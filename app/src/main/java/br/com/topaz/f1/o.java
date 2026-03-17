package br.com.topaz.f1;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class o {
    private PreferenceStorage a;
    private OFDException b;

    public String a() {
        try {
            String strT = this.a.T();
            if (strT != null && !strT.isEmpty()) {
                return strT;
            }
            String string = UUID.randomUUID().toString();
            this.a.h(string);
            return string;
        } catch (Exception e) {
            this.b.b(e, "152");
            return "";
        }
    }

    public o(PreferenceStorage preferenceStorage, OFDException oFDException) {
        this.a = preferenceStorage;
        this.b = oFDException;
    }
}
