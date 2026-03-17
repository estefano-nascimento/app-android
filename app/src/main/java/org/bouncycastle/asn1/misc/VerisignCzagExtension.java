package org.bouncycastle.asn1.misc;

import org.bouncycastle.asn1.ASN1IA5String;
import org.bouncycastle.asn1.DERIA5String;

/* JADX INFO: loaded from: classes11.dex */
public class VerisignCzagExtension extends DERIA5String {
    @Override // org.bouncycastle.asn1.ASN1IA5String
    public String toString() {
        StringBuilder sb = new StringBuilder("VerisignCzagExtension: ");
        sb.append(getString());
        return sb.toString();
    }

    public VerisignCzagExtension(ASN1IA5String aSN1IA5String) {
        super(aSN1IA5String.getString());
    }
}
