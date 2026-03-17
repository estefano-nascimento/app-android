package br.com.topaz.r0;

import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.securecall.SecureCallStructure;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o0.l;
import com.dynatrace.android.agent.Global;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a extends br.com.topaz.d1.a {
    private final g0 b;
    private final OFDException c;
    private final l d;
    private final PreferenceStorage e;
    private final u f;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            SecureCallStructure secureCallStructureZ = this.b.l().Z();
            if (secureCallStructureZ.g() && a(secureCallStructureZ) && secureCallStructureZ.f()) {
                List<String> listA = secureCallStructureZ.a();
                for (String str : secureCallStructureZ.c()) {
                    for (String str2 : listA) {
                        String strA = a(str2, str, secureCallStructureZ.e());
                        if (!this.b.b(str2, str)) {
                            a(strA, str2, str, 1, secureCallStructureZ.b());
                        }
                    }
                }
            }
        } catch (Exception e) {
            this.c.b(e, "259");
        }
    }

    boolean a(SecureCallStructure secureCallStructure) {
        return System.currentTimeMillis() > this.e.h0() + ((long) secureCallStructure.d());
    }

    /* JADX INFO: renamed from: br.com.topaz.r0.a$a, reason: collision with other inner class name */
    class C0131a implements l.a {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ String e;

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            if (bArr.length > 0) {
                a.this.b.a(bArr, this.a, this.b);
                a.this.e.p(System.currentTimeMillis());
            }
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
            a.this.e.p(System.currentTimeMillis());
        }

        @Override // br.com.topaz.o0.l.a
        public void a() {
            int i = this.c;
            int i2 = this.d;
            if (i < i2) {
                a.this.a(this.e, this.a, this.b, i + 1, i2);
            }
        }

        C0131a(String str, String str2, int i, int i2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = i;
            this.d = i2;
            this.e = str3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, String str3, int i, int i2) {
        try {
            this.d.a(str, new C0131a(str2, str3, i, i2, str));
        } catch (Exception e) {
            this.c.b(e, "259");
        }
    }

    private String a(String str, String str2, String str3) {
        String string;
        Object[] objArr = new Object[4];
        objArr[0] = str3;
        if (str.equals(this.f.a(217))) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(Global.UNDERSCORE);
            string = sb.toString();
        }
        objArr[1] = string;
        objArr[2] = str2;
        objArr[3] = this.f.a(218);
        return String.format("%ssca_%s%s%s", objArr);
    }

    public a(br.com.topaz.x.a aVar, g0 g0Var, PreferenceStorage preferenceStorage, OFDException oFDException, l lVar, u uVar) {
        super(aVar);
        this.b = g0Var;
        this.e = preferenceStorage;
        this.c = oFDException;
        this.d = lVar;
        this.f = uVar;
    }
}
