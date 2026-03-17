package org.bouncycastle.x509;

import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes11.dex */
public class X509CollectionStoreParameters implements X509StoreParameters {
    private Collection collection;

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("X509CollectionStoreParameters: [\n");
        StringBuilder sb = new StringBuilder("  collection: ");
        sb.append(this.collection);
        sb.append(Global.NEWLINE);
        stringBuffer.append(sb.toString());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public Collection getCollection() {
        return new ArrayList(this.collection);
    }

    public Object clone() {
        return new X509CollectionStoreParameters(this.collection);
    }

    public X509CollectionStoreParameters(Collection collection) {
        if (collection == null) {
            throw new NullPointerException("collection cannot be null");
        }
        this.collection = collection;
    }
}
