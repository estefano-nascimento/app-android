package br.com.topaz.j0;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Serializable {

    @SerializedName(com.appsamurai.storyly.util.ui.blur.c.c)
    private int a;

    @SerializedName(TtmlNode.TAG_P)
    private String b;

    @SerializedName("ft")
    private String c;

    @SerializedName("lt")
    private String d;

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        if (obj == null || !a.class.isAssignableFrom(obj.getClass())) {
            return false;
        }
        for (Field field : getClass().getDeclaredFields()) {
            try {
                obj2 = field.get(this);
                obj3 = field.get(obj);
            } catch (IllegalAccessException unused) {
            }
            if (obj2 != obj3 && !obj2.equals(obj3)) {
                return false;
            }
        }
        return true;
    }

    public void b(String str) {
        if (this.c == null) {
            this.c = str;
        }
        this.d = str;
    }

    public void b() {
        this.a++;
    }

    public void a(String str) {
        String strReplaceAll = str.replaceAll("[^0-9]", "");
        String strSubstring = strReplaceAll.substring(strReplaceAll.length() - 3);
        String str2 = this.b;
        if (str2 != null) {
            strSubstring = new StringBuilder(str2).replace(3, 6, strSubstring).toString();
        }
        this.b = strSubstring;
    }

    public int a() {
        return this.a;
    }
}
