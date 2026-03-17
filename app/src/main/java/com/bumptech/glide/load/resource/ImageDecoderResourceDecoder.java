package com.bumptech.glide.load.resource;

import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;
import com.facetec.sdk.af$$ExternalSyntheticApiModelOutline0;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ImageDecoderResourceDecoder<T> implements ResourceDecoder<ImageDecoder.Source, T> {
    final HardwareConfigState ColorUtilsCompanion = HardwareConfigState.FlutterError();

    protected abstract Resource<T> oO_(ImageDecoder.Source source, ImageDecoder$OnHeaderDecodedListener imageDecoder$OnHeaderDecodedListener) throws IOException;

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ Resource IsEnabledMessageCompanion(ImageDecoder.Source source, int i, int i2, Options options) throws IOException {
        return oN_(af$$ExternalSyntheticApiModelOutline0.m((Object) source), i, i2, options);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ boolean IsEnabledMessageCompanion(ImageDecoder.Source source, Options options) throws IOException {
        af$$ExternalSyntheticApiModelOutline0.m((Object) source);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.bumptech.glide.load.engine.Resource<T> oN_(android.graphics.ImageDecoder.Source r10, final int r11, final int r12, com.bumptech.glide.load.Options r13) throws java.io.IOException {
        /*
            r9 = this;
            com.bumptech.glide.load.Option<com.bumptech.glide.load.DecodeFormat> r0 = com.bumptech.glide.load.resource.bitmap.Downsampler.IsEnabledMessage
            androidx.collection.ArrayMap<com.bumptech.glide.load.Option<?>, java.lang.Object> r1 = r13.IsEnabledMessage
            boolean r1 = r1.containsKey(r0)
            if (r1 == 0) goto L11
            androidx.collection.ArrayMap<com.bumptech.glide.load.Option<?>, java.lang.Object> r1 = r13.IsEnabledMessage
            java.lang.Object r0 = r1.get(r0)
            goto L13
        L11:
            T r0 = r0.FlutterError
        L13:
            r6 = r0
            com.bumptech.glide.load.DecodeFormat r6 = (com.bumptech.glide.load.DecodeFormat) r6
            com.bumptech.glide.load.Option<com.bumptech.glide.load.resource.bitmap.DownsampleStrategy> r0 = com.bumptech.glide.load.resource.bitmap.DownsampleStrategy.WakelockPlusApi
            androidx.collection.ArrayMap<com.bumptech.glide.load.Option<?>, java.lang.Object> r1 = r13.IsEnabledMessage
            boolean r1 = r1.containsKey(r0)
            if (r1 == 0) goto L27
            androidx.collection.ArrayMap<com.bumptech.glide.load.Option<?>, java.lang.Object> r1 = r13.IsEnabledMessage
            java.lang.Object r0 = r1.get(r0)
            goto L29
        L27:
            T r0 = r0.FlutterError
        L29:
            r7 = r0
            com.bumptech.glide.load.resource.bitmap.DownsampleStrategy r7 = (com.bumptech.glide.load.resource.bitmap.DownsampleStrategy) r7
            com.bumptech.glide.load.Option<java.lang.Boolean> r0 = com.bumptech.glide.load.resource.bitmap.Downsampler.FlutterError
            androidx.collection.ArrayMap<com.bumptech.glide.load.Option<?>, java.lang.Object> r1 = r13.IsEnabledMessage
            boolean r1 = r1.containsKey(r0)
            if (r1 == 0) goto L3d
            androidx.collection.ArrayMap<com.bumptech.glide.load.Option<?>, java.lang.Object> r1 = r13.IsEnabledMessage
            java.lang.Object r0 = r1.get(r0)
            goto L3f
        L3d:
            T r0 = r0.FlutterError
        L3f:
            if (r0 == 0) goto L5e
            com.bumptech.glide.load.Option<java.lang.Boolean> r0 = com.bumptech.glide.load.resource.bitmap.Downsampler.FlutterError
            androidx.collection.ArrayMap<com.bumptech.glide.load.Option<?>, java.lang.Object> r1 = r13.IsEnabledMessage
            boolean r1 = r1.containsKey(r0)
            if (r1 == 0) goto L52
            androidx.collection.ArrayMap<com.bumptech.glide.load.Option<?>, java.lang.Object> r1 = r13.IsEnabledMessage
            java.lang.Object r0 = r1.get(r0)
            goto L54
        L52:
            T r0 = r0.FlutterError
        L54:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5e
            r0 = 1
            goto L5f
        L5e:
            r0 = 0
        L5f:
            r5 = r0
            com.bumptech.glide.load.Option<com.bumptech.glide.load.PreferredColorSpace> r0 = com.bumptech.glide.load.resource.bitmap.Downsampler.ToggleMessage
            androidx.collection.ArrayMap<com.bumptech.glide.load.Option<?>, java.lang.Object> r1 = r13.IsEnabledMessage
            boolean r1 = r1.containsKey(r0)
            if (r1 == 0) goto L71
            androidx.collection.ArrayMap<com.bumptech.glide.load.Option<?>, java.lang.Object> r13 = r13.IsEnabledMessage
            java.lang.Object r13 = r13.get(r0)
            goto L73
        L71:
            T r13 = r0.FlutterError
        L73:
            r8 = r13
            com.bumptech.glide.load.PreferredColorSpace r8 = (com.bumptech.glide.load.PreferredColorSpace) r8
            com.bumptech.glide.load.resource.ImageDecoderResourceDecoder$1 r13 = new com.bumptech.glide.load.resource.ImageDecoderResourceDecoder$1
            r1 = r13
            r2 = r9
            r3 = r11
            r4 = r12
            r1.<init>()
            com.bumptech.glide.load.engine.Resource r10 = r9.oO_(r10, r13)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.ImageDecoderResourceDecoder.oN_(android.graphics.ImageDecoder$Source, int, int, com.bumptech.glide.load.Options):com.bumptech.glide.load.engine.Resource");
    }
}
