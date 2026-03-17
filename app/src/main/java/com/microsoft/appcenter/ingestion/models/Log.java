package com.microsoft.appcenter.ingestion.models;

import java.util.Date;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public interface Log extends Model {
    Device getDevice();

    UUID getSid();

    Date getTimestamp();

    String getType();

    void setDevice(Device device);

    void setSid(UUID uuid);

    void setTimestamp(Date date);
}
