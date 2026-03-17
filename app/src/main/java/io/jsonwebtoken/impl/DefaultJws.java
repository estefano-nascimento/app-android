package io.jsonwebtoken.impl;

import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwsHeader;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultJws<B> implements Jws<B> {
    private final String ColorUtils;
    private final B IsEnabledMessage;
    private final JwsHeader IsEnabledMessageCompanion;

    public String toString() {
        StringBuilder sb = new StringBuilder("header=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(",body=");
        sb.append(this.IsEnabledMessage);
        sb.append(",signature=");
        sb.append(this.ColorUtils);
        return sb.toString();
    }
}
