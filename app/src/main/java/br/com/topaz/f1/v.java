package br.com.topaz.f1;

import br.com.topaz.heartbeat.wrapper.IdentificatorImpl;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes2.dex */
public class v implements u {
    @Override // br.com.topaz.f1.u
    public boolean a(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (PatternSyntaxException unused) {
            return false;
        }
    }

    @Override // br.com.topaz.f1.u
    public String a(int i) {
        return IdentificatorImpl.b(i);
    }
}
