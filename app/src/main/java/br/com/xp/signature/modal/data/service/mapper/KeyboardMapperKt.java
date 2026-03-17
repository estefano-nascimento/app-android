package br.com.xp.signature.modal.data.service.mapper;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a/\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00010\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u000b\u001a\u00020\u0005*\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lretrofit2/Response;", "", "Lbr/com/xp/components/keyboard/model/KeyResponse;", "Lkotlin/Pair;", "", "Lbr/com/xp/components/keyboard/model/Key;", "IsEnabledMessageCompanion", "(Lretrofit2/Response;)Lkotlin/Pair;", "p0", "IsEnabledMessage", "(Ljava/util/List;)Ljava/util/List;", "ColorUtilsCompanion", "(Lbr/com/xp/components/keyboard/model/KeyResponse;)Lbr/com/xp/components/keyboard/model/Key;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class KeyboardMapperKt {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final Pair<Integer, List<Key>> IsEnabledMessageCompanion(Response<List<KeyResponse>> response) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, List<Key>> pair = new Pair<>(Integer.valueOf(response.rawResponse.code()), IsEnabledMessage(response.body));
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return pair;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.components.keyboard.model.Key ColorUtilsCompanion(br.com.xp.components.keyboard.model.KeyResponse r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.signature.modal.data.service.mapper.KeyboardMapperKt.IsEnabledMessage
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xp.signature.modal.data.service.mapper.KeyboardMapperKt.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L3b
            if (r5 == 0) goto L17
            java.lang.String r1 = r5.getId()
            if (r1 != 0) goto L19
        L17:
            java.lang.String r1 = ""
        L19:
            if (r5 == 0) goto L31
            int r3 = br.com.xp.signature.modal.data.service.mapper.KeyboardMapperKt.IsEnabledMessageCompanion
            int r3 = r3 + 115
            int r4 = r3 % 128
            br.com.xp.signature.modal.data.service.mapper.KeyboardMapperKt.IsEnabledMessage = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L2d
            java.util.List r5 = r5.getOptions()
            if (r5 != 0) goto L35
            goto L31
        L2d:
            r5.getOptions()
            throw r2
        L31:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        L35:
            br.com.xp.components.keyboard.model.Key r0 = new br.com.xp.components.keyboard.model.Key
            r0.<init>(r1, r5)
            return r0
        L3b:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.signature.modal.data.service.mapper.KeyboardMapperKt.ColorUtilsCompanion(br.com.xp.components.keyboard.model.KeyResponse):br.com.xp.components.keyboard.model.Key");
    }

    private static List<Key> IsEnabledMessage(List<KeyResponse> list) {
        int i = 2 % 2;
        if (list == null) {
            List<Key> listEmptyList = CollectionsKt.emptyList();
            int i2 = IsEnabledMessageCompanion + 17;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return listEmptyList;
            }
            throw null;
        }
        List<KeyResponse> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        int i3 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 5 / 5;
        }
        while (it.hasNext()) {
            int i5 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                arrayList.add(ColorUtilsCompanion((KeyResponse) it.next()));
                int i6 = 34 / 0;
            } else {
                arrayList.add(ColorUtilsCompanion((KeyResponse) it.next()));
            }
        }
        return arrayList;
    }
}
