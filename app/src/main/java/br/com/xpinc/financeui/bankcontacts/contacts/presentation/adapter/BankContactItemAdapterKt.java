package br.com.xpinc.financeui.bankcontacts.contacts.presentation.adapter;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BankContactItemAdapterKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public static final /* synthetic */ String ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(str);
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
        int i5 = ColorUtils + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return strColorUtilsCompanion;
        }
        throw null;
    }

    private static final String ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str).toString(), new String[]{" "}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            int i2 = IsEnabledMessageCompanion + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            if (!StringsKt.isBlank((String) obj)) {
                int i4 = IsEnabledMessageCompanion + 7;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                arrayList.add(obj);
                int i6 = IsEnabledMessageCompanion + 63;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
        }
        return CollectionsKt.joinToString$default(CollectionsKt.take(arrayList, 2), "", null, null, 0, null, new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.adapter.BankContactItemAdapterKt$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 37;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                CharSequence charSequenceIsEnabledMessageCompanion = BankContactItemAdapterKt.IsEnabledMessageCompanion((String) obj2);
                int i11 = IsEnabledMessage + 123;
                FlutterError = i11 % 128;
                if (i11 % 2 == 0) {
                    return charSequenceIsEnabledMessageCompanion;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        }, 30, null);
    }

    private static final CharSequence FlutterError(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strValueOf = String.valueOf(StringsKt.first(str));
        Intrinsics.checkNotNull(strValueOf, "");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "");
        String str2 = upperCase;
        int i4 = ColorUtils + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str2;
    }

    public static /* synthetic */ CharSequence IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CharSequence charSequenceFlutterError = FlutterError(str);
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return charSequenceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
