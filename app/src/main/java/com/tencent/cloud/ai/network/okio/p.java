package com.tencent.cloud.ai.network.okio;

import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes10.dex */
public final class p extends AbstractList<ByteString> implements RandomAccess {
    public final ByteString[] ColorUtilsCompanion;

    public p(ByteString[] byteStringArr) {
        this.ColorUtilsCompanion = byteStringArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.ColorUtilsCompanion[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.ColorUtilsCompanion.length;
    }
}
