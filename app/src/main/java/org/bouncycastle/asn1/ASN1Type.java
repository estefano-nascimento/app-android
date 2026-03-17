package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes5.dex */
abstract class ASN1Type {
    final Class javaClass;

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    final Class getJavaClass() {
        return this.javaClass;
    }

    ASN1Type(Class cls) {
        this.javaClass = cls;
    }
}
