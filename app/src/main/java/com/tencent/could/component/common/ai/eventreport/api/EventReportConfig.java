package com.tencent.could.component.common.ai.eventreport.api;

/* JADX INFO: loaded from: classes10.dex */
public class EventReportConfig {
    public static String STRING_INIT = "";
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;

    public static class ConfigBuilder {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;

        public ConfigBuilder() {
            String str = EventReportConfig.STRING_INIT;
            this.a = str;
            this.b = str;
            this.c = str;
            this.d = str;
            this.e = str;
        }

        public EventReportConfig create() {
            return new EventReportConfig(this);
        }

        public ConfigBuilder setSdkVersion(String str) {
            this.b = str;
            return this;
        }

        public ConfigBuilder setOrigin(String str) {
            this.c = str;
            return this;
        }

        public ConfigBuilder setErrorInfoUrl(String str) {
            this.e = str;
            return this;
        }

        public ConfigBuilder setDeviceInfoUrl(String str) {
            this.d = str;
            return this;
        }

        public ConfigBuilder setBusiness(String str) {
            this.a = str;
            return this;
        }
    }

    public EventReportConfig(ConfigBuilder configBuilder) {
        this.a = configBuilder.a;
        this.c = configBuilder.c;
        this.b = configBuilder.b;
        this.d = configBuilder.d;
        this.e = configBuilder.e;
    }

    public static ConfigBuilder builder() {
        return new ConfigBuilder();
    }

    public String getSdkVersion() {
        return this.b;
    }

    public String getOrigin() {
        return this.c;
    }

    public String getErrorInfoUrl() {
        return this.e;
    }

    public String getDeviceInfoUrl() {
        return this.d;
    }

    public String getBusiness() {
        return this.a;
    }
}
