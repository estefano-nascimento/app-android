package io.jsonwebtoken.impl;

import io.jsonwebtoken.Header;
import io.jsonwebtoken.Jwt;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultJwt<B> implements Jwt<Header, B> {
    private final B FlutterError;
    private final Header IsEnabledMessage;

    public String toString() {
        StringBuilder sb = new StringBuilder("header=");
        sb.append(this.IsEnabledMessage);
        sb.append(",body=");
        sb.append(this.FlutterError);
        return sb.toString();
    }
}
