package org.bouncycastle.jce.provider;

import java.util.Date;

/* JADX INFO: loaded from: classes11.dex */
class CertStatus {
    public static final int UNDETERMINED = 12;
    public static final int UNREVOKED = 11;
    int certStatus = 11;
    Date revocationDate = null;

    public void setRevocationDate(Date date) {
        this.revocationDate = date;
    }

    public void setCertStatus(int i) {
        this.certStatus = i;
    }

    public Date getRevocationDate() {
        return this.revocationDate;
    }

    public int getCertStatus() {
        return this.certStatus;
    }

    CertStatus() {
    }
}
