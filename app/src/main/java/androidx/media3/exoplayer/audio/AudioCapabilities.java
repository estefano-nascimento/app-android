package androidx.media3.exoplayer.audio;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.net.Uri;
import android.provider.Settings;
import android.util.SparseArray;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticApiModelOutline5;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.primitives.Ints;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class AudioCapabilities {
    private final int ColorUtilsCompanion;
    private final SparseArray<AudioProfile> FlutterError;
    public static final AudioCapabilities IsEnabledMessage = new AudioCapabilities(ImmutableList.of(AudioProfile.FlutterError));
    private static final ImmutableList<Integer> ColorUtils = ImmutableList.of(2, 5, 6);
    static final ImmutableMap<Integer, Integer> IsEnabledMessageCompanion = new ImmutableMap.Builder().put(5, 6).put(17, 6).put(7, 6).put(30, 10).put(18, 6).put(6, 8).put(8, 8).put(14, 8).buildOrThrow();

    /* synthetic */ AudioCapabilities(List list, byte b) {
        this(list);
    }

    public static AudioCapabilities IsEnabledMessageCompanion(Context context, AudioAttributes audioAttributes) {
        int i = Util.ToggleMessage;
        return ColorUtilsCompanion(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), audioAttributes, null);
    }

    static AudioCapabilities IsEnabledMessage(Context context, AudioAttributes audioAttributes, AudioDeviceInfoApi23 audioDeviceInfoApi23) {
        return ColorUtilsCompanion(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), audioAttributes, audioDeviceInfoApi23);
    }

    static AudioCapabilities ColorUtilsCompanion(Context context, Intent intent, AudioAttributes audioAttributes, AudioDeviceInfoApi23 audioDeviceInfoApi23) {
        AudioManager audioManager = (AudioManager) Assertions.FlutterError(context.getSystemService(MimeTypes.BASE_TYPE_AUDIO));
        if (audioDeviceInfoApi23 == null) {
            audioDeviceInfoApi23 = Util.ToggleMessage >= 33 ? Api33.ColorUtilsCompanion(audioManager, audioAttributes) : null;
        }
        if (Util.ToggleMessage >= 33 && (Util.ToggleMessage(context) || Util.ColorUtils(context))) {
            return Api33.FlutterError(audioManager, audioAttributes);
        }
        if (Util.ToggleMessage >= 23 && Api23.FlutterError(audioManager, audioDeviceInfoApi23)) {
            return IsEnabledMessage;
        }
        ImmutableSet.Builder builder = new ImmutableSet.Builder();
        builder.add(2);
        if (Util.ToggleMessage >= 29 && (Util.ToggleMessage(context) || Util.ColorUtils(context))) {
            builder.addAll((Iterable) Api29.IsEnabledMessage(audioAttributes));
            return new AudioCapabilities(FlutterError(Ints.toArray(builder.build()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z || "Amazon".equals(Util.FlutterError) || "Xiaomi".equals(Util.FlutterError)) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            builder.addAll((Iterable) ColorUtils);
        }
        if (intent != null && !z && intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 1) {
            int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
            if (intArrayExtra != null) {
                builder.addAll((Iterable) Ints.asList(intArrayExtra));
            }
            return new AudioCapabilities(FlutterError(Ints.toArray(builder.build()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
        }
        return new AudioCapabilities(FlutterError(Ints.toArray(builder.build()), 10));
    }

    private AudioCapabilities(List<AudioProfile> list) {
        this.FlutterError = new SparseArray<>();
        for (int i = 0; i < list.size(); i++) {
            AudioProfile audioProfile = list.get(i);
            this.FlutterError.put(audioProfile.IsEnabledMessage, audioProfile);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.FlutterError.size(); i2++) {
            iMax = Math.max(iMax, this.FlutterError.valueAt(i2).ColorUtilsCompanion);
        }
        this.ColorUtilsCompanion = iMax;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0096, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair<java.lang.Integer, java.lang.Integer> ColorUtils(androidx.media3.common.Format r11, androidx.media3.common.AudioAttributes r12) {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.audio.AudioCapabilities.ColorUtils(androidx.media3.common.Format, androidx.media3.common.AudioAttributes):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCapabilities)) {
            return false;
        }
        AudioCapabilities audioCapabilities = (AudioCapabilities) obj;
        return Util.FlutterError(this.FlutterError, audioCapabilities.FlutterError) && this.ColorUtilsCompanion == audioCapabilities.ColorUtilsCompanion;
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion + (Util.IsEnabledMessage(this.FlutterError) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioCapabilities[maxChannelCount=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", audioProfiles=");
        sb.append(this.FlutterError);
        sb.append("]");
        return sb.toString();
    }

    private static ImmutableList<AudioProfile> FlutterError(int[] iArr, int i) {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            builder.add(new AudioProfile(i2, i));
        }
        return builder.build();
    }

    static final class AudioProfile {
        public static final AudioProfile FlutterError;
        public final int ColorUtilsCompanion;
        public final int IsEnabledMessage;
        final ImmutableSet<Integer> IsEnabledMessageCompanion;

        static {
            AudioProfile audioProfile;
            if (Util.ToggleMessage >= 33) {
                audioProfile = new AudioProfile(2, ColorUtilsCompanion());
            } else {
                audioProfile = new AudioProfile(2, 10);
            }
            FlutterError = audioProfile;
        }

        public AudioProfile(int i, Set<Integer> set) {
            this.IsEnabledMessage = i;
            ImmutableSet<Integer> immutableSetCopyOf = ImmutableSet.copyOf((Collection) set);
            this.IsEnabledMessageCompanion = immutableSetCopyOf;
            UnmodifiableIterator<Integer> it = immutableSetCopyOf.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(it.next().intValue()));
            }
            this.ColorUtilsCompanion = iMax;
        }

        public AudioProfile(int i, int i2) {
            this.IsEnabledMessage = i;
            this.ColorUtilsCompanion = i2;
            this.IsEnabledMessageCompanion = null;
        }

        private static ImmutableSet<Integer> ColorUtilsCompanion() {
            ImmutableSet.Builder builder = new ImmutableSet.Builder();
            for (int i = 1; i <= 10; i++) {
                builder.add(Integer.valueOf(Util.ColorUtilsCompanion(i)));
            }
            return builder.build();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AudioProfile)) {
                return false;
            }
            AudioProfile audioProfile = (AudioProfile) obj;
            return this.IsEnabledMessage == audioProfile.IsEnabledMessage && this.ColorUtilsCompanion == audioProfile.ColorUtilsCompanion && Util.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, audioProfile.IsEnabledMessageCompanion);
        }

        public final int hashCode() {
            int i = this.IsEnabledMessage;
            int i2 = this.ColorUtilsCompanion;
            ImmutableSet<Integer> immutableSet = this.IsEnabledMessageCompanion;
            return (((i * 31) + i2) * 31) + (immutableSet == null ? 0 : immutableSet.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AudioProfile[format=");
            sb.append(this.IsEnabledMessage);
            sb.append(", maxChannelCount=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", channelMasks=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append("]");
            return sb.toString();
        }
    }

    static final class Api23 {
        private Api23() {
        }

        public static boolean FlutterError(AudioManager audioManager, AudioDeviceInfoApi23 audioDeviceInfoApi23) {
            AudioDeviceInfo[] devices;
            if (audioDeviceInfoApi23 == null) {
                devices = ((AudioManager) Assertions.FlutterError(audioManager)).getDevices(2);
            } else {
                devices = new AudioDeviceInfo[]{audioDeviceInfoApi23.ColorUtils};
            }
            ImmutableSet<Integer> immutableSetColorUtilsCompanion = ColorUtilsCompanion();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (immutableSetColorUtilsCompanion.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }

        private static ImmutableSet<Integer> ColorUtilsCompanion() {
            ImmutableSet.Builder builderAdd = new ImmutableSet.Builder().add((Object[]) new Integer[]{8, 7});
            if (Util.ToggleMessage >= 31) {
                builderAdd.add((Object[]) new Integer[]{26, 27});
            }
            if (Util.ToggleMessage >= 33) {
                builderAdd.add(30);
            }
            return builderAdd.build();
        }
    }

    static final class Api29 {
        private Api29() {
        }

        public static ImmutableList<Integer> IsEnabledMessage(AudioAttributes audioAttributes) {
            ImmutableList.Builder builder = ImmutableList.builder();
            UnmodifiableIterator<Integer> it = AudioCapabilities.IsEnabledMessageCompanion.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (Util.ToggleMessage >= Util.IsEnabledMessage(iIntValue)) {
                    AudioFormat audioFormatBuild = new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(OpusUtil.SAMPLE_RATE).build();
                    if (audioAttributes.FlutterError == null) {
                        audioAttributes.FlutterError = new AudioAttributes.AudioAttributesV21();
                    }
                    if (AudioTrack.isDirectPlaybackSupported(audioFormatBuild, audioAttributes.FlutterError.IsEnabledMessage)) {
                        builder.add(Integer.valueOf(iIntValue));
                    }
                }
            }
            builder.add(2);
            return builder.build();
        }

        public static int IsEnabledMessage(int i, int i2, AudioAttributes audioAttributes) {
            for (int i3 = 10; i3 > 0; i3--) {
                int iColorUtilsCompanion = Util.ColorUtilsCompanion(i3);
                if (iColorUtilsCompanion != 0) {
                    AudioFormat audioFormatBuild = new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(iColorUtilsCompanion).build();
                    if (audioAttributes.FlutterError == null) {
                        audioAttributes.FlutterError = new AudioAttributes.AudioAttributesV21();
                    }
                    if (AudioTrack.isDirectPlaybackSupported(audioFormatBuild, audioAttributes.FlutterError.IsEnabledMessage)) {
                        return i3;
                    }
                }
            }
            return 0;
        }
    }

    static final class Api33 {
        private Api33() {
        }

        public static AudioCapabilities FlutterError(AudioManager audioManager, AudioAttributes audioAttributes) {
            if (audioAttributes.FlutterError == null) {
                audioAttributes.FlutterError = new AudioAttributes.AudioAttributesV21();
            }
            return new AudioCapabilities(AudioCapabilities.IsEnabledMessageCompanion(audioManager.getDirectProfilesForAttributes(audioAttributes.FlutterError.IsEnabledMessage)), (byte) 0);
        }

        public static AudioDeviceInfoApi23 ColorUtilsCompanion(AudioManager audioManager, AudioAttributes audioAttributes) {
            try {
                AudioManager audioManager2 = (AudioManager) Assertions.FlutterError(audioManager);
                if (audioAttributes.FlutterError == null) {
                    audioAttributes.FlutterError = new AudioAttributes.AudioAttributesV21();
                }
                List audioDevicesForAttributes = audioManager2.getAudioDevicesForAttributes(audioAttributes.FlutterError.IsEnabledMessage);
                if (audioDevicesForAttributes.isEmpty()) {
                    return null;
                }
                return new AudioDeviceInfoApi23((AudioDeviceInfo) audioDevicesForAttributes.get(0));
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    static /* synthetic */ ImmutableList IsEnabledMessageCompanion(List list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(Ints.asList(12)));
        for (int i = 0; i < list.size(); i++) {
            android.media.AudioProfile audioProfileLq_ = Util$$ExternalSyntheticApiModelOutline5.lq_(list.get(i));
            if (audioProfileLq_.getEncapsulationType() != 1) {
                int format = audioProfileLq_.getFormat();
                if (Util.WakelockPlusApiCompanioncodec2(format) || IsEnabledMessageCompanion.containsKey(Integer.valueOf(format))) {
                    if (!map.containsKey(Integer.valueOf(format))) {
                        map.put(Integer.valueOf(format), new HashSet(Ints.asList(audioProfileLq_.getChannelMasks())));
                    } else {
                        ((Set) Assertions.FlutterError((Set) map.get(Integer.valueOf(format)))).addAll(Ints.asList(audioProfileLq_.getChannelMasks()));
                    }
                }
            }
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        for (Map.Entry entry : map.entrySet()) {
            builder.add(new AudioProfile(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
        }
        return builder.build();
    }

    static Uri IsEnabledMessageCompanion() {
        if ("Amazon".equals(Util.FlutterError) || "Xiaomi".equals(Util.FlutterError)) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }
}
