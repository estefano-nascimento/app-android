package androidx.camera.core;

import androidx.camera.core.ImageProxy;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
final class ImageProxyDownsampler {

    enum DownsamplingMethod {
        NEAREST_NEIGHBOR,
        AVERAGING
    }

    private ImageProxyDownsampler() {
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageProxyDownsampler$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[DownsamplingMethod.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[DownsamplingMethod.NEAREST_NEIGHBOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[DownsamplingMethod.AVERAGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static final class ForwardingImageProxyImpl extends ForwardingImageProxy {
        private final ImageProxy.PlaneProxy[] ColorUtils;
        private final int ColorUtilsCompanion;
        private final int IsEnabledMessage;

        @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
        public final int ToggleMessage() {
            int i;
            synchronized (this) {
                i = this.ColorUtilsCompanion;
            }
            return i;
        }

        @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
        public final int IsEnabledMessageCompanion() {
            int i;
            synchronized (this) {
                i = this.IsEnabledMessage;
            }
            return i;
        }

        @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
        public final ImageProxy.PlaneProxy[] FlutterError() {
            ImageProxy.PlaneProxy[] planeProxyArr;
            synchronized (this) {
                planeProxyArr = this.ColorUtils;
            }
            return planeProxyArr;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageProxyDownsampler$1, reason: invalid class name */
    class AnonymousClass1 implements ImageProxy.PlaneProxy {
        final /* synthetic */ int ColorUtilsCompanion;
        final /* synthetic */ int FlutterError;
        final ByteBuffer IsEnabledMessageCompanion;

        @Override // androidx.camera.core.ImageProxy.PlaneProxy
        public final int FlutterError() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.camera.core.ImageProxy.PlaneProxy
        public final int ColorUtils() {
            return this.FlutterError;
        }

        @Override // androidx.camera.core.ImageProxy.PlaneProxy
        public final ByteBuffer IsEnabledMessage() {
            return this.IsEnabledMessageCompanion;
        }
    }
}
