package com.ryanheise.just_audio;

import android.content.Context;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class MainMethodCallHandler implements MethodChannel.MethodCallHandler {
    private final Map<String, AudioPlayer> ColorUtilsCompanion = new HashMap();
    private final Context FlutterError;
    private final BinaryMessenger IsEnabledMessage;

    public MainMethodCallHandler(Context context, BinaryMessenger binaryMessenger) {
        this.FlutterError = context;
        this.IsEnabledMessage = binaryMessenger;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r12, io.flutter.plugin.common.MethodChannel.Result r13) {
        /*
            r11 = this;
            java.lang.String r0 = r12.method
            r0.hashCode()
            int r1 = r0.hashCode()
            r2 = 3237136(0x316510, float:4.536194E-39)
            r3 = 2
            r4 = 1
            if (r1 == r2) goto L2f
            r2 = 1999985120(0x773559e0, float:3.6782368E33)
            if (r1 == r2) goto L25
            r2 = 2146443344(0x7ff02050, float:NaN)
            if (r1 == r2) goto L1b
            goto L39
        L1b:
            java.lang.String r1 = "disposeAllPlayers"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L39
            r0 = r3
            goto L3a
        L25:
            java.lang.String r1 = "disposePlayer"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L39
            r0 = r4
            goto L3a
        L2f:
            java.lang.String r1 = "init"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L39
            r0 = 0
            goto L3a
        L39:
            r0 = -1
        L3a:
            java.lang.String r1 = "id"
            if (r0 == 0) goto L73
            if (r0 == r4) goto L52
            if (r0 == r3) goto L46
            r13.notImplemented()
            return
        L46:
            r11.IsEnabledMessageCompanion()
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
            r13.success(r12)
            return
        L52:
            java.lang.Object r12 = r12.argument(r1)
            java.lang.String r12 = (java.lang.String) r12
            java.util.Map<java.lang.String, com.ryanheise.just_audio.AudioPlayer> r0 = r11.ColorUtilsCompanion
            java.lang.Object r0 = r0.get(r12)
            com.ryanheise.just_audio.AudioPlayer r0 = (com.ryanheise.just_audio.AudioPlayer) r0
            if (r0 == 0) goto L6a
            r0.IsEnabledMessageCompanion()
            java.util.Map<java.lang.String, com.ryanheise.just_audio.AudioPlayer> r0 = r11.ColorUtilsCompanion
            r0.remove(r12)
        L6a:
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
            r13.success(r12)
            return
        L73:
            java.lang.Object r0 = r12.argument(r1)
            java.lang.String r0 = (java.lang.String) r0
            java.util.Map<java.lang.String, com.ryanheise.just_audio.AudioPlayer> r1 = r11.ColorUtilsCompanion
            boolean r1 = r1.containsKey(r0)
            r8 = 0
            if (r1 == 0) goto L99
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "Platform player "
            r12.<init>(r1)
            r12.append(r0)
            java.lang.String r0 = " already exists"
            r12.append(r0)
            java.lang.String r12 = r12.toString()
            r13.error(r12, r8, r8)
            return
        L99:
            java.lang.String r1 = "androidAudioEffects"
            java.lang.Object r1 = r12.argument(r1)
            r6 = r1
            java.util.List r6 = (java.util.List) r6
            java.util.Map<java.lang.String, com.ryanheise.just_audio.AudioPlayer> r9 = r11.ColorUtilsCompanion
            android.content.Context r2 = r11.FlutterError
            io.flutter.plugin.common.BinaryMessenger r3 = r11.IsEnabledMessage
            java.lang.String r1 = "audioLoadConfiguration"
            java.lang.Object r1 = r12.argument(r1)
            r5 = r1
            java.util.Map r5 = (java.util.Map) r5
            com.ryanheise.just_audio.AudioPlayer r10 = new com.ryanheise.just_audio.AudioPlayer
            java.lang.String r1 = "androidOffloadSchedulingEnabled"
            java.lang.Object r12 = r12.argument(r1)
            r7 = r12
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r1 = r10
            r4 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r9.put(r0, r10)
            r13.success(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ryanheise.just_audio.MainMethodCallHandler.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    final void IsEnabledMessageCompanion() {
        Iterator it = new ArrayList(this.ColorUtilsCompanion.values()).iterator();
        while (it.hasNext()) {
            ((AudioPlayer) it.next()).IsEnabledMessageCompanion();
        }
        this.ColorUtilsCompanion.clear();
    }
}
