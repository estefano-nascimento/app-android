package br.com.xpinc.financecomponenents.success.model;

import br.com.xpinc.financecomponenents.success.model.Receipt;
import com.google.crypto.tink.jwt.JwtHmacParameters;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u000b\u001a\u00020\b2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/Receipts;", "Ljava/util/ArrayList;", "Lbr/com/xpinc/financecomponenents/success/model/Receipt;", "Lkotlin/collections/ColorUtilsCompanion;", "<init>", "()V", "Lkotlin/Function1;", "Lbr/com/xpinc/financecomponenents/success/model/Receipt$Builder;", "", "Lkotlin/ExtensionFunctionType;", "p0", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Receipts extends ArrayList<Receipt> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i6;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = (~((~i4) | i8)) | i9;
        int i11 = i6 | i2;
        int i12 = (~(i4 | i8)) | i9;
        int i13 = i6 + i2 + i5 + (1258674323 * i3) + ((-126594725) * i);
        int i14 = i13 * i13;
        int i15 = ((-1449289074) * i6) + 1954676736 + ((-212912869) * i2) + (i10 * (-1236376205)) + (i11 * (-1236376205)) + ((-1236376205) * i12) + (1609302016 * i5) + (881065984 * i3) + ((-991690752) * i) + ((-541982720) * i14);
        int i16 = ((i6 * (-1656160718)) - 817430035) + (i2 * (-1656161339)) + (i10 * 621) + (i11 * 621) + (i12 * 621) + (i5 * (-1656160097)) + (i3 * (-2121497779)) + (i * 1378977669) + (i14 * (-275906560));
        return i15 + ((i16 * i16) * (-372375552)) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    private int ColorUtils(Receipt receipt) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIndexOf = super.indexOf(receipt);
        int i4 = FlutterError + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iIndexOf;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Receipts receipts = (Receipts) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int size = super.size();
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        return Integer.valueOf(size);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Receipts receipts = (Receipts) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        if (obj instanceof Receipt) {
            return Integer.valueOf(receipts.ColorUtils((Receipt) obj));
        }
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return -1;
    }

    private boolean ColorUtilsCompanion(Receipt receipt) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean zRemove = super.remove(receipt);
        if (i3 != 0) {
            int i4 = 33 / 0;
        }
        int i5 = FlutterError + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return zRemove;
    }

    private int FlutterError(Receipt receipt) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            super.lastIndexOf(receipt);
            throw null;
        }
        int iLastIndexOf = super.lastIndexOf(receipt);
        int i3 = IsEnabledMessage + 83;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return iLastIndexOf;
        }
        obj.hashCode();
        throw null;
    }

    private boolean IsEnabledMessage(Receipt receipt) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean zContains = super.contains(receipt);
        int i4 = FlutterError + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return zContains;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        int i = 2 % 2;
        if (obj instanceof Receipt) {
            return IsEnabledMessage((Receipt) obj);
        }
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 61;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        Object obj2 = null;
        if (i3 % 2 != 0) {
            boolean z = obj instanceof Receipt;
            obj2.hashCode();
            throw null;
        }
        if (obj instanceof Receipt) {
            return FlutterError((Receipt) obj);
        }
        int i4 = i2 + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return -1;
        }
        throw null;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (obj instanceof Receipt) {
            return ColorUtilsCompanion((Receipt) obj);
        }
        int i5 = i2 + 79;
        int i6 = i5 % 128;
        IsEnabledMessage = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 29;
        FlutterError = i8 % 128;
        if (i8 % 2 == 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = JwtHmacParameters.Builder.ColorUtils();
        int iColorUtils2 = JwtHmacParameters.Builder.ColorUtils();
        int iIntValue = ((Integer) IsEnabledMessageCompanion(JwtHmacParameters.Builder.ColorUtils(), -1681150453, JwtHmacParameters.Builder.ColorUtils(), iColorUtils, iColorUtils2, new Object[]{this}, 1681150453)).intValue();
        int i4 = FlutterError + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iIntValue;
    }

    public final void IsEnabledMessageCompanion(Function1<? super Receipt.Builder, Unit> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Receipt.Builder builder = new Receipt.Builder();
        p0.invoke(builder);
        add(builder.build());
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        Object[] objArr = {this, obj};
        return ((Integer) IsEnabledMessageCompanion(JwtHmacParameters.Builder.ColorUtils(), -514591239, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), objArr, 514591240)).intValue();
    }

    private int FlutterError() {
        Object[] objArr = {this};
        return ((Integer) IsEnabledMessageCompanion(JwtHmacParameters.Builder.ColorUtils(), -1681150453, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), objArr, 1681150453)).intValue();
    }
}
