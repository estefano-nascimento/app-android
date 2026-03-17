package com.bumptech.glide.provider;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ImageHeaderParserRegistry {
    public final List<ImageHeaderParser> FlutterError = new ArrayList();

    public final List<ImageHeaderParser> IsEnabledMessageCompanion() {
        List<ImageHeaderParser> list;
        synchronized (this) {
            list = this.FlutterError;
        }
        return list;
    }
}
