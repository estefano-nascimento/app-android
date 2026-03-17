package org.slf4j.impl;

import com.google.firebase.messaging.Constants;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.text.DateFormat;
import java.util.Properties;
import org.slf4j.helpers.Util;
import org.slf4j.impl.OutputChoice;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleLoggerConfiguration {
    static String ColorUtilsCompanion = null;
    static final String IsEnabledMessage = null;
    static int IsEnabledMessageCompanion = 20;
    private static String _CREATION = "System.err";
    int WakelockPlusApi = IsEnabledMessageCompanion;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
    DateFormat FlutterError = null;
    boolean ArtificialStackFrames = true;
    boolean WakelockPlusApiCodec = true;
    boolean WakelockPlusApiCompanioncodec2 = false;
    boolean ToggleMessageCompanion = false;
    String Messages_gKt = _CREATION;
    OutputChoice ToggleMessage = null;
    boolean ColorUtils = false;
    String WakelockPlusApiCompanionExternalSyntheticLambda0 = "WARN";
    final Properties WakelockPlusApiCompanion = new Properties();

    final String IsEnabledMessage(String str) {
        String property;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        return property == null ? this.WakelockPlusApiCompanion.getProperty(str) : property;
    }

    static int FlutterError(String str) {
        if ("trace".equalsIgnoreCase(str)) {
            return 0;
        }
        if ("debug".equalsIgnoreCase(str)) {
            return 10;
        }
        if ("info".equalsIgnoreCase(str)) {
            return 20;
        }
        if ("warn".equalsIgnoreCase(str)) {
            return 30;
        }
        if (Constants.IPC_BUNDLE_KEY_SEND_ERROR.equalsIgnoreCase(str)) {
            return 40;
        }
        return "off".equalsIgnoreCase(str) ? 50 : 20;
    }

    static OutputChoice IsEnabledMessage(String str, boolean z) {
        if ("System.err".equalsIgnoreCase(str)) {
            if (z) {
                return new OutputChoice(OutputChoice.OutputChoiceType.CACHED_SYS_ERR);
            }
            return new OutputChoice(OutputChoice.OutputChoiceType.SYS_ERR);
        }
        if ("System.out".equalsIgnoreCase(str)) {
            if (z) {
                return new OutputChoice(OutputChoice.OutputChoiceType.CACHED_SYS_OUT);
            }
            return new OutputChoice(OutputChoice.OutputChoiceType.SYS_OUT);
        }
        try {
            return new OutputChoice(new PrintStream(new FileOutputStream(str)));
        } catch (FileNotFoundException e) {
            StringBuilder sb = new StringBuilder("Could not open [");
            sb.append(str);
            sb.append("]. Defaulting to System.err");
            Util.FlutterError(sb.toString(), e);
            return new OutputChoice(OutputChoice.OutputChoiceType.SYS_ERR);
        }
    }
}
