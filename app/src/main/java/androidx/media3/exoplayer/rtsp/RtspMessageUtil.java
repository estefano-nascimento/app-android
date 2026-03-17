package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.dynatrace.android.agent.Global;
import com.google.common.base.Ascii;
import com.google.common.base.Joiner;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.Iterables;
import com.google.common.collect.UnmodifiableIterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
final class RtspMessageUtil {
    private static final Pattern FlutterError = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");
    private static final Pattern WakelockPlusApiCompanion = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");
    private static final Pattern ColorUtilsCompanion = Pattern.compile("Content-Length:\\s?(\\d+)", 2);
    private static final Pattern IsEnabledMessageCompanion = Pattern.compile("([\\w$\\-_.+]+)(?:;\\s?timeout=(\\d+))?");
    private static final Pattern WakelockPlusApi = Pattern.compile("Digest realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"(?:,\\s?opaque=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\")?");
    private static final Pattern Messages_gKt = Pattern.compile("Basic realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"");
    private static final String ColorUtils = new String(new byte[]{10});
    private static final String IsEnabledMessage = new String(new byte[]{Ascii.CR, 10});

    public static final class RtspSessionHeader {
        public final long ColorUtils;
        public final String IsEnabledMessage;

        public RtspSessionHeader(String str, long j) {
            this.IsEnabledMessage = str;
            this.ColorUtils = j;
        }
    }

    public static final class RtspAuthUserInfo {
        public final String FlutterError;
        public final String IsEnabledMessageCompanion;

        public RtspAuthUserInfo(String str, String str2) {
            this.FlutterError = str;
            this.IsEnabledMessageCompanion = str2;
        }
    }

    public static ImmutableList<String> IsEnabledMessageCompanion(RtspRequest rtspRequest) {
        ImmutableList<String> immutableList = rtspRequest.ColorUtilsCompanion.ColorUtils.get(RtspHeaders.ColorUtils("CSeq"));
        Assertions.ColorUtilsCompanion((immutableList.isEmpty() ? null : (String) Iterables.getLast(immutableList)) != null);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        builder.add(Util.IsEnabledMessage("%s %s %s", IsEnabledMessage(rtspRequest.FlutterError), rtspRequest.IsEnabledMessage, "RTSP/1.0"));
        ImmutableListMultimap<String, String> immutableListMultimap = rtspRequest.ColorUtilsCompanion.ColorUtils;
        UnmodifiableIterator<String> it = immutableListMultimap.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            ImmutableList<String> immutableList2 = immutableListMultimap.get(next);
            for (int i = 0; i < immutableList2.size(); i++) {
                builder.add(Util.IsEnabledMessage("%s: %s", next, immutableList2.get(i)));
            }
        }
        builder.add("");
        builder.add(rtspRequest.ColorUtils);
        return builder.build();
    }

    public static ImmutableList<String> FlutterError(RtspResponse rtspResponse) {
        String str;
        ImmutableList<String> immutableList = rtspResponse.ColorUtilsCompanion.ColorUtils.get(RtspHeaders.ColorUtils("CSeq"));
        Assertions.ColorUtilsCompanion((immutableList.isEmpty() ? null : (String) Iterables.getLast(immutableList)) != null);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        Object[] objArr = new Object[3];
        objArr[0] = "RTSP/1.0";
        objArr[1] = Integer.valueOf(rtspResponse.IsEnabledMessage);
        int i = rtspResponse.IsEnabledMessage;
        if (i == 200) {
            str = "OK";
        } else if (i == 461) {
            str = "Unsupported Transport";
        } else if (i == 500) {
            str = "Internal Server Error";
        } else if (i == 505) {
            str = "RTSP Version Not Supported";
        } else if (i == 301) {
            str = "Move Permanently";
        } else if (i == 302) {
            str = "Move Temporarily";
        } else if (i == 400) {
            str = "Bad Request";
        } else if (i == 401) {
            str = "Unauthorized";
        } else if (i == 404) {
            str = "Not Found";
        } else if (i != 405) {
            switch (i) {
                case 454:
                    str = "Session Not Found";
                    break;
                case 455:
                    str = "Method Not Valid In This State";
                    break;
                case 456:
                    str = "Header Field Not Valid";
                    break;
                case 457:
                    str = "Invalid Range";
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            str = "Method Not Allowed";
        }
        objArr[2] = str;
        builder.add(Util.IsEnabledMessage("%s %s %s", objArr));
        ImmutableListMultimap<String, String> immutableListMultimap = rtspResponse.ColorUtilsCompanion.ColorUtils;
        UnmodifiableIterator<String> it = immutableListMultimap.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            ImmutableList<String> immutableList2 = immutableListMultimap.get(next);
            for (int i2 = 0; i2 < immutableList2.size(); i2++) {
                builder.add(Util.IsEnabledMessage("%s: %s", next, immutableList2.get(i2)));
            }
        }
        builder.add("");
        builder.add(rtspResponse.FlutterError);
        return builder.build();
    }

    public static byte[] FlutterError(List<String> list) {
        return Joiner.on(IsEnabledMessage).join(list).getBytes(RtspMessageChannel.IsEnabledMessage);
    }

    public static Uri IsEnabledMessage(Uri uri) {
        if (uri.getUserInfo() == null) {
            return uri;
        }
        String str = (String) Assertions.FlutterError(uri.getAuthority());
        Assertions.ColorUtilsCompanion(str.contains("@"));
        return uri.buildUpon().encodedAuthority(Util.ColorUtilsCompanion(str, "@")[1]).build();
    }

    public static RtspAuthUserInfo IsEnabledMessageCompanion(Uri uri) {
        String userInfo = uri.getUserInfo();
        if (userInfo == null || !userInfo.contains(Global.COLON)) {
            return null;
        }
        String[] strArrColorUtils = Util.ColorUtils(userInfo, Global.COLON);
        return new RtspAuthUserInfo(strArrColorUtils[0], strArrColorUtils[1]);
    }

    public static byte[] IsEnabledMessage(String str) {
        return str.getBytes(RtspMessageChannel.IsEnabledMessage);
    }

    public static String IsEnabledMessage(int i) {
        switch (i) {
            case 1:
                return "ANNOUNCE";
            case 2:
                return "DESCRIBE";
            case 3:
                return "GET_PARAMETER";
            case 4:
                return "OPTIONS";
            case 5:
                return "PAUSE";
            case 6:
                return "PLAY";
            case 7:
                return "PLAY_NOTIFY";
            case 8:
                return "RECORD";
            case 9:
                return "REDIRECT";
            case 10:
                return "SETUP";
            case 11:
                return "SET_PARAMETER";
            case 12:
                return "TEARDOWN";
            default:
                throw new IllegalStateException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int WakelockPlusApi(java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.rtsp.RtspMessageUtil.WakelockPlusApi(java.lang.String):int");
    }

    public static RtspResponse ColorUtils(List<String> list) {
        Matcher matcher = WakelockPlusApiCompanion.matcher(list.get(0));
        Assertions.ColorUtilsCompanion(matcher.matches());
        int i = Integer.parseInt((String) Assertions.FlutterError(matcher.group(1)));
        int iIndexOf = list.indexOf("");
        Assertions.ColorUtilsCompanion(iIndexOf > 0);
        return new RtspResponse(i, new RtspHeaders(new RtspHeaders.Builder().IsEnabledMessageCompanion(list.subList(1, iIndexOf)), (byte) 0), Joiner.on(IsEnabledMessage).join(list.subList(iIndexOf + 1, list.size())));
    }

    public static RtspRequest IsEnabledMessage(List<String> list) {
        Matcher matcher = FlutterError.matcher(list.get(0));
        Assertions.ColorUtilsCompanion(matcher.matches());
        int iWakelockPlusApi = WakelockPlusApi((String) Assertions.FlutterError(matcher.group(1)));
        Uri uri = Uri.parse((String) Assertions.FlutterError(matcher.group(2)));
        int iIndexOf = list.indexOf("");
        Assertions.ColorUtilsCompanion(iIndexOf > 0);
        return new RtspRequest(uri, iWakelockPlusApi, new RtspHeaders(new RtspHeaders.Builder().IsEnabledMessageCompanion(list.subList(1, iIndexOf)), (byte) 0), Joiner.on(IsEnabledMessage).join(list.subList(iIndexOf + 1, list.size())));
    }

    public static boolean ColorUtils(String str) {
        return FlutterError.matcher(str).matches() || WakelockPlusApiCompanion.matcher(str).matches();
    }

    public static boolean IsEnabledMessageCompanion(List<String> list) {
        return WakelockPlusApiCompanion.matcher(list.get(0)).matches();
    }

    public static String[] WakelockPlusApiCompanion(String str) {
        String str2 = IsEnabledMessage;
        if (!str.contains(str2)) {
            str2 = ColorUtils;
        }
        return Util.ColorUtilsCompanion(str, str2);
    }

    public static long ColorUtilsCompanion(String str) throws ParserException {
        try {
            Matcher matcher = ColorUtilsCompanion.matcher(str);
            if (matcher.find()) {
                return Long.parseLong((String) Assertions.FlutterError(matcher.group(1)));
            }
            return -1L;
        } catch (NumberFormatException e) {
            throw ParserException.FlutterError(str, e);
        }
    }

    public static ImmutableList<Integer> IsEnabledMessageCompanion(String str) {
        if (str == null) {
            return ImmutableList.of();
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (String str2 : Util.ColorUtilsCompanion(str, ",\\s?")) {
            int iWakelockPlusApi = WakelockPlusApi(str2);
            if (iWakelockPlusApi != 0) {
                builder.add(Integer.valueOf(iWakelockPlusApi));
            }
        }
        return builder.build();
    }

    public static RtspSessionHeader ToggleMessage(String str) throws ParserException {
        long j;
        Matcher matcher = IsEnabledMessageCompanion.matcher(str);
        if (!matcher.matches()) {
            throw ParserException.FlutterError(str, null);
        }
        String str2 = (String) Assertions.FlutterError(matcher.group(1));
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            try {
                j = ((long) Integer.parseInt(strGroup)) * 1000;
            } catch (NumberFormatException e) {
                throw ParserException.FlutterError(str, e);
            }
        } else {
            j = 60000;
        }
        return new RtspSessionHeader(str2, j);
    }

    public static RtspAuthenticationInfo ToggleMessageCompanion(String str) throws ParserException {
        Matcher matcher = WakelockPlusApi.matcher(str);
        if (matcher.find()) {
            return new RtspAuthenticationInfo(2, (String) Assertions.FlutterError(matcher.group(1)), (String) Assertions.FlutterError(matcher.group(3)), Strings.nullToEmpty(matcher.group(4)));
        }
        Matcher matcher2 = Messages_gKt.matcher(str);
        if (matcher2.matches()) {
            return new RtspAuthenticationInfo(1, (String) Assertions.FlutterError(matcher2.group(1)), "", "");
        }
        StringBuilder sb = new StringBuilder("Invalid WWW-Authenticate header ");
        sb.append(str);
        throw ParserException.FlutterError(sb.toString(), null);
    }

    public static void ColorUtils(boolean z, String str) throws ParserException {
        if (!z) {
            throw ParserException.FlutterError(str, null);
        }
    }

    public static int FlutterError(String str) throws ParserException {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            throw ParserException.FlutterError(str, e);
        }
    }

    private RtspMessageUtil() {
    }
}
