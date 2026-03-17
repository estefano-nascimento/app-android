package com.qualtrics.digital;

/* JADX INFO: loaded from: classes10.dex */
public class TargetingResult {
    private String a;
    private TargetingResultStatus b;
    private Exception c;
    private String d;
    private String e;
    private String f;
    private CreativeType g;

    TargetingResult(TargetingResultStatus targetingResultStatus, String str, Exception exc) {
        this.b = targetingResultStatus;
        this.a = str;
        this.c = exc;
    }

    public boolean passed() {
        return this.b == TargetingResultStatus.passed;
    }

    public void recordClick() {
        if (this.b == TargetingResultStatus.passed) {
            try {
                D.a().b(this.d, this.e, this.f);
            } catch (Exception e) {
                AbstractC0374c.a(e);
            }
        }
    }

    public void recordImpression() {
        if (this.b == TargetingResultStatus.passed) {
            try {
                D.a().c(this.d, this.e, this.f);
            } catch (Exception e) {
                AbstractC0374c.a(e);
            }
        }
    }

    public void setLastDisplayedTime() {
        if (this.d != null) {
            Qualtrics.instance().properties.setLastDisplayTimeForIntercept(this.d);
        }
    }

    TargetingResult(TargetingResultStatus targetingResultStatus, String str, Exception exc, String str2, String str3, String str4, CreativeType creativeType) {
        this(targetingResultStatus, str, exc);
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = creativeType;
    }

    public TargetingResultStatus getTargetingResultStatus() {
        return this.b;
    }

    public String getSurveyUrl() {
        return this.a;
    }

    public String getInterceptID() {
        return this.d;
    }

    public Exception getError() {
        return this.c;
    }

    public CreativeType getCreativeType() {
        return this.g;
    }
}
