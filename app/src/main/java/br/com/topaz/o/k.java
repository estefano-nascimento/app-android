package br.com.topaz.o;

import com.google.gson.annotations.SerializedName;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class k implements Serializable {

    @SerializedName(Constants.EXCEPTION)
    private br.com.topaz.v.h a;

    @SerializedName("counter")
    private int b = 1;

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return ((k) obj).b().equals(b());
        }
        return false;
    }

    public br.com.topaz.v.h b() {
        return this.a;
    }

    public void a(int i) {
        this.b = i;
    }

    public int a() {
        return this.b;
    }

    public k(br.com.topaz.v.h hVar) {
        this.a = hVar;
    }
}
