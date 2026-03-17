package com.tencent.could.huiyansdk.entity;

/* JADX INFO: loaded from: classes10.dex */
public class HostEntity {
    public String backupIp;
    public String mainHost;
    public String secondHost;

    public HostEntity(Builder builder) {
        this.mainHost = builder.mainHost;
        this.secondHost = builder.secondHost;
        this.backupIp = builder.backupIp;
    }

    public static class Builder {
        public String backupIp;
        public String mainHost;
        public String secondHost;

        public HostEntity build() {
            return new HostEntity(this);
        }

        public Builder secondHost(String str) {
            this.secondHost = str;
            return this;
        }

        public Builder mainHost(String str) {
            this.mainHost = str;
            return this;
        }

        public Builder backupIp(String str) {
            this.backupIp = str;
            return this;
        }
    }

    public String getSecondHost() {
        return this.secondHost;
    }

    public String getMainHost() {
        return this.mainHost;
    }

    public String getBackupIp() {
        return this.backupIp;
    }
}
