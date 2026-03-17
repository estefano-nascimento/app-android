package com.microsoft.appcenter.ingestion.models;

import com.microsoft.appcenter.ingestion.models.json.JSONDateUtils;
import com.microsoft.appcenter.ingestion.models.json.JSONUtils;
import java.util.Date;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractLog implements Log {
    static final String DEVICE = "device";
    static final String DISTRIBUTION_GROUP_ID = "distributionGroupId";
    static final String SID = "sid";
    static final String TIMESTAMP = "timestamp";
    private Device device;
    private String distributionGroupId;
    private UUID sid;
    private Date timestamp;

    @Override // com.microsoft.appcenter.ingestion.models.Model
    public void write(JSONStringer jSONStringer) throws JSONException {
        JSONUtils.ColorUtilsCompanion(jSONStringer, "type", getType());
        jSONStringer.key("timestamp").value(JSONDateUtils.toString(getTimestamp()));
        JSONUtils.ColorUtilsCompanion(jSONStringer, SID, getSid());
        JSONUtils.ColorUtilsCompanion(jSONStringer, DISTRIBUTION_GROUP_ID, getDistributionGroupId());
        if (getDevice() != null) {
            jSONStringer.key(DEVICE).object();
            getDevice().write(jSONStringer);
            jSONStringer.endObject();
        }
    }

    @Override // com.microsoft.appcenter.ingestion.models.Model
    public void read(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.getString("type").equals(getType())) {
            throw new JSONException("Invalid type");
        }
        setTimestamp(JSONDateUtils.toDate(jSONObject.getString("timestamp")));
        if (jSONObject.has(SID)) {
            setSid(UUID.fromString(jSONObject.getString(SID)));
        }
        if (jSONObject.has(DISTRIBUTION_GROUP_ID)) {
            setDistributionGroupId(jSONObject.getString(DISTRIBUTION_GROUP_ID));
        }
        if (jSONObject.has(DEVICE)) {
            Device device = new Device();
            device.read(jSONObject.getJSONObject(DEVICE));
            setDevice(device);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractLog abstractLog = (AbstractLog) obj;
        Date date = this.timestamp;
        if (date == null ? abstractLog.timestamp != null : !date.equals(abstractLog.timestamp)) {
            return false;
        }
        UUID uuid = this.sid;
        if (uuid == null ? abstractLog.sid != null : !uuid.equals(abstractLog.sid)) {
            return false;
        }
        String str = this.distributionGroupId;
        if (str == null ? abstractLog.distributionGroupId != null : !str.equals(abstractLog.distributionGroupId)) {
            return false;
        }
        Device device = this.device;
        Device device2 = abstractLog.device;
        return device != null ? device.equals(device2) : device2 == null;
    }

    public int hashCode() {
        Date date = this.timestamp;
        int iHashCode = date != null ? date.hashCode() : 0;
        UUID uuid = this.sid;
        int iHashCode2 = uuid != null ? uuid.hashCode() : 0;
        String str = this.distributionGroupId;
        int iHashCode3 = str != null ? str.hashCode() : 0;
        Device device = this.device;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (device != null ? device.hashCode() : 0);
    }

    @Override // com.microsoft.appcenter.ingestion.models.Log
    public void setTimestamp(Date date) {
        this.timestamp = date;
    }

    @Override // com.microsoft.appcenter.ingestion.models.Log
    public void setSid(UUID uuid) {
        this.sid = uuid;
    }

    public void setDistributionGroupId(String str) {
        this.distributionGroupId = str;
    }

    @Override // com.microsoft.appcenter.ingestion.models.Log
    public void setDevice(Device device) {
        this.device = device;
    }

    @Override // com.microsoft.appcenter.ingestion.models.Log
    public Date getTimestamp() {
        return this.timestamp;
    }

    @Override // com.microsoft.appcenter.ingestion.models.Log
    public UUID getSid() {
        return this.sid;
    }

    public String getDistributionGroupId() {
        return this.distributionGroupId;
    }

    @Override // com.microsoft.appcenter.ingestion.models.Log
    public Device getDevice() {
        return this.device;
    }
}
