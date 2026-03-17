package io.jsonwebtoken.impl;

import io.jsonwebtoken.Claims;
import java.util.Date;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultClaims extends JwtMap implements Claims {
    @Override // io.jsonwebtoken.impl.JwtMap, java.util.Map
    public /* synthetic */ Object put(String str, Object obj) {
        return put(str, obj);
    }

    @Override // io.jsonwebtoken.impl.JwtMap
    /* JADX INFO: renamed from: FlutterError */
    public final Object put(String str, Object obj) {
        if ((obj instanceof Date) && ("exp".equals(str) || "iat".equals(str) || "nbf".equals(str))) {
            return ColorUtils(str, (Date) obj);
        }
        return super.put(str, obj);
    }
}
