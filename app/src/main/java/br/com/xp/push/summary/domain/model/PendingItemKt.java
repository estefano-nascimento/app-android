package br.com.xp.push.summary.domain.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "", "Lbr/com/xp/notificationcenter/domain/model/XPAnswersItem;", "ColorUtilsCompanion", "(Ljava/util/List;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PendingItemKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[PHI: r4
      0x0095: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v5 java.lang.String) binds: [B:19:0x0093, B:16:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0097 A[PHI: r4
      0x0097: PHI (r4v4 java.lang.String) = (r4v1 java.lang.String), (r4v5 java.lang.String) binds: [B:19:0x0093, B:16:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List<br.com.xp.notificationcenter.domain.model.XPAnswersItem> ColorUtilsCompanion(java.util.List<br.com.xp.push.summary.domain.model.PendingItem> r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r6 = r6.iterator()
        L15:
            boolean r2 = r6.hasNext()
            r3 = 4
            if (r2 == 0) goto L4d
            int r2 = br.com.xp.push.summary.domain.model.PendingItemKt.ColorUtilsCompanion
            int r2 = r2 + 59
            int r4 = r2 % 128
            br.com.xp.push.summary.domain.model.PendingItemKt.IsEnabledMessage = r4
            int r2 = r2 % r0
            java.lang.Object r2 = r6.next()
            r4 = r2
            br.com.xp.push.summary.domain.model.PendingItem r4 = (br.com.xp.push.summary.domain.model.PendingItem) r4
            int r4 = r4.getStatus()
            r5 = -1
            if (r4 == r5) goto L15
            int r4 = br.com.xp.push.summary.domain.model.PendingItemKt.IsEnabledMessage
            int r4 = r4 + 65
            int r5 = r4 % 128
            br.com.xp.push.summary.domain.model.PendingItemKt.ColorUtilsCompanion = r5
            int r4 = r4 % r0
            r1.add(r2)
            int r2 = br.com.xp.push.summary.domain.model.PendingItemKt.IsEnabledMessage
            int r2 = r2 + 103
            int r4 = r2 % 128
            br.com.xp.push.summary.domain.model.PendingItemKt.ColorUtilsCompanion = r4
            int r2 = r2 % r0
            if (r2 == 0) goto L15
            int r3 = r3 / 5
            goto L15
        L4d:
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r6 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r2)
            r6.<init>(r2)
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.Iterator r1 = r1.iterator()
        L62:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto La1
            int r2 = br.com.xp.push.summary.domain.model.PendingItemKt.IsEnabledMessage
            int r2 = r2 + 41
            int r4 = r2 % 128
            br.com.xp.push.summary.domain.model.PendingItemKt.ColorUtilsCompanion = r4
            int r2 = r2 % 2
            if (r2 == 0) goto L85
            java.lang.Object r2 = r1.next()
            br.com.xp.push.summary.domain.model.PendingItem r2 = (br.com.xp.push.summary.domain.model.PendingItem) r2
            java.lang.String r4 = r2.getNotificationId()
            int r2 = r2.getStatus()
            if (r2 != r3) goto L97
            goto L95
        L85:
            java.lang.Object r2 = r1.next()
            br.com.xp.push.summary.domain.model.PendingItem r2 = (br.com.xp.push.summary.domain.model.PendingItem) r2
            java.lang.String r4 = r2.getNotificationId()
            int r2 = r2.getStatus()
            if (r2 != r0) goto L97
        L95:
            r2 = 1
            goto L98
        L97:
            r2 = 0
        L98:
            br.com.xp.notificationcenter.domain.model.XPAnswersItem r5 = new br.com.xp.notificationcenter.domain.model.XPAnswersItem
            r5.<init>(r4, r2)
            r6.add(r5)
            goto L62
        La1:
            java.util.List r6 = (java.util.List) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.summary.domain.model.PendingItemKt.ColorUtilsCompanion(java.util.List):java.util.List");
    }
}
