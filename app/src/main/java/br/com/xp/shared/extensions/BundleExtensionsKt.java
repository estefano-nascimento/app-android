package br.com.xp.shared.extensions;

import android.os.Bundle;
import android.os.Parcelable;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0003\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007\u001a(\u0010\u000b\u001a\u00028\u0000\"\n\b\u0000\u0010\t\u0018\u0001*\u00020\b*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u000b\u0010\f\u001a8\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00028\u00000\rj\b\u0012\u0004\u0012\u00028\u0000`\u000e\"\n\b\u0000\u0010\t\u0018\u0001*\u00020\b*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroid/os/Bundle;", "", "p0", "ColorUtilsCompanion", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "", "p1", "(Landroid/os/Bundle;Ljava/lang/String;I)I", "Landroid/os/Parcelable;", "T", Constants.KEY, "requireParcelable", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Parcelable;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "requireParcelableArray", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/ArrayList;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BundleExtensionsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final String ColorUtilsCompanion(Bundle bundle, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        Intrinsics.checkNotNullParameter(str, "");
        String string = bundle.getString(str);
        Intrinsics.checkNotNull(string);
        int i4 = IsEnabledMessage + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public static /* synthetic */ int ColorUtilsCompanion$default(Bundle bundle, String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 2) != 0) {
            int i4 = FlutterError;
            int i5 = i4 + 31;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 13;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            i = 0;
        }
        return ColorUtilsCompanion(bundle, str, i);
    }

    public static final int ColorUtilsCompanion(Bundle bundle, String str, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 69;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            bundle.getInt(str, i);
            throw null;
        }
        Intrinsics.checkNotNullParameter(bundle, "");
        Intrinsics.checkNotNullParameter(str, "");
        int i4 = bundle.getInt(str, i);
        int i5 = IsEnabledMessage + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public static final /* synthetic */ <T extends Parcelable> T requireParcelable(Bundle bundle, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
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
        int i3 = IsEnabledMessage + 121;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return t;
    }

    public static final /* synthetic */ <T extends Parcelable> ArrayList<T> requireParcelableArray(Bundle bundle, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        Intrinsics.checkNotNullParameter(str, "");
        ArrayList<T> parcelableArrayList = bundle.getParcelableArrayList(str);
        Intrinsics.checkNotNull(parcelableArrayList);
        int i4 = FlutterError + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return parcelableArrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
