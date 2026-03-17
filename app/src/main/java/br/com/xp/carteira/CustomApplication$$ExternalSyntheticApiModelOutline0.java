package br.com.xp.carteira;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import java.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CustomApplication$$ExternalSyntheticApiModelOutline0 {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static /* synthetic */ byte[] m(Base64.Decoder decoder, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        byte[] bArrDecode = decoder.decode(str);
        int i4 = ColorUtils + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bArrDecode;
    }

    public static /* synthetic */ void m(NotificationManager notificationManager, NotificationChannel notificationChannel) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        notificationManager.createNotificationChannel(notificationChannel);
        int i4 = ColorUtils + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void m(NotificationChannel notificationChannel, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        notificationChannel.setDescription(str);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m80m() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ Base64.Encoder m79m() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Base64.getEncoder();
            throw null;
        }
        Base64.Encoder encoder = Base64.getEncoder();
        int i3 = ColorUtilsCompanion + 5;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 47 / 0;
        }
        return encoder;
    }

    public static /* synthetic */ Base64.Decoder m() {
        Base64.Decoder decoder;
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            decoder = Base64.getDecoder();
            int i3 = 31 / 0;
        } else {
            decoder = Base64.getDecoder();
        }
        int i4 = ColorUtils + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return decoder;
        }
        throw null;
    }

    public static /* synthetic */ String m(Base64.Encoder encoder, byte[] bArr) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return encoder.encodeToString(bArr);
        }
        encoder.encodeToString(bArr);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Object m(Bundle bundle, String str, Class cls) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object parcelable = bundle.getParcelable(str, cls);
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        int i5 = ColorUtilsCompanion + 17;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return parcelable;
    }

    public static /* synthetic */ Spanned m(String str, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Spanned spannedFromHtml = Html.fromHtml(str, i);
        int i5 = ColorUtils + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return spannedFromHtml;
    }

    public static /* synthetic */ NotificationChannel m(String str, CharSequence charSequence, int i) {
        int i2 = 2 % 2;
        NotificationChannel notificationChannel = new NotificationChannel(str, charSequence, i);
        int i3 = ColorUtilsCompanion + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return notificationChannel;
    }
}
