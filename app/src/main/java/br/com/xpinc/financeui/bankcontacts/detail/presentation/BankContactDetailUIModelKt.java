package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BankContactDetailUIModelKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final /* synthetic */ String ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils(str);
        int i4 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private static final String ColorUtils(String str) {
        int i = 2 % 2;
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str).toString(), new String[]{" "}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (!(!it.hasNext())) {
            Object next = it.next();
            if (!StringsKt.isBlank((String) next)) {
                int i4 = IsEnabledMessageCompanion + 79;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                arrayList.add(next);
            }
        }
        return CollectionsKt.joinToString$default(CollectionsKt.take(arrayList, 2), "", null, null, 0, null, new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailUIModelKt$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 123;
                ColorUtils = i7 % 128;
                String str2 = (String) obj;
                if (i7 % 2 == 0) {
                    BankContactDetailUIModelKt.IsEnabledMessageCompanion(str2);
                    throw null;
                }
                CharSequence charSequenceIsEnabledMessageCompanion = BankContactDetailUIModelKt.IsEnabledMessageCompanion(str2);
                int i8 = IsEnabledMessage + 47;
                ColorUtils = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 38 / 0;
                }
                return charSequenceIsEnabledMessageCompanion;
            }
        }, 30, null);
    }

    private static final CharSequence FlutterError(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strValueOf = String.valueOf(StringsKt.first(str));
        Intrinsics.checkNotNull(strValueOf, "");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "");
        String str2 = upperCase;
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str2;
    }

    public static /* synthetic */ CharSequence IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CharSequence charSequenceFlutterError = FlutterError(str);
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return charSequenceFlutterError;
    }
}
