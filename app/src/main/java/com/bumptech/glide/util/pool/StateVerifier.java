package com.bumptech.glide.util.pool;

/* JADX INFO: loaded from: classes4.dex */
public abstract class StateVerifier {
    abstract void ColorUtilsCompanion(boolean z);

    public abstract void IsEnabledMessageCompanion();

    /* synthetic */ StateVerifier(byte b) {
        this();
    }

    public static StateVerifier IsEnabledMessage() {
        return new DefaultStateVerifier();
    }

    private StateVerifier() {
    }

    static class DefaultStateVerifier extends StateVerifier {
        private volatile boolean IsEnabledMessageCompanion;

        DefaultStateVerifier() {
            super((byte) 0);
        }

        @Override // com.bumptech.glide.util.pool.StateVerifier
        public final void IsEnabledMessageCompanion() {
            if (this.IsEnabledMessageCompanion) {
                throw new IllegalStateException("Already released");
            }
        }

        @Override // com.bumptech.glide.util.pool.StateVerifier
        public final void ColorUtilsCompanion(boolean z) {
            this.IsEnabledMessageCompanion = z;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class DebugStateVerifier extends StateVerifier {
        private volatile RuntimeException FlutterError;

        DebugStateVerifier() {
            super((byte) 0);
        }

        @Override // com.bumptech.glide.util.pool.StateVerifier
        public final void IsEnabledMessageCompanion() {
            if (this.FlutterError != null) {
                throw new IllegalStateException("Already released", this.FlutterError);
            }
        }

        @Override // com.bumptech.glide.util.pool.StateVerifier
        final void ColorUtilsCompanion(boolean z) {
            this.FlutterError = z ? new RuntimeException("Released") : null;
        }
    }
}
