package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes11.dex */
class ValidityPrecompInfo implements PreCompInfo {
    static final String PRECOMP_NAME = "bc_validity";
    private boolean failed = false;
    private boolean curveEquationPassed = false;
    private boolean orderPassed = false;

    void reportOrderPassed() {
        this.orderPassed = true;
    }

    void reportFailed() {
        this.failed = true;
    }

    void reportCurveEquationPassed() {
        this.curveEquationPassed = true;
    }

    boolean hasOrderPassed() {
        return this.orderPassed;
    }

    boolean hasFailed() {
        return this.failed;
    }

    boolean hasCurveEquationPassed() {
        return this.curveEquationPassed;
    }

    ValidityPrecompInfo() {
    }
}
