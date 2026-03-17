package com.tencent.turingcam;

import android.text.TextUtils;
import com.dynatrace.android.agent.Global;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class OViPc {
    public final String a;
    public final int b;
    public final e7l68 c;

    public OViPc(String str, int i, e7l68 e7l68Var) {
        this.a = str;
        this.b = i;
        this.c = e7l68Var;
    }

    public static String a(String str, String str2, String str3) {
        return !TextUtils.isEmpty(str3) ? str3.replace(str, str2) : str3;
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        if (str == null) {
            str = "";
        }
        sb.append(a("&", "%0A", a(",", "%54", a(Global.UNDERSCORE, Global.UNDERSCORE_ENCODED, a(Global.SEMICOLON, "%3B", a(Global.COLON, "%3A", str))))));
        sb.append(Global.UNDERSCORE);
        sb.append(this.b);
        sb.append(Global.UNDERSCORE);
        e7l68 e7l68Var = this.c;
        if (e7l68Var == null) {
            return sb.toString();
        }
        sb.append(e7l68Var.a);
        sb.append(Global.COLON);
        sb.append(this.c.b);
        sb.append(Global.COLON);
        Iterator<Nb4Ck> it = this.c.c.iterator();
        while (it.hasNext()) {
            Nb4Ck next = it.next();
            sb.append(next.a);
            sb.append(",,,");
            String strReplaceAll = String.format(Locale.SIMPLIFIED_CHINESE, "%.5f", Float.valueOf(next.d));
            if (strReplaceAll.indexOf(".") > 0) {
                strReplaceAll = strReplaceAll.replaceAll("0+?$", "").replaceAll("[.]$", "");
            }
            sb.append(strReplaceAll);
            sb.append(",");
            String strReplaceAll2 = String.format(Locale.SIMPLIFIED_CHINESE, "%.5f", Float.valueOf(next.e));
            if (strReplaceAll2.indexOf(".") > 0) {
                strReplaceAll2 = strReplaceAll2.replaceAll("0+?$", "").replaceAll("[.]$", "");
            }
            sb.append(strReplaceAll2);
            if (it.hasNext()) {
                sb.append(Global.SEMICOLON);
            }
        }
        sb.append(Global.COLON);
        sb.append(this.c.d);
        return sb.toString();
    }
}
