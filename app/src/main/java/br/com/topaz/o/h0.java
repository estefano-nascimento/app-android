package br.com.topaz.o;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import com.dynatrace.android.agent.AdkSettings;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.tencent.youtu.sdkkitframework.common.WeJson;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class h0 implements PreferenceStorage {
    private final SharedPreferences a;
    private final MidCrypt b;
    private final br.com.topaz.i1.b c;
    private final br.com.topaz.f1.i d;
    private final OFDException e;

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void z(long j) {
        c("ofd_rtg_cap", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public br.com.topaz.i.a z() {
        return new br.com.topaz.i.a().a(b("a_s", ""));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void y(long j) {
        c("cell_info_last_requested_update_timestamp", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public br.com.topaz.e0.l y() {
        return new br.com.topaz.e0.l().a(b("n_v_u_d", ""));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void x(long j) {
        try {
            c("f_g_d", Long.toString(j));
        } catch (Exception unused) {
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long x() {
        return Long.parseLong(b("ofd_frd_ttct", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void w(long j) {
        c("ofd_frd_dtct", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long w() {
        return Long.parseLong(b("ofd_rtg_dxfl", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void v(long j) {
        c("ofd_ts_id", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long v() {
        return Long.parseLong(b("ofd_rtg_ltct", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    public LinkedList<z> u0() {
        try {
            LinkedList<z> linkedList = new LinkedList<>();
            JSONArray jSONArray = new JSONObject(b("ofd_hb_cached_notification_list", "")).getJSONArray("n_list");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                z zVar = new z();
                zVar.a(jSONObject.getString(Constants.KEY));
                zVar.a(jSONObject.getLong("time"));
                linkedList.add(zVar);
            }
            return linkedList;
        } catch (JsonParseException | JSONException e) {
            this.e.b(e, "166");
            return new LinkedList<>();
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void u(long j) {
        c("token_time_confirm_called", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long u() {
        return Long.parseLong(b("ofd_frd_dtct", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void t(long j) {
        c("ofd_rtg_ltct", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long t() {
        return a("n_a_c_s", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public br.com.topaz.heartbeat.nestedvirtualization.a s0() {
        try {
            return new br.com.topaz.heartbeat.nestedvirtualization.a(b("e_c_d_r", ""));
        } catch (Exception unused) {
            return new br.com.topaz.heartbeat.nestedvirtualization.a();
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void s(long j) {
        c("ofd_frd_ltct", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long s() {
        return Long.parseLong(b("token_time_confirm_called", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long r0() {
        return Long.parseLong(b("token_time_diff", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void r(long j) {
        c("p_d_t", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long r() {
        return Long.parseLong(b("ofd_rtg_islfs", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public String q0() {
        return b("ofd_hb_event_timestamp", AdkSettings.PLATFORM_TYPE_MOBILE);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void q(long j) {
        c("ofd_rtg_caz", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void q() {
        try {
            j("p_d_d");
        } catch (Exception unused) {
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long p0() {
        return a("c_b_a_t", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void p(long j) {
        c("s_c_d_d", Long.toString(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long p() {
        return Long.valueOf(b("ofd_ts_id", AdkSettings.PLATFORM_TYPE_MOBILE)).longValue();
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public br.com.topaz.i.b0 o0() {
        return new br.com.topaz.i.b0().a(b("v_c_c", ""));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void o(long j) {
        c("ofd_rtg_islfs", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long o() {
        return Long.parseLong(b("ofd_rtg_ddp", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public w n0() {
        w wVar = new w();
        wVar.d(a("last_manual_update_timestamp", 0L));
        wVar.c(a("last_manual_scanapps_timestamp", 0L));
        wVar.a(a("last_manual_clientevent_timestamp", 0L));
        wVar.b(a("last_manual_event_timestamp", 0L));
        return wVar;
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void n(long j) {
        c("ofd_rtg_dmmomp", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public String n() {
        return b("s_c_l", DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long m0() {
        return a("a_s_a_t", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public boolean m() {
        return Boolean.parseBoolean(b("b_a_o", "true"));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void m(long j) {
        c("ofd_rtg_ddp", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long l0() {
        return a("c_b_a_c_s", 0L);
    }

    protected boolean l(String str) {
        return this.a.contains(str);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void l(long j) {
        c("n_a_c_s", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public br.com.topaz.e0.a l() {
        return new br.com.topaz.e0.a().a(b("n_v_p_d", ""));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public br.com.topaz.g.a k0() {
        try {
            return br.com.topaz.g.a.a(b("ofd_hb_cached_biometric_key_timestamps", WeJson.EMPTY_ARR));
        } catch (Exception e) {
            this.e.b(e, "171");
            return new br.com.topaz.g.a();
        }
    }

    protected byte[] k(String str) {
        try {
            return this.b.a(str, t0());
        } catch (Exception e) {
            this.e.b(e, "228");
            return new byte[0];
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void k(long j) {
        c("ofd_hb_time_sync_last_time_saved", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void k() {
        try {
            j("ofd_c_h_c_d");
        } catch (Exception e) {
            this.e.b(e, "244");
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public boolean j0() {
        return Boolean.parseBoolean(b("c_b_a_o", "true"));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void j(long j) {
        c("ofd_l_pi_c_e_t", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public br.com.topaz.e0.g j() {
        return new br.com.topaz.e0.g().a(b("n_v_g_a_c_t", ""));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long i0() {
        return Long.parseLong(b("ofd_frd_ltct", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void i(String str) {
        c("a_p_n_h", str);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void i(long j) {
        c("ofd_frd_ttct", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long i() {
        return a("ofd_l_s_t", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long h0() {
        try {
            return Long.parseLong(b("s_c_d_d", AdkSettings.PLATFORM_TYPE_MOBILE));
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void h(String str) {
        c("ofd_hb_random_id", str);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void h(long j) {
        c("a_s_a_c_s", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long h() {
        return Long.parseLong(b("ofd_hb_time_sync_last_time_saved", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public String g0() {
        return b("a_p_n_h", "");
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void g(boolean z) {
        if (j0() != z) {
            c("c_b_a_o", String.valueOf(z));
            c("c_b_a_t", String.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void g(String str) {
        c("ofd_hb_client_id", str);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void g(long j) {
        c("c_p_n_s_t", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long g() {
        return a("a_p_n_s_t", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public String f0() {
        return b("ofd_last_heartbeat_version_info", "");
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void f(boolean z) {
        if (A() != z) {
            c("a_s_a_o", String.valueOf(z));
            c("a_s_a_t", String.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void f(String str) {
        c("c_p_n_h", str);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void f(long j) {
        c("a_p_n_s_t", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public String f() {
        return b("ofd_last_application_version_info", "");
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long e0() {
        return a("p_l_s_t", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public boolean e() {
        return Boolean.parseBoolean(b("n_a_o", "true"));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void e(boolean z) {
        if (e() != z) {
            c("n_a_o", String.valueOf(z));
            c("n_a_t", String.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void e(long j) {
        StringBuilder sb = new StringBuilder("");
        sb.append(j);
        c("ofd_last_config_update_attempt", sb.toString());
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public String e(String str) {
        return b(str, "");
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long d0() {
        return a("n_a_t", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public boolean d() {
        return Boolean.parseBoolean(b("s_c_u_i", "true"));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void d(boolean z) {
        if (d() != z) {
            c("s_c_u_i", String.valueOf(z));
            c("u_i_t", String.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void d(String str) {
        c("s_c_l", str);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void d(long j) {
        c("token_time_diff", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long c0() {
        return Long.parseLong(b("cell_info_last_requested_update_timestamp", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void c(boolean z) {
        c("s_c_u_p_o", String.valueOf(z));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void c(String str) {
        c("ofd_last_heartbeat_version_info", str);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void c(long j) {
        c("ofd_rtg_dxfl", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long c() {
        return a("ofd_l_pi_c_e_t", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long b0() {
        return a("ofd_last_config_update_attempt", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void b(boolean z) {
        c("l_m_p", String.valueOf(z));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void b(List<br.com.topaz.b.b> list) {
        try {
            c("ofd_a_a_c", new Gson().toJson(list));
        } catch (Exception e) {
            this.e.b(e, "215");
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void b(String str) {
        c("ofd_last_application_version_info", str);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void b(long j) {
        c("ofd_frd_mtct", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public HashMap<String, br.com.topaz.j0.a> b() {
        try {
            return ((br.com.topaz.j0.d) new Gson().fromJson(b("ofd_pi_c_c", ""), br.com.topaz.j0.d.class)).b();
        } catch (Exception e) {
            this.e.b(e, "189");
            return new HashMap<>();
        }
    }

    public String b(String str, String str2) {
        try {
            String strEncodeToString = Base64.encodeToString(k(str), 2);
            if (l(str)) {
                String string = this.a.getString(str, str2);
                m(str);
                c(str, string);
                return string;
            }
            if (!l(strEncodeToString)) {
                return str2;
            }
            String strA = a(Base64.decode(this.a.getString(strEncodeToString, str2), 2));
            return strA.isEmpty() ? str2 : strA;
        } catch (Exception e) {
            this.e.b(e, "226");
            return str2;
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public z b(y yVar) {
        String strA = a(new String[]{yVar.d(), yVar.b()});
        for (z zVar : u0()) {
            if (zVar.a().equals(strA)) {
                return zVar;
            }
        }
        return null;
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long a0() {
        return Long.parseLong(b("ofd_frd_mtct", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(boolean z) {
        if (m() != z) {
            c("b_a_o", String.valueOf(z));
            c("b_a_t", String.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(List<Integer> list) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("cron_ids", jSONArray);
            c("ofd_hb_cron_ids_cache", jSONObject.toString());
        } catch (JSONException e) {
            this.e.b(e, "167");
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(HashMap<String, br.com.topaz.j0.a> map) {
        try {
            Gson gson = new Gson();
            br.com.topaz.j0.d dVar = new br.com.topaz.j0.d();
            dVar.b(map);
            c("ofd_pi_c_c", gson.toJson(dVar));
        } catch (Exception e) {
            this.e.b(e, "188");
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(String str, String str2) {
        c(str, str2);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(String str) {
        c("ofd_hb_event_timestamp", str);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(y yVar) {
        try {
            LinkedList<z> linkedListU0 = u0();
            z zVar = new z();
            zVar.a(a(new String[]{yVar.d(), yVar.b()}));
            zVar.a(yVar.c());
            linkedListU0.addFirst(zVar);
            while (linkedListU0.size() > 50) {
                linkedListU0.removeLast();
            }
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (z zVar2 : linkedListU0) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Constants.KEY, zVar2.a());
                jSONObject2.put("time", zVar2.b());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("n_list", jSONArray);
            c("ofd_hb_cached_notification_list", jSONObject.toString());
        } catch (JSONException e) {
            this.e.b(e, "165");
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(w wVar) {
        StringBuilder sb = new StringBuilder("");
        sb.append(wVar.d());
        c("last_manual_update_timestamp", sb.toString());
        StringBuilder sb2 = new StringBuilder("");
        sb2.append(wVar.c());
        c("last_manual_scanapps_timestamp", sb2.toString());
        StringBuilder sb3 = new StringBuilder("");
        sb3.append(wVar.a());
        c("last_manual_clientevent_timestamp", sb3.toString());
        StringBuilder sb4 = new StringBuilder("");
        sb4.append(wVar.b());
        c("last_manual_event_timestamp", sb4.toString());
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(br.com.topaz.m0.a aVar) {
        try {
            c("p_d_d", new Gson().toJson(aVar));
        } catch (Exception unused) {
        }
    }

    public void a(br.com.topaz.i.l lVar) {
        try {
            c("ofd_c_h_c_d", br.com.topaz.f1.l.a(lVar));
        } catch (Exception e) {
            this.e.b(e, "242");
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(br.com.topaz.i.b0 b0Var) {
        try {
            c("v_c_c", b0Var.c());
        } catch (Exception unused) {
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(br.com.topaz.i.a aVar) {
        try {
            c("a_s", aVar.m());
        } catch (Exception unused) {
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(br.com.topaz.heartbeat.nestedvirtualization.a aVar) {
        try {
            c("e_c_d_r", aVar.toString());
        } catch (Exception unused) {
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(br.com.topaz.g.a aVar) {
        try {
            c("ofd_hb_cached_biometric_key_timestamps", aVar.b());
        } catch (Exception e) {
            this.e.b(e, "170");
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(br.com.topaz.e0.l lVar) {
        try {
            c("n_v_u_d", lVar.c());
        } catch (Exception unused) {
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(br.com.topaz.e0.g gVar) {
        try {
            c("n_v_g_a_c_t", gVar.c());
        } catch (Exception unused) {
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(br.com.topaz.e0.a aVar) {
        try {
            c("n_v_p_d", aVar.c());
        } catch (Exception unused) {
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void a(long j) {
        c("ofd_e_d_d", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long a() {
        return a("u_i_t", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public List<Integer> Z() {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(b("ofd_hb_cron_ids_cache", "")).getJSONArray("cron_ids");
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(Integer.valueOf(jSONArray.getInt(i)));
            }
        } catch (JsonParseException | JSONException e) {
            this.e.b(e, "168");
        }
        return arrayList;
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long Y() {
        return a("ofd_last_config_update_succeed", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long X() {
        try {
            return Long.parseLong(b("f_g_d", AdkSettings.PLATFORM_TYPE_MOBILE));
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long W() {
        return a("b_a_c_s", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long V() {
        return a("b_a_t", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public boolean U() {
        return Boolean.parseBoolean(b("s_c_u_p_o", "false"));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public String T() {
        return b("ofd_hb_random_id", "");
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long S() {
        return Long.parseLong(b("ofd_rtg_dbbf", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public br.com.topaz.h0.a R() {
        try {
            return (br.com.topaz.h0.a) new Gson().fromJson(b("ofd_c_h_c_d", ""), br.com.topaz.h0.a.class);
        } catch (Exception e) {
            this.e.b(e, "243");
            return null;
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long Q() {
        return a("last_error_handler_send_timestamp", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long P() {
        return a("ofd_e_d_d", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void O() {
        j("a_s");
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long N() {
        return Long.parseLong(b("ofd_rtg_caz", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long M() {
        return a("a_s_a_c_s", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long L() {
        return a("u_i_c_s", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public br.com.topaz.m0.a K() {
        try {
            return (br.com.topaz.m0.a) new Gson().fromJson(b("p_d_d", ""), br.com.topaz.m0.a.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long J() {
        return a("p_d_t", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long I() {
        return a("c_p_n_s_t", 0L);
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public String H() {
        return b("ofd_hb_client_id", "");
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void G(long j) {
        c("c_b_a_c_s", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public String G() {
        return b("c_p_n_h", "");
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void F(long j) {
        c("ofd_rtg_dbbf", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long F() {
        return Long.parseLong(b("ofd_rtg_dmmomp", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void E(long j) {
        c("b_a_c_s", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public List<br.com.topaz.b.b> E() {
        try {
            return new ArrayList(Arrays.asList((br.com.topaz.b.b[]) new Gson().fromJson(b("ofd_a_a_c", ""), br.com.topaz.b.b[].class)));
        } catch (Exception e) {
            this.e.b(e, "216");
            return new ArrayList();
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void D(long j) {
        c("u_i_c_s", String.valueOf(j));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public br.com.topaz.i.l D() {
        try {
            return (br.com.topaz.i.l) new Gson().fromJson(b("ofd_c_h_c_d", ""), br.com.topaz.i.l.class);
        } catch (Exception e) {
            this.e.b(e, "243");
            return null;
        }
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void C(long j) {
        StringBuilder sb = new StringBuilder("");
        sb.append(j);
        c("ofd_last_config_update_succeed", sb.toString());
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public long C() {
        return Long.parseLong(b("ofd_rtg_cap", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public boolean B() {
        return Boolean.parseBoolean(b("l_m_p", "false"));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void B(long j) {
        StringBuilder sb = new StringBuilder("");
        sb.append(j);
        c("last_error_handler_send_timestamp", sb.toString());
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public boolean A() {
        return Boolean.parseBoolean(b("a_s_a_o", "true"));
    }

    @Override // br.com.topaz.heartbeat.data.PreferenceStorage
    public void A(long j) {
        c("ofd_l_s_t", String.valueOf(j));
    }

    private String t0() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.d());
        sb.append(this.c.c());
        return sb.toString();
    }

    private void m(String str) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    private void j(String str) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.remove(Base64.encodeToString(k(str), 2));
        editorEdit.apply();
    }

    private void c(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            String strEncodeToString = Base64.encodeToString(k(str), 2);
            String strEncodeToString2 = Base64.encodeToString(k(str2), 2);
            SharedPreferences.Editor editorEdit = this.a.edit();
            editorEdit.putString(strEncodeToString, strEncodeToString2);
            editorEdit.apply();
        } catch (Exception e) {
            this.e.b(e, "227");
        }
    }

    private String a(String[] strArr) {
        return this.d.b(Arrays.toString(strArr).getBytes());
    }

    private String a(byte[] bArr) {
        try {
            return new String(this.b.c(bArr, t0()));
        } catch (Exception e) {
            this.e.b(e, "229");
            return "";
        }
    }

    private long a(String str, long j) {
        try {
            StringBuilder sb = new StringBuilder("");
            sb.append(j);
            return Long.parseLong(b(str, sb.toString()));
        } catch (Exception e) {
            this.e.b(e, "169");
            return j;
        }
    }

    public h0(Context context, MidCrypt midCrypt, br.com.topaz.i1.b bVar, br.com.topaz.f1.i iVar, OFDException oFDException) {
        this.b = midCrypt;
        this.c = bVar;
        this.d = iVar;
        this.a = context.getSharedPreferences("ofd_hb", 0);
        this.e = oFDException;
    }
}
