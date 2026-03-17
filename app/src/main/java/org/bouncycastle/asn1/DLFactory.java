package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes11.dex */
class DLFactory {
    static final DLSequence EMPTY_SEQUENCE = new DLSequence();
    static final DLSet EMPTY_SET = new DLSet();

    static DLSet createSet(ASN1EncodableVector aSN1EncodableVector) {
        return aSN1EncodableVector.size() <= 0 ? EMPTY_SET : new DLSet(aSN1EncodableVector);
    }

    static DLSequence createSequence(ASN1EncodableVector aSN1EncodableVector) {
        return aSN1EncodableVector.size() <= 0 ? EMPTY_SEQUENCE : new DLSequence(aSN1EncodableVector);
    }

    DLFactory() {
    }
}
