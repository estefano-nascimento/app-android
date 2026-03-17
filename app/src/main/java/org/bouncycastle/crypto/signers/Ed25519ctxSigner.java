package org.bouncycastle.crypto.signers;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.bouncycastle.math.ec.rfc8032.Ed25519;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class Ed25519ctxSigner implements Signer {
    private final Buffer buffer = new Buffer(null);
    private final byte[] context;
    private boolean forSigning;
    private Ed25519PrivateKeyParameters privateKey;
    private Ed25519PublicKeyParameters publicKey;

    @Override // org.bouncycastle.crypto.Signer
    public boolean verifySignature(byte[] bArr) {
        Ed25519PublicKeyParameters ed25519PublicKeyParameters;
        if (this.forSigning || (ed25519PublicKeyParameters = this.publicKey) == null) {
            throw new IllegalStateException("Ed25519ctxSigner not initialised for verification");
        }
        return this.buffer.verifySignature(ed25519PublicKeyParameters, this.context, bArr);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static class Buffer extends ByteArrayOutputStream {
        boolean verifySignature(Ed25519PublicKeyParameters ed25519PublicKeyParameters, byte[] bArr, byte[] bArr2) {
            synchronized (this) {
                if (64 != bArr2.length) {
                    reset();
                    return false;
                }
                boolean zVerify = Ed25519.verify(bArr2, 0, ed25519PublicKeyParameters.getEncoded(), 0, bArr, this.buf, 0, this.count);
                reset();
                return zVerify;
            }
        }

        @Override // java.io.ByteArrayOutputStream
        public void reset() {
            synchronized (this) {
                Arrays.fill(this.buf, 0, this.count, (byte) 0);
                this.count = 0;
            }
        }

        byte[] generateSignature(Ed25519PrivateKeyParameters ed25519PrivateKeyParameters, byte[] bArr) {
            byte[] bArr2;
            synchronized (this) {
                bArr2 = new byte[64];
                ed25519PrivateKeyParameters.sign(1, bArr, this.buf, 0, this.count, bArr2, 0);
                reset();
            }
            return bArr2;
        }

        /* synthetic */ Buffer(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Buffer() {
        }
    }

    @Override // org.bouncycastle.crypto.Signer
    public void update(byte[] bArr, int i, int i2) throws IOException {
        this.buffer.write(bArr, i, i2);
    }

    @Override // org.bouncycastle.crypto.Signer
    public void update(byte b) throws IOException {
        this.buffer.write(b);
    }

    @Override // org.bouncycastle.crypto.Signer
    public void reset() {
        this.buffer.reset();
    }

    @Override // org.bouncycastle.crypto.Signer
    public void init(boolean z, CipherParameters cipherParameters) {
        this.forSigning = z;
        if (z) {
            this.privateKey = (Ed25519PrivateKeyParameters) cipherParameters;
            this.publicKey = null;
        } else {
            this.privateKey = null;
            this.publicKey = (Ed25519PublicKeyParameters) cipherParameters;
        }
        reset();
    }

    /* JADX INFO: renamed from: org.bouncycastle.crypto.signers.Ed25519ctxSigner$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static int ColorUtils;
        public static int IsEnabledMessage;

        public static int IsEnabledMessage() {
            int i = ColorUtils;
            int i2 = i % 9560212;
            ColorUtils = i + 1;
            if (i2 != 0) {
                return IsEnabledMessage;
            }
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            IsEnabledMessage = iMaxMemory;
            return iMaxMemory;
        }
    }

    @Override // org.bouncycastle.crypto.Signer
    public byte[] generateSignature() {
        Ed25519PrivateKeyParameters ed25519PrivateKeyParameters;
        if (!this.forSigning || (ed25519PrivateKeyParameters = this.privateKey) == null) {
            throw new IllegalStateException("Ed25519ctxSigner not initialised for signature generation.");
        }
        return this.buffer.generateSignature(ed25519PrivateKeyParameters, this.context);
    }

    public Ed25519ctxSigner(byte[] bArr) {
        this.context = Arrays.clone(bArr);
    }
}
