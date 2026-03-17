package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class CaptureConfig {
    public static final Config.Option<Integer> IsEnabledMessage = Config.Option.IsEnabledMessageCompanion("camerax.core.captureConfig.rotation", Integer.TYPE);
    public static final Config.Option<Integer> IsEnabledMessageCompanion = Config.Option.IsEnabledMessageCompanion("camerax.core.captureConfig.jpegQuality", Integer.class);
    public final List<CameraCaptureCallback> ColorUtils;
    public final List<DeferrableSurface> ColorUtilsCompanion;
    public final Config FlutterError;
    public final TagBundle Messages_gKt;
    public final boolean ToggleMessageCompanion;
    public final int WakelockPlusApiCompanion;

    public interface OptionUnpacker {
        void ColorUtilsCompanion(UseCaseConfig<?> useCaseConfig, Builder builder);
    }

    CaptureConfig(List<DeferrableSurface> list, Config config, int i, List<CameraCaptureCallback> list2, boolean z, TagBundle tagBundle) {
        this.ColorUtilsCompanion = list;
        this.FlutterError = config;
        this.WakelockPlusApiCompanion = i;
        this.ColorUtils = Collections.unmodifiableList(list2);
        this.ToggleMessageCompanion = z;
        this.Messages_gKt = tagBundle;
    }

    public static CaptureConfig ColorUtils() {
        return new Builder().FlutterError();
    }

    public static final class Builder {
        public boolean ColorUtils;
        public MutableTagBundle ColorUtilsCompanion;
        public int FlutterError;
        public MutableConfig IsEnabledMessage;
        public final Set<DeferrableSurface> IsEnabledMessageCompanion;
        private List<CameraCaptureCallback> WakelockPlusApiCompanion;

        public Builder() {
            this.IsEnabledMessageCompanion = new HashSet();
            this.IsEnabledMessage = MutableOptionsBundle.ColorUtils();
            this.FlutterError = -1;
            this.WakelockPlusApiCompanion = new ArrayList();
            this.ColorUtils = false;
            this.ColorUtilsCompanion = MutableTagBundle.ColorUtils();
        }

        private Builder(CaptureConfig captureConfig) {
            HashSet hashSet = new HashSet();
            this.IsEnabledMessageCompanion = hashSet;
            this.IsEnabledMessage = MutableOptionsBundle.ColorUtils();
            this.FlutterError = -1;
            this.WakelockPlusApiCompanion = new ArrayList();
            this.ColorUtils = false;
            this.ColorUtilsCompanion = MutableTagBundle.ColorUtils();
            hashSet.addAll(captureConfig.ColorUtilsCompanion);
            this.IsEnabledMessage = MutableOptionsBundle.ColorUtilsCompanion(captureConfig.FlutterError);
            this.FlutterError = captureConfig.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion.addAll(captureConfig.ColorUtils);
            this.ColorUtils = captureConfig.ToggleMessageCompanion;
            this.ColorUtilsCompanion = MutableTagBundle.FlutterError(captureConfig.Messages_gKt);
        }

        public static Builder ColorUtils(UseCaseConfig<?> useCaseConfig) {
            OptionUnpacker optionUnpackerIsEnabledMessageCompanion = useCaseConfig.IsEnabledMessageCompanion();
            if (optionUnpackerIsEnabledMessageCompanion == null) {
                StringBuilder sb = new StringBuilder("Implementation is missing option unpacker for ");
                sb.append(useCaseConfig.ColorUtilsCompanion(useCaseConfig.toString()));
                throw new IllegalStateException(sb.toString());
            }
            Builder builder = new Builder();
            optionUnpackerIsEnabledMessageCompanion.ColorUtilsCompanion(useCaseConfig, builder);
            return builder;
        }

        public static Builder IsEnabledMessage(CaptureConfig captureConfig) {
            return new Builder(captureConfig);
        }

        public final void IsEnabledMessageCompanion(CameraCaptureCallback cameraCaptureCallback) {
            if (this.WakelockPlusApiCompanion.contains(cameraCaptureCallback)) {
                throw new IllegalArgumentException("duplicate camera capture callback");
            }
            this.WakelockPlusApiCompanion.add(cameraCaptureCallback);
        }

        public final void FlutterError(Collection<CameraCaptureCallback> collection) {
            Iterator<CameraCaptureCallback> it = collection.iterator();
            while (it.hasNext()) {
                IsEnabledMessageCompanion(it.next());
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final void IsEnabledMessageCompanion(Config config) {
            for (Config.Option<?> option : config.Messages_gKt()) {
                Object objIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(option, (Object) null);
                Object objFlutterError = config.FlutterError(option);
                if (!(objIsEnabledMessageCompanion instanceof MultiValueSet)) {
                    if (objFlutterError instanceof MultiValueSet) {
                        objFlutterError = ((MultiValueSet) objFlutterError).clone();
                    }
                    this.IsEnabledMessage.ColorUtilsCompanion(option, config.IsEnabledMessage(option), objFlutterError);
                } else {
                    ((MultiValueSet) objIsEnabledMessageCompanion).IsEnabledMessage.addAll(Collections.unmodifiableList(new ArrayList(((MultiValueSet) objFlutterError).IsEnabledMessage)));
                }
            }
        }

        public final CaptureConfig FlutterError() {
            return new CaptureConfig(new ArrayList(this.IsEnabledMessageCompanion), OptionsBundle.ColorUtils(this.IsEnabledMessage), this.FlutterError, this.WakelockPlusApiCompanion, this.ColorUtils, TagBundle.IsEnabledMessage(this.ColorUtilsCompanion));
        }
    }
}
