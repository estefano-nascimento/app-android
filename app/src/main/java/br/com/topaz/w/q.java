package br.com.topaz.w;

import android.content.Context;
import android.content.SharedPreferences;
import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes6.dex */
public class q {
    private final String a;
    private final String b;
    private final Context c;
    private SharedPreferences d;

    public boolean b(int i, long j) {
        if (i == 0) {
            return true;
        }
        return a(i, j);
    }

    private boolean a(int i, long j) {
        String string;
        String string2 = a().getString(this.b, "");
        String[] strArrSplit = string2.split(Global.COLON);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (strArrSplit.length < i) {
            a(string2, strArrSplit, jCurrentTimeMillis);
            return true;
        }
        try {
        } catch (Exception unused) {
            StringBuilder sb = new StringBuilder("");
            sb.append(jCurrentTimeMillis);
            string = sb.toString();
        }
        if (jCurrentTimeMillis < Long.parseLong(strArrSplit[0]) + j) {
            return false;
        }
        string = a(strArrSplit, jCurrentTimeMillis);
        a(string);
        return true;
    }

    private void a(String str, String[] strArr, long j) {
        String string = "";
        if (!str.equals("") && strArr.length > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(Global.COLON);
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append(j);
        a(sb2.toString());
    }

    private void a(String str) {
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.putString(this.b, str);
        editorEdit.apply();
    }

    private String a(String[] strArr, long j) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < strArr.length; i++) {
            sb.append(strArr[i]);
            sb.append(Global.COLON);
        }
        sb.append(j);
        return sb.toString();
    }

    private SharedPreferences a() {
        if (this.d == null) {
            this.d = this.c.getSharedPreferences(this.a, 0);
        }
        return this.d;
    }

    public q(Context context, String str, String str2) {
        this.c = context;
        this.a = str;
        this.b = str2;
    }
}
