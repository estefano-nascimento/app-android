package com.qualtrics.digital;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: renamed from: com.qualtrics.digital.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes10.dex */
class C0382k {
    final String b;
    final String c;
    final String d;
    final Map e;
    final String f;
    final SDKUtils g;
    final boolean h;
    final D i;
    private final Properties j;
    HeadlessStartResponse k;
    Map a = new HashMap();
    Map l = new HashMap();

    /* JADX INFO: renamed from: com.qualtrics.digital.k$a */
    class a implements Callback {
        a() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            StringBuilder sb = new StringBuilder("Qualtrics: Error starting survey session: ");
            sb.append(th.getMessage());
            B.a(sb.toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            try {
                C0382k.this.k = (HeadlessStartResponse) new Gson().fromJson((JsonElement) response.body, HeadlessStartResponse.class);
                StringBuilder sb = new StringBuilder("Qualtrics: Survey SessionId is ");
                sb.append(C0382k.this.k.sessionId);
                B.b(sb.toString());
                ArrayList<Question> arrayList = C0382k.this.k.questions;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Question question = arrayList.get(i);
                    i++;
                    Question question2 = question;
                    C0382k.this.l.put(question2.questionId, question2.type);
                }
                C0382k.this.a(C0382k.this.a());
            } catch (Exception e) {
                StringBuilder sb2 = new StringBuilder("Qualtrics: Error reading start survey session response: ");
                sb2.append(e.getMessage());
                B.a(sb2.toString());
            }
        }
    }

    C0382k(String str, String str2, String str3, Map map, String str4, SDKUtils sDKUtils, D d, Properties properties) {
        this.d = str;
        this.b = str2;
        this.i = d;
        this.j = properties;
        this.c = str3;
        this.f = str4;
        this.g = sDKUtils;
        this.e = map;
        this.h = sDKUtils.a();
    }

    String b() {
        return new Gson().toJson(this.e);
    }

    String c() {
        return new GsonBuilder().disableHtmlEscaping().create().toJson(this.a);
    }

    void e() {
        if (this.a.isEmpty()) {
            return;
        }
        if (ClientSideInterceptUtils.f().getQTouchpoint(this.d) != null) {
            this.e.put("Q_Touchpoint", ClientSideInterceptUtils.f().getQTouchpoint(this.d));
        }
        if (this.h) {
            d();
        } else {
            this.i.a(String.format("%s%s", this.b, "/DX/PostResponse"), this.d, this.c, c(), b());
        }
    }

    void a(String str, String str2) {
        this.a.put(str, str2);
    }

    private void d() {
        String string;
        if (this.f != null) {
            StringBuilder sb = new StringBuilder("https://s.qualtrics.com/spoke/all/jam/unauthenticated-headless-api/v1/forms/%s/sessions/?Q_SurveyVersionID=");
            sb.append(this.f);
            string = sb.toString();
        } else {
            string = BuildConfig.HEADLESS_SURVEY_START_TEMPLATE;
        }
        HashMap map = new HashMap();
        map.put("embeddedData", this.e);
        this.i.a(String.format(string, this.c), map, new a());
    }

    void a(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("Text", str3);
        map.put("Value", str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        this.a.put(str, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map a() {
        HashMap map = new HashMap();
        for (String str : this.a.keySet()) {
            Object obj = this.a.get(str);
            if (!((String) this.l.get(str)).equals("mc")) {
                map.put(str, obj);
            } else {
                map.put(str, a(obj));
            }
        }
        return map;
    }

    private Map a(Object obj) {
        if (obj instanceof String) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map2.put("selected", Boolean.TRUE);
            map.put((String) obj, map2);
            return map;
        }
        ArrayList arrayList = (ArrayList) obj;
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        map4.put("selected", Boolean.TRUE);
        map4.put("text", ((Map) arrayList.get(0)).get("Text"));
        map3.put((String) ((Map) arrayList.get(0)).get("Value"), map4);
        return map3;
    }

    void a(Map map) {
        HashMap map2 = new HashMap();
        map2.put("sessionId", this.k.sessionId);
        map2.put("embeddedData", this.e);
        map2.put("responses", map);
        map2.put("advance", Boolean.TRUE);
        this.i.a(this.k.apiUrls.get("sessionUpdateUrl"), map2);
        this.j.c(this.c);
    }
}
