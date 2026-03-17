package br.com.topaz.heartbeat.token;

import android.content.Context;
import br.com.topaz.heartbeat.token.Token;
import br.com.topaz.o.m;

/* JADX INFO: loaded from: classes6.dex */
public class TokenInitializer {
    private Context a;
    private h b = new h();
    private m c = new m();

    public boolean a() {
        return this.b.a(this.a, this.c);
    }

    public void a(String str, String str2) {
        this.c.a(str, str2);
    }

    public void a(String str, Token.RequestAuthorizationCallback requestAuthorizationCallback) {
        this.b.a(this.a, this.c, str, requestAuthorizationCallback);
    }

    public void a(String str, Token.AuthorizeCallback authorizeCallback) {
        this.b.a(this.a, this.c, str, authorizeCallback);
    }

    public void a(Token.TokenCallback tokenCallback) {
        this.b.a(this.a, this.c, tokenCallback);
    }

    public void a(Token.RequestAuthorizationCallback requestAuthorizationCallback) {
        this.b.a(this.a, this.c, "", requestAuthorizationCallback);
    }

    public void a(Token.DismissCallback dismissCallback) {
        this.b.a(this.a, this.c, dismissCallback);
    }

    public void a(Token.CheckTokenCallback checkTokenCallback) {
        this.b.a(this.a, this.c, checkTokenCallback);
    }

    public TokenInitializer(Context context) {
        this.a = context;
    }
}
