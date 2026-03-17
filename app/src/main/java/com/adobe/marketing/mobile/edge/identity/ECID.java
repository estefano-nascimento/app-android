package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
final class ECID {
    private static final String LOG_SOURCE = "ECID";
    private final String ecidString;

    ECID() {
        UUID uuidRandomUUID = UUID.randomUUID();
        long mostSignificantBits = uuidRandomUUID.getMostSignificantBits();
        long leastSignificantBits = uuidRandomUUID.getLeastSignificantBits();
        Locale locale = Locale.US;
        Object[] objArr = new Object[2];
        objArr[0] = Long.valueOf(mostSignificantBits < 0 ? -mostSignificantBits : mostSignificantBits);
        objArr[1] = Long.valueOf(leastSignificantBits < 0 ? -leastSignificantBits : leastSignificantBits);
        this.ecidString = String.format(locale, "%019d%019d", objArr);
    }

    ECID(String str) {
        if (!StringUtils.isNullOrEmpty(str)) {
            this.ecidString = str;
        } else {
            Log.debug("EdgeIdentity", LOG_SOURCE, "Creating an ECID with null or empty ecidString is not allowed, generating a new ECID.", new Object[0]);
            this.ecidString = new ECID().toString();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.ecidString, ((ECID) obj).ecidString);
    }

    public final int hashCode() {
        return Objects.hash(this.ecidString);
    }

    public final String toString() {
        return this.ecidString;
    }
}
