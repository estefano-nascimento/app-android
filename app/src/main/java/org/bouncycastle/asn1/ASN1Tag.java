package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes5.dex */
final class ASN1Tag {
    private final int tagClass;
    private final int tagNumber;

    final int getTagNumber() {
        return this.tagNumber;
    }

    final int getTagClass() {
        return this.tagClass;
    }

    static ASN1Tag create(int i, int i2) {
        return new ASN1Tag(i, i2);
    }

    private ASN1Tag(int i, int i2) {
        this.tagClass = i;
        this.tagNumber = i2;
    }
}
