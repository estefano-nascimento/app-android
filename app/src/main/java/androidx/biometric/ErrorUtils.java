package androidx.biometric;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
class ErrorUtils {
    static boolean IsEnabledMessage(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            case 6:
            default:
                return false;
        }
    }

    static boolean IsEnabledMessageCompanion(int i) {
        return i == 7 || i == 9;
    }

    private ErrorUtils() {
    }

    static String IsEnabledMessageCompanion(Context context, int i) {
        if (context == null) {
            return "";
        }
        if (i == 1) {
            return context.getString(R.string.IsEnabledMessage);
        }
        if (i != 7) {
            switch (i) {
                case 9:
                    break;
                case 10:
                    return context.getString(R.string.Messages_gKt);
                case 11:
                    return context.getString(R.string.ToggleMessageCompanion);
                case 12:
                    return context.getString(R.string.IsEnabledMessageCompanion);
                default:
                    return context.getString(R.string.FlutterError);
            }
        }
        return context.getString(R.string.WakelockPlusApiCompanion);
    }
}
