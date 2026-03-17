package com.tencent.turingcam;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes10.dex */
public class UMDtK<E> {
    public final int a;
    public final LinkedList<E> b = new LinkedList<>();

    public UMDtK(int i) {
        this.a = i;
    }

    public void a(E e) {
        if (this.b.size() >= this.a) {
            this.b.poll();
        }
        this.b.offer(e);
    }
}
