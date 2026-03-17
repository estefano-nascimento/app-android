package br.com.xp.signature.screen.data.service.mapper;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.components.keyboard.model.KeyResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a/\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00010\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u000b\u001a\u00020\u0005*\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lretrofit2/Response;", "", "Lbr/com/xp/components/keyboard/model/KeyResponse;", "Lkotlin/Pair;", "", "Lbr/com/xp/components/keyboard/model/Key;", "IsEnabledMessage", "(Lretrofit2/Response;)Lkotlin/Pair;", "p0", "IsEnabledMessageCompanion", "(Ljava/util/List;)Ljava/util/List;", "FlutterError", "(Lbr/com/xp/components/keyboard/model/KeyResponse;)Lbr/com/xp/components/keyboard/model/Key;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class KeyboardMapperKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final Pair<Integer, List<Key>> IsEnabledMessage(Response<List<KeyResponse>> response) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, List<Key>> pair = new Pair<>(Integer.valueOf(response.rawResponse.code()), IsEnabledMessageCompanion(response.body));
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pair;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.components.keyboard.model.Key FlutterError(br.com.xp.components.keyboard.model.KeyResponse r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            if (r4 == 0) goto L14
            int r1 = br.com.xp.signature.screen.data.service.mapper.KeyboardMapperKt.IsEnabledMessageCompanion
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xp.signature.screen.data.service.mapper.KeyboardMapperKt.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r1 = r4.getId()
            if (r1 != 0) goto L16
        L14:
            java.lang.String r1 = ""
        L16:
            if (r4 == 0) goto L27
            int r2 = br.com.xp.signature.screen.data.service.mapper.KeyboardMapperKt.IsEnabledMessageCompanion
            int r2 = r2 + 27
            int r3 = r2 % 128
            br.com.xp.signature.screen.data.service.mapper.KeyboardMapperKt.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            java.util.List r4 = r4.getOptions()
            if (r4 != 0) goto L2b
        L27:
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
        L2b:
            br.com.xp.components.keyboard.model.Key r0 = new br.com.xp.components.keyboard.model.Key
            r0.<init>(r1, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.signature.screen.data.service.mapper.KeyboardMapperKt.FlutterError(br.com.xp.components.keyboard.model.KeyResponse):br.com.xp.components.keyboard.model.Key");
    }

    private static List<Key> IsEnabledMessageCompanion(List<KeyResponse> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<KeyResponse> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            int i4 = ColorUtilsCompanion + 119;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                arrayList.add(FlutterError((KeyResponse) it.next()));
                int i5 = 94 / 0;
            } else {
                arrayList.add(FlutterError((KeyResponse) it.next()));
            }
        }
        ArrayList arrayList2 = arrayList;
        int i6 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return arrayList2;
        }
        throw null;
    }
}
