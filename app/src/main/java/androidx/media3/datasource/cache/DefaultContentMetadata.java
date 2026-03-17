package androidx.media3.datasource.cache;

import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultContentMetadata implements ContentMetadata {
    public static final DefaultContentMetadata IsEnabledMessage = new DefaultContentMetadata(Collections.emptyMap());
    private int FlutterError;
    final Map<String, byte[]> IsEnabledMessageCompanion;

    public DefaultContentMetadata() {
        this(Collections.emptyMap());
    }

    public DefaultContentMetadata(Map<String, byte[]> map) {
        this.IsEnabledMessageCompanion = Collections.unmodifiableMap(map);
    }

    @Override // androidx.media3.datasource.cache.ContentMetadata
    public final String FlutterError(String str, String str2) {
        byte[] bArr = this.IsEnabledMessageCompanion.get(str);
        return bArr != null ? new String(bArr, Charsets.UTF_8) : str2;
    }

    @Override // androidx.media3.datasource.cache.ContentMetadata
    public final long FlutterError(String str) {
        byte[] bArr = this.IsEnabledMessageCompanion.get(str);
        if (bArr != null) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return -1L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return IsEnabledMessage(this.IsEnabledMessageCompanion, ((DefaultContentMetadata) obj).IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        if (this.FlutterError == 0) {
            int iHashCode = 0;
            for (Map.Entry<String, byte[]> entry : this.IsEnabledMessageCompanion.entrySet()) {
                iHashCode += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.FlutterError = iHashCode;
        }
        return this.FlutterError;
    }

    static boolean IsEnabledMessage(Map<String, byte[]> map, Map<String, byte[]> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    static Map<String, byte[]> IsEnabledMessageCompanion(Map<String, byte[]> map, ContentMetadataMutations contentMetadataMutations) {
        byte[] bytes;
        HashMap map2 = new HashMap(map);
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(contentMetadataMutations.ColorUtils));
        for (int i = 0; i < listUnmodifiableList.size(); i++) {
            map2.remove(listUnmodifiableList.get(i));
        }
        HashMap map3 = new HashMap(contentMetadataMutations.IsEnabledMessageCompanion);
        for (Map.Entry entry : map3.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        for (Map.Entry entry2 : Collections.unmodifiableMap(map3).entrySet()) {
            String str = (String) entry2.getKey();
            Object value2 = entry2.getValue();
            if (value2 instanceof Long) {
                bytes = ByteBuffer.allocate(8).putLong(((Long) value2).longValue()).array();
            } else if (value2 instanceof String) {
                bytes = ((String) value2).getBytes(Charsets.UTF_8);
            } else if (value2 instanceof byte[]) {
                bytes = (byte[]) value2;
            } else {
                throw new IllegalArgumentException();
            }
            map2.put(str, bytes);
        }
        return map2;
    }
}
