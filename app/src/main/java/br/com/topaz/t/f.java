package br.com.topaz.t;

import android.content.Context;
import android.os.AsyncTask;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.j;
import java.io.IOException;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class f extends AsyncTask<g, Void, Void> {
    public static int FlutterError;
    public static int IsEnabledMessageCompanion;
    private g0 a;
    private OFDException b;

    public static int ColorUtilsCompanion() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 8042618;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenWidthDp;
        FlutterError = i3;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(g... gVarArr) {
        g gVar = gVarArr[0];
        try {
            List<j> listS = this.a.s();
            if (listS == null) {
                return null;
            }
            e eVar = new e(new d(), this.b);
            for (j jVar : listS) {
                String strA = eVar.a(jVar);
                if (strA != null) {
                    gVar.a(jVar.b(), strA);
                }
            }
            return null;
        } catch (IOException | JSONException e) {
            this.b.b(e, "020");
            return null;
        }
    }

    public f(g0 g0Var, OFDException oFDException) {
        this.a = g0Var;
        this.b = oFDException;
    }
}
