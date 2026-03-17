package br.com.topaz.i;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.i.w;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class f implements k {
    private final br.com.topaz.o.g0 a;
    private final br.com.topaz.n.b b;
    private final OFDException c;
    private final PreferenceStorage d;
    private final w e;

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.String c(java.lang.String r5) {
        /*
            r4 = this;
            r5.hashCode()
            r5.hashCode()
            int r0 = r5.hashCode()
            r1 = -8366367(0xffffffffff8056e1, float:NaN)
            r2 = 2
            r3 = 1
            if (r0 == r1) goto L30
            r1 = 2242516(0x2237d4, float:3.142434E-39)
            if (r0 == r1) goto L26
            r1 = 1925008274(0x72bd4b92, float:7.498755E30)
            if (r0 == r1) goto L1c
            goto L3a
        L1c:
            java.lang.String r0 = "RINGING"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L3a
            r5 = r2
            goto L3b
        L26:
            java.lang.String r0 = "IDLE"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L3a
            r5 = r3
            goto L3b
        L30:
            java.lang.String r0 = "OFF-HOOK"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L3a
            r5 = 0
            goto L3b
        L3a:
            r5 = -1
        L3b:
            if (r5 == 0) goto L4a
            if (r5 == r3) goto L47
            if (r5 == r2) goto L44
            java.lang.String r5 = ""
            goto L4c
        L44:
            java.lang.String r5 = android.telephony.TelephonyManager.EXTRA_STATE_RINGING
            goto L4c
        L47:
            java.lang.String r5 = android.telephony.TelephonyManager.EXTRA_STATE_IDLE
            goto L4c
        L4a:
            java.lang.String r5 = android.telephony.TelephonyManager.EXTRA_STATE_OFFHOOK
        L4c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.i.f.c(java.lang.String):java.lang.String");
    }

    u b() {
        try {
            return this.a.l().h();
        } catch (IOException | JSONException e) {
            this.c.b(e, "247");
            return new u();
        }
    }

    protected boolean a(String str) {
        return str.equals("android.intent.action.PHONE_STATE");
    }

    protected boolean a(l lVar, l lVar2) {
        return lVar.c().equals(lVar2.c()) && lVar.a().longValue() >= lVar2.a().longValue() && lVar.a().longValue() <= lVar2.d().longValue();
    }

    public void a(String str, String str2, String str3, long j) {
        try {
            u uVarB = b();
            if (a(str, str2, str3, j, uVarB)) {
                String strA = a(str3, uVarB.e());
                l lVarD = this.d.D();
                if (m.a(lVarD, uVarB) && strA.equals(a(lVarD.c(), uVarB.e()))) {
                    if (str2.equals(c("OFF-HOOK"))) {
                        lVarD.a(Long.valueOf(j));
                    } else if (str2.equals(c("IDLE"))) {
                        lVarD.b(Long.valueOf(j));
                        a(lVarD, uVarB);
                        this.d.k();
                    }
                }
            }
        } catch (Exception e) {
            this.c.b(e, "245");
        }
    }

    protected String a(String str, int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (char c : str.toCharArray()) {
            if (Character.isDigit(c) && i2 < i) {
                sb.append(c);
                i2++;
            }
        }
        return sb.toString();
    }

    protected n a(n nVar, int i) {
        Collections.sort(nVar, new Comparator() { // from class: br.com.topaz.i.f$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return f.b((l) obj, (l) obj2);
            }
        });
        n nVar2 = new n();
        l lVar = null;
        for (int i2 = 0; i2 != nVar.size(); i2++) {
            if (i2 > 0 && !a(lVar, nVar.get(i2))) {
                nVar2.add(lVar);
            }
            lVar = nVar.get(i2);
        }
        nVar2.add(lVar);
        return new n(nVar2.subList(0, Math.min(nVar2.size(), i)));
    }

    @Override // br.com.topaz.i.k
    public n a() {
        a((l) null, b());
        return c();
    }

    private n c() {
        try {
            byte[] bArrF = this.a.f("ofd_call_history_file");
            if (bArrF != null) {
                return (n) br.com.topaz.f1.l.a(this.b.a(bArrF), n.class);
            }
        } catch (Exception e) {
            this.c.b(e, "246");
        }
        return new n();
    }

    private boolean b(String str) {
        return str.equals(c("RINGING")) || str.equals(c("OFF-HOOK")) || str.equals(c("IDLE"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b(l lVar, l lVar2) {
        return Long.compare(lVar2.a().longValue(), lVar.a().longValue());
    }

    private boolean a(String str, String str2, String str3, long j, u uVar) {
        return str != null && str3 != null && str2 != null && j > 0 && b(str2) && a(str) && uVar.D();
    }

    private void a(n nVar) {
        try {
            this.a.b("ofd_call_history_file", this.b.a(br.com.topaz.f1.l.a(nVar)));
        } catch (Exception e) {
            this.c.b(e, "248");
        }
    }

    private void a(l lVar, u uVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jC = uVar.c();
        HashMap map = new HashMap();
        boolean[] zArr = {false};
        for (l lVar2 : c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(lVar2.c());
            sb.append(lVar2.a().longValue() / 1000);
            map.put(sb.toString(), lVar2);
        }
        this.e.a(new a(jCurrentTimeMillis - jC, map, uVar, zArr));
        n nVar = new n(map.values());
        if (lVar != null) {
            nVar.add(0, lVar);
            zArr[0] = true;
        }
        if (zArr[0]) {
            a(a(nVar, uVar.f()));
        }
    }

    class a extends w.a {
        final /* synthetic */ long a;
        final /* synthetic */ HashMap b;
        final /* synthetic */ u c;
        final /* synthetic */ boolean[] d;

        @Override // br.com.topaz.i.w.a
        boolean a(String str, long j, long j2, long j3) {
            try {
            } catch (Exception e) {
                f.this.c.b(e, "250");
            }
            if (j >= this.a && this.b.size() < this.c.b()) {
                l lVar = new l();
                lVar.a(f.this.a(str, this.c.e()));
                lVar.a(Long.valueOf(j));
                lVar.b(Long.valueOf((j2 * 1000) + j));
                lVar.a(j3 == 1 ? 1 : 2);
                StringBuilder sb = new StringBuilder();
                sb.append(lVar.c());
                sb.append((lVar.a().longValue() % 5000) / 1000);
                String string = sb.toString();
                boolean[] zArr = this.d;
                zArr[0] = zArr[0] | (!this.b.containsKey(string));
                this.b.put(string, lVar);
                return true;
            }
            return false;
        }

        a(long j, HashMap map, u uVar, boolean[] zArr) {
            this.a = j;
            this.b = map;
            this.c = uVar;
            this.d = zArr;
        }
    }

    public f(br.com.topaz.o.g0 g0Var, br.com.topaz.n.b bVar, OFDException oFDException, PreferenceStorage preferenceStorage, w wVar) {
        this.a = g0Var;
        this.b = bVar;
        this.c = oFDException;
        this.d = preferenceStorage;
        this.e = wVar;
    }
}
