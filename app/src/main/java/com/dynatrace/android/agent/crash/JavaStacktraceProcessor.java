package com.dynatrace.android.agent.crash;

import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes.dex */
public class JavaStacktraceProcessor implements StacktraceProcessor {
    private static final String AT = "\tat ";
    private final int maxLength;
    private final int maxLines;
    private final int maxReasonLength;
    private final int maxStacktraceLength;
    private final Throwable throwable;

    public JavaStacktraceProcessor(Throwable th, int i) {
        this(th, i, StacktraceProcessorFactory.MAX_STACKTRACE_LENGTH, 1000, 250);
    }

    JavaStacktraceProcessor(Throwable th, int i, int i2, int i3, int i4) {
        this.throwable = th;
        this.maxLines = i;
        this.maxStacktraceLength = i2;
        this.maxReasonLength = i3;
        this.maxLength = i4;
    }

    @Override // com.dynatrace.android.agent.crash.StacktraceProcessor
    public StacktraceData process() {
        return new StacktraceData(Utility.truncateString(this.throwable.getClass().getName(), this.maxLength), Utility.truncateString(this.throwable.toString(), this.maxReasonLength), generateStackTrace(), PlatformType.JAVA);
    }

    private String generateStackTrace() {
        StringBuilder sb = new StringBuilder();
        Throwable cause = this.throwable;
        int length = 0;
        int length2 = 0;
        int i = 0;
        while (true) {
            if (cause == null || length2 >= this.maxLines || length > this.maxStacktraceLength) {
                break;
            }
            if (length2 > 0) {
                sb.append("\nCaused by: ");
                length += 12;
            }
            String strTrimStackTraceReason = trimStackTraceReason(cause.toString(), i, length2 > 0);
            String[] strArrSplit = strTrimStackTraceReason.split(Global.NEWLINE);
            if (strArrSplit.length > this.maxLines - length2) {
                int i2 = 0;
                while (length2 < this.maxLines) {
                    if (i2 > 0) {
                        sb.append(Global.NEWLINE);
                    }
                    sb.append(strArrSplit[i2]);
                    length = sb.length();
                    length2++;
                    i2++;
                }
            } else {
                sb.append(strTrimStackTraceReason);
                int length3 = sb.length();
                length2 += strArrSplit.length;
                int length4 = sb.length();
                StackTraceElement[] stackTrace = cause.getStackTrace();
                if (stackTrace != null) {
                    int iMin = Math.min(stackTrace.length, this.maxLines - length2);
                    int i3 = 0;
                    while (i3 < iMin && length4 < this.maxStacktraceLength) {
                        sb.append(Global.NEWLINE);
                        sb.append(AT);
                        sb.append(stackTrace[i3]);
                        length2++;
                        i3++;
                        int i4 = length4;
                        length4 = sb.length();
                        length3 = i4;
                    }
                }
                int i5 = length4;
                i = length3;
                length = i5;
                cause = cause.getCause();
            }
        }
        if (length > this.maxStacktraceLength) {
            return sb.substring(0, i).trim();
        }
        return sb.toString().trim();
    }

    private String trimStackTraceReason(String str, int i, boolean z) {
        if (str == null) {
            return "";
        }
        int iMin = Math.min(Math.max(0, (this.maxStacktraceLength - i) - (z ? 12 : 0)), this.maxReasonLength);
        return str.length() > iMin ? str.substring(0, iMin) : str;
    }
}
