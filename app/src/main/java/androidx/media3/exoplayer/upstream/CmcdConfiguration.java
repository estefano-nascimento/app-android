package androidx.media3.exoplayer.upstream;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableListMultimap;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class CmcdConfiguration {
    public final RequestConfig ColorUtils;
    public final int ColorUtilsCompanion;
    public final String FlutterError;
    public final String IsEnabledMessageCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface CmcdKey {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DataTransmissionMode {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface HeaderKey {
    }

    public interface Factory {
        public static final Factory ColorUtils = new Factory() { // from class: androidx.media3.exoplayer.upstream.CmcdConfiguration$Factory$$ExternalSyntheticLambda0
            @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.Factory
            public final CmcdConfiguration FlutterError(MediaItem mediaItem) {
                return CmcdConfiguration.Factory.CC.IsEnabledMessageCompanion(mediaItem);
            }
        };

        CmcdConfiguration FlutterError(MediaItem mediaItem);

        /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.CmcdConfiguration$Factory$-CC */
        public final /* synthetic */ class CC {
            public static /* synthetic */ CmcdConfiguration IsEnabledMessageCompanion(MediaItem mediaItem) {
                return new CmcdConfiguration(UUID.randomUUID().toString(), mediaItem.WakelockPlusApi != null ? mediaItem.WakelockPlusApi : "", new RequestConfig() { // from class: androidx.media3.exoplayer.upstream.CmcdConfiguration.Factory.1
                    AnonymousClass1() {
                    }

                    @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.RequestConfig
                    public final /* synthetic */ boolean FlutterError() {
                        return RequestConfig.CC.IsEnabledMessage();
                    }

                    @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.RequestConfig
                    public final /* synthetic */ int IsEnabledMessage() {
                        return RequestConfig.CC.ColorUtils();
                    }

                    @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.RequestConfig
                    public final /* synthetic */ ImmutableListMultimap ColorUtilsCompanion() {
                        return RequestConfig.CC.FlutterError();
                    }
                });
            }

            static {
                Factory factory = Factory.ColorUtils;
            }
        }

        /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.CmcdConfiguration$Factory$1 */
        class AnonymousClass1 implements RequestConfig {
            AnonymousClass1() {
            }

            @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.RequestConfig
            public final /* synthetic */ boolean FlutterError() {
                return RequestConfig.CC.IsEnabledMessage();
            }

            @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.RequestConfig
            public final /* synthetic */ int IsEnabledMessage() {
                return RequestConfig.CC.ColorUtils();
            }

            @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.RequestConfig
            public final /* synthetic */ ImmutableListMultimap ColorUtilsCompanion() {
                return RequestConfig.CC.FlutterError();
            }
        }
    }

    public interface RequestConfig {
        ImmutableListMultimap<String, String> ColorUtilsCompanion();

        boolean FlutterError();

        int IsEnabledMessage();

        /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.CmcdConfiguration$RequestConfig$-CC */
        public final /* synthetic */ class CC {
            public static int ColorUtils() {
                return C.RATE_UNSET_INT;
            }

            public static boolean IsEnabledMessage() {
                return true;
            }

            public static ImmutableListMultimap FlutterError() {
                return ImmutableListMultimap.of();
            }
        }
    }

    public CmcdConfiguration(String str, String str2, RequestConfig requestConfig) {
        this(str, str2, requestConfig, (byte) 0);
    }

    private CmcdConfiguration(String str, String str2, RequestConfig requestConfig, byte b) {
        boolean z = true;
        Assertions.ColorUtilsCompanion(str == null || str.length() <= 64);
        if (str2 != null && str2.length() > 64) {
            z = false;
        }
        Assertions.ColorUtilsCompanion(z);
        Assertions.FlutterError(requestConfig);
        this.FlutterError = str;
        this.IsEnabledMessageCompanion = str2;
        this.ColorUtils = requestConfig;
        this.ColorUtilsCompanion = 0;
    }
}
