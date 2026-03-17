package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class UnitBitmapDecoder implements ResourceDecoder<Bitmap, Bitmap> {
    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ Resource<Bitmap> IsEnabledMessageCompanion(Bitmap bitmap, int i, int i2, Options options) throws IOException {
        return new NonOwnedBitmapResource(bitmap);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* bridge */ /* synthetic */ boolean IsEnabledMessageCompanion(Bitmap bitmap, Options options) throws IOException {
        return true;
    }

    static final class NonOwnedBitmapResource implements Resource<Bitmap> {
        private final Bitmap IsEnabledMessageCompanion;

        @Override // com.bumptech.glide.load.engine.Resource
        public final void IsEnabledMessage() {
        }

        NonOwnedBitmapResource(Bitmap bitmap) {
            this.IsEnabledMessageCompanion = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public final Class<Bitmap> ColorUtilsCompanion() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public final int IsEnabledMessageCompanion() {
            return Util.IsEnabledMessage(this.IsEnabledMessageCompanion);
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public final /* bridge */ /* synthetic */ Bitmap FlutterError() {
            return this.IsEnabledMessageCompanion;
        }
    }
}
