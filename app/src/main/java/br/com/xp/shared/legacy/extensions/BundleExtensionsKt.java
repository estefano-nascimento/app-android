package br.com.xp.shared.legacy.extensions;

import android.os.Bundle;
import android.os.Parcelable;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a(\u0010\f\u001a\u00028\u0000\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\t*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\f\u0010\r\u001a8\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\t*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroid/os/Bundle;", "", "p0", "IsEnabledMessage", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "", "p1", "ColorUtilsCompanion", "(Landroid/os/Bundle;Ljava/lang/String;I)I", "Landroid/os/Parcelable;", "T", Constants.KEY, "requireParcelable", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Parcelable;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "requireParcelableArray", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/ArrayList;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BundleExtensionsKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public static final String IsEnabledMessage(Bundle bundle, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        Intrinsics.checkNotNullParameter(str, "");
        String string = bundle.getString(str);
        Intrinsics.checkNotNull(string);
        int i4 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public static /* synthetic */ int ColorUtilsCompanion$default(Bundle bundle, String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0 ? (i2 & 2) != 0 : (i2 & 5) != 0) {
            i = 0;
        }
        int iColorUtilsCompanion = ColorUtilsCompanion(bundle, str, i);
        int i5 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 79 / 0;
        }
        return iColorUtilsCompanion;
    }

    public static final int ColorUtilsCompanion(Bundle bundle, String str, int i) {
        int i2;
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            i2 = bundle.getInt(str, i);
            int i5 = 93 / 0;
        } else {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            i2 = bundle.getInt(str, i);
        }
        int i6 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i2;
    }

    public static final /* synthetic */ <T extends Parcelable> T requireParcelable(Bundle bundle, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNull(bundle.getParcelable(str));
            throw null;
        }
        Intrinsics.checkNotNullParameter(bundle, "");
        Intrinsics.checkNotNullParameter(str, "");
        T t = (T) bundle.getParcelable(str);
        Intrinsics.checkNotNull(t);
        int i3 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return t;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ <T extends Parcelable> ArrayList<T> requireParcelableArray(Bundle bundle, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        Intrinsics.checkNotNullParameter(str, "");
        ArrayList<T> parcelableArrayList = bundle.getParcelableArrayList(str);
        Intrinsics.checkNotNull(parcelableArrayList);
        int i4 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return parcelableArrayList;
    }
}
