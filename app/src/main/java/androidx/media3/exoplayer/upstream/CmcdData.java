package androidx.media3.exoplayer.upstream;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Joiner;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.UnmodifiableIterator;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class CmcdData {
    private static final Joiner ColorUtilsCompanion = Joiner.on(",");
    private final CmcdObject ColorUtils;
    private final CmcdStatus FlutterError;
    private final CmcdSession IsEnabledMessage;
    private final CmcdRequest IsEnabledMessageCompanion;
    private final int ToggleMessage;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ObjectType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamingFormat {
    }

    /* synthetic */ CmcdData(CmcdObject cmcdObject, CmcdRequest cmcdRequest, CmcdSession cmcdSession, CmcdStatus cmcdStatus, int i, byte b) {
        this(cmcdObject, cmcdRequest, cmcdSession, cmcdStatus, i);
    }

    public static final class Factory {
        private static final Pattern ColorUtils = Pattern.compile(".*-.*");
        private final float ArtificialStackFrames;
        public long ColorUtilsCompanion;
        public String FlutterError;
        public String IsEnabledMessage;
        public String IsEnabledMessageCompanion;
        private final boolean Messages_gKt;
        private final long ToggleMessage;
        private final CmcdConfiguration ToggleMessageCompanion;
        private final boolean WakelockPlusApi;
        private final String WakelockPlusApiCodec;
        private final boolean WakelockPlusApiCompanion;
        private final ExoTrackSelection WakelockPlusApiCompanionExternalSyntheticLambda0;

        public Factory(CmcdConfiguration cmcdConfiguration, ExoTrackSelection exoTrackSelection, long j, float f, String str, boolean z, boolean z2, boolean z3) {
            Assertions.ColorUtilsCompanion(j >= 0);
            Assertions.ColorUtilsCompanion(f == -3.4028235E38f || f > 0.0f);
            this.ToggleMessageCompanion = cmcdConfiguration;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = exoTrackSelection;
            this.ToggleMessage = j;
            this.ArtificialStackFrames = f;
            this.WakelockPlusApiCodec = str;
            this.WakelockPlusApiCompanion = z;
            this.Messages_gKt = z2;
            this.WakelockPlusApi = z3;
            this.ColorUtilsCompanion = C.TIME_UNSET;
        }

        public static String ColorUtils(ExoTrackSelection exoTrackSelection) {
            Assertions.ColorUtilsCompanion(exoTrackSelection != null);
            int iIsEnabledMessageCompanion = MimeTypes.IsEnabledMessageCompanion(exoTrackSelection.WakelockPlusApiCompanion().MediaBrowserCompatApi21Impl);
            if (iIsEnabledMessageCompanion == -1) {
                iIsEnabledMessageCompanion = MimeTypes.IsEnabledMessageCompanion(exoTrackSelection.WakelockPlusApiCompanion().IPostMessageService_Parcel);
            }
            if (iIsEnabledMessageCompanion == 1) {
                return "a";
            }
            if (iIsEnabledMessageCompanion == 2) {
                return "v";
            }
            return null;
        }

        public final CmcdData IsEnabledMessageCompanion() {
            ImmutableListMultimap<String, String> immutableListMultimapColorUtilsCompanion = this.ToggleMessageCompanion.ColorUtils.ColorUtilsCompanion();
            UnmodifiableIterator<String> it = immutableListMultimapColorUtilsCompanion.keySet().iterator();
            while (it.hasNext()) {
                ColorUtilsCompanion(immutableListMultimapColorUtilsCompanion.get(it.next()));
            }
            int iFlutterError = Util.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion().IEngagementSignalsCallbackStubProxy, 1000);
            CmcdObject.Builder builder = new CmcdObject.Builder();
            String str = this.FlutterError;
            boolean z = true;
            byte b = 0;
            if (!(str != null && str.equals("i"))) {
                if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                    Assertions.ColorUtilsCompanion(iFlutterError >= 0 || iFlutterError == -2147483647);
                    builder.IsEnabledMessage = iFlutterError;
                }
                if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                    TrackGroup trackGroupToggleMessageCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion();
                    int iMax = this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion().IEngagementSignalsCallbackStubProxy;
                    for (int i = 0; i < trackGroupToggleMessageCompanion.IsEnabledMessage; i++) {
                        iMax = Math.max(iMax, trackGroupToggleMessageCompanion.IsEnabledMessageCompanion[i].IEngagementSignalsCallbackStubProxy);
                    }
                    int iFlutterError2 = Util.FlutterError(iMax, 1000);
                    Assertions.ColorUtilsCompanion(iFlutterError2 >= 0 || iFlutterError2 == -2147483647);
                    builder.ColorUtilsCompanion = iFlutterError2;
                }
                if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                    long jColorUtils = Util.ColorUtils(this.ColorUtilsCompanion);
                    Assertions.ColorUtilsCompanion(jColorUtils >= 0 || jColorUtils == C.TIME_UNSET);
                    builder.ColorUtils = jColorUtils;
                }
            }
            if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                builder.IsEnabledMessageCompanion = this.FlutterError;
            }
            if (immutableListMultimapColorUtilsCompanion.containsKey("CMCD-Object")) {
                builder.FlutterError = ImmutableList.copyOf((Collection) immutableListMultimapColorUtilsCompanion.get("CMCD-Object"));
            }
            CmcdRequest.Builder builder2 = new CmcdRequest.Builder();
            String str2 = this.FlutterError;
            if ((str2 == null || !str2.equals("i")) && this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                builder2.IsEnabledMessage(Util.ColorUtils(this.ToggleMessage));
            }
            if (this.ToggleMessageCompanion.ColorUtils.FlutterError() && this.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessage() != -2147483647L) {
                builder2.FlutterError(Util.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessage(), 1000L));
            }
            if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                builder2.ColorUtils(Util.ColorUtils((long) (this.ToggleMessage / this.ArtificialStackFrames)));
            }
            if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                builder2.ColorUtilsCompanion = this.Messages_gKt || this.WakelockPlusApi;
            }
            if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                String str3 = this.IsEnabledMessageCompanion;
                builder2.ColorUtils = str3 == null ? null : Uri.encode(str3);
            }
            if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                builder2.IsEnabledMessageCompanion = this.IsEnabledMessage;
            }
            if (immutableListMultimapColorUtilsCompanion.containsKey("CMCD-Request")) {
                builder2.IsEnabledMessage = ImmutableList.copyOf((Collection) immutableListMultimapColorUtilsCompanion.get("CMCD-Request"));
            }
            CmcdSession.Builder builder3 = new CmcdSession.Builder();
            if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                String str4 = this.ToggleMessageCompanion.IsEnabledMessageCompanion;
                Assertions.ColorUtilsCompanion(str4 == null || str4.length() <= 64);
                builder3.ColorUtilsCompanion = str4;
            }
            if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                String str5 = this.ToggleMessageCompanion.FlutterError;
                Assertions.ColorUtilsCompanion(str5 == null || str5.length() <= 64);
                builder3.ColorUtils = str5;
            }
            if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                builder3.Messages_gKt = this.WakelockPlusApiCodec;
            }
            if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                builder3.IsEnabledMessageCompanion = this.WakelockPlusApiCompanion ? "l" : "v";
            }
            if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                float f = this.ArtificialStackFrames;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                }
                Assertions.ColorUtilsCompanion(z);
                builder3.FlutterError = f;
            }
            if (immutableListMultimapColorUtilsCompanion.containsKey("CMCD-Session")) {
                builder3.IsEnabledMessage = ImmutableList.copyOf((Collection) immutableListMultimapColorUtilsCompanion.get("CMCD-Session"));
            }
            CmcdStatus.Builder builder4 = new CmcdStatus.Builder();
            if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                builder4.IsEnabledMessage(this.ToggleMessageCompanion.ColorUtils.IsEnabledMessage());
            }
            if (this.ToggleMessageCompanion.ColorUtils.FlutterError()) {
                builder4.ColorUtils = this.Messages_gKt;
            }
            if (immutableListMultimapColorUtilsCompanion.containsKey("CMCD-Status")) {
                builder4.FlutterError = ImmutableList.copyOf((Collection) immutableListMultimapColorUtilsCompanion.get("CMCD-Status"));
            }
            return new CmcdData(new CmcdObject(builder, b), new CmcdRequest(builder2, b), new CmcdSession(builder3, b), new CmcdStatus(builder4, b), this.ToggleMessageCompanion.ColorUtilsCompanion, (byte) 0);
        }

        private static void ColorUtilsCompanion(List<String> list) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                Assertions.FlutterError(ColorUtils.matcher(Util.ColorUtilsCompanion(it.next(), "=")[0]).matches());
            }
        }
    }

    private CmcdData(CmcdObject cmcdObject, CmcdRequest cmcdRequest, CmcdSession cmcdSession, CmcdStatus cmcdStatus, int i) {
        this.ColorUtils = cmcdObject;
        this.IsEnabledMessageCompanion = cmcdRequest;
        this.IsEnabledMessage = cmcdSession;
        this.FlutterError = cmcdStatus;
        this.ToggleMessage = i;
    }

    public final DataSpec IsEnabledMessageCompanion(DataSpec dataSpec) {
        ArrayListMultimap<String, String> arrayListMultimapCreate = ArrayListMultimap.create();
        this.ColorUtils.ColorUtilsCompanion(arrayListMultimapCreate);
        this.IsEnabledMessageCompanion.IsEnabledMessage(arrayListMultimapCreate);
        this.IsEnabledMessage.IsEnabledMessage(arrayListMultimapCreate);
        this.FlutterError.FlutterError(arrayListMultimapCreate);
        if (this.ToggleMessage == 0) {
            ImmutableMap.Builder builder = ImmutableMap.builder();
            for (String str : arrayListMultimapCreate.keySet()) {
                List list = arrayListMultimapCreate.get((Object) str);
                Collections.sort(list);
                builder.put(str, ColorUtilsCompanion.join(list));
            }
            return dataSpec.FlutterError(builder.buildOrThrow());
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListMultimapCreate.asMap().values().iterator();
        while (it.hasNext()) {
            arrayList.addAll((Collection) it.next());
        }
        Collections.sort(arrayList);
        Uri.Builder builderAppendQueryParameter = dataSpec.WakelockPlusApi.buildUpon().appendQueryParameter("CMCD", ColorUtilsCompanion.join(arrayList));
        DataSpec.Builder builder2 = new DataSpec.Builder(dataSpec, (byte) 0);
        builder2.ToggleMessage = builderAppendQueryParameter.build();
        return builder2.ColorUtils();
    }

    static final class CmcdObject {
        public final String ColorUtils;
        public final long ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final ImmutableList<String> IsEnabledMessageCompanion;

        /* synthetic */ CmcdObject(Builder builder, byte b) {
            this(builder);
        }

        public static final class Builder {
            String IsEnabledMessageCompanion;
            int IsEnabledMessage = C.RATE_UNSET_INT;
            int ColorUtilsCompanion = C.RATE_UNSET_INT;
            long ColorUtils = C.TIME_UNSET;
            ImmutableList<String> FlutterError = ImmutableList.of();
        }

        private CmcdObject(Builder builder) {
            this.IsEnabledMessage = builder.IsEnabledMessage;
            this.FlutterError = builder.ColorUtilsCompanion;
            this.ColorUtilsCompanion = builder.ColorUtils;
            this.ColorUtils = builder.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = builder.FlutterError;
        }

        public final void ColorUtilsCompanion(ArrayListMultimap<String, String> arrayListMultimap) {
            ArrayList arrayList = new ArrayList();
            if (this.IsEnabledMessage != -2147483647) {
                StringBuilder sb = new StringBuilder("br=");
                sb.append(this.IsEnabledMessage);
                arrayList.add(sb.toString());
            }
            if (this.FlutterError != -2147483647) {
                StringBuilder sb2 = new StringBuilder("tb=");
                sb2.append(this.FlutterError);
                arrayList.add(sb2.toString());
            }
            if (this.ColorUtilsCompanion != C.TIME_UNSET) {
                StringBuilder sb3 = new StringBuilder("d=");
                sb3.append(this.ColorUtilsCompanion);
                arrayList.add(sb3.toString());
            }
            if (!TextUtils.isEmpty(this.ColorUtils)) {
                StringBuilder sb4 = new StringBuilder("ot=");
                sb4.append(this.ColorUtils);
                arrayList.add(sb4.toString());
            }
            arrayList.addAll(this.IsEnabledMessageCompanion);
            if (arrayList.isEmpty()) {
                return;
            }
            arrayListMultimap.putAll("CMCD-Object", arrayList);
        }
    }

    static final class CmcdRequest {
        public final long ColorUtils;
        public final String ColorUtilsCompanion;
        public final long FlutterError;
        public final ImmutableList<String> IsEnabledMessage;
        public final long IsEnabledMessageCompanion;
        public final String Messages_gKt;
        public final boolean WakelockPlusApi;

        /* synthetic */ CmcdRequest(Builder builder, byte b) {
            this(builder);
        }

        public static final class Builder {
            String ColorUtils;
            boolean ColorUtilsCompanion;
            String IsEnabledMessageCompanion;
            private long FlutterError = C.TIME_UNSET;
            private long ToggleMessageCompanion = -2147483647L;
            private long WakelockPlusApiCompanion = C.TIME_UNSET;
            ImmutableList<String> IsEnabledMessage = ImmutableList.of();

            public final Builder IsEnabledMessage(long j) {
                Assertions.ColorUtilsCompanion(j >= 0 || j == C.TIME_UNSET);
                this.FlutterError = ((j + 50) / 100) * 100;
                return this;
            }

            public final Builder FlutterError(long j) {
                Assertions.ColorUtilsCompanion(j >= 0 || j == -2147483647L);
                this.ToggleMessageCompanion = ((j + 50) / 100) * 100;
                return this;
            }

            public final Builder ColorUtils(long j) {
                Assertions.ColorUtilsCompanion(j >= 0 || j == C.TIME_UNSET);
                this.WakelockPlusApiCompanion = ((j + 50) / 100) * 100;
                return this;
            }
        }

        private CmcdRequest(Builder builder) {
            this.ColorUtils = builder.FlutterError;
            this.FlutterError = builder.ToggleMessageCompanion;
            this.IsEnabledMessageCompanion = builder.WakelockPlusApiCompanion;
            this.WakelockPlusApi = builder.ColorUtilsCompanion;
            this.ColorUtilsCompanion = builder.ColorUtils;
            this.Messages_gKt = builder.IsEnabledMessageCompanion;
            this.IsEnabledMessage = builder.IsEnabledMessage;
        }

        public final void IsEnabledMessage(ArrayListMultimap<String, String> arrayListMultimap) {
            ArrayList arrayList = new ArrayList();
            if (this.ColorUtils != C.TIME_UNSET) {
                StringBuilder sb = new StringBuilder("bl=");
                sb.append(this.ColorUtils);
                arrayList.add(sb.toString());
            }
            if (this.FlutterError != -2147483647L) {
                StringBuilder sb2 = new StringBuilder("mtp=");
                sb2.append(this.FlutterError);
                arrayList.add(sb2.toString());
            }
            if (this.IsEnabledMessageCompanion != C.TIME_UNSET) {
                StringBuilder sb3 = new StringBuilder("dl=");
                sb3.append(this.IsEnabledMessageCompanion);
                arrayList.add(sb3.toString());
            }
            if (this.WakelockPlusApi) {
                arrayList.add("su");
            }
            if (!TextUtils.isEmpty(this.ColorUtilsCompanion)) {
                arrayList.add(Util.IsEnabledMessage("%s=\"%s\"", "nor", this.ColorUtilsCompanion));
            }
            if (!TextUtils.isEmpty(this.Messages_gKt)) {
                arrayList.add(Util.IsEnabledMessage("%s=\"%s\"", "nrr", this.Messages_gKt));
            }
            arrayList.addAll(this.IsEnabledMessage);
            if (arrayList.isEmpty()) {
                return;
            }
            arrayListMultimap.putAll("CMCD-Request", arrayList);
        }
    }

    static final class CmcdSession {
        public final String ColorUtils;
        public final float ColorUtilsCompanion;
        public final ImmutableList<String> FlutterError;
        public final String IsEnabledMessage;
        public final String IsEnabledMessageCompanion;
        public final String WakelockPlusApi;

        /* synthetic */ CmcdSession(Builder builder, byte b) {
            this(builder);
        }

        public static final class Builder {
            String ColorUtils;
            String ColorUtilsCompanion;
            float FlutterError;
            ImmutableList<String> IsEnabledMessage = ImmutableList.of();
            String IsEnabledMessageCompanion;
            String Messages_gKt;
        }

        private CmcdSession(Builder builder) {
            this.ColorUtils = builder.ColorUtilsCompanion;
            this.IsEnabledMessage = builder.ColorUtils;
            this.WakelockPlusApi = builder.Messages_gKt;
            this.IsEnabledMessageCompanion = builder.IsEnabledMessageCompanion;
            this.ColorUtilsCompanion = builder.FlutterError;
            this.FlutterError = builder.IsEnabledMessage;
        }

        public final void IsEnabledMessage(ArrayListMultimap<String, String> arrayListMultimap) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.ColorUtils)) {
                arrayList.add(Util.IsEnabledMessage("%s=\"%s\"", "cid", this.ColorUtils));
            }
            if (!TextUtils.isEmpty(this.IsEnabledMessage)) {
                arrayList.add(Util.IsEnabledMessage("%s=\"%s\"", "sid", this.IsEnabledMessage));
            }
            if (!TextUtils.isEmpty(this.WakelockPlusApi)) {
                StringBuilder sb = new StringBuilder("sf=");
                sb.append(this.WakelockPlusApi);
                arrayList.add(sb.toString());
            }
            if (!TextUtils.isEmpty(this.IsEnabledMessageCompanion)) {
                StringBuilder sb2 = new StringBuilder("st=");
                sb2.append(this.IsEnabledMessageCompanion);
                arrayList.add(sb2.toString());
            }
            float f = this.ColorUtilsCompanion;
            if (f != -3.4028235E38f && f != 1.0f) {
                arrayList.add(Util.IsEnabledMessage("%s=%.2f", "pr", Float.valueOf(f)));
            }
            arrayList.addAll(this.FlutterError);
            if (arrayList.isEmpty()) {
                return;
            }
            arrayListMultimap.putAll("CMCD-Session", arrayList);
        }
    }

    static final class CmcdStatus {
        public final boolean ColorUtilsCompanion;
        public final int IsEnabledMessage;
        public final ImmutableList<String> IsEnabledMessageCompanion;

        /* synthetic */ CmcdStatus(Builder builder, byte b) {
            this(builder);
        }

        public static final class Builder {
            boolean ColorUtils;
            private int ColorUtilsCompanion = C.RATE_UNSET_INT;
            ImmutableList<String> FlutterError = ImmutableList.of();

            public final Builder IsEnabledMessage(int i) {
                Assertions.ColorUtilsCompanion(i >= 0 || i == -2147483647);
                if (i != -2147483647) {
                    i = ((i + 50) / 100) * 100;
                }
                this.ColorUtilsCompanion = i;
                return this;
            }
        }

        private CmcdStatus(Builder builder) {
            this.IsEnabledMessage = builder.ColorUtilsCompanion;
            this.ColorUtilsCompanion = builder.ColorUtils;
            this.IsEnabledMessageCompanion = builder.FlutterError;
        }

        public final void FlutterError(ArrayListMultimap<String, String> arrayListMultimap) {
            ArrayList arrayList = new ArrayList();
            if (this.IsEnabledMessage != -2147483647) {
                StringBuilder sb = new StringBuilder("rtp=");
                sb.append(this.IsEnabledMessage);
                arrayList.add(sb.toString());
            }
            if (this.ColorUtilsCompanion) {
                arrayList.add("bs");
            }
            arrayList.addAll(this.IsEnabledMessageCompanion);
            if (arrayList.isEmpty()) {
                return;
            }
            arrayListMultimap.putAll("CMCD-Status", arrayList);
        }
    }
}
