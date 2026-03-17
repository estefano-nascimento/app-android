package org.bouncycastle.jce;

import java.security.cert.CertStoreParameters;
import java.util.Collection;

/* JADX INFO: loaded from: classes11.dex */
public class MultiCertStoreParameters implements CertStoreParameters {
    private Collection certStores;
    private boolean searchAllStores;

    @Override // java.security.cert.CertStoreParameters
    public Object clone() {
        return this;
    }

    public boolean getSearchAllStores() {
        return this.searchAllStores;
    }

    public Collection getCertStores() {
        return this.certStores;
    }

    public MultiCertStoreParameters(Collection collection, boolean z) {
        this.certStores = collection;
        this.searchAllStores = z;
    }

    public MultiCertStoreParameters(Collection collection) {
        this(collection, true);
    }
}
