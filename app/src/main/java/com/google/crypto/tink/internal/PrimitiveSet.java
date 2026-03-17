package com.google.crypto.tink.internal;

import com.google.crypto.tink.CryptoFormat;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.util.Bytes;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class PrimitiveSet<P> {
    private final MonitoringAnnotations annotations;
    private final Map<Bytes, List<Entry<P>>> entries;
    private final List<Entry<P>> entriesInKeysetOrder;
    private final Entry<P> primary;
    private final Class<P> primitiveClass;

    public static final class Entry<P> {
        private final P fullPrimitive;
        private final Key key;
        private final int keyId;
        private final String keyTypeUrl;
        private final Bytes outputPrefix;
        private final OutputPrefixType outputPrefixType;
        private final KeyStatusType status;

        private Entry(P p, Bytes bytes, KeyStatusType keyStatusType, OutputPrefixType outputPrefixType, int i, String str, Key key) {
            this.fullPrimitive = p;
            this.outputPrefix = bytes;
            this.status = keyStatusType;
            this.outputPrefixType = outputPrefixType;
            this.keyId = i;
            this.keyTypeUrl = str;
            this.key = key;
        }

        @Nullable
        public final Parameters getParameters() {
            Key key = this.key;
            if (key == null) {
                return null;
            }
            return key.getParameters();
        }

        public final KeyStatusType getStatus() {
            return this.status;
        }

        public final OutputPrefixType getOutputPrefixType() {
            return this.outputPrefixType;
        }

        public final String getKeyTypeUrl() {
            return this.keyTypeUrl;
        }

        public final int getKeyId() {
            return this.keyId;
        }

        public final Key getKey() {
            return this.key;
        }

        public final P getFullPrimitive() {
            return this.fullPrimitive;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bytes getOutputPrefix() {
            return this.outputPrefix;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <P> void storeEntryInPrimitiveSet(Entry<P> entry, Map<Bytes, List<Entry<P>>> map, List<Entry<P>> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(entry);
        List<Entry<P>> listPut = map.put(entry.getOutputPrefix(), Collections.unmodifiableList(arrayList));
        if (listPut != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(listPut);
            arrayList2.add(entry);
            map.put(entry.getOutputPrefix(), Collections.unmodifiableList(arrayList2));
        }
        list.add(entry);
    }

    public final boolean hasAnnotations() {
        return !this.annotations.toMap().isEmpty();
    }

    public final List<Entry<P>> getRawPrimitives() {
        return getPrimitive(CryptoFormat.RAW_PREFIX);
    }

    public final List<Entry<P>> getPrimitive(byte[] bArr) {
        List<Entry<P>> list = this.entries.get(Bytes.copyFrom(bArr));
        return list == null ? Collections.emptyList() : list;
    }

    public final Collection<List<Entry<P>>> getAll() {
        return this.entries.values();
    }

    public final List<Entry<P>> getAllInKeysetOrder() {
        return Collections.unmodifiableList(this.entriesInKeysetOrder);
    }

    private PrimitiveSet(Map<Bytes, List<Entry<P>>> map, List<Entry<P>> list, Entry<P> entry, MonitoringAnnotations monitoringAnnotations, Class<P> cls) {
        this.entries = map;
        this.entriesInKeysetOrder = list;
        this.primary = entry;
        this.primitiveClass = cls;
        this.annotations = monitoringAnnotations;
    }

    public static class Builder<P> {
        private MonitoringAnnotations annotations;
        private Map<Bytes, List<Entry<P>>> entries;
        private final List<Entry<P>> entriesInKeysetOrder;
        private Entry<P> primary;
        private final Class<P> primitiveClass;

        private Builder<P> addEntry(P p, Key key, Keyset.Key key2, boolean z) throws GeneralSecurityException {
            if (this.entries == null) {
                throw new IllegalStateException("addEntry cannot be called after build");
            }
            if (p == null) {
                throw new NullPointerException("`fullPrimitive` must not be null");
            }
            if (key2.getStatus() != KeyStatusType.ENABLED) {
                throw new GeneralSecurityException("only ENABLED key is allowed");
            }
            Entry<P> entry = new Entry<>(p, Bytes.copyFrom(CryptoFormat.getOutputPrefix(key2)), key2.getStatus(), key2.getOutputPrefixType(), key2.getKeyId(), key2.getKeyData().getTypeUrl(), key);
            PrimitiveSet.storeEntryInPrimitiveSet(entry, this.entries, this.entriesInKeysetOrder);
            if (z) {
                if (this.primary != null) {
                    throw new IllegalStateException("you cannot set two primary primitives");
                }
                this.primary = entry;
            }
            return this;
        }

        public Builder<P> addFullPrimitive(P p, Key key, Keyset.Key key2) throws GeneralSecurityException {
            return addEntry(p, key, key2, false);
        }

        public Builder<P> addPrimaryFullPrimitive(P p, Key key, Keyset.Key key2) throws GeneralSecurityException {
            return addEntry(p, key, key2, true);
        }

        public Builder<P> setAnnotations(MonitoringAnnotations monitoringAnnotations) {
            if (this.entries == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build");
            }
            this.annotations = monitoringAnnotations;
            return this;
        }

        public PrimitiveSet<P> build() throws GeneralSecurityException {
            Map<Bytes, List<Entry<P>>> map = this.entries;
            if (map == null) {
                throw new IllegalStateException("build cannot be called twice");
            }
            PrimitiveSet<P> primitiveSet = new PrimitiveSet<>(map, this.entriesInKeysetOrder, this.primary, this.annotations, this.primitiveClass);
            this.entries = null;
            return primitiveSet;
        }

        private Builder(Class<P> cls) {
            this.entries = new HashMap();
            this.entriesInKeysetOrder = new ArrayList();
            this.primitiveClass = cls;
            this.annotations = MonitoringAnnotations.EMPTY;
        }
    }

    public static <P> Builder<P> newBuilder(Class<P> cls) {
        return new Builder<>(cls);
    }

    public final Class<P> getPrimitiveClass() {
        return this.primitiveClass;
    }

    @Nullable
    public final Entry<P> getPrimary() {
        return this.primary;
    }

    public final MonitoringAnnotations getAnnotations() {
        return this.annotations;
    }
}
