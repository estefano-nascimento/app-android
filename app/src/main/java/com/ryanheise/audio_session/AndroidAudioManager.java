package com.ryanheise.audio_session;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MicrophoneInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioFocusRequestCompat;
import androidx.media.AudioManagerCompat;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class AndroidAudioManager implements MethodChannel.MethodCallHandler {
    static Singleton IsEnabledMessageCompanion;
    MethodChannel ColorUtils;
    BinaryMessenger IsEnabledMessage;

    public AndroidAudioManager(Context context, BinaryMessenger binaryMessenger) {
        if (IsEnabledMessageCompanion == null) {
            IsEnabledMessageCompanion = new Singleton(context);
        }
        this.IsEnabledMessage = binaryMessenger;
        this.ColorUtils = new MethodChannel(binaryMessenger, "com.ryanheise.android_audio_manager");
        IsEnabledMessageCompanion.WakelockPlusApi.add(this);
        this.ColorUtils.setMethodCallHandler(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x021a  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r27, io.flutter.plugin.common.MethodChannel.Result r28) {
        /*
            Method dump skipped, instruction units count: 2690
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ryanheise.audio_session.AndroidAudioManager.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    static class Singleton {
        Object ColorUtils;
        AudioManager ColorUtilsCompanion;
        Context FlutterError;
        List<AudioDeviceInfo> IsEnabledMessage;
        AudioFocusRequestCompat IsEnabledMessageCompanion;
        BroadcastReceiver Messages_gKt;
        BroadcastReceiver ToggleMessage;
        private final Handler ToggleMessageCompanion;
        List<AndroidAudioManager> WakelockPlusApi;

        public Singleton(Context context) {
            Handler handler = new Handler(Looper.getMainLooper());
            this.ToggleMessageCompanion = handler;
            this.WakelockPlusApi = new ArrayList();
            this.IsEnabledMessage = new ArrayList();
            this.FlutterError = context;
            this.ColorUtilsCompanion = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            AudioDeviceCallback audioDeviceCallback = new AudioDeviceCallback() { // from class: com.ryanheise.audio_session.AndroidAudioManager.Singleton.1
                @Override // android.media.AudioDeviceCallback
                public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                    Singleton.this.FlutterError("onAudioDevicesAdded", AndroidAudioManager.IsEnabledMessage(audioDeviceInfoArr));
                }

                @Override // android.media.AudioDeviceCallback
                public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                    Singleton.this.FlutterError("onAudioDevicesRemoved", AndroidAudioManager.IsEnabledMessage(audioDeviceInfoArr));
                }
            };
            this.ColorUtils = audioDeviceCallback;
            this.ColorUtilsCompanion.registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        public final boolean ColorUtilsCompanion() {
            Context context;
            Context context2 = this.FlutterError;
            if (context2 == null) {
                return false;
            }
            BroadcastReceiver broadcastReceiver = this.ToggleMessage;
            if (broadcastReceiver != null && context2 != null) {
                context2.unregisterReceiver(broadcastReceiver);
                this.ToggleMessage = null;
            }
            BroadcastReceiver broadcastReceiver2 = this.Messages_gKt;
            if (broadcastReceiver2 != null && (context = this.FlutterError) != null) {
                context.unregisterReceiver(broadcastReceiver2);
                this.Messages_gKt = null;
            }
            AudioFocusRequestCompat audioFocusRequestCompat = this.IsEnabledMessageCompanion;
            if (audioFocusRequestCompat == null) {
                return true;
            }
            int iColorUtilsCompanion = AudioManagerCompat.ColorUtilsCompanion(this.ColorUtilsCompanion, audioFocusRequestCompat);
            this.IsEnabledMessageCompanion = null;
            return iColorUtilsCompanion == 1;
        }

        public static Object IsEnabledMessageCompanion() {
            AndroidAudioManager.FlutterError(29);
            return Boolean.valueOf(AudioManager.isHapticPlaybackSupported());
        }

        static AudioAttributesCompat ColorUtils(Map<?, ?> map) {
            AudioAttributesCompat.Builder builder = new AudioAttributesCompat.Builder();
            if (map.get("contentType") != null) {
                builder.IsEnabledMessageCompanion(((Integer) map.get("contentType")).intValue());
            }
            if (map.get("flags") != null) {
                builder.IsEnabledMessage(((Integer) map.get("flags")).intValue());
            }
            if (map.get("usage") != null) {
                builder.FlutterError(((Integer) map.get("usage")).intValue());
            }
            return builder.ColorUtilsCompanion();
        }

        public final void FlutterError(String str, Object... objArr) {
            for (AndroidAudioManager androidAudioManager : this.WakelockPlusApi) {
                androidAudioManager.ColorUtils.invokeMethod(str, new ArrayList(Arrays.asList(objArr)));
            }
        }
    }

    static void FlutterError(int i) {
        if (Build.VERSION.SDK_INT >= i) {
            return;
        }
        StringBuilder sb = new StringBuilder("Requires API level ");
        sb.append(i);
        throw new RuntimeException(sb.toString());
    }

    private static Map<String, Object> ColorUtils(Object... objArr) {
        HashMap map = new HashMap();
        for (int i = 0; i < objArr.length; i += 2) {
            map.put((String) objArr[i], objArr[i + 1]);
        }
        return map;
    }

    private static ArrayList<Integer> ColorUtilsCompanion(int[] iArr) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    private static ArrayList<Double> qk_(MicrophoneInfo.Coordinate3F coordinate3F) {
        ArrayList<Double> arrayList = new ArrayList<>();
        arrayList.add(Double.valueOf(coordinate3F.x));
        arrayList.add(Double.valueOf(coordinate3F.y));
        arrayList.add(Double.valueOf(coordinate3F.z));
        return arrayList;
    }

    private static Long ColorUtils(Object obj) {
        return (obj == null || (obj instanceof Long)) ? (Long) obj : Long.valueOf(((Integer) obj).intValue());
    }

    public static List<?> IsEnabledMessage(AudioDeviceInfo[] audioDeviceInfoArr) {
        ArrayList arrayList = new ArrayList();
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            arrayList.add(IsEnabledMessage(audioDeviceInfo));
        }
        return arrayList;
    }

    private static Map<String, Object> IsEnabledMessage(AudioDeviceInfo audioDeviceInfo) {
        return ColorUtils("id", Integer.valueOf(audioDeviceInfo.getId()), "productName", audioDeviceInfo.getProductName(), "address", Build.VERSION.SDK_INT >= 28 ? audioDeviceInfo.getAddress() : null, "isSource", Boolean.valueOf(audioDeviceInfo.isSource()), "isSink", Boolean.valueOf(audioDeviceInfo.isSink()), "sampleRates", audioDeviceInfo.getSampleRates(), "channelMasks", audioDeviceInfo.getChannelMasks(), "channelIndexMasks", audioDeviceInfo.getChannelIndexMasks(), "channelCounts", audioDeviceInfo.getChannelCounts(), "encodings", audioDeviceInfo.getEncodings(), "type", Integer.valueOf(audioDeviceInfo.getType()));
    }
}
