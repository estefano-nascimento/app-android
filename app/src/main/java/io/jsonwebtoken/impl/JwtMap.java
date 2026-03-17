package io.jsonwebtoken.impl;

import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class JwtMap implements Map<String, Object> {
    private final Map<String, Object> ColorUtilsCompanion = new LinkedHashMap();

    protected final Object ColorUtils(String str, Date date) {
        if (date == null) {
            return this.ColorUtilsCompanion.remove(str);
        }
        return this.ColorUtilsCompanion.put(str, Long.valueOf(date.getTime() / 1000));
    }

    @Override // java.util.Map
    public int size() {
        return this.ColorUtilsCompanion.size();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.ColorUtilsCompanion.isEmpty();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.ColorUtilsCompanion.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.ColorUtilsCompanion.containsValue(obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.ColorUtilsCompanion.get(obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public Object put(String str, Object obj) {
        if (obj == null) {
            return this.ColorUtilsCompanion.remove(str);
        }
        return this.ColorUtilsCompanion.put(str, obj);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return this.ColorUtilsCompanion.remove(obj);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends Object> map) {
        if (map == null) {
            return;
        }
        for (String str : map.keySet()) {
            put(str, map.get(str));
        }
    }

    @Override // java.util.Map
    public void clear() {
        this.ColorUtilsCompanion.clear();
    }

    @Override // java.util.Map
    public Set<String> keySet() {
        return this.ColorUtilsCompanion.keySet();
    }

    @Override // java.util.Map
    public Collection<Object> values() {
        return this.ColorUtilsCompanion.values();
    }

    @Override // java.util.Map
    public Set<Map.Entry<String, Object>> entrySet() {
        return this.ColorUtilsCompanion.entrySet();
    }

    public String toString() {
        return this.ColorUtilsCompanion.toString();
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.ColorUtilsCompanion.hashCode();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.ColorUtilsCompanion.equals(obj);
    }
}
