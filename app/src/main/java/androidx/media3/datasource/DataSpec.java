package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class DataSpec {
    public final Object ColorUtils;

    @Deprecated
    public final long ColorUtilsCompanion;
    public final byte[] FlutterError;
    public final int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    public final String Messages_gKt;
    public final long ToggleMessage;
    public final long ToggleMessageCompanion;
    public final Uri WakelockPlusApi;
    public final Map<String, String> WakelockPlusApiCompanion;
    public final long WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface HttpMethod {
    }

    /* synthetic */ DataSpec(Uri uri, long j, int i, byte[] bArr, Map map, long j2, long j3, String str, int i2, Object obj, byte b) {
        this(uri, j, i, bArr, map, j2, j3, str, i2, obj);
    }

    static {
        MediaLibraryInfo.FlutterError("media3.datasource");
    }

    public static final class Builder {
        public String ColorUtils;
        public byte[] ColorUtilsCompanion;
        public int FlutterError;
        public Map<String, String> IsEnabledMessage;
        public int IsEnabledMessageCompanion;
        private Object Messages_gKt;
        public Uri ToggleMessage;
        public long ToggleMessageCompanion;
        public long WakelockPlusApi;
        public long WakelockPlusApiCompanion;

        public /* synthetic */ Builder(DataSpec dataSpec, byte b) {
            this(dataSpec);
        }

        public Builder() {
            this.IsEnabledMessageCompanion = 1;
            this.IsEnabledMessage = Collections.emptyMap();
            this.WakelockPlusApi = -1L;
        }

        private Builder(DataSpec dataSpec) {
            this.ToggleMessage = dataSpec.WakelockPlusApi;
            this.ToggleMessageCompanion = dataSpec.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.IsEnabledMessageCompanion = dataSpec.IsEnabledMessageCompanion;
            this.ColorUtilsCompanion = dataSpec.FlutterError;
            this.IsEnabledMessage = dataSpec.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = dataSpec.ToggleMessage;
            this.WakelockPlusApi = dataSpec.ToggleMessageCompanion;
            this.ColorUtils = dataSpec.Messages_gKt;
            this.FlutterError = dataSpec.IsEnabledMessage;
            this.Messages_gKt = dataSpec.ColorUtils;
        }

        public final DataSpec ColorUtils() {
            Assertions.FlutterError(this.ToggleMessage, "The uri must be set.");
            return new DataSpec(this.ToggleMessage, this.ToggleMessageCompanion, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.WakelockPlusApiCompanion, this.WakelockPlusApi, this.ColorUtils, this.FlutterError, this.Messages_gKt, (byte) 0);
        }
    }

    public static String ColorUtilsCompanion(int i) {
        if (i == 1) {
            return "GET";
        }
        if (i == 2) {
            return "POST";
        }
        if (i == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public DataSpec(Uri uri) {
        this(uri, 0L, -1L);
    }

    public DataSpec(Uri uri, long j, long j2) {
        this(uri, j, j2, (byte) 0);
    }

    @Deprecated
    private DataSpec(Uri uri, long j, long j2, byte b) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j, j2, null, 0, null);
    }

    DataSpec(Uri uri, long j, int i, byte[] bArr, Map<String, String> map, long j2, long j3, String str, int i2, Object obj) {
        byte[] bArr2 = bArr;
        long j4 = j + j2;
        Assertions.ColorUtilsCompanion(j4 >= 0);
        Assertions.ColorUtilsCompanion(j2 >= 0);
        Assertions.ColorUtilsCompanion(j3 > 0 || j3 == -1);
        this.WakelockPlusApi = (Uri) Assertions.FlutterError(uri);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j;
        this.IsEnabledMessageCompanion = i;
        this.FlutterError = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.WakelockPlusApiCompanion = Collections.unmodifiableMap(new HashMap(map));
        this.ToggleMessage = j2;
        this.ColorUtilsCompanion = j4;
        this.ToggleMessageCompanion = j3;
        this.Messages_gKt = str;
        this.IsEnabledMessage = i2;
        this.ColorUtils = obj;
    }

    public final String ColorUtilsCompanion() {
        int i = this.IsEnabledMessageCompanion;
        if (i == 1) {
            return "GET";
        }
        if (i == 2) {
            return "POST";
        }
        if (i == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public final DataSpec IsEnabledMessage(long j, long j2) {
        return (j == 0 && this.ToggleMessageCompanion == j2) ? this : new DataSpec(this.WakelockPlusApi, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.IsEnabledMessageCompanion, this.FlutterError, this.WakelockPlusApiCompanion, this.ToggleMessage + j, j2, this.Messages_gKt, this.IsEnabledMessage, this.ColorUtils);
    }

    public final DataSpec FlutterError(Map<String, String> map) {
        HashMap map2 = new HashMap(this.WakelockPlusApiCompanion);
        map2.putAll(map);
        return new DataSpec(this.WakelockPlusApi, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.IsEnabledMessageCompanion, this.FlutterError, map2, this.ToggleMessage, this.ToggleMessageCompanion, this.Messages_gKt, this.IsEnabledMessage, this.ColorUtils);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataSpec[");
        sb.append(ColorUtilsCompanion());
        sb.append(" ");
        sb.append(this.WakelockPlusApi);
        sb.append(", ");
        sb.append(this.ToggleMessage);
        sb.append(", ");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", ");
        sb.append(this.Messages_gKt);
        sb.append(", ");
        sb.append(this.IsEnabledMessage);
        sb.append("]");
        return sb.toString();
    }
}
