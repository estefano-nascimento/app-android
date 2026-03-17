package io.jsonwebtoken.lang;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class Collections {
    private Collections() {
    }

    public static List IsEnabledMessageCompanion(Object obj) {
        return java.util.Arrays.asList(Objects.IsEnabledMessageCompanion(obj));
    }

    static class EnumerationIterator<E> implements Iterator<E> {
        private Enumeration<E> ColorUtilsCompanion;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.ColorUtilsCompanion.hasMoreElements();
        }

        @Override // java.util.Iterator
        public E next() {
            return this.ColorUtilsCompanion.nextElement();
        }

        @Override // java.util.Iterator
        public void remove() throws UnsupportedOperationException {
            throw new UnsupportedOperationException("Not supported");
        }
    }
}
