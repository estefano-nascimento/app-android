package br.com.topaz.f0;

import br.com.topaz.o.c0;
import br.com.topaz.o.y;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes6.dex */
public class e {
    public List<c0> a(List<c0> list, y yVar) {
        ArrayList arrayList = new ArrayList();
        for (c0 c0Var : list) {
            if (a(c0Var.e(), yVar.d()) && a(c0Var.d(), yVar.b())) {
                arrayList.add(c0Var);
            }
        }
        return arrayList;
    }

    private boolean a(String str, String str2) {
        if (str == null) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (PatternSyntaxException unused) {
            return false;
        }
    }
}
