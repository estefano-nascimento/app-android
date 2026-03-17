package br.com.topaz.f1;

import android.content.Intent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    private String a;
    private final Map<String, String> b = new HashMap();

    public k a(String str, String str2) {
        this.b.put(str, str2);
        return this;
    }

    public k a(String str) {
        this.a = str;
        return this;
    }

    public Intent a() {
        Intent intent = new Intent(this.a);
        String str = this.a;
        if (str == null) {
            return null;
        }
        intent.setAction(str);
        for (Map.Entry<String, String> entry : this.b.entrySet()) {
            intent.putExtra(entry.getKey(), entry.getValue());
        }
        return intent;
    }
}
