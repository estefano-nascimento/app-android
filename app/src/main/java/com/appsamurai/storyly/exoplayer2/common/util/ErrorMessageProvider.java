package com.appsamurai.storyly.exoplayer2.common.util;

import android.util.Pair;
import java.lang.Throwable;

/* JADX INFO: loaded from: classes9.dex */
public interface ErrorMessageProvider<T extends Throwable> {
    Pair<Integer, String> getErrorMessage(T t);
}
