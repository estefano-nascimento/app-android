package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
public final class RawJwt {
    private static final long MAX_TIMESTAMP_VALUE = 253402300799L;
    private final JsonObject payload;
    private final Optional<String> typeHeader;

    private RawJwt(Builder builder) {
        if (!builder.payload.has("exp") && !builder.withoutExpiration) {
            throw new IllegalArgumentException("neither setExpiration() nor withoutExpiration() was called");
        }
        if (builder.payload.has("exp") && builder.withoutExpiration) {
            throw new IllegalArgumentException("setExpiration() and withoutExpiration() must not be called together");
        }
        this.typeHeader = builder.typeHeader;
        this.payload = builder.payload.deepCopy();
    }

    private RawJwt(Optional<String> optional, String str) throws JwtInvalidException {
        this.typeHeader = optional;
        this.payload = JsonUtil.parseJson(str);
        validateStringClaim("iss");
        validateStringClaim("sub");
        validateStringClaim("jti");
        validateTimestampClaim("exp");
        validateTimestampClaim("nbf");
        validateTimestampClaim("iat");
        validateAudienceClaim();
    }

    private void validateStringClaim(String str) throws JwtInvalidException {
        if (this.payload.has(str)) {
            if (this.payload.get(str).isJsonPrimitive() && this.payload.get(str).getAsJsonPrimitive().isString()) {
                return;
            }
            StringBuilder sb = new StringBuilder("invalid JWT payload: claim ");
            sb.append(str);
            sb.append(" is not a string.");
            throw new JwtInvalidException(sb.toString());
        }
    }

    private void validateTimestampClaim(String str) throws JwtInvalidException {
        if (this.payload.has(str)) {
            if (!this.payload.get(str).isJsonPrimitive() || !this.payload.get(str).getAsJsonPrimitive().isNumber()) {
                StringBuilder sb = new StringBuilder("invalid JWT payload: claim ");
                sb.append(str);
                sb.append(" is not a number.");
                throw new JwtInvalidException(sb.toString());
            }
            double asDouble = this.payload.get(str).getAsJsonPrimitive().getAsDouble();
            if (asDouble > 2.53402300799E11d || asDouble < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                StringBuilder sb2 = new StringBuilder("invalid JWT payload: claim ");
                sb2.append(str);
                sb2.append(" has an invalid timestamp");
                throw new JwtInvalidException(sb2.toString());
            }
        }
    }

    private void validateAudienceClaim() throws JwtInvalidException {
        if (this.payload.has("aud")) {
            if (!(this.payload.get("aud").isJsonPrimitive() && this.payload.get("aud").getAsJsonPrimitive().isString()) && getAudiences().size() <= 0) {
                throw new JwtInvalidException("invalid JWT payload: claim aud is present but empty.");
            }
        }
    }

    static RawJwt fromJsonPayload(Optional<String> optional, String str) throws JwtInvalidException {
        return new RawJwt(optional, str);
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public static final class Builder {
        private final JsonObject payload;
        private Optional<String> typeHeader;
        private boolean withoutExpiration;

        private Builder() {
            this.typeHeader = Optional.empty();
            this.withoutExpiration = false;
            this.payload = new JsonObject();
        }

        public final Builder setTypeHeader(String str) {
            this.typeHeader = Optional.of(str);
            return this;
        }

        public final Builder setIssuer(String str) {
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException();
            }
            this.payload.add("iss", new JsonPrimitive(str));
            return this;
        }

        public final Builder setSubject(String str) {
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException();
            }
            this.payload.add("sub", new JsonPrimitive(str));
            return this;
        }

        public final Builder setAudience(String str) {
            if (this.payload.has("aud") && this.payload.get("aud").isJsonArray()) {
                throw new IllegalArgumentException("setAudience can't be used together with setAudiences or addAudience");
            }
            if (JsonUtil.isValidString(str)) {
                this.payload.add("aud", new JsonPrimitive(str));
                return this;
            }
            throw new IllegalArgumentException("invalid string");
        }

        public final Builder setAudiences(List<String> list) {
            if (this.payload.has("aud") && !this.payload.get("aud").isJsonArray()) {
                throw new IllegalArgumentException("setAudiences can't be used together with setAudience");
            }
            if (list.isEmpty()) {
                throw new IllegalArgumentException("audiences must not be empty");
            }
            JsonArray jsonArray = new JsonArray();
            for (String str : list) {
                if (!JsonUtil.isValidString(str)) {
                    throw new IllegalArgumentException("invalid string");
                }
                jsonArray.add(str);
            }
            this.payload.add("aud", jsonArray);
            return this;
        }

        public final Builder addAudience(String str) {
            JsonArray jsonArray;
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException("invalid string");
            }
            if (this.payload.has("aud")) {
                JsonElement jsonElement = this.payload.get("aud");
                if (!jsonElement.isJsonArray()) {
                    throw new IllegalArgumentException("addAudience can't be used together with setAudience");
                }
                jsonArray = jsonElement.getAsJsonArray();
            } else {
                jsonArray = new JsonArray();
            }
            jsonArray.add(str);
            this.payload.add("aud", jsonArray);
            return this;
        }

        public final Builder setJwtId(String str) {
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException();
            }
            this.payload.add("jti", new JsonPrimitive(str));
            return this;
        }

        private void setTimestampClaim(String str, Instant instant) {
            long epochSecond = instant.getEpochSecond();
            if (epochSecond > RawJwt.MAX_TIMESTAMP_VALUE || epochSecond < 0) {
                StringBuilder sb = new StringBuilder("timestamp of claim ");
                sb.append(str);
                sb.append(" is out of range");
                throw new IllegalArgumentException(sb.toString());
            }
            this.payload.add(str, new JsonPrimitive(Long.valueOf(epochSecond)));
        }

        public final Builder setExpiration(Instant instant) {
            setTimestampClaim("exp", instant);
            return this;
        }

        public final Builder setNotBefore(Instant instant) {
            setTimestampClaim("nbf", instant);
            return this;
        }

        public final Builder setIssuedAt(Instant instant) {
            setTimestampClaim("iat", instant);
            return this;
        }

        public final Builder addBooleanClaim(String str, boolean z) {
            JwtNames.validate(str);
            this.payload.add(str, new JsonPrimitive(Boolean.valueOf(z)));
            return this;
        }

        public final Builder addNumberClaim(String str, long j) {
            JwtNames.validate(str);
            this.payload.add(str, new JsonPrimitive(Long.valueOf(j)));
            return this;
        }

        public final Builder addNumberClaim(String str, double d) {
            JwtNames.validate(str);
            this.payload.add(str, new JsonPrimitive(Double.valueOf(d)));
            return this;
        }

        public final Builder addStringClaim(String str, String str2) {
            if (!JsonUtil.isValidString(str2)) {
                throw new IllegalArgumentException();
            }
            JwtNames.validate(str);
            this.payload.add(str, new JsonPrimitive(str2));
            return this;
        }

        public final Builder addNullClaim(String str) {
            JwtNames.validate(str);
            this.payload.add(str, JsonNull.INSTANCE);
            return this;
        }

        public final Builder addJsonObjectClaim(String str, String str2) throws JwtInvalidException {
            JwtNames.validate(str);
            this.payload.add(str, JsonUtil.parseJson(str2));
            return this;
        }

        public final Builder addJsonArrayClaim(String str, String str2) throws JwtInvalidException {
            JwtNames.validate(str);
            this.payload.add(str, JsonUtil.parseJsonArray(str2));
            return this;
        }

        public final RawJwt build() {
            return new RawJwt(this);
        }

        public final Builder withoutExpiration() {
            this.withoutExpiration = true;
            return this;
        }
    }

    public final String getJsonPayload() {
        return this.payload.toString();
    }

    final boolean hasBooleanClaim(String str) {
        JwtNames.validate(str);
        return this.payload.has(str) && this.payload.get(str).isJsonPrimitive() && this.payload.get(str).getAsJsonPrimitive().isBoolean();
    }

    final Boolean getBooleanClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        if (!this.payload.has(str)) {
            StringBuilder sb = new StringBuilder("claim ");
            sb.append(str);
            sb.append(" does not exist");
            throw new JwtInvalidException(sb.toString());
        }
        if (!this.payload.get(str).isJsonPrimitive() || !this.payload.get(str).getAsJsonPrimitive().isBoolean()) {
            StringBuilder sb2 = new StringBuilder("claim ");
            sb2.append(str);
            sb2.append(" is not a boolean");
            throw new JwtInvalidException(sb2.toString());
        }
        return Boolean.valueOf(this.payload.get(str).getAsBoolean());
    }

    final boolean hasNumberClaim(String str) {
        JwtNames.validate(str);
        return this.payload.has(str) && this.payload.get(str).isJsonPrimitive() && this.payload.get(str).getAsJsonPrimitive().isNumber();
    }

    final Double getNumberClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        if (!this.payload.has(str)) {
            StringBuilder sb = new StringBuilder("claim ");
            sb.append(str);
            sb.append(" does not exist");
            throw new JwtInvalidException(sb.toString());
        }
        if (!this.payload.get(str).isJsonPrimitive() || !this.payload.get(str).getAsJsonPrimitive().isNumber()) {
            StringBuilder sb2 = new StringBuilder("claim ");
            sb2.append(str);
            sb2.append(" is not a number");
            throw new JwtInvalidException(sb2.toString());
        }
        return Double.valueOf(this.payload.get(str).getAsDouble());
    }

    final boolean hasStringClaim(String str) {
        JwtNames.validate(str);
        return this.payload.has(str) && this.payload.get(str).isJsonPrimitive() && this.payload.get(str).getAsJsonPrimitive().isString();
    }

    final String getStringClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        return getStringClaimInternal(str);
    }

    private String getStringClaimInternal(String str) throws JwtInvalidException {
        if (!this.payload.has(str)) {
            StringBuilder sb = new StringBuilder("claim ");
            sb.append(str);
            sb.append(" does not exist");
            throw new JwtInvalidException(sb.toString());
        }
        if (!this.payload.get(str).isJsonPrimitive() || !this.payload.get(str).getAsJsonPrimitive().isString()) {
            StringBuilder sb2 = new StringBuilder("claim ");
            sb2.append(str);
            sb2.append(" is not a string");
            throw new JwtInvalidException(sb2.toString());
        }
        return this.payload.get(str).getAsString();
    }

    final boolean isNullClaim(String str) {
        JwtNames.validate(str);
        try {
            return JsonNull.INSTANCE.equals(this.payload.get(str));
        } catch (JsonParseException unused) {
            return false;
        }
    }

    final boolean hasJsonObjectClaim(String str) {
        JwtNames.validate(str);
        return this.payload.has(str) && this.payload.get(str).isJsonObject();
    }

    final String getJsonObjectClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        if (!this.payload.has(str)) {
            StringBuilder sb = new StringBuilder("claim ");
            sb.append(str);
            sb.append(" does not exist");
            throw new JwtInvalidException(sb.toString());
        }
        if (!this.payload.get(str).isJsonObject()) {
            StringBuilder sb2 = new StringBuilder("claim ");
            sb2.append(str);
            sb2.append(" is not a JSON object");
            throw new JwtInvalidException(sb2.toString());
        }
        return this.payload.get(str).getAsJsonObject().toString();
    }

    final boolean hasJsonArrayClaim(String str) {
        JwtNames.validate(str);
        return this.payload.has(str) && this.payload.get(str).isJsonArray();
    }

    final String getJsonArrayClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        if (!this.payload.has(str)) {
            StringBuilder sb = new StringBuilder("claim ");
            sb.append(str);
            sb.append(" does not exist");
            throw new JwtInvalidException(sb.toString());
        }
        if (!this.payload.get(str).isJsonArray()) {
            StringBuilder sb2 = new StringBuilder("claim ");
            sb2.append(str);
            sb2.append(" is not a JSON array");
            throw new JwtInvalidException(sb2.toString());
        }
        return this.payload.get(str).getAsJsonArray().toString();
    }

    final boolean hasTypeHeader() {
        return this.typeHeader.isPresent();
    }

    final String getTypeHeader() throws JwtInvalidException {
        if (!this.typeHeader.isPresent()) {
            throw new JwtInvalidException("type header is not set");
        }
        return (String) this.typeHeader.get();
    }

    final boolean hasIssuer() {
        return this.payload.has("iss");
    }

    final String getIssuer() throws JwtInvalidException {
        return getStringClaimInternal("iss");
    }

    final boolean hasSubject() {
        return this.payload.has("sub");
    }

    final String getSubject() throws JwtInvalidException {
        return getStringClaimInternal("sub");
    }

    final boolean hasJwtId() {
        return this.payload.has("jti");
    }

    final String getJwtId() throws JwtInvalidException {
        return getStringClaimInternal("jti");
    }

    final boolean hasAudiences() {
        return this.payload.has("aud");
    }

    final List<String> getAudiences() throws JwtInvalidException {
        if (!hasAudiences()) {
            throw new JwtInvalidException("claim aud does not exist");
        }
        JsonElement jsonElement = this.payload.get("aud");
        if (jsonElement.isJsonPrimitive()) {
            if (!jsonElement.getAsJsonPrimitive().isString()) {
                throw new JwtInvalidException(String.format("invalid audience: got %s; want a string", jsonElement));
            }
            return Collections.unmodifiableList(Arrays.asList(jsonElement.getAsString()));
        }
        if (!jsonElement.isJsonArray()) {
            throw new JwtInvalidException("claim aud is not a string or a JSON array");
        }
        JsonArray asJsonArray = jsonElement.getAsJsonArray();
        ArrayList arrayList = new ArrayList(asJsonArray.size());
        for (int i = 0; i < asJsonArray.size(); i++) {
            if (!asJsonArray.get(i).isJsonPrimitive() || !asJsonArray.get(i).getAsJsonPrimitive().isString()) {
                throw new JwtInvalidException(String.format("invalid audience: got %s; want a string", asJsonArray.get(i)));
            }
            arrayList.add(asJsonArray.get(i).getAsString());
        }
        return Collections.unmodifiableList(arrayList);
    }

    private Instant getInstant(String str) throws JwtInvalidException {
        if (!this.payload.has(str)) {
            StringBuilder sb = new StringBuilder("claim ");
            sb.append(str);
            sb.append(" does not exist");
            throw new JwtInvalidException(sb.toString());
        }
        if (!this.payload.get(str).isJsonPrimitive() || !this.payload.get(str).getAsJsonPrimitive().isNumber()) {
            StringBuilder sb2 = new StringBuilder("claim ");
            sb2.append(str);
            sb2.append(" is not a timestamp");
            throw new JwtInvalidException(sb2.toString());
        }
        try {
            return Instant.ofEpochMilli((long) (this.payload.get(str).getAsJsonPrimitive().getAsDouble() * 1000.0d));
        } catch (NumberFormatException e) {
            StringBuilder sb3 = new StringBuilder("claim ");
            sb3.append(str);
            sb3.append(" is not a timestamp: ");
            sb3.append(e);
            throw new JwtInvalidException(sb3.toString());
        }
    }

    final boolean hasExpiration() {
        return this.payload.has("exp");
    }

    final Instant getExpiration() throws JwtInvalidException {
        return getInstant("exp");
    }

    final boolean hasNotBefore() {
        return this.payload.has("nbf");
    }

    final Instant getNotBefore() throws JwtInvalidException {
        return getInstant("nbf");
    }

    final boolean hasIssuedAt() {
        return this.payload.has("iat");
    }

    final Instant getIssuedAt() throws JwtInvalidException {
        return getInstant("iat");
    }

    final Set<String> customClaimNames() {
        HashSet hashSet = new HashSet();
        for (String str : this.payload.keySet()) {
            if (!JwtNames.isRegisteredName(str)) {
                hashSet.add(str);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public final String toString() {
        JsonObject jsonObject = new JsonObject();
        if (this.typeHeader.isPresent()) {
            jsonObject.add("typ", new JsonPrimitive((String) this.typeHeader.get()));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(jsonObject);
        sb.append(".");
        sb.append(this.payload);
        return sb.toString();
    }
}
