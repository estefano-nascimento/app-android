package com.tencent.could.huiyansdk.entity;

/* JADX INFO: loaded from: classes10.dex */
public class UpdateYtConfig {
    public AngleDetectConfig angleDetectConfig = null;

    public String toString() {
        if (this.angleDetectConfig == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("UpdateYtConfig{angleDetectConfig=");
        sb.append(this.angleDetectConfig.toString());
        sb.append('}');
        return sb.toString();
    }

    public static class AngleDetectConfig {
        public float secondaryYawThreshold = 30.0f;
        public float secondaryRollThreshold = 30.0f;
        public float secondaryPitchThreshold = 40.0f;

        public String toString() {
            StringBuilder sb = new StringBuilder("AngleDetectConfig{secondaryYawThreshold=");
            sb.append(this.secondaryYawThreshold);
            sb.append(", secondaryRollThreshold=");
            sb.append(this.secondaryRollThreshold);
            sb.append(", secondaryPitchThreshold=");
            sb.append(this.secondaryPitchThreshold);
            sb.append('}');
            return sb.toString();
        }

        public void setSecondaryYawThreshold(float f) {
            this.secondaryYawThreshold = f;
        }

        public void setSecondaryRollThreshold(float f) {
            this.secondaryRollThreshold = f;
        }

        public void setSecondaryPitchThreshold(float f) {
            this.secondaryPitchThreshold = f;
        }

        public float getSecondaryYawThreshold() {
            return this.secondaryYawThreshold;
        }

        public float getSecondaryRollThreshold() {
            return this.secondaryRollThreshold;
        }

        public float getSecondaryPitchThreshold() {
            return this.secondaryPitchThreshold;
        }
    }

    public void setAngleDetectConfig(AngleDetectConfig angleDetectConfig) {
        this.angleDetectConfig = angleDetectConfig;
    }

    public AngleDetectConfig getAngleDetectConfig() {
        return this.angleDetectConfig;
    }
}
