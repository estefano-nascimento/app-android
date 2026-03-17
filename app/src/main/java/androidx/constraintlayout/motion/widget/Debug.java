package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.view.View;
import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes2.dex */
public class Debug {
    public static void IsEnabledMessage() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(2, stackTrace.length - 1);
        for (int i = 1; i <= iMin; i++) {
            StackTraceElement stackTraceElement = stackTrace[i];
        }
    }

    public static String ColorUtils(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public static String ColorUtils(Context context, int i) {
        if (i != -1) {
            try {
                return context.getResources().getResourceEntryName(i);
            } catch (Exception unused) {
                StringBuilder sb = new StringBuilder(Global.QUESTION);
                sb.append(i);
                return sb.toString();
            }
        }
        return "UNKNOWN";
    }

    public static String IsEnabledMessageCompanion(MotionLayout motionLayout, int i) {
        return i == -1 ? "UNDEFINED" : motionLayout.getContext().getResources().getResourceEntryName(i);
    }

    public static String IsEnabledMessageCompanion() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        StringBuilder sb = new StringBuilder(".(");
        sb.append(stackTraceElement.getFileName());
        sb.append(Global.COLON);
        sb.append(stackTraceElement.getLineNumber());
        sb.append(")");
        return sb.toString();
    }
}
