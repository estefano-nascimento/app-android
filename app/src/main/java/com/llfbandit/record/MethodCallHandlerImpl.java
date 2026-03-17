package com.llfbandit.record;

import android.app.Activity;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class MethodCallHandlerImpl implements MethodChannel.MethodCallHandler, EventChannel.StreamHandler, PluginRegistry.RequestPermissionsResultListener {
    private EventChannel.EventSink ColorUtilsCompanion;
    RecorderBase FlutterError;
    private final Activity IsEnabledMessage;
    MethodChannel.Result IsEnabledMessageCompanion;

    MethodCallHandlerImpl(Activity activity) {
        this.IsEnabledMessage = activity;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r14, io.flutter.plugin.common.MethodChannel.Result r15) {
        /*
            Method dump skipped, instruction units count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.llfbandit.record.MethodCallHandlerImpl.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        MethodChannel.Result result;
        if (i != 1001 || (result = this.IsEnabledMessageCompanion) == null) {
            return false;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            result.success(Boolean.TRUE);
        } else {
            result.success(Boolean.FALSE);
        }
        this.IsEnabledMessageCompanion = null;
        return true;
    }

    private RecorderBase IsEnabledMessage(String str) {
        AudioRecorder audioRecorder = new AudioRecorder();
        if (audioRecorder.ColorUtils(str)) {
            return audioRecorder;
        }
        MediaRecorder mediaRecorder = new MediaRecorder(this.IsEnabledMessage);
        if (mediaRecorder.ColorUtils(str)) {
            return mediaRecorder;
        }
        return null;
    }

    private String FlutterError(MethodChannel.Result result) {
        try {
            return File.createTempFile(MimeTypes.BASE_TYPE_AUDIO, ".m4a", this.IsEnabledMessage.getCacheDir()).getPath();
        } catch (IOException e) {
            result.error("record", "Cannot create temp file.", e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        this.ColorUtilsCompanion = eventSink;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        this.ColorUtilsCompanion = null;
    }
}
