package com.ryanheise.audio_session;

import android.media.AudioDeviceCallback;
import com.ryanheise.audio_session.AndroidAudioManager;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class AudioSessionPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static List<AudioSessionPlugin> ColorUtilsCompanion = new ArrayList();
    private static Map<?, ?> IsEnabledMessageCompanion;
    private MethodChannel ColorUtils;
    private AndroidAudioManager FlutterError;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "com.ryanheise.audio_session");
        this.ColorUtils = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.FlutterError = new AndroidAudioManager(flutterPluginBinding.getApplicationContext(), binaryMessenger);
        ColorUtilsCompanion.add(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.ColorUtils.setMethodCallHandler(null);
        this.ColorUtils = null;
        AndroidAudioManager androidAudioManager = this.FlutterError;
        androidAudioManager.ColorUtils.setMethodCallHandler(null);
        AndroidAudioManager.IsEnabledMessageCompanion.WakelockPlusApi.remove(androidAudioManager);
        if (AndroidAudioManager.IsEnabledMessageCompanion.WakelockPlusApi.size() == 0) {
            AndroidAudioManager.Singleton singleton = AndroidAudioManager.IsEnabledMessageCompanion;
            singleton.ColorUtilsCompanion();
            singleton.ColorUtilsCompanion.unregisterAudioDeviceCallback((AudioDeviceCallback) singleton.ColorUtils);
            singleton.FlutterError = null;
            singleton.ColorUtilsCompanion = null;
            AndroidAudioManager.IsEnabledMessageCompanion = null;
        }
        androidAudioManager.ColorUtils = null;
        androidAudioManager.IsEnabledMessage = null;
        this.FlutterError = null;
        ColorUtilsCompanion.remove(this);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        List list = (List) methodCall.arguments;
        String str = methodCall.method;
        str.hashCode();
        if (!str.equals("setConfiguration")) {
            if (str.equals("getConfiguration")) {
                result.success(IsEnabledMessageCompanion);
                return;
            } else {
                result.notImplemented();
                return;
            }
        }
        IsEnabledMessageCompanion = (Map) list.get(0);
        result.success(null);
        Object[] objArr = {IsEnabledMessageCompanion};
        Iterator<AudioSessionPlugin> it = ColorUtilsCompanion.iterator();
        while (it.hasNext()) {
            it.next().ColorUtils.invokeMethod("onConfigurationChanged", new ArrayList(Arrays.asList(objArr)));
        }
    }
}
