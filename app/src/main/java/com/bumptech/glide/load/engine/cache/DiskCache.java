package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.Key;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public interface DiskCache {

    public interface Factory {
        DiskCache ColorUtils();
    }

    public interface Writer {
        boolean IsEnabledMessage(File file);
    }

    File ColorUtils(Key key);

    void FlutterError(Key key, Writer writer);
}
