package com.dynatrace.android.agent.crash;

import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes.dex */
public class XamarinStacktraceProcessor implements StacktraceProcessor {
    private static final String EXCEPTION_MSG_DELIMITER = " ---> ";
    private static final String XAMARIN_AT = "  at ";
    private final String exception;
    private final int maxLength;
    private final int maxLines;
    private final int maxReasonLength;
    private final int maxStacktraceSize;

    public XamarinStacktraceProcessor(String str, int i) {
        this(str, i, StacktraceProcessorFactory.MAX_STACKTRACE_LENGTH, 1000, 250);
    }

    XamarinStacktraceProcessor(String str, int i, int i2, int i3, int i4) {
        this.exception = str;
        this.maxLines = i;
        this.maxStacktraceSize = i2;
        this.maxReasonLength = i3;
        this.maxLength = i4;
    }

    private static boolean isXamarin(String str) {
        for (String str2 : str.split(Global.NEWLINE)) {
            if (str2.startsWith(XAMARIN_AT)) {
                return true;
            }
        }
        return false;
    }

    public static String convertToXamarinOrNull(Throwable th) {
        while (th != null) {
            String message = th.getMessage();
            if (message != null && isXamarin(message)) {
                return message;
            }
            th = th.getCause();
        }
        return null;
    }

    @Override // com.dynatrace.android.agent.crash.StacktraceProcessor
    public StacktraceData process() {
        String[] strArrSplit = this.exception.split(Global.NEWLINE);
        if (strArrSplit.length < 1) {
            throw new IllegalArgumentException("no lines");
        }
        if (strArrSplit[0].startsWith(XAMARIN_AT)) {
            throw new IllegalArgumentException("no reason message available");
        }
        int iIndexOf = strArrSplit[0].indexOf(Global.COLON);
        if (iIndexOf < 0) {
            throw new IllegalArgumentException("no exception name available");
        }
        return new StacktraceData(Utility.truncateString(strArrSplit[0].substring(0, iIndexOf), this.maxLength), generateReason(strArrSplit, this.maxReasonLength), generateStackTrace(strArrSplit), PlatformType.XAMARIN);
    }

    private String generateReason(String[] strArr, int i) {
        StringBuilder sb = new StringBuilder();
        int iIndexOf = strArr[0].indexOf(EXCEPTION_MSG_DELIMITER);
        if (iIndexOf >= 0) {
            sb.append(strArr[0].substring(0, iIndexOf));
        } else {
            sb.append(strArr[0]);
            int i2 = 1;
            while (true) {
                if (i2 < strArr.length && !strArr[i2].startsWith(XAMARIN_AT) && sb.length() < i) {
                    sb.append(Global.NEWLINE);
                    int iIndexOf2 = strArr[i2].indexOf(EXCEPTION_MSG_DELIMITER);
                    if (iIndexOf2 < 0) {
                        sb.append(strArr[i2]);
                        i2++;
                    } else {
                        sb.append(strArr[i2].substring(0, iIndexOf2));
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (sb.length() > i) {
            return sb.substring(0, i);
        }
        return sb.toString();
    }

    private String generateStackTrace(String[] strArr) {
        if (strArr.length <= this.maxLines && this.exception.length() <= this.maxStacktraceSize) {
            return this.exception;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int length = 0;
        while (i < Math.min(strArr.length, this.maxLines)) {
            int i2 = i == 0 ? 0 : 1;
            if (strArr[i].length() + length + i2 > this.maxStacktraceSize) {
                break;
            }
            if (i2 > 0) {
                sb.append(Global.NEWLINE);
            }
            sb.append(strArr[i]);
            length += strArr[i].length() + i2;
            i++;
        }
        return sb.toString();
    }
}
