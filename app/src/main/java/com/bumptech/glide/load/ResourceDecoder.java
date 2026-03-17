package com.bumptech.glide.load;

import com.bumptech.glide.load.engine.Resource;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface ResourceDecoder<T, Z> {
    Resource<Z> IsEnabledMessageCompanion(T t, int i, int i2, Options options) throws IOException;

    boolean IsEnabledMessageCompanion(T t, Options options) throws IOException;
}
