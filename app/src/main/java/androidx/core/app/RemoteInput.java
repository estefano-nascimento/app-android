package androidx.core.app;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class RemoteInput {
    final boolean ColorUtils;
    final Set<String> ColorUtilsCompanion;
    final Bundle FlutterError;
    final int IsEnabledMessage;
    final CharSequence[] IsEnabledMessageCompanion;
    final CharSequence ToggleMessage;
    final String ToggleMessageCompanion;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Builder {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface EditChoicesBeforeSending {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Source {
    }

    static android.app.RemoteInput[] IsEnabledMessageCompanion(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        android.app.RemoteInput[] remoteInputArr2 = new android.app.RemoteInput[remoteInputArr.length];
        for (int i = 0; i < remoteInputArr.length; i++) {
            remoteInputArr2[i] = Api20Impl.ColorUtilsCompanion(remoteInputArr[i]);
        }
        return remoteInputArr2;
    }

    static class Api26Impl {
        private Api26Impl() {
        }

        static RemoteInput.Builder ColorUtilsCompanion(RemoteInput.Builder builder, String str, boolean z) {
            return builder.setAllowDataType(str, z);
        }
    }

    static class Api20Impl {
        private Api20Impl() {
        }

        public static android.app.RemoteInput ColorUtilsCompanion(RemoteInput remoteInput) {
            Set<String> set;
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(remoteInput.ToggleMessageCompanion).setLabel(remoteInput.ToggleMessage).setChoices(remoteInput.IsEnabledMessageCompanion).setAllowFreeFormInput(remoteInput.ColorUtils).addExtras(remoteInput.FlutterError);
            if (Build.VERSION.SDK_INT >= 26 && (set = remoteInput.ColorUtilsCompanion) != null) {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    Api26Impl.ColorUtilsCompanion(builderAddExtras, it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                Api29Impl.FlutterError(builderAddExtras, remoteInput.IsEnabledMessage);
            }
            return builderAddExtras.build();
        }
    }

    static class Api29Impl {
        private Api29Impl() {
        }

        static RemoteInput.Builder FlutterError(RemoteInput.Builder builder, int i) {
            return builder.setEditChoicesBeforeSending(i);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api28Impl {
        private Api28Impl() {
        }
    }
}
