package io.jsonwebtoken.lang;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class Maps {

    public interface MapBuilder<K, V> {
    }

    private Maps() {
    }

    static class HashMapBuilder<K, V> implements MapBuilder<K, V> {
        private final Map<K, V> FlutterError = new HashMap();

        private HashMapBuilder() {
        }
    }
}
