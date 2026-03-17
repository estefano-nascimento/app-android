package com.tencent.turingface.sdk.mfa_pri;

/* JADX INFO: loaded from: classes10.dex */
public interface wmqhz {

    public static class spXPg {
        public final byte[] data;
        public final int errCode;

        public spXPg(int i, byte[] bArr) {
            if (i != 0 && (i > -1000 || i < -9999)) {
                i = -9999;
            }
            this.errCode = i;
            this.data = bArr;
        }
    }

    spXPg onHttpPost(byte[] bArr);
}
