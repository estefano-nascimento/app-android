package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.crypto.Digest;

/* JADX INFO: loaded from: classes11.dex */
final class WOTSPlusParameters {
    private final int digestSize;
    private final int len;
    private final int len1;
    private final int len2;
    private final XMSSOid oid;
    private final ASN1ObjectIdentifier treeDigest;
    private final int winternitzParameter;

    protected final int getWinternitzParameter() {
        return this.winternitzParameter;
    }

    protected final int getTreeDigestSize() {
        return this.digestSize;
    }

    public final ASN1ObjectIdentifier getTreeDigest() {
        return this.treeDigest;
    }

    protected final XMSSOid getOid() {
        return this.oid;
    }

    protected final int getLen2() {
        return this.len2;
    }

    protected final int getLen1() {
        return this.len1;
    }

    protected final int getLen() {
        return this.len;
    }

    protected WOTSPlusParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        if (aSN1ObjectIdentifier == null) {
            throw new NullPointerException("treeDigest == null");
        }
        this.treeDigest = aSN1ObjectIdentifier;
        Digest digest = DigestUtil.getDigest(aSN1ObjectIdentifier);
        int digestSize = XMSSUtil.getDigestSize(digest);
        this.digestSize = digestSize;
        this.winternitzParameter = 16;
        int iCeil = (int) Math.ceil(((double) (digestSize * 8)) / ((double) XMSSUtil.log2(16)));
        this.len1 = iCeil;
        int iLog2 = (XMSSUtil.log2(iCeil * 15) / XMSSUtil.log2(16)) + 1;
        this.len2 = iLog2;
        int i = iCeil + iLog2;
        this.len = i;
        WOTSPlusOid wOTSPlusOidLookup = WOTSPlusOid.lookup(digest.getAlgorithmName(), digestSize, 16, i);
        this.oid = wOTSPlusOidLookup;
        if (wOTSPlusOidLookup != null) {
            return;
        }
        StringBuilder sb = new StringBuilder("cannot find OID for digest algorithm: ");
        sb.append(digest.getAlgorithmName());
        throw new IllegalArgumentException(sb.toString());
    }
}
