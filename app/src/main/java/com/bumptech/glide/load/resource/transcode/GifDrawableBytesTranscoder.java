package com.bumptech.glide.load.resource.transcode;

import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bytes.BytesResource;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.util.ByteBufferUtil;

/* JADX INFO: loaded from: classes4.dex */
public class GifDrawableBytesTranscoder implements ResourceTranscoder<GifDrawable, byte[]> {
    @Override // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public final Resource<byte[]> IsEnabledMessage(Resource<GifDrawable> resource, Options options) {
        return new BytesResource(ByteBufferUtil.ColorUtils(resource.FlutterError().IsEnabledMessage.FlutterError.Messages_gKt.IsEnabledMessage().asReadOnlyBuffer()));
    }
}
