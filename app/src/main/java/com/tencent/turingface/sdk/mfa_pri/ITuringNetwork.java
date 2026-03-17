package com.tencent.turingface.sdk.mfa_pri;

import com.tencent.turingface.sdk.mfa_pri.wmqhz;

/* JADX INFO: loaded from: classes10.dex */
public interface ITuringNetwork extends wmqhz {

    public static class Resp extends wmqhz.spXPg {
        public Resp(int i, byte[] bArr) {
            super(i, bArr);
        }
    }

    @Override // com.tencent.turingface.sdk.mfa_pri.wmqhz
    Resp onHttpPost(byte[] bArr);

    @Override // com.tencent.turingface.sdk.mfa_pri.wmqhz
    /* synthetic */ wmqhz.spXPg onHttpPost(byte[] bArr);
}
