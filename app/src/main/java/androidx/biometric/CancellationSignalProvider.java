package androidx.biometric;

import androidx.core.os.CancellationSignal;

/* JADX INFO: loaded from: classes6.dex */
class CancellationSignalProvider {
    CancellationSignal ColorUtilsCompanion;
    final Injector FlutterError = new Injector() { // from class: androidx.biometric.CancellationSignalProvider.1
        @Override // androidx.biometric.CancellationSignalProvider.Injector
        public final android.os.CancellationSignal IsEnabledMessageCompanion() {
            return Api16Impl.ColorUtilsCompanion();
        }

        @Override // androidx.biometric.CancellationSignalProvider.Injector
        public final CancellationSignal IsEnabledMessage() {
            return new CancellationSignal();
        }
    };
    android.os.CancellationSignal IsEnabledMessageCompanion;

    interface Injector {
        CancellationSignal IsEnabledMessage();

        android.os.CancellationSignal IsEnabledMessageCompanion();
    }

    CancellationSignalProvider() {
    }

    static class Api16Impl {
        private Api16Impl() {
        }

        static android.os.CancellationSignal ColorUtilsCompanion() {
            return new android.os.CancellationSignal();
        }

        static void IsEnabledMessageCompanion(android.os.CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }
    }
}
