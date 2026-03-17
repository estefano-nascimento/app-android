package com.auth0.android.request.internal;

import com.google.android.gms.common.Scopes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/auth0/android/request/internal/OidcUtils;", "", "<init>", "()V", "", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OidcUtils {
    public static final OidcUtils INSTANCE = new OidcUtils();

    private OidcUtils() {
    }

    public static String IsEnabledMessageCompanion(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        List<String> listSplit$default = StringsKt.split$default((CharSequence) p0, new String[]{" "}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        for (String str : listSplit$default) {
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            arrayList.add(lowerCase);
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.contains(Scopes.OPEN_ID)) {
            return p0;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection<? extends String>) arrayList2, Scopes.OPEN_ID), " ", null, null, 0, null, null, 62, null);
        if (strJoinToString$default != null) {
            return StringsKt.trim((CharSequence) strJoinToString$default).toString();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
    }
}
