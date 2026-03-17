package br.com.topaz.i;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class i extends LinkedList<String> {
    public boolean a(String str, int i) {
        boolean zAdd = super.add(str);
        if (size() > i) {
            removeFirst();
        }
        return zAdd;
    }
}
