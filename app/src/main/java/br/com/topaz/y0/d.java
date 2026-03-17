package br.com.topaz.y0;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class d implements br.com.topaz.u0.d {

    @SerializedName("d")
    private List<i> a = new ArrayList();

    @Override // br.com.topaz.u0.d
    public void a(String str) {
        if (str == null) {
            return;
        }
        String[] strArrSplit = str.split("\\|");
        if (strArrSplit.length != 8) {
            return;
        }
        String str2 = strArrSplit[0];
        int i = Integer.parseInt(strArrSplit[1]);
        String str3 = strArrSplit[2];
        String str4 = strArrSplit[3];
        int i2 = Integer.parseInt(strArrSplit[4]);
        int i3 = Integer.parseInt(strArrSplit[5]);
        boolean z = Boolean.parseBoolean(strArrSplit[6]);
        long j = Long.parseLong(strArrSplit[7]);
        c cVar = new c(i);
        cVar.b(str3);
        cVar.a(str4);
        cVar.a(i2);
        b bVar = new b(i3, z, j);
        cVar.a().add(bVar);
        i iVar = new i(str2);
        int iIndexOf = this.a.indexOf(iVar);
        if (iIndexOf == -1) {
            iVar.a().add(cVar);
            this.a.add(iVar);
            return;
        }
        i iVar2 = this.a.get(iIndexOf);
        int iIndexOf2 = iVar2.a().indexOf(cVar);
        if (iIndexOf2 == -1) {
            iVar2.a().add(cVar);
            return;
        }
        c cVar2 = iVar2.a().get(iIndexOf2);
        cVar2.a(i2);
        cVar2.a().add(bVar);
    }
}
