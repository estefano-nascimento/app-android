package com.adobe.marketing.mobile.services;

import java.util.Date;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class DataEntity {
    private final String data;
    private final Date timestamp;
    private final String uniqueIdentifier;

    public DataEntity(String str) {
        this(UUID.randomUUID().toString(), new Date(), str);
    }

    public DataEntity(String str, Date date, String str2) {
        this.uniqueIdentifier = str;
        this.timestamp = date;
        this.data = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataEntity{uniqueIdentifier='");
        sb.append(this.uniqueIdentifier);
        sb.append("', timeStamp=");
        sb.append(this.timestamp);
        sb.append(", data=");
        sb.append(this.data);
        sb.append('}');
        return sb.toString();
    }

    public final String getUniqueIdentifier() {
        return this.uniqueIdentifier;
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public final String getData() {
        return this.data;
    }
}
