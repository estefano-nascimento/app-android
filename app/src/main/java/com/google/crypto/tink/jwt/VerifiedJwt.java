package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;
import java.time.Instant;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
public final class VerifiedJwt {
    private final RawJwt rawJwt;

    VerifiedJwt(RawJwt rawJwt) {
        this.rawJwt = rawJwt;
    }

    public final String getTypeHeader() throws JwtInvalidException {
        return this.rawJwt.getTypeHeader();
    }

    public final boolean hasTypeHeader() {
        return this.rawJwt.hasTypeHeader();
    }

    public final String getIssuer() throws JwtInvalidException {
        return this.rawJwt.getIssuer();
    }

    public final boolean hasIssuer() {
        return this.rawJwt.hasIssuer();
    }

    public final String getSubject() throws JwtInvalidException {
        return this.rawJwt.getSubject();
    }

    public final boolean hasSubject() {
        return this.rawJwt.hasSubject();
    }

    public final List<String> getAudiences() throws JwtInvalidException {
        return this.rawJwt.getAudiences();
    }

    public final boolean hasAudiences() {
        return this.rawJwt.hasAudiences();
    }

    public final String getJwtId() throws JwtInvalidException {
        return this.rawJwt.getJwtId();
    }

    public final boolean hasJwtId() {
        return this.rawJwt.hasJwtId();
    }

    public final Instant getExpiration() throws JwtInvalidException {
        return this.rawJwt.getExpiration();
    }

    public final boolean hasExpiration() {
        return this.rawJwt.hasExpiration();
    }

    public final Instant getNotBefore() throws JwtInvalidException {
        return this.rawJwt.getNotBefore();
    }

    public final boolean hasNotBefore() {
        return this.rawJwt.hasNotBefore();
    }

    public final Instant getIssuedAt() throws JwtInvalidException {
        return this.rawJwt.getIssuedAt();
    }

    public final boolean hasIssuedAt() {
        return this.rawJwt.hasIssuedAt();
    }

    public final Boolean getBooleanClaim(String str) throws JwtInvalidException {
        return this.rawJwt.getBooleanClaim(str);
    }

    public final Double getNumberClaim(String str) throws JwtInvalidException {
        return this.rawJwt.getNumberClaim(str);
    }

    public final String getStringClaim(String str) throws JwtInvalidException {
        return this.rawJwt.getStringClaim(str);
    }

    public final boolean isNullClaim(String str) {
        return this.rawJwt.isNullClaim(str);
    }

    public final String getJsonObjectClaim(String str) throws JwtInvalidException {
        return this.rawJwt.getJsonObjectClaim(str);
    }

    public final String getJsonArrayClaim(String str) throws JwtInvalidException {
        return this.rawJwt.getJsonArrayClaim(str);
    }

    public final boolean hasBooleanClaim(String str) {
        return this.rawJwt.hasBooleanClaim(str);
    }

    public final boolean hasNumberClaim(String str) {
        return this.rawJwt.hasNumberClaim(str);
    }

    public final boolean hasStringClaim(String str) {
        return this.rawJwt.hasStringClaim(str);
    }

    public final boolean hasJsonObjectClaim(String str) {
        return this.rawJwt.hasJsonObjectClaim(str);
    }

    public final boolean hasJsonArrayClaim(String str) {
        return this.rawJwt.hasJsonArrayClaim(str);
    }

    public final Set<String> customClaimNames() {
        return this.rawJwt.customClaimNames();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("verified{");
        sb.append(this.rawJwt);
        sb.append("}");
        return sb.toString();
    }
}
