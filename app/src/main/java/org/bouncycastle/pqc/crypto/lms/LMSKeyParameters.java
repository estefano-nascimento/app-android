package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.util.Encodable;

/* JADX INFO: loaded from: classes11.dex */
public abstract class LMSKeyParameters extends AsymmetricKeyParameter implements Encodable {
    public abstract byte[] getEncoded() throws IOException;

    protected LMSKeyParameters(boolean z) {
        super(z);
    }
}
