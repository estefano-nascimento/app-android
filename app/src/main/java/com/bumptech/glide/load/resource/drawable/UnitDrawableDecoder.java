package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class UnitDrawableDecoder implements ResourceDecoder<Drawable, Drawable> {
    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* bridge */ /* synthetic */ Resource<Drawable> IsEnabledMessageCompanion(Drawable drawable, int i, int i2, Options options) throws IOException {
        return NonOwnedDrawableResource.IsEnabledMessageCompanion(drawable);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* bridge */ /* synthetic */ boolean IsEnabledMessageCompanion(Drawable drawable, Options options) throws IOException {
        return true;
    }
}
