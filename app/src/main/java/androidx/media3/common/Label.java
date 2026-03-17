package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public class Label {
    static final String ColorUtils = Util.WakelockPlusApi(0);
    static final String IsEnabledMessageCompanion = Util.WakelockPlusApi(1);
    public final String FlutterError;
    public final String IsEnabledMessage;

    public Label(String str, String str2) {
        this.FlutterError = Util.Messages_gKt(str);
        this.IsEnabledMessage = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Label label = (Label) obj;
        return Util.IsEnabledMessageCompanion(this.FlutterError, label.FlutterError) && Util.IsEnabledMessageCompanion(this.IsEnabledMessage, label.IsEnabledMessage);
    }

    public int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        String str = this.FlutterError;
        return (iHashCode * 31) + (str != null ? str.hashCode() : 0);
    }

    public static Label IsEnabledMessage(Bundle bundle) {
        return new Label(bundle.getString(ColorUtils), (String) Assertions.FlutterError(bundle.getString(IsEnabledMessageCompanion)));
    }
}
