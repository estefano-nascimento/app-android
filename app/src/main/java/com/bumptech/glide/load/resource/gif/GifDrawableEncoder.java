package com.bumptech.glide.load.resource.gif;

import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class GifDrawableEncoder implements ResourceEncoder<GifDrawable> {
    @Override // com.bumptech.glide.load.Encoder
    public /* synthetic */ boolean encode(Object obj, File file, Options options) {
        return FlutterError((Resource) obj, file);
    }

    @Override // com.bumptech.glide.load.ResourceEncoder
    public final EncodeStrategy IsEnabledMessageCompanion(Options options) {
        return EncodeStrategy.SOURCE;
    }

    private static boolean FlutterError(Resource<GifDrawable> resource, File file) throws Throwable {
        try {
            ByteBufferUtil.ColorUtilsCompanion(resource.FlutterError().IsEnabledMessage.FlutterError.Messages_gKt.IsEnabledMessage().asReadOnlyBuffer(), file);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
