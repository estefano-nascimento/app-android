package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.Poolable;
import com.bumptech.glide.util.Util;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
abstract class BaseKeyPool<T extends Poolable> {
    final Queue<T> FlutterError = Util.IsEnabledMessageCompanion(20);

    abstract T ColorUtils();

    BaseKeyPool() {
    }
}
