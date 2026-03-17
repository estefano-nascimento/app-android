package br.com.xpinc.financecomponenents.success.base;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BaseExpandedReceiptActivity$generatePDFToShare$1 extends FunctionReferenceImpl implements Function1<Uri, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtils(Uri uri) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(uri, "");
        BaseExpandedReceiptActivity.ColorUtils((BaseExpandedReceiptActivity) this.receiver, uri);
        int i4 = IsEnabledMessageCompanion + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Uri uri) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(uri);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 26 / 0;
        }
        return unit;
    }

    BaseExpandedReceiptActivity$generatePDFToShare$1(Object obj) {
        super(1, obj, BaseExpandedReceiptActivity.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Landroid/net/Uri;)V", 0);
    }
}
