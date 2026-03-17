package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: classes4.dex */
public class RulesResult {
    public static final RulesResult SUCCESS = new RulesResult(true);
    private final String failureMessage;
    private final FailureType failureType;
    private final boolean isSuccess;

    public enum FailureType {
        UNKNOWN,
        CONDITION_FAILED,
        TYPE_MISMATCHED,
        MISSING_OPERATOR,
        INVALID_OPERAND
    }

    public RulesResult(FailureType failureType, String str) {
        this.isSuccess = false;
        this.failureMessage = str;
        this.failureType = failureType;
    }

    private RulesResult(boolean z) {
        this.isSuccess = z;
        this.failureMessage = null;
        this.failureType = null;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public FailureType getFailureType() {
        return this.failureType;
    }

    public String getFailureMessage() {
        return this.failureMessage;
    }
}
