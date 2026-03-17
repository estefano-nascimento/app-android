package br.com.xpinc.platform.data;

import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R*\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/platform/data/PlatformProviderCache;", "", "", "clear", "()V", "Lkotlin/Pair;", "", "getNotifyValue", "()Lkotlin/Pair;", "setNotifyValue", "(Lkotlin/Pair;)V", "notifyValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PlatformProviderCache {
    void clear();

    Pair<String, Object> getNotifyValue();

    void setNotifyValue(Pair<String, ? extends Object> pair);
}
