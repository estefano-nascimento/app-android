package com.microsoft.signalr;

/* JADX INFO: loaded from: classes5.dex */
public class UserAgentHelper {
    private static final String USER_AGENT = "User-Agent";

    public static String createUserAgentString() {
        return constructUserAgentString(Version.getDetailedVersion(), getOS(), "Java", getJavaVersion(), getJavaVendor());
    }

    public static String constructUserAgentString(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder("Microsoft SignalR/");
        sb.append(getVersion(str));
        sb.append(" (");
        sb.append(str);
        sb.append("; ");
        if (!str2.isEmpty()) {
            sb.append(str2);
        } else {
            sb.append("Unknown OS");
        }
        sb.append("; ");
        sb.append(str3);
        sb.append("; ");
        if (!str4.isEmpty()) {
            sb.append(str4);
        } else {
            sb.append("Unknown Runtime Version");
        }
        sb.append("; ");
        if (!str5.isEmpty()) {
            sb.append(str5);
        } else {
            sb.append("Unknown Vendor");
        }
        sb.append(")");
        return sb.toString();
    }

    static String getVersion(String str) {
        return str.substring(0, str.indexOf(".", str.indexOf(".") + 1));
    }

    static String getJavaVendor() {
        return System.getProperty("java.vendor");
    }

    static String getJavaVersion() {
        return System.getProperty("java.version");
    }

    static String getOS() {
        String lowerCase = System.getProperty("os.name").toLowerCase();
        return lowerCase.indexOf("win") >= 0 ? "Windows NT" : (lowerCase.contains("mac") || lowerCase.contains("darwin")) ? "macOS" : lowerCase.contains("linux") ? "Linux" : lowerCase;
    }

    public static String getUserAgentName() {
        return "User-Agent";
    }
}
