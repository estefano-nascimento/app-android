package androidx.media3.exoplayer.rtsp;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.rtsp.MediaDescription;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
final class SessionDescriptionParser {
    private static final Pattern ColorUtilsCompanion = Pattern.compile("([a-z])=\\s?(.+)");
    private static final Pattern FlutterError = Pattern.compile("^([a-z])=$");
    private static final Pattern ColorUtils = Pattern.compile("([\\x21\\x23-\\x27\\x2a\\x2b\\x2d\\x2e\\x30-\\x39\\x41-\\x5a\\x5e-\\x7e]+)(?::(.*))?");
    private static final Pattern IsEnabledMessage = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x01f8, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.media3.exoplayer.rtsp.SessionDescription ColorUtilsCompanion(java.lang.String r14) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instruction units count: 628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.rtsp.SessionDescriptionParser.ColorUtilsCompanion(java.lang.String):androidx.media3.exoplayer.rtsp.SessionDescription");
    }

    private static MediaDescription.Builder IsEnabledMessage(String str) throws ParserException {
        Matcher matcher = IsEnabledMessage.matcher(str);
        if (!matcher.matches()) {
            StringBuilder sb = new StringBuilder("Malformed SDP media description line: ");
            sb.append(str);
            throw ParserException.FlutterError(sb.toString(), null);
        }
        String str2 = (String) Assertions.FlutterError(matcher.group(1));
        String str3 = (String) Assertions.FlutterError(matcher.group(2));
        try {
            return new MediaDescription.Builder(str2, Integer.parseInt(str3), (String) Assertions.FlutterError(matcher.group(3)), Integer.parseInt((String) Assertions.FlutterError(matcher.group(4))));
        } catch (NumberFormatException e) {
            StringBuilder sb2 = new StringBuilder("Malformed SDP media description line: ");
            sb2.append(str);
            Log.IsEnabledMessage("SDPParser", sb2.toString(), e);
            return null;
        }
    }

    private SessionDescriptionParser() {
    }
}
